# 🐈‍⬛ CatFact App

A simple Android app to discover and save interesting facts about cats. Users can fetch fresh random
cat facts and save their favorites.

## 👩‍💻 Tech Stack

- **UI**: Jetpack Compose
- **Architecture**: Clean Architecture + MVVM
- **DI**: Hilt
- **Networking**: Retrofit + Kotlinx Serialization
- **Async**: Coroutines + Flow
- **Testing**: Unit Tests + UI test

## 📐 Core Architecture

The app follows **Clean Architecture** principles using the **MVVM** pattern. It is currently a
single-module project organized by layers to ensure a clear separation of concerns:

- **UI Layer**: Handles data presentation using **Jetpack Compose**. ViewModels manage the UI state
  reactively, ensuring a single source of truth for loading and error states.
- **Domain Layer**: Contains business logic, including Repository interfaces and Domain Models. It
  defines the contract for data operations, remaining independent of the UI and data sources.
- **Data Layer**: Responsible for data retrieval from the **catfact.ninja** API. It handles network
  communication, data mapping, and temporary in-memory storage of favorites. In a production setup,
  this would typically be replaced with a persistent solution such as Room.

## 📱 Project Structure

```
├── data                 # Repository implementation, API Service, and DTOs
├── di                   # Hilt Modules for Dependency Injection
├── domain               # Repository Interfaces and Domain Models
├── core                 # Shared utilities and constants
└── ui                   # Presentation layer
     ├── mapper          # UI mappers
     ├── model           # UI models
     ├── theme           # Compose theme and styling
     └── view
          ├── component  # Reusable UI components
          ├── fact       # Fact screen
          └── fav        # Favorites list screen
```