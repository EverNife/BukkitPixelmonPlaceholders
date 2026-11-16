package br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholder;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.factory.PixelmonPlaceholderFactory;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.settings.BPPSettings;
import br.com.finalcraft.evernifecore.EverNifeCore;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;
import br.com.finalcraft.evernifecore.playerdata.IPlayerData;
import br.com.finalcraft.evernifecore.playerdata.PlayerData;
import br.com.finalcraft.evernifecore.util.FCColorUtil;

/**
 * The placeholder replacers of the running Pixelmon compat module. Other plugins read
 * {@link #POKEMON_REPLACER} to render a Pokemon (or a {@code PokemonWrapper}) through the same keys.
 *
 * <p>All three fields are null until the plugin enabled with a compat module for this server, and stay
 * null on a server without Pixelmon or without a module for its version.</p>
 */
public class PixelmonPlaceholders {

    public static PixelmonPlaceholderFactory<?> FACTORY;

    public static RegexReplacer<IPlayerData> MAIN_REPLACER;

    public static RegexReplacer<Object> POKEMON_REPLACER; //receives both the Pokemon and the PokemonWrapper

    public static void install(PixelmonPlaceholderFactory<?> factory) {
        FACTORY = factory;
        MAIN_REPLACER = factory.getMainReplacer();
        POKEMON_REPLACER = (RegexReplacer<Object>) factory.getPokemonReplacer();
    }

    public static void registerToPAPI(ECPluginData pluginData){

        MAIN_REPLACER.addManipulator("uncolorfy_{placeholder}", "Any other placeholder of this plugin, without its colors", MAIN_REPLACER, (playerData, pokemonRContext) -> {
            String innerPlaceholder = pokemonRContext.getString("{placeholder}");
            String result = pokemonRContext.quoteAndParse(playerData, innerPlaceholder);
            if (result != null && !result.isEmpty()){
                return FCColorUtil.stripColor(result).trim();
            }
            return result;
        });

        RegexReplacer<PlayerData> PAPI_REPLACER = EverNifeCore.getPlatform().createPlaceholderIntegration(
                pluginData,
                BPPSettings.get().getSettings().getPapiPlaceholderPrefix(),
                PlayerData.class
        );
        PAPI_REPLACER.setDefaultParser((playerData, placeholder) -> {
            // In here, '%pixelmon_custom_placeholder%' turns into '%custom_placeholder%'
            if (playerData == null) {
                //no player, or one the core does not hold in memory (offline): the keys that need no
                //player (next_legendary, dex_total_size...) still answer, the rest give the empty-slot text
                try {
                    return MAIN_REPLACER.apply("%" + placeholder + "%", null);
                } catch (NullPointerException e) {
                    return BPPSettings.get().getSettings().getDefaultPlaceholderWhenNoPokemon();
                }
            }
            return MAIN_REPLACER.apply("%" + placeholder + "%", playerData);
        });
    }

}
