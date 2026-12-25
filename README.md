# Dog Breeds

An Android app that lists dog breeds from the [Dog API](https://dog.ceo/dog-api/), shows the pictures of each breed, and keeps bookmarks on the device. It is also a compact example of a multi-module app with clean architecture.

**Stack:** Kotlin, Jetpack Compose (Material 3), Coroutines and Flow, Hilt, Room, Retrofit with Moshi, Navigation, Coil, Gradle convention plugins with a version catalog.

## Features

- All breeds with their sub-breeds
- Pictures of a breed, with a bookmark button on each
- Bookmarks stored locally, filtered by breed, available offline as a list
- Clear messages for offline, server and empty states, each with a retry

## Architecture

```mermaid
graph TD
    app[":platform:mobile"] --> P & D
    P["presentation<br/>Compose, ViewModels"] --> DOM["domain<br/>pure Kotlin"]
    D["data<br/>Retrofit, Room"] --> DOM
```

Each feature has three modules, and **presentation and data never see each other**. Both depend only on domain, which is a plain Kotlin module, so Android, Retrofit or Room cannot leak into it: that code would not compile.

| Module | Contains |
|---|---|
| `:platform:mobile` | application, activity, navigation host; the only module that knows every layer |
| `:feature:breeds:*` | breed list and pictures |
| `:feature:bookmark:*` | bookmark storage and screen |
| `:common:domain` | `DataException` and `resultOf`, shared by all features |
| `:common:data` | HTTP client, database, translation of library errors into `DataException` |
| `:common:presentation` | theme and shared composables |
| `:common:test-shared` | test helpers, used only through `testImplementation` |
| `build-logic` | convention plugins, so a module's build file only lists what is special about it |

### Decisions worth knowing

- **Errors are translated at the edge.** The data layer turns HTTP errors, broken JSON and lost connections into `DataException`; the UI picks a message from its type and never sees Retrofit.
- **Cancellation is not an error.** `resultOf` rethrows `CancellationException`, which `runCatching` would swallow.
- **The database is the single source of truth for bookmarks.** Screens observe a Flow, so a change on one screen shows up on all of them.
- **Each feature owns its navigation graph.** The app module does not know the features' routes or arguments.

## Build

Requires JDK 17 and the Android SDK (API 35).

```bash
./gradlew :platform:mobile:installDebug   # install on a device
./gradlew test lint                       # tests and static checks
```

## Tests

| What | How |
|---|---|
| Use cases, view models | plain JVM tests with fakes and Turbine |
| Repository | real Retrofit against MockWebServer, including error responses |
| DAO, Compose screen | Robolectric |
