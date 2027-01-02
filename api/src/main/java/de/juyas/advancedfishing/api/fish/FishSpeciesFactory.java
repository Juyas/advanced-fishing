package de.juyas.advancedfishing.api.fish;

import de.juyas.advancedfishing.api.ConfigFactory;

/**
 * Factory for creating fish species from JSON strings.
 */
@FunctionalInterface
public interface FishSpeciesFactory extends ConfigFactory<FishSpecies> {

}
