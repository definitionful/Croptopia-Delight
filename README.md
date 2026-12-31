# Croptopia Delight

A standalone NeoForge compatibility addon that brings Croptopia ingredients into Farmer's Delight cooking and food-preparation gameplay.

- **Mod ID:** `croptopia_delight`
- **Initial target:** Minecraft 1.21.1 / NeoForge
- **Required at runtime:** NeoForge
- **Optional integrations:** Farmer's Delight and Croptopia

This project is an independent addon. It does not fork, replace, or require an existing Croptopia/Farmer's Delight compatibility addon.

## Goals

- Add Croptopia ingredients to Farmer's Delight recipes where the ingredient and output make gameplay sense.
- Support Farmer's Delight cooking-pot and cutting-board recipe systems through data-driven recipes where possible.
- Keep Croptopia and Farmer's Delight optional so the addon can load without either mod; integration content is enabled only when the relevant mods are present.
- Keep recipe data server-authoritative and usable in multiplayer/dedicated servers.
- Avoid duplicate or unbalanced recipes and document the source ingredients and outputs.

## Compatibility target

The first release targets Minecraft 1.21.1 on NeoForge, with Farmer's Delight 1.21.1 and Croptopia's NeoForge 1.21.1 line. Exact dependency ranges will be pinned after the build and runtime integration tests are in place.

## Development status

<badge>In development</badge>

The repository is being bootstrapped. Recipe coverage, dependency metadata, and automated validation will be added in staged commits. No compatibility is claimed until tested with the actual mod jars.

## Build

The project will use Java 21 and the NeoForge ModDev Gradle plugin. Once the Gradle wrapper and build files are committed:

```sh
./gradlew build
```

## License

License selection is pending. No code from either upstream mod is copied into this project at this stage.

## Upstream projects

- [Farmer's Delight](https://github.com/vectorwing/FarmersDelight)
- [Croptopia](https://github.com/ExcessiveAmountsOfZombies/Croptopia)
