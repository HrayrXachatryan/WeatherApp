# WeatherApp

A modern Android weather forecast application powered by Jetpack Compose.

![WeatherApp – Days overview](docs/screenshots/days.jpg)

## Features

- 3-day weather forecast with daily breakdowns
- Current temperature, condition description, and last updated time
- City search via a modal dialog
- Adaptive UI designed for light and dark themes

## Tech Stack

- **Kotlin** & **Jetpack Compose**
- **AndroidX** libraries (Activity, Lifecycle, Material 3)
- **Volley** for networking
- **Coil** for image loading

## Requirements

- Android Studio Hedgehog (or newer)
- Android SDK 26+
- WeatherAPI account to obtain an API key

## API Key Setup

> ⚠️ Never commit private keys to version control.

1. Request a key at [WeatherAPI](https://www.weatherapi.com/).
2. Create (or update) `local.properties` in the project root:
   ```properties
   API_KEY=YOUR_SECRET_KEY
   ```
   The `local.properties` file is ignored by Git by default and is safe for local secrets.
3. Alternatively, export an environment variable before building:
   ```powershell
   $env:WEATHER_API_KEY="YOUR_SECRET_KEY"
   ```
   or on macOS/Linux:
   ```bash
   export WEATHER_API_KEY="YOUR_SECRET_KEY"
   ```
4. During the build, Gradle injects the key into `BuildConfig.API_KEY`.

## Build & Run

1. Open the project in Android Studio.
2. Allow Gradle to sync.
3. Select an emulator or a connected device.
4. Press **Run ▶** to launch the app.

## Project Structure

```
app/
├── src/main/java/com/example/weatherapp/
│   ├── data/           // data models
│   ├── screens/        // UI screens and components
│   ├── screnns/        // search dialog (name kept as in source)
│   └── MainActivity.kt // entry point
├── src/main/res/       // resources (drawables, images, layout)
└── build.gradle.kts    // module configuration
```

## Screenshots

| Days forecast | Hourly breakdown |
| --- | --- |
| ![Days Screen](docs/screenshots/days.jpg) | ![Hours Screen](docs/screenshots/hours.jpg) |

- Keep your latest screenshots under `docs/screenshots/` so GitHub can render them.
- To update, replace `days.jpg` or `hours.jpg` with new images (same names) or adjust the links above.

## Useful Tips

- If Gradle warns about a missing key, double-check `local.properties` or the `WEATHER_API_KEY` environment variable.
- Before publishing, ensure `gradle.properties` and other tracked files do not contain secrets.

## License

No license is specified. Add a `LICENSE` file if you plan to distribute the project.
