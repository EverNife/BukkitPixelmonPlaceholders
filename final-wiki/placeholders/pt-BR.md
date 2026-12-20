---
title: BukkitPixelmonPlaceholders - Placeholders
nav: Placeholders
summary: Todos os placeholders do jogador e de cada Pokémon do time, por assunto.
keywords: ["%pixelmon_party_slot_1_name%", "%pixelmon_dex_percentage%", pokemon, time, posição, nível, shiny, natureza, habilidade, iv, ev, golpes, pokedex, vitórias, batalha, lendário, combo de captura]
related: [commands, config]
icon: puzzle
---
Os de um Pokémon têm o número da posição, de `1` a `6`: `%pixelmon_party_slot_1_name%`{copy}. Nessas tabelas, escreva só o fim no lugar de `name`.

## Time do jogador

Quantos Pokémon o jogador tem, e o quanto são fortes.

| Placeholder | O que mostra |
|---|---|
| `%pixelmon_party_size_all%`{copy} | Quantos no time, com ovos |
| `%pixelmon_party_size_pokemononly%`{copy} | Quantos, sem ovos |
| `%pixelmon_party_size_eggonly%`{copy} | Quantos ovos |
| `%pixelmon_party_size_ableonly%`{copy} | Quantos podem batalhar |
| `%pixelmon_average_level%`{copy} | O nível médio |
| `%pixelmon_lowest_level%`{copy} | O menor nível |
| `%pixelmon_highest_level%`{copy} | O maior nível |

## Pokédex

Quanto da Pokédex o jogador completou.

| Placeholder | O que mostra |
|---|---|
| `%pixelmon_dex_count_caught%`{copy} | Espécies capturadas |
| `%pixelmon_dex_count_seen%`{copy} | Espécies vistas |
| `%pixelmon_dex_total_size%`{copy} | Espécies que existem |
| `%pixelmon_dex_percentage%`{copy} | Quanto está completo, com o sinal `%` |

## Batalhas e combo de captura

Resultado das batalhas, e a sequência de capturas da mesma espécie.

| Placeholder | O que mostra |
|---|---|
| `%pixelmon_wins%`{copy} | Vitórias |
| `%pixelmon_losses%`{copy} | Derrotas |
| `%pixelmon_kdr%`{copy} | Vitórias para cada derrota, vezes 100. Sem derrotas, `0` |
| `%pixelmon_is_in_battle%`{copy} | `true` se o jogador está numa batalha |
| `%pixelmon_is_in_battle_pvp%`{copy} | `true` se é contra outro jogador |
| `%pixelmon_is_in_battle_pve%`{copy} | `true` se não é contra um jogador |
| `%pixelmon_catchcombo_amount%`{copy} | O combo de captura |
| `%pixelmon_catchcombo_species%`{copy} | A espécie do combo |
| `%pixelmon_catchcombo_species_localized%`{copy} | O nome traduzido dessa espécie |

## Próximo lendário

O tempo até o Pixelmon tentar criar o próximo lendário.

| Placeholder | O que mostra |
|---|---|
| `%pixelmon_next_legendary_formatted%`{copy} | O tempo, pronto para mostrar |
| `%pixelmon_next_legendary_minutes%`{copy} | Só os minutos |
| `%pixelmon_next_legendary%`{copy} | Só os segundos |

O próximo Mega Boss funciona do mesmo jeito: `%pixelmon_next_megaboss_formatted%`{copy}, `%pixelmon_next_megaboss_minutes%`{copy} e `%pixelmon_next_megaboss%`{copy}.

## Nome e nível

Quem é o Pokémon. Exemplo: `%pixelmon_party_slot_1_level%`{copy}.

| Fim | O que mostra |
|---|---|
| `is_present` | `true` se há um Pokémon na posição |
| `name` | O nome traduzido da espécie |
| `display_name` | O apelido, ou o nome se não tem um |
| `species` | O mesmo que `name` |
| `pokedex_number` | O número na Pokédex |
| `level` | O nível |
| `exp`, `exp_to_level_up` | A experiência agora, e a do próximo nível |
| `form`, `form_unlocalized` | A forma, traduzida e no nome do mod |
| `type_all`, `type_1`, `type_2` | Os tipos |
| `gender` | O gênero, com cor |
| `growth`, `size` | O tamanho. Os dois são iguais |
| `nature` | A natureza, e a da menta se usou uma |
| `ability` | A habilidade |
| `held_item` | O item segurado |
| `move1`, `move2`, `move3`, `move4` | Os golpes |
| `friendship`, `friendship_percentage` | A amizade, de 0 a 255 e em `%` |
| `originaltrainer_name`, `originaltrainer_uuid` | O primeiro treinador |

## Raro e especial

Se é shiny, lendário e coisas assim. Exemplo: `%pixelmon_party_slot_1_shiny%`{copy}.

| Fim | O que mostra |
|---|---|
| `shiny`, `is_legendary`, `is_ultrabeast` | `true` ou `false` |
| `shiny_special`, `is_legendary_special`, `is_ultrabeast_special` | Um texto colorido como `(Shiny)`, ou nada |
| `can_gmax` | `true` se pode usar Gigantamax |
| `dynamax_level` | O nível de Dynamax |
| `palette`, `palette_unlocalized` | A paleta, traduzida e no nome do mod |
| `texture` | O caminho da textura da paleta |
| `hidden_power` | O tipo do Hidden Power |
| `clones` | Quantas vezes um Mew foi clonado |
| `enchantments` | Quantos itens Azelf, Mesprit ou Uxie encantaram |
| `sprite` | Os dados do item da foto, para menus que o usam |

## Ovos

Exemplo: `%pixelmon_party_slot_1_is_egg%`{copy}.

| Fim | O que mostra |
|---|---|
| `is_egg`, `is_non_egg` | `true` ou `false` |
| `egg_steps` | Os passos, como em `120/5120`. Nada se não é um ovo |
| `egg_groups` | Os grupos de ovo. Nada se não é um ovo |
| `unbreedable` | `Breedable` ou `Unbreedable`, com cor |

## IVs e EVs

Os pontos escondidos de um Pokémon. Exemplo: `%pixelmon_party_slot_1_iv_percentage%`{copy}. Para EVs, troque `iv` por `ev`.

| Fim | O que mostra |
|---|---|
| `iv_percentage` | O quanto está perto do máximo, com o sinal `%` |
| `iv_total`, `iv_total_max` | A soma, e o máximo |
| `iv_hp`, `iv_speed` | HP e velocidade |
| `iv_attack`, `iv_defense` | Ataque e defesa |
| `iv_special_attack`, `iv_special_defense` | Ataque especial e defesa especial |

Um IV treinado com bottle cap vem em azul claro.

## Filtros

Conte os Pokémon do time que são como você quer. Este conta os shinies que não são ovos:

```
%pixelmon_party_contains_spec_[shiny=true|egg=false]%
```

Entre os colchetes vão um ou mais de `shiny`, `egg`, `mega`, `legendary` e `ultrabeast`, com `=true` ou `=false`, separados por `|`. Uma palavra sozinha vale como `=true`: `[shiny]` é `[shiny=true]`.

Um filtro que o plugin não consegue ler responde `[filters: ...]`, com o que está errado.

### Uma posição só
Para uma posição só, a resposta é `true` ou `false`:

```
%pixelmon_party_slot_1_spec_contains_[legendary=true]%
```

### Uma flag do Pixelmon
Este diz se o Pokémon tem uma flag do Pixelmon, como `unbreedable`:

```
%pixelmon_party_slot_1_specflag_contains_unbreedable%
```

## Sem cor

Algumas respostas vêm com cor. Para tirar, escreva `uncolorfy_` depois de `pixelmon_`:

```
%pixelmon_uncolorfy_party_slot_1_gender%
```
