# NarieAC — Universal AC Remote Control

NarieAC is a clean Material 3 Jetpack Compose universal infrared (IR) air conditioner remote control app supporting 45+ global AC brands, 26 IR protocol families, and a step-by-step IR code scanner.

## Direct APK Download (via GitHub Actions)

Once this repository is pushed to GitHub (`main` or `master` branch):

1. GitHub Actions automatically runs the **Build NarieAC APK** workflow (`.github/workflows/build-apk.yml`).
2. Download `NarieAC.apk` directly from the [latest APK release](https://github.com/rudysoobran/NarieAC/releases/download/latest/NarieAC.apk), or
   - The **Actions** tab → latest workflow run → **Artifacts** (`NarieAC-APK`).

## Features

- **45+ Brands & 100+ Code Sets**: Daikin, LG, Samsung, Mitsubishi Electric, Mitsubishi Heavy, Panasonic, Midea, Gree, Carrier, Toshiba, Haier, Fujitsu, Hitachi, Sharp, Hisense, TCL, Whirlpool, Bosch, Electrolux, Kelvinator, Airton, Airwell, Amcor, Argo, AUX, Beko, Blue Star, Chigo, Comfee/MrCool, Cooper & Hunter, Corona, Danby, De'Longhi, Electra, Frigidaire, GE, Goodweather, Kenmore, Lennox, Mirage, Neoclima, Pioneer/Senville, Sanyo, Trotec, Vestel, Voltas/Lloyd, York/Trane, and compatible OEMs.
- **Step-by-Step IR Code Scanner**: Tap **Scan** (on the Remote screen) or **Scan Codes** (on the Brands screen) to try IR codes one at a time (`Try Next Code`, `Prev`, `Resend`, or `Auto`), then save the matching code to a room.

## Local Build

```bash
./gradlew assembleDebug
```
