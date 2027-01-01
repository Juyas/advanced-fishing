package de.juyas.advancedfishing.api.environment;

/**
 * Represents the environment for catching fish.
 */
public interface FishingEnvironment extends LocationEnvironment, TimeEnvironment, WeatherEnvironment {

    /**
     * Whether the environment is considered open waters.
     *
     * @return true if the environment is open waters, false otherwise
     */
    boolean openWaters();

    /**
     * Whether at the location of the environment a hotspot is present.
     *
     * @return true if a hotspot is present, false otherwise
     */
    boolean isHotspot();

    /**
     * Returns the depth of the water at the location of the environment.
     *
     * @return the depth of the water at the location of the environment
     */
    int waterDepth();

    /**
     * Whether the environment is considered deep sea.
     *
     * @return true if the environment is deep sea, false otherwise
     */
    boolean isDeepSea();

}
