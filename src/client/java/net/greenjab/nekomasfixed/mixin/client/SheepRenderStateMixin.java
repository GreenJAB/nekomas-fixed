package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.target_access.SheepAccess;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SheepRenderState.class)
public abstract class SheepRenderStateMixin implements SheepAccess {
    @Unique
    private boolean spottedState;

    @Unique
    public boolean nekomasfixed$glowing = false;

    @Override
    public boolean nekomasfixed$isSpotted() {
        return this.spottedState;
    }

    @Override
    public void nekomasfixed$setSpotted(boolean spotted) {
        this.spottedState = spotted;
    }

    @Override
    public boolean nekomasfixed$isGlowing() {
        return nekomasfixed$glowing;
    }

    @Override
    public void nekomasfixed$setGlowing(boolean glowing) {
        nekomasfixed$glowing = glowing;
    }
}