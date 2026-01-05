# FavouriteBooksApp

A modern Android application that allows users to search for books via the Open Library API and manage their personal collection of favourite books locally.

## Project Overview

FavouriteBooksApp is designed with a focus on clean architecture and modern Android development practices. Users can search for books by title, view detailed information including covers and descriptions, and maintain a persistent list of favourites even when offline.

### Features
- **Book Search**: Real-time search using the Open Library API with debounced queries.
- **Local Storage**: Save and remove books from a local SQLite database using Room.
- **Manual Entry**: Add custom books to your favourites list manually through a dedicated form.
- **Responsive UI**: Built entirely with Jetpack Compose for a smooth, reactive user experience.
- **Navigation**: Seamless transitions between search results, book details, and the manual entry screen.
- **Palindrome Fun**: As a special feature, any book with a **palindrome** word in it's title (reads the same forwards and backwards) is automatically highlighted in your lists!

---

## Screenshots

| Book Search | Favourite Books | Book Details | Add Book |
| :---: | :---: | :---: | :---: |
| ![Search Screen](docs/screenshots/search_screen.png) | ![Favourite Books Screen](docs/screenshots/favourite_list_screen.png) | ![Details Screen](docs/screenshots/details_screen.png) | ![Add Screen](docs/screenshots/add_book_screen.png) |

---

## Tech Stack

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) - Modern toolkit for building native UI.
- **Architecture**: MVVM (Model-View-ViewModel) with a focus on Clean Architecture principles.
- **Dependency Injection**: [Koin](https://insert-koin.io/) - Pragmatic lightweight dependency injection framework.
- **Database**: [Room](https://developer.android.com/training/data-storage/room) - Robust local data persistence layer.
- **Networking**: [Retrofit](https://square.github.io/retrofit/) with [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization).
- **Navigation**: [Navigation 3](https://developer.android.com/guide/navigation/navigation-3) - The latest evolution of Android's navigation component.
- **Concurrency**: Kotlin [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) and [Flow](https://kotlinlang.org/docs/flow.html) for reactive data streams.
- **Image Loading**: [Coil](https://coil-kt.github.io/coil/) - Kotlin-first image loading library.

---

## Getting Started

1. **Clone the repository**:
   ```bash
   git clone https://github.com/yourusername/FavouriteBooksApp.git
   ```
2. **Open in Android Studio**:
   Use Android Studio Hedgehog (or newer) to ensure compatibility with the latest Gradle and Compose plugins.
3. **Build & Run**:
   Sync project with Gradle files and run the `app` module on an emulator or physical device.

---
