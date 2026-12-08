package de.pasuki.colorful_redstone_lamps.neoforge;

import de.pasuki.colorful_redstone_lamps.ColorfulRedstoneLamps;
import de.pasuki.colorful_redstone_lamps.registry.ModBlocks;
import de.pasuki.colorful_redstone_lamps.registry.ModCreativeTabs;
import de.pasuki.colorful_redstone_lamps.registry.ModItems;
import de.pasuki.colorful_redstone_lamps.registry.ModRegistry;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(ColorfulRedstoneLamps.MOD_ID)
public final class ColorfulRedstoneLampsNeoForge {
    public ColorfulRedstoneLampsNeoForge(IEventBus modBus) {
        register(modBus, Registries.BLOCK, ModBlocks.BLOCKS);
        register(modBus, Registries.ITEM, ModItems.ITEMS);
        DeferredRegister<CreativeModeTab> tabs = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ColorfulRedstoneLamps.MOD_ID);
        for (ModCreativeTabs.Tab tab : ModCreativeTabs.TABS) {
            tabs.register(tab.name(), () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, tab.column())
                    .icon(tab.icon())
                    .title(Component.translatable(tab.titleKey()))
                    .displayItems((_, output) -> tab.addItems(output::accept))
                    .build());
        }
        tabs.register(modBus);
    }

    private static <T> void register(IEventBus modBus, ResourceKey<Registry<T>> key, ModRegistry<T> content) {
        DeferredRegister<T> register = DeferredRegister.create(key, ColorfulRedstoneLamps.MOD_ID);
        content.registerAll(register::register);
        register.register(modBus);
    }
}
