package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_16_R3.reforged.util;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.logging.BPPDebugModule;
import br.com.finalcraft.evernifecore.placeholder.manipulation.PlaceholderArgs;
import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;

public class FilterUtil {

    private static final String[] KEYS = {"egg", "shiny", "mega", "ultrabeast", "legendary"};

    /**
     * How many of {@code pokemons} match every filter of the block ({@code [shiny=true|legendary=false]}); a key the
     * block leaves out does not filter.
     *
     * @throws PlaceholderArgs.InvalidArgumentException for a key outside the five, a value without a key, or a value
     *                                                  other than {@code true}/{@code false}
     */
    public static int totalWithFilters(PlaceholderArgs filters, Pokemon[] pokemons){
        filters.allowOnly(KEYS);
        if (!filters.getPositional().isEmpty()) {
            throw new PlaceholderArgs.InvalidArgumentException(filters.getBlock(), "expected key=value, got '"
                    + String.join(",", filters.getPositional()) + "', accepted: " + String.join(", ", KEYS));
        }

        Boolean egg = flag(filters, "egg");
        Boolean shiny = flag(filters, "shiny");
        Boolean mega = flag(filters, "mega");
        Boolean ultrabeast = flag(filters, "ultrabeast");
        Boolean legendary = flag(filters, "legendary");

        int count = 0;

        for (Pokemon pokemon : pokemons) {
            if (pokemon == null) continue;
            BPPDebugModule.POKEMON_FILTER.debug(() -> String.format("Checking Pokemon '%s' against filters: Egg=%s | Shiny=%s | Mega=%s | Ultrabeast=%s | Legendary=%s",
                    pokemon.getSpecies().getName(),
                    egg + " == isEgg " + pokemon.isEgg(),
                    shiny + " == isShiny " + pokemon.isShiny(),
                    mega + " == isMega " + pokemon.isMega(),
                    ultrabeast + " == isUltrabeast " + pokemon.getSpecies().isUltraBeast(),
                    legendary + " == isLegendary " + pokemon.getSpecies().isLegendary(
                    )));
            if (egg != null && pokemon.isEgg() != egg) continue;
            if (shiny != null && pokemon.isShiny() != shiny) continue;
            if (mega != null && pokemon.isMega() != mega) continue;
            if (ultrabeast != null && pokemon.getSpecies().isUltraBeast() != ultrabeast) continue;
            if (legendary != null && pokemon.getSpecies().isLegendary() != legendary) continue;
            count++;
        }

        return count;
    }

    //null = the block does not name the key, so it does not filter
    private static Boolean flag(PlaceholderArgs filters, String key){
        return filters.has(key) ? filters.getBoolean(key, false) : null;
    }

}
