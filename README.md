# 📮 PostHub - Modern Post Explorer with Hilt & Compose

> **PostHub** is a clean and efficient Android application built to demonstrate the integration of **Jetpack Compose**, **Retrofit**, and **Hilt Dependency Injection**. It fetches and displays posts from a remote API with a smooth, modern UI.

---

## 🚀 Features

- 🏗️ **Modern DI Architecture:** Uses **Google Hilt** for robust and scalable dependency injection.
- 🎨 **Material 3 Design:** Built entirely with **Jetpack Compose** using the latest Material 3 components.
- 🌐 **Remote Data Fetching:** Seamlessly integrates **Retrofit** to fetch data from a REST API.
- ⚡ **KSP Powered:** Utilizes **Kotlin Symbol Processing (KSP)** for optimized build performance.
- 🔄 **Reactive UI:** Handles different UI states (Loading, Success, etc.) using StateFlow and Compose.

---

## 🎨 Tech Stack

- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (100% Declarative UI)
- **Dependency Injection:** [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Networking:** [Retrofit](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson)
- **Design System:** [Material 3](https://m3.material.io/)
- **Architecture:** MVVM (Model-View-ViewModel) + Repository Pattern
- **Annotation Processing:** [KSP](https://kotlinlang.org/docs/ksp-overview.html)
- **Async Programming:** Kotlin Coroutines & Flow

---

## 🏗️ Project Architecture

The app follows a clean, modular architecture for better maintainability:

```text
com.surajvanshsv.postappcomposewithhilt/
├── di/                 # Hilt Modules (Providing Retrofit & Repository)
├── retrofit/           # Network Layer (API Interface & Data Models)
├── repo/               # Repository Pattern (Source of Truth)
├── screens/            # UI Composables (PostScreen, PostCard, etc.)
├── viewmodel/          # PostViewModel (UI Logic & State Management)
└── ui/theme/           # Application Theme & Styling
```

### 🧠 The Chef Analogy (How DI works here)
- **The Chef (Hilt):** Manages the kitchen and knows how to provide dependencies like Retrofit.
- **The Recipe (Repository):** `PostRepository` defines how to fetch and prepare the post data.
- **The Customer (ViewModel):** Asks for the "Posts" data via `@Inject`, and the Chef (Hilt) delivers it ready-to-use for the UI.

---

## 🛠️ Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/surajpsk12/PostAppComposeWithHilt.git
   ```
2. **Open in Android Studio:** (Ladybug or newer recommended).
3. **Sync Project with Gradle Files.**
4. **Run on an Emulator or Device.**

---

## 🤝 Contribution

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📜 License

Distributed under the MIT License. See `LICENSE` for more information.

---

## 📬 Contact

**Suraj Kumar**
- **Email:** [sk658139@gmail.com](mailto:sk658139@gmail.com)
- **LinkedIn:** [linkedin.com/in/surajvansh12](https://www.linkedin.com/in/surajvansh12/)
- **GitHub:** [github.com/surajpsk12](https://github.com/surajpsk12)

Project Link: [https://github.com/surajpsk12/PostAppComposeWithHilt](https://github.com/surajpsk12/PostAppComposeWithHilt)
