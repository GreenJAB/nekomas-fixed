package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.target_access.SignAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SignBlockEntity.class)
public class SignBlockEntityMixin extends BlockEntity implements SignAccess {

	@Unique
	private boolean nekomasfixed$hideBackground = false;

	public SignBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	@Inject(at = @At("HEAD"), method = "saveAdditional")
	private void writeData(ValueOutput output, CallbackInfo ci) {
		if (this.nekomasfixed$hideBackground) output.putBoolean("nekomasfixed.hide_background", true);
	}

	@Inject(at = @At("HEAD"), method = "loadAdditional")
	private void readData(ValueInput input, CallbackInfo ci) {
		nekomasfixed$hideBackground = input.getBooleanOr("nekomasfixed.hide_background", false);
	}

	@Override
	public boolean nekomasfixed$isBackgroundHidden() {
		return nekomasfixed$hideBackground;
	}

	@Override
	public void nekomasfixed$setHideBackground(boolean hideBackground) {
		nekomasfixed$hideBackground = hideBackground;
		setChanged();
	}

}