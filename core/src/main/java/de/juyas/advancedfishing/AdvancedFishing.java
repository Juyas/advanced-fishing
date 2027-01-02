package de.juyas.advancedfishing;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.FormattingStyle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.Strictness;
import lombok.Getter;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

/**
 * The main class of the plugin managing most core functionalities.
 */
public class AdvancedFishing {

    /**
     * The logger used for logging messages.
     */
    @Getter
    private final ComponentLogger logger;

    /**
     * The Gson instance used for JSON serialization and deserialization.
     */
    @Getter
    private final Gson gson;

    /**
     * Creates a new instance of the AdvancedFishing class.
     *
     * @param logger The logger used for logging messages.
     */
    public AdvancedFishing(final ComponentLogger logger) {
        this.logger = logger;
        this.gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_DOTS)
                .setFormattingStyle(FormattingStyle.PRETTY)
                .setStrictness(Strictness.STRICT)
                .create();
    }

    /**
     * Loads the plugin.
     */
    public void load() {
        logger.info("Loading AdvancedFishing...");
    }

}
