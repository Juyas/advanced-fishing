package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.ConfigFactory;

/**
 * Factory for creating fish families from JSON strings.
 */
@FunctionalInterface
public interface FishFamilyFactory extends ConfigFactory<FishFamily> {

}
