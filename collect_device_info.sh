#!/usr/bin/env bash
# Read-only Android device-info collector (macOS/Linux).
# Collects facts only; installs/uninstalls/changes nothing.
set -u

command -v adb >/dev/null 2>&1 || { echo "adb not found. Install Android SDK Platform-Tools."; exit 1; }

echo "=== adb devices ==="
adb devices
STATE="$(adb get-state 2>/dev/null || true)"
if [ "$STATE" != "device" ]; then
  echo "No authorized device (state: ${STATE:-none}). Unlock the phone and approve the RSA prompt."
  exit 1
fi

prop() { adb shell getprop "$1" | tr -d '\r'; }
echo "=== Device ==="
echo "Manufacturer: $(prop ro.product.manufacturer)"
echo "Model:        $(prop ro.product.model)"
echo "Android:      $(prop ro.build.version.release) (SDK $(prop ro.build.version.sdk))"
echo "Build:        $(prop ro.build.display.id)"
echo ""
echo "=== Battery ==="
adb shell dumpsys battery | grep -E 'level|status|health|temperature' || true
echo ""
echo "=== Storage (/data) ==="
adb shell df -h /data || true
echo ""
echo "=== Display ==="
adb shell wm size || true
adb shell wm density || true
echo ""
echo "Review before sharing; output may identify the device."
