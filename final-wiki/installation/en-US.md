---
title: BukkitPixelmonPlaceholders - Installation
nav: Installation
summary: Put three plugins on a server that already runs Pixelmon Reforged, and restart.
keywords: [install, download, requirements, pixelmon reforged, evernifecore, placeholderapi, arclight, mohist, 1.16.5, 1.20.2, 1.21.1, dependency, update, upgrade, 1.3.1, minecraft version]
related: [placeholders, commands, troubleshooting]
icon: download
---
## Install

1. Have a server that runs mods and plugins together, such as Arclight or Mohist, with **Pixelmon Reforged**.
2. Put [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/) in `plugins/`.
3. Put [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) in `plugins/`.
4. Put `BukkitPixelmonPlaceholders-2.0.1.jar` in `plugins/`.
5. Restart the server.

You do not need to download an expansion of PlaceholderAPI: the plugin creates the placeholders by itself.

> [!WARNING]
> EverNifeCore 2 does not work with this version. Use one that starts with 3.

## Minecraft versions

The same jar runs on Minecraft 1.16.5, 1.20.x and 1.21.1. On 1.20.x it uses the Pixelmon of 1.20.2.

On another version, or without Pixelmon, the plugin starts but creates no placeholder. The console says why.

## The files it creates

They are in `plugins/BukkitPixelmonPlaceholders/`.

| File | What it is |
|---|---|
| `config.yml` | The [settings](wiki:config) |
| `Remappings.yml` | [Your words](wiki:config#change-the-text-of-a-result) in the place of the results |

## Update from 1.3.1

Version 2 needs EverNifeCore 3, so every plugin that uses EverNifeCore changes together.

1. Stop the server and make a backup of the `plugins/` folder.
2. Delete `BukkitPixelmonPlaceholders-1.3.1.jar` and the jar of EverNifeCore 2 from `plugins/`.
3. Put the two new jars in `plugins/` and start the server.

### What changed in version 2
Your `config.yml` and `Remappings.yml` stay. After the update:

- In `Remappings.yml`, rename `GlobaRemapper` to `GlobalRemapper`. The old name is no longer read.
- Changed the [beginning of the placeholders](wiki:config#the-beginning-of-the-placeholders)? In `Remappings.yml`, write your beginning in the place of `%pixelmon_`.
