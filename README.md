# StoreFlow

StoreFlow is a Kotlin + Jetpack Compose Android app for in-store sales promoters. The MVP lets a promoter review assigned stores, open the products assigned to a store, and inspect a product's basic information, price, and status.

The app currently runs entirely on in-memory sample data. Authentication, a backend, campaigns, exhibitions, image loading, and local persistence are intentionally out of scope, but the package layout and repository boundary leave room for them.

## What is implemented

- **Store List** as the start screen: top app bar, scrollable store cards, name, address/city, product count, ripple/chevron affordance, and an empty state.
- **Product List** for the selected store: store name in the top app bar, back button, scrollable product cards with name, SKU, EUR price, and color-coded status badge, plus empty and "store not found" states.
- **Product Details**: product name in the top app bar, back button, image placeholder, name, SKU, description, EUR price, and status, plus a safe "product not found" state.
- **Status colors**: green for `ACTIVE`, gray for `INACTIVE`, red for `OUT_OF_STOCK`. A text label always accompanies the color.
- **Single-Activity Compose UI**, Material 3 components and theme, Navigation Compose, and `StateFlow`-based ViewModels.
- **Sample data**: 4 stores, 5 products per store (20 total), mixed statuses, and varied prices.

### User flow

```
Store List (start)
   └── tap a store ──► Product List for that store ID
                           └── tap a product ──► Product Details for that product ID
                                                   ├── top-bar back or system back ──► Product List
                                                   └── product list back ──► Store List
```

The top-bar back button and the system back gesture/button both use the Navigation back stack.

## Architecture

```
┌──────────────────────────────┐
│ Compose screens              │  ui/screens/stores, products, details
│ (render state, send events)  │
└──────────────┬───────────────┘
               │ collects StateFlow, calls ViewModel
┌──────────────▼───────────────┐
│ ViewModels                   │  expose immutable StateFlow<UiState>
│ (load and map repository)    │
└──────────────┬───────────────┘
               │ StoreRepository interface
┌──────────────▼───────────────┐
│ InMemoryStoreRepository      │  backed by SampleStoreData
└──────────────────────────────┘
```

- **UI layer**: composables receive plain state and lambdas. They do not query the repository or hold business state.
- **ViewModel layer**: `StoreListViewModel`, `ProductListViewModel`, and `ProductDetailsViewModel` create their state synchronously from the repository and expose it as `StateFlow`. Navigation IDs are constructor inputs supplied by factories.
- **Data layer**: `StoreRepository` is an interface; `InMemoryStoreRepository` indexes immutable lists and handles missing IDs with `null`/empty results.
- **Dependency wiring**: `StoreFlowApplication` owns an `AppContainer`, which is the single place to replace the repository or add future auth/campaign/exhibition dependencies. ViewModels are created with explicit factories, so there is no global service locator inside composables.
- **Navigation**: `StoreFlowDestination` is the one place that builds route strings; IDs are URI-encoded and passed as route arguments. Each destination's ViewModel is scoped to its own `NavBackStackEntry`.
- **Null safety**: nullable IDs/arguments resolve to explicit "not found" UI states; blank names, locations, SKUs, and descriptions have string-resource fallbacks.

## Project structure

```text
StoreFlow/
├── .gitignore
├── README.md
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
└── app/
    ├── build.gradle.kts
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── kotlin/com/storeflow/app/
        │   │   ├── MainActivity.kt
        │   │   ├── StoreFlowApplication.kt
        │   │   ├── data/
        │   │   │   ├── model/
        │   │   │   │   ├── Product.kt
        │   │   │   │   ├── ProductStatus.kt
        │   │   │   │   └── Store.kt
        │   │   │   └── repository/
        │   │   │       ├── InMemoryStoreRepository.kt
        │   │   │       ├── SampleStoreData.kt
        │   │   │       └── StoreRepository.kt
        │   │   ├── di/
        │   │   │   └── AppContainer.kt
        │   │   └── ui/
        │   │       ├── components/
        │   │       │   ├── EmptyState.kt
        │   │       │   ├── ProductImagePlaceholder.kt
        │   │       │   ├── ProductStatusBadge.kt
        │   │       │   └── StoreFlowTopAppBar.kt
        │   │       ├── navigation/
        │   │       │   ├── StoreFlowApp.kt
        │   │       │   ├── StoreFlowDestination.kt
        │   │       │   └── StoreFlowNavHost.kt
        │   │       ├── screens/
        │   │       │   ├── stores/
        │   │       │   │   ├── StoreListScreen.kt
        │   │       │   │   ├── StoreListUiState.kt
        │   │       │   │   └── StoreListViewModel.kt
        │   │       │   ├── products/
        │   │       │   │   ├── ProductListScreen.kt
        │   │       │   │   ├── ProductListUiState.kt
        │   │       │   │   └── ProductListViewModel.kt
        │   │       │   └── details/
        │   │       │       ├── ProductDetailsScreen.kt
        │   │       │       ├── ProductDetailsUiState.kt
        │   │       │       └── ProductDetailsViewModel.kt
        │   │       ├── theme/
        │   │       │   ├── Color.kt
        │   │       │   ├── StatusColors.kt
        │   │       │   ├── Theme.kt
        │   │       │   └── Type.kt
        │   │       └── util/
        │   │           └── PriceFormatter.kt
        │   └── res/
        │       ├── drawable/
        │       │   ├── ic_arrow_back.xml
        │       │   ├── ic_chevron_right.xml
        │       │   ├── ic_image_placeholder.xml
        │       │   ├── ic_inventory.xml
        │       │   ├── ic_launcher_foreground.xml
        │       │   ├── ic_launcher_monochrome.xml
        │       │   └── ic_store.xml
        │       ├── mipmap-anydpi-v26/
        │       │   ├── ic_launcher.xml
        │       │   └── ic_launcher_round.xml
        │       ├── mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/
        │       │   ├── ic_launcher.png
        │       │   └── ic_launcher_round.png
        │       ├── values/
        │       │   ├── colors.xml
        │       │   ├── strings.xml
        │       │   └── themes.xml
        │       ├── values-night/
        │       │   ├── colors.xml
        │       │   └── themes.xml
        │       └── xml/
        │           ├── backup_rules.xml
        │           └── data_extraction_rules.xml
        └── test/
            └── kotlin/com/storeflow/app/
                ├── data/repository/
                │   └── InMemoryStoreRepositoryTest.kt
                └── ui/
                    ├── navigation/
                    │   └── StoreFlowNavigationTest.kt
                    ├── screens/
                    │   ├── details/ProductDetailsViewModelTest.kt
                    │   ├── products/ProductListViewModelTest.kt
                    │   └── stores/StoreListViewModelTest.kt
                    └── util/
                        └── PriceFormatterTest.kt
```

## Sample data

`app/src/main/kotlin/com/storeflow/app/data/repository/SampleStoreData.kt` contains all records:

| Store ID | Store | City | Products |
|---|---|---|---:|
| `store-001` | Arena Center Store | Zagreb | 5 |
| `store-002` | Split City Market | Split | 5 |
| `store-003` | Rijeka Korzo Shop | Rijeka | 5 |
| `store-004` | Osijek Riverside Store | Osijek | 5 |

The 20 products span beauty, personal care, home, and pantry categories. Every store includes `ACTIVE`, `INACTIVE`, and `OUT_OF_STOCK` items, and prices range from €1.99 to €29.99. Prices are stored as `BigDecimal` in EUR.

## Toolchain and dependencies

| Component | Version / choice |
|---|---|
| Language | Kotlin 2.5.0 (AGP 9 built-in Kotlin, Compose compiler plugin 2.5.0) |
| Android Gradle Plugin | 9.5.3 |
| Gradle | 9.9.4 (wrapper, checksum pinned) |
| compileSdk | 37, minor API level 2 — Android 17 QPR2 (stable as of December 2026) |
| targetSdk | 37 |
| minSdk | 24 |
| Compose | Compose BOM `2026.12.00`, Material 3 |
| Navigation | Navigation Compose 2.10.2 |
| Lifecycle / ViewModel | 2.11.1 |
| Activity Compose | 1.13.0 |
| Core KTX | 1.20.0 |
| Java compatibility | Java 17 |
| Tests | JUnit 4.13.2, Robolectric 4.18.1, Compose UI Test |

Key versions live in `gradle/libs.versions.toml`. `compileSdk` uses AGP 9's `compileSdk { version = release(37) { minorApiLevel = 2 } }` DSL; `targetSdk` stays at major API 37 as recommended for the QPR2 minor release. The Compose BOM in use requires a compile SDK of at least API 37.1.

## Open and run in Android Studio

### Prerequisites

1. **Android Studio Rabbit 3 (2026.2.x) or newer.** AGP 9.5 requires a current stable IDE; Quail 4 supports AGP only up to 9.4.
2. **Android SDK Platform 37.2** (Android 17 QPR2) and **Android SDK Build-Tools 36.0.0**. Install them from *Tools > SDK Manager > SDK Platforms / SDK Tools*. Platform-tools are recommended for running on a device.
3. **JDK 17 or newer.** The JDK bundled with current Android Studio works; otherwise set *Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK* to a JDK 17+.
4. An Android emulator or device running **API 24 or higher**.

### Steps

1. In Android Studio choose **File > Open** and select the `StoreFlow` folder (the one containing `settings.gradle.kts`).
2. Wait for Gradle Sync to finish. Android Studio creates `local.properties` with your SDK path automatically. If it asks for the SDK location, point it at the SDK that contains Platform 37.2.
3. Select the **app** run configuration and a device/emulator.
4. Click **Run**. The app opens on **My Stores**; tap a store, tap a product, and use the top-bar back arrow (or system back) to return.

The app itself needs no API keys, accounts, or network access at runtime.

### Command line

From the `StoreFlow` directory, with `JAVA_HOME` pointing at JDK 17+ and `ANDROID_HOME`/`ANDROID_SDK_ROOT` pointing at the Android SDK:

```bash
./gradlew assembleDebug        # build the installable debug APK
./gradlew testDebugUnitTest    # repository, ViewModel, price, and navigation tests
./gradlew lintDebug            # Android Lint
./gradlew assembleRelease      # unsigned, non-minified release APK
```

On Windows use `gradlew.bat`. Debug output: `app/build/outputs/apk/debug/app-debug.apk`. Release output: `app/build/outputs/apk/release/app-release-unsigned.apk`.

The first `testDebugUnitTest` run downloads Robolectric's Android 14 framework jar (about 150 MB) from Maven Central into the local Maven cache, so it needs network access once. The Compose navigation tests use Robolectric and run on the JVM; no emulator is required for the test suite.

## Verification performed

The project was built and checked with JDK 17.0.21.1, Gradle 9.9.4, AGP 9.5.3, Android SDK Platform 37.2, and Build-Tools 36.0.0:

- `./gradlew testDebugUnitTest` — **22 tests passed, 0 failures**: 20 repository/ViewModel/price-formatting tests plus 2 Compose + Robolectric navigation tests.
- `./gradlew lintDebug` — **0 lint issues**.
- `./gradlew assembleDebug` — **success**; `app-debug.apk` is signed with the debug key.
- `./gradlew assembleRelease` — **success**; `app-release-unsigned.apk` is unsigned and intentionally not minified.

The navigation tests launch `MainActivity`, tap real store and product rows, verify the selected store's product list and a displayed product's details, and tap both back buttons to return through Product List to Store List. They also check that a different store's product list does not contain another store's products.

## Assumptions

- The promoter is already signed in conceptually; there is no login screen in this MVP. `InMemoryStoreRepository` returns the fixed set of stores assigned to that promoter.
- Status enum values stay `ACTIVE`, `INACTIVE`, and `OUT_OF_STOCK`; the UI shows readable labels ("Active", "Inactive", "Out of stock") rather than raw enum names.
- Prices are always EUR. They are rounded half-up to cents and displayed with a leading euro sign and a dot decimal separator, for example `€12.99`, matching the requested format regardless of device locale.
- The product image is a decorative placeholder; no image URLs or image-loading library are included.
- Product Details is addressed by product ID only. The sample repository keeps IDs globally unique and all products belong to an existing store; the Product List view model still handles a missing store and an empty product list safely.
- The release build intentionally leaves R8 optimization disabled for this small in-memory MVP. The release APK is therefore unsigned until a signing configuration is added.
- Backup rules are wired up to satisfy Android 12+ requirements. The MVP has no persistent data, so the rule files are empty placeholders for future Room/DataStore use.

## Extending later

- **Backend/auth**: add an auth module and swap `AppContainer.storeRepository` for an API-backed `StoreRepository`. When repository calls become asynchronous, add `Loading`/`Error` variants to each UI state and load from `viewModelScope`.
- **Campaigns/exhibitions**: add packages such as `data/model/Campaign.kt`, `data/repository/CampaignRepository.kt`, and `ui/screens/campaigns/`, then add destinations to `StoreFlowNavHost` and route builders to `StoreFlowDestination`. Keep passing IDs, not objects, through navigation.
- **Worker identity**: authenticate in the app container and derive the assigned store list from the worker ID in the repository.
- **Product images**: replace `ProductImagePlaceholder` with an image component and add image URLs to `Product`; no screen contract needs to change.
