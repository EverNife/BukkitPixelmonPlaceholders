---
title: BukkitPixelmonPlaceholders - Commands and permissions
nav: Commands and permissions
summary: Both commands, their permissions and an example to copy.
keywords: [command list, permission node, /bpp, /bpp list, /bpp test, /bpp reload, bukkitpixelmonplaceholders.command]
related: [placeholders, config]
icon: terminal
---
The command is `/bukkitpixelmonplaceholders`, and `/bpp` is its alias.

| Command | What it does | Permission |
|---|---|---|
| [/bpp list](#bpp-list) | Shows the placeholders with your values | `bukkitpixelmonplaceholders.command.test`{copy} |
| [/bpp reload](#bpp-reload) | Reads the files again | `bukkitpixelmonplaceholders.command.reload`{copy} |

## /bpp list

Shows the placeholders and, next to each one, the value for you. Alias: `/bpp test`.

```
/bpp list 2
```

**Usage:** `/bpp list [page]`

![The list of placeholders with the values of the player](images/bpp-test-command.png)

Put the mouse over a line to read what it is. Click to write the placeholder in your chat box, and copy it from there. The ones of a Pokémon use slot 1: change the number for the others.

Only players use this command. The [filters](wiki:placeholders#filters) and the other placeholders that need a word of yours come at the end, with `(template)` in the place of the value.

## /bpp reload

Reads `config.yml` and `Remappings.yml` again, without a restart.

```
/bpp reload
```

The only setting that needs a restart is the [beginning of the placeholders](wiki:config#the-beginning-of-the-placeholders).
