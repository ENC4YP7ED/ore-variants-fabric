# Changelog

All notable changes to this project are documented here.
This project adheres to [Semantic Versioning](https://semver.org/), suffixed with the
target Minecraft version (`-26.2`).

## [1.1.1-26.2] — 2026-07-12

### Fixed
- **Ores dropped themselves instead of their resource.** The loot tables used the pre-1.21
  `match_tool` predicate shape (`predicate.enchantments`); under 26.2's lenient parsing that
  silk-touch condition matched *any* tool, so the "silk touch → drop block" branch always won
  and every ore dropped as its ore block. Rewrote all 58 loot tables to the exact vanilla 26.2
  format (`predicate.predicates.minecraft:enchantments`). Verified on a real server: iron ore
  → raw iron, coal ore → coal, quartz ore → quartz, and Silk Touch still drops the block.

### Changed
- **Ores now spawn at their exact vanilla heights.** Each ore uses its real vanilla 26.2
  distribution (diamond trapezoid `above_bottom -80..80`, coal `0..192`, iron `-24..56`, gold
  `-64..32`, redstone deep, lapis `-32..32`, etc.), replacing the earlier approximate bands.

## [1.1.0-26.2] — 2026-06-29

### Added
- **Ores now generate embedded inside real host-rock formations.** New custom worldgen
  feature `ore-varients:embedded_ore` carves a pocket of the host rock (andesite, diorite,
  granite, tuff, cinnabar, sulfur, basalt, blackstone) out of the surrounding base stone and
  places the ore in its core. Replaces the old `minecraft:ore` approach, which only replaced
  pre-existing host blocks and therefore scattered single ore blocks through plain stone.
- **Quartz ore in the overworld** — `andesite/diorite/granite/tuff/cinnabar/sulfur_quartz_ore`
  (6 new blocks, drop `minecraft:quartz`, wooden-pickaxe tier). Generated textures composite
  quartz specks onto each host rock.
- **Config option** `config/ore-varients.json` → `overworldQuartz` (default `true`) toggles
  overworld-quartz world generation. The blocks always register; only their generation is gated.

### Changed
- **Vanilla-like depth & rarity per ore.** Each ore now has its own count, height band and
  vein size (diamond deep & rare, coal shallow & common, gold/redstone deep, etc.) clamped to
  each host rock's sensible depth, instead of every ore sharing one `-64..112` band.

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
