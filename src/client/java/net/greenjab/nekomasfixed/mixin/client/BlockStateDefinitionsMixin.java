package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.greenjab.nekomasfixed.util.MixinGlobals;
import net.minecraft.client.resources.model.BlockStateDefinitions;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.function.Function;

@Mixin(BlockStateDefinitions.class)
public abstract class BlockStateDefinitionsMixin {

    @Shadow
    private static StateDefinition<Block, BlockState> createItemFrameFakeState() {
        return null;
    }

    static {
        MixinGlobals.CLEAR_ITEM_FRAME = BlockStateDefinitionsMixin.createItemFrameFakeState();
    }

    @Inject(method = "definitionLocationToBlockStateMapper", at = @At("TAIL"))
    private static void createIdToManagerMapper(CallbackInfoReturnable<Function<Identifier, StateDefinition<Block, BlockState>>> cir, @Local(name = "result") Map<Identifier, StateDefinition<Block, BlockState>> map) {
        map.put(MixinGlobals.CLEAR_ITEM_FRAME_ID, MixinGlobals.CLEAR_ITEM_FRAME);
    }

    @ModifyExpressionValue(
            method = "getItemFrameFakeState",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/resources/model/BlockStateDefinitions;ITEM_FRAME_FAKE_DEFINITION:Lnet/minecraft/world/level/block/state/StateDefinition;",
                    opcode = Opcodes.GETSTATIC))
    private static StateDefinition<Block, BlockState> swapWithClearItemFrame(StateDefinition<Block, BlockState> original) {
        return MixinGlobals.storedClearFlag ? MixinGlobals.CLEAR_ITEM_FRAME : original;
    }
}
