package de.juyas.advancedfishing.api.environment;

import io.papermc.paper.world.MoonPhase;

/**
 * Represents the time of the environment
 */
public interface TimeEnvironment {

    /**
     * Returns the current MoonPhase in the environment.
     *
     * @return the current MoonPhase
     */
    MoonPhase moonPhase();

    /**
     * Returns the time of day in the environment.
     *
     * @return the time of day in the environment
     */
    long gameTime();

}
