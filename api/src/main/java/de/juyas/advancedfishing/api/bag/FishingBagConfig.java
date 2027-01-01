package de.juyas.advancedfishing.api.bag;

/**
 * Represents the configuration options for a fishing bag.
 */
public enum FishingBagConfig {

    /**
     * Whether raw fish should be allowed in the fishing bag.
     */
    ALLOW_RAW_FISH,

    /**
     * Whether fishes with their catch assigned should be allowed in the fishing bag.
     */
    ALLOW_ASSIGNED_FISH,

    /**
     * Whether treasures should be allowed in the fishing bag.
     */
    ALLOW_TREASURE,

    /**
     * Whether items that are allowed should be automatically put into the fishing bag.
     */
    AUTOMATIC_PUT,

    /**
     * Whether items in the fishing bag should only be allowed to take out and
     * not be allowed to put (back) in.
     */
    ONLY_TAKE_OUT

}
