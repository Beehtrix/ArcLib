# Changelog

All notable changes to ArcLib are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

Releases that were also built for an older Minecraft version are listed together. Versions before 1.3.3 have no git tag, except 0.1 (`v1.19.2-0.1`); they are reconstructed from `gradle.properties` and the changelog kept at the time.

## [23.2.0] - 2026-12-13

### Added
- Support for the FallingTree and RightClickHarvest mods, through Knot `23.2.11`. Actions fire once for every log FallingTree breaks and for every crop RightClickHarvest harvests and replants.
- Added in-game tests (`mc-test`) for the action screens, the `/arc` command, rewards, and conditions, and a separate suite (`mc-test/compat`) that runs with FallingTree and RightClickHarvest.

### Changed
- Ported ArcLib and `testmod` from Minecraft 26.3 to Minecraft 26.4 across Fabric and NeoForge (Fabric API `0.169.4+26.4`, Fabric Loader `0.20.1`, NeoForge `26.4.0.25-beta`, NeoForm `26.4-1`, Fabric Loom `1.20.2`, Gradle `9.9.4`).
- Updated upstream DAQEM library dependencies to Knot `23.2.11`, UILib `23.1.0`, and YAMLConfig `23.1.0`.
- **Breaking for addons:** migrated `ActionArgument` from a Brigadier `ArgumentType` to Minecraft 26.4's `SerializableArgument.ContextFree<IAction>`. Its constructor is now private: use `ActionArgument.action()` in command trees, and `ActionArgument.INSTANCE` or `ActionArgument.TYPE` elsewhere.
- Registered the `arc:action` argument through the new `SerializableArgument.Type` registry on both loaders.
- Migrated action suggestions from the removed `SharedSuggestionProvider` to `SuggestionContext`.
- Migrated the `/arc` permission requirement from a lambda to `Commands.hasPermission`, as Minecraft 26.4 refuses to start with any other predicate. It still requires the game master permission level.
- Migrated the action and action holder screens to the new GUI extract methods, which read the mouse position and partial ticks from `GuiGraphicsExtractor`, and from `RenderPipelines` to `GuiPipeline`.
- Updated `StructureCondition` for structure lookups that now return `null` instead of `StructureStart.INVALID_START`.
- Replaced `Mth.clamp` with `Math.clamp` in `EffectAmplifierAdditionReward`.
- Updated GitHub Actions branch triggers (`publish.yml` → `26.4`, `test.yml` → `26.4-dev`) and `settings.gradle` project name (`ArcLib 26.4`).

### Fixed
- Fixed a crash on NeoForge when opening the action screen for an action with a dimension condition, a structure condition, or a play sound reward.

## [22.2.1] - 2026-12-13

Minecraft 26.3.

### Changed
- Updated Knot to `22.2.11`, which fixes data reloading and advancement events on NeoForge. Support for the FallingTree and RightClickHarvest mods was already included through Knot `22.2.10`, and is now tested.

### Fixed
- Fixed a crash on NeoForge when opening the action screen for an action with a dimension condition, a structure condition, or a play sound reward.

## [21.2.8] - 2026-12-13

Minecraft 26.2.

### Added
- Support for the FallingTree and RightClickHarvest mods, through Knot `21.2.10`.

### Changed
- NeoForge `26.2.0.67` or newer is now required, as Knot `21.2.10` needs it.
- Updated Fabric Loom to `1.16.3`, as `1.15.5` can no longer resolve the Minecraft 26.2 libraries.

### Fixed
- Fixed a crash on NeoForge when opening the action screen for an action with a dimension condition, a structure condition, or a play sound reward.

## [20.2.11] - 2026-12-13

Minecraft 26.1.2.

### Added
- Support for the FallingTree and RightClickHarvest mods, through Knot `20.2.10`.

### Changed
- NeoForge `26.1.2.99` or newer is now required, as Knot `20.2.10` needs it.

### Fixed
- Fixed a crash on NeoForge when opening the action screen for an action with a dimension condition, a structure condition, or a play sound reward.

## [22.2.0] - 2026-12-13

### Changed
- Ported ArcLib from Minecraft 26.2 to Minecraft 26.3 (Fabric API `0.169.0+26.3`, Fabric Loader `0.20.1`, NeoForge `26.3.0.119`, NeoForm `26.3-1`, ModDevGradle `2.0.150`).
- Updated upstream DAQEM library dependencies to Knot `22.2.10`, UILib `22.1.1`, and YAMLConfig `22.1.1`.
- Migrated network list serialization from `readList` / `writeCollection` to `ByteBufCodecs.list()` and explicit varint loops.
- Adapted to Minecraft 26.3 API changes: `DataComponentPatch#split`, `InputConstants` key codes, `DisplayInfo#type`, `Prediction.SERVER_ONLY`, and `syncVelocity`.

## [19.1.3] - 2026-09-12

Minecraft 1.21.11 only.

### Changed
- Updated publishing metadata.

## [19.1.2] - 2026-09-11

Minecraft 1.21.11 only.

### Added
- Added compatibility with the FallingTree and RightClickHarvest mods.

## [21.2.7] - 2026-08-03

Also released for Minecraft 26.1.2 as `20.2.10`.

### Fixed
- Fixed players being unable to join a world, by removing the unnecessary `recipes` identifier from the `ActionManager` registration ([#109](https://github.com/DAQEM/ArcLib/issues/109)).

## [21.2.6] - 2026-08-02

Also released for Minecraft 26.1.2 as `20.2.9`.

### Added
- Added `RegistryOpsContext`, which gives registry access to actions and conditions while they are being read from JSON.

### Changed
- `ItemsCondition`, `DamageSourceCondition`, `AdvancementCondition`, and `ArcSerializer` now parse their values with that registry context.

## [21.2.5] - 2026-08-02

Also released for Minecraft 26.1.2 as `20.2.8`.

### Fixed
- The `contains` component match type now only compares components that are explicitly set in the action JSON, and ignores the item's default components.

## [21.2.4] - 2026-08-01

Also released for Minecraft 26.1.2 as `20.2.7`.

### Added
- Added `ComponentMatchType` (`none`, `exact`, `contains`) to choose how item components are compared.

### Changed
- The item conditions now use `ComponentMatchType` instead of a boolean component check.

## [21.2.3] - 2026-08-01

Also released for Minecraft 26.1.2 as `20.2.6`.

### Changed
- `ArcItemStack`, `ItemsCondition`, and `FullArmorSetCondition` now use `ItemStackTemplate`.

## [21.2.2] - 2026-08-01

Also released for Minecraft 26.1.2 as `20.2.5`.

### Changed
- Reworked item handling in `ItemsCondition`.

## [21.2.1] - 2026-07-31

Also released for Minecraft 26.1.2 as `20.2.4`.

### Added
- Added a `comparison` option to `ExpCostCondition`, which defaults to equal.

## [21.2.0] - 2026-07-30

### Changed
- Ported ArcLib from Minecraft 26.1.2 to Minecraft 26.2 (Fabric API `0.156.0+26.2`, Fabric Loader `0.19.3`, NeoForge `26.2.0.37-beta`, NeoForm `26.2-2`, Knot `21.2.0`, UILib `21.1.1`, YAMLConfig `21.1.0`).
- Moved publishing to `mod-publish-plugin`, with separate Modrinth and CurseForge steps.

## [20.2.3] - 2026-06-15

### Fixed
- String conversion in `ArcSerializer` and related classes now uses `Locale.ROOT`, so it no longer depends on the system language.

## [9.0.0] - 2026-05-22

Minecraft 1.21.1 only.

### Changed
- Switched to the new versioning scheme and added Maven publishing.
- Updated UILib and YAMLConfig to `9.0.0`.

### Fixed
- Fixed memory leaks, including the global brewing stand map ([#88](https://github.com/DAQEM/ArcLib/issues/88)).

## [20.2.2] - 2026-04-27

### Changed
- Renamed `EXP_LEVEL` to `EXP_COST` in the code and all translations.

## [20.2.1] - 2026-04-27

### Added
- Added number providers for attributes, block data, distance, effect data, enchantment levels, position data, and scoreboard scores.

## [20.2.0] - 2026-04-27

### Added
- Added `INumberProvider`, so numeric values in conditions and rewards can be constant, random, calculated, or read from action, entity, or item data.

### Changed
- Updated to Minecraft 26.1.2 (Fabric API `0.146.1+26.1.2`, Fabric Loader `0.19.2`, NeoForge `26.1.2.29-beta`, Knot `20.1.6`).
- Condition and reward descriptions now show the number provider's description.

## [20.1.1] - 2026-04-10

### Fixed
- Client packet handlers are now registered lazily, matching Knot `20.1.2`.

## [20.1.0] - 2026-04-08

### Changed
- Ported ArcLib from Minecraft 1.21.11 to Minecraft 26.1.1 and Java 25 (Fabric API `0.145.3+26.1.1`, Fabric Loader `0.18.6`, NeoForge `26.1.1.1-beta`).
- Replaced Architectury API with Knot.
- Reworked the Gradle setup into shared `buildSrc` scripts.

### Removed
- Removed ArcLib's own event classes (`com.daqem.arc.api.event`), replaced by Knot's events.

## [19.1.1] - 2026-02-20

### Fixed
- Fixed a crash in the `isInRain` method.

## [19.1.0] - 2026-02-19

### Changed
- Improved the multi-loader Gradle setup.

### Fixed
- Fixed the `archiveClassifier` name of the sources jar.

## [19.0.4] - 2026-02-02

### Changed
- Action holder changes are now sent to the client at most once per tick, and only when something changed.

## [19.0.3] - 2026-01-24

### Added
- Added a position target and a `placeAsPlayer` option to the set block reward.

### Fixed
- Fixed the strip log action firing when the player holds a shield in the off hand.

## [19.0.2] - 2025-12-22

### Fixed
- Fixed potion effects not being removed.

## [19.0.1] - 2025-12-21

### Fixed
- Fixed the `on_shoot_projectile` action not being registered.

## [19.0.0] - 2025-12-20

### Changed
- Ported ArcLib from Minecraft 1.21.9 to Minecraft 1.21.11 (Fabric API `0.140.0+1.21.11`, Fabric Loader `0.18.3`, NeoForge `21.11.0-beta`, Architectury API `19.0.1`).

### Fixed
- Fixed the block behaviour mixin not working on NeoForge.

## [18.0.0-PR13] - 2025-11-29

Summary of the `18.0.0` pre-releases (`PR1` to `PR13`, from 2025-10-09) for Minecraft 1.21.9.

### Added
- Added actions for tilling soil, trading with a villager, filling and emptying buckets, breaking and picking up items, blocking with a shield, changing dimension, jumping, and landing on the ground.
- Added conditions for advancements, block properties, entity data, hands, combat (critical hits, target health), items (enchantments, durability, full armor sets), player state (health, food, saturation, inventory, riding, sneaking, sleeping, and more), and the world (biome, structure, weather, light level, time of day).
- Added rewards for entities (disarm, freeze, pull, push, spawn), items (enchant, repair, smelt), players (heal, feed, launch, teleport, cleanse effects, give recipes), and the world (time, weather, explosions, sounds, blocks, lightning).
- Added events for all actions.
- Added loading and excluding actions from the config folder, and a config folder for languages.
- Added descriptions for inverted conditions, and more translations.
- Added a test mod.

### Changed
- Reworked the action, condition, and reward type API.
- Improved destroy speed handling.

### Removed
- Removed `NotCondition`; conditions now have an `inverted` option.

### Fixed
- Fixed block state serialization, block tag lists, and inverted conditions.

## [1.9.5-1.21.1] - 2025-11-19

### Fixed
- Fixed the hurt item action only firing when the item breaks.

## [1.9.7-1.21.9] - 2025-10-10

Also released for Minecraft 1.21.6 as `1.9.7-1.21.6`.

### Fixed
- Fixed a dedicated server crash by moving the packet handlers into client-only classes.

## [1.9.6-1.21.9] - 2025-10-03

### Changed
- Ported ArcLib to Minecraft 1.21.9 (Fabric API `0.134.0+1.21.9`, NeoForge `21.9.9-beta`, Architectury API `18.0.3`).

## [1.9.6-1.21.6] - 2025-09-12

Also released for Minecraft 1.21.5 as `1.9.6-1.21.5`.

### Added
- Added getters for the values of conditions and rewards.

## [1.9.5-1.21.6] - 2025-09-07

Also released for Minecraft 1.21.5 as `1.9.5-1.21.5`.

### Fixed
- Fixed an item duplication glitch when crafting ([#59](https://github.com/DAQEM/ArcLib/issues/59)).

## [1.9.4-1.21.6] - 2025-09-07

### Changed
- Ported ArcLib to Minecraft 1.21.6, 1.21.7, and 1.21.8 (Fabric API `0.128.2+1.21.6`, Fabric Loader `0.17.2`, NeoForge `21.6.20-beta`, Architectury API `17.0.6`).

## [1.9.4-1.21.5] - 2025-07-11

Also released as `1.9.4-1.21.1` and `1.7.2-1.20.1`.

### Changed
- Version bump without code changes.

## [1.9.3-1.21.5] - 2025-03-29

Also released for Minecraft 1.21.1 as `1.9.3-1.21.1`.

### Fixed
- Fixed a crash with arrows ([#51](https://github.com/DAQEM/ArcLib/issues/51)).

## [1.9.2-1.21.5] - 2025-03-29

### Fixed
- Fixed action locations still containing the `arc/` folder and `.json` extension.

## [1.9.1-1.21.5] - 2025-03-27

### Changed
- Ported ArcLib to Minecraft 1.21.5 (Fabric API `0.119.5+1.21.5`, Fabric Loader `0.16.10`, NeoForge `21.5.2-beta`, Architectury API `16.0.3`).

## [1.9.1-1.21.1] - 2025-02-21

### Fixed
- Fixed the effect condition not working.

## [1.9-1.21.1] - 2025-02-18

### Added
- Added a block position cache and the `NotInBlockPosCacheCondition`.

### Changed
- Migrated the config from SuperMartijn642's Config Lib to YAMLConfig.

## [1.8.3-1.21.1] - 2025-02-17

### Added
- Added component checking to the item condition.

## [1.8.2-1.21.1] - 2025-02-17

### Changed
- Item JSON now follows Minecraft's own format.

## [1.8.1-1.21.1] - 2025-02-08

Also released for Minecraft 1.20.1 as `1.7.1-1.20.1`.

### Added
- Added the `on_horse_ride` action.

## [1.8-1.21.1] - 2025-01-22

### Changed
- Updated the supported Minecraft versions.

## [1.7.2-1.21] - 2024-09-14

### Fixed
- Fixed clients being unable to connect to a server.

## [1.7.1-1.21] - 2024-09-03

### Fixed
- Renamed the `items` tag folder to `item` ([#31](https://github.com/DAQEM/ArcLib/issues/31)).

## [1.7-1.20.1] - 2024-09-03

### Fixed
- Removed `getLivingEntity()` from `MixinLivingEntity` ([#34](https://github.com/DAQEM/ArcLib/issues/34)).

## [1.7-1.21] - 2024-08-10

### Added
- Added SuperMartijn642's Config Lib as a dependency.

## [1.6.6.1-1.21] - 2024-07-05

### Fixed
- Turned off debug mode.

## [1.6.6-1.21] - 2024-07-04

### Changed
- Updated UI Lib to `0.3.7-1.21`.

## [1.6.5-1.21] - 2024-06-24

### Fixed
- Turned off debug mode.

## [1.6.4-1.21] - 2024-06-24

### Fixed
- Excluded `architectury.common.json` from the NeoForge jar.

## [1.6.3-1.21] - 2024-06-24

### Changed
- Ported ArcLib from Minecraft 1.20.1 to Minecraft 1.21 (Fabric API `0.100.3+1.21`, Fabric Loader `0.15.11`, NeoForge `21.0.20-beta`, Architectury API `13.0.1`).
- Replaced Forge with NeoForge.

### Fixed
- Fixed networking on Minecraft 1.21.

## [1.6.2] - 2024-03-25

### Fixed
- Fixed the `on_fished_up_item` action not working with modded fishing rods.

## [1.6.1] - 2024-03-24

### Fixed
- Fixed a server crash caused by an unset environment.

## [1.6] - 2024-03-24

### Added
- Added an action holder screen for debugging.

### Changed
- Updated dependencies.
- Reworked how actions and action holders are synced and reloaded.

### Fixed
- Fixed data pack reloading (`1.6-alpha`, `1.6-alpha.1`).
- Fixed the not condition being registered as the or condition (`1.6-alpha.2`).

## [1.5.4] - 2024-03-05

### Changed
- Actions are now compared by location, and conditions and rewards by type.

## [1.5.3] - 2024-03-05

### Changed
- Updated Architectury Loom.

### Fixed
- Fixed a bug with the Essential mod.

## [1.5.2] - 2024-02-27

### Fixed
- Fixed the hurt entity action.

## [1.5.1] - 2024-02-25

### Added
- Added the command reward.

### Fixed
- Fixed duplicated actions for `arc:player`.

## [1.5] - 2024-02-25

### Fixed
- Fixed the strip log action.
- Fixed the distance condition.
- Fixed [JobsPlusRemastered#2](https://github.com/DAQEM/JobsPlusRemastered/issues/2).

## [1.4.3] - 2024-02-23

### Changed
- Updated UI Lib and improved the Gradle setup.

### Fixed
- Fixed `arc:player` being registered twice.

## [1.4.2] - 2024-02-19

### Changed
- Updated UI Lib.

## [1.4.1] - 2023-12-31

### Added
- Added the action command argument.

## [1.4.0] - 2023-12-31

### Added
- Finished the action screen.
- Added translations for actions, conditions, and rewards.

## [1.3.3] - 2023-12-29

### Added
- Started a new action screen, built with UI Lib.
- Added a global player action holder, replacing the example action holder.

### Fixed
- Fixed a client crash when joining a multiplayer server ([#4](https://github.com/DAQEM/ArcLib/issues/4)).
- Added null checks when adding action holders.

## [1.3.2] - 2023-10-31

### Added
- Added the use anvil action.

### Fixed
- Fixed the crafting and use anvil actions not working.

## [1.3.1] - 2023-10-31

### Fixed
- Fixed the craft item action not working.
- Fixed the remove effect reward.

## [1.3] - 2023-10-22

### Removed
- Removed the shadow from text.

### Fixed
- Fixed the effect added action not firing the first time.

## [1.2] - 2023-09-26

### Changed
- Ported ArcLib from Minecraft 1.19.2 to Minecraft 1.20.1 (Fabric API `0.88.1+1.20.1`, Forge `47.1.0`, Architectury API `9.1.12`).

### Fixed
- Fixed `ActionHolderManager` storing the same action holder twice.
- Fixed a `@ModifyArgs` mixin issue on Forge.

## [1.0] - 2023-08-22

### Added
- Added the config library dependency.

## [0.9.1] - 2023-08-22

### Added
- Added the damage source condition.

## [0.9] - 2023-08-22

### Added
- Added the damage multiplier reward.
- Added a pickup delay to the drop item reward.

## [0.8.7] - 2023-08-22

### Added
- Added the not condition.

## [0.8.6] - 2023-08-22

### Fixed
- Fixed default registry type checking.
- Fixed the item drop amount of the block drop multiplier reward.

## [0.8.5] - 2023-08-22

### Fixed
- Turned off debug mode.

## [0.8.4] - 2023-08-22

### Added
- Added the attack speed and reel in fishing rod actions.
- Added the entity in block condition.
- Added rewards for attack speed, item drops, block drop multipliers, setting entities on fire, multiple arrows, experience multipliers, and moving to an entity.

## [0.8.3] - 2023-08-19

### Added
- Added the static action holder condition.

## [0.8.2] - 2023-08-18

### Fixed
- The get destroy speed action now also runs on the client.

## [0.8.1] - 2023-07-20

### Changed
- Moved the mod loader name from the version number to the jar classifier.

## [0.8] - 2023-07-17

### Fixed
- Fixed a crash when nothing subscribes to the before action event ([#1](https://github.com/DAQEM/ArcLib/issues/1), [#2](https://github.com/DAQEM/ArcLib/issues/2)).

## [0.7] - 2023-07-12

### Added
- Added an event that fires before an action.

### Changed
- The place block, break block, and hurt entity actions can now be cancelled.

## [0.6.3] - 2023-07-07

### Fixed
- Fixed the entity types serializer.

## [0.6.2] - 2023-07-07

### Fixed
- Fixed the or condition serializer.

## [0.6.1] - 2023-07-07

### Changed
- Made the registries final.

## [0.6] - 2023-07-07

### Removed
- Removed the reload listener events.

## [0.5] - 2023-07-07

### Added
- Added action events.
- Added the action holder manager.

## [0.4] - 2023-07-06

### Added
- Added reload listener events.

### Fixed
- Fixed the structure of the player mixins.

## [0.3.1] - 2023-07-05

### Changed
- The registries are now initialized after all mods.

## [0.3] - 2023-07-05

### Added
- Added custom registry events.
- Added checks for a minimum greater than the maximum.

### Removed
- Removed `getActionHolders` from `IActionHolderType`.

## [0.2] - 2023-07-05

### Added
- Added `getType` to `IActionHolder` and `getSourceActionHolder` to `ActionData`.

### Changed
- Made the `ActionDataType` register function public.

## [0.1.3] - 2023-07-05

### Fixed
- Fixed a server crash caused by loading the client-only `ActionScreen` class.

## [0.1.1] - 2023-07-04

### Fixed
- Turned off the development environment flag.

## [0.1] - 2023-07-04

### Added
- Initial version for Minecraft 1.19.2 on Fabric and Forge.
