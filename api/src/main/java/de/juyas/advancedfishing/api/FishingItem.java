package de.juyas.advancedfishing.api;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

/**
 * Represents a custom fishing item from this plugin.
 */
public interface FishingItem {

    /**
     * Returns the item stack of the fishing item.
     *
     * @param player the optional player who will be linked to the fishing item
     * @return the item stack of the fishing item
     */
    @Contract("_ -> new")
    ItemStack build(@Nullable Player player);

    /**
     * Returns the display name of the fishing item.
     *
     * @return the display name of the fishing item
     */
    Component name();

    /**
     * Returns the owner of the fishing item.
     * If the owner is not set, an empty optional is returned.
     *
     * @return the owner of the fishing item, or an empty optional if the owner is not set
     */
    Optional<Player> getOwner();

    /**
     * Returns the lore of the fishing item.
     *
     * @return the lore of the fishing item
     */
    List<Component> lore();

    /**
     * Returns the rarity of the fishing item.
     *
     * @return the rarity of the fishing item
     */
    FishingRarity rarity();

}
