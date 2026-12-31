package de.juyas.advancedfishing.api;

import net.kyori.adventure.key.Keyed;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.Style;

/**
 * Represents a rarity for fishing items.
 */
public interface FishingRarity extends Keyed {

    /**
     * Returns the ordinal value of the rarity.
     * This can be used to order rarities.
     *
     * @return the ordinal value of the rarity
     */
    int ordinal();

    /**
     * Returns the display name of the rarity.
     *
     * @return the display name of the rarity
     */
    Component displayName();

    /**
     * Returns the style of the rarity to be applied to names.
     *
     * @return the style of the rarity
     */
    Style nameStyle();

}
