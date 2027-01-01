package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.FishingItem;
import de.juyas.advancedfishing.api.RarityAssigned;
import net.kyori.adventure.key.Keyed;

/**
 * Represents a treasure that has been caught by fishing.
 */
public interface CaughtTreasure extends FishingItem, Keyed, RarityAssigned {

    /**
     * Returns the amount of this treasure that has been caught at once.
     *
     * @return the amount of this treasure
     */
    int amount();

}
