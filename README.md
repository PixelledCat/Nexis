# Nexis

Fabric mod for Minecraft 26.2, written in Kotlin and Java. Scaffold for a
Hypixel helper mod.

## Status

Early scaffold. The mod loads and logs one startup line. No helper features
exist yet. The client initializer was incomplete and broke the build, which is
what this branch fixes.

CI runs on every push and pull request: `.github/workflows/build.yml`.

## Build

Requires JDK 25. The Gradle wrapper is included.

```bash
./gradlew build
```

The jar lands in `build/libs/`.

## Versions

Taken from `gradle.properties`:

| Component | Version |
| --- | --- |
| Minecraft | 26.2 |
| Fabric Loader | 0.19.3 |
| Fabric API | 0.157.0+26.2 |
| Fabric Language Kotlin | 1.13.13+kotlin.2.4.10 |
| Java | 25 |

## Layout

| Path | Purpose |
| --- | --- |
| `src/main/kotlin/nexis/nexis/Nexis.kt` | Common entrypoint, logs on load |
| `src/client/java/nexis/nexis/Launch.java` | Entrypoint registered in `fabric.mod.json` |
| `src/client/java/nexis/nexis/NexisClient.java` | Client initializer |
| `src/client/kotlin/nexis/nexis/client/NexisDataGenerator.kt` | Datagen entrypoint |
| `src/main/resources/fabric.mod.json` | Mod metadata |
| `src/main/resources/nexis.mixins.json` | Mixin config |

## License

CC0-1.0, inherited from the Fabric example mod.