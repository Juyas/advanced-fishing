package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.ConfiguredCatchable;
import de.juyas.advancedfishing.api.ItemDescribed;
import de.juyas.advancedfishing.api.RarityAssigned;
import de.juyas.advancedfishing.api.environment.FishingEnvironment;
import de.juyas.advancedfishing.api.environment.range.FishingEnvironmentRange;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.Keyed;

import java.util.Optional;

/**
 * Represents a fish that can be caught.
 */
public interface FishSpecies extends ConfiguredCatchable, ItemDescribed, Keyed, RarityAssigned {

    /**
     * Returns the type key of the fish.
     *
     * @return the type key of the fish
     */
    Key type();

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
     * Returns whether the fish is unique.
     * Unique fishes can only be caught once or a limited number of times.
     *
     * @return whether the fish is unique
     */
    boolean unique();

    /**
     * Returns the fishing environment range the fish can be caught in.
     *
     * @return the fishing environment range the fish can be caught in
     */
    FishingEnvironmentRange environmentRange();

    /**
     * Checks if the fish can be caught in the given environment.
     *
     * @param environment the environment to check
     * @return true if the fish can be caught, false otherwise
     */
    default boolean canCatch(final FishingEnvironment environment) {
        return environmentRange().matches(environment);
    }

    /**
     * Attempts to catch the fish in the given environment.
     *
     * @param environment the environment to catch the fish in
     * @param force       whether to force the catch, even if the fish cannot be caught normally
     * @return the caught fish, or null if the fish could not be caught
     */
    Optional<CaughtFish> catchFish(FishingEnvironment environment, boolean force);

}
