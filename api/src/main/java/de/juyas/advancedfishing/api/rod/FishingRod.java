package de.juyas.advancedfishing.api.rod;

import de.juyas.advancedfishing.api.FishingItem;
import de.juyas.advancedfishing.api.RarityAssigned;
import net.kyori.adventure.key.Keyed;

import java.util.Map;

/**
 * Represents a custom fishing rod for advanced fishing.
 */
public interface FishingRod extends Keyed, FishingItem, RarityAssigned {

    /**
     * Returns the enchantments of the fishing rod.
     *
     * @return the enchantments of the fishing rod
     */
    Map<FishingRodEnchantment, Integer> enchantments();

}
