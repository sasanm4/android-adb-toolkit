<#
.SYNOPSIS
  Read-only Android device-info collector for Windows.
.DESCRIPTION
  Requires adb (Android SDK Platform-Tools) and an authorized device.
  Collects facts only; changes nothing on the phone.
#>
[CmdletBinding()]
param()

if (-not (Get-Command adb -ErrorAction SilentlyContinue)) {
  Write-Error 'adb not found. Install Android SDK Platform-Tools.'; exit 1
}
"=== adb devices ==="
adb devices
$state = (adb get-state 2>$null)
if ($state -ne 'device') {
  Write-Warning "No authorized device (state: $state). Unlock the phone and approve the RSA prompt."; exit 1
}
function Get-Prop($name) { (adb shell getprop $name).Trim() }
"=== Device ==="
"Manufacturer: $(Get-Prop 'ro.product.manufacturer')"
"Model:        $(Get-Prop 'ro.product.model')"
"Android:      $(Get-Prop 'ro.build.version.release') (SDK $(Get-Prop 'ro.build.version.sdk'))"
"Build:        $(Get-Prop 'ro.build.display.id')"
""
"=== Battery ==="
adb shell dumpsys battery | Select-String 'level|status|health|temperature'
""
"=== Storage (/data) ==="
adb shell df -h /data
""
"=== Display ==="
adb shell wm size
adb shell wm density
"Review before sharing; output may identify the device."
