# Building

Minecraft **26.2 is an unobfuscated snapshot** — Mojang publishes no `client_mappings`,
so a stock Loom setup (`officialMojangMappings()`) fails. This project is already configured
to build against the official (already-named) jar. Two local inputs are needed that are **not**
committed (binaries):

### 1. fabric-api module jars  (`libs/fapi-modules/`)
The maven `fabric-api` dependency makes Loom try to remap fabric-api's `-sources.jar` with
Mercury, which fails on this snapshot. Instead we depend on the individual module jars as
local files. Extract them once from a fabric-api bundle (e.g. the one in your mods folder):

```bash
mkdir -p libs/fapi-modules _b
( cd _b && unzip -oq /path/to/fabric-api-0.153.0+26.2.jar 'META-INF/jars/*.jar' )
cp _b/META-INF/jars/*.jar libs/fapi-modules/ && rm -rf _b
```

### 2. identity mappings (`localmaven/`, committed)
`settings.gradle` already references a tiny committed identity Tiny‑v2 mapping
(`intermediary → named`, zero renames) published to `localmaven/`. Nothing to do.

### Build
```bash
JAVA_HOME=/path/to/jdk-25 ./gradlew build
# -> build/libs/ore-varients-<version>.jar
```

Notes:
* Repositories are declared in `settings.gradle` (`dependencyResolutionManagement`) — do **not**
  add a project-level `repositories {}` block, or Gradle will ignore Loom's injected
  `minecraftMaven` repo.
* The `Mojang` repo (`libraries.minecraft.net`) supplies Minecraft's own libs (authlib, …).
* `Cannot remap modifiers … targets []` at the end of a successful build is a harmless warning.
