package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.registry.entity.BigBoat;
import net.greenjab.nekomasfixed.util.PotInteractions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {

    @Inject(method = "isServerControlledInventory", at = @At(value = "RETURN"), cancellable = true)
    private void bigBoatNoChestNormal(CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue()) {
            if (Minecraft.getInstance().player.getVehicle() instanceof BigBoat bigBoat) {
                cir.setReturnValue(bigBoat.hasChest());
            }
        }
    }

    @Inject(method = "performUseItemOn", at = @At("HEAD"), cancellable = true)
    private void predictInteractionResultAndAvoidPlacingBlocks(LocalPlayer player, InteractionHand hand, BlockHitResult hitResult, CallbackInfoReturnable<InteractionResult> cir) {
        InteractionResult result = PotInteractions.predictedResult(player, player.level(), player.getItemInHand(hand), hitResult);
        if (result != null) {
            cir.setReturnValue(result);
        }
    }
}