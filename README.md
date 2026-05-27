<!-- # SkinSync AI

SkinSync AI is a premium, AI-powered Android skincare application. It features a modern Dark UI with Material Design, Firebase for backend services, and a TensorFlow Lite model for on-device skin condition detection.

## Setup Instructions

1. **Open the Project:**
   Open Android Studio, select "Open", and navigate to this folder (`SkinSync AI Detection`).

2. **Sync Gradle:**
   Allow Android Studio to sync the project and download all necessary dependencies. This may take a few minutes.

3. **Firebase Setup:**
   - Go to [Firebase Console](https://console.firebase.google.com/).
   - Create a new project named "SkinSync AI".
   - Add an Android App with the package name `com.skinsync.ai`.
   - Download the `google-services.json` file and place it in the `app/` directory of this project.
   - Enable **Authentication** (Email/Password).
   - Enable **Firestore Database**.
   - Enable **Storage** and set rules to allow read/write for authenticated users.

4. **TensorFlow Lite Model:**
   - A placeholder TFLite model is used in the `assets/` folder. For accurate results, train the provided CNN Python script and replace `model.tflite` with your trained model.

5. **Run the App:**
   - Connect an Android device or start an Emulator.
   - Click "Run" (Shift + F10) in Android Studio.

## Features
- **Authentication**: Login, Register (Firebase Auth).
- **Admin Dashboard**: View total users, analytics (hardcoded to `admin@gmail.com`).
- **User Dashboard**: Premium dark UI layout with quick actions.
- **AI Skin Analysis**: Detect skin conditions using camera/gallery with TFLite.
- **Progress Tracking & Score**: Track user improvement and generate a skin health score.
- **Before/After Comparison**: Visually compare treatment progress.
- **Water Reminder**: Local notifications for hydration. -->
