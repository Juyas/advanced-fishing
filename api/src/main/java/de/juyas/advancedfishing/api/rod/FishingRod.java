package de.juyas.advancedfishing.api.rod;

import de.juyas.advancedfishing.api.FishingItem;
import net.kyori.adventure.key.Key;

import java.util.Map;

/**
 * Represents a custom fishing rod for advanced fishing.
 */
public interface FishingRod extends FishingItem {

    /**
     * Returns the key of the fishing rod.
     *
     * @return the key of the fishing rod
     */
    Key key();

    /**
     * Returns the enchantments of the fishing rod.
     *
     * @return the enchantments of the fishing rod
     */
    Map<FishingRodEnchantment, Integer> enchantments();

}
