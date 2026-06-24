# 📖 BookApp

A modern, robust Android application built entirely with **Kotlin**. Designed for book enthusiasts to discover new titles and manage their personal reading collections using **Clean Architecture** and **Jetpack Compose**.

## 🛠 Tech Stack

![Kotlin](https://img.shields.io/badge/KOTLIN-2.0.0-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![SDK](https://img.shields.io/badge/SDK-36-3DDC84?style=flat-square&logo=android&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/JETPACK_COMPOSE-2024.09.00-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)
![Dagger Hilt](https://img.shields.io/badge/DAGGER_HILT-2.51.1-EE4C2C?style=flat-square&logo=dagger&logoColor=white)

![Room](https://img.shields.io/badge/ROOM-2.7.1-4285F4?style=flat-square&logo=android&logoColor=white)
![Retrofit](https://img.shields.io/badge/RETROFIT-2.9.0-6DB33F?style=flat-square)
![Coroutines](https://img.shields.io/badge/COROUTINES-1.7.3-7F52FF?style=flat-square)
![Coil](https://img.shields.io/badge/COIL-2.5.0-3DDC84?style=flat-square)

### 🛠 Modern Android Tech Stack

This project is built using the latest industry standards and **Clean Architecture** principles:

*   **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) for a fully declarative and reactive UI.
*   **Architecture:** **MVVM** (Model-View-ViewModel) + **Use Cases** for robust business logic separation and scalability.
*   **DI:** [Dagger Hilt](https://developer.android.com/training/dependency-injection/hilt-android) for effortless and scalable dependency management.
*   **Networking:** [Retrofit 2](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/) for reliable API communication.
*   **Database:** [Room](https://developer.android.com/training/data-storage/room) for reactive local data persistence.
*   **Image Loading:** [Coil](https://coil-kt.github.io/coil/) for fast and lightweight image loading.
*   **Data Source:** Rich book metadata provided by the [Google Books API](https://developers.google.com/books).

## ✨ Features

- **🔍 Smart Search:** Effortlessly find books using the Google Books API.
- **📚 Personal Library:** Save books to your local collection for easy tracking.
- **📈 Progress Tracking:** Manage your reading status (e.g., *Want to Read*, *Reading*, *Completed*).
- **📋 Detailed Insights:** View comprehensive book details including descriptions, authors, and high-quality cover art.
- **🎨 Material 3 Design:** A sleek, responsive user interface built entirely with Jetpack Compose.
- **🌙 Offline Support:** Access your saved library even without an internet connection thanks to Room database.

## 🏗 Architecture & Project Structure

The project is written entirely in **Kotlin** and follows **Clean Architecture** principles.

### Project Directory Structure
```text
app/src/main/java/com/example/bookapp/  <-- (Kotlin Source Root)
├── data/           # Data source implementations (Room, Retrofit)
│   ├── local/      # Room database, DAOs, Kotlin Entities
│   ├── remote/     # API service, Kotlin DTOs
│   └── repository/ # Repository implementations (Data reconciliation)
├── domain/         # Business logic (Pure Kotlin)
│   ├── model/      # Domain entities
│   ├── repository/ # Repository interfaces
│   └── usecase/    # Logic for specific features (UseCases)
├── presentation/   # UI Layer (Jetpack Compose)
│   ├── search/     # Search screen components & ViewModel
│   ├── library/    # Library screen components & ViewModel
│   ├── detail/     # Book Detail screen
│   └── navigation/ # App routing & NavHost
├── di/             # Hilt Dependency Injection modules (Kotlin)
└── MainActivity.kt # Entry point
```

## 🧪 Testing

The project includes automated tests to ensure reliability and prevent regressions.

- **Unit Tests:** Business logic and ViewModels are covered with JUnit and Mockk/Turbine.
- **Key Tests:**
    - `SearchViewModelTest`: Validates search logic and state emissions.
    - `Use Case Tests`: Ensures domain logic remains correct.

![Tests](https://img.shields.io/badge/Tests-Passing-brightgreen?style=flat-square&logo=github-actions)

## 📸 Screenshots

### 🔍 Search Screen
| Light Mode | Dark Mode |
| :---: | :---: |
| <img src="screenshots/search_light.png" width="300"> | <img src="screenshots/search_dark.png" width="300"> |

### 📚 My Library
| Light Mode | Dark Mode |
| :---: | :---: |
| <img src="screenshots/library_light.png" width="300"> | <img src="screenshots/library_dark.png" width="300"> |

### 📖 Book Details
| Light Mode | Dark Mode |
| :---: | :---: |
| <img src="screenshots/details_light.png" width="300"> | <img src="screenshots/details_dark.png" width="300"> |

## ⚙️ Setup Instructions

### Prerequisites
- **Android Studio:** Ladybug (2024.2.1) or newer recommended.
- **JDK:** Version 11 or 17.
- **API Level:** Minimum SDK 24, Target SDK 36.

### Installation
1. Clone the repository:
   ```sh
   git clone https://github.com/HrayrXachatryan/BookApp.git
   ```
2. **API Key Setup:**
   This app uses the Google Books API.
   - Create a file named `local.properties` in the root directory.
   - Add your API key:
     ```properties
     BOOKS_API_KEY=your_actual_api_key_here
     ```
3. Open the project in Android Studio.
4. Sync project with Gradle files.
5. Click **Run** to launch on your device or emulator.

---
*Developed by [Hrayr Xachatryan](https://github.com/HrayrXachatryan) with ❤️ for book lovers.*
