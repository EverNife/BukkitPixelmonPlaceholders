# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and the project follows
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Changed

- **A bare filter word counts as `true`**: `party_contains_spec_[shiny]` is `party_contains_spec_[shiny=true]` (also
  `spec_contains_[...]`); a bare word that is not one of `egg`, `shiny`, `mega`, `ultrabeast`, `legendary` is refused
  with the core's message. Compiles against the current EverNifeCore 3.0.1.
- **`/bpp list` also lists the manipulator placeholders** (`party_slot_<n>_...`, `uncolorfy_...`, the filter ones)
  with a description; a template that needs an argument shows `(template)` as its result.

### Fixed

- **`egg_steps` counts the cycles already walked**: it read `<steps in this cycle>/<total from the cycles left>`; it now
  reads the steps since the egg was laid over the species' total, on every Pixelmon version.

## [2.0.1] - 2026-10-01

Rebuilt on EverNifeCore 3.x: the placeholder registry, the remapper, the settings and the commands live
in a platform-neutral `common` module, and the Bukkit plugin only picks the Pixelmon compat module for
the server version and publishes the placeholders.

### Changed

- **Requires EverNifeCore 3.x.**
- **`PixelmonPlaceholders` moved to `br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholder`**, and
  its fields are null until the plugin enabled with a compat module. Plugins that read `POKEMON_REPLACER`
  change the import and compile against `br.com.finalcraft:bukkitpixelmonplaceholders-common:2.0.1`.
- **A placeholder asked for a player who is not online** answers only the keys that need no player
  (legendary and mega boss timers, `dex_total_size`); every other key answers
  `Settings.DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON`.
- **`GlobaRemapper` in `Remappings.yml` is spelled `GlobalRemapper`.** The old block is no longer read:
  rename it in an existing file to keep custom global remaps.
- **Applying `Settings.PAPIPlaceholderPrefix`, or re-enabling the plugin at runtime, requires a server
  restart**: the PlaceholderAPI expansion cannot be unregistered. `/bpp reload` re-reads `config.yml` and
  `Remappings.yml`.
- **Commands, page bar and command messages follow the EverNifeCore 3.x engine**: an unknown subcommand lists the
  available ones, `/bpp list` from the console and the page bar use the core's messages, and the
  `/bpp reload` notice reaches any sender.
- **The 1.12.2 compat module is built against EverNifeCore 3.x and loads on a 1.12.2 server**, with
  empty replacers: the plugin enables, registers its PlaceholderAPI expansion and logs no compat-module
  warning, but no Pixelmon key answers yet and `/bpp list` shows an empty page.
- **`Remappings.yml` is bound as a settings bean** like `config.yml`: the same keys, rewritten on every enable
  and reload with the plugin's comments.
- **The 1.16.5 and 1.21.1 compat modules are built against Pixelmon 9.1.13 and 9.4.1**, the latest for
  each version.

### Fixed

- **The plugin no longer fails to enable on a server without Pixelmon** or without a compat module for its
  version: it logs one warning and stays up without placeholders.
- **Remap keys follow the configured `Settings.PAPIPlaceholderPrefix`**; with any prefix other than
  `pixelmon` no remap ever matched. A new `Remappings.yml` is seeded with that prefix
  (`'%<prefix>_party_size_all%'`).
- **The PixelmonExtension prefix warning is printed once**, not six times.
- **On 1.21.1, `%pixelmon_dex_percentage%` can reach 100%**: it and `dex_total_size`, `dex_count_caught` and
  `dex_count_seen` count only the species the national Pokedex lists, leaving out MissingNo and every species
  tagged `undexable`. The dex list is rebuilt at most once a minute and each player's counts at most every
  10 seconds. The 1.16.5 and 1.20.x modules already counted that way.
- **The filter placeholders refuse a filter they cannot read** (`party_contains_spec_[...]`,
  `party_slot_X_spec_contains_[...]`): a key other than `egg`, `shiny`, `mega`, `ultrabeast`, `legendary`, a value other
  than `true`/`false` (`shiny=yes` used to count as `false`) or a value without a key answers
  `[filters: <what is wrong>]` where the value would be, instead of being ignored or failing with
  `[ErrorOnPlaceholder==...]` and a stack trace. Values can be quoted, and an empty `[]` filters nothing.
- **Two placeholder descriptions in `/bpp list` are spelled right**: `Average Level of the Party` and
  `Pokemon's National Index`.

### Removed

- **The unused `IPartyStorage` and `IStorageProxy` interfaces.**
