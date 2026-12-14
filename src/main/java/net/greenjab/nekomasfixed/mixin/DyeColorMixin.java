package net.greenjab.nekomasfixed.mixin;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.MapColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = DyeColor.class, priority = 1)
public enum DyeColorMixin {
    //plz don't touch anything in this class (I and green jab can) - its a very sensitive class

    AMBER(16, "amber"),
    AQUA(17, "aqua"),
    INDIGO(18, "indigo"),
    MAROON(19, "maroon");

    private DyeColorMixin(
            final int id,
            final String name
    ) {

    }

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void nekomasfixed$addCustomColors(CallbackInfo ci) {
        System.out.println("[NekomasFixed] DyeColorMixin applied! Adding custom colors...");

    }
}