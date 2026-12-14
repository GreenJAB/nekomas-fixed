package net.greenjab.nekomasfixed.registries;

import net.greenjab.nekomasfixed.registry.registries.BlockEntityTypeRegistry;
import net.greenjab.nekomasfixed.render.block.entity.*;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;

public class BlockEntityRendererRegistry {

    public static void registerBlockEntityRenderer() {
        System.out.println("register BlockEntityRenderer");
        WritableRegistry<BlockEntityRendererProvider<?, ?>> registry = (WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.CLAM_BLOCK_ENTITY, ClamBlockEntityRenderer::new);
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.CLOCK_BLOCK_ENTITY, ClockBlockEntityRenderer::new);
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.CORRUPTED_BEACON_BLOCK_ENTITY, context -> new BeaconRenderer<>()); // Reuses the existing BeaconRenderer for the beam
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.ENDERMAN_HEAD_BLOCK_ENTITY, EndermanHeadBlockEntityRenderer::new);
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.HOLLOW_LOG_BLOCK_ENTITY, HollowLogBlockEntityRenderer::new);
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.SOUP_CAULDRON_BLOCK_ENTITY,SoupCauldronBlockEntityRenderer::new);
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.STACKED_CAKE_BLOCK_ENTITY,StackedCakeBlockEntityRenderer::new);
        BlockEntityRenderers.register(registry, BlockEntityTypeRegistry.TERRACOTTA_DECORATED_POT_BLOCK_ENTITY, TerracottaDecoratedPotBlockEntityRenderer::new);
    }
}
