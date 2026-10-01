package br.com.finalcraft.bukkitpixelmonplaceholders.common.logging;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.BukkitPixelmonPlaceholders;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.logger.debug.IDebugModule;

public enum BPPDebugModule implements IDebugModule {
    POKEMON_FILTER("Logs related to the Pokemon Filtering", true),
    ;

    private final String comment;
    private final boolean enabledByDefault;
    private boolean enabled = true;

    BPPDebugModule(String comment, boolean enabledByDefault) {
        this.comment = comment;
        this.enabledByDefault = enabledByDefault;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public boolean isEnabledByDefault() {
        return enabledByDefault;
    }

    @Override
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String getComment() {
        return comment;
    }

    @Override
    public ECPluginData getPluginData() {
        BukkitPixelmonPlaceholders plugin = BukkitPixelmonPlaceholders.get();
        return plugin == null ? null : plugin.getPluginData();
    }
}
