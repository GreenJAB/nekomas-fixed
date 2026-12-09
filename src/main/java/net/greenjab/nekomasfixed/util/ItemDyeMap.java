package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import java.util.EnumMap;

public class ItemDyeMap {
    public static final EnumMap<DyeColor, Item> DYE = new EnumMap<>(DyeColor.class);
    public static final EnumMap<DyeColor, Item> BRUSH = new EnumMap<>(DyeColor.class);
    public static final EnumMap<DyeColor, Item> CUSHIONS = new EnumMap<>(DyeColor.class);

    static {
        DYE.put(DyeColor.WHITE, Items.WOOL.white());
        DYE.put(DyeColor.ORANGE, Items.WOOL.orange());
        DYE.put(DyeColor.MAGENTA, Items.WOOL.magenta());
        DYE.put(DyeColor.LIGHT_BLUE, Items.WOOL.lightBlue());
        DYE.put(DyeColor.YELLOW, Items.WOOL.yellow());
        DYE.put(DyeColor.LIME, Items.WOOL.lime());
        DYE.put(DyeColor.PINK, Items.WOOL.pink());
        DYE.put(DyeColor.GRAY, Items.WOOL.gray());
        DYE.put(DyeColor.LIGHT_GRAY, Items.WOOL.lightGray());
        DYE.put(DyeColor.CYAN, Items.WOOL.cyan());
        DYE.put(DyeColor.PURPLE, Items.WOOL.purple());
        DYE.put(DyeColor.BLUE, Items.WOOL.blue());
        DYE.put(DyeColor.BROWN, Items.WOOL.brown());
        DYE.put(DyeColor.GREEN, Items.WOOL.green());
        DYE.put(DyeColor.RED, Items.WOOL.red());
        DYE.put(DyeColor.BLACK, Items.WOOL.black());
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

        CUSHIONS.put(DyeColor.WHITE, Items.CUSHION.white());
        CUSHIONS.put(DyeColor.ORANGE, Items.CUSHION.orange());
        CUSHIONS.put(DyeColor.MAGENTA, Items.CUSHION.magenta());
        CUSHIONS.put(DyeColor.LIGHT_BLUE, Items.CUSHION.lightBlue());
        CUSHIONS.put(DyeColor.YELLOW, Items.CUSHION.yellow());
        CUSHIONS.put(DyeColor.LIME, Items.CUSHION.lime());
        CUSHIONS.put(DyeColor.PINK, Items.CUSHION.pink());
        CUSHIONS.put(DyeColor.GRAY, Items.CUSHION.gray());
        CUSHIONS.put(DyeColor.LIGHT_GRAY, Items.CUSHION.lightGray());
        CUSHIONS.put(DyeColor.CYAN, Items.CUSHION.cyan());
        CUSHIONS.put(DyeColor.PURPLE, Items.CUSHION.purple());
        CUSHIONS.put(DyeColor.BLUE, Items.CUSHION.blue());
        CUSHIONS.put(DyeColor.BROWN, Items.CUSHION.brown());
        CUSHIONS.put(DyeColor.GREEN, Items.CUSHION.green());
        CUSHIONS.put(DyeColor.RED, Items.CUSHION.red());
        CUSHIONS.put(DyeColor.BLACK, Items.CUSHION.black());
        CUSHIONS.put(ExtraDyes.AMBER, ItemRegistry.AMBER_CUSHION);
        CUSHIONS.put(ExtraDyes.AQUA, ItemRegistry.AQUA_CUSHION);
        CUSHIONS.put(ExtraDyes.INDIGO, ItemRegistry.INDIGO_CUSHION);
        CUSHIONS.put(ExtraDyes.MAROON, ItemRegistry.MAROON_CUSHION);
    }
}
