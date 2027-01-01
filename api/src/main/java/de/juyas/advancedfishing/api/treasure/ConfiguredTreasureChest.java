package de.juyas.advancedfishing.api.treasure;

import net.kyori.adventure.key.Key;

import java.util.List;

/**
 * Represents a configured treasure chest containing items.
 */
public interface ConfiguredTreasureChest extends ConfiguredTreasure {

    /**
     * Returns keys of the contents of the treasure chest.
     *
     * @return the contents of the treasure chest
     */
    List<Key> contents();

}
