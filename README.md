# BYD Destroyer Services (Beta)

A small background app that lets other apps control a BYD car's climate. No root, nothing added to the screen.

![BYD Destroyer Services](docs/screenshots/main-light.png)

## Features
- **Climate:** temperature, fan, A/C, recirculation, airflow and defrost.
- **For other apps:** one simple API (see below). BYD Destroyer Assistant uses it for voice commands.
- **You decide:** apps signed by the same developer work right away; any other app must be allowed once. One switch turns all app access off.
- **Try it:** test every control from the app's screen.
- **Easy to remove:** uninstall it, and apps that use it just lose car controls.
- **Tested on:** BYD Destroyer 05 only. Other BYD models may not work (yet).

## For app makers
```kotlin
val uri = Uri.parse("content://com.overlay.byd.destroyer.services.car")
val r = contentResolver.call(uri, "set_fan", null, bundleOf("level" to 3))
r?.getBoolean("ok")      // true / false
r?.getString("message")  // "Fan at 3." (short text you can show or read aloud)
```
Methods: `info`, `request_access`, `get_state`, `set_power`, `set_ac`, `set_temperature`, `set_fan`, `set_recirculation`,
`set_airflow`, `set_defrost`. Arguments and reply keys are in [CarApi.kt](app/src/main/java/com/overlay/byd/destroyer/services/CarApi.kt)
(copy that file into your app). On Android 11+, add `<queries><package android:name="com.overlay.byd.destroyer.services"/></queries>`.

First time: call `request_access`, then open the app with the action `com.overlay.byd.destroyer.services.action.REQUEST_ACCESS`
so the user can allow your app.
