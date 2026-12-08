package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.util.ModColors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.MapColor;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Mixin(DyeColor.class)
public class DyeColorMixin {
    @Shadow
    @Mutable
    @Final
    private static DyeColor[] $VALUES;

    @Invoker("<init>")
    public static DyeColor create(String enumName, int ordinal, int id, String name, int textureDiffuseColor, MapColor mapColor, int fireworkColor, int textColor) {
        throw new AssertionError();
    }

    @Inject(method = "<clinit>", at = @At(value = "FIELD", target = "Lnet/minecraft/world/item/DyeColor;$VALUES:[Lnet/minecraft/world/item/DyeColor;", shift = At.Shift.AFTER))
    private static void addAncientColors(CallbackInfo ci) {
        List<DyeColor> colors = new ArrayList<>(Arrays.asList($VALUES));
        for (ModColors color : ModColors.VALUES) {
            int id = colors.size();
            colors.add(create(color.getName().toUpperCase(Locale.ROOT), id, id, color.getName(), color.getColor(), color.getMapColor(), color.getColor(), color.getColor()));
        }
        $VALUES = colors.toArray(new DyeColor[0]);
    }
}
