# Android ADB Checklist

## Safety first
- [ ] Device owner present and approves USB debugging / RSA prompt
- [ ] No PINs, OTPs, passwords, or seed phrases shared with the helper
- [ ] Backup verified before reset, repair, or account changes
- [ ] Read-only commands first; explain any write command before running it

## Setup
- [ ] Official Platform-Tools installed; `adb version` works
- [ ] Data-capable cable; try another port/cable if undetected
- [ ] `adb devices` shows `device` (not `unauthorized`/`offline`)
- [ ] If unauthorized: unlock phone, approve prompt, re-run

## Collect facts
- [ ] Run `collect_device_info.sh` or `.ps1`
- [ ] Model, Android version/build, battery, free storage noted
- [ ] Exact symptom, error text, and when it started

## Common issues
- **Storage full:** largest apps/media identified; cloud backup checked before deleting
- **Battery drain:** battery usage screen, recent apps, temperature/charging check
- **App crashes:** app/OS versions, cache clear, update/reinstall from official store
- **Wi-Fi/data:** airplane mode toggle, other networks, SIM/APN from carrier
- **Update problems:** free space, battery/charge, official update path only

## Close-out
- [ ] Fix verified with the owner
- [ ] USB debugging turned off if no longer needed
- [ ] Written summary shared
