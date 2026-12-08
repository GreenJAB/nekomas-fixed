package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShulkerBoxBlock.class)
public class ShulkerBoxBlockMixin {
    @Inject(method = "getBlockByColor", at = @At("HEAD"), cancellable = true)
    private static void ancientShulkerBoxes(DyeColor color, CallbackInfoReturnable<Block> cir) {
        if (color == null || color.getId() < 16) return;
        ResourceLocation id = NekomasFixed.id(color.getName() + "_shulker_box");
        cir.setReturnValue(BuiltInRegistries.ITEM.containsKey(id) ? BuiltInRegistries.BLOCK.get(id) : Blocks.SHULKER_BOX);
    }
}
