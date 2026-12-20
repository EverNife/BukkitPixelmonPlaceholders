---
title: BukkitPixelmonPlaceholders - Instalação
nav: Instalação
summary: Coloque três plugins num servidor que já roda o Pixelmon Reforged, e reinicie.
keywords: [instalar, baixar, requisitos, pixelmon reforged, evernifecore, placeholderapi, arclight, mohist, 1.16.5, 1.20.2, 1.21.1, dependência, atualizar, 1.3.1, versão do minecraft]
related: [placeholders, commands, troubleshooting]
icon: download
---
## Instalar

1. Tenha um servidor que roda mods e plugins juntos, como Arclight ou Mohist, com o **Pixelmon Reforged**.
2. Coloque o [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/) em `plugins/`.
3. Coloque o [EverNifeCore 3](https://github.com/EverNife/EverNifeCore/releases/tag/v3.0.1-alpha.72) em `plugins/`.
4. Coloque o `BukkitPixelmonPlaceholders-2.0.1.jar` em `plugins/`.
5. Reinicie o servidor.

Você não precisa baixar uma expansão do PlaceholderAPI: o plugin cria os placeholders sozinho.

> [!WARNING]
> O EverNifeCore 2 não funciona com esta versão. Use um que comece com 3.

## Versões do Minecraft

O mesmo jar roda no Minecraft 1.16.5, 1.20.x e 1.21.1. Na 1.20.x ele usa o Pixelmon da 1.20.2.

Em outra versão, ou sem o Pixelmon, o plugin liga mas não cria nenhum placeholder. O console diz o porquê.

## Os arquivos que ele cria

Eles ficam em `plugins/BukkitPixelmonPlaceholders/`.

| Arquivo | O que é |
|---|---|
| `config.yml` | As [opções](wiki:config) |
| `Remappings.yml` | [As suas palavras](wiki:config#mudar-o-texto-de-um-resultado) no lugar dos resultados |

## Atualizar da 1.3.1

A versão 2 precisa do EverNifeCore 3, então todos os plugins que usam o EverNifeCore mudam juntos.

1. Pare o servidor e faça um backup da pasta `plugins/`.
2. Apague o `BukkitPixelmonPlaceholders-1.3.1.jar` e o jar do EverNifeCore 2 de `plugins/`.
3. Coloque os dois jars novos em `plugins/` e ligue o servidor.

### O que mudou na versão 2
O seu `config.yml` e o seu `Remappings.yml` ficam. Depois de atualizar:

- No `Remappings.yml`, troque o nome `GlobaRemapper` por `GlobalRemapper`. O nome antigo não é mais lido.
- Mudou o [começo dos placeholders](wiki:config#o-comeco-dos-placeholders)? No `Remappings.yml`, escreva o seu começo no lugar de `%pixelmon_`.
