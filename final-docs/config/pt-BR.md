---
title: BukkitPixelmonPlaceholders - Opções
nav: Opções
summary: Mude o texto de uma posição vazia, de true e false, e de qualquer outro resultado.
keywords: [config.yml, Remappings.yml, opções, configuração, prefixo, PAPIPlaceholderPrefix, DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON, posição vazia, deluxemenus, traduzir, true, false, remap]
related: [placeholders, commands, troubleshooting]
icon: gear
---
Os arquivos ficam em `plugins/BukkitPixelmonPlaceholders/`. Depois de mudar, rode `/bpp reload`{copy}.

## O texto de uma posição vazia

Escolha o que um placeholder mostra quando não há Pokémon naquela posição. No `config.yml`:

```yaml
Settings:
  DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON: 'Nenhum'
```

O padrão é um texto vazio, `''`. Use uma palavra se o seu plugin de menu, como o DeluxeMenus, não se dá bem com um vazio.

Um jogador que não está online também recebe esse texto. Só o [próximo lendário](wiki:placeholders#proximo-lendario), o próximo Mega Boss e o `dex_total_size` continuam respondendo.

## Mudar o texto de um resultado

Escreva as suas palavras no lugar do que os placeholders respondem. No `Remappings.yml`:

```yaml
PlaceholderRemapperSystem:
  Enabled: true
GlobalRemapper:
  'true':
    value: '&aSim'
  'false':
    value: '&cNão'
```

`Enabled` começa em `false`: nada muda até você ligar. `GlobalRemapper` vale para todo placeholder.

Cada bloco tem o resultado original e, em `value`, o texto no lugar dele, com códigos de cor. Maiúsculas e minúsculas fazem diferença no resultado original.

## Mudar o texto de um placeholder só

Use os outros dois blocos do `Remappings.yml`. Eles vencem o `GlobalRemapper`.

```yaml
NormalRemaps:
  '%pixelmon_party_size_all%':
    '6':
      value: '&aTime cheio'
PokemonSpecificRemaps:
  '%pixelmon_party_slot_X_is_present%':
    'true':
      value: '&aOcupada'
    'false':
      value: '&cVazia'
```

`NormalRemaps` é para os placeholders do jogador. `PokemonSpecificRemaps` é para os de uma posição: escreva `X` no lugar do número, e vale para as seis.

Mudou o [começo dos placeholders](#o-comeco-dos-placeholders)? Escreva o seu começo aqui também, como em `%bpppixelmon_wins%`.

## O começo dos placeholders

Mude a palavra `pixelmon` se outra expansão já a usa. No `config.yml`:

```yaml
Settings:
  PAPIPlaceholderPrefix: bpppixelmon
```

O padrão é `pixelmon`. Com o exemplo, `%pixelmon_wins%` vira `%bpppixelmon_wins%`. Esta opção precisa de um **reinício**.

## Mensagens de debug

Veja no console como cada Pokémon foi comparado com um [filtro](wiki:placeholders#filtros). No `config.yml`:

```yaml
DebugMode:
  enabled: true
  DebugModules:
    POKEMON_FILTER: true
```

`enabled` começa em `false`. Desligue depois do teste.
