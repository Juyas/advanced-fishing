package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.FishingEnvironment;
import de.juyas.advancedfishing.api.ItemDescribed;
import de.juyas.advancedfishing.api.RarityAssigned;
import net.kyori.adventure.key.Keyed;

import java.util.Optional;

/**
 * Represents a fish that can be caught.
 */
public interface ConfiguredFish extends Keyed, RarityAssigned, ItemDescribed {

    /**
     * Returns the type of the fish.
     *
     * @return the type of the fish
     */
    FishType type();

    /**
     * Returns the base weight of the fish.
     *
     * @return the base weight of the fish
     */
    double baseWeight();

    /**
     * Returns the base length of the fish.
     *
     * @return the base length of the fish
     */
    double baseLength();

    /**
     * Returns the chance weight of the fish, used for determining the chance of catching it.
     *
     * @return the chance weight of the fish
     */
    int chanceWeight();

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
