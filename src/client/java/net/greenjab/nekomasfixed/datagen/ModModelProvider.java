package net.greenjab.nekomasfixed.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.block.TermitehiveBlock;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    private static Block[] spottedWoolBlocks() {
        return new Block[]{
                BlockRegistry.WHITE_SPOTTED_WOOL,
                BlockRegistry.LIGHT_GRAY_SPOTTED_WOOL,
                BlockRegistry.GRAY_SPOTTED_WOOL,
                BlockRegistry.BLACK_SPOTTED_WOOL,
                BlockRegistry.BROWN_SPOTTED_WOOL,
                BlockRegistry.RED_SPOTTED_WOOL,
                BlockRegistry.ORANGE_SPOTTED_WOOL,
                BlockRegistry.YELLOW_SPOTTED_WOOL,
                BlockRegistry.LIME_SPOTTED_WOOL,
                BlockRegistry.GREEN_SPOTTED_WOOL,
                BlockRegistry.CYAN_SPOTTED_WOOL,
                BlockRegistry.LIGHT_BLUE_SPOTTED_WOOL,
                BlockRegistry.BLUE_SPOTTED_WOOL,
                BlockRegistry.PURPLE_SPOTTED_WOOL,
                BlockRegistry.MAGENTA_SPOTTED_WOOL,
                BlockRegistry.PINK_SPOTTED_WOOL,
                BlockRegistry.AMBER_SPOTTED_WOOL,
                BlockRegistry.AQUA_SPOTTED_WOOL,
                BlockRegistry.INDIGO_SPOTTED_WOOL,
                BlockRegistry.MAROON_SPOTTED_WOOL,
        };
    }

    private static Block[] spottedCarpetBlocks() {
        return new Block[]{
                BlockRegistry.WHITE_SPOTTED_CARPET,
                BlockRegistry.LIGHT_GRAY_SPOTTED_CARPET,
                BlockRegistry.GRAY_SPOTTED_CARPET,
                BlockRegistry.BLACK_SPOTTED_CARPET,
                BlockRegistry.BROWN_SPOTTED_CARPET,
                BlockRegistry.RED_SPOTTED_CARPET,
                BlockRegistry.ORANGE_SPOTTED_CARPET,
                BlockRegistry.YELLOW_SPOTTED_CARPET,
                BlockRegistry.LIME_SPOTTED_CARPET,
                BlockRegistry.GREEN_SPOTTED_CARPET,
                BlockRegistry.CYAN_SPOTTED_CARPET,
                BlockRegistry.LIGHT_BLUE_SPOTTED_CARPET,
                BlockRegistry.BLUE_SPOTTED_CARPET,
                BlockRegistry.PURPLE_SPOTTED_CARPET,
                BlockRegistry.MAGENTA_SPOTTED_CARPET,
                BlockRegistry.PINK_SPOTTED_CARPET,
                BlockRegistry.AMBER_SPOTTED_CARPET,
                BlockRegistry.AQUA_SPOTTED_CARPET,
                BlockRegistry.INDIGO_SPOTTED_CARPET,
                BlockRegistry.MAROON_SPOTTED_CARPET,
        };
    }

    private static Block[][] brickFamilies() {
        return new Block[][]{
                {BlockRegistry.WHITE_BRICKS, BlockRegistry.WHITE_BRICK_SLAB, BlockRegistry.WHITE_BRICK_STAIRS, BlockRegistry.WHITE_BRICK_WALL},
                {BlockRegistry.ORANGE_BRICKS, BlockRegistry.ORANGE_BRICK_SLAB, BlockRegistry.ORANGE_BRICK_STAIRS, BlockRegistry.ORANGE_BRICK_WALL},
                {BlockRegistry.MAGENTA_BRICKS, BlockRegistry.MAGENTA_BRICK_SLAB, BlockRegistry.MAGENTA_BRICK_STAIRS, BlockRegistry.MAGENTA_BRICK_WALL},
                {BlockRegistry.LIGHT_BLUE_BRICKS, BlockRegistry.LIGHT_BLUE_BRICK_SLAB, BlockRegistry.LIGHT_BLUE_BRICK_STAIRS, BlockRegistry.LIGHT_BLUE_BRICK_WALL},
                {BlockRegistry.YELLOW_BRICKS, BlockRegistry.YELLOW_BRICK_SLAB, BlockRegistry.YELLOW_BRICK_STAIRS, BlockRegistry.YELLOW_BRICK_WALL},
                {BlockRegistry.LIME_BRICKS, BlockRegistry.LIME_BRICK_SLAB, BlockRegistry.LIME_BRICK_STAIRS, BlockRegistry.LIME_BRICK_WALL},
                {BlockRegistry.PINK_BRICKS, BlockRegistry.PINK_BRICK_SLAB, BlockRegistry.PINK_BRICK_STAIRS, BlockRegistry.PINK_BRICK_WALL},
                {BlockRegistry.GRAY_BRICKS, BlockRegistry.GRAY_BRICK_SLAB, BlockRegistry.GRAY_BRICK_STAIRS, BlockRegistry.GRAY_BRICK_WALL},
                {BlockRegistry.LIGHT_GRAY_BRICKS, BlockRegistry.LIGHT_GRAY_BRICK_SLAB, BlockRegistry.LIGHT_GRAY_BRICK_STAIRS, BlockRegistry.LIGHT_GRAY_BRICK_WALL},
                {BlockRegistry.CYAN_BRICKS, BlockRegistry.CYAN_BRICK_SLAB, BlockRegistry.CYAN_BRICK_STAIRS, BlockRegistry.CYAN_BRICK_WALL},
                {BlockRegistry.PURPLE_BRICKS, BlockRegistry.PURPLE_BRICK_SLAB, BlockRegistry.PURPLE_BRICK_STAIRS, BlockRegistry.PURPLE_BRICK_WALL},
                {BlockRegistry.BLUE_BRICKS, BlockRegistry.BLUE_BRICK_SLAB, BlockRegistry.BLUE_BRICK_STAIRS, BlockRegistry.BLUE_BRICK_WALL},
                {BlockRegistry.BROWN_BRICKS, BlockRegistry.BROWN_BRICK_SLAB, BlockRegistry.BROWN_BRICK_STAIRS, BlockRegistry.BROWN_BRICK_WALL},
                {BlockRegistry.GREEN_BRICKS, BlockRegistry.GREEN_BRICK_SLAB, BlockRegistry.GREEN_BRICK_STAIRS, BlockRegistry.GREEN_BRICK_WALL},
                {BlockRegistry.RED_BRICKS, BlockRegistry.RED_BRICK_SLAB, BlockRegistry.RED_BRICK_STAIRS, BlockRegistry.RED_BRICK_WALL},
                {BlockRegistry.BLACK_BRICKS, BlockRegistry.BLACK_BRICK_SLAB, BlockRegistry.BLACK_BRICK_STAIRS, BlockRegistry.BLACK_BRICK_WALL},
                {BlockRegistry.AMBER_BRICKS, BlockRegistry.AMBER_BRICK_SLAB, BlockRegistry.AMBER_BRICK_STAIRS, BlockRegistry.AMBER_BRICK_WALL},
                {BlockRegistry.AQUA_BRICKS, BlockRegistry.AQUA_BRICK_SLAB, BlockRegistry.AQUA_BRICK_STAIRS, BlockRegistry.AQUA_BRICK_WALL},
                {BlockRegistry.INDIGO_BRICKS, BlockRegistry.INDIGO_BRICK_SLAB, BlockRegistry.INDIGO_BRICK_STAIRS, BlockRegistry.INDIGO_BRICK_WALL},
                {BlockRegistry.MAROON_BRICKS, BlockRegistry.MAROON_BRICK_SLAB, BlockRegistry.MAROON_BRICK_STAIRS, BlockRegistry.MAROON_BRICK_WALL},
        };
    }

    private static final ModelTemplate SPAWN_EGG = new ModelTemplate(Optional.of(ResourceLocation.withDefaultNamespace("item/template_spawn_egg")), Optional.empty());
    private static final ModelTemplate[] CANDLES = {ModelTemplates.CANDLE, ModelTemplates.TWO_CANDLES, ModelTemplates.THREE_CANDLES, ModelTemplates.FOUR_CANDLES};
    private static final String[] CANDLE_SUFFIXES = {"_one_candle", "_two_candles", "_three_candles", "_four_candles"};

    private static void woolAndCarpet(BlockModelGenerators generator, Block wool, Block carpet) {
        generator.createTrivialCube(wool);
        generator.createTrivialBlock(carpet,
                TexturedModel.CARPET.updateTexture(mapping ->
                        mapping.put(TextureSlot.WOOL, TextureMapping.wool(wool).get(TextureSlot.WOOL))));
    }

    private static void candle(BlockModelGenerators generator, Block candle) {
        generator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(candle).with(
                PropertyDispatch.properties(BlockStateProperties.CANDLES, BlockStateProperties.LIT).generate((count, lit) -> {
                    String suffix = lit ? "_lit" : "";
                    ResourceLocation model = CANDLES[count - 1].createWithSuffix(candle, CANDLE_SUFFIXES[count - 1] + suffix,
                            TextureMapping.cube(TextureMapping.getBlockTexture(candle, suffix)), generator.modelOutput);
                    return Variant.variant().with(VariantProperties.MODEL, model);
                })));
        generator.createSimpleFlatItemModel(candle.asItem());
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        Block[] wools = spottedWoolBlocks();
        Block[] carpets = spottedCarpetBlocks();
        for (int i = 0; i < wools.length; i++) {
            woolAndCarpet(generator, wools[i], carpets[i]);
        }
        BlockDyeMap.WOOL.forEach((dye, wool) -> woolAndCarpet(generator, wool, BlockDyeMap.CARPET.get(dye)));
        BlockDyeMap.STAINED_GLASS.forEach((dye, glass) -> generator.createGlassBlocks(glass, BlockDyeMap.STAINED_GLASS_PANE.get(dye)));

        for (Block block : BlockDyeMap.TERRACOTTA.values()) generator.createTrivialCube(block);
        for (Block block : BlockDyeMap.CONCRETE.values()) generator.createTrivialCube(block);
        for (Block block : BlockDyeMap.CONCRETE_POWDER.values()) generator.createTrivialCube(block);
        generator.createColoredBlockWithStateRotations(TexturedModel.GLAZED_TERRACOTTA, BlockDyeMap.GLAZED_TERRACOTTA.values().toArray(Block[]::new));

        generator.createTrivialCube(BlockRegistry.TERMITE_BLOCK);
        ResourceLocation hive = TexturedModel.CUBE.create(BlockRegistry.TERMITE_HIVE, generator.modelOutput);
        ResourceLocation hiveTermite = ModelTemplates.CUBE_ALL.createWithSuffix(BlockRegistry.TERMITE_HIVE, "_termite",
                TextureMapping.cube(TextureMapping.getBlockTexture(BlockRegistry.TERMITE_HIVE, "_termite")), generator.modelOutput);
        generator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(BlockRegistry.TERMITE_HIVE).with(
                PropertyDispatch.property(TermitehiveBlock.TERMITES).generate(termites ->
                        Variant.variant().with(VariantProperties.MODEL, termites == 0 ? hive : hiveTermite))));

        BlockDyeMap.FROGLIGHT.values().stream()
                .filter(block -> BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(NekomasFixed.NAMESPACE))
                .forEach(block -> generator.createRotatedPillarWithHorizontalVariant(block, TexturedModel.COLUMN, TexturedModel.COLUMN_HORIZONTAL));
        BlockDyeMap.CANDLE.values().forEach(block -> candle(generator, block));
        BlockDyeMap.SHULKER_BOX.values().forEach(generator::createShulkerBox);
        BlockDyeMap.BED.forEach((dye, bed) -> generator.createBedItem(bed, BlockDyeMap.WOOL.get(dye)));
        generator.blockEntityModels(NekomasFixed.id("block/bed"), Blocks.OAK_PLANKS)
                .createWithoutBlockItem(BlockDyeMap.BED.values().toArray(Block[]::new));

        for (Block[] family : brickFamilies()) {
            generator.family(family[0]).slab(family[1]).stairs(family[2]).wall(family[3]);
            generator.delegateItemModel(family[0], ModelLocationUtils.getModelLocation(family[0]));
        }

        generator.family(BlockRegistry.BAOBAB_PLANKS)
                .slab(BlockRegistry.BAOBAB_SLAB)
                .stairs(BlockRegistry.BAOBAB_STAIRS)
                .fence(BlockRegistry.BAOBAB_FENCE)
                .fenceGate(BlockRegistry.BAOBAB_FENCE_GATE)
                .button(BlockRegistry.BAOBAB_BUTTON)
                .pressurePlate(BlockRegistry.BAOBAB_PRESSURE_PLATE);
        generator.delegateItemModel(BlockRegistry.BAOBAB_PLANKS,
                ModelLocationUtils.getModelLocation(BlockRegistry.BAOBAB_PLANKS));
        generator.woodProvider(BlockRegistry.BAOBAB_LOG).logWithHorizontal(BlockRegistry.BAOBAB_LOG).wood(BlockRegistry.BAOBAB_WOOD);
        generator.woodProvider(BlockRegistry.STRIPPED_BAOBAB_LOG).logWithHorizontal(BlockRegistry.STRIPPED_BAOBAB_LOG).wood(BlockRegistry.STRIPPED_BAOBAB_WOOD);
        generator.createDoor(BlockRegistry.BAOBAB_DOOR);
        generator.createOrientableTrapdoor(BlockRegistry.BAOBAB_TRAPDOOR);
        generator.blockEntityModels(BlockRegistry.BAOBAB_SIGN, BlockRegistry.BAOBAB_PLANKS)
                .createWithoutBlockItem(BlockRegistry.BAOBAB_SIGN, BlockRegistry.BAOBAB_WALL_SIGN);
        generator.createSimpleFlatItemModel(BlockRegistry.BAOBAB_SIGN.asItem());
        generator.createHangingSign(BlockRegistry.STRIPPED_BAOBAB_LOG, BlockRegistry.BAOBAB_HANGING_SIGN, BlockRegistry.BAOBAB_WALL_HANGING_SIGN);
        generator.createTrivialBlock(BlockRegistry.BAOBAB_LEAVES, TexturedModel.LEAVES);
        generator.createCrossBlockWithDefaultItem(BlockRegistry.BAOBAB_SAPLING, BlockModelGenerators.TintState.NOT_TINTED);
        generator.createTrivialCube(BlockRegistry.PEARL_BLOCK);

        generator.blockEntityModels(NekomasFixed.id("block/banner"), Blocks.OAK_PLANKS)
                .createWithCustomBlockItemModel(ModelTemplates.BANNER_INVENTORY,
                        BlockRegistry.AMBER_BANNER, BlockRegistry.AQUA_BANNER, BlockRegistry.INDIGO_BANNER, BlockRegistry.MAROON_BANNER)
                .createWithoutBlockItem(
                        BlockRegistry.AMBER_WALL_BANNER, BlockRegistry.AQUA_WALL_BANNER, BlockRegistry.INDIGO_WALL_BANNER, BlockRegistry.MAROON_WALL_BANNER);
    }

    private static void generateQuiver(ItemModelGenerators generator) {
        ResourceLocation empty = ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(ItemRegistry.QUIVER, "_empty"),
                TextureMapping.layer0(TextureMapping.getItemTexture(ItemRegistry.QUIVER, "_empty")), generator.output);
        ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(ItemRegistry.QUIVER),
                TextureMapping.layer0(ItemRegistry.QUIVER), generator.output, (location, textures) -> {
                    JsonObject predicate = new JsonObject();
                    predicate.addProperty(NekomasFixed.id("empty").toString(), 1);
                    JsonObject override = new JsonObject();
                    override.add("predicate", predicate);
                    override.addProperty("model", empty.toString());
                    JsonArray overrides = new JsonArray();
                    overrides.add(override);
                    JsonObject model = ModelTemplates.FLAT_ITEM.createBaseTemplate(location, textures);
                    model.add("overrides", overrides);
                    return model;
                });
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        ItemRegistry.DYED_BRUSHES.values().forEach(brush -> generator.generateFlatItem(brush, ModelTemplates.FLAT_ITEM));
        ModelTemplates.TWO_LAYERED_ITEM.create(ModelLocationUtils.getModelLocation(ItemRegistry.TIPPED_ARROW_CUSTOM),
                TextureMapping.layered(NekomasFixed.id("item/custom_tipped_arrow_base"), NekomasFixed.id("item/custom_tipped_arrow_head")),
                generator.output);
        generateQuiver(generator);
        ItemRegistry.FLOWER_CROWNS.values().forEach(crown -> generator.generateFlatItem(crown, ModelTemplates.FLAT_ITEM));
        ItemRegistry.GOAT_HORN_HELMETS.values().forEach(helmet -> generator.generateArmorTrims((ArmorItem) helmet));
        generator.generateFlatItem(ItemRegistry.BOAT_UPGRADE_TEMPLATE, ModelTemplates.FLAT_ITEM);
        ItemRegistry.BIG_BOATS.values().forEach(boat -> generator.generateFlatItem(boat, ModelTemplates.FLAT_ITEM));
        ItemRegistry.HUGE_BOATS.values().forEach(boat -> generator.generateFlatItem(boat, ModelTemplates.FLAT_ITEM));
        generator.generateFlatItem(ItemRegistry.NETHER_HEART, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ItemRegistry.WILDFIRE_TRIDENT, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ItemRegistry.JEWEL_ARMOR_TRIM_SMITHING_TEMPLATE, ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(ItemRegistry.CROWN_SMITHING_TEMPLATE, ModelTemplates.FLAT_ITEM);
        ItemRegistry.CROWNS.values().forEach(crown -> generator.generateArmorTrims((ArmorItem) crown));

        for (Item item : new Item[]{ItemRegistry.AMBER_DYE, ItemRegistry.AQUA_DYE, ItemRegistry.INDIGO_DYE, ItemRegistry.MAROON_DYE,
                ItemRegistry.PEARL, ItemRegistry.GHOST_PEPPER, ItemRegistry.BAOBAB_SEEDS, ItemRegistry.BAOBAB_BOAT,
                ItemRegistry.BAOBAB_CHEST_BOAT, ItemRegistry.REDSTONE_STRIKER,
                ItemRegistry.TURTLE_CHESTPLATE, ItemRegistry.TURTLE_LEGGINGS, ItemRegistry.TURTLE_BOOTS}) {
            generator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
        for (Item item : new Item[]{ItemRegistry.ANCHOR, ItemRegistry.WOODEN_SICKLE, ItemRegistry.STONE_SICKLE,
                ItemRegistry.COPPER_SICKLE, ItemRegistry.IRON_SICKLE, ItemRegistry.GOLDEN_SICKLE,
                ItemRegistry.DIAMOND_SICKLE, ItemRegistry.NETHERITE_SICKLE}) {
            generator.generateFlatItem(item, ModelTemplates.FLAT_HANDHELD_ITEM);
        }
        for (Item egg : new Item[]{ItemRegistry.MOOBLOOM_SPAWN_EGG, ItemRegistry.DERELICT_SPAWN_EGG, ItemRegistry.DRENCHED_SPAWN_EGG,
                ItemRegistry.RIME_SPAWN_EGG, ItemRegistry.SUSPICIOUS_SPIDER_SPAWN_EGG, ItemRegistry.WILDFIRE_SPAWN_EGG,
                ItemRegistry.TERMITE_SPAWN_EGG}) {
            generator.generateFlatItem(egg, SPAWN_EGG);
        }
    }
}