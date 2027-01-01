package de.juyas.advancedfishing.api.environment;

import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.util.Vector;

/**
 * Represents the location in the environment.
 */
public interface LocationEnvironment {

    /**
     * Returns the location vector of the environment
     *
     * @return the location in the environment
     */
    Vector location();

    /**
     * Returns the world of the environment
     *
     * @return the world of the environment
     */
    World world();

    /**
     * Returns the biome of the environment
     *
     * @return the biome of the environment
     */
    Biome biome();

}
