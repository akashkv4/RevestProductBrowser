# Revest Product Browser

A modern Product Browser application built with Kotlin Multiplatform (KMP) and Compose Multiplatform. This project demonstrates a robust, production ready architecture targeting both Android and iOS from a single shared codebase.

## Key Features

* Product Catalog: Seamlessly browse a wide range of products with real time data fetching.
* Advanced Search: Integrated API driven search functionality to find products quickly.
* Offline First: Full offline support using Room for local persistence, ensuring the app remains functional without a network connection.
* Responsive UI: A fluid user interface built with Compose Multiplatform, consistent across mobile platforms.

## Technical Stack

* Core: Kotlin Multiplatform (KMP)
* UI: Compose Multiplatform
* Networking: Ktor Client
* Database: Room (KMP)
* Serialization: kotlinx.serialization
* Concurrency: Kotlin Coroutines & StateFlow
* Architecture: Clean Architecture (Data, Domain, Presentation)

## Architecture

The project follows Clean Architecture principles to ensure a clear separation of concerns, making the codebase maintainable and testable:

* Data Layer: Handles data sourcing from the Remote API (Ktor) and Local Database (Room). Implements the Repository pattern to provide a clean API to the domain layer.
* Domain Layer: Contains the core business logic and Use Cases. It is completely platform agnostic.
* Presentation Layer: Built with Compose Multiplatform, using ViewModels and StateFlow to manage UI state and interactions.

## Design Decisions

### Search & Filter Logic
Filtering is intentionally disabled during an active search. This decision was made because the current API doesn't support this functionality, and it ensures data consistency between search results and category filters.

### Search Implementation
Search is implemented on the same screen as the product list rather than a separate one. Since the application doesn't require search history or complex multi stage search flows, this provides a simpler and more immediate user experience.

### Previews
Integrated Compose Multiplatform Previews for Android and iOS. This allows for rapid UI iteration and verification directly within the IDE, speeding up the development cycle across platforms.

### Efficient Category Management
Product categories are fetched once and persisted locally in Room. This optimization allows for immediate local filtering without redundant network requests, resulting in a snappier UI and reduced server load.

### Dynamic Theming
I implemented a robust Light and Dark mode system using Material 3. This choice was made to enhance user experience and ensure accessibility across different environments.

## Testing

The project includes a unit test for the GetProductsUseCase to verify the core business logic and ensure the foundation of the application behaves as expected.

### Run Tests
```shell
./gradlew test
```

## Build and Run

### Android
* Terminal: ./gradlew :composeApp:assembleDebug
* IDE: Run the composeApp configuration in Android Studio.

### iOS
* Xcode: Open the iosApp directory in Xcode and run the project.
* IDE: Run the iosApp configuration from Android Studio/Fleet.

Developed with Kotlin Multiplatform.