# Muslim Ummah - Complete Native Java Architecture Guide

> **Target Audience**: Maintainers, Developers, and AI Assistant Agents extending or modifying the Muslim Ummah Android application.

---

## 1. Executive Summary & Architecture Overview

**Muslim Ummah** is a 100% native Android application built in **Java** using **Android XML Layouts**, **Material Components**, **SharedPreferences**, **HttpURLConnection**, **AlarmManager**, **SensorManager**, and **MediaPlayer**.

### Architecture & Activity Map
```
SplashActivity (1.8s Animated Intro)
  └── OnboardingActivity (Runtime Language & Permission Setup)
        └── MainActivity (BottomNavigationView Host & GPS Location Fetch)
              ├── HomeFragment (Live Ticker, Waqt Expiration Timer, Makruh Red Alert, 5 Daily Prayers)
              │     └── AlarmBottomSheetDialogFragment (Alarm Drawer with 5 & 10 min Pre-Offsets)
              ├── IbadatFragment (8 Module Cards Grid)
              │     ├── NaflPrayerActivity (Nafl Prayers & Niyyat)
              │     ├── AdhkarActivity (Adhkar & Interactive 0/10 Counter)
              │     ├── RestrictedTimesActivity (Prohibited Makruh Windows Guide)
              │     ├── FastingActivity (Sehri/Iftar & Iftar Dua)
              │     ├── QiblaActivity (SensorManager Qibla Compass)
              │     └── HalalBazaarActivity (Halal Business Directory)
              ├── MosquesFragment (Real-time Search Filter & Osm Nearby Mosque List)
              │     └── MosqueDetailActivity (Jama'at Schedule & Map Directions)
              ├── CalendarFragment (Hijri/Gregorian Date & Special Islamic Days)
              └── ProfileFragment (User Profile, Sign In/Register, Language Switch)
                    └── AuthActivity (Email/Phone Registration & Login)
```

---

## 2. Runtime Locale & Configuration Subsystem (`LocaleHelper.java` & `AppConfig.java`)

- **LocaleHelper.java**: Dynamically sets context configuration locale (`bn` or `en`) at runtime without requiring app restart.
- **config.xml**: Holds default environment constants (`config_base_lat`, `config_base_lng`, `config_base_location_name`, `config_mosque_search_radius_km`, `config_prayer_calc_method`, `config_prayer_api_base_url`, `config_osm_nominatim_api_url`).
- **AppConfig.java**: Thread-safe singleton managing `SharedPreferences` runtime overrides for location, search radius, calculation method, selected Azan tone, and selected language.

---

## 3. Core Native Subsystems

### A. Prayer Calculation, Waqt Expiration & Makruh Engine
- **PrayerRepository.java**: Asynchronous HttpURLConnection calling `https://api.aladhan.com/v1/timings`.
- **Waqt Expiration Calculation**: Calculates active waqt start and end time ("যোহর ওয়াক্ত শেষ: ০4:১৫ PM • আসর শুরু: ০4:২৫ PM").
- **MakruhDetector.java**: Calculates Sunrise (+15m), Zawwal (Midday, Dhuhr -12m), and Sunset (Maghrib -15m) prohibited windows, dynamically updating `HomeFragment`'s card to a red warning gradient (`#A72323` to `#D93838`).

### B. Azan Alarm & Pre-Waqt Offsets (`AzanScheduler.java` / `AzanAudioService.java`)
- **AlarmManager**: Schedules exact wakeup alarms.
- **Pre-Waqt Offsets**: Supports scheduling alarm at exact waqt, **5 minutes before**, or **10 minutes before**.
- **10-Second Playback Limit**: Automatically stops playback after 10 seconds via `Handler.postDelayed()`.
- **Audio Profiles**:
  - `R.raw.baitul_mukarrom` (`baitul-mukarrom`)
  - `R.raw.makkah` (`makkah`)
  - `R.raw.madinah` (`madinah`)
  - `R.raw.al_aqsa` (`al-aqsa`)

### C. Sensor-Driven Qibla Compass (`QiblaActivity.java`)
- Uses Android `SensorManager` (TYPE_ACCELEROMETER & TYPE_MAGNETIC_FIELD) to compute live azimuth orientation and point towards Qibla ($278^\circ$ WNW for Dhaka).

---

## 4. App Launcher Icon Assets

- **Vector Adaptive Icons**: `ic_launcher_mosque_foreground.xml` & `ic_launcher_mosque_background.xml`
- **Raster Density Icons**: Generated across `mipmap-mdpi` (48px), `mipmap-hdpi` (72px), `mipmap-xhdpi` (96px), `mipmap-xxhdpi` (144px), and `mipmap-xxxhdpi` (192px).

---

## 5. Build Instructions

```powershell
$env:JAVA_HOME="C:\Users\parvej\.jdks\jbr-17.0.14"
$env:ANDROID_PREFS_ROOT=$null
.\gradlew assembleRelease
```
