package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.ConfigFactory;

/**
 * Factory for creating treasure chests from JSON strings.
 */
@FunctionalInterface
public interface TreasureChestFactory extends ConfigFactory<ConfiguredTreasureChest> {
    
}
