package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.target_access.ItemFrameAccess;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemFrameRenderState.class)
public class ItemFrameRenderStateMixin implements ItemFrameAccess {
    @Unique
    public boolean nekomasfixed$clear;

    @Override
    public boolean nekomasfixed$isClear() {
        return nekomasfixed$clear;
    }

    @Override
    public void nekomasfixed$setClear(boolean clear) {
        nekomasfixed$clear = clear;
    }
}
