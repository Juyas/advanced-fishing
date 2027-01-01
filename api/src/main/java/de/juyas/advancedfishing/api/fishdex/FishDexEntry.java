package de.juyas.advancedfishing.api.fishdex;

import net.kyori.adventure.key.Key;

/**
 * Represents a single entry in the fish dex.
 * An entry contains information about a single fish species and all environments it was caught in.
 */
public interface FishDexEntry {

    /**
     * The species of the fish.
     * Doubles as the unique identifier of the entry.
     *
     * @return the species of the fish
     */
    Key species();

    /**
     * Returns the timestamp of the first catch of the fish.
     *
     * @return the timestamp of the first catch of the fish
     */
    long firstCatch();

    /**
     * Returns the length of the longest catch of the fish.
     *
     * @return the length of the longest catch of the fish
     */
    double longestCatch();

    /**
     * Return the length of the shortest catch of the fish.
     *
     * @return the length of the shortest catch of the fish
     */
    double shortestCatch();

    /**
     * Returns the weight of the heaviest catch of the fish.
     *
     * @return the weight of the heaviest catch of the fish
     */
    double heaviestCatch();

    /**
     * Returns the weight of the lightest catch of the fish.
     *
     * @return the weight of the lightest catch of the fish
     */
    double lightestCatch();

}
