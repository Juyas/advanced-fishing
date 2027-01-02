package de.juyas.advancedfishing.api;

import de.juyas.advancedfishing.api.environment.FishingEnvironment;
import de.juyas.advancedfishing.api.fish.CaughtFish;
import de.juyas.advancedfishing.api.fish.FishFamily;
import de.juyas.advancedfishing.api.fish.FishSpecies;
import de.juyas.advancedfishing.api.fishdex.FishDex;
import de.juyas.advancedfishing.api.rod.FishingRod;
import de.juyas.advancedfishing.api.treasure.CaughtLogBook;
import de.juyas.advancedfishing.api.treasure.CaughtTreasure;
import de.juyas.advancedfishing.api.treasure.CaughtTreasureChest;
import de.juyas.advancedfishing.api.treasure.ConfiguredLogBook;
import de.juyas.advancedfishing.api.treasure.ConfiguredTreasure;
import de.juyas.advancedfishing.api.treasure.ConfiguredTreasureChest;
import net.kyori.adventure.key.Key;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

import java.util.Optional;
import java.util.UUID;

/**
 * Provides access to the api of the Advanced Fishing plugin.
 */
public interface AdvancedFishingAPI {

    /**
     * Returns the fishing environment at the given location.
     * <p>
     * Requires the location to be water or above water that is valid for fishing.
     *
     * @param location the location to get the fishing environment for
     * @return the fishing environment at the given location, or an empty optional if no fishing environment is found
     */
    Optional<FishingEnvironment> getFishingEnvironment(Location location);

    /**
     * Returns the configured treasure with the given key.
     *
     * @param key the key of the treasure to get
     * @return the configured treasure with the given key, or an empty optional if no treasure is found
     */
    Optional<ConfiguredTreasure> getTreasure(Key key);

    /**
     * Returns the caught treasure with the given item stack.
     *
     * @param itemStack the item stack to get the caught treasure for
     * @return the caught treasure with the given item stack, or an empty optional if no treasure is found
     */
    Optional<CaughtTreasure> getTreasure(ItemStack itemStack);

    /**
     * Returns the configured log book with the given key.
     *
     * @param key the key of the log book to get
     * @return the configured log book with the given key, or an empty optional if no log book is found
     */
    Optional<ConfiguredLogBook> getLogBook(Key key);

    /**
     * Returns the caught log book with the given item stack.
     *
     * @param itemStack the item stack to get the caught log book for
     * @return the caught log book with the given item stack, or an empty optional if no log book is found
     */
    Optional<CaughtLogBook> getLogBook(ItemStack itemStack);

    /**
     * Returns the configured treasure chest with the given key.
     *
     * @param key the key of the treasure chest to get
     * @return the configured treasure chest with the given key, or an empty optional if no treasure chest is found
     */
    Optional<ConfiguredTreasureChest> getTreasureChest(Key key);

    /**
     * Returns the caught treasure chest with the given item stack.
     *
     * @param itemStack the item stack to get the caught treasure chest for
     * @return the caught treasure chest with the given item stack, or an empty optional if no treasure chest is found
     */
    Optional<CaughtTreasureChest> getTreasureChest(ItemStack itemStack);

    /**
     * Returns the fish species with the given key.
     *
     * @param key the key of the fish species to get
     * @return the fish species with the given key, or an empty optional if no fish species is found
     */
    Optional<FishSpecies> getFishSpecies(Key key);

    /**
     * Returns the fish family with the given key.
     *
     * @param key the key of the fish family to get
     * @return the fish family with the given key, or an empty optional if no fish family is found
     */
    Optional<FishFamily> getFishFamily(Key key);

    /**
     * Returns the caught fish with the given item stack.
     *
     * @param itemStack the item stack to get the caught fish for
     * @return the caught fish with the given item stack, or an empty optional if no fish is found
     */
    Optional<CaughtFish> getCaughtFish(ItemStack itemStack);

    /**
     * Returns the fish dex for the given owner.
     *
     * @param owner the owner of the fish dex
     * @return the fish dex for the given owner, or an empty optional if no fish dex is found
     */
    Optional<FishDex> getFishDex(UUID owner);

    /**
     * Returns the fishing rod with the given key.
     *
     * @param key the key of the fishing rod to get
     * @return the fishing rod with the given key, or an empty optional if no fishing rod is found
     */
    Optional<FishingRod> getFishingRod(Key key);

    /**
     * Returns the fishing rod with the given item stack.
     *
     * @param itemStack the item stack to get the fishing rod for
     * @return the fishing rod with the given item stack, or an empty optional if no fishing rod is found
     */
    Optional<FishingRod> getFishingRod(ItemStack itemStack);

    /**
     * Returns the owner of the given item stack.
     *
     * @param itemStack the item stack to get the owner for
     * @return the owner of the given item stack, or an empty optional if no owner is found
     */
    Optional<UUID> getOwner(ItemStack itemStack);

    /**
     * Returns the fishing factories.
     *
     * @return the fishing factories
     */
    FishingFactories getFishingFactories();

}
