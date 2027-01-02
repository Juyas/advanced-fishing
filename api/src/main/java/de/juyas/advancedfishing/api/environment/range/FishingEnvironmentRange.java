package de.juyas.advancedfishing.api.environment.range;

import de.juyas.advancedfishing.api.FlagConstraint;
import de.juyas.advancedfishing.api.environment.FishingEnvironment;
import de.juyas.advancedfishing.api.environment.NumberRange;

/**
 * Represents a range of fishing environments.
 */
public interface FishingEnvironmentRange extends LocationEnvironmentRange,
        TimeEnvironmentRange, WeatherEnvironmentRange {

    /**
     * Returns the constraint for open waters.
     *
     * @return the constraint for open waters
     */
    FlagConstraint openWaters();

    /**
     * Returns the constraint for hotspots.
     *
     * @return the constraint for hotspots
     */
    FlagConstraint mayBeHotspot();

    /**
     * Returns the range of water depths.
     *
     * @return the range of water depths
     */
    NumberRange waterDepth();

    /**
     * Returns the constraint for deep sea environments.
     *
     * @return the constraint for deep sea environments
     */
    FlagConstraint mayBeDeepSea();

    /**
     * Checks if the given fishing environment matches the range.
     *
     * @param environment the fishing environment to check
     * @return true if the environment matches the range, false otherwise
     */
    boolean match(FishingEnvironment environment);

}
