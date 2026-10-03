package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_12_R1.reforged.parsers;

import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;
import br.com.finalcraft.evernifecore.playerdata.IPlayerData;

/**
 * Player replacer for Pixelmon Reforged 1.12.2. It registers no key yet, and the module ships no
 * factory, so the plugin still reports this version as unsupported.
 */
public class PlayerParserImpl {

    public static RegexReplacer<IPlayerData> createMainReplacer(){
        return new RegexReplacer<>();
    }

}
