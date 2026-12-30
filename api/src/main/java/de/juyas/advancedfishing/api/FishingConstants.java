package de.juyas.advancedfishing.api;

import net.kyori.adventure.key.KeyPattern;

/**
 * Constants used by the AdvancedFishing plugin.
 */
public final class FishingConstants {

    /**
     * Represents the namespace used by the AdvancedFishing plugin.
     */
    @KeyPattern.Namespace
    public static final String PLUGIN_NAMESPACE = "advanced-fishing";

    /**
     * Do not instantiate.
     */
    private FishingConstants() {
    }

}
