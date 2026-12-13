package net.greenjab.nekomasfixed.mixin.client.render;

import net.greenjab.nekomasfixed.util.SpottedRenderStateAccess;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SheepRenderState.class)
public abstract class SheepRenderStateMixin implements SpottedRenderStateAccess {
    @Unique
    private boolean spottedState;

    @Override
    public boolean nekomasfixed$isSpottedState() {
        return this.spottedState;
    }

    @Override
    public void nekomasfixed$setSpottedState(boolean spotted) {
        this.spottedState = spotted;
    }
}