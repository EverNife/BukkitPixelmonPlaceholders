---
title: BukkitPixelmonPlaceholders - Solução de problemas
nav: Solução de problemas
summary: Ache o que está acontecendo, e como resolver.
keywords: [erro, não funciona, não carrega, placeholder não troca, ErrorOnPlaceholder, PixelmonExtension, conflito, vazio, perguntas]
related: [installation, placeholders, config]
icon: help
---
## O plugin não carrega

Falta o EverNifeCore, ou ele é a versão 2. Esta versão precisa do [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72).

## Nenhum placeholder funciona, e o console avisa quando o servidor liga

- "Pixelmon is not installed on this server...": instale o Pixelmon Reforged.
- "There is no Pixelmon compat module for this server version...": a [versão do Minecraft](wiki:installation#versoes-do-minecraft) é outra.
- "The Pixelmon compat module for ... failed to start...": o Pixelmon instalado não é o desta versão do Minecraft.

## O placeholder aparece como foi escrito

- Falta o PlaceholderAPI. Coloque-o em `plugins/` e reinicie.
- O nome está errado. Copie do `/bpp list`{copy}.
- Você mudou o [começo dos placeholders](wiki:config#o-comeco-dos-placeholders), e não reiniciou ou não o mudou no menu.

## O placeholder está vazio

Não há Pokémon naquela posição, ou aquele Pokémon não tem o que você pediu. Para mostrar uma palavra numa posição vazia, veja [O texto de uma posição vazia](wiki:config#o-texto-de-uma-posicao-vazia).

## "It seems that you are using Neovitalism's PixelmonExtension..."

Outra expansão usa o mesmo começo, `pixelmon`. Apague a outra de `plugins/PlaceholderAPI/expansions/`, ou mude o [começo](wiki:config#o-comeco-dos-placeholders) desta.

## "[Invalid Party Slot Number] ..."

O número da posição tem de ser de `1` a `6`.

## "[ErrorOnPlaceholder==...]"

O plugin não conseguiu calcular, e o console tem o motivo.

## "[filters: ...]"

O [filtro](wiki:placeholders#filtros) tem uma palavra que não é `shiny`, `egg`, `mega`, `legendary` nem `ultrabeast`, ou um valor que não é `true` nem `false`. O texto depois de `filters:` diz qual.

## As minhas palavras não aparecem no lugar do resultado

- `Enabled` está em `false` no `Remappings.yml`.
- O resultado original se escreve de outro jeito. Olhe no `/bpp list`{copy}: maiúsculas e minúsculas fazem diferença.
- É um [filtro](wiki:placeholders#filtros). O resultado dele não é trocado.
