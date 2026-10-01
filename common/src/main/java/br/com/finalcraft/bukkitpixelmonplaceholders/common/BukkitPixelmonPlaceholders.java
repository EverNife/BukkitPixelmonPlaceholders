package br.com.finalcraft.bukkitpixelmonplaceholders.common;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.command.CommandRegisterer;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.config.ConfigManager;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.integration.ExternalCompatibilityChecker;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.logging.BPPDebugModule;
import br.com.finalcraft.evernifecore.ecplugin.ECBootstrap;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.ecplugin.IECPluginBootstrap;

/**
 * BukkitPixelmonPlaceholders: config, commands and the first-tick compatibility check. The platform
 * entry point picks the Pixelmon compat module and publishes the placeholders.
 *
 * <p>Requires a server restart, not a reload, to apply {@code Settings.PAPIPlaceholderPrefix} or to
 * re-enable the plugin at runtime: the PlaceholderAPI expansion has no unregister path, so a second
 * enable registers a second expansion. {@code /bpp reload} re-reads {@code config.yml} and
 * {@code Remappings.yml} only.</p>
 */
public interface BukkitPixelmonPlaceholders extends IECPluginBootstrap {

    ECBootstrap<BukkitPixelmonPlaceholders> INSTANCE = ECBootstrap.of(BukkitPixelmonPlaceholders.class);

    /** The plugin running on this server, or null while there is none. */
    static BukkitPixelmonPlaceholders get() {
        return INSTANCE.get();
    }

    @Override
    default void onECPluginEnable() {
        ECPluginData pd = getPluginData();
        pd.defineDebugModules(BPPDebugModule.values());

        pd.getLog().info("§aLoading Configuration...");
        ConfigManager.initialize(pd);

        pd.getLog().info("§aRegistering Commands...");
        CommandRegisterer.registerCommands(pd);
    }

    @Override
    default void onECPluginShutdown() {
        //nothing plugin-specific to tear down: the default onECPluginShutdownPre() already took back
        //the command this plugin registered
    }

    @Override
    default void onECPluginReload() {
        ConfigManager.reload();
    }

    @Override
    default Runnable runOnFirstTick() {
        //the PixelmonExtension expansion only shows up after every plugin enabled
        return () -> ExternalCompatibilityChecker.checkForOtherPlugins(getPluginData());
    }
}
