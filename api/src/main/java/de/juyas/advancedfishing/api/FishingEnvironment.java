package de.juyas.advancedfishing.api;

import io.papermc.paper.world.MoonPhase;
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.util.Vector;

/**
 * Represents the environment for catching fish.
 */
public interface FishingEnvironment {

    /**
     * Returns the location vector where the fish was caught.
     *
     * @return the location where the fish was caught
     */
    Vector location();

    /**
     * Returns the world where the fish was caught.
     *
     * @return the world where the fish was caught
     */
    World world();

    /**
     * Returns whether it is raining in the environment.
     *
     * @return true if it is raining, false otherwise
     */
    boolean isRaining();

    /**
     * Returns whether it is thundering in the environment.
     *
     * @return true if it is thundering, false otherwise
     */
    boolean isThundering();

    /**
     * Returns the current MoonPhase in the environment.
     *
     * @return the current MoonPhase
     */
    MoonPhase moonPhase();

    /**
     * Returns the biome in which the fish was caught.
     *
     * @return the biome in which the fish was caught
     */
    Biome biome();

    /**
     * Whether the environment is considered open waters.
     *
     * @return true if the environment is open waters, false otherwise
     */
    boolean openWaters();

    /**
     * Whether the fish was caught in a hotspot.
     *
     * @return true if the fish was caught in a hotspot, false otherwise
     */
    boolean isHotspot();

    /**
     * Returns the time of day in the environment.
     *
     * @return the time of day in the environment
     */
    long gameTime();

    /**
     * Returns the depth of the water in which the fish was caught.
     *
     * @return the depth of the water in which the fish was caught
     */
    int waterDepth();

    /**
     * Whether the environment is considered deep sea.
     *
     * @return true if the environment is deep sea, false otherwise
     */
    boolean isDeepSea();

}
