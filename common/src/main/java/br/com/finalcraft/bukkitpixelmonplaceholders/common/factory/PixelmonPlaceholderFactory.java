package br.com.finalcraft.bukkitpixelmonplaceholders.common.factory;

import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;
import br.com.finalcraft.evernifecore.playerdata.IPlayerData;

/** The two replacers one Pixelmon compat module builds against its own Pixelmon API. */
public abstract class PixelmonPlaceholderFactory<POKEMON> {

    public abstract RegexReplacer<IPlayerData> getMainReplacer();

    public abstract RegexReplacer<POKEMON> getPokemonReplacer();

}
