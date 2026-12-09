---
title: BukkitPixelmonPlaceholders - Installation
nav: Installation
summary: Put three plugins on a server that already runs Pixelmon Reforged, and restart.
keywords: [install, download, requirements, pixelmon reforged, evernifecore, placeholderapi, arclight, mohist, 1.16.5, 1.20.2, 1.21.1, dependency]
related: [placeholders, commands, troubleshooting]
---
## Install

1. Have a server that runs mods and plugins together, such as Arclight or Mohist, with **Pixelmon Reforged**.
2. Put [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/) in `plugins/`.
3. Put [EverNifeCore 2.0.4.4](https://github.com/EverNife/EverNifeCore/releases/tag/v2.0.4.4) in `plugins/`.
4. Put `BukkitPixelmonPlaceholders-1.3.1.jar` in `plugins/`.
5. Restart the server.

You do not need to download an expansion of PlaceholderAPI: the plugin creates the placeholders by itself.

> [!WARNING]
> EverNifeCore 3 does not work with this version. Use one that starts with 2.0.4.

## Minecraft versions

The same jar works on these:

| Minecraft | Works |
|---|---|
| 1.16.5 | Yes |
| 1.20.x | Yes. It is made for the Pixelmon of 1.20.2 |
| 1.21.1 | Yes |
| 1.12.2 | No |

## The files it creates

They are in `plugins/BukkitPixelmonPlaceholders/`.

| File | What it is |
|---|---|
| `config.yml` | The [settings](wiki:config) |
| `Remappings.yml` | [Your words](wiki:config#change-the-text-of-a-result) in the place of the results |
