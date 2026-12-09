---
title: BukkitPixelmonPlaceholders - Troubleshooting
nav: Troubleshooting
summary: Find what you see happening, and how to fix it.
keywords: [error, not working, does not load, placeholder not replaced, ErrorOnPlaceholder, PixelmonExtension, conflict, empty, faq]
related: [installation, placeholders, config]
---
## The plugin does not load, or shows an error when the server starts

- EverNifeCore is missing, or it is version 3. This version needs [EverNifeCore 2.0.4.4](https://github.com/EverNife/EverNifeCore/releases/tag/v2.0.4.4).
- The server does not have Pixelmon Reforged, or the [Minecraft version](wiki:installation#minecraft-versions) is another.

## The placeholder appears as written

- PlaceholderAPI is missing. Put it in `plugins/` and restart.
- The name is wrong. Copy it from `/bpp list`{copy}.
- You changed the [beginning of the placeholders](wiki:config#the-beginning-of-the-placeholders), and did not restart or did not change it in the menu.

## The placeholder is empty

There is no Pokémon in that slot, or that Pokémon does not have what you asked for. To show a word for an empty slot, see [The text of an empty slot](wiki:config#the-text-of-an-empty-slot).

## "It seems that you are using Neovitalism's PixelmonExtension..."

Another expansion uses the same beginning, `pixelmon`. Delete the other one from `plugins/PlaceholderAPI/expansions/`, or change the [beginning](wiki:config#the-beginning-of-the-placeholders) of this one.

## "[Invalid Party Slot Number] ..."

The number of the slot has to be from `1` to `6`.

## "[ErrorOnPlaceholder==...]"

The plugin could not calculate it, and the console has the reason. With a [filter](wiki:placeholders#filters), check if each word has `=true` or `=false`, and if the text is between `[` and `]`.

## My words do not appear in the place of the result

- `Enabled` is `false` in `Remappings.yml`.
- The original result is written in another way. Look at it in `/bpp list`{copy}: upper and lower case make a difference.
- It is a [filter](wiki:placeholders#filters). Its result is not changed.
