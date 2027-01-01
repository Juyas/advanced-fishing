package de.juyas.advancedfishing.api.treasure;

import net.kyori.adventure.key.Key;

/**
 * Represents a caught log book.
 */
public interface CaughtLogBook extends CaughtTreasure {

    /**
     * Returns the fish species key of the caught log book.
     *
     * @return the fish species key of the caught log book
     */
    Key fishSpecies();

}
