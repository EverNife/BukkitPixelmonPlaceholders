package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.BukkitPixelmonPlaceholders;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.factory.PixelmonPlaceholderFactory;
import br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholder.PixelmonPlaceholders;
import br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.factory.PixelmonFactoryLoader;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.ecplugin.annotations.ECPlugin;
import br.com.finalcraft.evernifecore.EverNifeCore;
import br.com.finalcraft.evernifecore.minecraft.ecplugin.ECBukkitPlugin;

@ECPlugin(
        bstatsID = "16405",
        spigotID = "105174"
)
public class BukkitPixelmonPlaceholdersBukkitPlugin extends ECBukkitPlugin implements BukkitPixelmonPlaceholders {

    @Override
    public void onECPluginEnablePost() {
        ECPluginData pd = getPluginData();

        PixelmonPlaceholderFactory<?> factory = PixelmonFactoryLoader.load(pd);
        if (factory == null) {
            return; //the loader already said why; the plugin stays up without placeholders
        }
        PixelmonPlaceholders.install(factory);

        if (EverNifeCore.getPlatform().isPluginEnabled("PlaceholderAPI")) {
            pd.getLog().info("Hooking into PlaceholderAPI");
        }
        PixelmonPlaceholders.registerToPAPI(pd);
    }

}
