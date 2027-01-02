package de.juyas.advancedfishing.api.environment.range.factory;

import de.juyas.advancedfishing.api.ConfigFactory;
import de.juyas.advancedfishing.api.environment.range.LocationEnvironmentRange;

/**
 * Factory for creating location environment ranges from JSON strings.
 */
@FunctionalInterface
public interface LocationRangeFactory extends ConfigFactory<LocationEnvironmentRange> {

}
