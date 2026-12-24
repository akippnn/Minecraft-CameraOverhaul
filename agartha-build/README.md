# agartha-build

A small Gradle build for Minecraft 26.4.1, next to upstream's own Stonecutter build, which does not resolve 26.4.1 (Loom fails with a NumberFormatException on "3-mojang").

- `../src` is compiled as it is. Stonecutter keeps it in the state of the active version (Fabric, 26.x), so no sources are generated.
- `neoforge/src` holds the two files that Stonecutter keeps commented out for Fabric (`Configuration`, `NeoForgeInitializer`) in their NeoForge form. The neoforge project leaves the Fabric-only classes of `../src` out.
- NeoForge compiles against the plain game plus NeoForge's API jars (compileOnly); Fabric uses Loom as usual.
- Build with Java 25: `./gradlew build`. The jars are `fabric/build/libs/cameraoverhaul-fabric-<version>.jar` and `neoforge/build/libs/cameraoverhaul-neoforge-<version>.jar` (the `-plain` jars are the unbundled intermediates).
