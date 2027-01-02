package de.juyas.advancedfishing;

import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Main Paper plugin class for AdvancedFishing.
 */
public class AdvancedFishingPlugin extends JavaPlugin {

    /**
     * The instance of the AdvancedFishing class.
     */
    private final AdvancedFishing advancedFishing;

    /**
     * Creates the plugin instance.
     *
     * @param logger the logger instance
     */
    public AdvancedFishingPlugin(final ComponentLogger logger) {
        super();
        this.advancedFishing = new AdvancedFishing(logger);
    }

    @Override
    public void onLoad() {
        this.advancedFishing.load();
    }

    @Override
    public void onEnable() {
        // Empty
    }

    @Override
    public void onDisable() {
        // Empty
    }

}
