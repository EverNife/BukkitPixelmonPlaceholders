---
title: BukkitPixelmonPlaceholders - Comandos e permissões
nav: Comandos e permissões
summary: Os dois comandos, a permissão de cada um e um exemplo para copiar.
keywords: [lista de comandos, nó de permissão, /bpp, /bpp list, /bpp test, /bpp reload, bukkitpixelmonplaceholders.command]
related: [placeholders, config]
icon: terminal
---
O comando é `/bukkitpixelmonplaceholders`, e `/bpp` é o atalho dele.

| Comando | O que faz | Permissão |
|---|---|---|
| [/bpp list](#bpp-list) | Mostra os placeholders com os seus valores | `bukkitpixelmonplaceholders.command.test`{copy} |
| [/bpp reload](#bpp-reload) | Lê os arquivos de novo | `bukkitpixelmonplaceholders.command.reload`{copy} |

## /bpp list

Mostra os placeholders e, ao lado de cada um, o valor para você. Atalho: `/bpp test`.

```
/bpp list 2
```

**Uso:** `/bpp list [page]`

![A lista de placeholders com os valores do jogador](images/bpp-test-command.png)

Passe o mouse em cima de uma linha para ler o que é. Clique para escrever o placeholder na sua caixa de chat, e copie dali. Os de um Pokémon usam a posição 1: troque o número para os outros.

Só jogadores usam este comando. Os [filtros](wiki:placeholders#filtros) e os outros placeholders que pedem uma palavra sua vêm no fim, com `(template)` no lugar do valor.

## /bpp reload

Lê o `config.yml` e o `Remappings.yml` de novo, sem reiniciar.

```
/bpp reload
```

A única opção que pede um reinício é o [começo dos placeholders](wiki:config#o-comeco-dos-placeholders).
