package de.juyas.advancedfishing.api;

/**
 * Represents the constraint of a tristate flag.
 */
public enum FlagConstraint {

    /**
     * The flag must be present.
     */
    REQUIRED,

    /**
     * The flag must not be present.
     */
    FORBIDDEN,

    /**
     * The flag may or may not be present.
     */
    OPTIONAL

}
