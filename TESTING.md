# Release validation

WearKeyboard v0.1.11, version code 12.

| Environment | Observed results |
| --- | --- |
| API 28 emulator | Installation and upgrade, built-in character input, keyboard pages, sleep/wake recovery |
| Physical API 30 watch | Keyboard buttons, terminal input and command submission |
| Physical API 33 watch | Built-in test activity and Kali terminal input |

Runtime results include manual observations. They are not exhaustive automated tests.

The API 28 emulator rejected input when Android was dozing and its input connection was inactive. Waking it restored the existing connection and character delivery. No power-management permissions were added.

## Limitations

- Physical API 28 confirmation remains outstanding.
- NetHunter Terminal was not tested on the API 28 x86 emulator because the available terminal APK lacked native 32-bit x86 libraries.
- Compatibility with every Wear OS model and firmware is not claimed.
- Shell completion and history depend on the receiving shell. Exact per-press byte counts for every special key were not exhaustively verified.

## Integrity

APK SHA-256: `76ed56cf78e988b05440954351bf6b79dca90186422a3dd3082e31a35fc8fbe8`

Signing certificate SHA-256: `8cf9a7d7374e4c211e534f441cc438165c2da6483c00fb01a75de46e60d6a8ff`

Certificate: CN=WearKeyboard Development; RSA 2048; APK signature scheme v3. The original signing identity is preserved. No private signing material is included.
