package net.greenjab.nekomasfixed.util;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.equipment.Equippable;

public class HarnessHelper {

    public static Equippable ofHarness(HolderGetter.Provider registries, ModColors color) {
        return Equippable.builder(EquipmentSlot.BODY)
                .setEquipSound(SoundEvents.HARNESS_EQUIP)
                .setAsset(ModEquipmentAssets.HARNESS_FROM_MOD_COLOR.get(color))
                .setAllowedEntities(registries.getOrThrow(EntityTypeTags.CAN_EQUIP_HARNESS))
                .setEquipOnInteract(true)
                .setCanBeSheared(true)
                .setShearingSound(SoundEvents.HARNESS_UNEQUIP)
                .build();
    }
}