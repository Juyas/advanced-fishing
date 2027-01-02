package de.juyas.advancedfishing.api;

import java.io.Serial;

/**
 * Exception class for handling errors in the AdvancedFishing plugin.
 */
public class AdvancedFishingException extends Exception {

    @Serial
    private static final long serialVersionUID = 5604433917769513961L;

    /**
     * Constructs an AdvancedFishingException with the specified error message.
     *
     * @param message the error message
     */
    public AdvancedFishingException(final String message) {
        super(message);
    }

    /**
     * Constructs an AdvancedFishingException with the specified error message and cause.
     *
     * @param message the error message
     * @param cause   the cause of the exception
     */
    public AdvancedFishingException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
