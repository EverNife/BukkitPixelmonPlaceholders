package br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.data.RemapperData;
import br.com.finalcraft.everyconfig.annotation.Comment;
import br.com.finalcraft.everyconfig.annotation.Key;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The {@code Remappings.yml} of the plugin. The two per-placeholder maps are seeded only into a file that lacks
 * the block, keyed by the PAPI token, so their default carries the configured prefix.
 */
@Getter
@Setter
public class RemappingsSettings {

    @Key("PlaceholderRemapperSystem")
    private RemapperSystem placeholderRemapperSystem = new RemapperSystem();

    @Key("GlobalRemapper")
    @Comment("This is the Global Remapper, it will remap the results of any placeholder" +
            "\nthat does not have a specific remapper!" +
            "\nIt's useful to define global remaps for common results like true/false" +
            "\n" +
            "\nThe mapping is Case Sensitive! Make sure to respect upper and lower case!")
    private List<RemapperData> globalRemapper = new ArrayList<>(Arrays.asList(
            new RemapperData("true", "&aTrue"),
            new RemapperData("false", "&cFalse")
    ));

    @Key("NormalRemaps")
    private Map<String, List<RemapperData>> normalRemaps = new LinkedHashMap<>();

    @Key("PokemonSpecificRemaps")
    private Map<String, List<RemapperData>> pokemonSpecificRemaps = new LinkedHashMap<>();

    public RemappingsSettings() {

    }

    public RemappingsSettings(String papiPrefix) {
        normalRemaps.put("%" + papiPrefix + "_party_size_all%", new ArrayList<>(Arrays.asList(
                new RemapperData("1", "One"),
                new RemapperData("2", "Two"),
                new RemapperData("3", "Three"),
                new RemapperData("4", "Four"),
                new RemapperData("5", "Five"),
                new RemapperData("6", "Six")
        )));
        String pokemonSpecificPrefix = "%" + papiPrefix + "_party_slot_X_";
        pokemonSpecificRemaps.put(pokemonSpecificPrefix + "is_present%", new ArrayList<>(Arrays.asList(
                new RemapperData("true", "&aIs Present"),
                new RemapperData("false", "&cIs Empty")
        )));
        pokemonSpecificRemaps.put(pokemonSpecificPrefix + "species%", new ArrayList<>(Arrays.asList(
                new RemapperData("Pikachu", "&aSpecies is Pikachu")
        )));
    }

    @Data
    public static class RemapperSystem {

        @Key("Enabled")
        @Comment("Enable/Disable the Placeholder Remapper System")
        private boolean enabled = false;
    }
}
