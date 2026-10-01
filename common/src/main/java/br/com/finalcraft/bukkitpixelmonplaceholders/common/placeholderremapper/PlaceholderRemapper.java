package br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.data.RemapperData;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.settings.BPPSettings;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.everyconfig.config.Config;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public class PlaceholderRemapper {

    public static int REMAP_RELOAD_COUNT = 0;

    private static boolean ENABLED = false;
    private static Map<String, RemapperData> GLOBAL_REMAPPER = new HashMap<>();
    private static Map<String,Map<String, RemapperData>> NORMAL_REMAPS = new HashMap<>();
    private static Map<String,Map<String, RemapperData>> POKEMON_SPECIFIC_REMAPS = new HashMap<>();

    public static void initialize(ECPluginData pluginData, Config config){
        load(config);

        if (pluginData.isDebugEnabled()){
            NORMAL_REMAPS.forEach((key, value) -> {
                pluginData.getLog().debug(() -> "NormalRemaps: " + key + ": " +
                        "\n    " + value.entrySet().stream().map(entry -> entry.getKey() + " -> " + entry.getValue())
                        .reduce((a,b) -> a + "\n    " + b)
                        .orElse("Empty")
                );
            });

            POKEMON_SPECIFIC_REMAPS.forEach((key, value) -> {
                pluginData.getLog().debug(() -> "PokemonSpecificRemaps: " + key + ": " +
                        "\n    " + value.entrySet().stream().map(entry -> entry.getKey() + " -> " + entry.getValue())
                        .reduce((a,b) -> a + "\n    " + b)
                        .orElse("Empty")
                );
            });
        }
    }

    static void load(Config config){
        GLOBAL_REMAPPER.clear();
        NORMAL_REMAPS.clear();
        POKEMON_SPECIFIC_REMAPS.clear();

        //Increasing the ReloadCount will force all RemappableRegexReplacer to reload their remappings on demand
        REMAP_RELOAD_COUNT = REMAP_RELOAD_COUNT == 999
                ? 0 :
                REMAP_RELOAD_COUNT + 1;

        ENABLED = config.getOrSetValueIfAbsent(
                "PlaceholderRemapperSystem.Enabled",
                false,
                "Enable/Disable the Placeholder Remapper System"
        );

        List<RemapperData> GLOBAL_REMAPPER = config.getOrSetValueIfAbsent(
                "GlobalRemapper",
                Arrays.asList(
                        new RemapperData("true", "&aTrue"),
                        new RemapperData("false", "&cFalse")
                ),
                "This is the Global Remapper, it will remap the results of any placeholder" +
                        "\nthat does not have a specific remapper!" +
                        "\nIt's usefull to define global remaps for common results like true/false" +
                        "\n" +
                        "\nThe mapping is Case Sensitive! Make sure to respect upper and lower case!"
        );

        GLOBAL_REMAPPER.forEach(remapperData -> {
            PlaceholderRemapper.GLOBAL_REMAPPER.put(remapperData.key, remapperData);
        });

        //A key is the PAPI token with or without its '%' wrapper, so it carries the configured prefix.
        //Seeds go without the '%': the YAML writer leaves a '%...%' key unquoted, which no YAML reader
        //can parse back.
        String prefix = BPPSettings.get().getSettings().getPapiPlaceholderPrefix();
        String normalPrefix = prefix + "_";
        String pokemonSpecificPrefix = prefix + "_party_slot_X_";

        if (!config.contains("NormalRemaps")){
            config.getOrSetValueIfAbsent("NormalRemaps." + normalPrefix + "party_size_all", Arrays.asList(
                    new RemapperData("1", "One"),
                    new RemapperData("2", "Two"),
                    new RemapperData("3", "Three"),
                    new RemapperData("4", "Four"),
                    new RemapperData("5", "Five"),
                    new RemapperData("6", "Six")
            ));
        }

        config.getKeys("NormalRemaps").forEach(placeholderName -> {
            NORMAL_REMAPS.put(placeholderId(placeholderName, normalPrefix), readRemaps(config, "NormalRemaps." + placeholderName));
        });

        if (!config.contains("PokemonSpecificRemaps")){
            config.getOrSetValueIfAbsent("PokemonSpecificRemaps." + pokemonSpecificPrefix + "is_present", Arrays.asList(
                    new RemapperData("true", "&aIs Present"),
                    new RemapperData("false", "&cIs Empty")
            ));
            config.getOrSetValueIfAbsent("PokemonSpecificRemaps." + pokemonSpecificPrefix + "species", Arrays.asList(
                    new RemapperData("Pikachu", "&aSpecies is Pikachu")
            ));
        }

        config.getKeys("PokemonSpecificRemaps").forEach(placeholderName -> {
            POKEMON_SPECIFIC_REMAPS.put(placeholderId(placeholderName, pokemonSpecificPrefix), readRemaps(config, "PokemonSpecificRemaps." + placeholderName));
        });

        //a file already holding a '%...%' key is never written back, for the same reason: what it
        //lacks stays a default in memory
        boolean holdsPercentKey = Stream.of("GlobalRemapper", "NormalRemaps", "PokemonSpecificRemaps")
                .flatMap(section -> config.getKeys(section, true).stream())
                .anyMatch(key -> key.startsWith("%") || key.contains(".%"));
        if (!holdsPercentKey){
            config.saveIfNewSeededDefaults();
        }
    }

    private static Map<String, RemapperData> readRemaps(Config config, String path){
        Map<String, RemapperData> remapperDataMap = new HashMap<>();
        for (RemapperData remapperData : config.getList(path, RemapperData.class)) {
            remapperDataMap.put(remapperData.key, remapperData);
        }
        return remapperDataMap;
    }

    /**
     * The parser id a remap key targets: {@code %pixelmon_party_size_all%} -> {@code party_size_all} when
     * {@code cutPrefix} is {@code pixelmon_}. A key written with another prefix keeps it and matches nothing.
     */
    static String placeholderId(String configKey, String cutPrefix){
        String id = configKey;
        if (id.startsWith("%")) id = id.substring(1);
        if (id.endsWith("%")) id = id.substring(0, id.length() - 1);
        return id.startsWith(cutPrefix) ? id.substring(cutPrefix.length()) : id;
    }

    /**
     * Get a remapper for a specific replacer
     * if the replacer does not exist, it will return null
     * if the replacer exists but the result does not exist, it will return the initial result
     *
     * @param replacerName,
     *          like party_size_all (from %pixelmon_party_size_all%)
     *          like is_present (from %pixelmon_party_slot_X_is_present%)
     *
     * @return a remapper function
     */
    public static Function<String,String> getRemapper(PlaceholderRemapper.RemapType remapType, String replacerName){
        if (ENABLED == false){
            return null;
        }

        Map<String, RemapperData> resultMap = remapType == RemapType.NORMAL
                ? NORMAL_REMAPS.get(replacerName)
                : POKEMON_SPECIFIC_REMAPS.get(replacerName);

        if (resultMap == null){
            return initialResult -> {
                RemapperData remapperData = GLOBAL_REMAPPER.get(initialResult);
                return remapperData == null
                        ? initialResult
                        : remapperData.remap(initialResult);
            };
        }

        return initialResult -> {
            RemapperData remapperData = resultMap.get(initialResult);

            if (remapperData == null){
                remapperData = GLOBAL_REMAPPER.get(initialResult);
            }

            return remapperData == null
                    ? initialResult
                    : remapperData.remap(initialResult);
        };
    }

    public static enum RemapType {
        NORMAL,
        POKEMON_SPECIFIC,
        ;
    }
}
