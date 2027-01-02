package de.juyas.advancedfishing;

import de.juyas.advancedfishing.api.rod.FishingRodEnchantment;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.bootstrap.PluginProviderContext;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.data.EnchantmentRegistryEntry;
import io.papermc.paper.registry.event.RegistryComposeEvent;
import io.papermc.paper.registry.event.RegistryEvents;
import io.papermc.paper.registry.keys.EnchantmentKeys;
import io.papermc.paper.registry.keys.tags.ItemTypeTagKeys;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Bootstraps the AdvancedFishing plugin.
 */
public final class AdvancedFishingBootstrap implements PluginBootstrap {

    /**
     * Creates the bootstrapper.
     */
    public AdvancedFishingBootstrap() {
    }

    @Override
    public void bootstrap(final BootstrapContext context) {
        context.getLifecycleManager().registerEventHandler(RegistryEvents.compose(RegistryKey.ENCHANTMENT),
                event -> FishingRodEnchantment.getValues()
                        .forEach(fishingRodEnchantment -> buildRodEnchantment(fishingRodEnchantment, event)));
    }

    private void buildRodEnchantment(final FishingRodEnchantment rodEnchantment, final RegistryComposeEvent<Enchantment, EnchantmentRegistryEntry.Builder> event) {
        event.registry().register(EnchantmentKeys.create(rodEnchantment.key()), rodEnchantment.getEnchantmentRegistrationConsumer()
                .andThen(builder -> builder.supportedItems(event.getOrCreateTag(ItemTypeTagKeys.ENCHANTABLE_FISHING))
                        .activeSlots(EquipmentSlotGroup.MAINHAND, EquipmentSlotGroup.OFFHAND)));
    }

    @Override
    public JavaPlugin createPlugin(final PluginProviderContext context) {
        return new AdvancedFishingPlugin(context.getLogger());
    }

}
