package de.juyas.advancedfishing.api.environment.range;

import de.juyas.advancedfishing.api.environment.LocationEnvironment;
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.util.Vector;

/**
 * Represents a range of environment conditions for a location.
 */
public interface LocationEnvironmentRange {

    /**
     * Checks if the given location matches the environment.
     *
     * @param location the location to check
     * @return true if the location matches the environment, false otherwise
     */
    boolean matchLocation(Vector location);

    /**
     * Checks if the given world matches the environment.
     *
     * @param world the world to check
     * @return true if the world matches the environment, false otherwise
     */
    boolean matchWorld(World world);

    /**
     * Checks if the given biome matches the environment.
     *
     * @param biome the biome to check
     * @return true if the biome matches the environment, false otherwise
     */
    boolean matchBiome(Biome biome);

    /**
     * Checks if the given location environment matches the range.
     *
     * @param environment the location environment to check
     * @return true if the environment matches the range, false otherwise
     */
    boolean match(LocationEnvironment environment);

}
