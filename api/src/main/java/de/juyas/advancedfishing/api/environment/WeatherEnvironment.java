package de.juyas.advancedfishing.api.environment;

/**
 * Represents the weather in the environment
 */
public interface WeatherEnvironment {

    /**
     * Returns whether it is raining in the environment.
     *
     * @return true if it is raining, false otherwise
     */
    boolean isRaining();

    /**
     * Returns whether it is thundering in the environment.
     *
     * @return true if it is thundering, false otherwise
     */
    boolean isThundering();

    /**
     * Returns whether it is clear in the environment.
     *
     * @return true if it is clear, false otherwise
     */
    default boolean isClear() {
        return !isRaining() && !isThundering();
    }

}
