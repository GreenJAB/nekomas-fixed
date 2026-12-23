package net.greenjab.nekomasfixed.registry.entity;

import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.registry.registries.SoundRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ClearItemFrameEntity extends ItemFrame {
    public ClearItemFrameEntity(EntityType<? extends ItemFrame> entityType, Level world) {
        super(entityType, world);
    }

    public ClearItemFrameEntity(Level world, BlockPos blockPos, Direction direction) {
        super(EntityTypeRegistry.CLEAR_ITEM_FRAME, world, blockPos, direction);
    }

    public void setItem(ItemStack value, boolean update) {
        this.setInvisible(!value.isEmpty());
        super.setItem(value, update);
    }

    public SoundEvent getRemoveItemSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_REMOVE_ITEM;
    }

    public SoundEvent getBreakSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_BREAK;
    }

    public SoundEvent getPlaceSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_PLACE;
    }

    public SoundEvent getAddItemSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_ADD_ITEM;
    }

    public SoundEvent getRotateItemSound() {
        return SoundRegistry.ENTITY_CLEAR_ITEM_FRAME_ROTATE_ITEM;
    }

    protected ItemStack getFrameItemStack() {
        return new ItemStack(ItemRegistry.CLEAR_ITEM_FRAME);
    }
}

