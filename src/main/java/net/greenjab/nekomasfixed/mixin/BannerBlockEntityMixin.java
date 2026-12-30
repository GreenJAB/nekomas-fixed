package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.other.BannerEffects;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.target_access.BannerAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerBlockEntity.class)
public class BannerBlockEntityMixin extends BlockEntity implements BannerAccess {
	@Unique
	private BannerEffects nekomasfixed$effects = BannerEffects.EMPTY;

	public BannerBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	@Override
	public BannerEffects nekomasfixed$getBannerEffects() {
		return nekomasfixed$effects;
	}

	@Override
	public void nekomasfixed$setBannerEffects(BannerEffects effects) {
		nekomasfixed$effects = effects;
	}

	@Inject(at = @At("HEAD"), method = "saveAdditional")
	private void writeData(ValueOutput output, CallbackInfo ci) {
		if (nekomasfixed$effects.isGlowing()) {
			output.putBoolean("nekomasfixed.glowing", true);
		}
		if (nekomasfixed$effects.isBackgroundHidden()) {
			output.putBoolean("nekomasfixed.hide_background", true);
		}
	}

	@Inject(at = @At("HEAD"), method = "loadAdditional")
	private void readData(ValueInput input, CallbackInfo ci) {
		nekomasfixed$effects = new BannerEffects(
				input.getBooleanOr("nekomasfixed.glowing", false),
				input.getBooleanOr("nekomasfixed.hide_background", false)
		);
	}

	@Inject(at = @At("TAIL"), method = "applyImplicitComponents")
	private void readComponents(DataComponentGetter components, CallbackInfo ci) {
		nekomasfixed$effects = components.getOrDefault(ComponentRegistry.BANNER_EFFECTS, BannerEffects.EMPTY);
	}

	@Inject(at = @At("TAIL"), method = "collectImplicitComponents")
	private void addComponents(DataComponentMap.Builder components, CallbackInfo ci) {
		components.set(ComponentRegistry.BANNER_EFFECTS, nekomasfixed$getBannerEffects());
	}

	@Inject(at = @At("TAIL"), method = "removeComponentsFromTag")
	private void removeFromCopiedStackData(ValueOutput output, CallbackInfo ci) {
		output.discard("nekomasfixed.glowing");
		output.discard("nekomasfixed.hide_background");
	}
}