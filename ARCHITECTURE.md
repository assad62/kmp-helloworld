# Clean Architecture Implementation

This project follows Clean Architecture principles with clear separation of concerns across three main layers.

## Project Structure

```
composeApp/src/commonMain/kotlin/com/mohammadassad/singlepageview/
├── data/                           # Data Layer
│   ├── api/                        # External API services
│   │   └── CatApiService.kt
│   ├── mapper/                     # Data to Domain mappers
│   │   └── CatImageMapper.kt
│   ├── model/                      # Data models (API response models)
│   │   └── CatImage.kt
│   └── repository/                 # Repository implementations
│       └── CatRepositoryImpl.kt
├── domain/                         # Domain Layer (Business Logic)
│   ├── model/                      # Domain models
│   │   ├── CatImage.kt
│   │   └── BatteryInfo.kt
│   ├── repository/                 # Repository interfaces
│   │   └── CatRepository.kt
│   └── usecase/                    # Use cases (Business logic)
│       └── GetRandomCatImageUseCase.kt
├── presentation/                   # Presentation Layer (UI)
│   ├── component/                  # Reusable UI components
│   │   ├── BatteryText.kt
│   │   ├── CatImageCard.kt
│   │   └── NetworkSmokeTest.kt
│   ├── screen/                     # Screen composables
│   │   ├── MainScreen.kt
│   │   └── DetailScreen.kt
│   └── viewmodel/                  # ViewModels
│       └── DetailViewModel.kt
├── di/                            # Dependency Injection
│   ├── AppModule.kt
│   └── KoinApp.kt
└── App.kt                         # Application entry point
```

## Layer Responsibilities

### Data Layer
- **Purpose**: Handles data sources (APIs, databases, etc.)
- **Components**:
  - `CatApiService`: HTTP client for Cat API
  - `CatRepositoryImpl`: Implements domain repository interface
  - `CatImageMapper`: Maps data models to domain models
  - Data models: Represent API response structure

### Domain Layer
- **Purpose**: Contains business logic and rules
- **Components**:
  - `CatRepository`: Repository interface (abstraction)
  - `GetRandomCatImageUseCase`: Business logic for getting cat images
  - Domain models: Business entities

### Presentation Layer
- **Purpose**: Handles UI and user interactions
- **Components**:
  - `MainScreen`: Main application screen
  - `DetailScreen`: Cat image detail screen
  - `DetailViewModel`: Manages UI state and business logic
  - UI Components: Reusable composables

## Dependency Flow

```
Presentation Layer → Domain Layer ← Data Layer
```

- Presentation layer depends on Domain layer
- Domain layer is independent (no dependencies on other layers)
- Data layer implements Domain layer interfaces

## Key Benefits

1. **Separation of Concerns**: Each layer has a single responsibility
2. **Testability**: Easy to unit test each layer independently
3. **Maintainability**: Changes in one layer don't affect others
4. **Scalability**: Easy to add new features or modify existing ones
5. **Reusability**: Domain logic can be reused across different UI implementations

## Dependency Injection

Uses Koin for dependency injection:
- `CatApiService` → `CatRepositoryImpl` → `GetRandomCatImageUseCase` → `DetailViewModel`
- All dependencies are resolved automatically through Koin modules
