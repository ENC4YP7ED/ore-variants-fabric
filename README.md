# Ore Varients (Fabric) — community build

A Fabric mod for Minecraft **26.2** that adds **"ore-in-host-rock" blocks**: ores embedded in
andesite, diorite, granite, tuff, cinnabar and sulfur (all 8 overworld ores **+ quartz**),
plus gold & quartz embedded in basalt and blackstone — **58 ore blocks** total.

> This repository is a **polished, bug-fixed + extended build** of the mod. It is **not** the
> original — see [Credits](#credits) for the original creators ([W] Ore Variants by
> ReaperCreations).

## What's new

**1.1.0** — features:
1. **Ores generate embedded in real host-rock formations** via a custom `embedded_ore`
   worldgen feature (carves a host-rock pocket out of base stone with the ore in its core),
   instead of scattering single blocks through plain stone.
2. **Quartz ore in the overworld** — 6 new blocks (`<host>_quartz_ore`), toggled by
   `config/ore-varients.json` → `overworldQuartz` (default `true`).
3. **Vanilla-like depth & rarity per ore** (diamond deep & rare, coal shallow & common, …).

**1.0.1** — bug fixes:
1. **Ores break & drop like vanilla ores** — added the missing `mineable/pickaxe`,
   `needs_stone_tool` and `needs_iron_tool` block tags.
2. **Item textures fixed in inventory and in hand** — added the 1.21.4+ item-model
   definitions (`assets/ore-varients/items/*.json`) the original lacked.

Full details in [CHANGELOG.md](CHANGELOG.md).

## Build

See **[BUILD.md](BUILD.md)** — 26.2 is an unobfuscated snapshot, so the Loom setup is
non-standard (identity mappings + local fabric-api modules). In short:

```bash
JAVA_HOME=/path/to/jdk-25 ./gradlew build
# -> build/libs/ore-varients-1.1.0-26.2.jar
```

Build settings were reverse-engineered from the original jar's `META-INF/MANIFEST.MF`:
Fabric Loom 1.17.11, Gradle 9.5.1, Loader 0.19.3, Minecraft 26.2, split `main`/`client`
source sets, `fabric-api` 0.153.0+26.2.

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
