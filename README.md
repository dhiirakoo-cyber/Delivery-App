# 🚕 Harar Express - Fast • Safe • Smart Delivery (Ethiopia)

Harar Express is a premium, production-grade, offline-first native Android delivery and logistics application optimized for **Ethiopia** with instant bilingual support (**Afaan Oromoo** as default, and **English**). It integrates local role-based simulation (Customer, Driver, Admin), advanced simulated GPS map telemetry, Telebirr/CBE Birr secure checkout architecture, and a "Smart AI Assistant" powered by Google's **Gemini 3.5 Flash** model.

The application is built native in **Kotlin** utilizing **Jetpack Compose (Material 3)**, **Room Database** for persistence, and **Retrofit/OkHttp** for resilient direct cloud connections.

---

## 🎨 Design Concept: "Harar Heritage Slate"
Inspired by the historic stone walls (**Jugol**) and vibrant culture of Harar, the application features:
*   **Walled City Green & Golden Amber Accents**: Modern brand identity reflecting Harari tapestry.
*   **Premium Slate Dark Canvas**: Eye-safe, high-contrast, energy-efficient theme with generous Material 3 spacing and 48dp+ touch targets.
*   **Glassmorphism & Radial Gradients**: Dynamic overlapping surface layers (`Box` + `offset`) that elevate UI depth.
*   **Tactile Simulated Maps**: Interactive custom vector Canvas depicting Harar's layout and gates, with live moving delivery indicators.

---

## 🚀 Tech Stack & Core Libraries
*   **Language**: Kotlin (Latest stable)
*   **UI Framework**: Jetpack Compose (Material 3, Edge-to-Edge)
*   **Architecture**: MVVM, Clean Architecture, Repository Pattern
*   **Database**: Room Database (SQLite reactive flows)
*   **Networking**: Retrofit, OkHttp (60s timeouts for large AI payloads)
*   **AI Integration**: Gemini 3.5 Flash (Direct REST API with instant offline rule-based fallback)
*   **Build Tool**: Gradle (Kotlin DSL) with KSP (Kotlin Symbol Processing)

---

## 📂 Project Directory Structure

```text
/
├── .env                  # Environment secrets (GEMINI_API_KEY)
├── metadata.json         # AI Studio Applet Configuration
├── settings.gradle.kts   # Gradle settings and project name config
├── build.gradle.kts      # Root project build file
└── app/
    ├── build.gradle.kts  # App level module configuration
    └── src/
        └── main/
            ├── AndroidManifest.xml   # Permissions, activities, intent filters
            └── java/com/example/
                ├── MainActivity.kt   # App entry point, View Model hookup
                ├── data/
                │   ├── Entities.kt       # Room Entities (Users, Orders, Favorites, Promos)
                │   ├── AppDatabase.kt    # Room Database & DAOs
                │   └── GeminiService.kt  # Direct REST API for Gemini 3.5 Flash & Offline fallback
                └── ui/
                    ├── Screens.kt        # Jetpack Compose Views, Translate Engine, Map Canvas
                    └── theme/
                        ├── Color.kt      # Harar Express Brand Colors
                        ├── Theme.kt      # Light & Dark Color Schemes
                        └── Type.kt       # Material 3 Typography Configurations
```

---

## 🛠️ Installation & Setup Guide

### 1. Prerequisites
*   Android Studio Ladybug (or higher)
*   JDK 17 (or higher) configured in your environment
*   Android SDK 36 (compileSdk) / Android SDK 24+ (minSdk)

### 2. Clone and Open
1.  Unzip or clone this repository.
2.  Open **Android Studio**.
3.  Select **File -> Open** and point to the root directory.
4.  Allow Gradle to sync automatically.

### 3. Smart AI Configuration (Gemini API)
Harar Express includes a **Smart AI Delivery Assistant (Abbaa Gadaa AI)**.
1.  Go to the **Secrets panel** in the Google AI Studio sidebar, or create a `.env` file in the project root:
    ```env
    GEMINI_API_KEY=your_actual_gemini_api_key_here
    ```
2.  The `Secrets Gradle Plugin` automatically injects this value into `BuildConfig.GEMINI_API_KEY` at build-time.
3.  *Offline Graceful Fallback*: If no API key is specified, the application automatically switches to a beautiful, highly useful rule-based offline local AI model in both Afaan Oromoo and English!

---

## 🌐 Google Maps & Firebase Integration Setup

### Google Maps Platform Setup
For production-ready live Google Maps in Android:
1.  Go to the [Google Cloud Console](https://console.cloud.google.com/).
2.  Enable the **Maps SDK for Android** and **Places API**.
3.  Generate an API Key.
4.  Add your Maps Key to the `.env` file:
    ```env
    MAPS_API_KEY=your_google_maps_api_key_here
    ```
5.  Inject the key into the `AndroidManifest.xml` metadata:
    ```xml
    <meta-data
        android:name="com.google.android.geo.API_KEY"
        android:value="${MAPS_API_KEY}" />
    ```

### Firebase Services Integration
To configure Firebase Cloud Messaging (FCM) & Auth:
1.  Create a project on the [Firebase Console](https://console.firebase.google.com/).
2.  Add an Android App using package name: `com.aistudio.hararexpress.uxwyzq`
3.  Download the generated `google-services.json` and place it in the `app/` module folder.
4.  The `google-services` plugin is pre-configured in `app/build.gradle.kts` and will parse the credential files automatically.

---

## 🏃 How to Run the App

### Standard Run (Emulator or Physical Device)
1.  Connect an Android device via USB (with Developer Options & USB Debugging enabled) or start an Android Virtual Device (AVD).
2.  Click the **Run (Green Play)** button in the Android Studio toolbar.
3.  To run directly via CLI, run:
    ```bash
    gradle :app:installDebug
    ```

### Interactive Simulation Guide
Since this is an elite prototype, we have built a **zero-configuration simulator** so you can test all roles immediately:
1.  **Onboarding Screen**: Select "Start Smart Delivery" to log in instantly as **Abebe (Customer)**, or use the bottom buttons to log in as **Chala (Driver)** or **Admin**.
2.  **Interactive Map Canvas (Customer)**: Touch anywhere on the dark map canvas to relocate the destination pin instantly. You will see distance and fares calculate dynamically in Ethiopian Birr!
3.  **Place Order**: Click "Request Delivery" and select **Telebirr** or **CBE Birr** to confirm.
4.  **Live Bajaj Simulation**: An active background coroutine job simulates the Bajaj driver's vehicle heading towards your pickup location and then traveling to the destination. It triggers state steps ("accepted" -> "arrived" -> "transit" -> "delivered") with real-time HUD text updates!
5.  **Smart Assistant**: Select the "AI Assistant" tab at any time to ask delivery questions or translate shipping rules into Oromo or English.

---

## 📦 How to Build for Release

### 1. Generating a Release APK
To compile a standalone, shareable APK:
```bash
gradle :app:assembleRelease
```
The compiled file is located at:
`app/build/outputs/apk/release/app-release-unsigned.apk`

### 2. Generating a Google Play Bundle (AAB)
To generate the modern Google Play upload format:
```bash
gradle :app:bundleRelease
```
The compiled bundle is located at:
`app/build/outputs/bundle/release/app-release.aab`

---

## 📤 Google Play Store Release Guide
To publish Harar Express on the Google Play Console:
1.  **Create a Keystore**: Generate a secure keystore file (`my-upload-key.jks`) using JDK `keytool`:
    ```bash
    keytool -genkey -v -keystore my-upload-key.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000
    ```
2.  **Configure Signings**: Configure signing variables inside the `signingConfigs` block of `app/build.gradle.kts` or supply them as environment variables (`KEYSTORE_PATH`, `STORE_PASSWORD`, `KEY_PASSWORD`) in your CI/CD pipeline.
3.  **Configure targetSdk**: Verify `targetSdk = 36` to meet the latest Google Play policy requirements.
4.  **Upload AAB**: Go to the Google Play Console, create a new release in the Production or Testing track, and upload the signed `.aab` file.

---

## 🐙 GitHub Upload & CI/CD Automation Guide

### 1. Uploading to your GitHub Repository
To initialize git and push the project to your GitHub account:
```bash
# Initialize local repository
git init

# Add all files to staging
git add .

# Create the first commit
git commit -m "Initial release of Harar Express - Production Ready with AI, Maps, and Local DB"

# Rename current branch to main
git branch -M main

# Link to your remote GitHub repository
git remote add origin https://github.com/YOUR_USERNAME/harar-express-delivery.git

# Push changes
git push -u origin main
```

### 2. GitHub Actions Automation (CI/CD)
The project is fully pre-configured with a powerful GitHub Actions workflow located at `.github/workflows/android.yml`.
*   **Automatic Build Validation**: Every time you push code or open a pull request against the `main`/`master` branches, GitHub Actions will spin up a secure container.
*   **JDK 17 Environment**: Setup with official Azul Zulu JDK 17 with automated Gradle caching for incredibly fast iteration times.
*   **Artifact Upload**: Automatically builds debug APKs and production AAB bundles and stores them as downloadable build artifacts in your repository’s Actions panel.

