# EinkTG - Telegram for E-ink Displays

An Android Telegram client optimized for e-ink displays, built with Jetpack Compose and TDLib.

## Project Structure

This project follows modern Android architecture principles with clear separation of concerns:

```
app/src/main/java/com/example/einktg/
├── data/                           # Data Layer
│   ├── api/
│   │   └── TelegramApi.kt         # TDLib JSON API wrapper
│   ├── models/
│   │   └── TelegramChatDto.kt     # API response DTOs
│   └── repository/
│       └── TelegramRepositoryImpl.kt # Repository implementation
│
├── domain/                        # Domain Layer (Business Logic)
│   ├── models/
│   │   ├── Chat.kt               # Domain models
│   │   └── Message.kt
│   ├── repository/
│   │   └── TelegramRepository.kt # Repository interface
│   └── usecases/
│       ├── AuthenticateUseCase.kt # Authentication logic
│       └── GetChatsUseCase.kt    # Chat operations
│
├── presentation/                  # UI Layer
│   ├── components/
│   │   ├── PhoneInput.kt         # Reusable UI components
│   │   └── CodeInput.kt
│   ├── models/
│   │   └── AuthState.kt          # UI state models
│   └── screens/
│       ├── auth/
│       │   ├── AuthScreen.kt     # Authentication UI
│       │   └── AuthViewModel.kt
│       └── chat/
│           ├── ChatListScreen.kt # Chat list UI
│           └── ChatListViewModel.kt
│
├── core/                         # Core utilities
│   ├── di/
│   │   └── AppModule.kt         # Dependency injection
│   └── navigation/
│       └── Navigation.kt        # App navigation
│
├── ui/theme/                     # Material Design theme
└── MainActivity.kt               # App entry point
```

## Architecture Overview

### Layer Responsibilities

- **Data Layer**: Handles TDLib integration, API calls, and data transformation
- **Domain Layer**: Contains business logic, use cases, and domain models
- **Presentation Layer**: UI components, ViewModels, and screen state management
- **Core**: Dependency injection, navigation, and shared utilities

### Key Components

1. **JsonClient**: JNI wrapper for TDLib native library
2. **TelegramRepository**: Manages Telegram data and state
3. **Use Cases**: Encapsulate business logic (authentication, chat operations)
4. **ViewModels**: Bridge between UI and domain layer
5. **Screens**: Compose UI screens with reactive state

## Development Setup

### Prerequisites

1. **TDLib Native Libraries**: Place `libtdjson.so` files in `app/src/main/jniLibs/` for all architectures
2. **Telegram API Credentials**: Update `AuthViewModel.kt` with your API ID and hash from https://my.telegram.org

### Build Commands

```bash
./gradlew build                    # Build the project
./gradlew assembleDebug           # Build debug APK
./gradlew test                    # Run unit tests
./gradlew connectedAndroidTest    # Run instrumented tests
./gradlew installDebug            # Install on connected device
```

### Configuration

- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 35
- **Kotlin**: 2.0.21
- **Compose**: Material3

## E-ink Optimizations

- Minimal animations and transitions
- High contrast, text-focused UI
- Efficient state updates to reduce screen refreshes
- Background processing to prevent UI blocking

## Dependencies

- **Jetpack Compose**: Modern Android UI toolkit
- **Kotlinx Coroutines**: Asynchronous programming
- **TDLib**: Official Telegram library via custom JSON wrapper
- **Material3**: Google's Material Design system

## Usage

1. **Authentication Flow**:
   - App starts with TDLib initialization
   - User enters phone number
   - Verification code input
   - 2FA password if enabled

2. **Chat Interface**:
   - List of user chats with unread counts
   - Optimized for e-ink display readability

## Project Architecture Benefits

Coming from web frontend development, this structure provides:

- **Separation of Concerns**: Similar to React/Vue component architecture
- **Reactive State Management**: Like Redux/Zustand with StateFlow
- **Dependency Injection**: Similar to service/provider patterns
- **Clean Architecture**: Domain-driven design principles
- **Testability**: Each layer can be tested independently

## Contributing

When working with this codebase:

1. Follow the established layer architecture
2. Add new features through use cases in the domain layer
3. Keep UI components in the presentation layer
4. Update the repository for new data operations
5. Use the DI module for dependency management