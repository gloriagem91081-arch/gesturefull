# GestureFull

[English](README.md) | [繁體中文](README_zh-TW.md) | [简体中文](README_zh-CN.md)

LSPosed module. Makes the MIUI side back-gesture area full height. Stock MIUI limits the left/right gesture stubs to 60% of the screen height, so swiping back from the upper part does nothing; this module expands them to the full display height.

## Scope

`com.miui.home (MIUI system launcher)`

## Install

1. Download the APK from Releases and install it.
2. Enable the module in LSPosed Manager.
3. Tick the scope above.
4. Reboot (or force-stop the scoped app and reopen it).

## Notes

Tested on MIUI 13 / Android 12 (1080x2400): gesture stub frame changed from y=892..2332 to y=0..2400.

Requires LSPosed (or a compatible Xposed framework) and Android 8.0+.
