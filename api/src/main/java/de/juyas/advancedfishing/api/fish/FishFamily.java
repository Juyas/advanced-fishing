package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.ItemDescribed;
import org.bukkit.Material;

/**
 * Represents a type of fishes.
 */
public interface FishFamily extends ItemDescribed {

    /**
     * Returns the item of the fish type.
     *
     * @return the item of the fish type
     */
    Material item();

}
