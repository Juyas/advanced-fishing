package de.juyas.advancedfishing.api;

import java.io.File;
import java.util.List;
import java.util.Optional;

/**
 * Interface for creating config objects from files.
 */
public interface FishingFactories {

    /**
     * Returns a list of config factories that can create objects of the given class.
     *
     * @param clazz the class of the config objects to create
     * @param <T>   the type of the config objects to create
     * @return a list of all available config factories that can create objects of the given class
     */
    <T> List<ConfigFactory<T>> getConfigFactories(Class<T> clazz);

    /**
     * Registers a config factory for the given class.
     *
     * @param clazz   the class of the config objects to create
     * @param factory the config factory to register
     * @param <T>     the type of the config objects to create
     */
    <T> void register(Class<T> clazz, ConfigFactory<T> factory);

    /**
     * Attempts to create an object of the given class from the given file and content.
     *
     * @param clazz   the class of the config objects to create
     * @param source  the file containing the content to create the object from
     * @param content the content to create the object from
     * @param <T>     the type of the config objects to create
     * @return an optional containing the created object, or empty if no config factory could create the object
     * @throws AdvancedFishingException if an error occurs while creating the object
     */
    <T> Optional<T> create(Class<T> clazz, File source, String content) throws AdvancedFishingException;

}
