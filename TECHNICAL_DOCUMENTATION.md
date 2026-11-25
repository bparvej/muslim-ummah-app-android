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
              ├── IbadatFragment (8 Module Cards Grid with 120dp Min Height & 18dp Radii)
              │     ├── NaflPrayerActivity (Nafl Prayers & Niyyat via MuslimToolbar)
              │     ├── AdhkarActivity (Adhkar & Interactive 0/10 Counter via MuslimToolbar)
              │     ├── RestrictedTimesActivity (Prohibited Makruh Windows Guide via MuslimToolbar)
              │     ├── FastingActivity (Sehri/Iftar & Iftar Dua via MuslimToolbar)
              │     ├── QiblaActivity (SensorManager Qibla Compass via MuslimToolbar)
              │     └── HalalBazaarActivity (Halal Business Directory via MuslimToolbar)
              ├── MosquesFragment (Real-time Search Filter & Osm Nearby Mosque List)
              │     └── MosqueDetailActivity (Jama'at Schedule & Map Directions via MuslimToolbar)
              ├── CalendarFragment (Hijri/Gregorian Date & Special Islamic Days)
              └── ProfileFragment (User Profile, Sign In/Register, Language Switch)
                    └── AuthActivity (Email/Phone Registration & Login via MuslimToolbar)
```

---

## 2. Reusable Design System & App Bar Header

- **`layout_app_bar.xml`**: Reusable top bar header with Ivory background (`#F7F5EE`), 20dp horizontal padding, back arrow button (`ic_back.xml`), screen title (`titleScreen`), subtitle, and trailing action button.
- **`MuslimToolbar.java`**: Programmatically binds titles, back button navigation (`finish()`), and action click listeners across all 11 sub-activities.
- **Material Vector Icons Set**: Clean 24dp Material vector drawables (`ic_back.xml`, `ic_close.xml`, `ic_bell.xml`, `ic_settings.xml`, `ic_search.xml`, `ic_nav_*.xml`, `ic_nafl.xml`, `ic_adhkar.xml`, `ic_dua.xml`, `ic_qibla.xml`).

---

## 3. Core Design Tokens & Subsystems

### A. Color Scheme
- Primary `Emerald`: `#075B45`
- Hero Gradient End `EmeraldLight`: `#0E7C63`
- Accent `Gold`: `#D6B66D`
- Gold Text on Light `GoldText`: `#8D6D1F`
- App Background `Ivory`: `#F7F5EE`
- Surface `Surface`: `#FFFFFF`
- Text Primary `TextPrimary`: `#24312D`
- Text Secondary `TextSecondary`: `#68736D`
- Makruh Red Gradient: `#A72323` $\rightarrow$ `#D93838` with `#FFEB99` title

### B. Prayer Calculation, Waqt Expiration & Makruh Engine
- **PrayerRepository.java**: Asynchronous HttpURLConnection calling `https://api.aladhan.com/v1/timings`.
- **Waqt Expiration Calculation**: Calculates active waqt start and end time ("যোহর ওয়াক্ত শেষ: ০4:১৫ PM • আসর শুরু: ০4:২৫ PM").
- **MakruhDetector.java**: Calculates Sunrise (+15m), Zawwal (Midday, Dhuhr -12m), and Sunset (Maghrib -15m) prohibited windows, dynamically updating `HomeFragment`'s card to a red warning gradient (`#A72323` to `#D93838`).

### C. Azan Alarm & Pre-Waqt Offsets (`AzanScheduler.java` / `AzanAudioService.java`)
- **AlarmManager**: Schedules exact wakeup alarms.
- **Pre-Waqt Offsets**: Supports scheduling alarm at exact waqt, **5 minutes before**, or **10 minutes before**.
- **10-Second Playback Limit**: Automatically stops playback after 10 seconds via `Handler.postDelayed()`.

---

## 4. Build Instructions

```powershell
$env:JAVA_HOME="C:\Users\parvej\.jdks\jbr-17.0.14"
$env:ANDROID_PREFS_ROOT=$null
.\gradlew assembleRelease
```
