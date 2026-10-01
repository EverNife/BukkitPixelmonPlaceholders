package br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.factory;

import br.com.finalcraft.bukkitpixelmonplaceholders.common.factory.PixelmonPlaceholderFactory;
import br.com.finalcraft.evernifecore.ecplugin.ECPluginData;
import br.com.finalcraft.evernifecore.minecraft.version.MCDetailedVersion;
import br.com.finalcraft.evernifecore.minecraft.version.MCVersion;

/**
 * Picks the shaded compat module that matches this server's Minecraft version, through this plugin's
 * own class loader. Nothing in a module is linked before both Pixelmon and the module are known to exist,
 * so a server without either keeps the plugin up, without placeholders.
 */
public class PixelmonFactoryLoader {

    private static final String PIXELMON_MOD_CLASS = "com.pixelmonmod.pixelmon.Pixelmon";

    /** The factory of this server's compat module, or null (already logged) when there is none to run. */
    public static PixelmonPlaceholderFactory<?> load(ECPluginData pluginData) {
        ClassLoader loader = PixelmonFactoryLoader.class.getClassLoader();

        try {
            Class.forName(PIXELMON_MOD_CLASS, false, loader);
        } catch (ClassNotFoundException | LinkageError e) {
            pluginData.getLog().warning("Pixelmon is not installed on this server, so no placeholders are registered. Install Pixelmon Reforged or remove this plugin.");
            return null;
        }

        String versionName = MCVersion.isEqual(MCVersion.v1_20)
                ? MCDetailedVersion.v1_20_R2.name() //every 1.20.x server runs the 1.20.2 module
                : MCVersion.getCurrent().name();
        String factoryClass = "br.com.finalcraft.bukkitpixelmonplaceholders.minecraft.compat." + versionName + ".reforged.factory.PixelmonPlaceholderFactoryImpl";

        try {
            return (PixelmonPlaceholderFactory<?>) Class.forName(factoryClass, true, loader).getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) {
            pluginData.getLog().warning("There is no Pixelmon compat module for this server version ({}), so no placeholders are registered. The modules cover 1.16.5, 1.20.x and 1.21.1.", versionName);
            return null;
        } catch (ReflectiveOperationException | LinkageError e) {
            pluginData.getLog().severe("The Pixelmon compat module for {} failed to start, so no placeholders are registered. Check that the installed Pixelmon matches this server version.", versionName, e);
            return null;
        }
    }

}
