package de.juyas.advancedfishing.api;

import com.google.gson.Gson;

/**
 * Factory for creating objects from JSON strings.
 */
@FunctionalInterface
public interface ConfigFactory<T> {

    /**
     * Creates an object of type T from the given JSON string.
     *
     * @param gson the Gson instance to use for deserialization
     * @param json the JSON string to deserialize
     * @return the deserialized object
     */
    T create(Gson gson, String json);

}
