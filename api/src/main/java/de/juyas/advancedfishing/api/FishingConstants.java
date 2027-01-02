package de.juyas.advancedfishing.api;

import net.kyori.adventure.key.Key;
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

    /**
     * Creates a new {@link Key} with the given key using the {@link #PLUGIN_NAMESPACE}.
     *
     * @param key the value to use
     * @return the key
     */
    public static Key key(@KeyPattern.Value final String key) {
        return Key.key(PLUGIN_NAMESPACE, key);
    }

}
