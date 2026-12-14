package net.greenjab.nekomasfixed.mixin.client;

import com.mojang.serialization.MapCodec;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.render.block.item.TerracottaDecoratedPotSpecialRenderer;
import net.greenjab.nekomasfixed.render.entity.WildfireShieldModelRenderer;
import net.greenjab.nekomasfixed.render.entity.WildfireTridentModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpecialModelRenderers.class)
public abstract class SpecialModelRenderersMixin {

    @Inject(method="bootstrap", at = @At("HEAD"))
    private static void specialRendering(WritableRegistry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> registry, CallbackInfo ci) {
        Registry.register(registry, NekomasFixed.id("wildfire_trident"), WildfireTridentModelRenderer.Unbaked.CODEC);
        Registry.register(registry, NekomasFixed.id("wildfire_shield"), WildfireShieldModelRenderer.Unbaked.CODEC);
        Registry.register(registry, NekomasFixed.id("terracotta_decorated_pot"), TerracottaDecoratedPotSpecialRenderer.Unbaked.MAP_CODEC);
    }
}
