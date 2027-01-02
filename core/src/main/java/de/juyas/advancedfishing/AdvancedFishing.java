package de.juyas.advancedfishing;

import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

/**
 * The main class of the plugin managing most core functionalities.
 */
public class AdvancedFishing {

    /**
     * The logger used for logging messages.
     */
    private final ComponentLogger logger;

    /**
     * Creates a new instance of the AdvancedFishing class.
     *
     * @param logger The logger used for logging messages.
     */
    public AdvancedFishing(final ComponentLogger logger) {
        this.logger = logger;
    }

    /**
     * Loads the plugin.
     */
    public void load() {
        logger.info("Loading AdvancedFishing...");
    }

}
