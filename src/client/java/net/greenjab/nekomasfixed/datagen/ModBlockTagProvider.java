package net.greenjab.nekomasfixed.datagen;

import net.greenjab.nekomasfixed.util.EctolumBlockDyeMap;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }


    @Override
    protected void addTags(HolderLookup.@NonNull Provider wrapperLookup) {
        //TODO datagen tags

        BlockDyeMap.BRICKS.values().forEach(b->valueLookupBuilder(ModTags.DYED_BRICKS).add(b));
        BlockDyeMap.BRICK_SLAB.values().forEach(b->valueLookupBuilder(ModTags.DYED_BRICK_SLABS).add(b));
        BlockDyeMap.BRICK_STAIRS.values().forEach(b->valueLookupBuilder(ModTags.DYED_BRICK_STAIRS).add(b));
        BlockDyeMap.BRICK_WALL.values().forEach(b->valueLookupBuilder(ModTags.DYED_BRICK_WALLS).add(b));

        BlockDyeMap.STAINED_GLASS.values().forEach(b->valueLookupBuilder(ModTags.STAINED_GLASSES).add(b));
        BlockDyeMap.STAINED_GLASS_PANE.values().forEach(b->valueLookupBuilder(ModTags.STAINED_GLASS_PANES).add(b));

        BlockDyeMap.GLAZED_TERRACOTTA.values().forEach(b->valueLookupBuilder(ModTags.GLAZED_TERRACOTTAS).add(b));

        BlockDyeMap.CONCRETE.values().forEach(b->valueLookupBuilder(ModTags.CONCRETES).add(b));
        BlockDyeMap.CONCRETE_POWDER.values().forEach(b->valueLookupBuilder(ModTags.CONCRETE_POWDERS).add(b));

        BlockDyeMap.SPOTTED_WOOL.values().forEach(b->valueLookupBuilder(ModTags.SPOTTED_WOOLS).add(b));
        BlockDyeMap.SPOTTED_CARPET.values().forEach(b->valueLookupBuilder(ModTags.SPOTTED_CARPETS).add(b));

        BlockDyeMap.FROGLIGHT.values().forEach(b->valueLookupBuilder(ModTags.FROGLIGHTS).add(b));

        BlockDyeMap.FROGLIGHT.values().forEach(b->valueLookupBuilder(ModTags.FROGLIGHTS).add(b));

        valueLookupBuilder(BlockTags.BANNERS)
                .add(BlockRegistry.AMBER_BANNER)
                .add(BlockRegistry.AQUA_BANNER)
                .add(BlockRegistry.MAROON_BANNER)
                .add(BlockRegistry.INDIGO_BANNER)
                .add(BlockRegistry.AMBER_WALL_BANNER)
                .add(BlockRegistry.AQUA_WALL_BANNER)
                .add(BlockRegistry.MAROON_WALL_BANNER)
                .add(BlockRegistry.INDIGO_WALL_BANNER)
                .addTag(ModTags.GLOWING_BANNERS);

        valueLookupBuilder(ModTags.TORCHES)
                .add(Blocks.TORCH)
                .add(Blocks.REDSTONE_TORCH)
                .add(Blocks.REDSTONE_WALL_TORCH)
                .add(Blocks.SOUL_TORCH)
                .add(Blocks.SOUL_WALL_TORCH)
                .add(Blocks.COPPER_TORCH)
                .add(Blocks.COPPER_WALL_TORCH)
                .add(BlockRegistry.GLOW_TORCH)
                .add(BlockRegistry.GLOW_WALL_TORCH);

        valueLookupBuilder(ModTags.CAN_BE_DYED_WITH_BRUSH)
                .addTag(ModTags.DYED_BRICKS)
                .addTag(ModTags.DYED_BRICK_SLABS)
                .addTag(ModTags.DYED_BRICK_STAIRS)
                .addTag(ModTags.DYED_BRICK_WALLS)
                .addTag(ModTags.STAINED_GLASSES)
                .addTag(ModTags.STAINED_GLASS_PANES)
                .addOptionalTag(BlockTags.TERRACOTTA)
                .addTag(ModTags.GLAZED_TERRACOTTAS)
                .addOptionalTag(BlockTags.WOOL)
                .addOptionalTag(BlockTags.WOOL_CARPETS)
                .addOptionalTag(BlockTags.CANDLES)
                .addOptionalTag(BlockTags.CONCRETE_POWDER)
                .addTag(ModTags.FROGLIGHTS)
                .addOptionalTag(BlockTags.SHULKER_BOXES)
                .addOptionalTag(BlockTags.BEDS)
                .add(Blocks.GLASS)
                .add(Blocks.GLASS_PANE)
                .add(Blocks.BRICKS)
                .add(Blocks.BRICK_SLAB)
                .add(Blocks.BRICK_STAIRS)
                .add(Blocks.BRICK_WALL);
        
        valueLookupBuilder(ModTags.GLOWING_WOOL).addAll(EctolumBlockDyeMap.GLOWING_WOOL.values());
        valueLookupBuilder(ModTags.GLOWING_WOOL_CARPETS).addAll(EctolumBlockDyeMap.GLOWING_CARPET.values());
        valueLookupBuilder(ModTags.GLOWING_SPOTTED_WOOL).addAll(EctolumBlockDyeMap.GLOWING_SPOTTED_WOOL.values());
        valueLookupBuilder(ModTags.GLOWING_SPOTTED_WOOL_CARPETS).addAll(EctolumBlockDyeMap.GLOWING_SPOTTED_CARPET.values());
        valueLookupBuilder(ModTags.GLOWING_BEDS).addAll(EctolumBlockDyeMap.GLOWING_BED.values());
        valueLookupBuilder(ModTags.GLOWING_BANNERS).addAll(EctolumBlockDyeMap.GLOWING_BANNER.values()).addAll(EctolumBlockDyeMap.GLOWING_WALL_BANNER.values());
        valueLookupBuilder(ModTags.GLOWING_WALL_BANNERS).addAll(EctolumBlockDyeMap.GLOWING_WALL_BANNER.values());
        
        /*valueLookupBuilder(ModTags.DYED_BRICKS)
                .add((Block) EctolumBlockDyeMap.BRICKS.values());
        valueLookupBuilder(ModTags.DYED_BRICK_SLABS)
                .add((Block) EctolumBlockDyeMap.BRICK_SLAB.values());
        valueLookupBuilder(BlockTags.SLABS)
                .add((Block) EctolumBlockDyeMap.BRICK_SLAB.values());
        valueLookupBuilder(ModTags.DYED_BRICK_STAIRS)
                .add((Block) EctolumBlockDyeMap.BRICK_STAIRS.values());
        valueLookupBuilder(BlockTags.STAIRS)
                .add((Block) EctolumBlockDyeMap.BRICK_STAIRS.values());
        valueLookupBuilder(ModTags.DYED_BRICK_WALLS)
                .add((Block) EctolumBlockDyeMap.BRICK_WALL.values());
        valueLookupBuilder(BlockTags.WALLS)
                .add((Block) EctolumBlockDyeMap.BRICK_WALL.values());

        valueLookupBuilder(ModTags.STAINED_GLASSES)
                .add((Block) EctolumBlockDyeMap.STAINED_GLASS.values());
        valueLookupBuilder(ModTags.STAINED_GLASS_PANES)
                .add((Block) EctolumBlockDyeMap.STAINED_GLASS_PANE.values());

        valueLookupBuilder(ModTags.GLAZED_TERRACOTTAS)
                .add((Block) EctolumBlockDyeMap.GLAZED_TERRACOTTA.values());

        valueLookupBuilder(ModTags.CONCRETES)
                .add((Block) EctolumBlockDyeMap.CONCRETE.values());
        valueLookupBuilder(ModTags.CONCRETE_POWDERS)
                .add((Block) EctolumBlockDyeMap.CONCRETE_POWDER.values());

        valueLookupBuilder(ModTags.SPOTTED_WOOLS)
                .add((Block) EctolumBlockDyeMap.SPOTTED_WOOL.values());
        valueLookupBuilder(ModTags.SPOTTED_CARPETS)
                .add((Block) EctolumBlockDyeMap.SPOTTED_CARPET.values());

        valueLookupBuilder(ModTags.FROGLIGHTS)
                .add((Block) EctolumBlockDyeMap.FROGLIGHT.values());


        valueLookupBuilder(ModTags.CAN_BE_DYED_WITH_BRUSH)
                .add((Block) EctolumBlockDyeMap.BRICKS.values())
                .add((Block) EctolumBlockDyeMap.BRICK_SLAB.values())
                .add((Block) EctolumBlockDyeMap.BRICK_STAIRS.values())
                .add((Block) EctolumBlockDyeMap.BRICK_WALL.values())
                .add((Block) EctolumBlockDyeMap.STAINED_GLASS.values())
                .add((Block) EctolumBlockDyeMap.STAINED_GLASS_PANE.values())
                .add((Block) EctolumBlockDyeMap.TERRACOTTA.values())
                .add((Block) EctolumBlockDyeMap.GLAZED_TERRACOTTA.values())
                .add((Block) EctolumBlockDyeMap.WOOL.values())
                .add((Block) EctolumBlockDyeMap.SPOTTED_WOOL.values())
                .add((Block) EctolumBlockDyeMap.CANDLE.values())
                .add((Block) EctolumBlockDyeMap.CARPET.values())
                .add((Block) EctolumBlockDyeMap.SPOTTED_CARPET.values())
                .add((Block) EctolumBlockDyeMap.CONCRETE.values())
                .add((Block) EctolumBlockDyeMap.CONCRETE_POWDER.values())
                .add((Block) EctolumBlockDyeMap.FROGLIGHT.values())
                .add((Block) EctolumBlockDyeMap.SHULKER_BOX.values())
                .add((Block) EctolumBlockDyeMap.BED.values())
                .add(Blocks.GLASS)
                .add(Blocks.CANDLE)
                .add(Blocks.GLASS_PANE)
                .add(Blocks.BRICKS)
                .add(Blocks.BRICK_SLAB)
                .add(Blocks.BRICK_STAIRS)
                .add(Blocks.BRICK_WALL)
                .add(Blocks.SHULKER_BOX);*/
    }

}

