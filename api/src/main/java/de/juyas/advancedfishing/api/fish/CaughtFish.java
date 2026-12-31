package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.FishingEnvironment;
import de.juyas.advancedfishing.api.FishingItem;
import de.juyas.advancedfishing.api.FishingRarity;
import de.juyas.advancedfishing.api.RarityAssigned;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.Keyed;

import java.util.Optional;
import java.util.UUID;

/**
 * Represents a caught fish.
 */
public interface CaughtFish extends FishingItem, Keyed, RarityAssigned {

    @Override
    default Key key() {
        return species().key();
    }

    @Override
    default FishingRarity rarity() {
        return species().rarity();
    }

    /**
     * Returns the configuration of the caught fish.
     *
     * @return the configuration of the caught fish
     */
    FishSpecies species();

    /**
     * Returns the UUID of the player who caught the fish.
     * Delegates to {@link FishingItem#owner()}.
     *
     * @return the UUID of the player who caught the fish
     */
    default Optional<UUID> caughtBy() {
        return owner();
    }

    /**
     * Returns the environment in which the fish was caught.
     *
     * @return the environment in which the fish was caught
     */
    FishingEnvironment caughtIn();

    /**
     * Returns the timestamp at which the fish was caught.
     * The time is recorded with e.g. {@link System#currentTimeMillis()}.
     *
     * @return the timestamp at which the fish was caught
     */
    long timeStamp();

    /**
     * Returns the weight of the caught fish.
     *
     * @return the weight of the caught fish
     */
    double weight();

    /**
     * Returns the length of the caught fish.
     *
     * @return the length of the caught fish
     */
    double length();

    /**
     * Returns whether the caught fish is shiny.
     * Shiny fishes are rare fish variants of the same species and have a higher value.
     *
     * @return whether the caught fish is shiny
     */
    boolean shiny();

    /**
     * Returns the scaling of the weight of the caught fish in relation to its base weight value.
     *
     * @return the scaling of the weight
     */
    double weightScale();

    /**
     * Returns the scaling of the length of the caught fish in relation to its base length value.
     *
     * @return the scaling of the length
     */
    double lengthScale();

}
