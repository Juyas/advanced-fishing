package de.juyas.advancedfishing.api;

import net.kyori.adventure.text.Component;

import java.util.List;

/**
 * Represents an item that can be described with a display name and lore.
 */
public interface ItemDescribed {

    /**
     * Returns the display name of the item.
     *
     * @return the display name of the item
     */
    Component displayName();

    /**
     * Returns the lore of the item.
     *
     * @return the lore of the item
     */
    List<Component> lore();

}
