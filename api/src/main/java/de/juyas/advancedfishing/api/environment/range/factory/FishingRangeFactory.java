package de.juyas.advancedfishing.api.environment.range.factory;

import de.juyas.advancedfishing.api.ConfigFactory;
import de.juyas.advancedfishing.api.environment.range.FishingEnvironmentRange;

/**
 * Factory for creating fishing environment ranges from JSON strings.
 */
@FunctionalInterface
public interface FishingRangeFactory extends ConfigFactory<FishingEnvironmentRange> {

}
