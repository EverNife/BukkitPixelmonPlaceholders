package br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.data.RemapperData;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.settings.BPPSettings;
import br.com.finalcraft.evernifecore.config.ConfigFactory;
import br.com.finalcraft.evernifecore.testing.junit.ECoreTest;
import br.com.finalcraft.everyconfig.config.Config;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The files a server already has bind as they are, and what the plugin seeds reads back the same way. */
@ECoreTest
class RemappingsBindTest {

    //Remappings.yml as an installed 1.3.x wrote it (the defaults, with the system switched on)
    private static final String INSTALLED_REMAPPINGS = String.join("\n",
            "PlaceholderRemapperSystem:",
            "  Enabled: true",
            "GlobaRemapper:",
            "  'true':",
            "    value: \"&aTrue\"",
            "  'false':",
            "    value: \"&cFalse\"",
            "NormalRemaps:",
            "  '%pixelmon_party_size_all%':",
            "    '1':",
            "      value: \"One\"",
            "    '2':",
            "      value: \"Two\"",
            "    '3':",
            "      value: \"Three\"",
            "    '4':",
            "      value: \"Four\"",
            "    '5':",
            "      value: \"Five\"",
            "    '6':",
            "      value: \"Six\"",
            "PokemonSpecificRemaps:",
            "  '%pixelmon_party_slot_X_is_present%':",
            "    'true':",
            "      value: \"&aIs Present\"",
            "    'false':",
            "      value: \"&cIs Empty\"",
            "  '%pixelmon_party_slot_X_species%':",
            "    'Pikachu':",
            "      value: \"&aSpecies is Pikachu\"",
            "");

    private static final String INSTALLED_CONFIG = String.join("\n",
            "Settings:",
            "  PAPIPlaceholderPrefix: bpppixelmon",
            "  DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON: 'None'",
            "DebugMode:",
            "  enabled: true",
            "");

    @TempDir
    Path tempDir;

    private Config open(String name, String content) throws Exception {
        Path file = tempDir.resolve(name);
        Files.write(file, content.getBytes(StandardCharsets.UTF_8));
        return ConfigFactory.open(file);
    }

    @Test
    void anInstalledRemapListBindsEveryEntryWithItsKey() throws Exception {
        Config config = open("Remappings.yml", INSTALLED_REMAPPINGS);

        List<RemapperData> normal = config.getList("NormalRemaps.%pixelmon_party_size_all%", RemapperData.class);

        assertEquals(Arrays.asList("1", "2", "3", "4", "5", "6"),
                normal.stream().map(data -> data.key).collect(Collectors.toList()));
        assertEquals("Six", normal.get(5).remap("6"));

        List<RemapperData> global = config.getList("GlobaRemapper", RemapperData.class);
        assertEquals("§aTrue", global.get(0).remap("true"), "the value is colorized once it loads");
    }

    @Test
    void aFreshFileIsSeededSavedAndReadBackByTheRemapper() throws Exception {
        BPPSettings.load(open("config.yml", ""));
        PlaceholderRemapper.load(open("Remappings.yml", ""));

        String written = new String(Files.readAllBytes(tempDir.resolve("Remappings.yml")), StandardCharsets.UTF_8);
        assertFalse(written.contains("- "), "a keyed map, not a YAML sequence:\n" + written);
        assertFalse(written.contains("valueParsed"), "the derived value never reaches the file:\n" + written);

        Config reopened = ConfigFactory.open(tempDir.resolve("Remappings.yml"));
        assertEquals(Arrays.asList("%pixelmon_party_size_all%"), new ArrayList<>(reopened.getKeys("NormalRemaps")),
                "the seeded file parses back:\n" + written);
        assertEquals(2, reopened.getKeys("GlobalRemapper").size(), "the global block is seeded:\n" + written);
        reopened.setValue("PlaceholderRemapperSystem.Enabled", true);
        PlaceholderRemapper.load(reopened);

        assertEquals("Six", PlaceholderRemapper.getRemapper(PlaceholderRemapper.RemapType.NORMAL, "party_size_all").apply("6"));
        assertEquals("§aIs Present", PlaceholderRemapper.getRemapper(PlaceholderRemapper.RemapType.POKEMON_SPECIFIC, "is_present").apply("true"));
        assertEquals("§cFalse", PlaceholderRemapper.getRemapper(PlaceholderRemapper.RemapType.NORMAL, "wins").apply("false"),
                "a placeholder without its own remaps falls to the global one");
    }

    @Test
    void anInstalledFileIsCompletedAndItsPercentKeysSurviveTheRoundTrip() throws Exception {
        BPPSettings.load(open("config.yml", ""));
        //without the PlaceholderRemapperSystem block, so the load has something to seed and write back
        Config config = open("Remappings.yml", INSTALLED_REMAPPINGS.replace("PlaceholderRemapperSystem:\n  Enabled: true\n", ""));
        config.setValue("NormalRemaps.%pixelmon_party_size_all%.6.value", "Full party");

        PlaceholderRemapper.load(config);

        String written = new String(Files.readAllBytes(tempDir.resolve("Remappings.yml")), StandardCharsets.UTF_8);
        assertTrue(written.contains("PlaceholderRemapperSystem:"), "the missing switch is seeded into the file:\n" + written);

        Config reopened = ConfigFactory.open(tempDir.resolve("Remappings.yml"));
        assertEquals(Arrays.asList("%pixelmon_party_slot_X_is_present%", "%pixelmon_party_slot_X_species%"),
                new ArrayList<>(reopened.getKeys("PokemonSpecificRemaps")), "the rewritten file parses back:\n" + written);
        reopened.setValue("PlaceholderRemapperSystem.Enabled", true);
        PlaceholderRemapper.load(reopened);

        assertEquals("Full party", PlaceholderRemapper.getRemapper(PlaceholderRemapper.RemapType.NORMAL, "party_size_all").apply("6"),
                "the edit made before the write is still there after reopening");
        assertEquals("§aSpecies is Pikachu", PlaceholderRemapper.getRemapper(PlaceholderRemapper.RemapType.POKEMON_SPECIFIC, "species").apply("Pikachu"));
    }

    @Test
    void anEditedCommentIsWrittenBackFromTheCodeAndAnUntouchedFileIsLeftAlone() throws Exception {
        BPPSettings.load(open("config.yml", ""));
        PlaceholderRemapper.load(open("Remappings.yml", ""));
        Path file = tempDir.resolve("Remappings.yml");
        String seeded = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);

        Files.setLastModifiedTime(file, FileTime.fromMillis(0));
        PlaceholderRemapper.load(ConfigFactory.open(file));
        assertEquals(0, Files.getLastModifiedTime(file).toMillis(), "a complete file with the code's comments is not rewritten");

        Files.write(file, seeded.replace("Enable/Disable the Placeholder Remapper System", "my own note")
                .getBytes(StandardCharsets.UTF_8));
        PlaceholderRemapper.load(ConfigFactory.open(file));

        String written = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
        assertFalse(written.contains("my own note"), written);
        assertEquals("Enable/Disable the Placeholder Remapper System",
                ConfigFactory.open(file).getComment("PlaceholderRemapperSystem.Enabled"));
    }

    @Test
    void anInstalledFileRemapsByTheConfiguredPrefix() throws Exception {
        BPPSettings.load(open("config.yml", ""));
        PlaceholderRemapper.load(open("Remappings.yml", INSTALLED_REMAPPINGS));

        assertEquals("One", PlaceholderRemapper.getRemapper(PlaceholderRemapper.RemapType.NORMAL, "party_size_all").apply("1"));
        assertEquals("§aSpecies is Pikachu", PlaceholderRemapper.getRemapper(PlaceholderRemapper.RemapType.POKEMON_SPECIFIC, "species").apply("Pikachu"));
    }

    @Test
    void aRemapKeyIsCutByTheConfiguredPrefix() {
        assertEquals("party_size_all", PlaceholderRemapper.placeholderId("%pixelmon_party_size_all%", "pixelmon_"));
        assertEquals("party_size_all", PlaceholderRemapper.placeholderId("%bpppixelmon_party_size_all%", "bpppixelmon_"));
        assertEquals("is_present", PlaceholderRemapper.placeholderId("%bpppixelmon_party_slot_X_is_present%", "bpppixelmon_party_slot_X_"));
        assertEquals("pixelmon_party_size_all", PlaceholderRemapper.placeholderId("%pixelmon_party_size_all%", "bpppixelmon_"),
                "a key written for another prefix keeps it, so it matches no parser");
    }

    @Test
    void anInstalledConfigKeepsItsSettingsKeys() throws Exception {
        Config config = open("config.yml", INSTALLED_CONFIG);

        BPPSettings.load(config);
        config.saveIfNewSeededDefaults();

        assertEquals("bpppixelmon", BPPSettings.get().getSettings().getPapiPlaceholderPrefix());
        assertEquals("None", BPPSettings.get().getSettings().getDefaultPlaceholderWhenNoPokemon());

        Config reread = ConfigFactory.open(tempDir.resolve("config.yml"));
        assertEquals(
                Arrays.asList("DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON", "PAPIPlaceholderPrefix"),
                reread.getKeys("Settings").stream().sorted().collect(Collectors.toList())
        );
        assertEquals(Boolean.TRUE, reread.getValue("DebugMode.enabled", Boolean.class), "blocks the bean does not model stay untouched");
    }
}
