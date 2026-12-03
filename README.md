# Muslim Ummah (মুসলিম উম্মাহ) - 100% Native Java Android App

**Muslim Ummah** is a 100% native Android application built using **Java** targeting **Android SDK 36** and **Android XML Layouts**.

- **Package Name**: `com.bparvej.muslimummah`
- **Version**: `1.0.1` (Build `1`)
- **Target SDK**: `36` (Android 15 / 16)

---

## 🌟 Key Features & Design Highlights

- 🎨 **Unified Design System**:
  - Reusable App Bar Header (`layout_app_bar.xml` / `MuslimToolbar.java`).
  - Material Vector Icons set (`ic_back`, `ic_close`, `ic_bell`, `ic_settings`, `ic_search`, `ic_nav_*`, `ic_nafl`, `ic_adhkar`, `ic_dua`, `ic_qibla`).
  - 18dp card radii, soft borders, 14dp rounded buttons, and Arabic pronunciation boxes (3dp Gold left border).
- 🎓 **Alem Panel ("আলেম প্যানেল - Coming Soon")**:
  - Feature showcasing prominent Islamic scholars (Mufti Dr. Mizanur Rahman Azhari, Shaykh Ahmadullah, Mufti Taqi Usmani) with "Coming Soon" status badges.
- 🌐 **Runtime Language Switching**: Dynamic Bengali (`bn`) and English (`en`) support.
- 📍 **Interactive Location Access & GPS**: Auto-detects device GPS location and updates prayer times.
- 🕌 **Real-Time Prayer Timings & Dynamic Waqt Clock**:
  - Displays dynamic start and end times for the active Waqt (`Zohor started: 11:42 AM • Zohor Ends : 02:53 PM`).
  - Active running Waqt column highlighted in Emerald Green (`#075B45`).
- ⚠️ **Makruh (Forbidden) Time Red Alert**:
  - Automatic detection of Sunrise, Zawwal (Midday), and Sunset prohibited windows with dynamic red alert gradient card styling.
- 🔔 **Alarm Settings Bottom Sheet Drawer**:
  - Toggles for Fajr, Dhuhr, Asr, Maghrib, Isha.
  - **5 & 10 Minute Pre-Waqt Offsets**.
  - 10-second Azan audio preview and exact alarm scheduling.
- 🔑 **Profile & Sign In / Registration**:
  - User avatar, "মুসাফির ব্যবহারকারী" badge, version footer (`Muslim Ummah v1.0.1 (Build 1) • Target SDK 36`), email/phone authentication screen (`AuthActivity`).

---

## 🛠️ Build & Release Instructions

```powershell
$env:JAVA_HOME="C:\Users\parvej\.jdks\jbr-17.0.14"
$env:ANDROID_PREFS_ROOT=$null
.\gradlew assembleRelease
```
- Output APK: `app/build/outputs/apk/release/app-release.apk`
- Keystore credentials stored in `publisher.md` and `muslimummah.jks`.
