# Chakra Tapper (Android Studio project)

This is a starter Android app project based on the supplied landscape gameplay recording. It adds a floating Start/Stop button and repeats an accessibility gesture at the approximate centre of the screen, where the recording shows the TAP prompt.

## Build
Open this folder in Android Studio, allow Gradle sync, then Build > Build Bundle(s) / APK(s) > Build APK(s).

## Use
1. Install the debug APK on the Android phone.
2. Open Chakra Tapper and grant **Display over other apps**.
3. Enable **Chakra Tapper controls** under Android Accessibility settings.
4. Open the game in landscape and press Start Training.
5. When the TAP prompt is visible, tap the floating **START TAPS** button.
6. Tap **STOP TAPS** to stop.

## Important limitations
- The first version does **not** use visual recognition. It taps the approximate centre every 350 ms while enabled.
- Start it only while the TAP prompt is visible; otherwise it may tap whatever is at screen centre.
- It does not detect completion or stop automatically.
- The exact tap position may need adjustment for a different screen layout or game UI.
