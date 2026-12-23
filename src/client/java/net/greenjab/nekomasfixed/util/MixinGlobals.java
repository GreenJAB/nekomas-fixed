package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.other.BannerEffects;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

/**
 * For storing temporary values between mixins
 */
public class MixinGlobals {
    public static StateDefinition<Block, BlockState> CLEAR_ITEM_FRAME;
    public static final Identifier CLEAR_ITEM_FRAME_ID = NekomasFixed.id("clear_item_frame");

    public static BannerEffects storedBannerEffects = BannerEffects.EMPTY;
    public static boolean storedClearFlag;
}
