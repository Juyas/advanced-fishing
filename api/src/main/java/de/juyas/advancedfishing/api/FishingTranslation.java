package de.juyas.advancedfishing.api;

import de.juyas.advancedfishing.api.rod.FishingRodEnchantment;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.translation.Translatable;

import java.util.EnumSet;
import java.util.Set;

/**
 * Represents a set of translations used by the AdvancedFishing plugin.
 */
public enum FishingTranslation implements Translatable {

    /**
     * Represents the description text of the {@link FishingRodEnchantment#SKILLED_EYE}.
     */
    ENCHANT_SKILLED_EYE("enchant_description_skilled_eye"),

    /**
     * Represents the description text of the {@link FishingRodEnchantment#DEEP_SEA_BLESSING}.
     */
    ENCHANT_DEEP_SEA_BLESSING("enchant_description_deep_sea_blessing"),

    /**
     * Represents the description text of the {@link FishingRodEnchantment#MASTER_FISHERMAN}.
     */
    ENCHANT_MASTER_FISHERMAN("enchant_description_master_fisherman");

    /**
     * The set of all available translations.
     */
    private static final Set<FishingTranslation> VALUES;

    static {
        VALUES = EnumSet.allOf(FishingTranslation.class);
    }

    /**
     * The translation key value.
     */
    private final String key;

    FishingTranslation(final String key) {
        this.key = key;
    }

    /**
     * The set of all available translations.
     *
     * @return the set of all available translations
     */
    public static Set<FishingTranslation> getValues() {
        return VALUES;
    }

    /**
     * Creates a {@link Key} instance based on the plugin namespace and the translation key.
     *
     * @return the created {@link Key} instance
     */
    public Key getKey() {
        return Key.key(FishingConstants.PLUGIN_NAMESPACE, this.key);
    }

    /**
     * Retrieves a translatable component for this translation key.
     *
     * @param fallback the fallback text to use if the translation is not found
     * @return the translatable component
     */
    public TranslatableComponent getComponent(final String fallback) {
        return Component.translatable(this, fallback);
    }

    @Override
    public String translationKey() {
        return getKey().asString();
    }
}
