package de.juyas.advancedfishing.api;

/**
 * Represents a catchable item that can be caught by fishing.
 */
@FunctionalInterface
public interface ConfiguredCatchable {

    /**
     * Returns the chance weight of the catchable, used for determining the chance of catching it.
     *
     * @return the chance weight of the catchable
     */
    int chanceWeight();

}
