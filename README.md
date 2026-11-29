# Dynamic App Icon

Change an Android app's launcher icon at runtime — the technique apps use for festive or seasonal
icons — with the choice driven remotely by Firebase Remote Config.

## How it works

Android has no API to swap an app's icon directly. Instead, the manifest declares
`<activity-alias>` entries for the launcher activity, each with its own icon, all but one disabled.
Switching icons means enabling one alias and disabling the others with
`PackageManager.setComponentEnabledSetting` — see `iconutils/IconUtils.kt`.

- `MainActivityIconOne` and `MainActivityIconTwo` are the aliases, alongside the default
- The `icon` key in Remote Config decides which one is active, so the icon can change for every
  user without an app update
- A small typed wrapper over Remote Config (`remoteconfig/`) reads the key

## Run it

The repo includes `app/google-services.json` for its Firebase project. To use your own, replace it
and add an `icon` parameter in Remote Config. Note that launchers can take a moment to pick up the
change, and some restart the app when an alias is toggled.

---

Part of my portfolio — [gurdeepsaini.com/projects](https://www.gurdeepsaini.com/projects)
