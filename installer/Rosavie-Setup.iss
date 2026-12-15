#ifndef SourceMsi
  #error "Pass /DSourceMsi=<path-to-Rosavie.msi>"
#endif

#ifndef OutputDir
  #error "Pass /DOutputDir=<output-directory>"
#endif

#ifndef WizardArtwork
  #error "Pass /DWizardArtwork=<path-to-installer-artwork.bmp>"
#endif

#define AppVersion "2.0.1"

[Setup]
AppId=RosavieStandaloneInstaller
AppName=R.O.S.A.V.I.E
AppVersion={#AppVersion}
AppPublisher=Bluesky-Ran
AppPublisherURL=https://github.com/Ran28-p/Rosavie
VersionInfoVersion=2.0.1.0
VersionInfoCompany=Bluesky-Ran
VersionInfoDescription=R.O.S.A.V.I.E Setup
VersionInfoProductName=R.O.S.A.V.I.E
VersionInfoProductVersion={#AppVersion}
VersionInfoCopyright=Copyright (C) Bluesky-Ran
DefaultDirName={autopf}\Rosavie
DefaultGroupName=Rosavie
DisableDirPage=yes
DisableProgramGroupPage=yes
Uninstallable=no
PrivilegesRequired=admin
ArchitecturesAllowed=x64os
ArchitecturesInstallIn64BitMode=x64os
OutputDir={#OutputDir}
OutputBaseFilename=Rosavie-Setup-2.0.1
SetupIconFile=..\app\src\main\resources\icon.ico
WizardImageFile={#WizardArtwork}
WizardStyle=modern
Compression=lzma2/ultra64
SolidCompression=yes
SetupLogging=yes

[Languages]
Name: "english"; MessagesFile: "compiler:Default.isl"

[Messages]
WelcomeLabel1=Welcome to the R.O.S.A.V.I.E Setup Wizard
WelcomeLabel2=Your music, your moment.%n%nThis setup includes the application and its bundled runtime. No Java installation or source code is required.
FinishedLabel=R.O.S.A.V.I.E is installed and ready to use.

[Files]
Source: "{#SourceMsi}"; DestDir: "{tmp}"; DestName: "Rosavie.msi"; Flags: deleteafterinstall; AfterInstall: InstallRosavie

[Code]
procedure InstallRosavie;
var
  ResultCode: Integer;
begin
  WizardForm.StatusLabel.Caption := 'Installing Rosavie and its bundled runtime...';
  WizardForm.Update;

  if not Exec(
    ExpandConstant('{sys}\msiexec.exe'),
    '/i "' + ExpandConstant('{tmp}\Rosavie.msi') + '" /qn /norestart',
    '',
    SW_HIDE,
    ewWaitUntilTerminated,
    ResultCode
  ) then
    RaiseException('Could not start Windows Installer.');

  if (ResultCode <> 0) and (ResultCode <> 3010) and (ResultCode <> 1641) then
    RaiseException(
      'Rosavie installation failed. Windows Installer exit code: ' +
      IntToStr(ResultCode) + '.'
    );
end;
