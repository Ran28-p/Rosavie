# SPEC: Standalone Audio Export Pipeline (MP3 320 kbps, FLAC 16-bit, FLAC 24-bit)

## 1. Mục tiêu & Phạm vi
- Cung cấp pipeline xuất audio độc lập cho ứng dụng Rosavie Desktop.
- Hỗ trợ 3 định dạng xuất:
  - MP3 CBR 320 kbps (`libmp3lame`, `-b:a 320k`).
  - FLAC 16-bit (`flac`, `-sample_fmt s16`).
  - FLAC 24-bit (`flac`, `-sample_fmt s32`).
- Chia sẻ engine tải stream YouTube (`AudioStreamDownloader`) giữa playback buffer và export pipeline.
- Quản lý tiến trình xuất: trạng thái tiến trình (PENDING, DOWNLOADING, TRANSCODING, COMPLETED, CANCELLED, FAILED), atomic move sang file đích, cleanup an toàn part files khi huỷ/lỗi.
- Tích hợp UI vào màn hình Downloads (`AppPage.DOWNLOADS` / `DownloadsScreen`) và action xuất bài hát từ hàng menu/playlist.
- Minh bạch cảnh báo chất lượng (lossy AAC từ YouTube sang FLAC là format transcode) và lưu ý điều khoản dịch vụ.

## 2. Thiết kế kiến trúc

### 2.1. `AudioStreamDownloader` (trích xuất dùng chung)
- Nhiệm vụ: Tải stream audio từ URL (hỗ trợ HTTP chunk ranges hoặc whole stream).
- Giao diện:
  ```kotlin
  internal interface AudioStreamDownloader {
      suspend fun download(
          audioUrl: String,
          mimeType: String?,
          headers: Map<String, String>,
          contentLengthBytes: Long?,
          destination: Path,
          onProgress: ((bytesDownloaded: Long, totalBytes: Long?) -> Unit)? = null
      ): Path
  }
  ```
- `YouTubePlaybackBuffer` sẽ uỷ quyền tác vụ tải file cho `AudioStreamDownloader` hoặc đóng gói logic này nhằm tái sử dụng 100%.

### 2.2. `AudioExportFormat` & `AudioTranscoder`
- Định nghĩa định dạng xuất:
  ```kotlin
  internal enum class AudioExportFormat(val extension: String, val displayName: String, val bitDepth: Int?) {
      MP3_320K("mp3", "MP3 320 kbps", null),
      FLAC_16BIT("flac", "FLAC 16-bit", 16),
      FLAC_24BIT("flac", "FLAC 24-bit", 24),
  }
  ```
- `AudioTranscoder`: Gọi binary FFmpeg đã được bundled qua `FfmpegRuntime.ensureInstalled()`.
- Xây dựng arguments chính xác cho FFmpeg:
  - MP3: `-i <input> -vn -c:a libmp3lame -b:a 320k <output>`
  - FLAC 16: `-i <input> -vn -c:a flac -sample_fmt s16 <output>`
  - FLAC 24: `-i <input> -vn -c:a flac -sample_fmt s32 <output>`
- Kèm metadata tags cơ bản từ `MusicTrack` (title, artist, album) nếu có: `-metadata title=... -metadata artist=...`.
- Hỗ trợ coroutine cancellation và timeout, kill process khi bị huỷ.

### 2.3. `AudioExportService`
- Quản lý các job xuất audio:
  - Resolve stream qua `YouTubeStreamResolver`.
  - Tải temp raw audio qua `AudioStreamDownloader`.
  - Transcode sang file `.part` đích qua `AudioTranscoder`.
  - Atomic rename / replace sang file đích.
  - Cập nhật state flow cho UI quan sát.
  - Lưu trữ danh sách file đã xuất hoàn tất vào `SessionLibrary` hoặc thư mục xuất (mặc định Music/Rosavie hoặc người dùng chọn).

## 3. Kế hoạch kiểm thử (TDD)
1. Unit test `AudioTranscoderTest`:
   - Sinh lệnh FFmpeg chuẩn xác cho MP3 320, FLAC 16, FLAC 24.
   - Kiểm tra transcode thực tế với file wav mẫu (sử dụng FFmpeg runtime).
   - Kiểm tra cancellation & dọn dẹp file tạm.
2. Unit test `AudioStreamDownloaderTest`:
   - Test tải byte-range mock server HTTP giống `YouTubePlaybackBufferTest`.
   - Kiểm tra callback báo cáo tiến trình.
3. Unit test `AudioExportServiceTest`:
   - Kiểm tra flow xuất audio, báo lỗi khi không resolve được stream.
   - Kiểm tra quản lý job huỷ / hoàn thành.
4. UI integration:
   - Hiển thị danh sách file đã xuất tại `DownloadsScreen`.
   - Hộp thoại / Menu chọn format xuất (MP3 320k, FLAC 16, FLAC 24 kèm nhãn Lossy-to-Lossless notice).
