package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.ConfiguredCatchable;
import de.juyas.advancedfishing.api.ItemDescribed;
import de.juyas.advancedfishing.api.RarityAssigned;
import net.kyori.adventure.key.Keyed;

/**
 * Represents a treasure that can be caught by fishing.
 */
public interface ConfiguredTreasure extends ConfiguredCatchable, ItemDescribed, Keyed, RarityAssigned {

}
