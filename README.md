# DevKit – Offline Command Reference

An attractive, offline-first Android command reference app built with Kotlin. DevKit helps developers, ethical hackers, and Android power users quickly find, search, and copy commonly used commands for Linux, ADB, Git, Networking, Kali NetHunter, and Termux.

## Features

- **Offline Command Database** – 32+ curated commands across 6 categories.
- **Instant Search** – Search by title, description, category, or command text.
- **Category Filter Chips** – All, Linux, ADB, Git, Network, Kali, Termux.
- **One-Tap Copy** – Copy any command directly to clipboard.
- **Favorites** – Star frequently used commands (persisted locally).
- **Modern Dark Glow UI** – Material 3 dark theme with gradient glow background and rounded cards.

## Tech Stack

- **Language:** Kotlin
- **UI:** Android Views, Material 3, RecyclerView, ViewBinding
- **Architecture:** Simple Adapter + Repository pattern
- **Min SDK:** 24
- **Target / Compile SDK:** 35

## Screenshots

*(Add your phone screenshots here once you capture them)*

## How to Build

1. Clone the repository
2. Open in Android Studio (or build via Gradle):
   `./gradlew :app:assembleDebug`
3. Install the generated APK from `app/build/outputs/apk/debug/app-debug.apk`

## License

MIT License – see [LICENSE](LICENSE) for details.
