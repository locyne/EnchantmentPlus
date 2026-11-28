# Changelog

All notable changes to Enchantment Plus are documented here.

## [1.4.0] - 2026-11-26

- Migrated the Java package from com.xaeka.enchantmentplus to com.locyne.enchantmentplus.
- Mod id, config path, resource namespace and gameplay behavior are unchanged.
- Jar name: EnchantmentPlus_v1.4.0_26.3.jar

## [1.3.1] - 2026-11-26

- Capped Lure at 5: in Java Edition levels above 5 make the wait time <= 0, so the bobber never bites.
- Existing configs are clamped to the current hard caps on load and written back.
- Jar name: EnchantmentPlus_v1.3.1_26.3.jar

## [1.3.0] - 2026-11-25

- Added per-enchantment hover tooltips showing the available level range and the reason for special caps.
- Removed the artificial 50-level enchanting-table cap; tableMaxLevel now accepts 1-500.
- Reverted mod metadata to English.
- Jar name: EnchantmentPlus_v1.3.0_26.3.jar

## [1.2.0] - 2026-11-25

- Added a Cloth Config visual settings screen with categories, toggles and integer fields.
- Falls back to the built-in JSON editor when Cloth Config is not installed.
- Jar name: EnchantmentPlus_v1.2.0_26.3.jar

## [1.1.0] - 2026-11-25

- Default display mode is now Arabic numerals.
- Default max level is 10 for normal enchantments; table, loot and trade defaults are also 10.
- Added wiki-based hard caps (loyalty 86, multishot 18, quick charge 5, frost walker 14, piercing 127, swift sneak 5, soul speed 100, ...).
- Anvil XP cost now scales with the configured max level (vanilla max level keeps its vanilla cost).
- Author renamed to locyne; jar naming changed to EnchantmentPlus_v<version>_26.3.jar.

## [1.0.0] - 2026-11-24

- Initial release: universal Fabric + NeoForge jar for Minecraft 26.3.
- Per-enchantment max levels up to 500, scaled enchanting table, loot and librarian trades.
- Anvil same-level enchanted-book merging for 1 XP level.
- Roman/Arabic level display.
