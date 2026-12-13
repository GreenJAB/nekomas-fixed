package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.util.CustomDyePick;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.ColorCollection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ColorCollection.class)
public abstract class ColorCollectionMixin<T> {

    @SuppressWarnings("unchecked")
    @Inject(method = "pick", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$pickCustomColor(DyeColor color, CallbackInfoReturnable<T> cir) {
        if (color.getId() >= 16) {
            ColorCollection<T> self = (ColorCollection<T>) (Object) this;
            T picked = CustomDyePick.pick(self, color);
            cir.setReturnValue(picked != null ? picked : self.white());
        }
    }
}