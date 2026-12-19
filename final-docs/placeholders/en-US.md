---
title: BukkitPixelmonPlaceholders - Placeholders
nav: Placeholders
summary: Every placeholder of the player and of each Pokémon in the party, by subject.
keywords: ["%pixelmon_party_slot_1_name%", "%pixelmon_dex_percentage%", pokemon, party, slot, level, shiny, nature, ability, iv, ev, moves, pokedex, wins, battle, legendary, catch combo, hover]
related: [commands, config]
icon: puzzle
---
The ones of a Pokémon have the number of the slot, from `1` to `6`: `%pixelmon_party_slot_1_name%`{copy}. In those tables, write only the end in the place of `name`.

## Party of the player

How many Pokémon the player has, and how strong they are.

| Placeholder | What it shows |
|---|---|
| `%pixelmon_party_size_all%`{copy} | How many in the party, with eggs |
| `%pixelmon_party_size_pokemononly%`{copy} | How many, without eggs |
| `%pixelmon_party_size_eggonly%`{copy} | How many eggs |
| `%pixelmon_party_size_ableonly%`{copy} | How many can battle |
| `%pixelmon_average_level%`{copy} | The average level |
| `%pixelmon_lowest_level%`{copy} | The lowest level |
| `%pixelmon_highest_level%`{copy} | The highest level |

## Pokédex

How much of the Pokédex the player has completed.

| Placeholder | What it shows |
|---|---|
| `%pixelmon_dex_count_caught%`{copy} | Species caught |
| `%pixelmon_dex_count_seen%`{copy} | Species seen |
| `%pixelmon_dex_total_size%`{copy} | Species that exist |
| `%pixelmon_dex_percentage%`{copy} | How much is complete, with the `%` sign |

## Battles and catch combo

Results of the battles, and the sequence of catches of the same species.

| Placeholder | What it shows |
|---|---|
| `%pixelmon_wins%`{copy} | Wins |
| `%pixelmon_losses%`{copy} | Losses |
| `%pixelmon_kdr%`{copy} | Wins for each loss, times 100. Without losses, `0` |
| `%pixelmon_is_in_battle%`{copy} | `true` if the player is in a battle |
| `%pixelmon_is_in_battle_pvp%`{copy} | `true` if it is against another player |
| `%pixelmon_is_in_battle_pve%`{copy} | `true` if it is not against a player |
| `%pixelmon_catchcombo_amount%`{copy} | The catch combo |
| `%pixelmon_catchcombo_species%`{copy} | The species of the combo |
| `%pixelmon_catchcombo_species_localized%`{copy} | The translated name of that species |

## Next legendary

The time until Pixelmon tries to create the next legendary.

| Placeholder | What it shows |
|---|---|
| `%pixelmon_next_legendary_formatted%`{copy} | The time, ready to show |
| `%pixelmon_next_legendary_minutes%`{copy} | Only the minutes |
| `%pixelmon_next_legendary%`{copy} | Only the seconds |

The next Mega Boss works the same way: `%pixelmon_next_megaboss_formatted%`{copy}, `%pixelmon_next_megaboss_minutes%`{copy} and `%pixelmon_next_megaboss%`{copy}.

## Name and level

Who the Pokémon is. Example: `%pixelmon_party_slot_1_level%`{copy}.

| End | What it shows |
|---|---|
| `is_present` | `true` if there is a Pokémon in the slot |
| `name` | The translated name of the species |
| `display_name` | The nickname, or the name if it has none |
| `species` | The same as `name` |
| `pokedex_number` | The number in the Pokédex |
| `level` | The level |
| `exp`, `exp_to_level_up` | The experience now, and the one to the next level |
| `form`, `form_unlocalized` | The form, translated and in the name of the mod |
| `type_all`, `type_1`, `type_2` | The types |
| `gender` | The gender, with color |
| `growth`, `size` | The size. Both are the same |
| `nature` | The nature, and the one of the mint if it used one |
| `ability` | The ability |
| `held_item` | The held item |
| `move1`, `move2`, `move3`, `move4` | The moves |
| `friendship`, `friendship_percentage` | The friendship, from 0 to 255 and in `%` |
| `originaltrainer_name`, `originaltrainer_uuid` | The first trainer |

## Rare and special

If it is shiny, legendary and the like. Example: `%pixelmon_party_slot_1_shiny%`{copy}.

| End | What it shows |
|---|---|
| `shiny`, `is_legendary`, `is_ultrabeast` | `true` or `false` |
| `shiny_special`, `is_legendary_special`, `is_ultrabeast_special` | A colored text such as `(Shiny)`, or nothing |
| `can_gmax` | `true` if it can Gigantamax |
| `dynamax_level` | The Dynamax level |
| `palette`, `palette_unlocalized` | The palette, translated and in the name of the mod |
| `texture` | The path of the texture of the palette |
| `hidden_power` | The type of Hidden Power |
| `clones` | How many times a Mew was cloned |
| `enchantments` | How many items Azelf, Mesprit or Uxie enchanted |
| `sprite` | The data of the photo item, for menus that use it |

## Eggs

Example: `%pixelmon_party_slot_1_is_egg%`{copy}.

| End | What it shows |
|---|---|
| `is_egg`, `is_non_egg` | `true` or `false` |
| `egg_steps` | The steps, as in `120/5120`. Nothing if it is not an egg |
| `egg_groups` | The egg groups. Nothing if it is not an egg |
| `unbreedable` | `Breedable` or `Unbreedable`, with color |

## IVs and EVs

The hidden points of a Pokémon. Example: `%pixelmon_party_slot_1_iv_percentage%`{copy}. For EVs, change `iv` to `ev`.

| End | What it shows |
|---|---|
| `iv_percentage` | How close to the maximum, with the `%` sign |
| `iv_total`, `iv_total_max` | The sum, and the maximum |
| `iv_hp`, `iv_speed` | HP and speed |
| `iv_attack`, `iv_defense` | Attack and defense |
| `iv_special_attack`, `iv_special_defense` | Special attack and special defense |

An IV trained with a bottle cap comes in light blue.

## Filters

Count the Pokémon of the party that are as you want. This one counts the shinies that are not eggs:

```
%pixelmon_party_contains_spec_[shiny=true|egg=false]%
```

Between the brackets go one or more of `shiny`, `egg`, `mega`, `legendary` and `ultrabeast`, with `=true` or `=false`, separated by `|`. A word alone counts as `=true`: `[shiny]` is `[shiny=true]`.

A filter the plugin cannot read answers `[filters: ...]`, with what is wrong.

### A single slot
For a single slot, the answer is `true` or `false`:

```
%pixelmon_party_slot_1_spec_contains_[legendary=true]%
```

### A flag of Pixelmon
This one tells if the Pokémon has a flag of Pixelmon, such as `unbreedable`:

```
%pixelmon_party_slot_1_specflag_contains_unbreedable%
```

## Without color

Some answers come with color. To take it out, write `uncolorfy_` after `pixelmon_`:

```
%pixelmon_uncolorfy_party_slot_1_gender%
```
