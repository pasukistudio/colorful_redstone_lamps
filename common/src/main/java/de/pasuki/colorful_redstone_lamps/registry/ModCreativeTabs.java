package de.pasuki.colorful_redstone_lamps.registry;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** What the creative tabs contain, each loader turns these into real tabs. */
public final class ModCreativeTabs {
    private ModCreativeTabs() {}

    /** A visual palette: neutral shades first, then a warm-to-cool color gradient. */
    private static final List<DyeColor> COLOR_ORDER = List.of(
            DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK,
            DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW,
            DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE,
            DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK
    );

    public record Tab(String name, String titleKey, int column, Supplier<ItemStack> icon,
                      List<Map<DyeColor, ModRegistry.Entry<Item>>> groups) {
        public void addItems(Consumer<ItemLike> output) {
            for (var items : groups) {
                for (DyeColor color : COLOR_ORDER) {
                    ModRegistry.Entry<Item> item = items.get(color);
                    if (item != null) {
                        output.accept(item.get());
                    }
                }
            }
        }
    }

    public static final List<Tab> TABS = List.of(
            new Tab("0_normal_lamps", "itemGroup.colorful_redstone_lamps.normal_lamps", 0,
                    () -> new ItemStack(ModItems.LAMP_ITEMS.get(DyeColor.RED).get()),
                    List.of(ModItems.LAMP_ITEMS, ModItems.LAMP_PANEL_ITEMS, ModItems.LAMP_SLAB_ITEMS, ModItems.LAMP_STAIR_ITEMS)),
            new Tab("1_inverted_lamps", "itemGroup.colorful_redstone_lamps.inverted_lamps", 1,
                    () -> new ItemStack(ModItems.INVERTED_LAMP_ITEMS.get(DyeColor.RED).get()),
                    List.of(ModItems.INVERTED_LAMP_ITEMS, ModItems.INVERTED_LAMP_PANEL_ITEMS,
                            ModItems.INVERTED_LAMP_SLAB_ITEMS, ModItems.INVERTED_LAMP_STAIR_ITEMS))
    );
}
