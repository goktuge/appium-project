# Retake AI - UI Discovery Script
# Run this AFTER installing Retake AI on device/emulator
# Usage: .\scripts\discover.ps1
# Navigate to each screen manually, then press Enter to dump UI hierarchy

$adb = "C:\Users\goktu\AppData\Local\Android\Sdk\platform-tools\adb.exe"
$package = "com.codespaceapps.you"

Write-Host "=== Retake AI UI Discovery ===" -ForegroundColor Cyan
Write-Host "1. Launching app..." -ForegroundColor Yellow
& $adb shell monkey -p $package 1
Start-Sleep -Seconds 3

Write-Host "`n2. Get launcher activity:" -ForegroundColor Yellow
& $adb shell dumpsys package $package | Select-String -Pattern "android.intent.action.MAIN" -Context 0,3

Write-Host "`n3. Dumping UI hierarchy (run after navigating to each screen):" -ForegroundColor Yellow
& $adb exec-out uiautomator dump /dev/tty 2>$null
# Alternative: dump to file
& $adb shell uiautomator dump /sdcard/window_dump.xml
& $adb pull /sdcard/window_dump.xml ./ui_dump.xml
Write-Host "UI dump saved to ui_dump.xml" -ForegroundColor Green
