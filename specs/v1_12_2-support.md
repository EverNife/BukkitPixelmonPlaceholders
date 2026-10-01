# Pixelmon Reforged 1.12.2 support

## Why

`minecraft/modules/v1_12_2` has existed since the first releases, and the README announces 1.12.2, but
the module was never implemented: its two classes (`ReforgedPixelmonParser_1_12_2`,
`ReforgedPlayerParser_1_12_2`) return empty replacers, live in a package the loader never looks at
(`...pixelmon.v1_12_R1.reforged`), and still compile against EverNifeCore 2.x. On a 1.12.2 server the
plugin enables, logs that there is no compat module for `v1_12_R1`, and registers no placeholder.

The module is kept as it is so this work can start from it. It is not part of the build
(`minecraft/build.gradle`, `compatModules`).

## What to build

1. Port the module to the 3.x layout of its siblings (`v1_16_5` is the closest shape):
   - its own wrapper and ForgeGradle stay (anatawa12 ForgeGradle 2.3 on Gradle 4.10.3, JDK 8);
   - `compileOnly 'br.com.finalcraft:evernifecore-minecraft:3.0.1'` from `mavenLocal()`, and
     `compileOnly name: 'common'` (the `:common` jar `buildAndMoveJars` drops in `libs/`);
   - the classes move to `br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_12_R1.reforged`,
     with a `factory.PixelmonPlaceholderFactoryImpl extends PixelmonPlaceholderFactory<Pokemon>`;
   - the jar is named `v1_12_2-COMPAT.jar`.
2. Implement the player replacer and the Pokemon replacer against Pixelmon Reforged 8.4.x
   (`Pixelmon-1.12.2-8.4.3-noassets` in `libs/`), with the same keys and descriptions as the 1.16.5
   module wherever the 8.x API offers the data. A key the 8.x API cannot answer is left out and listed in
   the module's javadoc.
3. Wire the `party_slot_{slotNumber}_{pokemonPlaceholder}` manipulator in the factory, as the other
   modules do, with the same empty-slot answer (`Settings.DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON`).
4. Add `'modules/v1_12_2': jdk8` to `compatModules` in `minecraft/build.gradle`. The loader needs no
   change: on 1.12.2 `MCVersion.getCurrent().name()` is `v1_12_R1`.
5. Prove the reobfuscation the same way as the other Forge modules: `javap -v` over the classes of
   `v1_12_2-COMPAT.jar` must show only SRG names (`func_*`, `field_*`) for `net/minecraft` members.

## Acceptance criteria

- [ ] `gradlew build --rerun-tasks` (JDK 25) prints `BUILD SUCCESSFUL` with the module in `compatModules`,
      and the shaded jar contains
      `br/com/finalcraft/bukkitpixelmonplaceholders/minecraft/compat/v1_12_R1/reforged/factory/PixelmonPlaceholderFactoryImpl.class`.
- [ ] `javap -v` over `v1_12_2-COMPAT.jar`: every `net/minecraft` Methodref/Fieldref is an SRG name.
- [ ] On a 1.12.2 hybrid server with Pixelmon Reforged 8.4.x, the console shows no
      "There is no Pixelmon compat module" warning, and `/bpp list` lists the keys with live values.
- [ ] `%pixelmon_party_size_all%` and `%pixelmon_party_slot_1_species%` answer in a scoreboard for an
      online player.
- [ ] The README's version list matches what the modules cover.
