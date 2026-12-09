package net.greenjab.nekomasfixed.util;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import java.util.Map;

public class ModEquipmentAssets {

    public static final ResourceKey<EquipmentAsset> AMBER_HARNESS =
            ResourceKey.create(EquipmentAssets.ROOT_ID,
                    NekomasFixed.id("amber_harness"));

    public static final ResourceKey<EquipmentAsset> AQUA_HARNESS =
            ResourceKey.create(EquipmentAssets.ROOT_ID,
                    NekomasFixed.id("aqua_harness"));

    public static final ResourceKey<EquipmentAsset> INDIGO_HARNESS =
            ResourceKey.create(EquipmentAssets.ROOT_ID,
                    NekomasFixed.id("indigo_harness"));

    public static final ResourceKey<EquipmentAsset> MAROON_HARNESS =
            ResourceKey.create(EquipmentAssets.ROOT_ID,
                    NekomasFixed.id("maroon_harness"));

    public static final Map<DyeColor, ResourceKey<EquipmentAsset>> HARNESS_FROM_MOD_COLOR = Map.of(
            ExtraDyes.AMBER, AMBER_HARNESS,
            ExtraDyes.AQUA, AQUA_HARNESS,
            ExtraDyes.INDIGO, INDIGO_HARNESS,
            ExtraDyes.MAROON, MAROON_HARNESS
    );
}