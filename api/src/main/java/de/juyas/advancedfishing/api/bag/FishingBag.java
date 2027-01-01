package de.juyas.advancedfishing.api.bag;

import de.juyas.advancedfishing.api.FishingItem;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Set;

/**
 * Represents a fishing bag.
 */
public interface FishingBag extends FishingItem {

    /**
     * Returns the capacity of the fishing bag.
     *
     * @return the capacity of the fishing bag
     * @see #freeCapacity()
     */
    int capacity();

    /**
     * Returns the free capacity of the fishing bag.
     *
     * @return the free capacity of the fishing bag
     * @see #capacity()
     */
    int freeCapacity();

    /**
     * Returns the items in the fishing bag.
     *
     * @return the items in the fishing bag
     */
    List<ItemStack> contents();

    /**
     * Returns the configuration of the fishing bag.
     *
     * @return the configuration of the fishing bag
     */
    Set<FishingBagConfig> config();

    /**
     * Returns whether the given item can be put into the fishing bag.
     *
     * @param item the item to check
     * @return true if the item can be put into the fishing bag, false otherwise
     */
    boolean canBePutIn(ItemStack item);

    /**
     * Adds the given item to the fishing bag if possible.
     *
     * @param item the item to add
     * @return true if the item was successfully added, false otherwise
     * @see #canBePutIn(ItemStack)
     */
    boolean putIn(ItemStack item);

    /**
     * Removes the given item from the fishing bag if possible.
     *
     * @param item the item to remove
     * @return true if the item was successfully removed, false otherwise
     * @see #contents()
     */
    boolean takeOut(ItemStack item);

}
