---
title: BukkitPixelmonPlaceholders - Instalação
nav: Instalação
summary: Coloque três plugins num servidor que já roda o Pixelmon Reforged, e reinicie.
keywords: [instalar, baixar, requisitos, pixelmon reforged, evernifecore, placeholderapi, arclight, mohist, 1.16.5, 1.20.2, 1.21.1, dependência]
related: [placeholders, commands, troubleshooting]
---
## Instalar

1. Tenha um servidor que roda mods e plugins juntos, como Arclight ou Mohist, com o **Pixelmon Reforged**.
2. Coloque o [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/) em `plugins/`.
3. Coloque o [EverNifeCore 2.0.4.4](https://github.com/EverNife/EverNifeCore/releases/tag/v2.0.4.4) em `plugins/`.
4. Coloque o `BukkitPixelmonPlaceholders-1.3.1.jar` em `plugins/`.
5. Reinicie o servidor.

Você não precisa baixar uma expansão do PlaceholderAPI: o plugin cria os placeholders sozinho.

> [!WARNING]
> O EverNifeCore 3 não funciona com esta versão. Use um que comece com 2.0.4.

## Versões do Minecraft

O mesmo jar funciona nestas:

| Minecraft | Funciona |
|---|---|
| 1.16.5 | Sim |
| 1.20.x | Sim. É feito para o Pixelmon da 1.20.2 |
| 1.21.1 | Sim |
| 1.12.2 | Não |

## Os arquivos que ele cria

Eles ficam em `plugins/BukkitPixelmonPlaceholders/`.

| Arquivo | O que é |
|---|---|
| `config.yml` | As [opções](wiki:config) |
| `Remappings.yml` | [As suas palavras](wiki:config#mudar-o-texto-de-um-resultado) no lugar dos resultados |
