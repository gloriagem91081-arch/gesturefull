# GestureFull

[English](README.md) | [繁體中文](README_zh-TW.md) | [简体中文](README_zh-CN.md)

LSPosed 模塊。把 MIUI 側滑返回手勢區改為全高。原廠 MIUI 把左右手勢區限制為屏幕高度的 60%，上半部分側滑返回無反應；此模塊將其擴展到整個屏幕高度。

## 作用域

`com.miui.home (MIUI system launcher)`

## 安裝

1. 從 Releases 下載 APK 並安裝。
2. 在 LSPosed 管理器啟用模塊。
3. 勾選上面的作用域。
4. 重啟（或強制停止作用域應用後重開）。

## 說明

已在 MIUI 13 / Android 12（1080x2400）實測：手勢區由 y=892..2332 變為 y=0..2400。

需要 LSPosed（或兼容的 Xposed 框架）及 Android 8.0 以上。
