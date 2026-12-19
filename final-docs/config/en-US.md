---
title: BukkitPixelmonPlaceholders - Settings
nav: Settings
summary: Change the text of an empty slot, of true and false, and of any other result.
keywords: [config.yml, Remappings.yml, settings, prefix, PAPIPlaceholderPrefix, DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON, empty slot, deluxemenus, translate, true, false, remap]
related: [placeholders, commands, troubleshooting]
icon: gear
---
The files are in `plugins/BukkitPixelmonPlaceholders/`. After you change them, run `/bpp reload`{copy}.

## The text of an empty slot

Choose what a placeholder shows when there is no Pokémon in that slot. In `config.yml`:

```yaml
Settings:
  DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON: 'None'
```

The default is an empty text, `''`. Use a word if your menu plugin, such as DeluxeMenus, does not work well with an empty one.

A player who is not online also gets this text. Only the [next legendary](wiki:placeholders#next-legendary), the next Mega Boss and `dex_total_size` still answer.

## Change the text of a result

Write your words in the place of what the placeholders answer. In `Remappings.yml`:

```yaml
PlaceholderRemapperSystem:
  Enabled: true
GlobalRemapper:
  'true':
    value: '&aYes'
  'false':
    value: '&cNo'
```

`Enabled` starts as `false`: nothing changes until you turn it on. `GlobalRemapper` is for every placeholder.

Each block has the original result and, in `value`, the text in its place, with color codes. Upper and lower case make a difference in the original result.

## Change the text of one placeholder

Use the two other blocks of `Remappings.yml`. They win over `GlobalRemapper`.

```yaml
NormalRemaps:
  '%pixelmon_party_size_all%':
    '6':
      value: '&aFull party'
PokemonSpecificRemaps:
  '%pixelmon_party_slot_X_is_present%':
    'true':
      value: '&aOccupied'
    'false':
      value: '&cEmpty'
```

`NormalRemaps` is for the placeholders of the player. `PokemonSpecificRemaps` is for the ones of a slot: write `X` in the place of the number, and it is for all six.

Changed the [beginning of the placeholders](#the-beginning-of-the-placeholders)? Write your beginning here too, as in `%bpppixelmon_wins%`.

## The beginning of the placeholders

Change the word `pixelmon` if another expansion already uses it. In `config.yml`:

```yaml
Settings:
  PAPIPlaceholderPrefix: bpppixelmon
```

The default is `pixelmon`. With the example, `%pixelmon_wins%` becomes `%bpppixelmon_wins%`. This setting needs a **restart**.

## Debug messages

See in the console how each Pokémon was compared with a [filter](wiki:placeholders#filters). In `config.yml`:

```yaml
DebugMode:
  enabled: true
  DebugModules:
    POKEMON_FILTER: true
```

`enabled` starts as `false`. Turn it off again after the test.
