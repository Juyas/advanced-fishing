package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.FishingEnvironment;
import net.kyori.adventure.key.Key;

import java.util.Optional;

/**
 * Represents a fish that can be caught.
 */
public interface ConfiguredFish {

    /**
     * Returns the key of the fish.
     *
     * @return the key of the fish
     */
    Key key();

    /**
     * Returns the type of the fish.
     *
     * @return the type of the fish
     */
    FishType type();

    /**
     * Checks if the fish can be caught in the given environment.
     *
     * @param environment the environment to check
     * @return true if the fish can be caught, false otherwise
     */
    boolean canCatch(FishingEnvironment environment);

    /**
     * Attempts to catch the fish in the given environment.
     *
     * @param environment the environment to catch the fish in
     * @param force       whether to force the catch, even if the fish cannot be caught normally
     * @return the caught fish, or null if the fish could not be caught
     */
    Optional<CaughtFish> catchFish(FishingEnvironment environment, boolean force);

}
