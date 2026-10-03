# Pixelmon Reforged 1.12.2 support

Status: base only. The research below is still to be done, and the implementation steps and acceptance
criteria are to be written from it.

## Where it stands

`minecraft/modules/v1_12_2` is built with the other compat modules (`compatModules` in
`minecraft/build.gradle`: anatawa12 ForgeGradle 2.3 on Gradle 4.10.3, JDK 8) and compiles against
EverNifeCore 3.x and the `:common` jar. It holds two empty replacers,
`minecraft.compat.v1_12_R1.reforged.parsers.PlayerParserImpl` and `PixelmonParserImpl`, and no
`factory.PixelmonPlaceholderFactoryImpl`, so on a 1.12.2 server the loader still logs that no compat
module covers `v1_12_R1` and registers no placeholder.

## Goal

Get the 1.12.2 module as close as possible to what the 1.16.5, 1.20.x and 1.21.1 modules offer, in the
same shape as they are written: the same keys and descriptions wherever Pixelmon Reforged 8.x has the
data, the `party_slot_{slotNumber}_{pokemonPlaceholder}` manipulator, the remappable replacers, and a
`factory.PixelmonPlaceholderFactoryImpl` the loader picks up on `v1_12_R1`.

## To research before writing the plan

- Placeholder plugins and mods that already serve Pixelmon on 1.12.2 (PlaceholderAPI expansions,
  Forge-side placeholder mods): which keys they expose and how they read the Pixelmon data.
- The Pixelmon Reforged 8.x API on 1.12.2 (`Pixelmon-1.12.2-8.4.3-noassets` in `libs/`): party and PC
  storage, Pokemon stats, IVs/EVs, Pokedex, spawning (legendary and boss timers), battles - which of the
  keys of the newer modules it can answer, and which it cannot.
- The Minecraft 1.12.2 members those reads need, and the SRG names the reobfuscated jar must carry.
