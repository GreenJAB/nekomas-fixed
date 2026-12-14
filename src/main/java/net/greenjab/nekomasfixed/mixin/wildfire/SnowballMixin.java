package net.greenjab.nekomasfixed.mixin.wildfire;

import net.greenjab.nekomasfixed.registry.entity.WildFire.WildfireEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Snowball.class)
public class SnowballMixin {
    @Inject(method = "getDamage", at = @At("HEAD"), cancellable = true)
    private void snowballWildfireAttack(EntityHitResult hitResult, CallbackInfoReturnable<Integer> cir) {
        if (hitResult.getEntity() instanceof WildfireEntity) {
            cir.setReturnValue(3);
        }
    }
}
