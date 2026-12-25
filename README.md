# Cathode-patch

Patched entitlement state for Cathode 2.0.

## Changes

- `decompiled/jadx/sources/defpackage/e71.java` — `EntitlementState` constructor forces `isPremium` to `true`.
- `decompiled/apktool/smali/e71.smali` — equivalent smali change used to rebuild the APK.

## Release assets

The release contains:

- `Cathode-modded.apks` — rebuilt split APK bundle (signed with a debug key).
- `Cathode-modded-licensePatched-with-luckyPatcher` — Lucky Patcher license-patched bundle.
