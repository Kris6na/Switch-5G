# Switch 5G

A Quick Settings tile that opens Android's hidden **Phone info** screen
(`*#*#4636#*#*`), where you can switch the preferred network type between
**NR only** and **NR/LTE**.

No root or special permissions needed.

## Build on GitHub
1. Upload these files to a new repository (keep the folder structure, including `.github/`).
2. Open the **Actions** tab. The "Build Switch 5G" workflow runs on every push
   (or run it manually with **Run workflow**).
3. When it finishes, open the run and download **Switch-5G-debug-apk** under *Artifacts*.
   It downloads as a zip containing `app-debug.apk`.

## Manual run options
In **Actions → Build Switch 5G → Run workflow** you can tick:
- **make_release**: builds a release APK and publishes it under *Releases* (tag `v1.0.<run number>`).
- **clear_runs**: deletes all previous workflow runs first.
- **clear_releases**: deletes all existing releases and tags first.

Pushes always build a debug APK only.

### Signing (recommended for releases)
Without a keystore, release APKs are signed with a temporary key that changes every
run, so you'd have to uninstall before installing a newer release. To avoid that, add
these repository secrets (Settings → Secrets and variables → Actions):
`KEYSTORE_BASE64` (your .jks file, base64-encoded), `KEYSTORE_PASSWORD`, `KEY_ALIAS`, and optionally `KEY_PASSWORD` (defaults to the keystore password).

Create a keystore once with:
```
keytool -genkeypair -v -keystore release.jks -alias switch5g -keyalg RSA -keysize 2048 -validity 10000
base64 -w0 release.jks
```

## Build locally
```
./gradlew assembleDebug
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

## Use
1. Install the APK (allow installing from unknown sources).
2. Open the app and tap **Add tile to Quick Settings** (Android 13+), or add it manually:
   pull down Quick Settings → pencil icon → drag **Switch 5G** into the panel.
3. Tap the tile → choose the mode under *Set preferred network type*.

## Notes
- If your ROM blocks other apps from opening Phone info, the tile opens the dialer
  with the code prefilled. If nothing happens, delete the last `*` and retype it.
- Some ROMs reset this setting after a reboot or airplane mode.
- NR only means no signal where standalone 5G isn't available.
