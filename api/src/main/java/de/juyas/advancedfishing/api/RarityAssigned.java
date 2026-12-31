package de.juyas.advancedfishing.api;

/**
 * Represents an item that has a rarity assigned to it.
 */
@FunctionalInterface
public interface RarityAssigned {

    /**
     * Returns the rarity of the element.
     *
     * @return the rarity of the element
     */
    FishingRarity rarity();

}
