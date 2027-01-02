package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.ConfiguredCatchable;
import de.juyas.advancedfishing.api.ItemDescribed;
import de.juyas.advancedfishing.api.RarityAssigned;
import de.juyas.advancedfishing.api.environment.range.FishingEnvironmentRange;
import net.kyori.adventure.key.Keyed;

/**
 * Represents a treasure that can be caught by fishing.
 */
public interface ConfiguredTreasure extends ConfiguredCatchable, ItemDescribed, Keyed, RarityAssigned {

    /**
     * Calculates the amount of this treasure that will be caught at once.
     * Produces a random amount based on the configured amount range.
     *
     * @return an amount of this treasure
     */
    int calculateAmount();

    /**
     * Returns the fishing environment range the treasure can be caught in.
     *
     * @return the fishing environment range the treasure can be caught in
     */
    FishingEnvironmentRange environmentRange();

}
