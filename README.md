# Muslim Ummah (মুসলিম উম্মাহ) - 100% Native Java Android App

**Muslim Ummah** is a 100% native Android application built using **Java** and **Android XML Layouts**.

---

## 🌟 Key Features

- 🌐 **Runtime Language Switching**: Dynamic Bengali (`bn`) and English (`en`) support.
- 📍 **Interactive Location Access & GPS**: Auto-detects device GPS location and updates prayer times.
- 🕌 **Real-Time Prayer Timings, Countdown & Waqt Expiration**:
  - Live 5 daily prayer timings + Sunrise and Imsak times.
  - Ticker countdown and Waqt expiration end time display.
- ⚠️ **Makruh (Forbidden) Time Red Alert**:
  - Automatic detection of Sunrise, Zawwal (Midday), and Sunset prohibited windows with dynamic red alert gradient card styling.
- 🔔 **Alarm Settings Bottom Sheet Drawer**:
  - Toggles for Fajr, Dhuhr, Asr, Maghrib, Isha.
  - **5 & 10 Minute Pre-Waqt Offsets**.
  - 10-second Azan audio preview and exact alarm scheduling.
- 📿 **8 Ibadat Module Cards**:
  - Nafl Prayers, Adhkar & Tasbih (interactive `0/10` counter), Masnoon Dua Library, Azan Alarms, Restricted Times, Ramadan & Fasting, Sunnah Fasting, Halal Directory.
- 🧭 **Sensor-Driven Qibla Compass**:
  - Real-time compass using Android `SensorManager` pointing to Qibla ($278^\circ$ WNW for Dhaka).
- 🔑 **Profile & Sign In / Registration**:
  - User avatar, "মুসাফির ব্যবহারকারী" badge, email/phone authentication screen (`AuthActivity`).
- 🎨 **Mosque Launcher Icon**:
  - Vector & PNG density launcher icons (`mdpi`, `hdpi`, `xhdpi`, `xxhdpi`, `xxxhdpi`).

---

## 🛠️ Build & Release Instructions

```powershell
$env:JAVA_HOME="C:\Users\parvej\.jdks\jbr-17.0.14"
$env:ANDROID_PREFS_ROOT=$null
.\gradlew assembleRelease
```
- Output APK: `app/build/outputs/apk/release/app-release.apk`
- Keystore credentials stored in `publisher.md` and `muslimummah.jks`.
