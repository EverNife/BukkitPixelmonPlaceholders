package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_12_R1.reforged.factory;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.factory.PixelmonPlaceholderFactory;
import br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_12_R1.reforged.parsers.PixelmonParserImpl;
import br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_12_R1.reforged.parsers.PlayerParserImpl;
import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;
import br.com.finalcraft.evernifecore.playerdata.IPlayerData;

/**
 * Factory of the Pixelmon Reforged 1.12.2 module. Both replacers are still empty, so on 1.12.2 the
 * PlaceholderAPI expansion is registered but no Pixelmon key answers.
 */
public class PixelmonPlaceholderFactoryImpl extends PixelmonPlaceholderFactory<Object> {

    public RegexReplacer<IPlayerData> MAIN_REPLACER;
    public RegexReplacer<Object> POKEMON_REPLACER;

    public PixelmonPlaceholderFactoryImpl() {
        this.MAIN_REPLACER = PlayerParserImpl.createMainReplacer();
        this.POKEMON_REPLACER = PixelmonParserImpl.createPokemonReplacer();
    }

    @Override
    public RegexReplacer<IPlayerData> getMainReplacer() {
        return MAIN_REPLACER;
    }

    @Override
    public RegexReplacer<Object> getPokemonReplacer() {
        return POKEMON_REPLACER;
    }

}
