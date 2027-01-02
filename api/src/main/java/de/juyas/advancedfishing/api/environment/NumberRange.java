package de.juyas.advancedfishing.api.environment;

/**
 * Represents a range of numbers.
 */
public interface NumberRange {

    /**
     * Returns the minimum value of the range.
     *
     * @return the minimum value of the range
     */
    int min();

    /**
     * Returns the maximum value of the range.
     *
     * @return the maximum value of the range
     */
    int max();

    /**
     * Returns true if the given value is contained in the range.
     *
     * @param value the value to check
     * @return true if the given value is contained in the range
     */
    default boolean contains(final int value) {
        return value >= min() && value <= max();
    }

}
