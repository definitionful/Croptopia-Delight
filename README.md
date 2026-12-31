# Croptopia Delight

A standalone NeoForge addon that connects Croptopia ingredients to Farmer's Delight cooking-pot recipes and shared food tags.

- **Minecraft:** 1.21.1
- **Loader:** NeoForge 21.1.219+
- **Java:** 21
- **Mod ID:** `croptopia_delight`
- **Companion mods:** Farmer's Delight 1.3.4+ and Croptopia 4.2.0+

This is an independent implementation in this repository. It does not copy code from, fork, or depend on another compatibility addon.

## Included compatibility

### Cooking-pot recipes

| Recipe | Croptopia integration | Farmer's Delight result |
|---|---|---|
| Fried Rice | Croptopia rice and onion | Fried Rice |
| Vegetable Soup | Croptopia tomato and onion | Vegetable Soup |
| Ratatouille | Croptopia vegetables through shared food tags | Ratatouille |
| Vegetable Noodles | Croptopia vegetables through shared food tags | Vegetable Noodles |
| Tomato Sauce | Croptopia tomatoes and onions | Tomato Sauce |
| Pumpkin Soup | Croptopia onions, garlic, pepper and pumpkin | Croptopia Pumpkin Soup |
| Steamed Crab | Croptopia crab and water bottle tags | Croptopia Steamed Crab |

Recipes use Farmer's Delight's native `farmersdelight:cooking` type and are server-authoritative data. The Croptopia-specific ingredients are drawn from its registered items and common tags.

### Shared food tags

- `c:foods/vegetable` includes Croptopia's `#c:vegetables` tag.
- `c:foods/fruit` includes Croptopia's `#c:fruits` tag.
- Crop-specific bridges are provided for Croptopia onion, rice, and tomato.

These shared tags allow Farmer's Delight recipes and other compatible mods to accept Croptopia produce wherever they use the corresponding common food tag. Two Croptopia cooking-pot recipes (Pumpkin Soup and Steamed Crab) are also ported to Farmer's Delight's cooking-pot recipe type, so the Croptopia cooking-pot item is not required for those conversions.

## Install

Put the built jar alongside NeoForge for Minecraft 1.21.1, Farmer's Delight for 1.21.1, and Croptopia for 1.21.1.

Both companion mods are required because the shipped recipes directly reference their registries and tags.

## Build

Requires JDK 21 and Gradle 8.8 or newer.

```sh
gradle build
```

The output jar is written to `build/libs/`.

## Validation status

The source and recipe data are committed. JSON syntax and the upstream Farmer's Delight cooking recipe shape have been checked, but a full Gradle build, datapack load, and in-game test still need to be run in a Java 21 / NeoForge 1.21.1 environment. This repository does not yet claim a verified release.

## Upstream projects

- [Farmer's Delight](https://github.com/vectorwing/FarmersDelight)
- [Croptopia](https://github.com/ExcessiveAmountsOfZombies/Croptopia)
