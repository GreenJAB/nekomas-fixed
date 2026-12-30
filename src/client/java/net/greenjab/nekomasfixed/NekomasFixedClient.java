package net.greenjab.nekomasfixed;

import net.greenjab.nekomasfixed.registries.ModModelModifier;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ExtraModelKey;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.SimpleUnbakedExtraModel;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.greenjab.nekomasfixed.registries.*;
import net.greenjab.nekomasfixed.registry.block.cauldron.SoupCauldronBlock;
import net.greenjab.nekomasfixed.registry.block.entity.SoupCauldronBlockEntity;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.screen.KilnScreen;
import net.greenjab.nekomasfixed.registry.registries.ScreenHandlerRegistry;
import net.greenjab.nekomasfixed.screen.PyrotechnicsTableScreen;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class NekomasFixedClient implements ClientModInitializer {

	public static final int GLOW_STRENGTH = 15728880;

	@Override
	public void onInitializeClient() {
		BlockEntityRendererRegistry.registerBlockEntityRenderer();
		ModEntityRendererRegistry.registerEntityRenderer();
		ModEntityLayerRegistry.registerEntityModelLayer();
		TextureRegistry.registerTextureRegistry();

		ClientSyncHandler.init();

		MenuScreens.register(ScreenHandlerRegistry.KILN_SCREEN_HANDLER, KilnScreen::new);
		MenuScreens.register(ScreenHandlerRegistry.PYROTECHNICS_TABLE_HANDLER, PyrotechnicsTableScreen::new);

		BlockColorRegistry.register(List.of(soup()), BlockRegistry.SOUP_CAULDRON);

		ModelLoadingPlugin.register(context -> context.addModel(
				ExtraModelKey.create(() -> "clear_item_frame"),
				SimpleUnbakedExtraModel.blockStateModel(NekomasFixed.id("block/clear_item_frame"))
		));
		ModelLoadingPlugin.register(context -> context.addModel(
				ExtraModelKey.create(() -> "clear_item_frame_map"),
				SimpleUnbakedExtraModel.blockStateModel(NekomasFixed.id("block/clear_item_frame_map"))
		));
		ModelLoadingPlugin.register(new ModModelModifier());
	}

	public static BlockTintSource soup() {
		return new BlockTintSource() {
			@Override
			public int color(final @NonNull BlockState state) {
				return -1;
			}

			@Override
			public int colorInWorld(final @NonNull BlockState state, final @NonNull BlockAndTintGetter level, final @NonNull BlockPos pos) {
				if (level.getBlockEntity(pos) instanceof SoupCauldronBlockEntity soupCauldronBlockEntity){
					float f = soupCauldronBlockEntity.getOpenNess(0);
					int s = SoupCauldronBlock.blendFoodColors(soupCauldronBlockEntity.getInputs());
					int w = BiomeColors.getAverageWaterColor(level, pos);
					return ((int)(f*(s >> 16 & 255)+(1-f)*(w >> 16 & 255)) << 16)
							| ((int)(f*(s >> 8 & 255)+(1-f)*(w >> 8 & 255)) << 8)
							| (int)(f*(s & 255)+(1-f)*(w & 255))-(int)Math.pow(2,24);
				} else return BiomeColors.getAverageWaterColor(level, pos);
			}
		};
	}
}