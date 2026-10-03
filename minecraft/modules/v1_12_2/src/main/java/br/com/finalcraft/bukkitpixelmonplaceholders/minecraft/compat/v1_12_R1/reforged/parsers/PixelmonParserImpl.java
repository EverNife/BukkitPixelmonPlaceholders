package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat.v1_12_R1.reforged.parsers;

import br.com.finalcraft.evernifecore.placeholder.replacer.RegexReplacer;

/**
 * Pokemon replacer for Pixelmon Reforged 1.12.2. It registers no key yet, and the module ships no
 * factory, so the plugin still reports this version as unsupported.
 */
public class PixelmonParserImpl {

    public static RegexReplacer<Object> createPokemonReplacer(){
        return new RegexReplacer<>();
    }

}
