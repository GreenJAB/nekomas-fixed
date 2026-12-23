package net.greenjab.nekomasfixed.datagen;

import net.greenjab.nekomasfixed.util.EctolumBlockDyeMap;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        valueLookupBuilder(ModTags.GLOWING_WOOL_ITEMS).addAll(EctolumBlockDyeMap.GLOWING_WOOL.values().stream().map(Block::asItem));
        valueLookupBuilder(ModTags.GLOWING_WOOL_CARPET_ITEMS).addAll(EctolumBlockDyeMap.GLOWING_CARPET.values().stream().map(Block::asItem));
        valueLookupBuilder(ModTags.GLOWING_SPOTTED_WOOL_ITEMS).addAll(EctolumBlockDyeMap.GLOWING_SPOTTED_WOOL.values().stream().map(Block::asItem));
        valueLookupBuilder(ModTags.GLOWING_SPOTTED_WOOL_CARPET_ITEMS).addAll(EctolumBlockDyeMap.GLOWING_SPOTTED_CARPET.values().stream().map(Block::asItem));
        valueLookupBuilder(ModTags.GLOWING_BED_ITEMS).addAll(EctolumBlockDyeMap.GLOWING_BED.values().stream().map(Block::asItem));
        valueLookupBuilder(ModTags.GLOWING_BANNER_ITEMS).addAll(EctolumBlockDyeMap.GLOWING_BANNER.values().stream().map(Block::asItem));
    }
}