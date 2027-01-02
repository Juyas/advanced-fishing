package de.juyas.advancedfishing.api.environment.range;

import de.juyas.advancedfishing.api.environment.NumberRange;
import de.juyas.advancedfishing.api.environment.TimeEnvironment;
import io.papermc.paper.world.MoonPhase;

import java.util.Set;

/**
 * Represents a range of time and moon phases.
 */
public interface TimeEnvironmentRange {

    /**
     * Returns all relevant moon phases of the environment.
     *
     * @return the moon phases
     */
    Set<MoonPhase> moonPhases();

    /**
     * Returns all relevant time ranges of the environment.
     *
     * @return the time ranges
     */
    Set<NumberRange> timeRanges();

    /**
     * Checks if the given time environment matches the range.
     *
     * @param environment the time environment to check
     * @return true if the environment matches the range, false otherwise
     */
    boolean match(TimeEnvironment environment);

}
