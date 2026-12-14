package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.item.DyedBrushItem;
import net.greenjab.nekomasfixed.registry.other.DyedBrushBehaviour;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(DispenserBlock.class)
public abstract class DispenserBlockMixin {

    @Inject(method = "getDispenseMethods", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$dyedBrushDispenseBehavior(ServerLevel level, ItemStack itemStack, CallbackInfoReturnable<List<DispenseBehavior>> cir) {
        if (itemStack.getItem() instanceof DyedBrushItem) {
            cir.setReturnValue(List.of(DyedBrushBehaviour.INSTANCE));
        }
    }
}
