# Task Checklist: Web Top App Bar, Waqt Start/End Times, Emerald Waqt Highlight & Mosque Search Fix

- `[/]` 1. Web View Top App Bar & Active Waqt Start/End Times
  - `[ ]` Update `fragment_home.xml` with web header layout (Logo, Title, Location badge, Bell & Settings buttons)
  - `[ ]` Create `bg_active_waqt_chip.xml`
  - `[ ]` Update `HomeFragment.java` with Waqt Start & End calculation and Emerald highlight
- `[ ]` 2. Mosque Search Filter Fix & UI Upgrade
  - `[ ]` Update `fragment_mosques.xml` search input card
  - `[ ]` Update `MosqueAdapter.java` & `MosquesFragment.java` real-time search filter
- `[ ]` 3. Build & Release Verification
  - `[ ]` Execute Gradle assembleRelease build with JDK 17
  - `[ ]` Install and run on emulator via ADB
  - `[ ]` Update `README.md` & `TECHNICAL_DOCUMENTATION.md`
  - `[ ]` Git commit and push
