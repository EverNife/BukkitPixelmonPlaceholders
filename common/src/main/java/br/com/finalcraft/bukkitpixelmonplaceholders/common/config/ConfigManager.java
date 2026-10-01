package br.com.finalcraft.bukkitpixelmonplaceholders.common.config;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholderremapper.PlaceholderRemapper;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.settings.BPPSettings;
import br.com.finalcraft.evernifecore.config.ConfigFactory;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.everyconfig.config.Config;

public class ConfigManager {

    private static ECPluginData pluginData;
    private static Config mainConfig;
    private static Config remapperConfig;

    public static Config getMainConfig(){
        return mainConfig;
    }

    public static Config getRemapperConfig(){
        return remapperConfig;
    }

    public static void initialize(ECPluginData plugin){
        pluginData = plugin;
        mainConfig = ConfigFactory.open(plugin, "config.yml");
        remapperConfig = ConfigFactory.open(plugin, "Remappings.yml");
        loadState();
    }

    /**
     * Re-reads config.yml and Remappings.yml from disk by opening them again, so a file that no longer
     * parses is backed up and restarted from the defaults instead of being overwritten with the old values.
     */
    public static void reload(){
        initialize(pluginData);
    }

    private static void loadState(){
        BPPSettings.load(mainConfig);
        mainConfig.saveIfNewSeededDefaults();

        PlaceholderRemapper.initialize(pluginData, remapperConfig);
    }

}
