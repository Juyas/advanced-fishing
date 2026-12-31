package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.FishingItem;
import de.juyas.advancedfishing.api.RarityAssigned;
import net.kyori.adventure.key.Keyed;

/**
 * Represents a treasure that has been caught by fishing.
 */
public interface CaughtTreasure extends FishingItem, Keyed, RarityAssigned {

}
