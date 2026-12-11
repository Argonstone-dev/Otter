<div align="center">

# 🦦 Otter

**Video & Audio Downloader for Android**

*A modern upgrade and continuation of the legendary [Seal](https://github.com/JunkFood02/Seal) project.*

[![License: GPL-3.0](https://img.shields.io/badge/License-GPL%203.0-blue.svg)](LICENSE)
[![Android](https://img.shields.io/badge/Android-5.0%2B-green.svg)]()
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0-purple.svg)]()
[![Material You](https://img.shields.io/badge/Material%20You-Supported-orange.svg)]()

</div>

---

## 📖 About

**Otter** is an open-source Android application for downloading videos and audio from hundreds of websites.  
It is a **fork and active upgrade** of the original **Seal** (by JunkFood02), which had become stuck on older versions.

We modernized the codebase, bumped the download engine, refreshed the branding, and kept everything local-first.

### Why Otter?
- Original Seal development slowed down
- Need for newer yt-dlp + FFmpeg
- Cleaner package name and identity
- Sea otter mascot because otters are cute and they float while “holding” things (just like the app holds your downloads)

---

## ✨ Features

- Download video & audio from any site supported by **yt-dlp**
- High-quality format selection
- Playlist download support
- Embed thumbnails & metadata into audio files
- Subtitle embedding
- Built-in **aria2c** for faster downloads
- Custom yt-dlp command templates
- **In-app WebView browser** for logging in and saving cookies (cookies stay 100% on your device)
- Material Design 3 / Material You dynamic colors
- Clean, modern Kotlin + Jetpack Compose UI

---

## 🔧 Technical Upgrades (from Seal)

| Component              | Original Seal     | Otter (this fork)      |
|------------------------|-------------------|------------------------|
| Package name           | `com.junkfood.seal` | `com.argonstone.otter` |
| App name               | Seal              | Otter                  |
| Version                | 2.0.0-alpha.5     | **1.0.0**              |
| youtubedl-android      | 0.17.3            | **0.18.1**             |
| yt-dlp / FFmpeg / aria2c | Older bundled   | Latest available       |
| Theme                  | Theme.Seal        | Theme.Otter            |

---

## 🍪 Cookies & Privacy

Otter includes an in-app browser so you can log in to sites that require authentication.  
All cookies are stored **locally** on your device using Android’s `CookieManager` and the app’s own database.  
**Nothing is sent to any server.**

---

## 📥 Installation

1. Download the latest APK from the [Releases](../../releases) page
2. Prefer the `arm64-v8a` variant for most modern devices
3. Enable “Install from unknown sources” if needed

Or build it yourself:

```bash
git clone <this-repo>
cd Otter
./gradlew assembleGenericRelease
```

---

## 🛠️ Build Requirements

- Android Studio Ladybug or newer
- JDK 21
- Android SDK 35

---

## 🙏 Credits

- Original project: **[Seal](https://github.com/JunkFood02/Seal)** by JunkFood02
- Download engine: [yt-dlp](https://github.com/yt-dlp/yt-dlp)
- Android wrapper: [youtubedl-android](https://github.com/yausername/youtubedl-android)
- All previous contributors of Seal

This project is released under the same **GNU General Public License v3.0**.

---

## 🦦 Mascot

The app icon and mascot is a friendly **sea otter** floating on its back — because otters are adorable and they always seem to be multitasking while chilling in the water, just like this app.

---

<div align="center">
Made with ❤️ as a continuation of Seal
</div>
