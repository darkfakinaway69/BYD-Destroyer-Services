package com.gil.byd.destroyer.services

/**
 * The public contract other apps use (copy this file into your app, or just use the strings).
 * This file is also in the public repo, so its comments are for other app makers.
 *
 *   val r = contentResolver.call(Uri.parse("content://" + CarApi.AUTHORITY), CarApi.SET_FAN, null,
 *               Bundle().apply { putInt(CarApi.LEVEL, 3) })
 *   r.getBoolean(CarApi.OK)   r.getString(CarApi.MESSAGE)   r.getString(CarApi.ERROR)
 *
 * Every reply has OK (true/false) and MESSAGE (short English text that can be shown or read aloud).
 * Failed replies also have ERROR (one of the ERR_ values). Replies to set_* and get_state include the climate state.
 *
 * Access: INFO always works. Everything else needs the user's approval, except apps signed with the same key as
 * this app. Unknown apps call REQUEST_ACCESS once, then open ACTION_REQUEST_ACCESS so the user can allow them.
 */
object CarApi {
    const val AUTHORITY = "com.gil.byd.destroyer.services.car"
    const val PACKAGE = "com.gil.byd.destroyer.services"
    const val ACTION_REQUEST_ACCESS = "com.gil.byd.destroyer.services.action.REQUEST_ACCESS"
    const val API_VERSION = 19    // 19: GET_CAR_INFO has DRIVE_STYLE. 18: CAR_COLOUR in INFO and GET_CAR_INFO. 17: GET_ARRIVALS takes ROUTE_TAKES, and gives ROAD_ONLY_N, LOSS_SPEEDS, LOSS_WATTS and CORRECTION; LOSS_BRAKING is learned. 16: GET_ARRIVALS. 15: GET_CAR_INFO has the energy model in Google's own parts (ROAD_CONSTANT_N, ROAD_QUADRATIC_N, AUX_BASE_W, AUX_AC_W_PER_C) and the climate it needs (AC_ON, TEMP_OUTSIDE, TEMP_SET). 14: GET_CAR_INFO has the learned formula (LEARNED_FORMULA, LEARNED_WH_PER_LITRE, LEARNED_KM) and the road load for Maps (ROAD_ROLLING_N, ROAD_DRAG_N); the LEARNED_* figures now come from it. 13: LIGHTS has the front and rear fog lamps; LEARNED_EV_FUEL_USE. 12: GET_CAR_INFO has TANK and the energy use learned while driving (LEARNED_*). 11: GET_CAR_INFO has GEAR, and changes to the gear, lights, doors and windows are announced on content://com.gil.byd.destroyer.services.car/car_info (ContentObserver) while an app reads the car. 10: GET_CAR_INFO has DRIVE_MODE, BATTERY_HOLD, ENGINE_RPM, ENGINE_POWER, ENERGY_STATE. 9: GET_CAR_INFO has BATTERY_CAPACITY and BATTERY_ENERGY, INFO has BATTERY_CAPACITY. 8: GET_CAR_INFO has PRESSURE_UNIT. 2: INFO also has CAR_MODEL and MIRRORS_WITH_REAR. 3: SET_AUTO, SET_MAX_COOLING, 3 more airflow modes, TEMP_OUTSIDE. 4: GET_CAR_INFO. 5: LIGHTS. 6: TYRE_TEMPS. 7: LIGHTS has the turn signals, INFO has CAR_TRIM and HAS_SUNROOF

    // Methods
    const val INFO = "info"                       // -> VERSION, API, AVAILABLE, MODEL, TESTED_ON, ACCESS, CAR_MODEL, MIRRORS_WITH_REAR
    const val REQUEST_ACCESS = "request_access"   // -> ACCESS
    const val GET_STATE = "get_state"
    const val SET_POWER = "set_power"             // ON (climate system on/off)
    const val SET_AC = "set_ac"                   // ON (compressor / cooling; off = fan only)
    const val SET_TEMPERATURE = "set_temperature" // CELSIUS (17-33, else refused with ERR_BAD_VALUE), ZONE (driver | passenger | both, default both)
    const val SET_FAN = "set_fan"                 // LEVEL (FAN_MIN..FAN_MAX, usually 1-7)
    const val SET_RECIRCULATION = "set_recirculation" // ON (true = inside air, false = outside air)
    const val SET_AIRFLOW = "set_airflow"         // MODE (face | face_feet | feet | feet_windshield; since API 3 also
                                                  // windshield | face_windshield | face_feet_windshield)
    const val SET_DEFROST = "set_defrost"         // WHERE (front | rear), ON
    const val SET_AUTO = "set_auto"               // ON (the car picks fan and airflow itself; off = manual). Since API 3
    const val SET_MAX_COOLING = "set_max_cooling" // ON. Since API 3

    const val GET_CAR_INFO = "get_car_info"       // read only: the "Car info" keys below. Since API 4
    const val GET_ARRIVALS = "get_arrivals"       // read only: battery and fuel on arrival, for a navigation app. Since API 16, see below

    // Arguments
    const val ON = "on"
    const val CELSIUS = "celsius"
    const val ZONE = "zone"
    const val LEVEL = "level"
    const val MODE = "mode"
    const val WHERE = "where"

    // Reply keys
    const val OK = "ok"
    const val ERROR = "error"
    const val MESSAGE = "message"
    const val VERSION = "version"
    const val API = "api"
    const val AVAILABLE = "available"
    const val MODEL = "model"
    const val TESTED_ON = "tested_on"
    const val ACCESS = "access"                   // allowed | pending | denied | off
    const val CAR_MODEL = "car_model"             // the car picked in this app ("BYD Destroyer 05")
    const val CAR_TRIM = "car_trim"               // its trim ("Dynamic", "Premium"). Since API 7
    const val CAR_COLOUR = "car_colour"           // paint colour id (cosmos_black, arctic_white, harbour_grey, quartz_blue). Since API 18
    const val HAS_SUNROOF = "has_sunroof"         // true: this trim has one. Since API 7
    const val MIRRORS_WITH_REAR = "mirrors_with_rear" // true: the rear defrost also heats the side mirrors
    // State (missing when the car doesn't report it)
    const val POWER = "power"
    const val AC = "ac"
    const val TEMP_DRIVER = "temp_driver"
    const val TEMP_PASSENGER = "temp_passenger"
    const val FAN = "fan"
    const val FAN_MIN = "fan_min"
    const val FAN_MAX = "fan_max"
    const val AIRFLOW = "airflow"
    const val RECIRCULATION = "recirculation"
    const val DEFROST_FRONT = "defrost_front"
    const val DEFROST_REAR = "defrost_rear"
    const val AUTO = "auto"                       // since API 3
    const val MAX_COOLING = "max_cooling"         // since API 3
    const val TEMP_OUTSIDE = "temp_outside"       // °C, since API 3

    // Car info (GET_CAR_INFO, since API 4; missing when the car doesn't report it). Km, percent, L/100 km.
    const val BATTERY = "battery"
    const val BATTERY_CAPACITY = "battery_capacity"   // double, kWh: the model's (Dynamic 8.3, Premium 18.3) or the person's own. In INFO and GET_CAR_INFO, since API 9
    // Hybrid, since API 10, NOT confirmed while driving yet (read parked: hev, 50%, 0 rpm).
    const val DRIVE_MODE = "drive_mode"               // ev | force_ev | hev | fuel | keep | stop
    const val DRIVE_STYLE = "drive_style"             // eco | normal | sport | snow | mud | sand, as the car says; missing when it doesn't. Read only: it can't be changed. Since API 19
    const val BATTERY_HOLD = "battery_hold"           // int %, the battery level set in the car for Save. It only counts while BATTERY_SAVE is true
    const val BATTERY_SAVE = "battery_save"           // boolean, true: the car is in Save (it keeps BATTERY_HOLD), false: in Auto. Missing when the car doesn't say. Since API 16
    const val ENGINE_RPM = "engine_rpm"               // int, 0 = engine off
    const val ENGINE_POWER = "engine_power"           // int, BYD's engine power number (-100..300, probably kW)
    const val ENERGY_STATE = "energy_state"           // int, BYD's raw ENERGY_STATE_* (17 fuel drive, 18 generating, 23 idling…)
    const val BATTERY_ENERGY = "battery_energy"       // double, kWh left: BATTERY % of the capacity. Since API 9
    const val FUEL = "fuel"
    const val RANGE_ELECTRIC = "range_electric"
    const val RANGE_FUEL = "range_fuel"
    const val DISTANCE = "distance"
    const val DISTANCE_ELECTRIC = "distance_electric"
    const val DISTANCE_HYBRID = "distance_hybrid"
    const val FUEL_USE_CAR = "fuel_use_car"           // double, the car's own average
    const val FUEL_USE_CAR_50 = "fuel_use_car_50"     // double, the car's own, last 50 km
    const val FUEL_USE_STATE = "fuel_use_state"       // off | too_early | refuel_missing | ok | no_data: this app's own calculation
    const val FUEL_USE = "fuel_use"                   // double, only when the state is ok
    const val FUEL_USE_MARGIN = "fuel_use_margin"     // double, ± this much
    const val FUEL_USE_KM = "fuel_use_km"             // measured over this distance
    const val FUEL_USE_TEXT = "fuel_use_text"         // the same in words
    const val TANK = "tank"                           // double, the fuel tank in litres (48 on the Destroyer 05). Since API 12
    // Learned while driving, since API 12. The km are always sent; the figures once there are enough km.
    const val LEARNED_EV_KM = "learned_ev_km"         // int, km on electricity learned from
    const val LEARNED_WH_PER_KM = "learned_wh_per_km" // double, battery Wh per km on electricity (from 20 km)
    const val LEARNED_EV_SPEED = "learned_ev_speed"   // double, average km/h of that driving, stops included
    const val LEARNED_EV_FUEL_USE = "learned_ev_fuel_use" // double, L/100 km while the car counts the km as electric (the engine still helps at times), from 20 km. Since API 13
    const val LEARNED_HEV_KM = "learned_hev_km"       // int, km in hybrid mode learned from
    const val LEARNED_FUEL_USE = "learned_fuel_use"   // double, L/100 km in hybrid mode with the battery level (from 30 km)
    // Since API 14: one formula learned from all driving; the figures above come from it, at the
    // usual speed and traffic with the A/C as it is now. LEARNED_EV_KM and LEARNED_HEV_KM are both the km it was learned from.
    const val LEARNED_KM = "learned_km"               // int, km learned from so far (always sent; the figures from 30 km)
    const val LEARNED_WH_PER_LITRE = "learned_wh_per_litre" // double, Wh of driving one litre of fuel gives with the battery at the kept level
    const val LEARNED_WH_PER_LITRE_ABOVE = "learned_wh_per_litre_above" // double, the same while the engine helps above the kept level
    const val LEARNED_FORMULA = "learned_formula"     // double[7]: Wh/km, Wh/km per (km/h)², W, W per °C of A/C (as AUX_AC_W_PER_C), Wh per (km/h)² gained, Wh per litre above the kept level, at it
    const val ROAD_ROLLING_N = "road_rolling_n"       // double, N: Maps' constant road load (with the car's own load and the A/C at the usual speed)
    const val ROAD_DRAG_N = "road_drag_n"             // double, N per (m/s)²: Maps' air drag
    // Since API 15: the learned formula in the parts of Google's energy model (speeds in m/s, drains in watts). Unlike
    // ROAD_ROLLING_N, the constant force holds no time-bound load: those go in Google's drain table (AUX_*), applied
    // over the trip's real time. All four from 30 km learned.
    const val ROAD_CONSTANT_N = "road_constant_n"     // double, N: rolling, drivetrain and the usual traffic
    const val ROAD_QUADRATIC_N = "road_quadratic_n"   // double, N per (m/s)²: air
    const val AUX_BASE_W = "aux_base_w"               // double, W the car draws besides driving, A/C off (screens, pumps…)
    const val AUX_AC_W_PER_C = "aux_ac_w_per_c"       // double, W the A/C draws per °C the outside is above the set temperature (at least 1 °C), right for the temperatures now
    // The climate now, for the drain table and the air density (since API 15; left out when not reported).
    const val AC_ON = "ac_on"                         // boolean, the A/C is cooling (climate on and A/C on)
    const val TEMP_SET = "temp_set"                   // int, °C set
    // TEMP_OUTSIDE (above) is also in GET_CAR_INFO since API 15.
    // GET_ARRIVALS, since API 16: for a navigation app that plans as for an electric car. It knows the route, so it says how much energy
    // a trip takes; this app knows the hybrid, so it says what that leaves. If the trip takes n percent of the battery's capacity (an electric
    // car's battery now minus its battery on arrival; below 0% counts on), then ARRIVE_BATTERY[n] and ARRIVE_FUEL[n] are the percents left.
    // Past the end of the arrays the fuel has run out: the last ones count. The reply also has BATTERY, FUEL, BATTERY_CAPACITY, BATTERY_ENERGY, LEARNED_KM,
    // and always (from a starting guess before 30 km are learned) ROAD_CONSTANT_N, ROAD_QUADRATIC_N, AUX_BASE_W, AUX_AC_W_PER_C,
    // AC_ON, TEMP_OUTSIDE and TEMP_SET. The lists follow the car's mode (DRIVE_MODE, BATTERY_SAVE): above KEPT_LEVEL the battery goes down to it;
    // below it (Save) the engine charges it, so the battery on arrival can be higher than now. MESSAGE says in a sentence what they are based on.
    const val ARRIVE_BATTERY = "arrive_battery"       // int[], %
    const val ARRIVE_FUEL = "arrive_fuel"             // int[], %; missing when the car doesn't report its fuel
    const val KEPT_LEVEL = "kept_level"               // int %, the level the battery goes to now: in Save where it usually stays with the driver's setting (a little below it), else the car model's
    const val LEARNED = "learned"                     // boolean, false: still the starting guess
    const val MASS_KG = "mass_kg"                     // int, with a driver
    const val MOTOR_W = "motor_w"                     // int
    const val CHARGING_W = "charging_w"               // int, AC charging
    const val LOSS_BRAKING = "loss_braking"           // double, the share of the braking energy that doesn't come back
    // Since API 17: what stop-and-go costs by speed, and the planner's figures held against what the car really used.
    /**
     * GET_ARRIVALS' argument, int[]: what the planner said since the last call that the routes on its screen take, in percent of the battery's capacity (n
     * above), the latest last; empty when it shows none. The lists in the reply are then corrected ([CORRECTION]). Leave it out if you don't use [LOSS_WATTS].
     */
    const val ROUTE_TAKES = "route_takes"
    const val ROAD_ONLY_N = "road_only_n"             // double, N: ROAD_CONSTANT_N without the usual traffic. Goes with LOSS_WATTS
    const val LOSS_SPEEDS = "loss_speeds"             // double[], m/s: average speeds on a road, stops included
    const val LOSS_WATTS = "loss_watts"               // double[], W: what stopping and speeding up again costs at each of LOSS_SPEEDS, less what braking gives back
    const val CORRECTION = "correction"               // double, what the car really takes for 1 that the planner says; already in the lists
    // Int arrays, -1 = not reported.
    const val PRESSURE_UNIT = "pressure_unit"         // "psi" or "kpa": how the person wants to see TYRES (still sent in kPa). Since API 8
    const val THEME = "theme"                         // "nebula", "aurora" or "prism": the app's colorway for the Maps live card.
    const val TYRES = "tyres"                         // left front, right front, left rear, right rear (kPa on the Destroyer 05)
    const val TYRE_TEMPS = "tyre_temps"               // °C, the same four; Int.MIN_VALUE = not reported (-1 is a real temperature). Since API 6
    const val DOORS = "doors"                         // 1 open, 0 closed: the same four, then hood, trunk
    const val WINDOWS = "windows"                     // percent open: the same four (the Destroyer 05 only reports the driver window). MESSAGE says doors and windows in words, by seat
    const val GEAR = "gear"                           // "P", "R", "N" or "D" ("M", "S" where the car has them); absent = not reported. Since API 11
    const val LIGHTS = "lights"                       // 1 on, 0 off: parking lights, low beam, high beam (since API 5), left and right turn signal (since API 7), front and rear fog lamps (since API 13). The parking lights are the position lamps (and tail lights), by the light switch

    // Errors
    const val ERR_NOT_ALLOWED = "not_allowed"     // the user hasn't allowed this app (yet)
    const val ERR_OFF = "off"                     // the user switched app access off in BYD Destroyer Services
    const val ERR_UNAVAILABLE = "unavailable"     // no climate system found (not a supported car?)
    const val ERR_BAD_VALUE = "bad_value"
    const val ERR_FAILED = "failed"
    const val ERR_UNKNOWN_METHOD = "unknown_method"

    val AIRFLOW_MODES = listOf("face", "face_feet", "feet", "feet_windshield",
        "windshield", "face_windshield", "face_feet_windshield")
    const val MIN_C = 17
    const val MAX_C = 33
    const val TESTED = "BYD Destroyer 05"
}
