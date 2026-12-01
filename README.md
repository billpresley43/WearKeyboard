## Project Status

WearKeyboard is now a legacy standalone project.

Active development has moved to **WearHunter Terminal**,
which integrates WearKeyboard directly into a circular
Wear OS terminal.

**New project:**
https://github.com/billpresley43/WearHunter-Terminal

**Latest terminal releases:**
https://github.com/billpresley43/WearHunter-Terminal/releases

Existing WearKeyboard releases and source code remain
available for users who prefer a standalone keyboard.

Thank you to everyone who helped develop and test this project.

---

# WearKeyboard v0.1.11

A lightweight Android input method for small, round Wear OS displays and terminal use.

Public maintainer: Bill Presley.

## Features

- Lowercase and uppercase letters, numbers and symbols.
- Long-press secondary characters, Shift, Caps Lock and Ctrl.
- Escape, Tab, directional keys, Space, Backspace and Enter.
- Built-in input test activity.
- No additional application permissions requested. No root requirement for the keyboard itself.

## Compatibility

Minimum Android API 28; target API 33. Validated on an API 28 emulator and physical API 30 and API 33 watches. Physical API 28 testing remains pending. See TESTING.md for limitations.

NetHunter Terminal and Kali are separate projects and are not included. This is an independent community contribution, not an official Kali or OffSec release.

## Installation

Enable ADB debugging on your watch and connect it using its supported debugging method. Identify the intended device:

```sh
adb devices
```

Replace DEVICE with the watch's ADB serial. Record the current keyboard before installing or selecting WearKeyboard:

```sh
adb -s DEVICE shell settings get secure default_input_method
adb -s DEVICE shell ime list -s
adb -s DEVICE install -r WearKeyboard-v0.1.11.apk
adb -s DEVICE shell ime enable com.simplesecurity.wearkeyboard/.WearInputService
adb -s DEVICE shell ime set com.simplesecurity.wearkeyboard/.WearInputService
adb -s DEVICE shell am start -n com.simplesecurity.wearkeyboard/.TestActivity
```

Keep an alternative keyboard enabled. Restore the previous keyboard with `adb -s DEVICE shell ime set ORIGINAL_IME_ID` (substitute the recorded identifier). Only uninstall WearKeyboard after restoring a working alternative. Downgrading may require uninstallation and erase application data.

If the keyboard is visible but does not enter characters, wake the watch fully from ambient or doze mode and retry. Disable debugging when no longer needed.

## Integrity

Run `sha256sum -c SHA256SUMS` from the extracted release directory. See BUILD.md for independent builds and signing.

## License

0BSD. See LICENSE for the original license notice.
