package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.ItemDescribed;
import net.kyori.adventure.key.Keyed;
import org.bukkit.Material;

/**
 * Represents a type of fishes.
 */
public interface FishFamily extends ItemDescribed, Keyed {

    /**
     * Returns the item of the fish type.
     *
     * @return the item of the fish type
     */
    Material item();

}
