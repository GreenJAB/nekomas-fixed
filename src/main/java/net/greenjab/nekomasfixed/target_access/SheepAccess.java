package net.greenjab.nekomasfixed.target_access;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.greenjab.nekomasfixed.util.EctolumBlockDyeMap;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.Map;

public interface SheepAccess {
    boolean nekomasfixed$isSpotted();
    void nekomasfixed$setSpotted(boolean spotted);
    boolean nekomasfixed$isGlowing();
    void nekomasfixed$setGlowing(boolean glowing);

    default ItemStack nekomasfixed$getWool(ItemStack original) {
        final BiMap<Block, DyeColor> WOOL_TO_COLOR = HashBiMap.create(EctolumBlockDyeMap.WOOL).inverse();

        if (original.is(ItemTags.WOOL)) {
            DyeColor color = WOOL_TO_COLOR.get(Block.byItem(original.getItem()));
            Map<DyeColor, Block> map;
            if (nekomasfixed$isSpotted()) {
                if (nekomasfixed$isGlowing()) map = EctolumBlockDyeMap.GLOWING_SPOTTED_WOOL;
                else map = EctolumBlockDyeMap.SPOTTED_WOOL;
            } else {
                if (nekomasfixed$isGlowing()) map = EctolumBlockDyeMap.GLOWING_WOOL;
                else map = EctolumBlockDyeMap.WOOL;
            }
            return original.transmuteCopy(map.get(color));
        }
        return original;
    }
}