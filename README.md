# Croptopia Delight

A standalone NeoForge addon that adds Croptopia ingredients to Farmer's Delight cooking-pot gameplay.

- **Minecraft:** 1.21.1
- **Loader:** NeoForge 21.1.219+
- **Java:** 21
- **Mod ID:** `croptopia_delight`
- **Companion mods:** Farmer's Delight 1.3.4+ and Croptopia 4.2.0+

This is an independent implementation in this repository. It does not copy code from, fork, or depend on another compatibility addon.

## Implemented

| Recipe | Ingredients | Result |
|---|---|---|
| Croptopia Fried Rice | Croptopia rice, Croptopia onion, egg, carrot | Farmer's Delight Fried Rice |
| Croptopia Vegetable Soup | Croptopia tomato, onion, potato, carrot | Farmer's Delight Vegetable Soup |

Recipes use Farmer's Delight's native `farmersdelight:cooking` recipe type. They are data-driven and server-authoritative; no client-only hooks or companion-mod Java references are required.

## Install

Put the built jar alongside NeoForge for Minecraft 1.21.1, Farmer's Delight for 1.21.1, and Croptopia for 1.21.1.

Both companion mods are required because the shipped recipes directly reference their registries.

## Build

Requires JDK 21 and Gradle 8.8 or newer.

```sh
gradle build
```

The output jar is written to `build/libs/`.

## Validation status

The project files and recipe JSON have been committed. A full Gradle build and in-game test still need to be run in a Java 21 / NeoForge 1.21.1 environment; this repository does not yet claim a verified release.

## Upstream projects

- [Farmer's Delight](https://github.com/vectorwing/FarmersDelight)
- [Croptopia](https://github.com/ExcessiveAmountsOfZombies/Croptopia)
