package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.EnumMap;
import java.util.Map;

public class EctolumItemDyeMap {
    //TODO To be merged with ItemDyeMap after AllDyes -> ExtraDyes change
    public static final EnumMap<DyeColor, Item> DYE = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, Item> BRUSH = new EnumMap<>(DyeColor.class);

    static {
        DYE.put(DyeColor.WHITE, Items.WHITE_DYE);
        DYE.put(DyeColor.ORANGE, Items.ORANGE_DYE);
        DYE.put(DyeColor.MAGENTA, Items.MAGENTA_DYE);
        DYE.put(DyeColor.LIGHT_BLUE, Items.LIGHT_BLUE_DYE);
        DYE.put(DyeColor.YELLOW, Items.YELLOW_DYE);
        DYE.put(DyeColor.LIME, Items.LIME_DYE);
        DYE.put(DyeColor.PINK, Items.PINK_DYE);
        DYE.put(DyeColor.GRAY, Items.GRAY_DYE);
        DYE.put(DyeColor.LIGHT_GRAY, Items.LIGHT_GRAY_DYE);
        DYE.put(DyeColor.CYAN, Items.CYAN_DYE);
        DYE.put(DyeColor.PURPLE, Items.PURPLE_DYE);
        DYE.put(DyeColor.BLUE, Items.BLUE_DYE);
        DYE.put(DyeColor.BROWN, Items.BROWN_DYE);
        DYE.put(DyeColor.GREEN, Items.GREEN_DYE);
        DYE.put(DyeColor.RED, Items.RED_DYE);
        DYE.put(DyeColor.BLACK, Items.BLACK_DYE);
        DYE.put(ExtraDyes.AMBER, ItemRegistry.AMBER_DYE);
        DYE.put(ExtraDyes.AQUA, ItemRegistry.AQUA_DYE);
        DYE.put(ExtraDyes.INDIGO, ItemRegistry.INDIGO_DYE);
        DYE.put(ExtraDyes.MAROON, ItemRegistry.MAROON_DYE);

        BRUSH.put(DyeColor.WHITE, ItemRegistry.WHITE_DYED_BRUSH);
        BRUSH.put(DyeColor.ORANGE, ItemRegistry.ORANGE_DYED_BRUSH);
        BRUSH.put(DyeColor.MAGENTA, ItemRegistry.MAGENTA_DYED_BRUSH);
        BRUSH.put(DyeColor.LIGHT_BLUE, ItemRegistry.LIGHT_BLUE_DYED_BRUSH);
        BRUSH.put(DyeColor.YELLOW, ItemRegistry.YELLOW_DYED_BRUSH);
        BRUSH.put(DyeColor.LIME, ItemRegistry.LIME_DYED_BRUSH);
        BRUSH.put(DyeColor.PINK, ItemRegistry.PINK_DYED_BRUSH);
        BRUSH.put(DyeColor.GRAY, ItemRegistry.GRAY_DYED_BRUSH);
        BRUSH.put(DyeColor.LIGHT_GRAY, ItemRegistry.LIGHT_GRAY_DYED_BRUSH);
        BRUSH.put(DyeColor.CYAN, ItemRegistry.CYAN_DYED_BRUSH);
        BRUSH.put(DyeColor.PURPLE, ItemRegistry.PURPLE_DYED_BRUSH);
        BRUSH.put(DyeColor.BLUE, ItemRegistry.BLUE_DYED_BRUSH);
        BRUSH.put(DyeColor.BROWN, ItemRegistry.BROWN_DYED_BRUSH);
        BRUSH.put(DyeColor.GREEN, ItemRegistry.GREEN_DYED_BRUSH);
        BRUSH.put(DyeColor.RED, ItemRegistry.RED_DYED_BRUSH);
        BRUSH.put(DyeColor.BLACK, ItemRegistry.BLACK_DYED_BRUSH);
        BRUSH.put(ExtraDyes.AMBER, ItemRegistry.AMBER_DYED_BRUSH);
        BRUSH.put(ExtraDyes.AQUA, ItemRegistry.AQUA_DYED_BRUSH);
        BRUSH.put(ExtraDyes.INDIGO, ItemRegistry.INDIGO_DYED_BRUSH);
        BRUSH.put(ExtraDyes.MAROON, ItemRegistry.MAROON_DYED_BRUSH);
    }
}
