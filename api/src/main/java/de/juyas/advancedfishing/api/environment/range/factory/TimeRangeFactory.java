package de.juyas.advancedfishing.api.environment.range.factory;

import de.juyas.advancedfishing.api.ConfigFactory;
import de.juyas.advancedfishing.api.environment.range.TimeEnvironmentRange;

/**
 * Factory for creating time environment ranges from JSON strings.
 */
@FunctionalInterface
public interface TimeRangeFactory extends ConfigFactory<TimeEnvironmentRange> {

}
