# Changelog

All notable changes to this project are documented here.
This project adheres to [Semantic Versioning](https://semver.org/), suffixed with the
target Minecraft version (`-26.2`).

## [1.0.1-26.2] — 2026-06-29

### Fixed
- **Ores now break and drop like vanilla ores.** The blocks are created with
  `requiresCorrectToolForDrops()`, but the original release shipped **no block tags**, so
  they mined at bare-hand speed and dropped nothing with any pickaxe. Added the vanilla
  mining tags:
  - `minecraft:mineable/pickaxe` — all 52 ore blocks.
  - `minecraft:needs_stone_tool` — copper / iron / lapis variants (18).
  - `minecraft:needs_iron_tool` — gold / redstone / diamond / emerald variants on stone
    hosts (24).
  - coal, plus nether gold & quartz, remain wooden-pickaxe-mineable, matching
    `nether_gold_ore` / `nether_quartz_ore`.
- **Item textures no longer render as the missing-model placeholder.** Since Minecraft
  1.21.4 every item requires a client item-model definition at `assets/<ns>/items/<id>.json`.
  The original release only had the legacy `models/item/*.json`, so every BlockItem showed
  the bugged texture both **in the inventory/hotbar and in hand**. Added all 52
  `assets/ore-varients/items/*.json` definitions.

### Changed
- Version bumped `1.0.0-26.2` → `1.0.1-26.2`.

### Notes
- No code changes were required — both fixes are pure resource files, so 1.0.1 is binary
  compatible with the original block/item registration.

## [1.0.0-26.2] — original release by LinuxGamerr

- Adds 52 ore-in-host-rock blocks: 6 overworld stone hosts (andesite, diorite, granite,
  tuff, cinnabar, sulfur) × 8 ores, plus 2 nether hosts (basalt, blackstone) × gold/quartz.
- Creative tab "More Ores", worldgen injection via Fabric `BiomeModifications`, loot tables
  with silk-touch / fortune support.
- **Known bugs (fixed in 1.0.1):** ores didn't break/drop correctly; item textures bugged
  in inventory and in hand.
