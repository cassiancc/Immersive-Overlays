# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.8.9]

### Changed
- Asphodel API is no longer bundled.
- Support for 26.4.
- YACL dropdowns now show item name previews.

## [1.8.8]

### Fixed
- Updated bundled Asphodel API dependency to support Java 17.

## [1.8.7]

### Changed
- Now bundles Asphodel API rather than MRU.

## [1.8.6]

### Added
- Textures for Alex's Caves, Better End, Better Nether, Oh The Biomes We've Gone, and The Bumblezone biome overlays by rainbowmechanism.
- Support for Ecliptic Seasons Fabricated.
- Ecliptic Seasons support now uses their season translations.

## [1.8.5]

### Fixed
- Oreganized 5.3.0 support (thanks @PossibleTrngl!)

## [1.8.4]

### Fixed
- Enhanced Celestials 2 support in 26.x.

## [1.8.3]

### Fixed
- Various minor placement issues with Lunar Overlay and Clock Overlay.

## [1.8.2]

### Fixed
- Serene Seasons translations.

## [1.8.1]

### Fixed
- Minor visual errors with the Moon Overlay.

## [1.8.0]

### Added
- Moon overlays, showing the current moon phase or lunar event (Thanks @Yawp Baron for the textures!)
- Reduced World Infos items are now included in the default configuration.
- Season overlays will now use translations from Serene Seasons and Fabric Seasons natively, rather than Immersive Overlays own less supported format.
- Biome overlays for [Bloom](https://modrinth.com/mod/bloom), thanks @sierra_wx!.

### Fixed
- Clock overlay now moves correctly when status effects are present.
- Mod no longer checks inventory when disabled.

## [1.7.5]

### Added
- Biome overlays for the Dappled Forest and Sulfur Caves.
- 26.3-snapshot-7 support.

### Changed
- Now bundles and requires MRU 1.0.33.
- 26.2 NeoForge build now supports its NeoForge's new mod menu icons.

### Fixed
- Adjusted LegacyForge's rendering entrypoint to avoid being hidden by Nostalgic Tweaks.
- Crash with newer versions of Player Locator Plus.
- Effects now push down overlays correctly.

## [1.7.3]

### Added
- Support for Trinkets on 26.2 and Ohmega.
- Lodestone and Recovery Compasses now change the X/Y/Z colour when they are overriding the compass overlay.

### Changed
- Mod compatibility code has been moved into a dedicated library, MRU, to allow code re-use between Immersive Overlays and Immersive Minimaps.

## [1.7.2]

### Added
- Support for Thermoo on 26.1+.

### Fixed
- Crash on dedicated NeoForge servers.

## [1.7.1]

### Fixed
- Traveler's Backpack on 26.1 NeoForge

## [1.7.0]

### Added
- Each overlay's config now contains a list of blocks that will show overlays when nearby.
- Lodestone Compasses and Recovery Compasses will now override the coordinate overlay with the relative distance to their anchor.
- Support for configuring the mod with Yet Another Config Lib.
- Support for 26.2 snapshots.
- Support for Fabric Seasons when using Sinytra Connector.

## [1.6.3]

### Added
- Support for [Trinkets (Updated)](https://modrinth.com/mod/trinkets-updated) by Patbox, an updated fork of Trinkets that supports Fabric and NeoForge.
- Support for Traveler's Backpack on 26.1.

### Fixed
- NeoForge 26.1.1 support.

## [1.6.2]

### Fixed
- Legendary Survival Overhaul temperatures not translating correctly.

## [1.6.1]

### Added
- Biome overlays for the Grove, Lukewarm Ocean, Old Growth Birch Forest, Old Growth Spruce Taiga, Savanna, Sparse Jungle, Warm Ocean, Windswept Savanna (thanks @Proxillus!).

### Fixed
- Season overlays not rendering.

## [1.6.0]

### Added
- Day count has been modified to be a separate item list.

### Changed
- Overlay background rendering has been adjusted on 1.21+ to no longer require drawing an endcap.
- Textures in `immersiveoverlays/textures/gui` have been moved to `immersiveoverlays/textures/gui/sprites`. The exception to this is `overlay.png`, which is now only used for background rendering on 1.20.
- Weather sprites are now located in `immersiveoverlays/textures/gui/sprites` allowing them to be more easily modified with resource packs.

### Fixed
- Crash on release 26.1.
- Offscreen coordinates with single line coordinate rendering and biome overlay.

### Removed
- 1.21.11 support.

## [1.5.3]

### Added
- Additional biome overlays for Environmental (thanks @Proxillus!)
- Support for 26.1-rc-1.
- Coordinate overlays can now be translated.
- Coordinate overlays can now be configured to be inline.

### Fixed
- Direction overlays cutting off coordinate overlays.

## [1.5.2]

### Added
- Additional biome overlays for Atmospheric, Autumnity, Environmental, Raspberry Flavoured, Windswept, and vanilla biomes (thanks @Quoraal).

### Fixed
- Speed Overlay now properly handles negative values.
- Added more examples for season translations.
- Fabric 1.20.1 build.

## [1.5.1]

### Added
- Support for 26.1-snapshot-6.
- Support for [Player Locator Plus Reforged](https://modrinth.com/mod/player-locator-plus-reforged).
- [Dead Reckoning](https://modrinth.com/mod/dead-reckoning)'s overlay is now shown when a compass overlay is active.

### Changed
- Tough as Nails now calculates temperature based on the block position rather than the player position.

### Fixed
- Support for newer versions of [Better Player Locator Bar](https://modrinth.com/mod/bplb).
- 1.21.11 versions of Polytone causing Immersive Overlays to not render.

## [1.5.0]

### Added
- Compasses can now display direction overlays (disabled by default).
- Support for Wind Overlays with [Breezy](https://modrinth.com/mod/breezy) installed.
- Support for [Thermoo](https://modrinth.com/mod/thermoo/) on 1.21.1 NeoForge.
- Support for 26.1-snapshot-1.

### Changed
- Compass text now uses proper colour codes rather than legacy formatting code names.
- Removed all support for 1.19.2 - this version is now discontinued.

### Fixed
- Keybind not working on 1.20.1 Forge.
- Unused mixins are now properly disabled.

## [1.4.10] - 2025-12-21

### Fixed
- Crash with Oreganized.

## [1.4.9] - 2025-12-09

### Fixed
- Incorrect clock placement.

## [1.4.8] - 2025-12-06

### Fixed
- Crash from new version of Traveler's Backpack.

## [1.4.7] - 2025-12-03

### Added
- Keybind for opening mod configurations.
- Support for Sophisticated Backpacks on 1.21.10 NeoForge.

### Fixed
- Legendary Survival Overhaul compat on NeoForge.
- Clock overlay placement when weather icon is not visible.

## [1.4.6] - 2025-11-21

### Fixed
- Mixins not applying on LegacyForge.

## [1.4.5] - 2025-11-20

### Added
- Debug option to disable end cap rendering (might improve the appearance of some custom resource packs)

### Fixed
- Filled maps now show biome overlays.
- Basalt Deltas now show their biome icon.
- Crash on newly released Traveler's Backpacks for 1.21.10.

## [1.4.4]

### Added
- Aliases for the Sparse Jungle biome and some Wilder Wild biomes.

### Changed
- Accessorify support has been removed as Accessorify now handles Immersive Overlays support itself.

### Fixed
- Ecliptic Seasons and Curios support now works correctly on 1.21.1 NeoForge.


## [1.4.3] - 2025-10-16

### Fixed

- Late season overlays not working correctly.

## [1.4.2] - 2025-10-16

### Added
- River, Frozen River, Ice Spikes, and Snowy Beach biome overlay textures. (@noelledotjpg)
- Biome overlay textures for Clifftree (kelpiesaurus)

### Changed
- Season, Temperature, and Speed mod compat options are now in their individual sections instead of the general compat category.

### Fixed
- Clock Overlay placement being off.
- Oreganized 1.21.1 integration not working correctly.
- Fallback text on biome overlays.

## [1.4.1] - 2025-10-14

### Added
- Support for detecting [Antique Atlas 4](https://modrinth.com/mod/antique-atlas-4) items in containers. This requires the mod to be configured to require an item, and will work when the mod is remapped by Sinytra Connector.
- A global "on/off" setting has been added to the config, which can be changed via a keybind (default binding is disabled).

### Fixed
- Locator bar toggle now uses the correct config.
- Issues with mod loading on NeoForge.

## [1.4.0] - 2025-10-13

### Added
- Reworked buildscript to temporarily restore 1.19.2, 1.20.1 and 1.21.5 targets. This includes support for Ecliptic Seasons and TerraFirmaCraft on 1.20.1.
- Clock, Compass, and Biome overlays can now have their text colour changed.
- Added support for detecting items in [Trinkets](https://modrinth.com/mod/trinkets) slots.
- Jade overlay can now have the activation item changed, the new default config also includes Goggles from Create.
- Compatibility with [Thermoo](https://modrinth.com/mod/thermoo), displaying temperature.
- Support for detecting temperature based off biome client tags from [Forgified Fabric API](https://modrinth.com/mod/forgified-fabric-api).
- Season Overlays now shows sub-season and tropical season information from Serene Seasons.

### Changed
- Various compatibility checks for mods are now loader specific where necessary (e.g. you will no longer see a nonfunctional Fabric Seasons toggle as an option when running Immersive Overlays for Forge).

### Fixed
- Temperature overlay now shows correct information when Cold Sweat is configured to Celsius.
- Reduced Biome Info overlapping with coordinates.
- Time and Season overlay overlapping.

## [1.3.2] - 2025-10-01

### Added
- Support for seasons from Ecliptic Seasons and TerraFirmaCraft.

### Fixed
- Missing config translation key.

## [1.3.1] - 2025-09-26

### Added
- Support for biomes from No Man's Land, Abundant Atmosphere, and New World.
- Support for detecting temperature based off biome tags on Fabric.
- Support for disabling Jade's overlay until a Spyglass is the inventory.
- Added Map Atlases to the list of items that trigger Biome Overlays.

## Changed
- Updated Accessorify support to 2.2.1.

### Fixed
- Issues with locator bar support on NeoForge 1.21.8.


## [1.3.0] - 2025-09-08

### Added
- Biome overlays, displayed when a map is in the inventory, that show the current biome. Additional biomes can be added via resource packs, with support for all of Minecraft's biomes included.
  - Mod support is in the works - Atmospheric, Quark, and Nature's Spirit have biomes included in this release. Always looking for contributions, and more can be added by modpackers.
  - Adding more biomes is simple. As an example, to add a texture to Dunes from Atmospheric (`atmospheric:dunes`), your resource pack should have a texture with the path `assets/atmospheric/textures/immersiveoverlays/dunes.png`.
  - Immersive Overlays also has a system for redirects - allowing multiple biomes to use the same texture. To add a redirect to Flourishing Dunes from Atmospheric (`atmospheric:flourishing_dunes`) so that it reuses the texture of Dunes, your resource pack should have a text file with the path `assets/atmospheric/textures/immersiveoverlays/dunes.txt`, with the contents `atmospheric:dunes`.
- Temperature overlays, displayed when a thermometer is in the inventory, that show the current temperature.
  - In vanilla, this data is sourced from the biome's temperature.
  - With [Oreganized](https://modrinth.com/mod/oreganized) installed, this data is sourced from the Thermometer.
  - With [Tough as Nails](https://modrinth.com/mod/tough-as-nails) installed, this data is sourced from the player's temperature.
  - With [Cold Sweat](https://modrinth.com/mod/cold-sweat/) installed, this data is sourced from the player's temperature.
  - With [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) installed, this data is sourced from the player's temperature.
- Season overlays, displayed when a calendar is in the inventory, that show the current season.
  - Supports [Serene Seasons](https://modrinth.com/mod/serene-seasons), [Fabric Seasons](https://modrinth.com/mod/fabric-seasons), and [Simple Seasons](https://modrinth.com/mod/simple-seasons).
- Speed overlays, displayed when a speedometer is in the inventory, that display the current speed.
  - Supports [Oreganized](https://modrinth.com/mod/oreganized).
- Added support for detecting overlay items in Curios slots (1.20+).
- Added support for detecting overlay items in Traveler's Backpacks.
- Added support for detecting overlay items in Sophisticated Backpacks.
- Added support for Xaero's World Map in parity with the existing support for Xaero's Minimap.
- Option to show the current day in the clock's overlay.
- Option to show overlays without an item required.
- Option to show overlays when F3 is open.
- Option to fix overlays in a specific position.
- Individual options to left align particular overlays.
- X/Z overlay items can now be set independently.
- New config option to allow compasses in bundles in Shulkers to function again.

### Changed
- Clock overlays no longer function in the Nether.
- Overlays are now placed on individual layers, helping compatibility with mods like Raised.

### Fixed
- Overlays are now properly hidden by F1.
- Weather overlays no longer move randomly.
- Backpacks function again (1.21.5).

## [1.2.0] - 2025-04-30

### Added
- Support for overlay items in backpacks and other armour slots.
- Support for overlay items in accessory slots from Accessories.
- When Accessorify is present, Immersive Overlays will replace Accessorify overlays with Immersive Overlays. This can be disabled in the config.

## [1.1.1] - 2025-04-24

### Fixed
- Rendering issued with Raised on NeoForge.

## [1.1] - 2025-04-25

### Added
- Players with [Player Locator Plus](https://modrinth.com/mod/player-locator-plus) or [Better Player Locator Bar](https://modrinth.com/mod/bplb) installed now require a compass item in the inventory to display the bar. This can be disabled in the config.

### Changed
- Compat now has its own section in the config.
- Xaero's Minimap compat can now be disabled.

### Fixed
- Registry code loading too early on Fabric.
- No longer crashes on Forge and NeoForge servers.
- Clipping issues with weather-only and coordinate overlays.
- Map Atlases being installed no longer causes coordinate overlays to not display.

## [1.0.1] - 2025-04-20

### Added
- Config option to disable effects moving overlays.

### Fixed
- No longer clips with negative effects when Map Atlases is installed.
- Dyed sacks now show overlays correctly.
- Registry code loading too early on Forge.

## [1.0.0] - 2025-04-17

Initial release.