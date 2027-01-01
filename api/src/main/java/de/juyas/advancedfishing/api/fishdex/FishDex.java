package de.juyas.advancedfishing.api.fishdex;

import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.UUID;

/**
 * Represents the fish dex; some kind of journal.
 * The fish dex is a collection of {@link FishDexEntry}s.
 * <p>
 * Essentially all discovered fishes along with the environments they were caught in are collected here.
 */
public interface FishDex {

    /**
     * The owner of the fish dex. In most cases a player.
     *
     * @return the owner of the fish dex
     */
    UUID owner();

    /**
     * The number of discovered fishes.
     * Usually equals the number of {@link #entries()}.
     * A fish is considered discovered if it has been caught at least once.
     *
     * @return the number of discovered fishes
     */
    int discoveredFishes();

    /**
     * The entries of the fish dex.
     *
     * @return the entries of the fish dex
     */
    Collection<FishDexEntry> entries();

    /**
     * Opens the fish dex to the given player.
     *
     * @param player the player to open the fish dex to
     */
    void openTo(Player player);

}
