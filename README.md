# Network Mode Tile

A Quick Settings tile that opens Android's hidden **Phone info** screen
(`*#*#4636#*#*`), where you can switch the preferred network type between
**NR only** and **NR/LTE**.

No root or special permissions needed.

## Build on GitHub
1. Upload these files to a new repository (keep the folder structure, including `.github/`).
2. Open the **Actions** tab. The "Build APK" workflow runs on every push
   (or run it manually with **Run workflow**).
3. When it finishes, open the run and download **NetModeTile-debug-apk** under *Artifacts*.
   It downloads as a zip containing `app-debug.apk`.

## Build locally
```
./gradlew assembleDebug
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

## Use
1. Install the APK (allow installing from unknown sources).
2. Open the app and tap **Add tile to Quick Settings** (Android 13+), or add it manually:
   pull down Quick Settings → pencil icon → drag **Network mode** into the panel.
3. Tap the tile → choose the mode under *Set preferred network type*.

## Notes
- If your ROM blocks other apps from opening Phone info, the tile opens the dialer
  with the code prefilled. If nothing happens, delete the last `*` and retype it.
- Some ROMs reset this setting after a reboot or airplane mode.
- NR only means no signal where standalone 5G isn't available.
