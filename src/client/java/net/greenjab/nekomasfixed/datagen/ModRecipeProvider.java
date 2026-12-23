package net.greenjab.nekomasfixed.datagen;

import com.mojang.datafixers.util.Pair;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.util.EctolumBlockDyeMap;
import net.greenjab.nekomasfixed.util.EctolumItemDyeMap;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.util.AllDyes;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.greenjab.nekomasfixed.util.ItemDyeMap;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeBuilder.getDefaultRecipeId;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider wrapperLookup, @NonNull RecipeOutput recipeExporter) {
        return new RecipeProvider(wrapperLookup, recipeExporter) {

            @Override
            public void buildRecipes() {
                shapeless(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.BAOBAB_PLANKS, 4)
                        .requires(ModTags.BAOBAB_LOGS)
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_LOG), has(ItemRegistry.BAOBAB_LOG)).save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.BAOBAB_WOOD, 3)
                        .pattern("##")
                        .pattern("##")
                        .define('#', ItemRegistry.BAOBAB_LOG)
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_LOG), has(ItemRegistry.BAOBAB_LOG))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.STRIPPED_BAOBAB_WOOD, 3)
                        .pattern("##")
                        .pattern("##")
                        .define('#', ItemRegistry.STRIPPED_BAOBAB_LOG)
                        .unlockedBy(getHasName(ItemRegistry.STRIPPED_BAOBAB_LOG), has(ItemRegistry.STRIPPED_BAOBAB_LOG))
                        .save(output);

                createBannerRecipe(ItemRegistry.AMBER_BANNER, ItemRegistry.AMBER_WOOL).save(output);
                createBannerRecipe(ItemRegistry.AQUA_BANNER, ItemRegistry.AQUA_WOOL).save(output);
                createBannerRecipe(ItemRegistry.MAROON_BANNER, ItemRegistry.MAROON_WOOL).save(output);
                createBannerRecipe(ItemRegistry.INDIGO_BANNER, ItemRegistry.INDIGO_WOOL).save(output);

                woodenBoat(ItemRegistry.BAOBAB_BOAT, ItemRegistry.BAOBAB_PLANKS);
                chestBoat(ItemRegistry.BAOBAB_CHEST_BOAT, ItemRegistry.BAOBAB_PLANKS);
                shelf(ItemRegistry.BAOBAB_SHELF, ItemRegistry.STRIPPED_BAOBAB_LOG);
                hangingSign(ItemRegistry.BAOBAB_HANGING_SIGN, ItemRegistry.BAOBAB_LOG);

                fenceBuilder(ItemRegistry.BAOBAB_FENCE, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                fenceGateBuilder(ItemRegistry.BAOBAB_FENCE_GATE, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                buttonBuilder(ItemRegistry.BAOBAB_BUTTON, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                doorBuilder(ItemRegistry.BAOBAB_DOOR, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                trapdoorBuilder(ItemRegistry.BAOBAB_TRAPDOOR, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                pressurePlateBuilder(RecipeCategory.REDSTONE, ItemRegistry.BAOBAB_PRESSURE_PLATE, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                signBuilder(ItemRegistry.BAOBAB_SIGN, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.BAOBAB_SLAB, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);
                stairBuilder(ItemRegistry.BAOBAB_STAIRS, Ingredient.of(ItemRegistry.BAOBAB_PLANKS))
                        .unlockedBy(getHasName(ItemRegistry.BAOBAB_PLANKS), has(ItemRegistry.BAOBAB_PLANKS))
                        .save(output);


                for (AllDyes colour : AllDyes.values()){
                    createRingRecipe(RecipeCategory.MISC, ItemDyeMap.DYE.get(colour), Items.BRUSH, ItemDyeMap.BRUSH.get(colour), "dyed_brush", 1)
                            .save(output);
                    createRingRecipe(RecipeCategory.BUILDING_BLOCKS, Items.BRICKS, ItemDyeMap.DYE.get(colour), BlockDyeMap.BRICKS.get(colour).asItem(), "dyed_bricks_dyed", 8)
                            .save(output, getItemName(BlockDyeMap.BRICKS.get(colour)) + "_dyed");
                    createRingRecipe(RecipeCategory.BUILDING_BLOCKS, Items.BRICK_SLAB, ItemDyeMap.DYE.get(colour), BlockDyeMap.BRICK_SLAB.get(colour).asItem(), "dyed_brick_slab_dyed", 8)
                            .save(output, getItemName(BlockDyeMap.BRICK_SLAB.get(colour)) + "_dyed");
                    createRingRecipe(RecipeCategory.BUILDING_BLOCKS, Items.BRICK_STAIRS, ItemDyeMap.DYE.get(colour), BlockDyeMap.BRICK_STAIRS.get(colour).asItem(), "dyed_brick_stairs_dyed", 8)
                            .save(output, getItemName(BlockDyeMap.BRICK_STAIRS.get(colour)) + "_dyed");
                    createRingRecipe(RecipeCategory.BUILDING_BLOCKS, Items.BRICK_WALL, ItemDyeMap.DYE.get(colour), BlockDyeMap.BRICK_WALL.get(colour).asItem(), "dyed_brick_wall_dyed", 8)
                            .save(output, getItemName(BlockDyeMap.BRICK_WALL.get(colour)) + "_dyed");
                    stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockDyeMap.BRICK_SLAB.get(colour).asItem(), BlockDyeMap.BRICKS.get(colour).asItem(), 2);
                    stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockDyeMap.BRICK_STAIRS.get(colour).asItem(), BlockDyeMap.BRICKS.get(colour).asItem());
                    stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BlockDyeMap.BRICK_WALL.get(colour).asItem(), BlockDyeMap.BRICKS.get(colour).asItem());
                    slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlockDyeMap.BRICK_SLAB.get(colour).asItem(), Ingredient.of(BlockDyeMap.BRICKS.get(colour).asItem())).group("dyed_brick_slab").unlockedBy(getHasName(BlockDyeMap.BRICKS.get(colour).asItem()), this.has(BlockDyeMap.BRICKS.get(colour).asItem())).save(this.output);
                    slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlockDyeMap.BRICK_STAIRS.get(colour).asItem(), Ingredient.of(BlockDyeMap.BRICKS.get(colour).asItem())).group("dyed_brick_stairs").unlockedBy(getHasName(BlockDyeMap.BRICKS.get(colour).asItem()), this.has(BlockDyeMap.BRICKS.get(colour).asItem())).save(this.output);
                    wallBuilder(RecipeCategory.BUILDING_BLOCKS, BlockDyeMap.BRICK_WALL.get(colour).asItem(), Ingredient.of(BlockDyeMap.BRICKS.get(colour).asItem())).group("dyed_brick_wall").unlockedBy(getHasName(BlockDyeMap.BRICKS.get(colour).asItem()), this.has(BlockDyeMap.BRICKS.get(colour).asItem())).save(this.output);
                }
                ArrayList<Item> spotted_wool = new ArrayList<>();
                BlockDyeMap.SPOTTED_WOOL.values().forEach(e->spotted_wool.add(e.asItem()));
                this.colorItemWithDye(ItemDyeMap.DYE.values().stream().toList(), spotted_wool, "spotted_wool", RecipeCategory.BUILDING_BLOCKS);

                ArrayList<Item> spotted_carpet = new ArrayList<>();
                BlockDyeMap.SPOTTED_CARPET.values().forEach(e->spotted_carpet.add(e.asItem()));
                this.colorItemWithDye(ItemDyeMap.DYE.values().stream().toList(), spotted_carpet, "spotted_carpet_dye", RecipeCategory.DECORATIONS);
                // Crafting spotted carpets from spotted wool
                EctolumBlockDyeMap.SPOTTED_CARPET.forEach(((color, block) -> {
                    Block wool = EctolumBlockDyeMap.SPOTTED_WOOL.get(color);
                    shaped(RecipeCategory.DECORATIONS, block, 3)
                            .unlockedBy(getHasName(wool), has(wool))
                            .group("spotted_carpet")
                            .define('w', wool)
                            .pattern("ww")
                            .save(recipeExporter);
                }));

                List<Pair<Item,Item>> hollows = List.of(
                        Pair.of(Items.OAK_PLANKS, ItemRegistry.HOLLOW_OAK_LOG),
                        Pair.of(Items.SPRUCE_PLANKS, ItemRegistry.HOLLOW_SPRUCE_LOG),
                        Pair.of(Items.BIRCH_PLANKS, ItemRegistry.HOLLOW_BIRCH_LOG),
                        Pair.of(Items.JUNGLE_PLANKS, ItemRegistry.HOLLOW_JUNGLE_LOG),
                        Pair.of(Items.ACACIA_PLANKS, ItemRegistry.HOLLOW_ACACIA_LOG),
                        Pair.of(Items.DARK_OAK_PLANKS, ItemRegistry.HOLLOW_DARK_OAK_LOG),
                        Pair.of(Items.MANGROVE_PLANKS, ItemRegistry.HOLLOW_MANGROVE_LOG),
                        Pair.of(Items.CHERRY_PLANKS, ItemRegistry.HOLLOW_CHERRY_LOG),
                        Pair.of(Items.PALE_OAK_PLANKS, ItemRegistry.HOLLOW_PALE_OAK_LOG),
                        Pair.of(Items.BAMBOO_PLANKS, ItemRegistry.HOLLOW_BAMBOO_BLOCK),
                        Pair.of(Items.CRIMSON_PLANKS, ItemRegistry.HOLLOW_CRIMSON_STEM),
                        Pair.of(Items.WARPED_PLANKS, ItemRegistry.HOLLOW_WARPED_STEM),
                        Pair.of(ItemRegistry.BAOBAB_PLANKS, ItemRegistry.HOLLOW_BAOBAB_LOG));
                for (Pair<Item,Item> hollow : hollows){
                    shapeless(RecipeCategory.BUILDING_BLOCKS, hollow.getFirst(), 1)
                            .requires(hollow.getSecond())
                            .unlockedBy(getHasName(hollow.getSecond()), has(hollow.getSecond()))
                            .save(output, getItemName(hollow.getFirst()) + "_from_hollow_log");
                }


                shaped(RecipeCategory.TOOLS, ItemRegistry.REDSTONE_STRIKER, 1)
                        .pattern("RG")
                        .pattern("FR")
                        .define('R', Items.REDSTONE)
                        .define('G', Items.GOLD_INGOT)
                        .define('F', Items.FLINT)
                        .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .unlockedBy(getHasName(Items.FLINT), has(Items.FLINT))
                        .save(output);

                shapeless(RecipeCategory.DECORATIONS, ItemRegistry.CLEAR_ITEM_FRAME)
                        .unlockedBy(getHasName(Items.PHANTOM_MEMBRANE), has(Items.PHANTOM_MEMBRANE))
                        .requires(Items.ITEM_FRAME)
                        .requires(Items.PHANTOM_MEMBRANE)
                        .save(output);

                // Regular wool from dying
                createDyeRecipe(EctolumBlockDyeMap.WOOL, ModTags.GLOWING_WOOL_ITEMS, RecipeCategory.BUILDING_BLOCKS, "dye_glowing_wool");
                // Glowing wool from regular ones
                createLightRecipe(EctolumBlockDyeMap.GLOWING_WOOL, EctolumBlockDyeMap.WOOL, RecipeCategory.BUILDING_BLOCKS, "glow_wool");

                // Crafting glowing carpets
                EctolumBlockDyeMap.GLOWING_CARPET.forEach(((color, block) -> {
                    Block wool = EctolumBlockDyeMap.GLOWING_WOOL.get(color);
                    shaped(RecipeCategory.DECORATIONS, block, 3)
                            .unlockedBy(getHasName(wool), has(wool))
                            .group("glowing_carpet")
                            .define('w', wool)
                            .pattern("ww")
                            .save(recipeExporter);
                }));
                // Regular carpet from dying
                createDyeRecipe(EctolumBlockDyeMap.CARPET, ModTags.GLOWING_WOOL_CARPET_ITEMS, RecipeCategory.MISC, "dye_glowing_wool_carpet");
                // Glowing carpets from regular ones
                createLightRecipe(EctolumBlockDyeMap.GLOWING_CARPET, EctolumBlockDyeMap.CARPET, RecipeCategory.MISC, "glow_wool_carpet");


                // Regular spotted wool from dying
                createDyeRecipe(EctolumBlockDyeMap.SPOTTED_WOOL, ModTags.GLOWING_SPOTTED_WOOL_ITEMS, RecipeCategory.BUILDING_BLOCKS, "dye_glowing_spotted_wool");
                // Glowing spotted wool from spotted ones
                createLightRecipe(EctolumBlockDyeMap.GLOWING_SPOTTED_WOOL, EctolumBlockDyeMap.SPOTTED_WOOL, RecipeCategory.BUILDING_BLOCKS, "glow_spotted_wool");


                // Crafting glowing spotted carpets
                EctolumBlockDyeMap.GLOWING_SPOTTED_CARPET.forEach(((color, block) -> {
                    Block wool = EctolumBlockDyeMap.GLOWING_SPOTTED_WOOL.get(color);
                    shaped(RecipeCategory.DECORATIONS, block, 3)
                            .unlockedBy(getHasName(wool), has(wool))
                            .group("glowing_spotted_carpet")
                            .define('w', wool)
                            .pattern("ww")
                            .save(recipeExporter);
                }));
                // Regular spotted carpet from dying
                createDyeRecipe(EctolumBlockDyeMap.SPOTTED_CARPET, ModTags.GLOWING_SPOTTED_WOOL_CARPET_ITEMS, RecipeCategory.MISC, "dye_glowing_spotted_wool_carpet");
                // Glowing spotted carpets from spotted ones
                createLightRecipe(EctolumBlockDyeMap.GLOWING_SPOTTED_CARPET, EctolumBlockDyeMap.SPOTTED_CARPET, RecipeCategory.MISC, "glow_spotted_wool_carpet");


                // Crafting glowing beds
                EctolumBlockDyeMap.GLOWING_BED.forEach(((color, block) -> {
                    Block wool = EctolumBlockDyeMap.GLOWING_WOOL.get(color);
                    shaped(RecipeCategory.DECORATIONS, block)
                            .unlockedBy(getHasName(wool), has(wool))
                            .group("glowing_bed")
                            .define('p', ItemTags.PLANKS)
                            .define('w', wool)
                            .pattern("www")
                            .pattern("ppp")
                            .save(recipeExporter);
                }));
                // Regular bed from dying
                createDyeRecipe(EctolumBlockDyeMap.BED, ModTags.GLOWING_BED_ITEMS, RecipeCategory.MISC, "dye_glowing_bed");
                // Glowing beds from regular ones
                createLightRecipe(EctolumBlockDyeMap.GLOWING_BED, EctolumBlockDyeMap.BED, RecipeCategory.MISC, "light_bed");


                // Crafting glowing banners
                EctolumBlockDyeMap.GLOWING_BANNER.forEach(((color, block) -> {
                    Block wool = EctolumBlockDyeMap.GLOWING_WOOL.get(color);
                    shaped(RecipeCategory.DECORATIONS, block)
                            .unlockedBy(getHasName(wool), has(wool))
                            .group("glowing_banner")
                            .define('/', Items.STICK)
                            .define('w', wool)
                            .pattern("www")
                            .pattern("www")
                            .pattern(" / ")
                            .save(recipeExporter);
                }));
            }

            private ShapedRecipeBuilder createRingRecipe(RecipeCategory category, Item outside,  Item inside, Item result, String group, int num) {
                return shaped(category, result, num)
                        .pattern("###")
                        .pattern("#D#")
                        .pattern("###")
                        .define('#', outside)
                        .define('D', inside)
                        .group(group)
                        .unlockedBy(getHasName(outside), has(outside))
                        .unlockedBy(getHasName(inside), has(inside));
            }

            private ShapedRecipeBuilder createBannerRecipe(Item bannerItem, Item woolItem){
               return shaped(RecipeCategory.DECORATIONS, bannerItem, 1)
                        .pattern("###")
                        .pattern("###")
                        .pattern(" S ")
                        .define('#', woolItem)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(woolItem), has(woolItem))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        ;
            }
            
            private void createDyeRecipe(EnumMap<DyeColor, Block> blockDyeMap, TagKey<Item> glowingBlocks, RecipeCategory category, String group) {
                blockDyeMap.forEach((color, block) -> {
                    shapeless(category, block)
                            .unlockedBy("has_needed_dye", has(EctolumItemDyeMap.DYE.get(color)))
                            .group(group)
                            .requires(EctolumItemDyeMap.DYE.get(color))
                            .requires(glowingBlocks)
                            .save(output, prefixedKey(block, "dye_glowing_"));
                });
            }

            private void createLightRecipe(EnumMap<DyeColor, Block> glowingBlockDyeMap, EnumMap<DyeColor, Block> regularBlockDyeMap, RecipeCategory category, String group) {
                glowingBlockDyeMap.forEach((color, block) -> {
                    Block regular = regularBlockDyeMap.get(color);
                    shapeless(category, block)
                            .unlockedBy("has_glow_ink_sac", has(Items.GLOW_INK_SAC))
                            .group(group)
                            .requires(Items.GLOW_INK_SAC)
                            .requires(regular)
                            .save(output, prefixedKey(regular, "glow_"));
                });
            }
        };
    }
    
    private static ResourceKey<Recipe<?>> prefixedKey(Block block, String prefix) {
        return ResourceKey.create(Registries.RECIPE, NekomasFixed.id(BuiltInRegistries.BLOCK.getKey(block).getPath()).withPrefix(prefix));
    }

    @Override
    public @NonNull String getName() {
        return "NekomasFixed Recipes";
    }
}