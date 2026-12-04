package net.greenjab.nekomasfixed.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.recipe.CustomTippedArrowRecipe;
import net.greenjab.nekomasfixed.registry.recipe.KilnRecipe;
import net.greenjab.nekomasfixed.registry.recipe.SmithingEchoingFadeRecipe;
import net.greenjab.nekomasfixed.registry.recipe.SmithingEchoingPigmentRecipe;
import net.greenjab.nekomasfixed.registry.recipe.SmithingEchoingTwinkleRecipe;
import net.greenjab.nekomasfixed.registry.recipe.SmithingGlowingRecipe;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.util.AllDyes;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.greenjab.nekomasfixed.util.BoatWoods;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Generates the colour-suite recipes + their unlock advancements.
 * Bricks use vanilla shaped/stonecutting builders (main's brick recipes are a
 * plain-to-coloured craft, not a recolour). Dyeing recipes (spotted wool/carpet,
 * froglight, ancient wool/carpet/bed/shulker) are vanilla crafting_shapeless; the
 * same-colour craft is excluded by filtering the input (like vanilla).
 */
public class ModRecipeProvider extends FabricRecipeProvider {
    private static final Item[] VANILLA_WOOLS = {
            Items.WHITE_WOOL, Items.ORANGE_WOOL, Items.MAGENTA_WOOL, Items.LIGHT_BLUE_WOOL,
            Items.YELLOW_WOOL, Items.LIME_WOOL, Items.PINK_WOOL, Items.GRAY_WOOL,
            Items.LIGHT_GRAY_WOOL, Items.CYAN_WOOL, Items.PURPLE_WOOL, Items.BLUE_WOOL,
            Items.BROWN_WOOL, Items.GREEN_WOOL, Items.RED_WOOL, Items.BLACK_WOOL,
    };
    private static final Item[] VANILLA_CARPETS = {
            Items.WHITE_CARPET, Items.ORANGE_CARPET, Items.MAGENTA_CARPET, Items.LIGHT_BLUE_CARPET,
            Items.YELLOW_CARPET, Items.LIME_CARPET, Items.PINK_CARPET, Items.GRAY_CARPET,
            Items.LIGHT_GRAY_CARPET, Items.CYAN_CARPET, Items.PURPLE_CARPET, Items.BLUE_CARPET,
            Items.BROWN_CARPET, Items.GREEN_CARPET, Items.RED_CARPET, Items.BLACK_CARPET,
    };
    private static final Item[] VANILLA_BEDS = {
            Items.WHITE_BED, Items.ORANGE_BED, Items.MAGENTA_BED, Items.LIGHT_BLUE_BED,
            Items.YELLOW_BED, Items.LIME_BED, Items.PINK_BED, Items.GRAY_BED,
            Items.LIGHT_GRAY_BED, Items.CYAN_BED, Items.PURPLE_BED, Items.BLUE_BED,
            Items.BROWN_BED, Items.GREEN_BED, Items.RED_BED, Items.BLACK_BED,
    };
    private static final Item[] VANILLA_SHULKERS = {
            Items.WHITE_SHULKER_BOX, Items.ORANGE_SHULKER_BOX, Items.MAGENTA_SHULKER_BOX, Items.LIGHT_BLUE_SHULKER_BOX,
            Items.YELLOW_SHULKER_BOX, Items.LIME_SHULKER_BOX, Items.PINK_SHULKER_BOX, Items.GRAY_SHULKER_BOX,
            Items.LIGHT_GRAY_SHULKER_BOX, Items.CYAN_SHULKER_BOX, Items.PURPLE_SHULKER_BOX, Items.BLUE_SHULKER_BOX,
            Items.BROWN_SHULKER_BOX, Items.GREEN_SHULKER_BOX, Items.RED_SHULKER_BOX, Items.BLACK_SHULKER_BOX,
    };

    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    private static Item dyeItem(AllDyes dye) {
        return switch (dye) {
            case WHITE -> Items.WHITE_DYE;
            case ORANGE -> Items.ORANGE_DYE;
            case MAGENTA -> Items.MAGENTA_DYE;
            case LIGHT_BLUE -> Items.LIGHT_BLUE_DYE;
            case YELLOW -> Items.YELLOW_DYE;
            case LIME -> Items.LIME_DYE;
            case PINK -> Items.PINK_DYE;
            case GRAY -> Items.GRAY_DYE;
            case LIGHT_GRAY -> Items.LIGHT_GRAY_DYE;
            case CYAN -> Items.CYAN_DYE;
            case PURPLE -> Items.PURPLE_DYE;
            case BLUE -> Items.BLUE_DYE;
            case BROWN -> Items.BROWN_DYE;
            case GREEN -> Items.GREEN_DYE;
            case RED -> Items.RED_DYE;
            case BLACK -> Items.BLACK_DYE;
            case AMBER -> ItemRegistry.AMBER_DYE;
            case AQUA -> ItemRegistry.AQUA_DYE;
            case INDIGO -> ItemRegistry.INDIGO_DYE;
            case MAROON -> ItemRegistry.MAROON_DYE;
        };
    }

    // Blocks -> their items (e.g. the mod's ancient colours from a BlockDyeMap family).
    private static List<Item> blockItems(Collection<Block> blocks) {
        return blocks.stream().map(Block::asItem).toList();
    }

    // Full dyeable list for an ancient recolour: the vanilla 16 + the mod's ancient items.
    private static List<Item> dyeableItems(Item[] vanilla, Collection<Block> modBlocks) {
        List<Item> all = new ArrayList<>(List.of(vanilla));
        all.addAll(blockItems(modBlocks));
        return all;
    }

    // All dyeable items except the target, so a same-colour craft is excluded (like vanilla).
    private static Ingredient allBut(Collection<Item> dyeable, Item target) {
        return Ingredient.of(dyeable.stream().filter(item -> item != target).map(ItemStack::new));
    }

    private void generateBaobabRecipes(RecipeOutput output) {
        // Baobab wood-family recipes (vanilla-shaped builders).
        Item planks = ItemRegistry.BAOBAB_PLANKS;
        Item log = ItemRegistry.BAOBAB_LOG;

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, planks, 4)
                .requires(ModTags.BAOBAB_LOGS_ITEM).group("planks")
                .unlockedBy("has_log", has(log))
                .save(output, NekomasFixed.id("baobab_planks"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.BAOBAB_WOOD, 3)
                .pattern("##").pattern("##").define('#', log)
                .group("bark").unlockedBy("has_log", has(log))
                .save(output, NekomasFixed.id("baobab_wood"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.STRIPPED_BAOBAB_WOOD, 3)
                .pattern("##").pattern("##").define('#', ItemRegistry.STRIPPED_BAOBAB_LOG)
                .group("bark").unlockedBy("has_log", has(ItemRegistry.STRIPPED_BAOBAB_LOG))
                .save(output, NekomasFixed.id("stripped_baobab_wood"));

        baobabSimple(output);
    }

    private void baobabSimple(RecipeOutput output) {
        Item planks = ItemRegistry.BAOBAB_PLANKS;
        Item log = ItemRegistry.BAOBAB_LOG;
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, ItemRegistry.BAOBAB_BUTTON)
                .requires(planks).group("wooden_button")
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_button"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ItemRegistry.BAOBAB_DOOR, 3)
                .pattern("##").pattern("##").pattern("##").define('#', planks)
                .group("door").unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_door"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ItemRegistry.BAOBAB_FENCE, 3)
                .pattern("W#W").pattern("W#W").define('#', Items.STICK).define('W', planks)
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_fence"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ItemRegistry.BAOBAB_FENCE_GATE)
                .pattern("#W#").pattern("#W#").define('#', Items.STICK).define('W', planks)
                .group("fence_gate").unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_fence_gate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.BAOBAB_SLAB, 6)
                .pattern("###").define('#', planks).group("wooden_slab")
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_slab"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ItemRegistry.BAOBAB_STAIRS, 4)
                .pattern("#  ").pattern("## ").pattern("###").define('#', planks).group("wooden_stairs")
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_stairs"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ItemRegistry.BAOBAB_TRAPDOOR, 2)
                .pattern("###").pattern("###").define('#', planks).group("wooden_trapdoor")
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_trapdoor"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ItemRegistry.BAOBAB_PRESSURE_PLATE)
                .pattern("##").define('#', planks).group("wooden_pressure_plate")
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_pressure_plate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ItemRegistry.BAOBAB_SIGN, 3)
                .pattern("###").pattern("###").pattern(" X ").define('#', planks).define('X', Items.STICK)
                .group("sign").unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_sign"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ItemRegistry.BAOBAB_HANGING_SIGN, 6)
                .pattern("X X").pattern("###").pattern("###").define('#', log).define('X', Items.CHAIN)
                .group("hanging_sign").unlockedBy("has_log", has(log))
                .save(output, NekomasFixed.id("baobab_hanging_sign"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ItemRegistry.BAOBAB_BOAT)
                .pattern("# #").pattern("###").define('#', planks).group("boat")
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_boat"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ItemRegistry.BAOBAB_CHEST_BOAT)
                .requires(Items.CHEST).requires(planks).group("chest_boat")
                .unlockedBy("has_planks", has(planks))
                .save(output, NekomasFixed.id("baobab_chest_boat"));
    }

    private void generateHollowLogRecipes(RecipeOutput output) {
        // Each hollow log/stem/block crafts back into that wood's planks.
        // Vanilla woods give vanilla planks; baobab gives the mod's baobab planks.
        record Pair(Item hollow, Item planks) {
        }
        Pair[] pairs = {
                new Pair(ItemRegistry.HOLLOW_OAK_LOG, Items.OAK_PLANKS),
                new Pair(ItemRegistry.HOLLOW_SPRUCE_LOG, Items.SPRUCE_PLANKS),
                new Pair(ItemRegistry.HOLLOW_BIRCH_LOG, Items.BIRCH_PLANKS),
                new Pair(ItemRegistry.HOLLOW_JUNGLE_LOG, Items.JUNGLE_PLANKS),
                new Pair(ItemRegistry.HOLLOW_ACACIA_LOG, Items.ACACIA_PLANKS),
                new Pair(ItemRegistry.HOLLOW_DARK_OAK_LOG, Items.DARK_OAK_PLANKS),
                new Pair(ItemRegistry.HOLLOW_MANGROVE_LOG, Items.MANGROVE_PLANKS),
                new Pair(ItemRegistry.HOLLOW_CHERRY_LOG, Items.CHERRY_PLANKS),
                new Pair(ItemRegistry.HOLLOW_BAMBOO_BLOCK, Items.BAMBOO_PLANKS),
                new Pair(ItemRegistry.HOLLOW_CRIMSON_STEM, Items.CRIMSON_PLANKS),
                new Pair(ItemRegistry.HOLLOW_WARPED_STEM, Items.WARPED_PLANKS),
                new Pair(ItemRegistry.HOLLOW_BAOBAB_LOG, ItemRegistry.BAOBAB_PLANKS)
        };
        for (Pair p : pairs) {
            String wood = BuiltInRegistries.ITEM.getKey(p.planks()).getPath().replace("_planks", "");
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, p.planks())
                    .requires(p.hollow()).group("planks")
                    .unlockedBy("has_hollow_log", has(p.hollow()))
                    .save(output, NekomasFixed.id(wood + "_planks_from_hollow_log"));
        }
    }

    private void generateStrippedHollowLogRecipes(RecipeOutput output) {
        // Stripped hollow logs craft back into that wood's planks, mirroring the
        // unstripped ones (upstream #74 added no recipes; these are port-added).
        record Pair(Item hollow, Item planks) {
        }
        Pair[] pairs = {
                new Pair(ItemRegistry.HOLLOW_STRIPPED_OAK_LOG, Items.OAK_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_SPRUCE_LOG, Items.SPRUCE_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_BIRCH_LOG, Items.BIRCH_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_JUNGLE_LOG, Items.JUNGLE_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_ACACIA_LOG, Items.ACACIA_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_DARK_OAK_LOG, Items.DARK_OAK_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_MANGROVE_LOG, Items.MANGROVE_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_CHERRY_LOG, Items.CHERRY_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_BAMBOO_BLOCK, Items.BAMBOO_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_CRIMSON_STEM, Items.CRIMSON_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_WARPED_STEM, Items.WARPED_PLANKS),
                new Pair(ItemRegistry.HOLLOW_STRIPPED_BAOBAB_LOG, ItemRegistry.BAOBAB_PLANKS)
        };
        for (Pair p : pairs) {
            String wood = BuiltInRegistries.ITEM.getKey(p.planks()).getPath().replace("_planks", "");
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, p.planks())
                    .requires(p.hollow()).group("planks")
                    .unlockedBy("has_hollow_log", has(p.hollow()))
                    .save(output, NekomasFixed.id(wood + "_planks_from_stripped_hollow_log"));
        }
    }

    private void generateFlowerCrowns(RecipeOutput output) {
        ItemRegistry.FLOWER_CROWNS.forEach((variant, crown) ->
                ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, crown)
                        .pattern("###").pattern("# #").pattern("###")
                        .define('#', variant.flower)
                        .group("flower_crown")
                        .unlockedBy(getHasName(variant.flower), has(variant.flower))
                        .save(output));
        ItemRegistry.GOAT_HORN_HELMETS.forEach((tier, helmet) ->
                ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, helmet)
                        .pattern("#D#")
                        .define('#', Items.GOAT_HORN)
                        .define('D', tier.helmet)
                        .group("goat_horn")
                        .unlockedBy(getHasName(Items.GOAT_HORN), has(Items.GOAT_HORN))
                        .unlockedBy(getHasName(tier.helmet), has(tier.helmet))
                        .save(output));
    }

    private void generateCakesAndDyes(RecipeOutput output) {
        // Cakes: all share the ADA/BEB/CCC shaped pattern; only the flavour item (D) differs.
        // RecipeCategory.FOOD puts the advancement under food/ and, via
        // RecipeBuilder.determineBookCategory, writes the recipe category as misc
        // (matching the committed output). Cakes have no loot (drop nothing on mine).
        record Cake(Item result, Item flavour) {
        }
        Cake[] cakes = {
                new Cake(ItemRegistry.APPLE_CAKE, Items.APPLE),
                new Cake(ItemRegistry.BEETROOT_CAKE, Items.BEETROOT),
                new Cake(ItemRegistry.CHOCOLATE_CAKE, Items.COCOA_BEANS),
                new Cake(ItemRegistry.COOKIE_CAKE, Items.COOKIE),
                new Cake(ItemRegistry.GLOWBERRY_CAKE, Items.GLOW_BERRIES),
                new Cake(ItemRegistry.PAN_CAKE, Items.HONEY_BOTTLE),
                new Cake(ItemRegistry.SWEETBERRY_CAKE, Items.SWEET_BERRIES),
                new Cake(ItemRegistry.VANILLA_CAKE, Items.MILK_BUCKET)
        };
        for (Cake c : cakes) {
            String name = BuiltInRegistries.ITEM.getKey(c.result()).getPath();
            ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, c.result())
                    .pattern("ADA").pattern("BEB").pattern("CCC")
                    .define('A', Items.MILK_BUCKET).define('B', Items.SUGAR)
                    .define('C', Items.WHEAT).define('D', c.flavour()).define('E', Items.EGG)
                    .unlockedBy("has_ingredients", has(Items.SUGAR))
                    .save(output, NekomasFixed.id(name));
        }

        // Ancient dyes: amber/aqua mix a base dye with white; indigo/maroon come from flowers.
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemRegistry.AMBER_DYE, 2)
                .requires(ItemRegistry.MAROON_DYE).requires(Items.WHITE_DYE)
                .group("amber_dye").unlockedBy("has_dye", has(ItemRegistry.MAROON_DYE))
                .save(output, NekomasFixed.id("amber_dye"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemRegistry.AQUA_DYE, 2)
                .requires(ItemRegistry.INDIGO_DYE).requires(Items.WHITE_DYE)
                .group("aqua_dye").unlockedBy("has_dye", has(ItemRegistry.INDIGO_DYE))
                .save(output, NekomasFixed.id("aqua_dye"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemRegistry.INDIGO_DYE, 2)
                .requires(Items.PITCHER_PLANT)
                .group("indigo_dye").unlockedBy("has_pitcher_plant", has(Items.PITCHER_PLANT))
                .save(output, NekomasFixed.id("indigo_dye"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemRegistry.MAROON_DYE, 2)
                .requires(Items.TORCHFLOWER)
                .group("maroon_dye").unlockedBy("has_torchflower", has(Items.TORCHFLOWER))
                .save(output, NekomasFixed.id("maroon_dye"));

        // Pearl block: four pearls craft into one block.
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemRegistry.PEARL_BLOCK)
                .pattern("##").pattern("##").define('#', ItemRegistry.PEARL)
                .unlockedBy("has_pearl", has(ItemRegistry.PEARL))
                .save(output, NekomasFixed.id("pearl_block"));

        // Single-item recipes: glow torch and glistering melon (misc category).
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemRegistry.GLOW_TORCH, 4)
                .pattern("X").pattern("#").define('X', Items.GLOW_INK_SAC).define('#', Items.STICK)
                .unlockedBy("has_glow_ink_sac", has(Items.GLOW_INK_SAC))
                .save(output, NekomasFixed.id("glow_torch"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemRegistry.GLISTERING_MELON)
                .pattern("###").pattern("###").pattern("###").define('#', Items.GLISTERING_MELON_SLICE)
                .unlockedBy("has_glistering_melon_slice", has(Items.GLISTERING_MELON_SLICE))
                .save(output, NekomasFixed.id("glistering_melon"));

        // Redstone Striker: flint + gold + redstone.
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ItemRegistry.REDSTONE_STRIKER)
                .pattern("RG").pattern("FR")
                .define('R', Items.REDSTONE).define('G', Items.GOLD_INGOT).define('F', Items.FLINT)
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(output, NekomasFixed.id("redstone_striker"));

    }

    private void generateNautilusRecipes(RecipeOutput output) {
        // Base nautilus block: 2x2 nautilus shells. Variant crafts use the custom
        // nautilus_variant type (like 26.x crafting_transmute) so the trapped animal
        // component carries over to the result.
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemRegistry.NAUTILUS_BLOCK)
                .pattern("##").pattern("##").define('#', Items.NAUTILUS_SHELL)
                .unlockedBy("has_nautilus_shell", has(Items.NAUTILUS_SHELL))
                .save(output, NekomasFixed.id("nautilus_block"));
        nautilusVariant(output, "zombie_nautilus_block",
                Ingredient.of(ItemRegistry.NAUTILUS_BLOCK), Ingredient.of(Items.ROTTEN_FLESH),
                ItemRegistry.ZOMBIE_NAUTILUS_BLOCK,
                "has_nautilus_block", has(ItemRegistry.NAUTILUS_BLOCK));
        nautilusVariantTag(output, "coral_nautilus_block",
                Ingredient.of(ItemRegistry.ZOMBIE_NAUTILUS_BLOCK), ModTags.CORALS,
                ItemRegistry.CORAL_NAUTILUS_BLOCK,
                "has_zombie_nautilus_block", has(ItemRegistry.ZOMBIE_NAUTILUS_BLOCK));

        // NOTE: the vanilla cake / flower-dye recipe overrides (result air) stay hand-written
        // in resources. Fabric's recipe builders reject an air result ("Item must not be
        // minecraft:air"), so datagen can't express those void-result overrides.
    }

    private void generatePyrotechnicsRecipe(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemRegistry.PYROTECHNICS_TABLE)
                .pattern("DD").pattern("##").pattern("##")
                .define('D', Items.GUNPOWDER).define('#', ItemTags.PLANKS)
                .unlockedBy("has_gunpowder", has(Items.GUNPOWDER))
                .save(output, NekomasFixed.id("pyrotechnics_table"));
    }

    private void generateKilnRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemRegistry.KILN)
                .pattern("###").pattern("#D#").pattern("CCC")
                .define('#', Items.MUD_BRICKS).define('D', Items.FURNACE).define('C', Items.TERRACOTTA)
                .unlockedBy("has_furnace", has(Items.FURNACE))
                .save(output, NekomasFixed.id("kiln"));

        kiln(output, Items.SAND, Items.GLASS, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.CLAY, Items.TERRACOTTA, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.COBBLESTONE, Items.STONE, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.STONE, Items.SMOOTH_STONE, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.SANDSTONE, Items.SMOOTH_SANDSTONE, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.RED_SANDSTONE, Items.SMOOTH_RED_SANDSTONE, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.QUARTZ_BLOCK, Items.SMOOTH_QUARTZ, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.BASALT, Items.SMOOTH_BASALT, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.COBBLED_DEEPSLATE, Items.DEEPSLATE, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.STONE_BRICKS, Items.CRACKED_STONE_BRICKS, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.DEEPSLATE_BRICKS, Items.CRACKED_DEEPSLATE_BRICKS, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.DEEPSLATE_TILES, Items.CRACKED_DEEPSLATE_TILES, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.NETHER_BRICKS, Items.CRACKED_NETHER_BRICKS, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.POLISHED_BLACKSTONE_BRICKS, Items.CRACKED_POLISHED_BLACKSTONE_BRICKS, RecipeCategory.BUILDING_BLOCKS);
        kiln(output, Items.CLAY_BALL, Items.BRICK, RecipeCategory.MISC);
        kiln(output, Items.NETHERRACK, Items.NETHER_BRICK, RecipeCategory.MISC);
        kiln(output, Items.CHORUS_FRUIT, Items.POPPED_CHORUS_FRUIT, RecipeCategory.MISC);
        kiln(output, Items.WET_SPONGE, Items.SPONGE, RecipeCategory.MISC);

        for (AllDyes dye : AllDyes.values()) {
            Block baked = BlockDyeMap.TERRACOTTA.get(dye);
            Block glazed = BlockDyeMap.GLAZED_TERRACOTTA.get(dye);
            Item bakedItem = baked != null ? baked.asItem() : BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(dye.getSerializedName() + "_terracotta"));
            Item glazedItem = glazed != null ? glazed.asItem() : BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(dye.getSerializedName() + "_glazed_terracotta"));
            kiln(output, bakedItem, glazedItem, RecipeCategory.BUILDING_BLOCKS);
        }
    }

    private void kiln(RecipeOutput output, Item input, Item result, RecipeCategory category) {
        String name = BuiltInRegistries.ITEM.getKey(result).getPath() + "_from_kilning";
        CookingBookCategory bookCategory = category == RecipeCategory.MISC ? CookingBookCategory.MISC : CookingBookCategory.BLOCKS;
        new SimpleCookingRecipeBuilder(category, bookCategory, result, Ingredient.of(input), 0.4F, 100, KilnRecipe::new)
                .unlockedBy(getHasName(input), has(input))
                .save(output, NekomasFixed.id(name));
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        generateBaobabRecipes(output);
        generateHollowLogRecipes(output);
        generateStrippedHollowLogRecipes(output);
        generateCakesAndDyes(output);
        generateFlowerCrowns(output);
        generateTurtleRecipes(output);
        generateSlingshotRecipe(output);
        generateQuiverRecipe(output);
        generateTippedArrowRecipe(output);
        generateSickleRecipes(output);
        generateNautilusRecipes(output);
        generatePyrotechnicsRecipe(output);
        generateKilnRecipes(output);
        generateBoatRecipes(output);
        generateWildfireRecipes(output);
        generateSmithingEffects(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ItemRegistry.CLEAR_ITEM_FRAME)
                .requires(Items.ITEM_FRAME).requires(Items.PHANTOM_MEMBRANE)
                .unlockedBy("has_phantom_membrane", has(Items.PHANTOM_MEMBRANE))
                .save(output);

        for (AllDyes dye : AllDyes.values()) {
            Item dyeItem = dyeItem(dye);
            Item bricks = BlockDyeMap.BRICKS.get(dye).asItem();
            Item slab = BlockDyeMap.BRICK_SLAB.get(dye).asItem();
            Item stairs = BlockDyeMap.BRICK_STAIRS.get(dye).asItem();
            Item wall = BlockDyeMap.BRICK_WALL.get(dye).asItem();
            String c = dye.getSerializedName();

            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ItemRegistry.DYED_BRUSHES.get(dye))
                    .pattern("###")
                    .pattern("#B#")
                    .pattern("###")
                    .define('#', dyeItem)
                    .define('B', Items.BRUSH)
                    .group("dyed_brush")
                    .unlockedBy("has_brush", has(Items.BRUSH))
                    .save(output, NekomasFixed.id(c + "_dyed_brush"));

            ring(output, c + "_bricks_dyed", "dyed_bricks_dyed", Items.BRICKS, dyeItem,
                    bricks, 8, "has_plain_bricks", Items.BRICKS, "has_needed_dye", dyeItem);

            slabBuild(output, c + "_brick_slab", "dyed_brick_slab", bricks, slab, 6, "has_blocks", bricks);
            stonecutting(output, c + "_brick_slab_from_" + c + "_bricks_stonecutting", bricks, slab, 2, "has_blocks", bricks);
            ring(output, c + "_brick_slab_dyed", "dyed_brick_slab_dyed", Items.BRICK_SLAB, dyeItem,
                    slab, 8, "has_slab", Items.BRICK_SLAB, "has_needed_dye", dyeItem);

            stairsBuild(output, c + "_brick_stairs", "dyed_brick_stairs", bricks, stairs, "has_bricks", bricks);
            stonecutting(output, c + "_brick_stairs_from_" + c + "_bricks_stonecutting", bricks, stairs, 1, "has_bricks", bricks);
            ring(output, c + "_brick_stairs_dyed", "dyed_brick_stairs_dyed", Items.BRICK_STAIRS, dyeItem,
                    stairs, 8, "has_stairs", Items.BRICK_STAIRS, "has_needed_dye", dyeItem);

            wallBuild(output, c + "_brick_wall", "dyed_brick_wall", bricks, wall, "has_bricks", bricks);
            stonecutting(output, c + "_brick_wall_from_" + c + "_bricks_stonecutting", bricks, wall, 1, "has_bricks", bricks);
            ring(output, c + "_brick_wall_dyed", "dyed_brick_wall_dyed", Items.BRICK_WALL, dyeItem,
                    wall, 8, "has_walls", Items.BRICK_WALL, "has_needed_dye", dyeItem);

            recolour(output, "dye_" + c + "_spotted_wool", "spotted_wool",
                    allBut(blockItems(BlockDyeMap.SPOTTED_WOOL.values()), BlockDyeMap.SPOTTED_WOOL.get(dye).asItem()),
                    dyeItem, BlockDyeMap.SPOTTED_WOOL.get(dye).asItem(),
                    RecipeCategory.BUILDING_BLOCKS, "has_needed_dye", has(dyeItem));
            recolour(output, "dye_" + c + "_spotted_carpet", "spotted_carpet",
                    allBut(blockItems(BlockDyeMap.SPOTTED_CARPET.values()), BlockDyeMap.SPOTTED_CARPET.get(dye).asItem()),
                    dyeItem, BlockDyeMap.SPOTTED_CARPET.get(dye).asItem(),
                    RecipeCategory.DECORATIONS, "has_needed_dye", has(dyeItem));

            // Blame Akshaj
            carpetCraft(output, c + "_spotted_carpet",
                    BlockDyeMap.SPOTTED_WOOL.get(dye).asItem(),
                    BlockDyeMap.SPOTTED_CARPET.get(dye).asItem());
        }
        generateAncientWoolCarpet(output);
        generateAncientGlass(output);
        generateAncientCandle(output);
        generateAncientBed(output);
        banner(output, ItemRegistry.AMBER_BANNER, ItemRegistry.AMBER_WOOL);
        banner(output, ItemRegistry.AQUA_BANNER, ItemRegistry.AQUA_WOOL);
        banner(output, ItemRegistry.INDIGO_BANNER, ItemRegistry.INDIGO_WOOL);
        banner(output, ItemRegistry.MAROON_BANNER, ItemRegistry.MAROON_WOOL);
        generateAncientShulkerBox(output);
        generateAncientConcreteTerracotta(output);
        generateAncientGlazedTerracotta(output);

        BlockDyeMap.FROGLIGHT.forEach((dye, block) ->
                recolour(output, "dye_" + BuiltInRegistries.BLOCK.getKey(block).getPath(), "froglight",
                        allBut(blockItems(BlockDyeMap.FROGLIGHT.values()), block.asItem()),
                        dyeItem(dye), block.asItem(),
                        RecipeCategory.DECORATIONS, "has_item", has(ModTags.FROGLIGHTS_ITEM)));
    }

    private void generateWildfireRecipes(RecipeOutput output) {
        Item template = ItemRegistry.NETHER_HEART;
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(template), Ingredient.of(Items.SHIELD),
                        Ingredient.of(Items.NETHERITE_INGOT), RecipeCategory.COMBAT, ItemRegistry.WILDFIRE_SHIELD)
                .unlocks(getHasName(template), has(template))
                .save(output, NekomasFixed.id(getItemName(ItemRegistry.WILDFIRE_SHIELD)));
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(template), Ingredient.of(Items.TRIDENT),
                        Ingredient.of(Items.NETHERITE_INGOT), RecipeCategory.COMBAT, ItemRegistry.WILDFIRE_TRIDENT)
                .unlocks(getHasName(template), has(template))
                .save(output, NekomasFixed.id(getItemName(ItemRegistry.WILDFIRE_TRIDENT)));
        copySmithingTemplate(output, ItemRegistry.JEWEL_ARMOR_TRIM_SMITHING_TEMPLATE, Items.BLAZE_ROD);
        trimSmithing(output, ItemRegistry.JEWEL_ARMOR_TRIM_SMITHING_TEMPLATE, NekomasFixed.id("jewel_armor_trim_smithing_trim"));
        Item crownTemplate = ItemRegistry.CROWN_SMITHING_TEMPLATE;
        copySmithingTemplate(output, crownTemplate, Items.GOLD_INGOT);
        ItemRegistry.CROWNS.forEach((tier, crown) ->
                SmithingTransformRecipeBuilder.smithing(Ingredient.of(crownTemplate), Ingredient.of(tier.helmet),
                                Ingredient.of(ItemRegistry.NETHER_HEART), RecipeCategory.COMBAT, crown)
                        .unlocks(getHasName(crownTemplate), has(crownTemplate))
                        .save(output, NekomasFixed.id(getItemName(crown) + "_smithing")));
    }

    private void generateSmithingEffects(RecipeOutput output) {
        Ingredient echoShard = Ingredient.of(Items.ECHO_SHARD);
        Ingredient armor = Ingredient.of(ItemTags.TRIMMABLE_ARMOR);
        smithingEffect(output, "glowing_smithing", Items.GLOW_INK_SAC,
                new SmithingGlowingRecipe(Ingredient.of(Items.GLOW_INK_SAC), armor, Ingredient.of(Items.GLOW_INK_SAC)));
        smithingEffect(output, "echoing_fade_smithing", Items.ECHO_SHARD,
                new SmithingEchoingFadeRecipe(echoShard, armor, Ingredient.of(Items.PHANTOM_MEMBRANE)));
        smithingEffect(output, "echoing_pigment_smithing", Items.ECHO_SHARD,
                new SmithingEchoingPigmentRecipe(echoShard, armor, Ingredient.of(ItemTags.TRIM_MATERIALS)));
        smithingEffect(output, "echoing_twinkle_smithing", Items.ECHO_SHARD,
                new SmithingEchoingTwinkleRecipe(echoShard, armor, Ingredient.of(Items.GLOW_INK_SAC)));
    }

    private void smithingEffect(RecipeOutput output, String rid, Item unlock, Recipe<?> recipe) {
        ResourceLocation id = NekomasFixed.id(rid);
        output.accept(id, recipe, output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .addCriterion("has_" + BuiltInRegistries.ITEM.getKey(unlock).getPath(), has(unlock))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR)
                .build(NekomasFixed.id("recipes/decorations/" + rid)));
    }

    private void generateBoatRecipes(RecipeOutput output) {
        Item template = ItemRegistry.BOAT_UPGRADE_TEMPLATE;
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, template, 2)
                .pattern("#S#").pattern("#C#").pattern("###")
                .define('#', Items.DIAMOND).define('C', ItemTags.PLANKS).define('S', template)
                .unlockedBy(getHasName(template), has(template))
                .save(output);
        for (BoatWoods wood : BoatWoods.values()) {
            Item big = ItemRegistry.BIG_BOATS.get(wood);
            Item huge = ItemRegistry.HUGE_BOATS.get(wood);
            SmithingTransformRecipeBuilder.smithing(Ingredient.of(template), Ingredient.of(wood.boat.get()),
                            Ingredient.of(wood.planks.get()), RecipeCategory.TRANSPORTATION, big)
                    .unlocks(getHasName(template), has(template))
                    .save(output, NekomasFixed.id(getItemName(big) + "_smithing"));
            SmithingTransformRecipeBuilder.smithing(Ingredient.of(template), Ingredient.of(big),
                            Ingredient.of(wood.planks.get()), RecipeCategory.TRANSPORTATION, huge)
                    .unlocks(getHasName(template), has(template))
                    .save(output, NekomasFixed.id(getItemName(huge) + "_smithing"));
        }
    }

    private void generateTurtleRecipes(RecipeOutput output) {
        Item scute = Items.TURTLE_SCUTE;
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ItemRegistry.TURTLE_CHESTPLATE)
                .pattern("# #").pattern("###").pattern("###").define('#', scute)
                .unlockedBy("has_turtle_scute", has(scute))
                .save(output, NekomasFixed.id("turtle_chestplate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ItemRegistry.TURTLE_LEGGINGS)
                .pattern("###").pattern("# #").pattern("# #").define('#', scute)
                .unlockedBy("has_turtle_scute", has(scute))
                .save(output, NekomasFixed.id("turtle_leggings"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ItemRegistry.TURTLE_BOOTS)
                .pattern("# #").pattern("# #").define('#', scute)
                .unlockedBy("has_turtle_scute", has(scute))
                .save(output, NekomasFixed.id("turtle_boots"));
    }

    private void generateSlingshotRecipe(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ItemRegistry.SLINGSHOT)
                .pattern(" X")
                .pattern("#$")
                .define('X', Items.STRING)
                .define('#', Items.STICK)
                .define('$', Items.LEATHER)
                .unlockedBy("has_leather", has(Items.LEATHER))
                .save(output, NekomasFixed.id("slingshot"));
    }

    private void generateQuiverRecipe(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ItemRegistry.QUIVER)
                .pattern("SFS")
                .pattern("L L")
                .pattern("LLL")
                .define('S', Items.STRING)
                .define('F', Items.FEATHER)
                .define('L', Items.LEATHER)
                .unlockedBy("has_leather", has(Items.LEATHER))
                .save(output, NekomasFixed.id("quiver"));
    }

    private void generateTippedArrowRecipe(RecipeOutput output) {
        ResourceLocation id = NekomasFixed.id("tipped_custom_arrow");
        output.accept(id,
                new CustomTippedArrowRecipe(Ingredient.of(Items.ARROW), Ingredient.of(Items.POTION), new ItemStack(ItemRegistry.TIPPED_ARROW_CUSTOM)),
                output.advancement()
                        .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                        .addCriterion("has_arrow", has(Items.ARROW))
                        .addCriterion("has_potion", has(Items.POTION))
                        .rewards(AdvancementRewards.Builder.recipe(id))
                        .requirements(AdvancementRequirements.Strategy.OR)
                        .build(NekomasFixed.id("recipes/misc/tipped_custom_arrow")));
    }

    private void generateSickleRecipes(RecipeOutput output) {
        // 1.21.1 has no #minecraft:*_tool_materials item tags, so each tier uses its
        // matching material directly (wooden uses any planks, copper its ingot).
        sickleCraft(output, "wooden_sickle", ItemRegistry.WOODEN_SICKLE,
                Ingredient.of(ItemTags.PLANKS), "has_planks", has(ItemTags.PLANKS));
        sickleCraft(output, "stone_sickle", ItemRegistry.STONE_SICKLE,
                Ingredient.of(Items.COBBLESTONE), "has_cobblestone", has(Items.COBBLESTONE));
        sickleCraft(output, "copper_sickle", ItemRegistry.COPPER_SICKLE,
                Ingredient.of(Items.COPPER_INGOT), "has_copper_ingot", has(Items.COPPER_INGOT));
        sickleCraft(output, "iron_sickle", ItemRegistry.IRON_SICKLE,
                Ingredient.of(Items.IRON_INGOT), "has_iron_ingot", has(Items.IRON_INGOT));
        sickleCraft(output, "golden_sickle", ItemRegistry.GOLDEN_SICKLE,
                Ingredient.of(Items.GOLD_INGOT), "has_gold_ingot", has(Items.GOLD_INGOT));
        sickleCraft(output, "diamond_sickle", ItemRegistry.DIAMOND_SICKLE,
                Ingredient.of(Items.DIAMOND), "has_diamond", has(Items.DIAMOND));
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(ItemRegistry.DIAMOND_SICKLE),
                        Ingredient.of(Items.NETHERITE_INGOT),
                        RecipeCategory.COMBAT, ItemRegistry.NETHERITE_SICKLE)
                .unlocks("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(output, NekomasFixed.id("netherite_sickle"));
    }

    private void sickleCraft(RecipeOutput output, String id, Item result, Ingredient head,
                             String unlockName, Criterion<?> unlock) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern(" XX").pattern("X X").pattern("#  ")
                .define('X', head).define('#', Items.STICK)
                .unlockedBy(unlockName, unlock)
                .save(output, NekomasFixed.id(id));
    }

    private void generateAncientWoolCarpet(RecipeOutput output) {
        // Ancient-dye plain wool/carpet from the other wools / carpets + the ancient dye
        // (filtered out the target colour, like vanilla); carpet also has a base 2-wools craft.
        recolour(output, "dye_amber_wool", "wool", allBut(dyeableItems(VANILLA_WOOLS, BlockDyeMap.WOOL.values()), ItemRegistry.AMBER_WOOL),
                ItemRegistry.AMBER_DYE, ItemRegistry.AMBER_WOOL,
                RecipeCategory.BUILDING_BLOCKS, "has_needed_dye", has(ItemRegistry.AMBER_DYE));
        recolour(output, "dye_aqua_wool", "wool", allBut(dyeableItems(VANILLA_WOOLS, BlockDyeMap.WOOL.values()), ItemRegistry.AQUA_WOOL),
                ItemRegistry.AQUA_DYE, ItemRegistry.AQUA_WOOL,
                RecipeCategory.BUILDING_BLOCKS, "has_needed_dye", has(ItemRegistry.AQUA_DYE));
        recolour(output, "dye_indigo_wool", "wool", allBut(dyeableItems(VANILLA_WOOLS, BlockDyeMap.WOOL.values()), ItemRegistry.INDIGO_WOOL),
                ItemRegistry.INDIGO_DYE, ItemRegistry.INDIGO_WOOL,
                RecipeCategory.BUILDING_BLOCKS, "has_needed_dye", has(ItemRegistry.INDIGO_DYE));
        recolour(output, "dye_maroon_wool", "wool", allBut(dyeableItems(VANILLA_WOOLS, BlockDyeMap.WOOL.values()), ItemRegistry.MAROON_WOOL),
                ItemRegistry.MAROON_DYE, ItemRegistry.MAROON_WOOL,
                RecipeCategory.BUILDING_BLOCKS, "has_needed_dye", has(ItemRegistry.MAROON_DYE));

        recolour(output, "dye_amber_carpet", "wool_carpets", allBut(dyeableItems(VANILLA_CARPETS, BlockDyeMap.CARPET.values()), ItemRegistry.AMBER_CARPET),
                ItemRegistry.AMBER_DYE, ItemRegistry.AMBER_CARPET,
                RecipeCategory.DECORATIONS, "has_needed_dye", has(ItemRegistry.AMBER_DYE));
        recolour(output, "dye_aqua_carpet", "wool_carpets", allBut(dyeableItems(VANILLA_CARPETS, BlockDyeMap.CARPET.values()), ItemRegistry.AQUA_CARPET),
                ItemRegistry.AQUA_DYE, ItemRegistry.AQUA_CARPET,
                RecipeCategory.DECORATIONS, "has_needed_dye", has(ItemRegistry.AQUA_DYE));
        recolour(output, "dye_indigo_carpet", "wool_carpets", allBut(dyeableItems(VANILLA_CARPETS, BlockDyeMap.CARPET.values()), ItemRegistry.INDIGO_CARPET),
                ItemRegistry.INDIGO_DYE, ItemRegistry.INDIGO_CARPET,
                RecipeCategory.DECORATIONS, "has_needed_dye", has(ItemRegistry.INDIGO_DYE));
        recolour(output, "dye_maroon_carpet", "wool_carpets", allBut(dyeableItems(VANILLA_CARPETS, BlockDyeMap.CARPET.values()), ItemRegistry.MAROON_CARPET),
                ItemRegistry.MAROON_DYE, ItemRegistry.MAROON_CARPET,
                RecipeCategory.DECORATIONS, "has_needed_dye", has(ItemRegistry.MAROON_DYE));

        carpetCraft(output, "amber_carpet", ItemRegistry.AMBER_WOOL, ItemRegistry.AMBER_CARPET);
        carpetCraft(output, "aqua_carpet", ItemRegistry.AQUA_WOOL, ItemRegistry.AQUA_CARPET);
        carpetCraft(output, "indigo_carpet", ItemRegistry.INDIGO_WOOL, ItemRegistry.INDIGO_CARPET);
        carpetCraft(output, "maroon_carpet", ItemRegistry.MAROON_WOOL, ItemRegistry.MAROON_CARPET);
    }

    // Ancient-colour stained glass + panes. Three recipes per colour, mirroring main:
    //   {c}_stained_glass                     : dye-ring around glass     -> 8 block
    //   {c}_stained_glass_pane                : 6 coloured blocks          -> 16 pane
    //   {c}_stained_glass_pane_from_glass_pane: dye-ring around glass_pane -> 8 pane
    private void generateAncientGlass(RecipeOutput output) {
        record GlassSet(Item glass, Item pane, Item dye, Item glassPane) {
        }
        GlassSet[] sets = {
                new GlassSet(ItemRegistry.AMBER_STAINED_GLASS, ItemRegistry.AMBER_STAINED_GLASS_PANE, ItemRegistry.AMBER_DYE, Items.GLASS_PANE),
                new GlassSet(ItemRegistry.AQUA_STAINED_GLASS, ItemRegistry.AQUA_STAINED_GLASS_PANE, ItemRegistry.AQUA_DYE, Items.GLASS_PANE),
                new GlassSet(ItemRegistry.INDIGO_STAINED_GLASS, ItemRegistry.INDIGO_STAINED_GLASS_PANE, ItemRegistry.INDIGO_DYE, Items.GLASS_PANE),
                new GlassSet(ItemRegistry.MAROON_STAINED_GLASS, ItemRegistry.MAROON_STAINED_GLASS_PANE, ItemRegistry.MAROON_DYE, Items.GLASS_PANE),
        };
        for (GlassSet s : sets) {
            String name = BuiltInRegistries.ITEM.getKey(s.glass()).getPath(); // e.g. amber_stained_glass
            ring(output, name, "stained_glass", Items.GLASS, s.dye(), s.glass(), 8,
                    "has_glass", Items.GLASS, "has_needed_dye", s.dye());
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, s.pane(), 16)
                    .pattern("###").pattern("###").define('#', s.glass())
                    .group("stained_glass_pane").unlockedBy("has_stained_glass", has(s.glass()))
                    .save(output, NekomasFixed.id(name + "_pane"));
            ring(output, name + "_pane_from_glass_pane", "stained_glass_pane", Items.GLASS_PANE, s.dye(), s.pane(), 8,
                    "has_glass_pane", Items.GLASS_PANE, "has_needed_dye", s.dye());
        }
    }

    // Ancient-colour candles: dye + vanilla candle -> {c}_candle (unshaped, group dyed_candle).
    private void generateAncientCandle(RecipeOutput output) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ItemRegistry.AMBER_CANDLE)
                .requires(ItemRegistry.AMBER_DYE).requires(Items.CANDLE)
                .group("dyed_candle").unlockedBy("has_needed_dye", has(ItemRegistry.AMBER_DYE))
                .save(output, NekomasFixed.id("amber_candle"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ItemRegistry.AQUA_CANDLE)
                .requires(ItemRegistry.AQUA_DYE).requires(Items.CANDLE)
                .group("dyed_candle").unlockedBy("has_needed_dye", has(ItemRegistry.AQUA_DYE))
                .save(output, NekomasFixed.id("aqua_candle"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ItemRegistry.INDIGO_CANDLE)
                .requires(ItemRegistry.INDIGO_DYE).requires(Items.CANDLE)
                .group("dyed_candle").unlockedBy("has_needed_dye", has(ItemRegistry.INDIGO_DYE))
                .save(output, NekomasFixed.id("indigo_candle"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ItemRegistry.MAROON_CANDLE)
                .requires(ItemRegistry.MAROON_DYE).requires(Items.CANDLE)
                .group("dyed_candle").unlockedBy("has_needed_dye", has(ItemRegistry.MAROON_DYE))
                .save(output, NekomasFixed.id("maroon_candle"));
    }

    // Ancient-colour beds: a plain 3-wool + planks craft (like vanilla beds) plus a recolour
    // of any bed (#minecraft:beds) with the ancient dye. Main used crafting_transmute for the
    // latter; 1.21.1 uses the mod's recolour recipe instead.
    private void generateAncientBed(RecipeOutput output) {
        record BedSet(Item bed, Item wool, Item dye) {
        }
        BedSet[] sets = {
                new BedSet(ItemRegistry.AMBER_BED, ItemRegistry.AMBER_WOOL, ItemRegistry.AMBER_DYE),
                new BedSet(ItemRegistry.AQUA_BED, ItemRegistry.AQUA_WOOL, ItemRegistry.AQUA_DYE),
                new BedSet(ItemRegistry.INDIGO_BED, ItemRegistry.INDIGO_WOOL, ItemRegistry.INDIGO_DYE),
                new BedSet(ItemRegistry.MAROON_BED, ItemRegistry.MAROON_WOOL, ItemRegistry.MAROON_DYE),
        };
        for (BedSet s : sets) {
            String name = BuiltInRegistries.ITEM.getKey(s.bed()).getPath(); // e.g. amber_bed
            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, s.bed())
                    .pattern("DDD").pattern("###")
                    .define('D', s.wool()).define('#', ItemTags.PLANKS)
                    .group("bed").unlockedBy("has_wool", has(s.wool()))
                    .save(output, NekomasFixed.id(name));
            recolour(output, "dye_" + name, "bed_dye", allBut(dyeableItems(VANILLA_BEDS, BlockDyeMap.BED.values()), s.bed()), s.dye(), s.bed(),
                    RecipeCategory.DECORATIONS, "has_dye", has(s.dye()));
        }
    }

    // Ancient-colour shulker boxes: dye any other shulker box with the ancient dye
    // (filtered out the target colour, like vanilla). Main used crafting_transmute.
    private void generateAncientShulkerBox(RecipeOutput output) {
        record ShulkerSet(Item box, Item dye) {
        }
        ShulkerSet[] sets = {
                new ShulkerSet(ItemRegistry.AMBER_SHULKER_BOX, ItemRegistry.AMBER_DYE),
                new ShulkerSet(ItemRegistry.AQUA_SHULKER_BOX, ItemRegistry.AQUA_DYE),
                new ShulkerSet(ItemRegistry.INDIGO_SHULKER_BOX, ItemRegistry.INDIGO_DYE),
                new ShulkerSet(ItemRegistry.MAROON_SHULKER_BOX, ItemRegistry.MAROON_DYE),
        };
        for (ShulkerSet s : sets) {
            String name = BuiltInRegistries.ITEM.getKey(s.box()).getPath(); // e.g. amber_shulker_box
            recolour(output, name, "shulker_box_dye", allBut(dyeableItems(VANILLA_SHULKERS, BlockDyeMap.SHULKER_BOX.values()), s.box()),
                    s.dye(), s.box(),
                    RecipeCategory.DECORATIONS, "has_item", has(s.dye()));
        }
    }

    // Ancient-dye terracotta: plain terracotta dye-ring -> 8 baked terracotta (as main).
    // Ancient-dye concrete powder: dye + sand + gravel shapeless -> 8 powder (no concrete
    // craft; concrete is the hardened form that powder turns into on water contact).
    private void generateAncientConcreteTerracotta(RecipeOutput output) {
        record StoneSet(Item terracotta, Item powder, Item dye) {
        }
        StoneSet[] sets = {
                new StoneSet(ItemRegistry.AMBER_TERRACOTTA, ItemRegistry.AMBER_CONCRETE_POWDER, ItemRegistry.AMBER_DYE),
                new StoneSet(ItemRegistry.AQUA_TERRACOTTA, ItemRegistry.AQUA_CONCRETE_POWDER, ItemRegistry.AQUA_DYE),
                new StoneSet(ItemRegistry.INDIGO_TERRACOTTA, ItemRegistry.INDIGO_CONCRETE_POWDER, ItemRegistry.INDIGO_DYE),
                new StoneSet(ItemRegistry.MAROON_TERRACOTTA, ItemRegistry.MAROON_CONCRETE_POWDER, ItemRegistry.MAROON_DYE),
        };
        for (StoneSet s : sets) {
            String name = BuiltInRegistries.ITEM.getKey(s.terracotta()).getPath(); // e.g. amber_terracotta
            ring(output, name, "dyed_terracotta", Items.TERRACOTTA, s.dye(), s.terracotta(), 8,
                    "has_terracotta", Items.TERRACOTTA, "has_needed_dye", s.dye());
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, s.powder(), 8)
                    .requires(s.dye())
                    .requires(Items.SAND).requires(Items.SAND).requires(Items.SAND).requires(Items.SAND)
                    .requires(Items.GRAVEL).requires(Items.GRAVEL).requires(Items.GRAVEL).requires(Items.GRAVEL)
                    .group("concrete_powder")
                    .unlockedBy("has_sand", has(Items.SAND))
                    .unlockedBy("has_gravel", has(Items.GRAVEL))
                    .save(output, NekomasFixed.id(BuiltInRegistries.ITEM.getKey(s.powder()).getPath()));
        }
    }

    // Ancient-dye glazed terracotta: smelt the baked terracotta to glaze it (vanilla-style,
    // 0.1 xp / 200 ticks / blocks category). Unlocks on the baked terracotta item, matching main.
    private void generateAncientGlazedTerracotta(RecipeOutput output) {
        record GlazeSet(Item baked, Item glazed) {
        }
        GlazeSet[] sets = {
                new GlazeSet(ItemRegistry.AMBER_TERRACOTTA, ItemRegistry.AMBER_GLAZED_TERRACOTTA),
                new GlazeSet(ItemRegistry.AQUA_TERRACOTTA, ItemRegistry.AQUA_GLAZED_TERRACOTTA),
                new GlazeSet(ItemRegistry.INDIGO_TERRACOTTA, ItemRegistry.INDIGO_GLAZED_TERRACOTTA),
                new GlazeSet(ItemRegistry.MAROON_TERRACOTTA, ItemRegistry.MAROON_GLAZED_TERRACOTTA),
        };
        for (GlazeSet s : sets) {
            String name = BuiltInRegistries.ITEM.getKey(s.glazed()).getPath(); // e.g. amber_glazed_terracotta
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(s.baked()), RecipeCategory.BUILDING_BLOCKS,
                            s.glazed(), 0.1F, 200)
                    .unlockedBy("has_baked_terracotta", has(s.baked()))
                    .save(output, NekomasFixed.id(name));
        }
    }

    private void carpetCraft(RecipeOutput output, String rid, Item wool, Item carpet) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, carpet, 3)
                .pattern("##").define('#', wool)
                .group("carpet").unlockedBy("has_wool", has(wool))
                .save(output, NekomasFixed.id(rid));
    }

    private void ring(RecipeOutput output, String rid, String group, Item outside, Item inside,
                      Item result, int count, String cn1, Item c1, String cn2, Item c2) {
        // Dye-ring crafts unlock on the input block OR the dye (consistent across
        // all shapes; the base-bricks committed advancement already used both).
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .pattern("###")
                .pattern("#D#")
                .pattern("###")
                .define('#', outside)
                .define('D', inside)
                .group(group)
                .unlockedBy(cn1, has(c1))
                .unlockedBy(cn2, has(c2));
        builder.save(output, NekomasFixed.id(rid));
    }

    private void slabBuild(RecipeOutput output, String rid, String group, Item bricks, Item slab,
                           int count, String crit, Item critItem) {
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, slab, count)
                .pattern("###")
                .define('#', bricks)
                .group(group)
                .unlockedBy(crit, has(critItem));
        builder.save(output, NekomasFixed.id(rid));
    }

    private void stairsBuild(RecipeOutput output, String rid, String group, Item bricks, Item stairs,
                             String crit, Item critItem) {
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', bricks)
                .group(group)
                .unlockedBy(crit, has(critItem));
        builder.save(output, NekomasFixed.id(rid));
    }

    private void wallBuild(RecipeOutput output, String rid, String group, Item bricks, Item wall,
                           String crit, Item critItem) {
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, wall, 6)
                .pattern("###")
                .pattern("###")
                .define('#', bricks)
                .group(group)
                .unlockedBy(crit, has(critItem));
        builder.save(output, NekomasFixed.id(rid));
    }

    private void stonecutting(RecipeOutput output, String rid, Item input, Item result, int count,
                              String crit, Item critItem) {
        SingleItemRecipeBuilder builder = count == 1
                ? SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, result)
                : SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, result, count);
        builder.unlockedBy(crit, has(critItem));
        builder.save(output, NekomasFixed.id(rid));
    }

    private void recolour(RecipeOutput output, String rid, String group,
                          Ingredient input, Item material,
                          Item result, RecipeCategory category,
                          String criterionName, Criterion<?> criterion) {
        ShapelessRecipeBuilder.shapeless(category, result)
                .requires(input)
                .requires(material)
                .group(group)
                .unlockedBy(criterionName, criterion)
                .save(output, NekomasFixed.id(rid));
    }

    private void recolourTag(RecipeOutput output, String rid, String group,
                             Ingredient input, net.minecraft.tags.TagKey<Item> material,
                             Item result, RecipeCategory category,
                             String criterionName, Criterion<?> criterion) {
        ShapelessRecipeBuilder.shapeless(category, result)
                .requires(input)
                .requires(material)
                .group(group)
                .unlockedBy(criterionName, criterion)
                .save(output, NekomasFixed.id(rid));
    }

    private void nautilusVariant(RecipeOutput output, String rid,
                                 Ingredient input, Ingredient material, Item result,
                                 String criterionName, Criterion<?> criterion) {
        // Advancement must live at recipes/misc/<rid> like vanilla builders emit, so pass
        // the recipe id through a wrapper that appends the holder path.
        output.accept(NekomasFixed.id(rid),
                new net.greenjab.nekomasfixed.registry.recipe.NautilusVariantRecipe(
                        "nautilus_deco", input, material, result.getDefaultInstance()),
                output.advancement()
                        .addCriterion(criterionName, criterion)
                        .rewards(net.minecraft.advancements.AdvancementRewards.Builder.recipe(NekomasFixed.id(rid)))
                        .requirements(net.minecraft.advancements.AdvancementRequirements.Strategy.OR)
                        .build(NekomasFixed.id("recipes/misc/" + rid)));
    }

    private void nautilusVariantTag(RecipeOutput output, String rid,
                                    Ingredient input, net.minecraft.tags.TagKey<Item> material, Item result,
                                    String criterionName, Criterion<?> criterion) {
        nautilusVariant(output, rid, input, Ingredient.of(material), result, criterionName, criterion);
    }
}
