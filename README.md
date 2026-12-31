# Croptopia Delight

A standalone NeoForge compatibility addon connecting Croptopia ingredients with Farmer's Delight cooking and food-preparation gameplay.

- **Mod ID:** `croptopia_delight`
- **Initial target:** Minecraft 1.21.1 / NeoForge
- **Runtime integrations:** Farmer's Delight and Croptopia

This is an independent addon. It does not fork, replace, or require an existing compatibility addon.

## Goals

- Add Croptopia ingredients to appropriate Farmer's Delight cooking-pot and cutting-board recipes.
- Keep integration safe when either companion mod is absent.
- Keep recipes server-authoritative and compatible with dedicated servers.
- Avoid duplicate or unbalanced recipes, with documented ingredient/output mappings.

## Compatibility target

The initial target is Minecraft 1.21.1 on NeoForge. Croptopia has a published NeoForge 1.21.1 release line; exact Farmer's Delight and Croptopia dependency ranges will be pinned after checking the actual artifacts and validating the build.

## Development status

**In development — bootstrap stage.**

The repository is being initialized. Recipe coverage and compatibility are not yet implemented or tested. No release compatibility is claimed until tested with the actual mod jars.

## Build

The project targets Java 21 and NeoForge's ModDev Gradle toolchain. Build instructions will be finalized when the Gradle wrapper and build configuration are committed.

## License

License selection is pending. No upstream code is copied into this project at this stage.

## Upstream projects

- [Farmer's Delight](https://github.com/vectorwing/FarmersDelight)
- [Croptopia](https://github.com/ExcessiveAmountsOfZombies/Croptopia)
