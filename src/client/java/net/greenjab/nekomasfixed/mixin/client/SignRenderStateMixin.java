package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.target_access.SignAccess;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SignRenderState.class)
public class SignRenderStateMixin implements SignAccess {
    @Unique
    private boolean nekomasfixed$hideBackground = false;

    @Override
    public boolean nekomasfixed$isBackgroundHidden() {
        return nekomasfixed$hideBackground;
    }

    @Override
    public void nekomasfixed$setHideBackground(boolean hideBackground) {
        nekomasfixed$hideBackground = hideBackground;
    }
}
