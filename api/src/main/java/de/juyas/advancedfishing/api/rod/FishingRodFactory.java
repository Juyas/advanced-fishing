package de.juyas.advancedfishing.api.rod;

import de.juyas.advancedfishing.api.ConfigFactory;

/**
 * Factory for creating fishing rods from JSON strings.
 */
@FunctionalInterface
public interface FishingRodFactory extends ConfigFactory<FishingRod> {
    
}
