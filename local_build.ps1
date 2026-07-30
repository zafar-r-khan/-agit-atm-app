# AGIT ATM Android App - Local Build Script
# Requires: Java 17 (already installed), Internet

$ErrorActionPreference = "Stop"
$androidHome = "$env:USERPROFILE\android-sdk"
$cmdlineZip = "$env:TEMP\cmdline-tools.zip"

Write-Host "=== AGIT ATM APK Builder ===" -ForegroundColor Cyan

# 1. Check Java
$javaVer = java -version 2>&1
if ($LASTEXITCODE -ne 0) { Write-Host "Java not found! Install JDK 17" -ForegroundColor Red; exit 1 }
Write-Host "[OK] Java available" -ForegroundColor Green

# 2. Download Android cmdline-tools if not present
if (-not (Test-Path "$androidHome\cmdline-tools\latest\bin\sdkmanager.bat")) {
    Write-Host "[...] Downloading Android SDK cmdline-tools..." -ForegroundColor Yellow
    Invoke-WebRequest -Uri "https://dl.google.com/android/repository/commandlinetools-win-11076708_latest.zip" -OutFile $cmdlineZip -UseBasicParsing
    New-Item -ItemType Directory -Path "$androidHome\cmdline-tools" -Force | Out-Null
    Expand-Archive -Path $cmdlineZip -DestinationPath "$androidHome\cmdline-tools\temp" -Force
    Move-Item "$androidHome\cmdline-tools\temp\cmdline-tools\*" "$androidHome\cmdline-tools\latest\" -Force
    Remove-Item "$androidHome\cmdline-tools\temp" -Recurse -Force
    Remove-Item $cmdlineZip -Force
    Write-Host "[OK] SDK cmdline-tools downloaded" -ForegroundColor Green
}

# 3. Set environment
$env:ANDROID_HOME = $androidHome
$env:PATH = "$androidHome\cmdline-tools\latest\bin;$env:PATH"

# 4. Accept licenses
Write-Host "[...] Accepting SDK licenses..." -ForegroundColor Yellow
$licenseFile = "$androidHome\licenses\android-sdk-license"
if (-not (Test-Path $licenseFile)) {
    New-Item -ItemType Directory -Path "$androidHome\licenses" -Force | Out-Null
    "24333f8a63b6825ea9c5514f83c2829b004d1fee" | Out-File $licenseFile -Encoding ASCII
    "d56f5187479451eabf01fb78af6dfcb131a6481e" | Out-File "$androidHome\licenses\android-sdk-preview-license" -Encoding ASCII
}

# 5. Install required SDK packages
Write-Host "[...] Installing SDK platform & build-tools (this may take a few minutes)..." -ForegroundColor Yellow
& "$androidHome\cmdline-tools\latest\bin\sdkmanager.bat" "platforms;android-34" "build-tools;34.0.0" "platform-tools" 2>&1 | Out-Null
Write-Host "[OK] SDK installed" -ForegroundColor Green

# 6. Update local.properties
"org.gradle.jvmargs=-Xmx2048m" | Out-File "local.properties" -Encoding ASCII
"sdk.dir=$($androidHome.Replace('\','\\'))" | Out-File "local.properties" -Append -Encoding ASCII
Write-Host "[OK] local.properties created" -ForegroundColor Green

# 7. Build APK
Write-Host "[...] Building APK..." -ForegroundColor Yellow
& .\gradlew.bat assembleDebug
if ($LASTEXITCODE -eq 0) {
    $apk = "app\build\outputs\apk\debug\app-debug.apk"
    Write-Host "[OK] APK created: $((Get-Item $apk).Length / 1MB) MB" -ForegroundColor Green
    Write-Host "Location: $((Get-Item $apk).FullName)" -ForegroundColor Cyan
} else {
    Write-Host "[FAILED] Build error" -ForegroundColor Red
}
