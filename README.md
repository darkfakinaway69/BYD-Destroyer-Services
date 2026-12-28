## BYD DESTROYER SUITE

Apps, [Morphe](https://morphe.software) patches, and tools made to work together on BYD Destroyer 05 (DiLink) head units without Google services:

**Apps**
- **[BYD Destroyer Assistant](https://github.com/darkfakinaway69/BYD-Destroyer-Assistant)** — A Gemini voice assistant overlay using your own API key, with custom themes (default **Dusty Nebula**), permanent bubble mode, wake word support, and hands-free car & camera control.
- **[BYD Destroyer Services](https://github.com/darkfakinaway69/BYD-Destroyer-Services)** — Background service that reads live car data and **integrates climate control into BYD Destroyer Assistant's voice commands**. It also powers **real-time battery, fuel, and range estimates inside the patched Google Maps Automotive** EV/Hybrid planner and Car info live card, plus home screen widgets for car status, tyres, levels, fuel use, driving style, and climate control.
- **[BYD Destroyer Camera](https://github.com/darkfakinaway69/BYD-Destroyer-Camera)** — App for taking photos, Night shots, videos, and time lapses for fun (not intended for continuous dashcam security recording), with HDR, 22 color palettes, and voice control via BYD Destroyer Assistant.
- **[BYD Destroyer Launcher](https://github.com/darkfakinaway69/BYD-Destroyer-Launcher)** — A Material 3 home screen with widgets, a floating dock, and an apps list, with car cards from BYD Destroyer Services.

**Morphe Patches**
- **[Google Maps Automotive](https://github.com/darkfakinaway69/google-maps-automotive-for-byd-destroyer)** — MicroG-RE & Android 10 support, EV/Hybrid battery & fuel planner, 3D vehicle icon, voice engine, Now playing & Car info live cards, and BYD Destroyer Assistant button integration.
- **[YouTube Music & Spotify](https://github.com/darkfakinaway69/ytmusic-spotify-for-byd-destroyer)** — Adds Now playing live card & lyrics support for the patched Google Maps Automotive, and BYD Destroyer Assistant autoplay integration for BYD head units.
- **[Files by Google](https://github.com/darkfakinaway69/files-by-google-for-byd-destroyer)** — MicroG-RE, Android 10, and USB drive support for Files by Google on DiLink head units.
- **[Files (DocumentsUI)](https://github.com/darkfakinaway69/documentsui-for-byd-destroyer)** — Runs Google's Files (DocumentsUI) on Android 10 BYD head units with internal storage, Downloads, SD card, and USB drive support.
- **[Google TTS Morphe](https://github.com/darkfakinaway69/google-tts-for-byd-destroyer)** — Google's text-to-speech voices in 81 languages and variants on head units without Google services, for the patched Google Maps Automotive, BYD Destroyer Assistant, BYD Destroyer Services, and other apps.

**Tools**
- **[LiveKit wake word maker](https://github.com/darkfakinaway69/livekit-wakeword-maker)** — Generates custom on-device `.onnx` wake word models on your own Windows PC, free, for BYD Destroyer Assistant 1.1.12 and newer. An NVIDIA graphics card is recommended; without one it takes many hours.

---

# BYD Destroyer Services

A small background app that lets other apps read your BYD's live state and control its climate — no root, nothing intrusive added to the screen.
Made for the **BYD Destroyer 05 Dynamic**. The **Premium** and **BYD Seagull (Full EV)** can be picked too (under **Car model**), though they haven't been tested on a car yet.

> **Want your BYD supported?** I can only add a car with its logs. See [which logs to send](#get-your-car-supported).

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/darkfakinaway69)

![Car section: battery, fuel, gear, range, driving style, 12 V battery and tyres with soft-ridged Destroyer 05 drawing](docs/screenshots/main-light-5.png)

![Energy section: range and trips, learned energy use, drive mode and fuel](docs/screenshots/energy-light-2.png)

![Climate section, with example voice commands](docs/screenshots/climate-light-3.png)

![Announce section: the voice, a message at the car's startup and the driving style, each with its own words](docs/screenshots/announce-light-2.png)

![App section: car model, Hybrid/Full EV powertrain switch, car colour, battery capacity, updates](docs/screenshots/app-light-3.png)

*Sample values shown.*

## Get your car supported

I don't have every BYD, so to support yours **you must send me its logs**. Park the car, stay in **P**, then:

1. **Car check report (required):** open **App → Check this car → Run car check → Guided check**. Fill in your car's details, follow every step and tap **"Don't have this"** for what your car lacks. At the end, tap **Save to Downloads**. The file is `BYD-Destroyer-Services-car-check-….txt`. The Quick check alone isn't enough.
2. **Drive readings and learned profile (for range and trip estimates):** leave the app installed and drive at least 30 km. Then open **Energy** and tap **Export readings** (`drive-log-….csv`) and **Export learned profile** (`learned-profile-….json`).

[Open an issue](https://github.com/darkfakinaway69/BYD-Destroyer-Services/issues/new) with your **model, trim and year**, and attach the files. Issues are public, so look through the files first: they hold car readings, head unit details, this app's recent activity and what you typed in the check. The app doesn't put your location or chassis number (VIN) in them.

## Why Energy Learning?

Google Maps can predict your **arrival battery percentage** and plan charging stops automatically, but natively that feature is limited to **full battery-electric vehicles (BEVs)** on **Android Automotive OS (Google built-in)** — such as select Volvo, Polestar, Ford, Renault, and GM models — plus a limited set of compatible BEVs via Android Auto. **Plug-in hybrids (PHEVs)** and standard hybrids aren't supported for arrival battery percentages or hybrid fuel-usage estimates.

**BYD Destroyer Services** bridges that gap by learning directly from how *your* car actually drives:
- Builds a personalized **energy & efficiency profile** from everyday trips — speed/road-load behavior, base and A/C draw by outside temperature, battery-level behavior, regenerative braking (Standard or Larger), and engine/EV driving patterns.
- Tracks **real fuel use** from the fuel gauge, refuels, and distance driven (in both km/L and L/100 km).
- Today, that learned model powers **Range now**, **Trip estimate**, and **Export learned profile** right inside the app's **Energy** section.
- It also gives the patched **Google Maps** its **battery and fuel on arrival**, bringing EV-style trip predictions to PHEVs like the Destroyer 05, and corrects Maps' estimate by what your car really used on its routes.

## Features

- **Climate:** on/off, A/C (cooling), temperature 17–33°C, fan 1–7, recirculation, auto mode, max cooling, airflow (face, face + feet, feet, feet + windshield, windshield, face + windshield, face + feet + windshield), front and rear defrost, and outside temperature.
- **Car info:** battery (with estimated kWh remaining: 8.3 kWh Dynamic, 18.3 kWh Premium, or enter your own), fuel, range, distance, doors, driver window, lights, and tyre pressure & temperature — updated every 2 seconds. Read only.
- **Car drawing:** Destroyer 05 illustration with subtle sculpted hood ridges, matching background gradient, open doors, headlights, tail-light glow, rear fog glow, and tyre pressure/temperature. Paint colour (**Cosmos Black**, **Arctic White**, **Harbour Grey**, **Quartz Blue**) and sunroof are set here and shared with the home screen widget and patched Google Maps.
- **Full EV & Hybrid support:** pick **Hybrid** or **Full EV** under **Status → Powertrain** (automatically set when picking **BYD Seagull**). In Full EV mode, energy learning works without a fuel gauge or engine, range and trip estimates run battery-only down to 0%, and fuel-only rows/controls are hidden.
- **Sections:** Cleanly organized into **Car**, **Energy**, **Climate**, **Announce**, and **App**.
- **Energy & learning:** Continuous efficiency learning, **Drive mode** (showing the real battery level the car keeps and whether the engine is running), **Range now**, **Trip estimate**, real fuel-use tracking, and **Export learned profile**. Range and trip estimates appear after 30 km of driving and get more accurate the more you drive.
- **Auto and Save:** reads which one the car is in and the battery percentage that is set, and the estimates follow it.
- **Eco, Normal, Sport (being tested):** shows which one is on and switches it, also while driving, from the app or a 3-in-1 widget.
- **Announce (off until you turn it on):** says your own words when you start the car, and when it changes to Eco, Normal or Sport, with the speech app and voice you choose, on the car's navigation volume.
- **12 V battery:** its voltage in the Car section, if the car reports it.
- **Checked with the car:** every climate change is read back; if the car missed it, it's sent again.
- **For other apps:** one simple API (see below). **BYD Destroyer Assistant** uses it for voice commands.
- **You decide:** apps from the same developer work right away; any other app must be allowed once. One switch turns all app access off.
- **Try it:** test every control from the app's screen.
- **Voice commands:** example phrases for BYD Destroyer Assistant, grouped by feature.
- **Check this car:** offers a **Guided check** (car details with Full EV toggle, before/after steps for lights, hybrid/Save, driving style, and regen with a **"Don't have this"** button on every step, plus optional parked control tests) or a **Quick check** read-only report, saved to Downloads or shared.
- **Instrument cluster check:** tests whether the car's instrument cluster can display a song name across 6 music sources (parked in P only); results are saved/shared and automatically included in the Car check report.
- **Easy to remove:** uninstall it, and apps that use it simply lose car controls.

## Home screen widgets

![Some of the home screen widgets](docs/screenshots/widgets-light-2.png)

20 widgets for any launcher that supports Android widgets, each its own entry in the widget list:

- **Car:** Gear, mode and range · Battery and fuel · Fuel use · Tyres, doors and lights · Drive mode, gear, range · Driving style (Eco, Normal, Sport).
- **Climate buttons:** Climate power, Auto, A/C, Fan only, Circulation, Front defrost, Rear and mirror defrost, Max cool.
- **Climate controls:** Temperature, Fan speed, Airflow, All buttons, Temperature and fan, or Everything in one.
- **Any size:** from one small tile to the whole screen; a small one shows fewer things, so it stays easy to read and tap.
- **Matching colors:** on BYD Destroyer Launcher they take the launcher's colors (App › Theme › **Match launcher colors**).

## BYD Destroyer 05 (Dynamic and Premium)

- **Side mirror heating:** heats with the rear defrost. *"Defrost my side mirrors"* turns it on.
- **One cabin temperature:** both temperature dials are linked.
- **Windows and locks:** status of what your car reports (the Dynamic reports only the driver window).

## Updates

The app checks for a new version once a day and notifies you when one is ready; tap **Install** under **Updates**. Turn on **Get test versions** to also receive pre-release builds.

## For app makers

```kotlin
val uri = Uri.parse("content://com.gil.byd.destroyer.services.car")
val r = contentResolver.call(uri, "set_fan", null, bundleOf("level" to 3))
r?.getBoolean("ok")      // true / false
r?.getString("message")  // "Fan at 3." (short text you can show or read aloud)
```

Methods: `info`, `request_access`, `get_state`, `set_power`, `set_ac`, `set_temperature`, `set_fan`, `set_recirculation`,
`set_airflow`, `set_defrost`, `set_auto`, `set_max_cooling`, `get_car_info`, `get_arrivals`. Arguments and reply keys are in [CarApi.kt](app/src/main/java/com/gil/byd/destroyer/services/CarApi.kt)
(copy that file into your app). On Android 11+, add `<queries><package android:name="com.gil.byd.destroyer.services"/></queries>`.

First time: call `request_access`, then open the app with action `com.gil.byd.destroyer.services.action.REQUEST_ACCESS`
so the user can allow your app.

