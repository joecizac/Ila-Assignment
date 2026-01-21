# Ila Catalog

A modern Android application demonstrating Clean Architecture, XML & Jetpack Compose, and advanced
state management.
he app displays various categories in a carousel and a searchable list of items, with dynamic
statistics calculation.

## 🚀 Features

- **Dynamic Category Carousel**: Horizontal pager at the top to switch between different
  categories (Fruits, Vegetables, Cars, etc.).
- **Searchable List**: A list of items that filters in real-time based on the user's search query.
- **Sticky Search Bar**: A search field that remains fixed at the top while scrolling through the
  list.
- **Statistics Dashboard**: A modal bottom sheet displaying:
    - Total number of items in the current filtered list.
    - Top 3 most frequent characters used in the list items (titles and subtitles).
- **Clean UI**: Built with Material Design 3 and a fully responsive layout.

## 🛠 Tech Stack

- **Language**: Kotlin
- **UI Framework**: XML & Jetpack Compose
- **Architecture**: Clean Architecture (Domain, Data, Presentation)
- **Design Pattern**: MVVM (Model-View-ViewModel) with Unidirectional Data Flow (UDF)
- **Dependency Injection**: Hilt
- **Asynchronous Programming**: Coroutines & Flow

## 🏗 Project Structure

```text
app/src/main/java/com/ila/assignment/
├── data/               # Data layer: Repository implementations & Mock Database
├── di/                 # Dependency Injection modules (Hilt)
├── domain/             # Domain layer: Use Cases, Repository interfaces & Models
└── presentation/       # UI layer: ViewModels, Composables & Theme
```

## 📋 Requirements

- Android Studio Jellyfish | 2023.3.1 or newer
- JDK 17
- Android SDK 24+