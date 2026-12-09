package de.pasuki.colorful_redstone_lamps.fabric;

import de.pasuki.colorful_redstone_lamps.ColorfulRedstoneLamps;
import de.pasuki.colorful_redstone_lamps.registry.ModBlocks;
import de.pasuki.colorful_redstone_lamps.registry.ModCreativeTabs;
import de.pasuki.colorful_redstone_lamps.registry.ModItems;
import de.pasuki.colorful_redstone_lamps.registry.ModRegistry;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ColorfulRedstoneLampsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        // Blocks first, items and tabs are built from them.
        register(BuiltInRegistries.BLOCK, ModBlocks.BLOCKS);
        register(BuiltInRegistries.ITEM, ModItems.ITEMS);
        for (ModCreativeTabs.Tab tab : ModCreativeTabs.TABS) {
            Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                    Identifier.fromNamespaceAndPath(ColorfulRedstoneLamps.MOD_ID, tab.name()), CreativeModeTab.builder(CreativeModeTab.Row.TOP, tab.column())
                    .icon(tab.icon())
                    .title(Component.translatable(tab.titleKey()))
                    .displayItems((_, output) -> tab.addItems(output::accept))
                    .build());
        }
    }

    private static <T> void register(Registry<T> registry, ModRegistry<T> content) {
        content.registerAll((name, factory) -> Registry.register(registry,
                Identifier.fromNamespaceAndPath(ColorfulRedstoneLamps.MOD_ID, name), factory.get()));
    }
}
