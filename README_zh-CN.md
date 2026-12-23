# GestureFull

[English](README.md) | [繁體中文](README_zh-TW.md) | [简体中文](README_zh-CN.md)

LSPosed 模块。把 MIUI 侧滑返回手势区改为全高。原厂 MIUI 把左右手势区限制为屏幕高度的 60%，上半部分侧滑返回无反应；此模块将其扩展到整个屏幕高度。

## 作用域

`com.miui.home (MIUI system launcher)`

## 安装

1. 从 Releases 下载 APK 并安装。
2. 在 LSPosed 管理器启用模块。
3. 勾选上面的作用域。
4. 重启（或强制停止作用域应用后重开）。

## 说明

已在 MIUI 13 / Android 12（1080x2400）实测：手势区由 y=892..2332 变为 y=0..2400。

需要 LSPosed（或兼容的 Xposed 框架）及 Android 8.0 以上。
