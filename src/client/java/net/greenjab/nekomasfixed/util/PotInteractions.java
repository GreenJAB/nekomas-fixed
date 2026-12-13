package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.registry.block.TerracottaDecoratedPotBlock;
import net.greenjab.nekomasfixed.registry.block.entity.TerracottaDecoratedPotBlockEntity;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public final class PotInteractions {
    //just a helper class to prevent block-placement while shift-r clicking
    private PotInteractions() {
    }

    public static @Nullable InteractionResult predictedResult(Player player, Level level, ItemStack stack, BlockHitResult hit) {
        if (stack.isEmpty()) return null;

        BlockPos pos = hit.getBlockPos();
        if (!(level.getBlockEntity(pos) instanceof TerracottaDecoratedPotBlockEntity pot)) return null;

        BlockState state = level.getBlockState(pos);
        Direction hitDir = hit.getDirection();

        if (stack.getItem() instanceof BlockItem blockItem && player.isCrouching()
                && blockItem.getBlock().defaultBlockState().is(ModTags.CAN_BECOME_POT_FACE)) {
            PotFaceDecoration newFace = new PotFaceDecoration(Optional.of(blockItem.getBlock().defaultBlockState()));
            if (!pot.getPotFace().equals(newFace)) {
                return InteractionResult.SUCCESS;
            }
        }

        if (stack.is(ModTags.CAN_BE_ENGRAVED) && !TerracottaDecoratedPotBlock.isEmptySide(hitDir, pot, state)) {
            Direction facing = state.getValue(TerracottaDecoratedPotBlock.HORIZONTAL_FACING);
            Item engraved = pot.getEngravingDecorations().getItemEngravedAt(hitDir, facing);

            if (engraved != Items.AIR && engraved == stack.getItem()) {
                return InteractionResult.FAIL;
            }
            if (hitDir.getAxis().isHorizontal() && player.isCrouching()) {
                return InteractionResult.SUCCESS;
            }
        }

        return null;
    }
}