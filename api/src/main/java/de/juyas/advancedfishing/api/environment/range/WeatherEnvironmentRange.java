package de.juyas.advancedfishing.api.environment.range;

import de.juyas.advancedfishing.api.FlagConstraint;
import de.juyas.advancedfishing.api.environment.WeatherEnvironment;

/**
 * Represents a range of weather conditions.
 */
public interface WeatherEnvironmentRange {

    /**
     * Returns the constraint for the raining flag.
     *
     * @return the constraint for the raining flag
     */
    FlagConstraint mayBeRaining();

    /**
     * Returns the constraint for the thundering flag.
     *
     * @return the constraint for the thundering flag
     */
    FlagConstraint mayBeThundering();

    /**
     * Returns the constraint for the clear flag.
     *
     * @return the constraint for the clear flag
     */
    FlagConstraint mayBeClear();

    /**
     * Checks if the given weather environment matches the range.
     *
     * @param environment the weather environment to check
     * @return true if the weather environment matches the range, false otherwise
     */
    boolean matches(WeatherEnvironment environment);

}
