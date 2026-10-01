package br.com.finalcraft.bukkitpixelmonplaceholders.common.settings;

import br.com.finalcraft.everyconfig.annotation.Comment;
import br.com.finalcraft.everyconfig.annotation.Key;
import br.com.finalcraft.everyconfig.config.Config;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/** The {@code config.yml} of the plugin, published by {@link #get()} after each load. */
@Getter
@Setter
public class BPPSettings {

    private static BPPSettings INSTANCE = new BPPSettings();

    public static BPPSettings get() {
        return INSTANCE;
    }

    @Key("Settings")
    private Settings settings = new Settings();

    public static void load(Config config) {
        INSTANCE = config.getOrMergeValue("", new BPPSettings());
    }

    @Data
    public static class Settings {

        @Key("PAPIPlaceholderPrefix")
        @Comment("By default the prefix for all placeholders is 'pixelmon'!" +
                "\nBut there are other plugins that use the same prefix, like neovitalism's one!" +
                "\n" +
                "\nHere you can change the prefix of placeholders to something else," +
                "\nlike 'bpppixelmon' or 'pixelmon2'!" +
                "\n" +
                "\nThis configuration can only be changed by restarting the server!")
        private String papiPlaceholderPrefix = "pixelmon";

        @Key("DEFAULT_PLACEHOLDER_WHEN_NO_POKEMON")
        @Comment("When you try to get data from a PokeSlot and that PokeSlot is empty," +
                "\nwhat shold be returned as result?" +
                "\n" +
                "\nThis option is here because some players use DeluxeMenus and it" +
                "\ndoes not behave well with empty placeholders!")
        private String defaultPlaceholderWhenNoPokemon = "";
    }
}
