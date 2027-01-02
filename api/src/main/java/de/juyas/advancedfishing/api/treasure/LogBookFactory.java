package de.juyas.advancedfishing.api.treasure;

import de.juyas.advancedfishing.api.ConfigFactory;

/**
 * Factory for creating log books from JSON strings.
 */
@FunctionalInterface
public interface LogBookFactory extends ConfigFactory<ConfiguredLogBook> {

}
