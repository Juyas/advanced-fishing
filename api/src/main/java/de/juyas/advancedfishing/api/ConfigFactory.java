package de.juyas.advancedfishing.api;

import java.io.File;
import java.util.Optional;

/**
 * Factory for creating objects from JSON strings.
 *
 * @param <T> the type of the object to create
 */
@FunctionalInterface
public interface ConfigFactory<T> {

    /**
     * Creates an object of type T from the given JSON string.
     *
     * @param source  the source file
     * @param content the data string to deserialize
     * @return the deserialized object wrapped in an Optional
     * or an empty Optional if the factory is not applicable to that content
     * @throws AdvancedFishingException if an error occurs during deserialization
     */
    Optional<T> create(File source, String content) throws AdvancedFishingException;

}
