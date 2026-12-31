package de.juyas.advancedfishing.api.rod;

import de.juyas.advancedfishing.api.FishingConstants;
import de.juyas.advancedfishing.api.FishingTranslation;
import io.papermc.paper.registry.data.EnchantmentRegistryEntry;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.Keyed;
import net.kyori.adventure.text.Component;

import java.util.EnumSet;
import java.util.Set;
import java.util.function.Consumer;

/**
 * Represents an enchantment that can be applied to fishing rods.
 */
public enum FishingRodEnchantment implements Keyed {

    /**
     * Represents an enchantment that increases the chance to catch more treasures.
     */
    LUCK_OF_THE_SEA(Key.key(Key.MINECRAFT_NAMESPACE, "luck_of_the_sea")),

    /**
     * Represents an enchantment that reduces the time it takes to catch fish.
     */
    LURE(Key.key(Key.MINECRAFT_NAMESPACE, "lure")),

    /**
     * Represents an enchantment that increases the durability of the fishing rod.
     */
    DURABILITY(Key.key(Key.MINECRAFT_NAMESPACE, "durability")),

    /**
     * Represents an enchantment that repairs the fishing rod with experience gain.
     */
    MENDING(Key.key(Key.MINECRAFT_NAMESPACE, "mending")),

    /**
     * Represents an enchantment that provides more detailed information based on the enchantment level.
     */
    SKILLED_EYE(Key.key(FishingConstants.PLUGIN_NAMESPACE, "skilled_eye"),
            FishingTranslation.ENCHANT_SKILLED_EYE.getComponent("Skilled Eye"), 3, 1),

    /**
     * Represents an enchantment that provides special deep-sea fishes and changes the trash drops depending on water depth.
     */
    DEEP_SEA_BLESSING(Key.key(FishingConstants.PLUGIN_NAMESPACE, "deep_sea_blessing"),
            FishingTranslation.ENCHANT_DEEP_SEA_BLESSING.getComponent("Blessing of the Deep Sea"), 3, 1),

    /**
     * Represents an enchantment that provides a chance to catch double the amount of fish (only fish) with a single catch.
     */
    MASTER_FISHERMAN(Key.key(FishingConstants.PLUGIN_NAMESPACE, "master_fisherman"),
            FishingTranslation.ENCHANT_MASTER_FISHERMAN.getComponent("Master Fisherman"), 1, 5);

    /**
     * The set of all available enchantments.
     */
    private static final Set<FishingRodEnchantment> VALUES;

    static {
        VALUES = EnumSet.allOf(FishingRodEnchantment.class);
    }

    /**
     * The identifier of the enchantment.
     */
    private final Key identifier;

    /**
     * The builder consumer for the enchantment registration.
     */
    private final Consumer<EnchantmentRegistryEntry.Builder> builderConsumer;

    FishingRodEnchantment(final Key identifier) {
        this.identifier = identifier;
        this.builderConsumer = _ -> {
        };
    }

    FishingRodEnchantment(final Key identifier, final Component display, final int maxLevel, final int anvilCost) {
        this.identifier = identifier;
        this.builderConsumer = builder -> builder.description(display).anvilCost(anvilCost).maxLevel(maxLevel);
    }

    /**
     * Returns all available enchantments.
     *
     * @return all available enchantments
     */
    public static Set<FishingRodEnchantment> getValues() {
        return VALUES;
    }

    @Override
    public Key key() {
        return identifier;
    }

    /**
     * Returns the builder consumer for the enchantment registration.
     *
     * @return the builder consumer
     */
    public Consumer<EnchantmentRegistryEntry.Builder> getEnchantmentRegistrationConsumer() {
        return builderConsumer;
    }
}
