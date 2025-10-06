## Android Starling Bank Sandbox — Round Up

A small Android app showcasing a clean, layered architecture with Compose UI and Koin DI. The app implements a simple "round up" flow on top of Starling's public API.

### Setup

To run this app, you'll need to obtain an API token from the [Starling Bank Developer Portal](https://developer.starlingbank.com) and set it in `AuthorizationInterceptor`.

### Architecture

- **Clean Architecture** with clear layers (presentation, domain, data)
- **MVVM** in presentation with a single, immutable `UiState` per screen (unidirectional state updates)
- **Use Cases** in the domain layer encapsulate business logic
- **Repository pattern** with interfaces in domain and implementations in data
- **Dependency Injection** via Koin modules

### Project Structure

```
app/src/main/java/com/fernandohbrasil/starlingbanksandbox/
├── presentation/        # Compose UI, ViewModels, UI models
├── domain/              # Use cases, repository interfaces, domain models
├── data/                # Repository impls, API services, mappers, DTOs
├── di/                  # Koin modules and app bootstrap
└── util/                # Small utilities/shared helpers
```

### Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose (Material 3), Navigation Compose
- **State**: AndroidX ViewModel, Coroutines + Flow
- **Networking**: Retrofit, OkHttp (logging), Moshi
- **DI**: Koin
- **Testing**: JUnit, MockK/Mockito, Truth, Coroutines Test, Turbine