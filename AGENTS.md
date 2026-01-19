# RecipeBox App - Development Guide

## App Overview

A recipe and cookbook management app that bridges inspiration and action. Users catalog cookbooks, search recipes by ingredients, extract recipes from video URLs, and generate grocery lists. Built with Kotlin Multiplatform targeting Android and iOS.

## Project Structure

```
brief-5-recipe-cookbook/
├── composeApp/                    # Shared KMP module + Android app
│   ├── src/
│   │   ├── commonMain/kotlin/     # Shared Kotlin code
│   │   │   └── com/cooleymd/recipebox/
│   │   ├── commonTest/kotlin/     # Shared tests
│   │   ├── androidMain/kotlin/    # Android-specific (barcode scanning)
│   │   └── iosMain/kotlin/        # iOS-specific (barcode scanning)
│   └── build.gradle.kts
├── iosApp/                        # iOS app (SwiftUI)
├── backend/                       # Ktor server (recipe extraction)
├── specs/                         # Feature specifications
├── IMPLEMENTATION_PLAN.md         # Task tracking
└── loop.sh                        # Ralph loop orchestrator
```

## Tech Stack

### Shared (KMP)
- **SQLDelight** - Local database for cookbooks, recipes, grocery lists
- **Ktor Client** - Google Books API, backend communication
- **Kotlinx.serialization** - JSON parsing
- **Kotlinx.coroutines** - Async operations, Flow
- **Koin** - Dependency injection

### Android
- **Jetpack Compose** - UI framework
- **Material 3** - Design system
- **CameraX + ML Kit** - ISBN barcode scanning

### iOS
- **SwiftUI** - UI framework
- **AVFoundation** - Camera for barcode scanning
- **VisionKit** - Barcode detection

### Backend
- **Ktor Server** - REST API for recipe extraction
- **PostgreSQL** - Database
- **OpenAI/Claude API** - LLM for parsing video transcripts
- **YouTube Data API** - Transcript extraction

## Commands

```bash
./gradlew build
./gradlew check
./gradlew :composeApp:installDebug
./gradlew clean build
```

## Architecture Patterns

### Code Organization
```
com.cooleymd.recipebox/
├── data/
│   ├── local/           # SQLDelight (Cookbook, Recipe, GroceryList)
│   ├── remote/          # Ktor clients (Google Books, backend)
│   └── repository/
├── domain/
│   ├── model/           # Cookbook, Recipe, Ingredient, GroceryItem
│   ├── repository/
│   └── usecase/         # ExtractRecipeUseCase, GenerateGroceryListUseCase
├── presentation/
│   ├── cookbook/        # Cookbook library screens
│   ├── recipe/          # Recipe list/detail/add screens
│   ├── grocery/         # Grocery list screens
│   └── extract/         # URL extraction flow
└── di/
```

### Key Domain Models
- **Cookbook**: id, isbn, title, author, coverImageUrl
- **Recipe**: id, title, source, ingredients[], steps[], prepTime, cookTime
- **Ingredient**: name, quantity, unit, category
- **GroceryList**: id, name, items[]
- **GroceryItem**: ingredient, isChecked, recipeIds[]

## External APIs

### Google Books API
- Search by ISBN: `https://www.googleapis.com/books/v1/volumes?q=isbn:{isbn}`
- Returns: title, authors, thumbnail

### Backend Recipe Extraction
- POST `/api/extract` with `{ url: "youtube.com/..." }`
- Returns: `{ title, ingredients[], steps[], confidence }`

## Testing Strategy

- Unit tests for ingredient parsing logic
- Unit tests for grocery list consolidation
- Repository tests with fake data sources
- Tests must pass: `./gradlew check`

## Dependencies to Add

```kotlin
// SQLDelight
sqldelight("app.cash.sqldelight:runtime:2.0.1")

// Ktor Client
implementation("io.ktor:ktor-client-core:2.3.7")
implementation("io.ktor:ktor-client-content-negotiation:2.3.7")

// Koin
implementation("io.insert-koin:koin-core:3.5.3")

// CameraX (Android)
implementation("androidx.camera:camera-camera2:1.3.1")
implementation("com.google.mlkit:barcode-scanning:17.2.0")
```
