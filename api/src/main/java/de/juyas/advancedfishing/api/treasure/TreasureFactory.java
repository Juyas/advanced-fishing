package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.ConfigFactory;

/**
 * Factory for creating treasures from JSON strings.
 */
@FunctionalInterface
public interface TreasureFactory extends ConfigFactory<ConfiguredTreasure> {

}
