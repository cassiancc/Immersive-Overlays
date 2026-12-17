# Immersive Overlays

<a href='https://modrinth.com/mod/immersive-overlays/versions?l=fabric'><img alt="fabric" height="56" src="https://raw.githubusercontent.com/intergrav/devins-badges/refs/heads/v3/assets/cozy/supported/fabric_vector.svg"></a>
<a href='https://modrinth.com/mod/immersive-overlays/versions?l=neoforge&l=forge'><img alt="forge" height="56" src="https://raw.githubusercontent.com/cassiancc/Cassians-Badges/refs/heads/main/cozy/NeoForge.svg"></a>
<a href='https://www.curseforge.com/minecraft/modpacks/raspberry-flavoured'><img alt="Raspberry Flavoured" height="56" src="https://raw.githubusercontent.com/cassiancc/Cassians-Badges/refs/heads/main/cozy/Raspberry-Flavoured.svg?"></a>

This mod integrates a highly configurable coordinate overlay as an in-world mechanic, allowing it to only be visible as long as the player has a compass. In addition, it offers a similar overlay for clocks, showing the time of day.

## Coordinate Overlays

Coordinate overlays for the player's X and Z coordinates are visible whenever the player has a compass in their inventory, including in a bundle.

In 1.21.6 and above, the Player Locator Bar also requires a compass. This can be disabled in the config.

When a player additionally has an item that displays depth, like a [Supplementaries](https://modrinth.com/mod/supplementaries) Altimeter or a Depth Gauge from mods like [Caverns & Chasms](https://modrinth.com/mod/caverns-and-chasms) or [Spelunkery](https://modrinth.com/mod/spelunkery), the Y coordinate value is shown as well. If no item is available, a compass item is sufficient to show the overlay.

## Time and Weather Overlays

An overlay displaying the current time of day is displayed whenever the player has a clock in their inventory, including in a bundle.

When a player additionally has an item that displays the weather, like a [Caverns & Chasms](https://modrinth.com/mod/caverns-and-chasms) Barometer, the weather is shown as well. If no item is available, a clock item is sufficient to show the overlay.

## Biome Overlays

An overlay displaying the current biome is displayed whenever the player has a clock in their map, including in a bundle.

This feature supports all vanilla biomes, as well as some modded biomes. Mod support can be added via resource packs by adding a 16x16 sprite to `assets/<modname>/textures/immersiveoverlays/<biomename>.png`.

## Season Overlays

An overlay displaying the current season is displayed whenever the player has a calendar in their inventory, including in a bundle.

This requires a compatible seasons mod, with support for [Serene Seasons](https://modrinth.com/mod/serene-seasons), [Fabric Seasons](https://modrinth.com/mod/fabric-seasons), [Ecliptic Seasons](https://www.curseforge.com/minecraft/mc-mods/ecliptic-seasons) and [Simple Seasons](https://modrinth.com/mod/simple-seasons), and [Homeostatic Seasons](https://modrinth.com/mod/homeostatic-seasons).

## Temperature Overlays

An overlay displaying the current temperature is displayed whenever the player has a thermometer in their inventory, including in a bundle.

- In vanilla, this data is sourced from the biome's temperature.
- With [Oreganized](https://modrinth.com/mod/oreganized) installed, this data is sourced from the Thermometer.
- With [Tough as Nails](https://modrinth.com/mod/tough-as-nails) installed, this data is sourced from the player's temperature.
- With [Cold Sweat](https://modrinth.com/mod/cold-sweat/) installed, this data is sourced from the player's temperature.
- With [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) installed, this data is sourced from the player's temperature.
- With [Thermoo](https://modrinth.com/mod/thermoo) installed, this data is sourced from the player's temperature.

## Speed Overlays

An overlay displaying the current temperature is displayed whenever the player has a speedometer in their inventory, including in a bundle.

- In vanilla, this data is sourced from the player's speed.
- With [Oreganized](https://modrinth.com/mod/oreganized) installed, this data is sourced from the Speedometer.

## Wind Overlays

An overlay displaying wind intensity and direction is displayed whenever the player has a gust gauge in their inventory, including in a bundle.

- With [Breezy](https://modrinth.com/mod/breezy) installed, this data is sourced from the Gust Gauge.
- With [FrozenLib](https://modrinth.com/mod/frozenlib/) installed, this data is sourced from its wind manager. Config changes are needed to see the overlay in this case - FrozenLib has no wind detector item.

## Moon Overlays

An overlay displaying the current phase of the moon is displayed whenever the player has a compatible lunar clock in their inventory, including in a bundle. If no item is available, a vanilla clock is sufficient to show the overlay.

Lunar Clocks from the following mods are supported:
- [Spectrum](https://modrinth.com/mod/spectrum)'s Crescent Clock
- [Urkaz Moon Tools](https://modrinth.com/mod/urkaz-moon-tools)'s Lunar Clock
- [Tide 2](https://modrinth.com/mod/tide)'s Lunar Calendar
- [Twilight Forest](https://www.curseforge.com/minecraft/mc-mods/the-twilight-forest/)'s Moon Dial

If you are playing with a mod that adds lunar events, these will replace the active moon phase. Supported mods include:
- [Enhanced Celestials](https://modrinth.com/mod/enhanced-celestials)
- [Enhanced Celestials 2](https://modrinth.com/mod/enhanced-celestials-2-core)
- [Lunar](https://modrinth.com/mod/lunar)

Translations and custom icons are present for Enhanced Celestials 1 and 2. Add-ons will have a generic event moon icon and an automatically generated title. To add a new translation, use the format `gui.<namespace>.moon_phase.<path>`.

## Mod Compatibility

| Icon                                                                                                           | Link                                                                                      | Feature Added                                                                                       |
|----------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------|
| <img src="https://cdn.modrinth.com/data/jtmvUHXj/14fabf4859e845b0bd6659daf2375be3e88f59ec.png" width="64">     | **[Accessories](https://modrinth.com/mod/accessories)**                                   | Items with overlays will work in accessory slots.                                                   |
| <img src="https://cdn.modrinth.com/data/N8ZATCCG/d3ab748e68b21f29fa8b7cee59419088563177bf_96.webp" width="64"> | **[Abundant Atmosphere](https://modrinth.com/mod/abundant-atmosphere)**                   | Biomes from this mod are supported.                                                                 |
| <img src="https://cdn.modrinth.com/data/R4TvILfj/c303420fd7c909cd90b7631ee86e214e981af371_96.webp" width="64"> | **[Additional Additions](https://modrinth.com/mod/addadd)**                               | Depth Meter will show Y coordinate overlays.                                                        |
| <img src="https://cdn.modrinth.com/data/U6GY0xp0/4165eef78a7efa0f5acda964dd094c08ee0e5680.png" width="64">     | **[Alex's Caves](https://modrinth.com/mod/alexs-caves)**                                  | Biomes from this mod are supported.                                                                 |
| <img src="https://cdn.modrinth.com/data/ohZnoWY9/d54e44c14072e9a7ada03609c452b3b5de3ce9b3_96.webp" width="64"> | **[Backpacks for Dummies](https://modrinth.com/mod/backpacks-for-dummies)**               | Items with overlays will work in backpack slots.                                                    |
| <img src="https://cdn.modrinth.com/data/gc8OEnCC/3afe2f097e9deff31158da380647fdc47131756f_96.webp" width="64"> | **[BetterEnd](https://modrinth.com/mod/betterend)**                                       | Biomes from this mod are supported.                                                                 |
| <img src="https://cdn.modrinth.com/data/MpzVLzy5/d35c76a6051d79b35ac33668772ee5a35f2c1f8e.png" width="64">     | **[BetterNether](https://modrinth.com/mod/betternether)**                                 | Biomes from this mod are supported.                                                                 |
| <img src="https://cdn.modrinth.com/data/FsSlev6X/72d75170d1aac86d3efe50b2178c2f4f236efda4_96.webp" width="64"> | **[Bloom](https://modrinth.com/mod/bloom)**                                               | Biomes from this mod are supported                                                                  |
| <img src="https://cdn.modrinth.com/data/AiTMEFuN/86db4415daadd895d595a91cc85652e994433b6b_96.webp" width="64"> | **[Breezy](https://modrinth.com/mod/breezy)**                                             | Wind overlay will display wind data, and Gust Gauges will show wind overlays.                       |
| <img src="https://cdn.modrinth.com/data/tfjmPSbI/ef4fb6857f1f7257b84cbb127fc58f7d7a0f17f6_96.webp" width="64"> | **[Caverns and Chasms](https://modrinth.com/mod/caverns-and-chasms)**                     | Barometers show weather overlays.                                                                   |
| <img src="https://cdn.modrinth.com/data/59ypHk8x/7f18d4126add2833dfbe66ef420609ae8ad4e12c_96.webp" width="64"> | **[Clifftree](https://modrinth.com/mod/clifftree)**                                       | Biomes from this mod are supported                                                                  |
| <img src="https://cdn.modrinth.com/data/uXhSmPjd/bf55420556c30d44d2f5cf7b8915705b9214b4ef.png" width="64">     | **[Cold Sweat](https://modrinth.com/mod/cold-sweat)**                                     | Temperature data will be shown in an overlay.                                                       |
| <img src="https://cdn.modrinth.com/data/vvuO3ImH/2a7323ca80849de0bcb50299e18acdf8bf394682.png" width="64">     | **[Curios](https://modrinth.com/mod/curios)**                                             | Items with overlays will work in accessory slots.                                                   |
| <img src="https://cdn.modrinth.com/data/ofdM7yJE/853ff315489e71f5dd73f98fce57ae1dc1f6baf0_96.webp" width="64"> | **[Ecliptic Seasons](https://modrinth.com/mod/ecliptic-seasons)**                         | Seasons from this mod are supported.                                                                |
| <img src="https://cdn.modrinth.com/data/WXA03JUt/e068fdfc20e4dbd41cea35df5e40b2dcaa0e4294_96.webp" width="64"> | **[Ecliptic Seasons Fabricated](https://modrinth.com/mod/ecliptic-seasons-fabricated)**   | Seasons from this mod are supported.                                                                |
| <img src="https://cdn.modrinth.com/data/2rL16t1O/e2d4d70baba696b30bafc484b87afcddc8ecd554_96.webp" width="64"> | **[Enhanced Celestials](https://modrinth.com/mod/enhanced-celestials)**                   | Moon overlays will support lunar events.                                                            |
| <img src="https://cdn.modrinth.com/data/ugCWUHV9/909c01cbc4c1ebfb17afa40fb10c4ff389b68125_96.webp" width="64"> | **[Enhanced Celestials 2](https://modrinth.com/mod/enhanced-celestials-2-core)**          | Moon overlays will support lunar events.                                                            |
| <img src="https://cdn.modrinth.com/data/KJe6y9Eu/7ce47fcb4242493ad069789298400b14f27737ad.png" width="64">     | **[Fabric Seasons](https://modrinth.com/mod/fabric-seasons)**                             | Seasons from this mod are supported.                                                                |
| <img src="https://cdn.modrinth.com/data/9KawNmQc/icon.png" width="64">                                         | **[FrozenLib](https://modrinth.com/mod/frozenlib)**                                       | Wind overlay will display wind data.                                                                |
| <img src="https://cdn.modrinth.com/data/TQr3t8Sb/fded157d76cfbe1200a4cb0f22f5460e92bcd9e3.gif" width="64">     | **[Legendary Survival Overhaul](https://modrinth.com/mod/legendary-survival-overhaul)**   | Temperature data will be shown in an overlay.                                                       |
| <img src="https://cdn.modrinth.com/data/PwhlJMsW/7cb2efb771a2be23fda2a17f59a96b5ffd2c85b9_96.webp" width="64"> | **[Lunar](https://modrinth.com/mod/lunar)**                                               | Moon overlays will support lunar events.                                                            |
| <img src="https://cdn.modrinth.com/data/8XpQehpK/c85763ed48cc471e4b850a42e741d9a9a48476a1_96.webp" width="64"> | **[New World](https://modrinth.com/mod/new_world)**                                       | Biome overlays will show icons.                                                                     |
| <img src="https://cdn.modrinth.com/data/kjZCvAn6/958489a1729e9e17a6a5a0728ef249236c07f7b3_96.webp" width="64"> | **[No Man's Land](https://modrinth.com/mod/no-mans-land)**                                | Biome overlays will show icons.                                                                     |
| <img src="https://cdn.modrinth.com/data/scvT0o5w/588146a9ad3d89c26a844ec28845c017def3f233.png" width="64">     | **[Ohmega](https://modrinth.com/mod/ohmega)**                                             | Items with overlays will work in accessory slots.                                                   |
| <img src="https://cdn.modrinth.com/data/NTi7d3Xc/dd307fc5ac2b3da4f02104bfa0fe93f470108d82.png" width="64">     | **[Oh The Biomes We've Gone](https://modrinth.com/mod/oh-the-biomes-weve-gone)**          | Biomes from this mod are supported.                                                                 |
| <img src="https://cdn.modrinth.com/data/2FJutzEL/91477db5e5ae1dd45dee19aec340739b6180e15b_96.webp" width="64"> | **[Oreganized](https://modrinth.com/mod/oreganized)**                                     | Temperature and Speedometer support.                                                                |
| <img src="https://cdn.modrinth.com/data/e0Yt2i7Q/b008157924d966de05c130db88e2fa749f02a54e.png" width="64">     | **[Player Locator Plus](https://modrinth.com/mod/player-locator-plus)**                   | Backported locator bar requires a coordinate overlay item.                                          |
| <img src="https://cdn.modrinth.com/data/sGvIum2l/5e61a6defa1035d619217ed88766f5d7a8ca9a51.png" width="64">     | **[Player Locator Plus Reforged](https://modrinth.com/mod/player-locator-plus-reforged)** | Backported locator bar requires a coordinate overlay item.                                          |
| <img src="https://cdn.modrinth.com/data/GVh7zzwG/1a4922c1a45035d18c265ee41591591e1bc5e232_96.webp" width="64"> | **[Reliable Backpacks](https://modrinth.com/mod/reliable-backpacks)**                     | Items with overlays will work in backpack slots.                                                    |
| <img src="https://cdn.modrinth.com/data/IhNtYNEF/53ce20eb8fb38db03e4ebd9e523565bccf33301e_96.webp" width="64"> | **[Serene Seasons](https://modrinth.com/resourcepack/serene-seasons)**                    | Season overlays are supported.                                                                      |
| <img src="https://cdn.modrinth.com/data/HRsneJex/29b6db362a2e4ee3b10a93e5f36188f027f883b9_96.webp" width="64"> | **[Simple Seasons](https://modrinth.com/mod/simple-seasons)**                             | Season overlays are supported.                                                                      |
| <img src="https://cdn.modrinth.com/data/TyCTlI4b/e31c7e2f8769d317339e25b2a8d1b40fbf312729_96.webp" width="64"> | **[Sophisticated Backpacks](https://modrinth.com/mod/sophisticated-backpacks)**           | Items with overlays will work in backpack slots.                                                    |
| <img src="https://cdn.modrinth.com/data/fFEIiSDQ/e9f5f66fa3b67e54acb91258a1428d68311c58bc_96.webp" width="64"> | **[Supplementaries](https://modrinth.com/mod/supplementaries)**                           | Altimeters will show Y overlays and Wind Vanes will show Wind Overlays.                             |
| <img src="https://cdn.modrinth.com/data/3rc31Hgo/56d7be3b232cc8f7ac57a6ec38c0ce3ee2eda649_96.webp" width="64"> | **[Spectrum](https://modrinth.com/mod/spectrum)**                                         | Crescent Clocks will show moon overlays.                                                            |
| <img src="https://cdn.modrinth.com/data/krskFMfA/465cfcd453c22ee5a09884ede98a0442e97658c5.png" width="64">     | **[Spelunkery](https://modrinth.com/mod/spelunkery)**                                     | Depth gauges will show Y coordinate overlays, Magnetic Compasses will show X/Z coordinate overlays. |
| <img src="https://cdn.modrinth.com/data/eA8SXqWL/df51606c81b979611259890f4a9bb68e4c45aeb9.png" width="64">     | **[The Bumblezone](https://modrinth.com/mod/the-bumblezone-fabric)**                      | Biomes from this mod are supported.                                                                 |
| <img src="https://cdn.modrinth.com/data/9TbXlAut/b0aeb05b6e02b4b02d5b38e6cae23964e052b7e4.png" width="64">     | **[Thermoo](https://modrinth.com/mod/thermoo)**                                           | Temperature data will be shown in an overlay.                                                       |
| <img src="https://cdn.modrinth.com/data/die1AF7i/092d1c739b014b6e6480188addb762c30c63f20a_96.webp" width="64"> | **[Tide 2](https://modrinth.com/mod/tide)**                                               | Lunar Calendars will show moon overlays.                                                            |
| <img src="https://cdn.modrinth.com/data/IhNtYNEF/53ce20eb8fb38db03e4ebd9e523565bccf33301e_96.webp" width="64"> | **[Tiered Backpacks](https://modrinth.com/resourcepack/tiered-backpacks)**                | Items with overlays will work in backpack slots.                                                    |
| <img src="https://cdn.modrinth.com/data/ge1sOdFH/fa385c1d5ed5638282faf31e8fc94884bd60d86e.png" width="64">     | **[Tough As Nails](https://modrinth.com/mod/tough-as-nails)**                             | Temperature data will be shown in an overlay.                                                       |
| <img src="https://cdn.modrinth.com/data/5aaWibi9/icon.png" width="64">                                         | **[Trinkets](https://modrinth.com/mod/trinkets)**                                         | Items with overlays will work in accessory slots.                                                   |
| <img src="https://cdn.modrinth.com/data/XaT8sLP6/3749d37537cf7f2a31d7208a231069f2ba6f494b_96.webp" width="64"> | **[Trinkets (Updated)](https://modrinth.com/mod/trinkets-updated)**                       | Items with overlays will work in accessory slots.                                                   |
| <img src="https://cdn.modrinth.com/data/rlloIFEV/271b2133a315ee3d864ea5a429472f0e71591fe3_96.webp" width="64"> | **[Traveler's Backpack](https://modrinth.com/mod/travelersbackpack)**                     | Items with overlays will work in backpack slots.                                                    |
| <img src="https://media.forgecdn.net/avatars/thumbnails/14/212/64/64/635589178760357568.png" width="64">       | **[Twilight Forest](https://www.curseforge.com/minecraft/mc-mods/the-twilight-forest/)**  | Lunar Clocks will show moon overlays.                                                               |
| <img src="https://cdn.modrinth.com/data/1sxtqgoT/c5dce2bd1780e7bca169d8608dd23d28f9ab8771.png" width="64">     | **[Urkaz Moon Tools](https://modrinth.com/mod/urkaz-moon-tools)**                         | Lunar Clocks will show moon overlays.                                                               |
| <img src="https://cdn.modrinth.com/data/1bokaNcj/354080f65407e49f486fcf9c4580e82c45ae63b8_96.webp" width="64"> | **[Xaero's Minimap](https://modrinth.com/mod/xaeros-minimap)**                            | Xaero's configured minimap item will be available in backpack/bundle slots.                         |
| <img src="https://cdn.modrinth.com/data/1bokaNcj/354080f65407e49f486fcf9c4580e82c45ae63b8_96.webp" width="64"> | **[Xaero's World Map](https://modrinth.com/mod/xaeros-world-map)**                        | Xaero's configured world map item will be available in backpack/bundle slots.                       |

## Credits

The concept for this mod came from a prototype by [nöelle](https://modrinth.com/user/noelledotjpg) for Raspberry Flavoured. I took this concept and iterated on it in my mod, [Raspberry Core](https://modrinth.com/mod/raspberry-core), before finalizing it here as Immersive Overlays.

Textures and mod icon are also by [nöelle](https://modrinth.com/user/noelledotjpg).

Textures for Temperature Overlays and Season Overlays by [ProbablyEkho](https://modrinth.com/user/ProbablyEkho).

Textures for No Man's Land, Abundant Atmosphere, and New World biome overlays by KevBo.

Textures for Clifftree biome overlays by [Kelpiesaurus](https://modrinth.com/user/Kelpiesaurus).

Textures for Bloom biome overlays by [sierra_wx](https://modrinth.com/user/sierra_wx).

Textures for Alex's Caves, Better End, Better Nether, Oh The Biomes We've Gone, and The Bumblezone biome overlays by rainbowmechanism.

This repository contains remapped copies of [Antique Atlas 4](https://modrinth.com/mod/antique-atlas-4), as the Fabric version cannot be remapped by ModDevGradle.