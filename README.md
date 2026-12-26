# Android ADB Toolkit

Safe, read-only Android diagnostics over ADB for written smartphone support. The scripts collect model, Android version, battery, storage, and display facts — they do not install, uninstall, wipe, or change settings.

## Files

| File | Purpose |
|---|---|
| `collect_device_info.sh` | macOS/Linux device-info collector |
| `collect_device_info.ps1` | Windows PowerShell device-info collector |
| `adb_checklist.md` | Setup, safety, and troubleshooting checklist |

## Prerequisites

- Android SDK Platform-Tools (`adb`) from Google's official site
- USB debugging enabled by the device owner, with the RSA prompt approved on the phone
- A data-capable USB cable

## Usage

```bash
adb devices
./collect_device_info.sh
```

```powershell
adb devices
powershell -ExecutionPolicy Bypass -File .\collect_device_info.ps1
```

Review output before sharing: it can include a device serial. Never share OTPs, PINs, or account passwords with any support helper.

Part of the portfolio of [Sasan M](https://github.com/sasanm4) — Written Geek Help Delivered.
