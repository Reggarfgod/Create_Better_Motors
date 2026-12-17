ChangeLog 
# [NEW] [Version:4.0.0]

Minecraft Version: 1.21.1 ( NeoForge )
Date: Dec 17, 2026

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-motors
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## What's New

- **Dual-Sided Alternator Shafts**: Alternators (`Andesite`, `Copper`, and `Brass`) now feature rotating shafts on both sides for improved visual consistency with Create kinetic blocks.
- **Welcome Popup Integration**: Added Better Library `WelcomePlugin` popup support alongside `MessagePlugin` with links to Discord, GitHub Issues, ZAP-Hosting, and CurseForge.
- **Updated Dependencies**: Updated compatibility targets for Create `6.0.10`, Create Crafts & Additions `1.7.2`, NeoForge `21.1.268`, and Better Library `1.0.113+`.
- **Automatic Balance Config Migration**: Added `general.config_version` (`v2`) migration so unmodified legacy motor and alternator defaults in `create_better_motors-common.toml` update automatically while preserving user-customized values.

## Fixed

- **Motor & Alternator Infinite Energy Loop**: Rebalanced motor FE consumption (`fe_at_max_rpm`) and alternator FE generation/efficiency across all tiers (including cross-mod pairings with Create Crafts & Additions) so converting FE → SU → FE always incurs a net energy loss instead of producing free FE/SU.
- **Low-RPM Fractional Rounding**: Motor consumption now rounds fractional FE rates up (`Math.ceil`) while alternator production floors fractional rates (`Math.floor`), preventing low/odd RPM rounding exploits.

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:3.1.9]

Minecraft Version: 1.21.1 ( NeoForge )
Date: Jan 7, 2026

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-motors
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## Major Internal Rewrite: Power & Sync Stability Update

This update focuses on **correctness, synchronization, and long-term stability** across the entire **SU ↔ FE power pipeline**.
No gameplay balance changes were made.

## Electric Motors (ALL TIERS)

### Fixed

- Fixed **client ↔ server desync** for RPM, energy usage, and active state
- Fixed **motors visually running while inactive**
- Fixed **goggles tooltip showing incorrect RPM / SU / FE values**
- Fixed **energy usage not updating in real time**
- Fixed **motors failing to restart after chunk reload**
- Fixed **first-tick initialization issues**
- Fixed **redstone-powered state not syncing**
- Fixed **stress (SU) output desync**
- Fixed **motors stopping or starting without visual update**

### Improved

- Added proper `sendData()` synchronization hooks
- Unified tick logic across all motors
- Improved NBT save/load reliability
- Improved Create Goggles tooltip accuracy
- Safer behavior during chunk reloads
- More consistent RPM handling across client and server

### Affected Motors

- Starter Motor
- Basic Motor
- Hardened Motor
- Spirited Motor
- Blazing Motor
- Niotic Motor
- Nitro Motor

## Alternators (SU → FE Generators)

### Fixed (All Alternators)

- Fixed **energy generation not syncing to client**
- Fixed **goggles showing stale FE values**
- Fixed **ghost energy after chunk reload**
- Fixed **capability cache not refreshing**
- Fixed **first-tick cache initialization issues**
- Fixed **stress application desync**
- Fixed **energy output inconsistencies**

### Improved

- Unified tick logic across all alternators
- Added safe capability cache handling
- Improved neighbor energy distribution
- Reliable chunk reload behavior
- Correct client-side audio behavior

### Affected Alternators

- Copper Alternator
- Andesite Alternator
- Brass Alternator

## Audio Improvements

- Motor and alternator audio now correctly reflects:
  - Active state
  - Current RPM
  - Speed requirement checks
  - Prevented audio playing when blocks are inactive

## Technical Notes (For Modpack & Dev Users)

- No balance changes
- No recipe changes
- No config changes required
- NeoForge 1.21.1 compatible
- Fully compatible with Create, Create: Addition, and existing modpacks

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:3.1.7]

Minecraft Version: 1.21.1 ( NeoForge )
Date: Nov 23, 2025

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-motors
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## Fixed

- Better Library API compatibility
- Startup crash issue

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:3.1.6]

Minecraft Version: 1.21.1 ( NeoForge )
Date: Nov 6, 2025

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-motors
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## Major Configuration System Overhaul

- Reworked the entire configuration system for modularity and balance tuning.
- Added new structured config categories for **motors**, **alternators**, **wires**, and **accumulators**.
- Introduced per-motor and per-alternator balancing options to prevent energy feedback loops and ensure consistent late-game scaling.

## Motors

All motor tiers now feature configurable parameters:

- **RPM Range** – sets the motor’s maximum operational speed.
- **FE Consumption** – defines energy use per tick at minimum and maximum speed.
- **Capacity** – internal FE buffer for each motor.
- **FE per RPM** – determines conversion efficiency at 256 RPM.
- **Max Stress (SU)** – controls the stress output at full speed.
- **Audio Toggle** – allows disabling sound effects individually.

| Motor Tier | Capacity | FE/t @256RPM | Max Stress | Notes                                           |
| ---------- | -------- | ------------ | ---------- | ----------------------------------------------- |
| Starter    | 100,000  | 960          | 35,768     | Entry-level generator for early automation.     |
| Basic      | 100,000  | 1,920        | 75,768     | Balanced for mid-tier Create builds.            |
| Hardened   | 100,000  | 3,840        | 161,536    | Offers steady performance boost.                |
| Blazing    | 500,000  | 7,680        | 253,072    | Requires more FE but doubles stress efficiency. |
| Niotic     | 600,000  | 19,360       | 710,144    | Late-game motor with high RPM scaling.          |
| Spirited   | 700,000  | 41,720       | 1,298,288  | Very high efficiency and torque output.         |
| Nitro      | 800,000  | 72,440       | 2,499,576  | Top-tier motor for ultimate stress power.       |

## Alternators

All alternators have received custom config entries:

- Adjustable **Max Output**, **Capacity**, and **Efficiency** (0.01–1.0).
- Rebalanced FE generation to prevent infinite energy loops with non-Blazing/Spirited motors.
- Added per-tier scaling to make higher alternators worth crafting.

| Alternator | Max Output | Efficiency | FE/t @256RPM | Max Stress | Notes                           |
| ---------- | ---------- | ---------- | ------------ | ---------- | ------------------------------- |
| Andesite   | 5,000      | 0.85       | 1,260        | 35,768     | Early-game generator.           |
| Copper     | 5,000      | 0.90       | 2,400        | 75,384     | Mid-tier with better stability. |
| Brass      | 10,000     | 0.90       | 4,240        | 159,708    | Late-game efficient generator.  |

## Power Systems

- **Wires**: Heavy connector limits adjusted for long-distance transmission (`90,000 FE/t` I/O, `48` blocks max length).
- **Accumulator**: Input/output capacity improved for large-scale power networks (`800,000 FE/t` max input/output).

## General

- Added `messages_enabled` config for update notifications.
- Config file auto-generates at `config/create_better_motors-common.toml`.
- All configs now auto-save and sync dynamically.
- Config loading handled through `ModConfigEvent.Loading` with auto-correction on load.
