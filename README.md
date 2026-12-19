# BYD Destroyer Services
A small background app that lets other apps control a BYD car's climate. No root, nothing added to the screen.
Made for the **BYD Destroyer 05 Dynamic**. The Premium can be picked too (under Car model), but hasn't been tested.

![BYD Destroyer Services](docs/screenshots/main-light-2.png)

## Features
- **Climate:** on/off, A/C (cooling), temperature 17–33°C, fan 1–7, recirculation, auto mode, max cooling, airflow (face, face + feet, feet, feet + windshield, windshield, face + windshield, face + feet + windshield), front and rear defrost, and the outside temperature.
- **Car info:** battery (with about how many kWh are left: 8.3 kWh Dynamic, 18.3 kWh Premium, or enter your own), fuel, range, distance, doors, the driver window and tyre pressure, updated every 2 seconds. Read only.
- **Tyre pressure and temperature:** on a drawing of the car, which also shows open doors and the headlights. The same card as in the patched Google Maps.
- **Your real fuel use:** from the fuel gauge, the litres you fill in and the distance driven.
- **Checked with the car:** every change is read back; if the car missed it, it's sent again.
- **For other apps:** one simple API (see below). BYD Destroyer Assistant uses it for voice commands.
- **You decide:** apps from the same developer work right away; any other app must be allowed once. One switch turns all app access off.
- **Try it:** test every control from the app's screen.
- **Voice commands:** example phrases for BYD Destroyer Assistant, by feature.
- **Check this car:** a report (saved to Download, or share it) so other BYD models can be added. It can also test the windows and locks, if you choose to.
- **Easy to remove:** uninstall it, and apps that use it just lose car controls.

### BYD Destroyer 05 (Dynamic and Premium)
- **Side mirror heating:** heats with the rear defrost. "Defrost my side mirrors" turns it on.
- **One cabin temperature:** both temperature dials are linked.
- **Windows and locks:** the status of what your car reports (the Dynamic reports only the driver window).


## Updates

The app checks for a new version once a day and tells you in a notification when one is ready; press **Install** under **Updates**. Turn on **Get test versions** to also get test versions.

## For app makers
```kotlin
val uri = Uri.parse("content://com.overlay.byd.destroyer.services.car")
val r = contentResolver.call(uri, "set_fan", null, bundleOf("level" to 3))
r?.getBoolean("ok")      // true / false
r?.getString("message")  // "Fan at 3." (short text you can show or read aloud)
```
Methods: `info`, `request_access`, `get_state`, `set_power`, `set_ac`, `set_temperature`, `set_fan`, `set_recirculation`,
`set_airflow`, `set_defrost`, `set_auto`, `set_max_cooling`, `get_car_info`. Arguments and reply keys are in [CarApi.kt](app/src/main/java/com/overlay/byd/destroyer/services/CarApi.kt)
(copy that file into your app). On Android 11+, add `<queries><package android:name="com.overlay.byd.destroyer.services"/></queries>`.

First time: call `request_access`, then open the app with the action `com.overlay.byd.destroyer.services.action.REQUEST_ACCESS`
so the user can allow your app.
