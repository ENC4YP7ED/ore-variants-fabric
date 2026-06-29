# Ore Varients (Fabric) — community bug-fix build

A Fabric mod for Minecraft **26.2** that adds **52 "ore-in-host-rock" blocks**: ores
embedded in andesite, diorite, granite, tuff, cinnabar and sulfur (all 8 overworld ores),
plus gold & quartz embedded in basalt and blackstone.

> This repository is a **polished, bug-fixed build (1.0.1)** of the mod. It is **not** the
> original — see [Credits](#credits) for the original creators ([W] Ore Variants by
> ReaperCreations).

## What's in 1.0.1

Two bugs from the original 1.0.0 release are fixed (pure resource changes, no code edits):

1. **Ores break & drop like vanilla ores** — added the `mineable/pickaxe`,
   `needs_stone_tool` and `needs_iron_tool` block tags that the original was missing, so the
   correct pickaxe tier mines them at the right speed and they actually drop their loot.
2. **Item textures fixed in inventory and in hand** — added the 1.21.4+ item-model
   definitions (`assets/ore-varients/items/*.json`) that the original lacked, which had made
   every block item render as the missing-model placeholder.

Full details in [CHANGELOG.md](CHANGELOG.md).

## Build

```bash
./gradlew build
# -> build/libs/ore-varients-1.0.1-26.2.jar
```

Build settings (`gradle.properties`, `settings.gradle`) were reverse-engineered from the
original jar's `META-INF/MANIFEST.MF`: Fabric Loom 1.17.11, Gradle 9.5.1, Loader 0.19.3,
Minecraft 26.2, official Mojang mappings, split `main`/`client` source sets. `fabric-api` is
pinned to `0.153.0+26.2`.

## Install

Drop the built (or released) jar into your `mods/` folder alongside Fabric API.
Requires: Fabric Loader ≥ 0.19.3, Fabric API, Java ≥ 25, Minecraft 26.2.

## Credits

All original assets, textures and code are the work of **ReaperCreations** and remain
their property. This repository is only a community bug-fix build — no ownership is claimed
over the original work.

- **Original mod:** [**[W] Ore Variants**](https://modrinth.com/mod/w-ore-variants) on Modrinth
- **Studio:** [**ReaperCreations**](https://modrinth.com/organization/reapercreations) — *"We make high quality mods for Minecraft."*
  - **ItzReaperRealm** — Co-Founder • Creative Director
  - **LinuxGamerr** — Co-Founder • Lead Developer (listed author in `fabric.mod.json`)
- **License:** All Rights Reserved
- **This build:** community bug-fix patch only — added the missing mining block tags and
  the 1.21.4+ item-model definitions. No original code was modified.

If you enjoy the mod, please support the original creators on
[Modrinth](https://modrinth.com/mod/w-ore-variants).
