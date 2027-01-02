package de.juyas.advancedfishing.api.environment.range.factory;

import de.juyas.advancedfishing.api.ConfigFactory;
import de.juyas.advancedfishing.api.environment.range.WeatherEnvironmentRange;

/**
 * Factory for creating weather environment ranges from JSON strings.
 */
@FunctionalInterface
public interface WeatherRangeFactory extends ConfigFactory<WeatherEnvironmentRange> {

}
