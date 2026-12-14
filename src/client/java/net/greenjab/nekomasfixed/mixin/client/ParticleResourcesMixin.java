package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.registry.registries.ParticleRegistry;
import net.greenjab.nekomasfixed.render.other.NumberParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleResources.class)
public abstract class ParticleResourcesMixin {

    @Shadow private static <T extends ParticleOptions> void register(WritableRegistry<ParticleProvider<?>> registry, ParticleType<T> type, ParticleProvider<T> provider) {}

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void addNumberParticle(WritableRegistry<ParticleProvider<?>> registry, CallbackInfo ci) {
        register(registry, ParticleRegistry.NUMBER, new NumberParticle.Factory());
    }
}