# BYD Destroyer Services

Reads your BYD's live data, controls its climate, and shares both with my other apps.

Only tested on a BYD Destroyer 05 (DiLink 3.0, Android 10). I'd like to support other cars too: [send me your car's logs](https://github.com/darkfakinaway69/BYD-Destroyer-Services#get-your-car-supported).

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/darkfakinaway69)

![Car section: battery, fuel, gear, range, driving style and tyres](docs/screenshots/main-light-6.png)

<details>
<summary><b>More screenshots</b></summary>

![Energy section](docs/screenshots/energy-light-3.png)

![Climate section](docs/screenshots/climate-light-3.png)

![Announce section](docs/screenshots/announce-light-3.png)

![App section](docs/screenshots/app-light-3.png)

![Some of the home screen widgets](docs/screenshots/widgets-light-3.png)

</details>

*Sample values shown.*

## Features

- **Car:** battery, fuel, range, gear, doors, lights, tyres and 12 V battery.
- **Climate:** power, temperature, fan, A/C, airflow, recirculation and defrost.
- **Energy:** learns how much your car really uses, then estimates your range and trips. Needs 30 km of driving first.
- **Google Maps:** gives the [patched Maps](https://github.com/darkfakinaway69/google-maps-automotive-for-byd-destroyer) your battery and fuel on arrival, for full EVs and hybrids.
- **Driving style:** shows Eco, Normal or Sport.
- **Announce:** says your own words when the car starts or the driving style changes, with up to 20 lines for each, picked at random.
- **Widgets:** 19 for the home screen, in any size.
- **Languages:** English, Español, Русский, 简体中文, Português (Brasil), ไทย and Bahasa Indonesia. Follows your head unit unless you pick one. The translations are drafts, so [corrections are welcome](https://github.com/darkfakinaway69/BYD-Destroyer-Services/issues).
- **Privacy:** other apps can only use it after you allow them.

**How accurate is it?** On test drives with my BYD Destroyer 05, a hybrid, the battery and fuel estimates on arrival in Google Maps have been very accurate so far. They still need testing on more trips and other cars, so please [tell me how close they are on yours](https://github.com/darkfakinaway69/BYD-Destroyer-Services/issues/new).

## Install

1. Download the APK from [Releases](https://github.com/darkfakinaway69/BYD-Destroyer-Services/releases) and install it.
2. Open it and pick your car under **App → Car model**.
3. On BYD, untick the app under **Disable Autostart**. Do this again after every update, or it stops starting with the car.

It checks for updates once a day. **Get test versions** also shows test versions, which come out earlier.

## Get your car supported

I can only add a car with its logs. Park, stay in **P**, then:

1. **Car check report (required):** **App → Check this car → Run car check → Guided check**. Follow every step, tap **Don't have this** for what your car lacks, then **Save to Downloads**.
2. **Driving data (for range and trips):** drive at least 30 km, then in **Energy** tap **Export readings** and **Export learned profile**.

[Open an issue](https://github.com/darkfakinaway69/BYD-Destroyer-Services/issues/new) with your model, trim and year, and attach the files. Issues are public, so look through the files first. The app doesn't put your location or chassis number (VIN) in them.

## For app makers

```kotlin
val uri = Uri.parse("content://com.gil.byd.destroyer.services.car")
val r = contentResolver.call(uri, "set_fan", null, bundleOf("level" to 3))
r?.getBoolean("ok")      // true / false
r?.getString("message")  // "Fan at 3."
```

All methods are in [CarApi.kt](app/src/main/java/com/gil/byd/destroyer/services/CarApi.kt): copy it into your app. Call `request_access` first, then open the app with the action `com.gil.byd.destroyer.services.action.REQUEST_ACCESS` so the user can allow yours. On Android 11 and newer, add `<queries><package android:name="com.gil.byd.destroyer.services"/></queries>`.

## Credits

Not affiliated with BYD or Google. More apps and patches: [darkfakinaway69](https://github.com/darkfakinaway69).
