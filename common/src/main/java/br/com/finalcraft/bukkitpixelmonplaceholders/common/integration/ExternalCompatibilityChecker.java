package br.com.finalcraft.bukkitpixelmonplaceholders.common.integration;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.settings.BPPSettings;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.everylibs.reflection.FCReflectionUtil;

public class ExternalCompatibilityChecker {

    /** Warns once when Neovitalism's PixelmonExtension competes for the default 'pixelmon' prefix. */
    public static void checkForOtherPlugins(ECPluginData pluginData) {
        if (!BPPSettings.get().getSettings().getPapiPlaceholderPrefix().equals("pixelmon")) {
            return;
        }
        if (FCReflectionUtil.getClasses().isClassLoaded("me.neovitalism.pixelmonextension.PixelmonExtension")) {
            pluginData.getLog().severe("It seems that you are using Neovitalism's PixelmonExtension at 'plugins/PlaceholderAPI/expansions/'! " +
                    "I suggest you change default's BukkitPixelmonPlaceholder's prefix from 'pixelmon' to 'bpppixelmon' pr something else at 'plugins/BukkitPixelmonPlaceholders/config.yml' to prevent incompatibility!!");
        }
    }

}
