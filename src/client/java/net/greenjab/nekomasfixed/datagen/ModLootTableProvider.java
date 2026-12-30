package net.greenjab.nekomasfixed.datagen;

import net.greenjab.nekomasfixed.util.EctolumBlockDyeMap;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.properties.BedPart;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {
    public ModLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        BlockDyeMap.BRICKS.values().forEach(this::dropSelf);
        BlockDyeMap.BRICK_SLAB.values().forEach(this::dropSelf);
        BlockDyeMap.BRICK_STAIRS.values().forEach(this::dropSelf);
        BlockDyeMap.BRICK_WALL.values().forEach(this::dropSelf);
        BlockDyeMap.SPOTTED_WOOL.values().forEach(this::dropSelf);
        BlockDyeMap.SPOTTED_CARPET.values().forEach(this::dropSelf);
        EctolumBlockDyeMap.GLOWING_WOOL.values().forEach(this::dropSelf);
        EctolumBlockDyeMap.GLOWING_CARPET.values().forEach(this::dropSelf);
        EctolumBlockDyeMap.GLOWING_SPOTTED_WOOL.values().forEach(this::dropSelf);
        EctolumBlockDyeMap.GLOWING_SPOTTED_CARPET.values().forEach(this::dropSelf);
        EctolumBlockDyeMap.GLOWING_BED.values().forEach(block -> createSinglePropConditionTable(block, BedBlock.PART, BedPart.HEAD));
        EctolumBlockDyeMap.GLOWING_BANNER.values().forEach(block -> add(block, createBannerDrop(block)));


        dropSelf(BlockRegistry.AMBER_BANNER);
        dropSelf(BlockRegistry.MAROON_BANNER);
        dropSelf(BlockRegistry.INDIGO_BANNER);
        dropSelf(BlockRegistry.AQUA_BANNER);

        dropSelf(BlockRegistry.AMBER_WALL_BANNER);
        dropSelf(BlockRegistry.MAROON_WALL_BANNER);
        dropSelf(BlockRegistry.INDIGO_WALL_BANNER);
        dropSelf(BlockRegistry.AQUA_WALL_BANNER);
    }
}