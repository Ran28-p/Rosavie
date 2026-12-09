
package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.ImageKt
import androidx.compose.foundation.ScrollKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.FavoriteKt
import androidx.compose.material.icons.rounded.NewReleasesKt
import androidx.compose.material.icons.rounded.SystemUpdateAltKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.DisposableEffectScope
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SkiaImageAsset_skikoKt
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.BitmapPainterKt
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.graphics.vector.ImageVector.Builder
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.OnRemeasuredModifierKt
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.res.PainterResources_desktopKt
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.WatchEndpoint
import com.metrolist.innertube.pages.NextResult
import java.awt.Desktop
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.Closeable
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.net.URI
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Arrays
import javafx.animation.AnimationTimer
import javafx.application.Platform
import javafx.scene.Group
import javafx.scene.Node
import javafx.scene.Parent
import javafx.scene.Scene
import javafx.scene.image.PixelFormat
import javafx.scene.media.Media
import javafx.scene.media.MediaPlayer
import javafx.scene.media.MediaView
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.LongRef
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.Image
import org.jetbrains.skia.ImageInfo

private final val TelegramIcon: ImageVector =
   brandIcon(
      "telegram",
      "M21.198,2.433 C21.198,2.433 23.049,1.728 22.898,3.479 C22.847,4.184 22.395,6.691 22.043,9.399L20.896,16.797 C20.896,16.797 20.795,17.954 19.899,18.156 C19.002,18.357 17.554,17.401 17.303,17.199 C17.102,17.048 13.503,14.741 12.206,13.585 C11.804,13.233 11.352,12.528 12.256,11.723L17.604,6.59 C18.208,5.985 18.811,4.577 16.307,6.289L9.009,11.222 C9.009,11.222 8.213,11.724 6.721,11.273L3.523,10.267 C3.523,10.267 2.326,9.511 4.378,8.756 C9.428,6.388 15.629,3.97 21.198,2.433Z"
   )
   private final val TikTokIcon: ImageVector =
   brandIcon(
      "tiktok",
      "M12.525.02c1.31-.02 2.61-.01 3.91-.02.08 1.53.63 3.09 1.75 4.17 1.12 1.11 2.7 1.62 4.24 1.79v4.03c-1.44-.05-2.89-.35-4.2-.97-.57-.26-1.1-.59-1.62-.93-.01 2.92.01 5.84-.02 8.75-.08 1.4-.54 2.79-1.35 3.94-1.31 1.92-3.58 3.17-5.91 3.21-1.43.08-2.86-.31-4.08-1.03-2.02-1.19-3.44-3.37-3.65-5.71-.02-.5-.03-1-.01-1.49.18-1.9 1.12-3.72 2.58-4.96 1.66-1.44 3.98-2.13 6.15-1.72.02 1.48-.04 2.96-.04 4.44-.99-.32-2.15-.23-3.02.37-.63.41-1.11 1.04-1.36 1.75-.21.51-.15 1.07-.14 1.61.24 1.64 1.82 3.02 3.5 2.87 1.12-.01 2.19-.66 2.77-1.61.19-.33.4-.67.41-1.06.1-1.79.06-3.57.07-5.36.01-4.03-.01-8.05.02-12.07z"
   )
   public final val CHANGELOG: List<Pair<String, List<String>>> =
   CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to(
            "Baru di versi ini",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Pengaturan memakai layar penuh: di layar lebar isinya jadi dua kolom, bukan satu kolom sempit dengan sisi kanan kosong.",
                  "Rak di Beranda dan Jelajahi mengikuti lebar jendela. Daftar lagu jadi empat kolom di layar penuh, dan kartu besar, lebar, dan kecil dibagi rata memenuhi lebar baris.",
                  "Kartu playlist dan album tidak lagi gepeng. Kartu 16:9 sekarang hanya untuk video; playlist dan album tampil sebagai kartu persegi atau kartu datar baru (sampul persegi di samping judul, dua baris)."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.9.6",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Sampul Persegi di Dynamic Island kini benar-benar persegi bersudut membulat di semua tampilan, termasuk pil ringkas dan kapsul satu baris. Sebelumnya di dua tampilan itu sampulnya selalu jadi lingkaran.",
                  "Warna Dynamic Island dirapikan. Badan dan warna aksen yang diambil dari sampul kini dibuat lebih bersih dan tidak lagi kusam atau merah di atas merah: warna aksen Sampul jadi varian lebih terang di badan gelap atau lebih gelap di badan terang, dengan kontras yang cukup. Tema Terang tetap putih, dan tema Ikuti aplikasi mengikuti tema aplikasi, termasuk saat tema diganti langsung.",
                  "Perbaikan lain di Dynamic Island: pemberitahuan lagu tidak lagi menampilkan sampul saat sampulnya dimatikan, pulau tidak berkedip saat fokus jendela hilang sebentar (Alt-Tab atau alat tangkap layar), dan pulau yang ditutup saat penunjuk berada di atasnya tidak lagi terbuka kembali tanpa bisa ditutup."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.9.5",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Efek berbayang kini merata ke seluruh jendela, termasuk sidebar dan bilah atas, tanpa tangga di tepi sidebar. Warnanya di atas sidebar tetap terbaca di tema gelap dan terang.",
                  "Dynamic Island punya banyak pengaturan baru: tema Gelap, Terang, Ikuti aplikasi, atau Warna sampul; sampul berbentuk Persegi, Lingkaran, atau Piringan yang berputar saat lagu main; ukuran, jarak dari atas, lengkung sudut, dan kepekatan; bagian yang ditampilkan, gaya progres dan equalizer, jeda buka dan tutup, aksi klik kiri, tengah, dan roda, lima jenis pemberitahuan, serta tombol Atur ulang. Ikonnya diganti satu set baru dan tampilannya dirapikan.",
                  "23 pengaturan baru di Pengaturan: Mulai radio saat memilih lagu, Lanjutkan antrean terakhir, Acak menyala saat dibuka, Volume saat dibuka, Kepadatan daftar, Sudut kartu, Mulai di halaman, Selalu di atas, Bersihkan cache saat keluar, dan lainnya di tab Tampilan, Pemutar, Lirik, Konten, Penyimpanan, Privasi, dan Sistem.",
                  "Rak di Beranda dan Jelajahi kini bervariasi seperti di Android: daftar empat baris dengan tombol Putar semua, kartu besar yang menyatu dengan sampul, kartu lebar, dan kartu kecil. Satu baris selalu satu ukuran. Di Pengaturan > Tampilan, Gaya rak di Beranda bisa dikembalikan ke Seragam.",
                  "Pembaruan kini dicek ke halaman auralys.my.id."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.9.4",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Memutar lagu dari hasil pencarian atau dari rak di Beranda dan Jelajahi kini langsung memulai radio lagu itu, yaitu lagu-lagu serupa dari YouTube Music, seperti di Android. Sebelumnya antrean berisi semua hasil pencarian: mencari satu judul memenuhi antrean dengan judul yang sama, dan Acak hanya mengocok lagu-lagu itu.",
                  "Kartu streak di Statistik lebih ringkas. Baris status saat api menyala dihapus, target api berikutnya jadi satu baris pendek, dan tiga angka (Terpanjang, Total hari, Pemulihan) tampil dalam satu baris.",
                  "Kartu lagu dan album di Beranda dan Jelajahi kini satu bagian utuh: sampul menyatu ke panel yang berwarna sampulnya sendiri, dengan judul dan artis di atasnya. Tombol putar muncul perlahan saat penunjuk berada di atas kartu lagu. Di mode kualitas Seimbang dan Ringan kartunya tetap biasa, jadi PC yang lemah tidak bekerja lebih berat."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.9.3",
            CollectionsKt.listOf(
               "Poster lagu: pilih sampai 5 lagu dari sebuah playlist, tambahkan fotomu (pilih berkas atau seret ke jendela), dan Auralys memotong latar fotonya sendiri lalu menyusun poster 1080 x 1920 dengan kartu pemutar kaca yang miring di belakangmu. Kartunya bisa diatur penuh: bahan kaca, perspektif, ketebalan, bayangan, miring, putar, dan ukuran, atau pilih susunan Orbit, Tumpuk, Deret, Kolom. Fotonya juga bisa diatur: ukuran, geser, putar, cermin, isi layar, atau muat penuh. Tambahkan stiker dari gambarmu sendiri (PNG atau WebP, lewat tombol atau seret ke jendela), ditambah Burung dan Kilau bawaan, lalu geser dan besarkan atau kecilkan. Efek sinematik tinggal dipilih (Sinema, Film lawas, Bersih) atau diatur satu per satu: cahaya bocor, kilau lensa, bintang, pendar, butiran film (mati secara bawaan), dan tepi kartu yang menyala. Tanda Auralys selalu ada di poster. Simpan ke Pictures\\Auralys atau salin gambarnya. Foto diproses di PC-mu dan tidak dikirim ke mana pun. Ada di tombol Poster pada halaman playlist, album, dan Disukai, dan di palet Ctrl+K (Buat poster lagu). Jika kamu keluar sebelum menyimpan, Auralys bertanya dulu."
            )
         ),
         TuplesKt.to(
            "Di versi 1.8.3",
            CollectionsKt.listOf(
               "Dynamic Island kini benar-benar tampil di PC yang sebelumnya hanya menampilkan jendela kosong. Pada PC itu Windows mengabaikan pembaruan gambar yang tidak menyertakan ukuran jendela, sehingga hanya frame pertama yang masih transparan yang sampai ke layar. Sekarang setiap pembaruan menyertakan posisi dan ukuran."
            )
         ),
         TuplesKt.to(
            "Di versi 1.8.2",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Dynamic Island tidak lagi berhenti menggambar secara tiba-tiba. Pada sebagian PC jendelanya tetap ada di tepi layar tetapi kosong, karena pekerjaan menggambarnya dijalankan di thread yang salah dan Compose menolaknya. Sekarang semua pekerjaan itu berjalan di thread Dynamic Island sendiri.",
                  "Jika gambar Dynamic Island suatu saat macet, ia dibuat ulang dalam beberapa detik dan kejadiannya dicatat di log."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.8.1",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Nama Pulau dinamis diganti menjadi Dynamic Island. Bentuknya kini seperti notch: sudut atas melengkung keluar dan menyatu dengan tepi layar, sudut bawah besar dan bulat.",
                  "Dynamic Island tidak lagi bergetar. Jendelanya dibuat satu kali pada ukuran tujuannya dan animasi digambar di dalamnya, sehingga posisinya tidak bergeser saat teks, waktu, atau lirik berganti. Animasinya mengikuti waktu yang sebenarnya supaya rata, dan penunjuk mouse di batas ukuran tidak lagi membuatnya membuka dan menutup bergantian.",
                  "Tampilan Dynamic Island dipoles: sampul lebih besar dengan bayangan, judul panjang berjalan pelan, baris lirik yang sedang dinyanyikan muncul di bawah nama artis, ada tombol suka, bar progres bisa digeser, dan tombol bulat bereaksi saat disentuh.",
                  "Pratinjau Auralys di taskbar punya tombol suka, sebelumnya, putar atau jeda, dan berikutnya, seperti Spotify. Judul pratinjau menjadi Judul - Artis saat lagu diputar. Bisa dimatikan di Pengaturan > Sistem."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.8.0",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Dynamic Island: kapsul hitam di tepi atas layar yang menampilkan lagu yang sedang diputar. Arahkan kursor untuk membuka kontrol dan progres, atau buka tampilan lirik tiga baris. Gaya ringkas bisa berupa kapsul kecil dengan satu baris lirik. Roda mouse mengatur volume, klik tengah memutar atau menjeda, klik kanan membuka menu. Dynamic Island menghilang sendiri saat game atau aplikasi layar penuh berjalan dan saat jendela Auralys sedang aktif. Atur di Pengaturan > Dynamic Island.",
                  "Tombol media di keyboard dan headset mengendalikan Auralys dari aplikasi mana pun, selama Auralys punya antrean. Pintasan global Ctrl+Alt+Spasi dan tombol panah bisa dinyalakan di Pengaturan > Sistem.",
                  "Ikon di baki sistem dengan menu kontrol. Pilihan Tutup jendela ke baki sistem dan Jalankan saat Windows dimulai ada di Pengaturan > Sistem, keduanya mati secara bawaan.",
                  "Efek berbayang: latar aplikasi mengikuti warna sampul lagu yang sedang diputar. Pilih Mati, Lembut, atau Kuat di Pengaturan > Tampilan.",
                  "Mode ambient (tombol A di layar sedang diputar): tampilan penuh yang tenang dengan sampul besar, lirik besar, jam, dan kontrol yang menghilang sendiri. Layar tetap menyala selama musik main.",
                  "Palet perintah (Ctrl+K) untuk mencari halaman, pengaturan, aksi, playlist, dan lagu.",
                  "Lagu berikutnya mulai tanpa jeda. Di Pengaturan > Pemutar kamu bisa memilih crossfade 2 sampai 12 detik dan melewati hening di awal dan akhir lagu.",
                  "Volume antarlagu disamakan dengan aturan baru yang lebih keras (Agresif sebagai bawaan), dengan pembatas puncak supaya suara tidak pecah. Tingkatnya bisa diubah di Pengaturan > Pemutar.",
                  "Pencarian: tab Lagu tidak lagi memuat video, hasil teratas tidak diambil dari medley yang panjang, dan pencarian yang sama muncul seketika selama 5 menit.",
                  "Baris Lisensi di Tentang dihapus."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.7.0",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Tampilan baru yang bersih dan netral. Kertas sobekan, selotip, dan kartu miring sudah tidak ada. Warna hanya datang dari sampul lagu yang sedang diputar.",
                  "Tema Terang, Gelap, dan Ikuti sistem (mengikuti pengaturan Windows). Pilihan lamamu dipindahkan otomatis: Kertas menjadi Terang, Kaca menjadi Gelap.",
                  "Satu jenis huruf di seluruh aplikasi: Plus Jakarta Sans.",
                  "Kolom cari ada di bagian atas, bilah samping lebih ramping, dan bilah pemutar menempel di bawah.",
                  "Daftar lagu lebih rapat, dengan kolom Judul, Album, dan Durasi. Lagu yang sedang diputar ditandai dengan batang yang bergerak.",
                  "Tombol, sakelar, dan penggeser memakai warna tinta, bukan warna aksen. Pengaturan lebih singkat: keterangan yang tidak perlu dihapus."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.6.1",
            CollectionsKt.listOf(
               "Sinkron dengan HP: di Pengaturan > Cadangan ada tombol Sinkron. PC menampilkan kode QR, lalu Auralys di HP memindainya (Wi-Fi yang sama). Playlist, lagu disukai, album dan artis tersimpan, riwayat putar, dan pencarian digabung dua arah. Ada pratinjau sebelum penggabungan, tidak ada data yang dihapus, dan data PC dicadangkan otomatis."
            )
         ),
         TuplesKt.to(
            "Di versi 1.5.9",
            CollectionsKt.listOf(
               "Suara yang patah-patah sudah diperbaiki. Penyebabnya ketemu di pengurai AAC bawaan: tiap ada desis hi-hat atau simbal, ia menghasilkan sekitar 46 milidetik hening, dan frame yang memakai TNS (serangan drum) dibaca dengan filter yang hilang. Sekarang pengurainya sudah benar dan hasilnya dicocokkan dengan decoder pembanding."
            )
         ),
         TuplesKt.to(
            "Di versi 1.5.8",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Suara lebih stabil dan PC tidak lagi jadi berat jika sering ganti lagu: pemutar yang dulu kadang tertinggal berjalan di belakang sekarang selalu berhenti. Lagu lama berhenti seketika saat kamu memilih lagu lain.",
                  "Lagu yang pernah diputar langsung jalan dari cache tanpa internet. Unduhan lebih tahan banting (tidak menggantung, dicek lengkap, tidak bentrok), dan lagu berikutnya disiapkan lebih dulu, juga saat mode acak.",
                  "Lagu yang tidak bisa dimuat dilewati sendiri (paling banyak tiga berturut-turut), dan pesan error sekarang berbahasa Indonesia yang jelas. Tombol putar dan geser lagu hidup lagi setelah error atau setelah lagu terakhir selesai.",
                  "Equalizer tidak lagi berbunyi klik saat slidernya digeser, dan ada penyeimbang otomatis supaya suara tidak pecah.",
                  "Datamu lebih aman: disimpan dengan cara yang tahan listrik mati, ada cadangan otomatis, dan file yang rusak dipulihkan dengan pemberitahuan. Mengimpor cadangan sekarang bertanya dulu dan menyimpan salinan pengaman. Riwayat dengar menampung 15.000 putaran.",
                  "Hanya satu jendela Auralys: membuka yang kedua memunculkan yang sudah jalan. Saat Windows dimatikan, Auralys berusaha menyimpan datamu, dan jika berhenti karena Windows dimatikan, itu tidak lagi dianggap \"bermasalah\" yang membuat mode grafis naik sendiri.",
                  "Jaringan lebih andal: mengikuti pengaturan proxy Windows dan sertifikat antivirus yang memeriksa HTTPS, dan semua permintaan punya batas waktu.",
                  "Bilah putar kini tepat untuk semua lagu, slider volume tidak bisa menimbulkan error, kolom ketik di dialog langsung aktif (Spasi dan M tidak mengganggu saat mengetik), dan pintasan keyboard tidak aktif selama dialog atau menu terbuka. Alt+← atau Backspace untuk kembali.",
                  "Tombol ✕ di mode mini menyembunyikan jendela ke taskbar dan musik tetap main. Tab Pengaturan bisa digeser, layar pembuka bisa dilewati dengan klik, dan kembali ke halaman sebelumnya langsung menampilkannya di posisi yang sama.",
                  "Pencarian dan playlist panjang punya tombol Muat lebih banyak. Impor playlist melaporkan \"N dari M lagu cocok\" dan tidak batal jika kamu salah klik di luar dialog. Gambar kartu, Recap, dan QRIS disimpan di folder Gambar yang sebenarnya.",
                  "Pengaturan Unduh lagu yang disukai sekarang bekerja. Teks di Pengaturan diperbaiki, kontras tema Kertas lebih jelas, dan jendela yang diminimalkan beristirahat supaya lebih hemat daya."
               }
            )
         ),
         TuplesKt.to(
            "Di versi 1.5.7",
            CollectionsKt.listOf(
               "Tombol Lirik lebih cepat dan Lirik lebih lambat benar arahnya: lebih cepat menambah (+0,5 detik) dan lirik muncul lebih awal, lebih lambat mengurangi dan lirik muncul lebih akhir."
            )
         ),
         TuplesKt.to(
            "Di versi 1.5.6",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Jendela tidak lagi lebih besar dari layar: ukurannya menyesuaikan layarmu, dan tampilan mengecil otomatis di layar yang sempit. Bisa diatur di Pengaturan > Tampilan > Ukuran tampilan, atau dengan Ctrl dan + atau -.",
                  "Perbaikan untuk jendela yang tidak muncul di sebagian PC (aplikasi jalan, tapi tampilannya tidak kelihatan).",
                  "Jika Auralys sempat bermasalah waktu dibuka, di pembukaan berikutnya ia pindah sendiri ke mode grafis yang lebih kompatibel. Bisa juga dipilih manual di Pengaturan > Tampilan > Mode grafis.",
                  "Tombol kecilkan, besarkan, dan tutup sekarang bergaya Windows, di pojok kanan atas.",
                  "Pemberitahuan jika ada versi baru: Auralys memeriksa halaman unduhan saat dibuka, dan ada tombol Cek pembaruan di Tentang.",
                  "Suara lebih stabil di PC yang lemah: penyangga suara lebih besar, dan jika suara sempat putus-putus berkali-kali Auralys pindah sendiri ke mode yang lebih ringan.",
                  "Catatan kerusakan lebih lengkap supaya masalah yang membuat Auralys menutup sendiri lebih mudah dilacak."
               }
            )
         ),
         TuplesKt.to(
            "Versi sebelumnya",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Lirik dari banyak sumber (BetterLyrics, LyricsPlus, LrcLib, Unison, KuGou) yang dicocokkan dengan lagunya.",
                  "Impor playlist Spotify lebih dari 100 lagu.",
                  "Mode Kinerja (Penuh, Seimbang, Ringan), dipilih otomatis sesuai spesifikasi PC.",
                  "Impor playlist Apple Music, Recap, dan lirik di mode mini.",
                  "Layar pembuka animasi, gaya suara (Sped up, Slowed + reverb, Nightcore, Lo-fi, 8D, Konser), kartu lagu untuk dibagikan, dan pintasan keyboard."
               }
            )
         ),
         TuplesKt.to(
            "Sejak versi awal",
            CollectionsKt.listOf(
               new java.lang.String[]{
                  "Dua tema, terang dan gelap (dulu bernama Kertas dan Kaca).",
                  "Pustaka, playlist buatan sendiri, Jelajahi, Statistik, dan unduhan offline.",
                  "Lirik berjalan dengan sapuan per kata, equalizer 10 pita, timer tidur."
               }
            )
         )
      }
   )

private fun brandIcon(name: String, path: String): ImageVector {
   return Builder.addPath-oIyEayM$default(
         new Builder(name, Dp.constructor-impl((float)24), Dp.constructor-impl((float)24), 24.0F, 24.0F, 0L, 0, false, 224, null),
         new PathParser().parsePathString(path).toNodes(),
         0,
         null,
         (new SolidColor(Color.Companion.getWhite-0d7_KjU(), null)) as Brush,
         0.0F,
         null,
         0.0F,
         0.0F,
         0,
         0,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         16374,
         null
      )
      .build();
}

private fun openUrl(url: String) {
   try {
      Desktop.getDesktop().browse(new URI(url));
      val var5: Any = Result.constructor-impl(Unit.INSTANCE);
   } catch (var3: java.lang.Throwable) {
      val var1: Any = Result.constructor-impl(ResultKt.createFailure(var3));
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2040187951, startOffset = 5346, endOffset = 9584)
private fun BannerVideo(modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(2040187951);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(BannerVideo)N(modifier)115@5613L47,116@5677L66,118@5878L66,119@5995L194,119@5974L215,127@6220L3200,127@6194L3226,188@9452L13,188@9425L157:About.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((var3 and 1) != 0) {
      `$dirty` = `$changed` or 6;
   } else if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(modifier)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if ((var3 and 1) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2040187951, `$dirty`, -1, "com.auralys.desktop.BannerVideo (About.kt:109)");
      }

      if (Quality.INSTANCE.getLevel() >= 2) {
         `$composer`.startReplaceGroup(1157247271);
         ComposerKt.sourceInformation(`$composer`, "112@5561L13");
         BoxKt.Box(modifier, `$composer`, 14 and `$dirty`);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var89: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var89 != null) {
            var89.updateScope(AboutKt::BannerVideo$lambda$0);
         }

         return;
      }

      `$composer`.startReplaceGroup(1157289555);
      `$composer`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2115542526, "CC(remember):About.kt#9igjgp");
      val `propagateMinConstraints$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`propagateMinConstraints$iv` === Composer.Companion.getEmpty()) {
         val var63: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var63);
         var10000 = var63;
      } else {
         var10000 = `propagateMinConstraints$iv`;
      }

      val `size$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2115544593, "CC(remember):About.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var70: Any = SnapshotStateKt.mutableStateOf$default(IntSize.box-impl(IntSize.Companion.getZero-YbymL2g()), null, 2, null);
         `$composer`.updateRememberedValue(var70);
         var10000 = var70;
      } else {
         var10000 = `it$ivx`;
      }

      val `settled$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2115551025, "CC(remember):About.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var76: Any = SnapshotStateKt.mutableStateOf$default(IntSize.box-impl(IntSize.Companion.getZero-YbymL2g()), null, 2, null);
         `$composer`.updateRememberedValue(var76);
         var10000 = var76;
      } else {
         var10000 = `it$ivxx`;
      }

      val var45: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = IntSize.box-impl(BannerVideo$lambda$5(`settled$delegate`));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2115554897, "CC(remember):About.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      var var91: Any;
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         var91 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var45, `settled$delegate`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$settled$delegate = `$settled$delegate`;
               this.$size$delegate = `$size$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (IntSize.equals-impl0(AboutKt.access$BannerVideo$lambda$8(this.$settled$delegate), IntSize.Companion.getZero-YbymL2g())) {
                        AboutKt.access$BannerVideo$lambda$9(this.$settled$delegate, AboutKt.access$BannerVideo$lambda$5(this.$size$delegate));
                        return Unit.INSTANCE;
                     }

                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     if (DelayKt.delay(450L, var10001) === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               AboutKt.access$BannerVideo$lambda$9(this.$settled$delegate, AboutKt.access$BannerVideo$lambda$5(this.$size$delegate));
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$settled$delegate, this.$size$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var91);
         var91 = var91;
      } else {
         var91 = `it$ivxx`;
      }

      val var46: Function2 = var91 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var46, `$composer`, 0);
      var10000 = IntSize.box-impl(BannerVideo$lambda$8(var45));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2115565103, "CC(remember):About.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         var91 = AboutKt::BannerVideo$lambda$11$0;
         `$composer`.updateRememberedValue(var91);
         var91 = var91;
      } else {
         var91 = `it$ivxx`;
      }

      val var47: Function1 = var91 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var47, `$composer`, 48);
      var10000 = modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2115665340, "CC(remember):About.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         var91 = AboutKt::BannerVideo$lambda$12$0;
         var10000 = modifier;
         `$composer`.updateRememberedValue(var91);
         var91 = var91;
      } else {
         var91 = `it$ivxx`;
      }

      val var48: Function1 = var91 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var49: Modifier = OnRemeasuredModifierKt.onSizeChanged((Modifier)var10000, var48);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var80: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var49);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var80, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$BannerVideo_u24lambda_u2413`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 391121131, "C:About.kt#31dvcs");
      val var36: ImageBitmap = BannerVideo$lambda$2(`size$delegate`);
      if (var36 == null) {
         `$composer`.startReplaceGroup(391127856);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(391127857);
         ComposerKt.sourceInformation(`$composer`, "*189@9490L84");
         ImageKt.Image-5h-nEew(
            var36,
            null,
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            null,
            ContentScale.Companion.getCrop(),
            0.0F,
            null,
            0,
            `$composer`,
            25008,
            232
         );
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var90: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var90 != null) {
      var90.updateScope(AboutKt::BannerVideo$lambda$14);
   }
}

public fun videoDisposeTest() {
   System.setProperty("auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-videotest-${System.nanoTime()}").getPath());
   val `mounted$delegate`: MutableState = SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
   val scene: ImageComposeScene = new ImageComposeScene(
      900,
      500,
      DensityKt.Density$default(1.0F, 0.0F, 2, null),
      null,
      ComposableLambdaKt.composableLambdaInstance(-283359241, true, AboutKt::videoDisposeTest$lambda$2) as Function2,
      8,
      null
   );
   val t0: Long = System.nanoTime();
   System.out.println("[test] mounted, rendering for 3s");
   var var4: Byte = 45;

   for (int var5 = 0; var5 < var4; var5++) {
      scene.render(System.nanoTime() - t0);
      Thread.sleep(66L);
   }

   System.out.println("[test] unmounting (this is what leaving Tentang does)");
   videoDisposeTest$lambda$1(`mounted$delegate`, false);
   var4 = 45;

   for (int var9 = 0; var9 < var4; var9++) {
      scene.render(System.nanoTime() - t0);
      Thread.sleep(66L);
   }

   System.out.println("[test] done — ticks should have stopped right after 'disposing' printed above");
   System.exit(0);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -259344237, startOffset = 10873, endOffset = 16357)
public fun AboutPage() {
   `$composer` = `$composer`.startRestartGroup(-259344237);
   ComposerKt.sourceInformation(`$composer`, "C(AboutPage)219@10916L7,220@10953L7,221@10977L30,222@11024L24,223@11053L5302:About.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-259344237, `$changed`, -1, "com.auralys.desktop.AboutPage (About.kt:218)");
      }

      val player: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `verticalArrangement$iv`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `verticalArrangement$iv` as Skin;
      val `taps$delegate`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `horizontalAlignment$iv`: Any = `$composer`.consume(`taps$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var137: PlayerController = `horizontalAlignment$iv` as PlayerController;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -121705231, "CC(remember):About.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var153: Any = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
         `$composer`.updateRememberedValue(var153);
         var10000 = var153;
      } else {
         var10000 = `$composer$iv`;
      }

      val var139: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 773894976, "CC(rememberCoroutineScope)N(getContext)763@35102L68:Effects.kt#9igjgp");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 683736516, "CC(remember):Effects.kt#9igjgp");
      val `measurePolicy$iv$iv`: Any = `$composer`.rememberedValue();
      if (`measurePolicy$iv$iv` === Composer.Companion.getEmpty()) {
         val var157: Any = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE as CoroutineContext, `$composer`);
         `$composer`.updateRememberedValue(var157);
         var10000 = var157;
      } else {
         var10000 = `measurePolicy$iv$iv`;
      }

      val `compositeKeyHash$iv$iv`: CoroutineScope = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var142: Modifier = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      `verticalArrangement$iv` = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)20)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var155: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         (Vertical)`verticalArrangement$iv`, Alignment.Companion.getStart(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3
      );
      val var156: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val var159: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var142);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and var156 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var155, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var159, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 54 shr 6;
      val `$this$AboutPage_u24lambda_u243`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         1415433768,
         "C226@11263L886,242@12252L2362,286@14624L39,287@14703L45,287@14672L356,293@15127L60,293@15113L115,294@15237L710,312@15988L45,312@15957L392:About.kt#31dvcs"
      );
      var var161: Modifier = BackgroundKt.background$default(
         ClipKt.clip(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)24)) as Shape
         ),
         Companion.linearGradient-mHitzGk$default(
            Brush.Companion,
            CollectionsKt.listOf(
               new Color[]{
                  Color.box-impl(Brand.INSTANCE.getNavy900-0d7_KjU()),
                  Color.box-impl(Brand.INSTANCE.getNavy700-0d7_KjU()),
                  Color.box-impl(Brand.INSTANCE.getBlue600-0d7_KjU())
               }
            ),
            0L,
            0L,
            0,
            14,
            null
         ),
         null,
         0.0F,
         6,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      var `$composer$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `compositeKeyHash$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `localMap$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var161);
      var `materialized$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$composer$iv$iv$iv`: Int = 6 or 896 and `$composer$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`materialized$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var var56: Int = 14 and `$composer$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var var59: Int = 6 or 112 and 0 shr 6;
      var `$composerx`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1661536283, "C227@11473L151,227@11438L186,231@11637L502:About.kt#31dvcs");
      var10000 = `$composerx`.matchParentSize(Modifier.Companion as Modifier);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -500589946, "CC(remember):About.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var434: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         var434 = AboutKt::AboutPage$lambda$3$0$0$0;
         `$composer`.updateRememberedValue(var434);
         var434 = var434;
      } else {
         var434 = `it$ivx`;
      }

      val `verticalArrangement$ivx`: Function1 = var434 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var10000, `verticalArrangement$ivx`, `$composer`, 48);
      val var314: Modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24));
      val var269: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), var269, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `measurePolicy$iv$ivx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `$i$f$Layoutx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `compositeKeyHash$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var314);
      val `localMap$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `factory$iv$iv$ivx`: Int = 6 or 896 and `measurePolicy$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`localMap$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      val `$changed$iv$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$ivx`, `$i$f$Layoutx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$changed$iv$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$this$Layout_u24lambda_u240$iv$ivx`: Int = 14 and `factory$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$composer$ivx`: Int = 6 or 112 and 390 shr 6;
      val `$changedxx`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1989780743, "C232@11738L27,232@11732L67,233@11816L29,234@11862L263:About.kt#31dvcs");
      ImageKt.Image(
         PainterResources_desktopKt.painterResource("logo.png", `$composer`, 6),
         "Auralys",
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)68)),
         null,
         null,
         0.0F,
         null,
         `$composer`,
         432 or Painter.$stable,
         120
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)), `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var361: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$composer$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `$i$f$Layoutxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `compositeKeyHash$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `localMap$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var361);
      val `materialized$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$composer$iv$iv$ivx`: Int = 6 or 896 and `$composer$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`materialized$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      val `$i$f$ReusableComposeNodex`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$i$f$ReusableComposeNodex`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$i$f$ReusableComposeNodex`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$i$f$ReusableComposeNodex`, `$i$f$Layoutxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$i$f$ReusableComposeNodex`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$i$f$ReusableComposeNodex`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val var113: Int = 14 and `$composer$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val var116: Int = 6 or 112 and 0 shr 6;
      val `$composerxx`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1994043934, "C235@11891L56,236@11968L139:About.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Auralys",
         null,
         Color.Companion.getWhite-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getHeadline(),
         `$composer`,
         390,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "Versi 1.9.7 untuk Windows",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         432,
         0,
         131064
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var161 = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)420)),
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)24)) as Shape
         ),
         skin.getBg-0d7_KjU(),
         null,
         2,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `measurePolicy$ivx` = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      `$composer$iv$iv` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `compositeKeyHash$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `localMap$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, var161);
      `materialized$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$composer$iv$iv$iv` = 6 or 896 and `$composer$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`materialized$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var56 = 14 and `$composer$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var59 = 6 or 112 and 0 shr 6;
      `$composerx` = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1197615675, "C243@12362L35,245@12441L294,252@12748L1856:About.kt#31dvcs");
      BannerVideo(SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$composer`, 6, 0);
      val fade: Long = skin.getBg-0d7_KjU();
      BoxKt.Box(
         BackgroundKt.background$default(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Companion.verticalGradient-8A-3gB4$default(
               Brush.Companion,
               new Pair[]{
                  TuplesKt.to(0.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
                  TuplesKt.to(0.38F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
                  TuplesKt.to(0.72F, Color.box-impl(Color.copy-wmQWz5c$default(fade, 0.85F, 0.0F, 0.0F, 0.0F, 14, null))),
                  TuplesKt.to(0.92F, Color.box-impl(fade)),
                  TuplesKt.to(1.0F, Color.box-impl(fade))
               },
               0.0F,
               0.0F,
               0,
               14,
               null
            ),
            null,
            0.0F,
            6,
            null
         ),
         `$composer`,
         0
      );
      val var278: Modifier = PaddingKt.padding-qDBjuR0$default(
         PaddingKt.padding-VpY3zN4$default(
            SizeKt.fillMaxWidth$default(`$composerx`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomStart()), 0.0F, 1, null),
            Dp.constructor-impl((float)22),
            0.0F,
            2,
            null
         ),
         0.0F,
         0.0F,
         0.0F,
         Dp.constructor-impl((float)6),
         7,
         null
      );
      var `it$ivxx`: Any = Alignment.Companion.getBottom();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `horizontalAlignment$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), (androidx.compose.ui.Alignment.Vertical)`it$ivxx`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val var336: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var278);
      val `materialized$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val var347: Int = 6 or 896 and var336 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`materialized$iv$ivxxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxx`, `horizontalAlignment$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxx`, `localMap$iv$ivxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier());
      val var86: Int = 14 and var347 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val var89: Int = 6 or 112 and 384 shr 6;
      val var359: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -1180855188, "C253@12913L179,257@13135L1129,257@13121L1184,280@14349L34,279@14322L268:About.kt#31dvcs"
      );
      val var366: Modifier = RowScope.weight$default(var359, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivxxxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val var388: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var366);
      val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val var393: Int = 6 or 896 and var388 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxx`, `measurePolicy$ivxxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxx`, `localMap$iv$ivxxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxx`, `compositeKeyHash$iv$ivxxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxxx`, `materialized$iv$ivxxxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and var393 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val var398: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1475873428, "C254@12963L35,255@13019L55:About.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "DAPZ.DEV", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getDisplay(), `$composer`, 6, 0, 131070
      );
      TextKt.Text-Nvy7gAk(
         "Pengembang",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2040124435, "CC(remember):About.kt#9igjgp");
      val `invalid$iv`: Boolean = ((var89 and 14 xor 6) > 4 && `$composer`.changed(var359) || (var89 and 6) == 4) or `$composer`.changedInstance(var137);
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxxx`;
      } else {
         val `value$iv`: Any = AboutKt::AboutPage$lambda$3$1$0$1$0;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      }

      val var383: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ImageKt.Image(
         PainterResources_desktopKt.painterResource("dapz_avatar.png", `$composer`, 6),
         "DAPZ.DEV",
         ClipKt.clip(
            PaddingKt.padding-3ABfNKs(
               BorderKt.border-xT4_qwU(
                  SizeKt.size-3ABfNKs(
                     Modifier.Companion.then(MotionKt.rememberTouch(var383, false, 1.05F, 0.93F, null, `$composer`, 3456, 18).getModifier()),
                     Dp.constructor-impl((float)104)
                  ),
                  Dp.constructor-impl((float)3),
                  skin.getBg-0d7_KjU(),
                  RoundedCornerShapeKt.getCircleShape() as Shape
               ),
               Dp.constructor-impl((float)3)
            ),
            RoundedCornerShapeKt.getCircleShape() as Shape
         ),
         null,
         ContentScale.Companion.getCrop(),
         0.0F,
         null,
         `$composer`,
         24624 or Painter.$stable,
         104
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         "Media sosial", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      var161 = PaddingKt.padding-VpY3zN4$default(
         SurfacesKt.surface(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            54,
            12
         ),
         0.0F,
         Dp.constructor-impl((float)4),
         1,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivx` = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      `$composer$iv$iv` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `compositeKeyHash$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `localMap$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, var161);
      `materialized$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$composer$iv$iv$iv` = 6 or 896 and `$composer$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`materialized$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var56 = 14 and `$composer$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var59 = 6 or 112 and 0 shr 6;
      val var261: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1862614753, "C288@14856L39,288@14789L106,289@14970L48,289@14908L110:About.kt#31dvcs");
      var10000 = "Telegram  ·  @ryuzinetshh";
      var434 = TelegramIcon;
      var var440: Boolean = true;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1168461050, "CC(remember):About.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      var var10003: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var72: Function0 = AboutKt::AboutPage$lambda$3$2$0$0;
         var10000 = "Telegram  ·  @ryuzinetshh";
         var440 = true;
         `$composer`.updateRememberedValue(var72);
         var10003 = var72;
      } else {
         var10003 = `it$ivx`;
      }

      var `modifier$iv$iv`: Function0 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LinkRow((java.lang.String)var10000, (ImageVector)var434, var440, `modifier$iv$iv`, `$composer`, 3510);
      var10000 = "TikTok  ·  @dappxml29";
      var434 = TikTokIcon;
      var440 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1168457393, "CC(remember):About.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var327: Function0 = AboutKt::AboutPage$lambda$3$2$1$0;
         var10000 = "TikTok  ·  @dappxml29";
         var440 = false;
         `$composer`.updateRememberedValue(var327);
         var10003 = var327;
      } else {
         var10003 = `it$ivx`;
      }

      `modifier$iv$iv` = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LinkRow((java.lang.String)var10000, (ImageVector)var434, var440, `modifier$iv$iv`, `$composer`, 3510);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1431252709, "CC(remember):About.kt#9igjgp");
      val `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxx` === Composer.Companion.getEmpty()) {
         val var208: Any = AboutKt::AboutPage$lambda$3$3$0;
         `$composer`.updateRememberedValue(var208);
         var10000 = var208;
      } else {
         var10000 = `it$ivxxxx`;
      }

      val var176: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var180: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)64))
                  .then(MotionKt.rememberTouch(var176, false, 1.01F, 0.98F, null, `$composer`, 3462, 18).getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape
            ),
            skin.getInk-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)24),
         0.0F,
         2,
         null
      );
      val var184: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `measurePolicy$ivxxxxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), var184, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      var var215: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var180);
      var `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var var238: Int = 6 or 896 and var215 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxx`);
      } else {
         `$composer`.useNode();
      }

      var `$this$Layout_u24lambda_u240$iv$ivxxxxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `measurePolicy$ivxxxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `localMap$iv$ivxxxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `compositeKeyHash$iv$ivxxxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `materialized$iv$ivxxxxxx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivxx`: Int = 14 and var238 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      var `$changedxxxx`: Int = 6 or 112 and 384 shr 6;
      val var264: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1395431982, "C304@15581L86,305@15680L29,306@15722L215:About.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         FavoriteKt.getFavorite(Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)),
         skin.getOnInk-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivxxxxxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      `compositeKeyHash$iv$ivxx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
      val var346: Function0 = ComposeUiNode.Companion.getConstructor();
      val var349: Int = 6 or 896 and `compositeKeyHash$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var346);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxxxxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxxx`, `measurePolicy$ivxxxxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxxx`, `localMap$iv$ivxxxxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxxx`, `compositeKeyHash$iv$ivxxxxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxxx`, `materialized$iv$ivxxxxxxx`, ComposeUiNode.Companion.getSetModifier()
      );
      val var355: Int = 14 and var349 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val var358: Int = 6 or 112 and 0 shr 6;
      val var363: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -450363440, "C307@15747L57,308@15821L102:About.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Traktir kopi",
         null,
         skin.getOnInk-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getTitle(),
         `$composer`,
         6,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "Dukung admin dengan nominal berapa pun",
         null,
         Color.copy-wmQWz5c$default(skin.getOnInk-0d7_KjU(), 0.8F, 0.0F, 0.0F, 0.0F, 14, null),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var183: Modifier = PaddingKt.padding-VpY3zN4$default(
         SurfacesKt.surface(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            54,
            12
         ),
         0.0F,
         Dp.constructor-impl((float)4),
         1,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivxxxxxx` = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      var215 = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxxxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxxxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxxxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var183);
      `factory$iv$iv$ivxxx` = ComposeUiNode.Companion.getConstructor();
      var238 = 6 or 896 and var215 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxx`);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivxxxxxx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `measurePolicy$ivxxxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `localMap$iv$ivxxxxxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `compositeKeyHash$iv$ivxxxxxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxxxx`, `materialized$iv$ivxxxxxxxx`, ComposeUiNode.Companion.getSetModifier()
      );
      `$changed$ivxx` = 14 and var238 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      `$changedxxxx` = 6 or 112 and 0 shr 6;
      val var265: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1062466460, "C313@16142L62,313@16074L130,314@16290L49,314@16217L122:About.kt#31dvcs");
      var10000 = "Catatan rilis";
      var434 = NewReleasesKt.getNewReleases(Rounded.INSTANCE);
      var440 = true;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1419744460, "CC(remember):About.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         `modifier$iv$iv` = AboutKt::AboutPage$lambda$3$5$0$0;
         var10000 = "Catatan rilis";
         var440 = true;
         `$composer`.updateRememberedValue(`modifier$iv$iv`);
         var10003 = `modifier$iv$iv`;
      } else {
         var10003 = `it$ivxx`;
      }

      val var334: Function0 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LinkRow((java.lang.String)var10000, (ImageVector)var434, var440, var334, `$composer`, 3462);
      var10000 = "Cek pembaruan";
      var434 = SystemUpdateAltKt.getSystemUpdateAlt(Rounded.INSTANCE);
      var440 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1419739737, "CC(remember):About.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`compositeKeyHash$iv$iv`);
      `it$ivxx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10003 = `it$ivxx`;
      } else {
         `modifier$iv$iv` = AboutKt::AboutPage$lambda$3$5$1$0;
         var10000 = "Cek pembaruan";
         var440 = false;
         `$composer`.updateRememberedValue(`modifier$iv$iv`);
         var10003 = `modifier$iv$iv`;
      }

      val var335: Function0 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LinkRow((java.lang.String)var10000, (ImageVector)var434, var440, var335, `$composer`, 390);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var136: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var136 != null) {
      var136.updateScope(AboutKt::AboutPage$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 817902188, startOffset = 16379, endOffset = 17114)
private fun LinkRow(label: String, icon: ImageVector, divider: Boolean, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(817902188);
   ComposerKt.sourceInformation(`$composer`, "C(LinkRow)N(label,icon,divider,onClick)321@16491L7,322@16515L43,323@16563L549:About.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(label)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(icon)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(817902188, `$dirty`, -1, "com.auralys.desktop.LinkRow (About.kt:320)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var73: Touch = MotionKt.rememberTouch(onClick, false, 0.0F, 0.995F, null, `$composer`, 3072 or 14 and `$dirty` shr 9, 22);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LinkRow_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -995623725, "C324@16580L414:About.kt#31dvcs");
      val var77: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)56))
               .then(var73.getModifier()),
            if (var73.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)20),
         0.0F,
         2,
         null
      );
      val `verticalAlignment$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var77);
      val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$LinkRow_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1142694169, "C328@16834L67,329@16914L29,330@16956L28:About.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         icon,
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)),
         skin.getText-0d7_KjU(),
         `$composer`,
         432 or 14 and `$dirty` shr 3,
         0
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)16)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         label, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 14 and `$dirty`, 0, 131070
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (divider) {
         `$composer`.startReplaceGroup(-1694671364);
         ComposerKt.sourceInformation(`$composer`, "332@17016L90");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(
                     PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)58), 0.0F, 0.0F, 0.0F, 14, null),
                     0.0F,
                     1,
                     null
                  ),
                  Dp.constructor-impl((float)1)
               ),
               skin.getHairline-0d7_KjU(),
               null,
               2,
               null
            ),
            `$composer`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-995118240);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var89: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var89 != null) {
      var89.updateScope(AboutKt::LinkRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1900057972, startOffset = 17205, endOffset = 19440)
public fun SupportDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1900057972);
   ComposerKt.sourceInformation(`$composer`, "C(SupportDialog)N(dismiss)340@17271L7,341@17292L78,342@17388L36,343@17429L2009:About.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1900057972, `$dirty`, -1, "com.auralys.desktop.SupportDialog (About.kt:339)");
      }

      val qr: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `horizontalAlignment$iv`: Any = `$composer`.consume(qr);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `horizontalAlignment$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 594613154, "CC(remember):About.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var92: Any = ImageIO.read(Engine.class.getResourceAsStream("/qris.png"));
         `$composer`.updateRememberedValue(var92);
         var10000 = var92;
      } else {
         var10000 = `$composer$iv`;
      }

      val bitmap: BufferedImage = var10000 as BufferedImage;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 594616184, "CC(remember):About.kt#9igjgp");
      val var87: Boolean = `$composer`.changed(bitmap);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var87 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val `modifier$iv$iv`: Any = toComposeImage(bitmap);
         `$composer`.updateRememberedValue(`modifier$iv$iv`);
         var10000 = `modifier$iv$iv`;
      }

      val var78: ImageBitmap = var10000 as ImageBitmap;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var81: Modifier = SizeKt.widthIn-VpY3zN4$default(
         PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)), 0.0F, Dp.constructor-impl((float)420), 1, null
      );
      `horizontalAlignment$iv` = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var95: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), (Horizontal)`horizontalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var81);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var95, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 390 shr 6;
      val `$this$SupportDialog_u24lambda_u242`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -295942458,
         "C344@17545L41,345@17595L30,346@17634L299,349@17942L30,350@17981L58,351@18048L35,352@18092L238,356@18339L30,357@18378L815,370@19202L160,371@19371L30,372@19410L22:About.kt#31dvcs"
      );
      TextKt.Text-Nvy7gAk(
         "Dukung Auralys", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
      var var99: Modifier = PaddingKt.padding-3ABfNKs(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)280)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)22)) as Shape
            ),
            Color.Companion.getWhite-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)14)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      var `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var99);
      var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SupportDialog_u24lambda_u242_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -772900550, "C347@17746L177:About.kt#31dvcs");
      ImageKt.Image(
         BitmapPainterKt.BitmapPainter-QZhYCtY$default(var78, 0L, 0L, FilterQuality.Companion.getNone-f-v9h1I(), 6, null) as Painter,
         "QRIS",
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         ContentScale.Companion.getFit(),
         0.0F,
         null,
         `$composer`,
         25008 or BitmapPainter.$stable,
         104
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         "Nama merchant",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "DAPSTORE", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      TextKt.Text-Nvy7gAk(
         "Pindai dengan e-wallet atau m-banking yang mendukung QRIS. Nominal bebas diisi sendiri.",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)8), 0.0F, 0.0F, 13, null),
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         54,
         0,
         130040
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)16)), `$composer`, 6);
      var99 = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val var114: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      `measurePolicy$ivx` = RowKt.rowMeasurePolicy(var114, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      `$changed$iv$ivx` = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, var99);
      `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivx` = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivx` = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 54 shr 6;
      val var141: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 887123460, "C358@18494L349,358@18474L402,365@18910L225,365@18889L294:About.kt#31dvcs");
      var10000 = "Simpan QRIS";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1414090487, "CC(remember):About.kt#9igjgp");
      val `invalid$ivx`: Boolean = ((`$changedxx` and 14 xor 6) > 4 && `$composer`.changed(var141) || (`$changedxx` and 6) == 4) or `$composer`.changedInstance(
         bitmap
      );
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      var var170: Any;
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var170 = `it$ivxx`;
      } else {
         var170 = AboutKt::SupportDialog$lambda$2$1$0$0;
         var10000 = "Simpan QRIS";
         `$composer`.updateRememberedValue(var170);
         var170 = var170;
      }

      val var73: Function0 = var170 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(
         (java.lang.String)var10000,
         var73,
         RowScope.weight$default(var141, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         null,
         false,
         false,
         false,
         `$composer`,
         6,
         120
      );
      val var154: Modifier = RowScope.weight$default(var141, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      var10000 = "Salin gambar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1414103675, "CC(remember):About.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(bitmap);
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var170 = `it$ivxxx`;
      } else {
         var170 = AboutKt::SupportDialog$lambda$2$1$1$0;
         var10000 = "Salin gambar";
         `$composer`.updateRememberedValue(var170);
         var170 = var170;
      }

      val var143: Function0 = var170 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill((java.lang.String)var10000, var143, var154, null, true, false, false, `$composer`, 24582, 104);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         "Sukarela. Semua fitur Auralys tetap gratis.",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)14), 0.0F, 0.0F, 13, null),
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         54,
         0,
         130040
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
      WidgetsKt.Pill("Tutup", dismiss, null, null, false, false, false, `$composer`, 6 or 112 and `$dirty` shl 3, 124);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var169: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var169 != null) {
      var169.updateScope(AboutKt::SupportDialog$lambda$3);
   }
}

private fun BufferedImage.toComposeImage(): ImageBitmap {
   val bytes: ByteArray = new byte[`$this$toComposeImage`.getWidth() * `$this$toComposeImage`.getHeight() * 4];
   ByteBuffer.wrap(bytes)
      .order(ByteOrder.LITTLE_ENDIAN)
      .asIntBuffer()
      .put(
         `$this$toComposeImage`.getRGB(0, 0, `$this$toComposeImage`.getWidth(), `$this$toComposeImage`.getHeight(), null, 0, `$this$toComposeImage`.getWidth())
      );
   return SkiaImageAsset_skikoKt.toComposeImageBitmap(
      Image.Companion
         .makeRaster(
            new ImageInfo(`$this$toComposeImage`.getWidth(), `$this$toComposeImage`.getHeight(), ColorType.BGRA_8888, ColorAlphaType.UNPREMUL),
            bytes,
            `$this$toComposeImage`.getWidth() * 4
         )
   );
}

private fun scaledQr(src: BufferedImage): BufferedImage {
   val out: BufferedImage = new BufferedImage(1200, 1200, 2);
   val g: Graphics2D = out.createGraphics();
   g.setColor(java.awt.Color.WHITE);
   g.fillRect(0, 0, 1200, 1200);
   g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
   g.drawImage(
      src, (1200 - (int)((float)1200 * 0.88F)) / 2, (1200 - (int)((float)1200 * 0.88F)) / 2, (int)((float)1200 * 0.88F), (int)((float)1200 * 0.88F), null
   );
   g.dispose();
   return out;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 11153679, startOffset = 20486, endOffset = 21384)
public fun ChangelogDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(11153679);
   ComposerKt.sourceInformation(`$composer`, "C(ChangelogDialog)N(dismiss)399@20554L7,400@20566L816:About.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(11153679, `$dirty`, -1, "com.auralys.desktop.ChangelogDialog (About.kt:398)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var84: Modifier = SizeKt.widthIn-VpY3zN4$default(
         PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)26)), 0.0F, Dp.constructor-impl((float)520), 1, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var84);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$ChangelogDialog_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -1021890144, "C401@20630L40,402@20679L136,403@20878L21,403@20824L393,409@21226L30,410@21265L111:About.kt#31dvcs"
      );
      TextKt.Text-Nvy7gAk(
         "Catatan rilis", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      TextKt.Text-Nvy7gAk(
         "Auralys untuk Windows 1.9.7",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)2), 0.0F, Dp.constructor-impl((float)12), 5, null),
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         48,
         0,
         131064
      );
      var var90: Modifier = ScrollKt.verticalScroll$default(
         SizeKt.heightIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)360), 1, null),
         ScrollKt.rememberScrollState(0, `$composer`, 0, 1),
         false,
         null,
         false,
         14,
         null
      );
      val var100: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var100, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      var `$changed$iv$ivx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var90);
      var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var `$changedxx`: Int = 6 or 112 and 48 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$ChangelogDialog_u24lambda_u240_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1693989649, "C:About.kt#31dvcs");
      `$composer`.startReplaceGroup(-608833846);
      ComposerKt.sourceInformation(`$composer`, "*405@21020L70");

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val title: java.lang.String = (`element$iv` as Pair).component1() as java.lang.String;
         val items: java.util.List = (`element$iv` as Pair).component2() as java.util.List;
         TextKt.Text-Nvy7gAk(
            title,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)10), 0.0F, 0.0F, 13, null),
            0L,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            T.INSTANCE.getTitle(),
            `$composerx`,
            48,
            0,
            131068
         );
         `$composerx`.startReplaceGroup(-608829613);
         ComposerKt.sourceInformation(`$composerx`, "*406@21123L68");

         val var121: java.lang.Iterable;
         for (Object element$ivx : var121) {
            TextKt.Text-Nvy7gAk(
               "•  ${`element$ivx` as java.lang.String}",
               null,
               Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               null,
               0L,
               0,
               false,
               0,
               0,
               null,
               T.INSTANCE.getBody(),
               `$composerx`,
               0,
               0,
               131066
            );
         }

         `$composerx`.endReplaceGroup();
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)18)), `$composer`, 6);
      var90 = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val var102: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.getEnd();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      `measurePolicy$ivx` = RowKt.rowMeasurePolicy(var102, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      `$changed$iv$ivx` = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, var90);
      `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivx` = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivxx` = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 54 shr 6;
      val var119: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2064341545, "C410@21337L37:About.kt#31dvcs");
      WidgetsKt.Pill("Tutup", dismiss, null, null, true, false, false, `$composer`, 24582 or 112 and `$dirty` shl 3, 108);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var129: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var129 != null) {
      var129.updateScope(AboutKt::ChangelogDialog$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1150844299, startOffset = 21544, endOffset = 22978)
public fun LicensesDialog(dismiss: () -> Unit) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
   //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
   //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
   //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
   //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
   //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
   //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.<init>(InvocationExprent.java:136)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:490)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:134)
   //
   // Bytecode:
   // 000: aload 0
   // 001: ldc_w "dismiss"
   // 004: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 007: aload 1
   // 008: ldc_w -1150844299
   // 00b: invokeinterface androidx/compose/runtime/Composer.startRestartGroup (I)Landroidx/compose/runtime/Composer; 2
   // 010: astore 1
   // 011: aload 1
   // 012: ldc_w "C(LicensesDialog)N(dismiss)417@21611L7,418@21633L167,419@21805L1171:About.kt#31dvcs"
   // 015: invokestatic androidx/compose/runtime/ComposerKt.sourceInformation (Landroidx/compose/runtime/Composer;Ljava/lang/String;)V
   // 018: iload 2
   // 019: istore 3
   // 01a: iload 2
   // 01b: bipush 6
   // 01d: iand
   // 01e: ifne 033
   // 021: iload 3
   // 022: aload 1
   // 023: aload 0
   // 024: invokeinterface androidx/compose/runtime/Composer.changedInstance (Ljava/lang/Object;)Z 2
   // 029: ifeq 030
   // 02c: bipush 4
   // 02d: goto 031
   // 030: bipush 2
   // 031: ior
   // 032: istore 3
   // 033: aload 1
   // 034: iload 3
   // 035: bipush 3
   // 036: iand
   // 037: bipush 2
   // 038: if_icmpeq 03f
   // 03b: bipush 1
   // 03c: goto 040
   // 03f: bipush 0
   // 040: iload 3
   // 041: bipush 1
   // 042: iand
   // 043: invokeinterface androidx/compose/runtime/Composer.shouldExecute (ZI)Z 3
   // 048: ifeq 83e
   // 04b: invokestatic androidx/compose/runtime/ComposerKt.isTraceInProgress ()Z
   // 04e: ifeq 05c
   // 051: ldc_w -1150844299
   // 054: iload 3
   // 055: bipush -1
   // 056: ldc_w "com.auralys.desktop.LicensesDialog (About.kt:416)"
   // 059: invokestatic androidx/compose/runtime/ComposerKt.traceEventStart (IIILjava/lang/String;)V
   // 05c: invokestatic com/auralys/desktop/SkinKt.getLocalSkin ()Landroidx/compose/runtime/ProvidableCompositionLocal;
   // 05f: checkcast androidx/compose/runtime/CompositionLocal
   // 062: astore 5
   // 064: aload 1
   // 065: astore 6
   // 067: bipush 0
   // 068: istore 7
   // 06a: bipush 0
   // 06b: istore 8
   // 06d: aload 6
   // 06f: ldc_w 2023513938
   // 072: ldc_w "CC(<get-current>):CompositionLocal.kt#9igjgp"
   // 075: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 078: aload 6
   // 07a: aload 5
   // 07c: invokeinterface androidx/compose/runtime/Composer.consume (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object; 2
   // 081: astore 9
   // 083: aload 6
   // 085: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 088: aload 9
   // 08a: checkcast com/auralys/desktop/Skin
   // 08d: astore 4
   // 08f: aload 1
   // 090: ldc_w 2140194044
   // 093: ldc "CC(remember):About.kt#9igjgp"
   // 095: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 098: aload 1
   // 099: astore 7
   // 09b: bipush 0
   // 09c: istore 8
   // 09e: bipush 0
   // 09f: istore 9
   // 0a1: aload 7
   // 0a3: invokeinterface androidx/compose/runtime/Composer.rememberedValue ()Ljava/lang/Object; 1
   // 0a8: astore 10
   // 0aa: bipush 0
   // 0ab: istore 11
   // 0ad: aload 10
   // 0af: getstatic androidx/compose/runtime/Composer.Companion Landroidx/compose/runtime/Composer$Companion;
   // 0b2: invokevirtual androidx/compose/runtime/Composer$Companion.getEmpty ()Ljava/lang/Object;
   // 0b5: if_acmpne 18d
   // 0b8: bipush 0
   // 0b9: istore 12
   // 0bb: nop
   // 0bc: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 0bf: pop
   // 0c0: bipush 0
   // 0c1: istore 13
   // 0c3: ldc_w com/auralys/desktop/Engine
   // 0c6: ldc_w "/licenses/OFL-PlusJakartaSans.txt"
   // 0c9: invokevirtual java/lang/Class.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
   // 0cc: dup
   // 0cd: ifnull 145
   // 0d0: astore 14
   // 0d2: getstatic kotlin/text/Charsets.UTF_8 Ljava/nio/charset/Charset;
   // 0d5: astore 15
   // 0d7: new java/io/InputStreamReader
   // 0da: dup
   // 0db: aload 14
   // 0dd: aload 15
   // 0df: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
   // 0e2: checkcast java/io/Reader
   // 0e5: astore 16
   // 0e7: sipush 8192
   // 0ea: istore 17
   // 0ec: aload 16
   // 0ee: instanceof java/io/BufferedReader
   // 0f1: ifeq 0fc
   // 0f4: aload 16
   // 0f6: checkcast java/io/BufferedReader
   // 0f9: goto 107
   // 0fc: new java/io/BufferedReader
   // 0ff: dup
   // 100: aload 16
   // 102: iload 17
   // 104: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;I)V
   // 107: checkcast java/io/Closeable
   // 10a: astore 14
   // 10c: aconst_null
   // 10d: astore 15
   // 10f: nop
   // 110: aload 14
   // 112: checkcast java/io/BufferedReader
   // 115: astore 16
   // 117: bipush 0
   // 118: istore 17
   // 11a: aload 16
   // 11c: checkcast java/io/Reader
   // 11f: invokestatic kotlin/io/TextStreamsKt.readText (Ljava/io/Reader;)Ljava/lang/String;
   // 122: astore 16
   // 124: aload 14
   // 126: aload 15
   // 128: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
   // 12b: aload 16
   // 12d: goto 147
   // 130: astore 17
   // 132: aload 17
   // 134: astore 15
   // 136: aload 17
   // 138: athrow
   // 139: astore 17
   // 13b: aload 14
   // 13d: aload 15
   // 13f: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
   // 142: aload 17
   // 144: athrow
   // 145: pop
   // 146: aconst_null
   // 147: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 14a: astore 13
   // 14c: goto 15f
   // 14f: astore 14
   // 151: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 154: pop
   // 155: aload 14
   // 157: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 15a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 15d: astore 13
   // 15f: aload 13
   // 161: astore 13
   // 163: aload 13
   // 165: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
   // 168: ifeq 16f
   // 16b: aconst_null
   // 16c: goto 171
   // 16f: aload 13
   // 171: checkcast java/lang/String
   // 174: dup
   // 175: ifnonnull 17c
   // 178: pop
   // 179: ldc_w ""
   // 17c: nop
   // 17d: astore 12
   // 17f: aload 7
   // 181: aload 12
   // 183: invokeinterface androidx/compose/runtime/Composer.updateRememberedValue (Ljava/lang/Object;)V 2
   // 188: aload 12
   // 18a: goto 18f
   // 18d: aload 10
   // 18f: nop
   // 190: nop
   // 191: checkcast java/lang/String
   // 194: astore 6
   // 196: aload 1
   // 197: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 19a: aload 6
   // 19c: astore 5
   // 19e: getstatic androidx/compose/ui/Modifier.Companion Landroidx/compose/ui/Modifier$Companion;
   // 1a1: checkcast androidx/compose/ui/Modifier
   // 1a4: bipush 26
   // 1a6: istore 6
   // 1a8: bipush 0
   // 1a9: istore 7
   // 1ab: iload 6
   // 1ad: i2f
   // 1ae: invokestatic androidx/compose/ui/unit/Dp.constructor-impl (F)F
   // 1b1: invokestatic androidx/compose/foundation/layout/PaddingKt.padding-3ABfNKs (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
   // 1b4: fconst_0
   // 1b5: sipush 560
   // 1b8: istore 6
   // 1ba: bipush 0
   // 1bb: istore 7
   // 1bd: iload 6
   // 1bf: i2f
   // 1c0: invokestatic androidx/compose/ui/unit/Dp.constructor-impl (F)F
   // 1c3: bipush 1
   // 1c4: aconst_null
   // 1c5: invokestatic androidx/compose/foundation/layout/SizeKt.widthIn-VpY3zN4$default (Landroidx/compose/ui/Modifier;FFILjava/lang/Object;)Landroidx/compose/ui/Modifier;
   // 1c8: astore 6
   // 1ca: aload 1
   // 1cb: astore 9
   // 1cd: bipush 6
   // 1cf: istore 10
   // 1d1: bipush 0
   // 1d2: istore 11
   // 1d4: aload 9
   // 1d6: ldc_w 1341605231
   // 1d9: ldc_w "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
   // 1dc: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 1df: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE Landroidx/compose/foundation/layout/Arrangement;
   // 1e2: invokevirtual androidx/compose/foundation/layout/Arrangement.getTop ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
   // 1e5: astore 7
   // 1e7: getstatic androidx/compose/ui/Alignment.Companion Landroidx/compose/ui/Alignment$Companion;
   // 1ea: invokevirtual androidx/compose/ui/Alignment$Companion.getStart ()Landroidx/compose/ui/Alignment$Horizontal;
   // 1ed: astore 8
   // 1ef: aload 7
   // 1f1: aload 8
   // 1f3: aload 9
   // 1f5: bipush 14
   // 1f7: iload 10
   // 1f9: bipush 3
   // 1fa: ishr
   // 1fb: iand
   // 1fc: bipush 112
   // 1fe: iload 10
   // 200: bipush 3
   // 201: ishr
   // 202: iand
   // 203: ior
   // 204: invokestatic androidx/compose/foundation/layout/ColumnKt.columnMeasurePolicy (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
   // 207: astore 12
   // 209: aload 6
   // 20b: astore 13
   // 20d: aload 12
   // 20f: astore 14
   // 211: aload 9
   // 213: astore 15
   // 215: bipush 112
   // 217: iload 10
   // 219: bipush 3
   // 21a: ishl
   // 21b: iand
   // 21c: istore 16
   // 21e: nop
   // 21f: bipush 0
   // 220: istore 17
   // 222: aload 15
   // 224: ldc_w -1159599143
   // 227: ldc_w "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
   // 22a: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 22d: aload 15
   // 22f: bipush 0
   // 230: invokestatic androidx/compose/runtime/ComposablesKt.getCurrentCompositeKeyHashCode (Landroidx/compose/runtime/Composer;I)J
   // 233: invokestatic java/lang/Long.hashCode (J)I
   // 236: istore 18
   // 238: aload 15
   // 23a: invokeinterface androidx/compose/runtime/Composer.getCurrentCompositionLocalMap ()Landroidx/compose/runtime/CompositionLocalMap; 1
   // 23f: astore 19
   // 241: aload 15
   // 243: aload 13
   // 245: invokestatic androidx/compose/ui/ComposedModifierKt.materializeModifier (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
   // 248: astore 20
   // 24a: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 24d: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getConstructor ()Lkotlin/jvm/functions/Function0;
   // 250: astore 21
   // 252: aload 15
   // 254: astore 22
   // 256: bipush 6
   // 258: sipush 896
   // 25b: iload 16
   // 25d: bipush 6
   // 25f: ishl
   // 260: iand
   // 261: ior
   // 262: istore 23
   // 264: nop
   // 265: bipush 0
   // 266: istore 24
   // 268: aload 22
   // 26a: ldc_w -553112988
   // 26d: ldc_w "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
   // 270: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 273: aload 22
   // 275: invokeinterface androidx/compose/runtime/Composer.getApplier ()Landroidx/compose/runtime/Applier; 1
   // 27a: instanceof androidx/compose/runtime/Applier
   // 27d: ifne 283
   // 280: invokestatic androidx/compose/runtime/ComposablesKt.invalidApplier ()V
   // 283: aload 22
   // 285: invokeinterface androidx/compose/runtime/Composer.startReusableNode ()V 1
   // 28a: aload 22
   // 28c: invokeinterface androidx/compose/runtime/Composer.getInserting ()Z 1
   // 291: ifeq 2a0
   // 294: aload 22
   // 296: aload 21
   // 298: invokeinterface androidx/compose/runtime/Composer.createNode (Lkotlin/jvm/functions/Function0;)V 2
   // 29d: goto 2a7
   // 2a0: aload 22
   // 2a2: invokeinterface androidx/compose/runtime/Composer.useNode ()V 1
   // 2a7: aload 22
   // 2a9: invokestatic androidx/compose/runtime/Updater.constructor-impl (Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;
   // 2ac: astore 25
   // 2ae: bipush 0
   // 2af: istore 26
   // 2b1: aload 25
   // 2b3: aload 14
   // 2b5: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 2b8: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetMeasurePolicy ()Lkotlin/jvm/functions/Function2;
   // 2bb: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 2be: aload 25
   // 2c0: aload 19
   // 2c2: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 2c5: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetResolvedCompositionLocals ()Lkotlin/jvm/functions/Function2;
   // 2c8: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 2cb: aload 25
   // 2cd: iload 18
   // 2cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2d2: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 2d5: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetCompositeKeyHash ()Lkotlin/jvm/functions/Function2;
   // 2d8: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 2db: aload 25
   // 2dd: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 2e0: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getApplyOnDeactivatedNodeAssertion ()Lkotlin/jvm/functions/Function1;
   // 2e3: invokestatic androidx/compose/runtime/Updater.reconcile-impl (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
   // 2e6: aload 25
   // 2e8: aload 20
   // 2ea: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 2ed: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetModifier ()Lkotlin/jvm/functions/Function2;
   // 2f0: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 2f3: nop
   // 2f4: nop
   // 2f5: aload 22
   // 2f7: bipush 14
   // 2f9: iload 23
   // 2fb: bipush 6
   // 2fd: ishr
   // 2fe: iand
   // 2ff: istore 27
   // 301: astore 28
   // 303: bipush 0
   // 304: istore 29
   // 306: aload 28
   // 308: ldc_w 2093002350
   // 30b: ldc_w "C89@4557L9:Column.kt#2w3rfo"
   // 30e: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 311: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE Landroidx/compose/foundation/layout/ColumnScopeInstance;
   // 314: aload 28
   // 316: bipush 6
   // 318: bipush 112
   // 31a: iload 10
   // 31c: bipush 6
   // 31e: ishr
   // 31f: iand
   // 320: ior
   // 321: istore 30
   // 323: astore 31
   // 325: checkcast androidx/compose/foundation/layout/ColumnScope
   // 328: astore 32
   // 32a: bipush 0
   // 32b: istore 33
   // 32d: aload 31
   // 32f: ldc_w 1145213643
   // 332: ldc_w "C420@21869L34,421@21966L21,421@21912L899,427@22820L30,428@22859L111:About.kt#31dvcs"
   // 335: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 338: ldc_w "Lisensi"
   // 33b: aconst_null
   // 33c: lconst_0
   // 33d: aconst_null
   // 33e: lconst_0
   // 33f: aconst_null
   // 340: aconst_null
   // 341: aconst_null
   // 342: lconst_0
   // 343: aconst_null
   // 344: aconst_null
   // 345: lconst_0
   // 346: bipush 0
   // 347: bipush 0
   // 348: bipush 0
   // 349: bipush 0
   // 34a: aconst_null
   // 34b: getstatic com/auralys/desktop/T.INSTANCE Lcom/auralys/desktop/T;
   // 34e: invokevirtual com/auralys/desktop/T.getSection ()Landroidx/compose/ui/text/TextStyle;
   // 351: aload 31
   // 353: bipush 6
   // 355: bipush 0
   // 356: ldc_w 131070
   // 359: invokestatic androidx/compose/material3/TextKt.Text-Nvy7gAk (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
   // 35c: getstatic androidx/compose/ui/Modifier.Companion Landroidx/compose/ui/Modifier$Companion;
   // 35f: checkcast androidx/compose/ui/Modifier
   // 362: fconst_0
   // 363: sipush 420
   // 366: istore 34
   // 368: bipush 0
   // 369: istore 35
   // 36b: iload 34
   // 36d: i2f
   // 36e: invokestatic androidx/compose/ui/unit/Dp.constructor-impl (F)F
   // 371: bipush 1
   // 372: aconst_null
   // 373: invokestatic androidx/compose/foundation/layout/SizeKt.heightIn-VpY3zN4$default (Landroidx/compose/ui/Modifier;FFILjava/lang/Object;)Landroidx/compose/ui/Modifier;
   // 376: bipush 0
   // 377: aload 31
   // 379: bipush 0
   // 37a: bipush 1
   // 37b: invokestatic androidx/compose/foundation/ScrollKt.rememberScrollState (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
   // 37e: bipush 0
   // 37f: aconst_null
   // 380: bipush 0
   // 381: bipush 14
   // 383: aconst_null
   // 384: invokestatic androidx/compose/foundation/ScrollKt.verticalScroll$default (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
   // 387: fconst_0
   // 388: bipush 12
   // 38a: istore 34
   // 38c: bipush 0
   // 38d: istore 35
   // 38f: iload 34
   // 391: i2f
   // 392: invokestatic androidx/compose/ui/unit/Dp.constructor-impl (F)F
   // 395: fconst_0
   // 396: fconst_0
   // 397: bipush 13
   // 399: aconst_null
   // 39a: invokestatic androidx/compose/foundation/layout/PaddingKt.padding-qDBjuR0$default (Landroidx/compose/ui/Modifier;FFFFILjava/lang/Object;)Landroidx/compose/ui/Modifier;
   // 39d: astore 34
   // 39f: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE Landroidx/compose/foundation/layout/Arrangement;
   // 3a2: bipush 10
   // 3a4: istore 35
   // 3a6: bipush 0
   // 3a7: istore 36
   // 3a9: iload 35
   // 3ab: i2f
   // 3ac: invokestatic androidx/compose/ui/unit/Dp.constructor-impl (F)F
   // 3af: invokevirtual androidx/compose/foundation/layout/Arrangement.spacedBy-0680j_4 (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
   // 3b2: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
   // 3b5: astore 35
   // 3b7: aload 31
   // 3b9: astore 37
   // 3bb: bipush 48
   // 3bd: istore 38
   // 3bf: bipush 0
   // 3c0: istore 39
   // 3c2: aload 37
   // 3c4: ldc_w 1341605231
   // 3c7: ldc_w "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
   // 3ca: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 3cd: getstatic androidx/compose/ui/Alignment.Companion Landroidx/compose/ui/Alignment$Companion;
   // 3d0: invokevirtual androidx/compose/ui/Alignment$Companion.getStart ()Landroidx/compose/ui/Alignment$Horizontal;
   // 3d3: astore 36
   // 3d5: aload 35
   // 3d7: aload 36
   // 3d9: aload 37
   // 3db: bipush 14
   // 3dd: iload 38
   // 3df: bipush 3
   // 3e0: ishr
   // 3e1: iand
   // 3e2: bipush 112
   // 3e4: iload 38
   // 3e6: bipush 3
   // 3e7: ishr
   // 3e8: iand
   // 3e9: ior
   // 3ea: invokestatic androidx/compose/foundation/layout/ColumnKt.columnMeasurePolicy (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
   // 3ed: astore 40
   // 3ef: aload 34
   // 3f1: astore 41
   // 3f3: aload 40
   // 3f5: astore 42
   // 3f7: aload 37
   // 3f9: astore 43
   // 3fb: bipush 112
   // 3fd: iload 38
   // 3ff: bipush 3
   // 400: ishl
   // 401: iand
   // 402: istore 44
   // 404: nop
   // 405: bipush 0
   // 406: istore 45
   // 408: aload 43
   // 40a: ldc_w -1159599143
   // 40d: ldc_w "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
   // 410: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 413: aload 43
   // 415: bipush 0
   // 416: invokestatic androidx/compose/runtime/ComposablesKt.getCurrentCompositeKeyHashCode (Landroidx/compose/runtime/Composer;I)J
   // 419: invokestatic java/lang/Long.hashCode (J)I
   // 41c: istore 46
   // 41e: aload 43
   // 420: invokeinterface androidx/compose/runtime/Composer.getCurrentCompositionLocalMap ()Landroidx/compose/runtime/CompositionLocalMap; 1
   // 425: astore 47
   // 427: aload 43
   // 429: aload 41
   // 42b: invokestatic androidx/compose/ui/ComposedModifierKt.materializeModifier (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
   // 42e: astore 48
   // 430: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 433: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getConstructor ()Lkotlin/jvm/functions/Function0;
   // 436: astore 49
   // 438: aload 43
   // 43a: astore 50
   // 43c: bipush 6
   // 43e: sipush 896
   // 441: iload 44
   // 443: bipush 6
   // 445: ishl
   // 446: iand
   // 447: ior
   // 448: istore 51
   // 44a: nop
   // 44b: bipush 0
   // 44c: istore 52
   // 44e: aload 50
   // 450: ldc_w -553112988
   // 453: ldc_w "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
   // 456: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 459: aload 50
   // 45b: invokeinterface androidx/compose/runtime/Composer.getApplier ()Landroidx/compose/runtime/Applier; 1
   // 460: instanceof androidx/compose/runtime/Applier
   // 463: ifne 469
   // 466: invokestatic androidx/compose/runtime/ComposablesKt.invalidApplier ()V
   // 469: aload 50
   // 46b: invokeinterface androidx/compose/runtime/Composer.startReusableNode ()V 1
   // 470: aload 50
   // 472: invokeinterface androidx/compose/runtime/Composer.getInserting ()Z 1
   // 477: ifeq 486
   // 47a: aload 50
   // 47c: aload 49
   // 47e: invokeinterface androidx/compose/runtime/Composer.createNode (Lkotlin/jvm/functions/Function0;)V 2
   // 483: goto 48d
   // 486: aload 50
   // 488: invokeinterface androidx/compose/runtime/Composer.useNode ()V 1
   // 48d: aload 50
   // 48f: invokestatic androidx/compose/runtime/Updater.constructor-impl (Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;
   // 492: astore 53
   // 494: bipush 0
   // 495: istore 54
   // 497: aload 53
   // 499: aload 42
   // 49b: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 49e: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetMeasurePolicy ()Lkotlin/jvm/functions/Function2;
   // 4a1: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 4a4: aload 53
   // 4a6: aload 47
   // 4a8: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 4ab: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetResolvedCompositionLocals ()Lkotlin/jvm/functions/Function2;
   // 4ae: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 4b1: aload 53
   // 4b3: iload 46
   // 4b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 4b8: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 4bb: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetCompositeKeyHash ()Lkotlin/jvm/functions/Function2;
   // 4be: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 4c1: aload 53
   // 4c3: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 4c6: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getApplyOnDeactivatedNodeAssertion ()Lkotlin/jvm/functions/Function1;
   // 4c9: invokestatic androidx/compose/runtime/Updater.reconcile-impl (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
   // 4cc: aload 53
   // 4ce: aload 48
   // 4d0: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 4d3: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetModifier ()Lkotlin/jvm/functions/Function2;
   // 4d6: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 4d9: nop
   // 4da: nop
   // 4db: aload 50
   // 4dd: bipush 14
   // 4df: iload 51
   // 4e1: bipush 6
   // 4e3: ishr
   // 4e4: iand
   // 4e5: istore 55
   // 4e7: astore 56
   // 4e9: bipush 0
   // 4ea: istore 57
   // 4ec: aload 56
   // 4ee: ldc_w 2093002350
   // 4f1: ldc_w "C89@4557L9:Column.kt#2w3rfo"
   // 4f4: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 4f7: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE Landroidx/compose/foundation/layout/ColumnScopeInstance;
   // 4fa: aload 56
   // 4fc: bipush 6
   // 4fe: bipush 112
   // 500: iload 38
   // 502: bipush 6
   // 504: ishr
   // 505: iand
   // 506: ior
   // 507: istore 58
   // 509: astore 59
   // 50b: checkcast androidx/compose/foundation/layout/ColumnScope
   // 50e: astore 60
   // 510: bipush 0
   // 511: istore 61
   // 513: aload 59
   // 515: ldc_w -816136947
   // 518: ldc_w "C422@22076L320,423@22409L90,424@22512L195,425@22720L81:About.kt#31dvcs"
   // 51b: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 51e: getstatic com/auralys/desktop/T.INSTANCE Lcom/auralys/desktop/T;
   // 521: invokevirtual com/auralys/desktop/T.getBody ()Landroidx/compose/ui/text/TextStyle;
   // 524: astore 62
   // 526: aload 4
   // 528: invokevirtual com/auralys/desktop/Skin.getMuted-0d7_KjU ()J
   // 52b: lstore 63
   // 52d: ldc_w "Auralys untuk Windows dirilis dengan lisensi GNU GPL v3. Mesin InnerTube berasal dari proyek Auralys dan Metrolist (GPL-3.0) dan pustaka innertubex. Efek kaca pada bilah pemutar memakai pustaka KMP Liquid Glass (backdrop). Pengurai audio AAC berasal dari JAAD (domain publik)."
   // 530: aconst_null
   // 531: lload 63
   // 533: aconst_null
   // 534: lconst_0
   // 535: aconst_null
   // 536: aconst_null
   // 537: aconst_null
   // 538: lconst_0
   // 539: aconst_null
   // 53a: aconst_null
   // 53b: lconst_0
   // 53c: bipush 0
   // 53d: bipush 0
   // 53e: bipush 0
   // 53f: bipush 0
   // 540: aconst_null
   // 541: aload 62
   // 543: aload 59
   // 545: bipush 6
   // 547: bipush 0
   // 548: ldc_w 131066
   // 54b: invokestatic androidx/compose/material3/TextKt.Text-Nvy7gAk (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
   // 54e: getstatic com/auralys/desktop/T.INSTANCE Lcom/auralys/desktop/T;
   // 551: invokevirtual com/auralys/desktop/T.getTitle ()Landroidx/compose/ui/text/TextStyle;
   // 554: astore 62
   // 556: getstatic androidx/compose/ui/Modifier.Companion Landroidx/compose/ui/Modifier$Companion;
   // 559: checkcast androidx/compose/ui/Modifier
   // 55c: fconst_0
   // 55d: bipush 6
   // 55f: istore 65
   // 561: bipush 0
   // 562: istore 66
   // 564: iload 65
   // 566: i2f
   // 567: invokestatic androidx/compose/ui/unit/Dp.constructor-impl (F)F
   // 56a: fconst_0
   // 56b: fconst_0
   // 56c: bipush 13
   // 56e: aconst_null
   // 56f: invokestatic androidx/compose/foundation/layout/PaddingKt.padding-qDBjuR0$default (Landroidx/compose/ui/Modifier;FFFFILjava/lang/Object;)Landroidx/compose/ui/Modifier;
   // 572: astore 67
   // 574: ldc_w "Huruf: Plus Jakarta Sans"
   // 577: aload 67
   // 579: lconst_0
   // 57a: aconst_null
   // 57b: lconst_0
   // 57c: aconst_null
   // 57d: aconst_null
   // 57e: aconst_null
   // 57f: lconst_0
   // 580: aconst_null
   // 581: aconst_null
   // 582: lconst_0
   // 583: bipush 0
   // 584: bipush 0
   // 585: bipush 0
   // 586: bipush 0
   // 587: aconst_null
   // 588: aload 62
   // 58a: aload 59
   // 58c: bipush 54
   // 58e: bipush 0
   // 58f: ldc_w 131068
   // 592: invokestatic androidx/compose/material3/TextKt.Text-Nvy7gAk (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
   // 595: getstatic com/auralys/desktop/T.INSTANCE Lcom/auralys/desktop/T;
   // 598: invokevirtual com/auralys/desktop/T.getSmall ()Landroidx/compose/ui/text/TextStyle;
   // 59b: astore 62
   // 59d: aload 4
   // 59f: invokevirtual com/auralys/desktop/Skin.getMuted-0d7_KjU ()J
   // 5a2: lstore 63
   // 5a4: ldc_w "Hak cipta 2020 The Plus Jakarta Sans Project Authors (https://github.com/tokotype/PlusJakartaSans). Dipakai di bawah SIL Open Font License, Versi 1.1:"
   // 5a7: aconst_null
   // 5a8: lload 63
   // 5aa: aconst_null
   // 5ab: lconst_0
   // 5ac: aconst_null
   // 5ad: aconst_null
   // 5ae: aconst_null
   // 5af: lconst_0
   // 5b0: aconst_null
   // 5b1: aconst_null
   // 5b2: lconst_0
   // 5b3: bipush 0
   // 5b4: bipush 0
   // 5b5: bipush 0
   // 5b6: bipush 0
   // 5b7: aconst_null
   // 5b8: aload 62
   // 5ba: aload 59
   // 5bc: bipush 6
   // 5be: bipush 0
   // 5bf: ldc_w 131066
   // 5c2: invokestatic androidx/compose/material3/TextKt.Text-Nvy7gAk (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
   // 5c5: getstatic com/auralys/desktop/T.INSTANCE Lcom/auralys/desktop/T;
   // 5c8: invokevirtual com/auralys/desktop/T.getCaption ()Landroidx/compose/ui/text/TextStyle;
   // 5cb: lconst_0
   // 5cc: lconst_0
   // 5cd: aconst_null
   // 5ce: aconst_null
   // 5cf: aconst_null
   // 5d0: aconst_null
   // 5d1: aconst_null
   // 5d2: lconst_0
   // 5d3: aconst_null
   // 5d4: aconst_null
   // 5d5: aconst_null
   // 5d6: lconst_0
   // 5d7: aconst_null
   // 5d8: aconst_null
   // 5d9: aconst_null
   // 5da: bipush 0
   // 5db: bipush 0
   // 5dc: lconst_0
   // 5dd: aconst_null
   // 5de: aconst_null
   // 5df: aconst_null
   // 5e0: bipush 0
   // 5e1: bipush 0
   // 5e2: aconst_null
   // 5e3: ldc_w 16777151
   // 5e6: aconst_null
   // 5e7: invokestatic androidx/compose/ui/text/TextStyle.copy-p1EtxEg$default (Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;ILjava/lang/Object;)Landroidx/compose/ui/text/TextStyle;
   // 5ea: astore 62
   // 5ec: aload 4
   // 5ee: invokevirtual com/auralys/desktop/Skin.getFaint-0d7_KjU ()J
   // 5f1: lstore 63
   // 5f3: aload 5
   // 5f5: aconst_null
   // 5f6: lload 63
   // 5f8: aconst_null
   // 5f9: lconst_0
   // 5fa: aconst_null
   // 5fb: aconst_null
   // 5fc: aconst_null
   // 5fd: lconst_0
   // 5fe: aconst_null
   // 5ff: aconst_null
   // 600: lconst_0
   // 601: bipush 0
   // 602: bipush 0
   // 603: bipush 0
   // 604: bipush 0
   // 605: aconst_null
   // 606: aload 62
   // 608: aload 59
   // 60a: bipush 6
   // 60c: bipush 0
   // 60d: ldc_w 131066
   // 610: invokestatic androidx/compose/material3/TextKt.Text-Nvy7gAk (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
   // 613: aload 59
   // 615: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 618: nop
   // 619: aload 56
   // 61b: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 61e: aload 50
   // 620: invokeinterface androidx/compose/runtime/Composer.endNode ()V 1
   // 625: aload 50
   // 627: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 62a: nop
   // 62b: aload 43
   // 62d: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 630: nop
   // 631: aload 37
   // 633: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 636: nop
   // 637: getstatic androidx/compose/ui/Modifier.Companion Landroidx/compose/ui/Modifier$Companion;
   // 63a: checkcast androidx/compose/ui/Modifier
   // 63d: bipush 18
   // 63f: istore 34
   // 641: bipush 0
   // 642: istore 35
   // 644: iload 34
   // 646: i2f
   // 647: invokestatic androidx/compose/ui/unit/Dp.constructor-impl (F)F
   // 64a: invokestatic androidx/compose/foundation/layout/SizeKt.height-3ABfNKs (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
   // 64d: aload 31
   // 64f: bipush 6
   // 651: invokestatic androidx/compose/foundation/layout/SpacerKt.Spacer (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
   // 654: getstatic androidx/compose/ui/Modifier.Companion Landroidx/compose/ui/Modifier$Companion;
   // 657: checkcast androidx/compose/ui/Modifier
   // 65a: fconst_0
   // 65b: bipush 1
   // 65c: aconst_null
   // 65d: invokestatic androidx/compose/foundation/layout/SizeKt.fillMaxWidth$default (Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;
   // 660: astore 34
   // 662: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE Landroidx/compose/foundation/layout/Arrangement;
   // 665: invokevirtual androidx/compose/foundation/layout/Arrangement.getEnd ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
   // 668: astore 35
   // 66a: aload 31
   // 66c: astore 37
   // 66e: bipush 54
   // 670: istore 38
   // 672: bipush 0
   // 673: istore 39
   // 675: aload 37
   // 677: ldc_w 844473419
   // 67a: ldc_w "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
   // 67d: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 680: getstatic androidx/compose/ui/Alignment.Companion Landroidx/compose/ui/Alignment$Companion;
   // 683: invokevirtual androidx/compose/ui/Alignment$Companion.getTop ()Landroidx/compose/ui/Alignment$Vertical;
   // 686: astore 36
   // 688: aload 35
   // 68a: aload 36
   // 68c: aload 37
   // 68e: bipush 14
   // 690: iload 38
   // 692: bipush 3
   // 693: ishr
   // 694: iand
   // 695: bipush 112
   // 697: iload 38
   // 699: bipush 3
   // 69a: ishr
   // 69b: iand
   // 69c: ior
   // 69d: invokestatic androidx/compose/foundation/layout/RowKt.rowMeasurePolicy (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
   // 6a0: astore 40
   // 6a2: aload 34
   // 6a4: astore 41
   // 6a6: aload 40
   // 6a8: astore 42
   // 6aa: aload 37
   // 6ac: astore 43
   // 6ae: bipush 112
   // 6b0: iload 38
   // 6b2: bipush 3
   // 6b3: ishl
   // 6b4: iand
   // 6b5: istore 44
   // 6b7: nop
   // 6b8: bipush 0
   // 6b9: istore 45
   // 6bb: aload 43
   // 6bd: ldc_w -1159599143
   // 6c0: ldc_w "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
   // 6c3: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 6c6: aload 43
   // 6c8: bipush 0
   // 6c9: invokestatic androidx/compose/runtime/ComposablesKt.getCurrentCompositeKeyHashCode (Landroidx/compose/runtime/Composer;I)J
   // 6cc: invokestatic java/lang/Long.hashCode (J)I
   // 6cf: istore 46
   // 6d1: aload 43
   // 6d3: invokeinterface androidx/compose/runtime/Composer.getCurrentCompositionLocalMap ()Landroidx/compose/runtime/CompositionLocalMap; 1
   // 6d8: astore 47
   // 6da: aload 43
   // 6dc: aload 41
   // 6de: invokestatic androidx/compose/ui/ComposedModifierKt.materializeModifier (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
   // 6e1: astore 48
   // 6e3: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 6e6: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getConstructor ()Lkotlin/jvm/functions/Function0;
   // 6e9: astore 49
   // 6eb: aload 43
   // 6ed: astore 50
   // 6ef: bipush 6
   // 6f1: sipush 896
   // 6f4: iload 44
   // 6f6: bipush 6
   // 6f8: ishl
   // 6f9: iand
   // 6fa: ior
   // 6fb: istore 51
   // 6fd: nop
   // 6fe: bipush 0
   // 6ff: istore 52
   // 701: aload 50
   // 703: ldc_w -553112988
   // 706: ldc_w "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
   // 709: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 70c: aload 50
   // 70e: invokeinterface androidx/compose/runtime/Composer.getApplier ()Landroidx/compose/runtime/Applier; 1
   // 713: instanceof androidx/compose/runtime/Applier
   // 716: ifne 71c
   // 719: invokestatic androidx/compose/runtime/ComposablesKt.invalidApplier ()V
   // 71c: aload 50
   // 71e: invokeinterface androidx/compose/runtime/Composer.startReusableNode ()V 1
   // 723: aload 50
   // 725: invokeinterface androidx/compose/runtime/Composer.getInserting ()Z 1
   // 72a: ifeq 739
   // 72d: aload 50
   // 72f: aload 49
   // 731: invokeinterface androidx/compose/runtime/Composer.createNode (Lkotlin/jvm/functions/Function0;)V 2
   // 736: goto 740
   // 739: aload 50
   // 73b: invokeinterface androidx/compose/runtime/Composer.useNode ()V 1
   // 740: aload 50
   // 742: invokestatic androidx/compose/runtime/Updater.constructor-impl (Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;
   // 745: astore 53
   // 747: bipush 0
   // 748: istore 54
   // 74a: aload 53
   // 74c: aload 42
   // 74e: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 751: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetMeasurePolicy ()Lkotlin/jvm/functions/Function2;
   // 754: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 757: aload 53
   // 759: aload 47
   // 75b: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 75e: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetResolvedCompositionLocals ()Lkotlin/jvm/functions/Function2;
   // 761: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 764: aload 53
   // 766: iload 46
   // 768: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 76b: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 76e: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetCompositeKeyHash ()Lkotlin/jvm/functions/Function2;
   // 771: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 774: aload 53
   // 776: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 779: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getApplyOnDeactivatedNodeAssertion ()Lkotlin/jvm/functions/Function1;
   // 77c: invokestatic androidx/compose/runtime/Updater.reconcile-impl (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
   // 77f: aload 53
   // 781: aload 48
   // 783: getstatic androidx/compose/ui/node/ComposeUiNode.Companion Landroidx/compose/ui/node/ComposeUiNode$Companion;
   // 786: invokevirtual androidx/compose/ui/node/ComposeUiNode$Companion.getSetModifier ()Lkotlin/jvm/functions/Function2;
   // 789: invokestatic androidx/compose/runtime/Updater.set-impl (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
   // 78c: nop
   // 78d: nop
   // 78e: aload 50
   // 790: bipush 14
   // 792: iload 51
   // 794: bipush 6
   // 796: ishr
   // 797: iand
   // 798: istore 55
   // 79a: astore 56
   // 79c: bipush 0
   // 79d: istore 57
   // 79f: aload 56
   // 7a1: ldc_w 1456264949
   // 7a4: ldc_w "C101@5233L9:Row.kt#2w3rfo"
   // 7a7: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 7aa: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE Landroidx/compose/foundation/layout/RowScopeInstance;
   // 7ad: aload 56
   // 7af: bipush 6
   // 7b1: bipush 112
   // 7b3: iload 38
   // 7b5: bipush 6
   // 7b7: ishr
   // 7b8: iand
   // 7b9: ior
   // 7ba: istore 58
   // 7bc: astore 59
   // 7be: checkcast androidx/compose/foundation/layout/RowScope
   // 7c1: astore 60
   // 7c3: bipush 0
   // 7c4: istore 61
   // 7c6: aload 59
   // 7c8: ldc_w -833480433
   // 7cb: ldc_w "C428@22931L37:About.kt#31dvcs"
   // 7ce: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerStart (Landroidx/compose/runtime/Composer;ILjava/lang/String;)V
   // 7d1: ldc_w "Tutup"
   // 7d4: aload 0
   // 7d5: aconst_null
   // 7d6: aconst_null
   // 7d7: bipush 1
   // 7d8: bipush 0
   // 7d9: bipush 0
   // 7da: aload 59
   // 7dc: sipush 24582
   // 7df: bipush 112
   // 7e1: iload 3
   // 7e2: bipush 3
   // 7e3: ishl
   // 7e4: iand
   // 7e5: ior
   // 7e6: bipush 108
   // 7e8: invokestatic com/auralys/desktop/WidgetsKt.Pill (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;ZZZLandroidx/compose/runtime/Composer;II)V
   // 7eb: aload 59
   // 7ed: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 7f0: aload 56
   // 7f2: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 7f5: aload 50
   // 7f7: invokeinterface androidx/compose/runtime/Composer.endNode ()V 1
   // 7fc: aload 50
   // 7fe: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 801: nop
   // 802: aload 43
   // 804: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 807: nop
   // 808: aload 37
   // 80a: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 80d: nop
   // 80e: aload 31
   // 810: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 813: nop
   // 814: aload 28
   // 816: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 819: aload 22
   // 81b: invokeinterface androidx/compose/runtime/Composer.endNode ()V 1
   // 820: aload 22
   // 822: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 825: nop
   // 826: aload 15
   // 828: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 82b: nop
   // 82c: aload 9
   // 82e: invokestatic androidx/compose/runtime/ComposerKt.sourceInformationMarkerEnd (Landroidx/compose/runtime/Composer;)V
   // 831: nop
   // 832: invokestatic androidx/compose/runtime/ComposerKt.isTraceInProgress ()Z
   // 835: ifeq 844
   // 838: invokestatic androidx/compose/runtime/ComposerKt.traceEventEnd ()V
   // 83b: goto 844
   // 83e: aload 1
   // 83f: invokeinterface androidx/compose/runtime/Composer.skipToGroupEnd ()V 1
   // 844: aload 1
   // 845: invokeinterface androidx/compose/runtime/Composer.endRestartGroup ()Landroidx/compose/runtime/ScopeUpdateScope; 1
   // 84a: dup
   // 84b: ifnull 85d
   // 84e: aload 0
   // 84f: iload 2
   // 850: invokedynamic invoke (Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/AboutKt.LicensesDialog$lambda$2 (Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;, (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit; ]
   // 855: invokeinterface androidx/compose/runtime/ScopeUpdateScope.updateScope (Lkotlin/jvm/functions/Function2;)V 2
   // 85a: goto 85e
   // 85d: pop
   // 85e: return
}

fun `BannerVideo$lambda$2`(`$frame$delegate`: MutableState<ImageBitmap>): ImageBitmap {
   return (`$frame$delegate` as State).getValue() as ImageBitmap;
}

fun `BannerVideo$lambda$3`(`$frame$delegate`: MutableState<ImageBitmap>, var1: ImageBitmap) {
   `$frame$delegate`.setValue(var1);
}

fun `BannerVideo$lambda$5`(`$size$delegate`: MutableState<IntSize>): Long {
   return ((`$size$delegate` as State).getValue() as IntSize).unbox-impl();
}

fun `BannerVideo$lambda$6`(`$size$delegate`: MutableState<IntSize>, var1: Long) {
   `$size$delegate`.setValue(IntSize.box-impl(var1));
}

fun `BannerVideo$lambda$8`(`$settled$delegate`: MutableState<IntSize>): Long {
   return ((`$settled$delegate` as State).getValue() as IntSize).unbox-impl();
}

fun `BannerVideo$lambda$9`(`$settled$delegate`: MutableState<IntSize>, var1: Long) {
   `$settled$delegate`.setValue(IntSize.box-impl(var1));
}

fun `videoDisposeTest$lambda$0`(`$mounted$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$mounted$delegate` as State).getValue() as java.lang.Boolean;
}

fun `videoDisposeTest$lambda$1`(`$mounted$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$mounted$delegate`.setValue(var1);
}

fun `AboutPage$lambda$1`(`$taps$delegate`: MutableState<Integer>): Int {
   return ((`$taps$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `AboutPage$lambda$2`(`$taps$delegate`: MutableState<Integer>, var1: Int) {
   `$taps$delegate`.setValue(var1);
}

fun `BannerVideo$lambda$0`(`$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   BannerVideo(`$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `BannerVideo$lambda$11$0$1$0`() {
}

fun `BannerVideo$lambda$11$0$2$0$1`(`$mp`: MediaPlayer, `$w`: Int, `$h`: Int, `$view`: MediaView, `$timer`: ObjectRef, `$frame$delegate`: MutableState) {
   val vw: Double = RangesKt.coerceAtLeast((double)`$mp`.getMedia().getWidth(), 1.0);
   val vh: Double = RangesKt.coerceAtLeast((double)`$mp`.getMedia().getHeight(), 1.0);
   val scale: Double = Math.max((double)`$w` / vw, (double)`$h` / vh);
   `$view`.setFitWidth(vw * scale);
   `$view`.setFitHeight(vh * scale);
   `$view`.setPreserveRatio(true);
   `$view`.setTranslateX(-(vw * scale - (double)`$w`) / (double)2);
   `$view`.setTranslateY(-(vh * scale - (double)`$h`) * 0.1);
   val scene: Scene = new Scene((new Group(new Node[]{`$view`})) as Parent, `$w`, `$h`);
   `$mp`.play();
   val var22: IntArray = new int[`$w` * `$h`];
   val bytes: ByteArray = new byte[`$w` * `$h` * 4];
   val info: ImageInfo = new ImageInfo(`$w`, `$h`, ColorType.BGRA_8888, ColorAlphaType.PREMUL);
   val last: LongRef = new LongRef();
   val lastLog: LongRef = new LongRef();
   val var18: AnimationTimer = new AnimationTimer(last, lastLog, scene, `$w`, `$h`, var22, bytes, info, `$frame$delegate`) {
      {
         this.$last = `$last`;
         this.$lastLog = `$lastLog`;
         this.$scene = `$scene`;
         this.$w = `$w`;
         this.$h = `$h`;
         this.$pixels = `$pixels`;
         this.$bytes = `$bytes`;
         this.$info = `$info`;
         this.$frame$delegate = `$frame$delegate`;
      }

      public void handle(long now) {
         if (now - this.$last.element >= 41000000L) {
            this.$last.element = now;
            if (System.getenv("AURALYS_DEBUG_VIDEO") == "1" && now - this.$lastLog.element > 1000000000L) {
               this.$lastLog.element = now;
               System.out.println("[banner] tick at ${now / (long)1000000}ms");
            }

            this.$scene.snapshot(null).getPixelReader().getPixels(0, 0, this.$w, this.$h, PixelFormat.getIntArgbPreInstance(), this.$pixels, 0, this.$w);
            ByteBuffer.wrap(this.$bytes).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer().put(this.$pixels);
            val var10000: MutableState = this.$frame$delegate;
            val var10001: org.jetbrains.skia.Image.Companion = Image.Companion;
            val var10002: ImageInfo = this.$info;
            val var10003: ByteArray = Arrays.copyOf(this.$bytes, this.$bytes.length);
            AboutKt.access$BannerVideo$lambda$3(var10000, SkiaImageAsset_skikoKt.toComposeImageBitmap(var10001.makeRaster(var10002, var10003, this.$w * 4)));
         }
      }
   };
   var18.start();
   `$timer`.element = var18;
}

fun `BannerVideo$lambda$11$0$2`(
   `$this_DisposableEffect`: DisposableEffectScope, `$player`: ObjectRef, `$w`: Int, `$h`: Int, `$timer`: ObjectRef, `$frame$delegate`: MutableState
) {
   label50: {
      try {
         val file: File = new File(System.getProperty("java.io.tmpdir"), "auralys-banner.mp4");
         if (!file.exists() || file.length() < 1000L) {
            val var10000: InputStream = Engine.class.getResourceAsStream("/dev_banner.mp4");
            if (var10000 != null) {
               val view: Closeable = var10000;
               var var11: java.lang.Throwable = null;

               try {
                  try {
                     val input: InputStream = view as InputStream;
                     val var14: Closeable = new FileOutputStream(file);
                     var var15: java.lang.Throwable = null;

                     try {
                        try {
                           val var37: Long = ByteStreamsKt.copyTo$default(input, var14 as FileOutputStream, 0, 2, null);
                        } catch (var20: java.lang.Throwable) {
                           var15 = var20;
                           throw var20;
                        }
                     } catch (var21: java.lang.Throwable) {
                        CloseableKt.closeFinally(var14, var15);
                     }

                     CloseableKt.closeFinally(var14, null);
                  } catch (var22: java.lang.Throwable) {
                     var11 = var22;
                     throw var22;
                  }
               } catch (var23: java.lang.Throwable) {
                  CloseableKt.closeFinally(view, var11);
               }

               CloseableKt.closeFinally(view, null);
            }
         }

         val mp: MediaPlayer = new MediaPlayer(new Media(file.toURI().toString()));
         mp.setMute(true);
         mp.setCycleCount(-1);
         `$player`.element = mp;
         mp.setOnReady(AboutKt::BannerVideo$lambda$11$0$2$0$1);
         val var35: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var24: java.lang.Throwable) {
         val `$this$BannerVideo_u24lambda_u2411_u240_u242_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var24));
      }
   }
}

fun `BannerVideo$lambda$11$0`(`$settled$delegate`: MutableState, `$frame$delegate`: MutableState, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   if ((int)(BannerVideo$lambda$8(`$settled$delegate`) shr 32) >= 50 && (int)(BannerVideo$lambda$8(`$settled$delegate`) and 4294967295L) >= 50) {
      val var13: Int = RangesKt.coerceAtMost((int)(BannerVideo$lambda$8(`$settled$delegate`) shr 32), 1100);
      val var15: Int = (int)(
         (int)(BannerVideo$lambda$8(`$settled$delegate`) and 4294967295L) * ((float)var13 / (int)(BannerVideo$lambda$8(`$settled$delegate`) shr 32))
      );
      val var19: ObjectRef = new ObjectRef();
      val var20: ObjectRef = new ObjectRef();

      try {
         Platform.startup(AboutKt::BannerVideo$lambda$11$0$1$0);
         val var24: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var11: java.lang.Throwable) {
         val var23: Any = Result.constructor-impl(ResultKt.createFailure(var11));
      }

      Platform.setImplicitExit(false);
      Platform.runLater(AboutKt::BannerVideo$lambda$11$0$2);
      return new AboutKt$BannerVideo$lambda$11$0$$inlined$onDispose$2(var19, var20);
   } else {
      return new AboutKt$BannerVideo$lambda$11$0$$inlined$onDispose$1();
   }
}

fun `BannerVideo$lambda$12$0`(`$size$delegate`: MutableState, it: IntSize): Unit {
   BannerVideo$lambda$6(`$size$delegate`, it.unbox-impl());
   return Unit.INSTANCE;
}

fun `BannerVideo$lambda$14`(`$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   BannerVideo(`$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -283359241, startOffset = 10265, endOffset = 10337)
fun `videoDisposeTest$lambda$2`(`$mounted$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C:About.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-283359241, `$changed`, -1, "com.auralys.desktop.videoDisposeTest.<anonymous> (About.kt:203)");
      }

      if (videoDisposeTest$lambda$0(`$mounted$delegate`)) {
         `$composer`.startReplaceGroup(-1725290054);
         ComposerKt.sourceInformation(`$composer`, "203@10292L35");
         BannerVideo(SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$composer`, 6, 0);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1944350485);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun DrawScope.`AboutPage$lambda$3$0$0$0`(): Unit {
   val d: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) * 1.5F;
   BrandKt.drawStripedSun-PrpMGN8$default(
      `$this$Canvas`,
      java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - d * 0.9F,
      java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) * 0.12F,
      d,
      0L,
      0L,
      0L,
      0.85F,
      56,
      null
   );
   return Unit.INSTANCE;
}

fun `AboutPage$lambda$3$1$0$1$0$0$0$0$0$0`(`$this_Row`: RowScope, `$player`: PlayerController) {
   try {
      val var6: Any = Result.constructor-impl(
         BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$player`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$player = `$player`;
            }

            public final Object invokeSuspend(Object $result) {
               var var10000: Any;
               label35: {
                  val var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = Backend.INSTANCE;
                        val var10001: Continuation = this as Continuation;
                        this.label = 1;
                        if (((Backend)var10000).await(var10001) === var7) {
                           return var7;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     case 2:
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = (NextResult)(`$result` as Result).unbox-impl();
                        break label35;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var10000 = YouTube.INSTANCE;
                  val var14: WatchEndpoint = new WatchEndpoint("Mh2JWGWvy_Y", null, null, null, null, null, 62, null);
                  val var10003: Continuation = this as Continuation;
                  this.label = 2;
                  var10000 = (NextResult)YouTube.next-0E7RQCE$default((YouTube)var10000, var14, null, var10003, 2, null);
                  if (var10000 === var7) {
                     return var7;
                  }
               }

               var10000 = if (Result.isFailure-impl(var10000)) null else var10000;
               if (var10000 != null) {
                  val var11: java.util.List = var10000.getItems();
                  if (var11 != null) {
                     val var12: SongItem = CollectionsKt.firstOrNull(var11) as SongItem;
                     if (var12 != null) {
                        PlayerController.play$default(this.$player, CollectionsKt.listOf(var12), 0, 2, null);
                        return Unit.INSTANCE;
                     }
                  }
               }

               return null;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$player, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2, 1, null) as Unit
      );
   } catch (var5: java.lang.Throwable) {
      val `$this$AboutPage_u24lambda_u243_u241_u240_u241_u240_u240_u240_u240_u240_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
   }
}

fun `AboutPage$lambda$3$1$0$1$0$0$0$0$0`(`$dismiss`: Function0, `$this_Row`: RowScope, `$player`: PlayerController): Unit {
   `$dismiss`.invoke();
   new Thread(AboutKt::AboutPage$lambda$3$1$0$1$0$0$0$0$0$0).start();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1820134049, startOffset = 13429, endOffset = 14198)
fun `AboutPage$lambda$3$1$0$1$0$0$0`(`$dismiss`: Function0, `$this_Row`: RowScope, `$player`: PlayerController, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C263@13463L22,264@13529L623,264@13518L650:About.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1820134049,
            `$changed`,
            -1,
            "com.auralys.desktop.AboutPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (About.kt:263)"
         );
      }

      WidgetsKt.Pill("Tidak", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      var var10000: java.lang.String = "Ya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1097135440, "CC(remember):About.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changed(`$dismiss`) or `$composer`.changed(`$this_Row`) or `$composer`.changedInstance(`$player`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var14: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var14 = `it$iv`;
      } else {
         var14 = AboutKt::AboutPage$lambda$3$1$0$1$0$0$0$0$0;
         var10000 = "Ya";
         `$composer`.updateRememberedValue(var14);
         var14 = var14;
      }

      val var5: Function0 = var14 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var5, null, null, true, false, false, `$composer`, 24582, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -959751190, startOffset = 13277, endOffset = 14224)
fun `AboutPage$lambda$3$1$0$1$0$0`(`$this_Row`: RowScope, `$player`: PlayerController, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(dismiss)262@13429L769,262@13318L880:About.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -959751190, `$dirty`, -1, "com.auralys.desktop.AboutPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (About.kt:262)"
         );
      }

      OverlayKt.DialogFrame(
         "Ingin memutar lagu favorit mereka?",
         "Ada satu lagu yang paling sering diputar sang pengembang.",
         null,
         ComposableLambdaKt.rememberComposableLambda(1820134049, true, AboutKt::AboutPage$lambda$3$1$0$1$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3126,
         4
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `AboutPage$lambda$3$1$0$1$0`(`$taps$delegate`: MutableState, `$this_Row`: RowScope, `$player`: PlayerController): Unit {
   AboutPage$lambda$2(`$taps$delegate`, AboutPage$lambda$1(`$taps$delegate`) + 1);
   if (AboutPage$lambda$1(`$taps$delegate`) >= 3) {
      AboutPage$lambda$2(`$taps$delegate`, 0);
      Overlay.INSTANCE
         .showDialog(
            ComposableLambdaKt.composableLambdaInstance(-959751190, true, AboutKt::AboutPage$lambda$3$1$0$1$0$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
         );
   }

   return Unit.INSTANCE;
}

fun `AboutPage$lambda$3$2$0$0`(): Unit {
   openUrl("https://t.me/ryuzinetshh");
   return Unit.INSTANCE;
}

fun `AboutPage$lambda$3$2$1$0`(): Unit {
   openUrl("https://www.tiktok.com/@dappxml29");
   return Unit.INSTANCE;
}

fun `AboutPage$lambda$3$3$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$AboutKt.INSTANCE.getLambda$-156305212$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `AboutPage$lambda$3$5$0$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$AboutKt.INSTANCE.getLambda$791012088$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `AboutPage$lambda$3$5$1$0`(`$scope`: CoroutineScope): Unit {
   BuildersKt.launch$default(`$scope`, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
      int label;

      {
         super(2, `$completion`);
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: Updater = Updater.INSTANCE;
               val var10002: Continuation = this as Continuation;
               this.label = 1;
               if (var10000.check(true, var10002) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 3, null);
   return Unit.INSTANCE;
}

fun `AboutPage$lambda$4`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AboutPage(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LinkRow$lambda$1`(
   `$label`: java.lang.String, `$icon`: ImageVector, `$divider`: Boolean, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   LinkRow(`$label`, `$icon`, `$divider`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SupportDialog$lambda$2$1$0$0`(`$this_Row`: RowScope, `$qr`: BufferedImage): Unit {
   var `$this$SupportDialog_u24lambda_u242_u241_u240_u240_u240`: Any;
   try {
      val var5: File = KnownFolders.INSTANCE.picturesAuralys();
      ImageIO.write(scaledQr(`$qr`), "png", new File(var5, "QRIS-Auralys.png"));
      Toasts.show$default(Toasts.INSTANCE, "QRIS tersimpan di ${var5.getPath()}", false, null, null, 14, null);
      `$this$SupportDialog_u24lambda_u242_u241_u240_u240_u240` = Result.constructor-impl(Unit.INSTANCE);
   } catch (var6: java.lang.Throwable) {
      `$this$SupportDialog_u24lambda_u242_u241_u240_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var6));
   }

   val var10000: java.lang.Throwable = Result.exceptionOrNull-impl(`$this$SupportDialog_u24lambda_u242_u241_u240_u240_u240`);
   if (var10000 != null) {
      Toasts.show$default(Toasts.INSTANCE, "Gagal menyimpan: ${var10000.getMessage()}", true, null, null, 12, null);
   }

   return Unit.INSTANCE;
}

fun `SupportDialog$lambda$2$1$1$0`(`$qr`: BufferedImage): Unit {
   if (ExtrasKt.copyImage(scaledQr(`$qr`))) {
      Toasts.show$default(Toasts.INSTANCE, "Gambar QRIS disalin, tinggal tempel", false, null, null, 14, null);
   } else {
      Toasts.show$default(Toasts.INSTANCE, "Clipboard sedang dipakai program lain. Coba lagi sebentar lagi.", true, null, null, 12, null);
   }

   return Unit.INSTANCE;
}

fun `SupportDialog$lambda$3`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SupportDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ChangelogDialog$lambda$1`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ChangelogDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LicensesDialog$lambda$2`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LicensesDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$BannerVideo$lambda$8`(`$settled$delegate`: MutableState): Long {
   return BannerVideo$lambda$8(`$settled$delegate`);
}

@JvmSynthetic
fun `access$BannerVideo$lambda$9`(`$settled$delegate`: MutableState, var1: Long) {
   BannerVideo$lambda$9(`$settled$delegate`, var1);
}

@JvmSynthetic
fun `access$BannerVideo$lambda$5`(`$size$delegate`: MutableState): Long {
   return BannerVideo$lambda$5(`$size$delegate`);
}

@JvmSynthetic
fun `access$BannerVideo$lambda$3`(`$frame$delegate`: MutableState, var1: ImageBitmap) {
   BannerVideo$lambda$3(`$frame$delegate`, var1);
}
