package net.greenjab.nekomasfixed.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.greenjab.nekomasfixed.registry.block.BaobabFruitBlock;
import net.greenjab.nekomasfixed.registry.block.GhostPepperShrubBlock;
import net.greenjab.nekomasfixed.registry.block.MelonBlock;
import net.greenjab.nekomasfixed.registry.registries.BlockRegistry;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.storage.loot.IntRange;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.CopyBlockState;
import net.minecraft.world.level.storage.loot.functions.LimitCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

/**
 * Generates the colour-suite block loot tables.
 * Slabs use createSlabItemTable so the double (stacked) state drops 2 items
 * (vanilla-correct; main used dropSelf which dropped only 1). All others self-drop.
 */
public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    private static boolean isModBlock(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals("nekomasfixed");
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
        super.generate((key, table) -> output.accept(key, table.setRandomSequence(key.location())));
    }

    @Override
    public void generate() {
        BlockDyeMap.BRICKS.values().forEach(this::dropSelf);
        // Slabs use createSlabItemTable so the double (stacked) state drops 2
        // (vanilla-correct; main used dropSelf which dropped only 1). The builder
        // must be registered explicitly via add(Block, builder).
        BlockDyeMap.BRICK_SLAB.values().forEach(block -> this.add(block, createSlabItemTable(block)));
        BlockDyeMap.BRICK_STAIRS.values().forEach(this::dropSelf);
        BlockDyeMap.BRICK_WALL.values().forEach(this::dropSelf);
        BlockDyeMap.SPOTTED_WOOL.values().forEach(this::dropSelf);
        BlockDyeMap.SPOTTED_CARPET.values().forEach(this::dropSelf);
        // WOOL/CARPET maps mix mod ancient blocks; filter so vanilla blocks are never overridden.
        BlockDyeMap.WOOL.values().stream().filter(ModLootTableProvider::isModBlock).forEach(this::dropSelf);
        BlockDyeMap.CARPET.values().stream().filter(ModLootTableProvider::isModBlock).forEach(this::dropSelf);
        for (Block banner : new Block[]{BlockRegistry.AMBER_BANNER, BlockRegistry.AQUA_BANNER, BlockRegistry.INDIGO_BANNER, BlockRegistry.MAROON_BANNER}) {
            this.add(banner, this::createBannerDrop);
        }
        // Stained glass + panes are silk-touch only (Vanilla-correct: glass drops nothing
        // without silk touch). Filter to mod blocks so vanilla glass loot is untouched.
        BlockDyeMap.STAINED_GLASS.values().stream()
                .filter(ModLootTableProvider::isModBlock)
                .forEach(block -> this.add(block, createSilkTouchOnlyTable(block)));
        BlockDyeMap.STAINED_GLASS_PANE.values().stream()
                .filter(ModLootTableProvider::isModBlock)
                .forEach(block -> this.add(block, createSilkTouchOnlyTable(block)));
        // Candles drop 1-4 based on the candles state (vanilla createCandleDrops shape).
        BlockDyeMap.CANDLE.values().stream()
                .filter(ModLootTableProvider::isModBlock)
                .forEach(block -> this.add(block, createCandleDrops(block)));
        // Beds drop only from the head half (vanilla single-prop condition table).
        BlockDyeMap.BED.values().stream()
                .filter(ModLootTableProvider::isModBlock)
                .forEach(block -> this.add(block,
                        createSinglePropConditionTable(block, BedBlock.PART, BedPart.HEAD)));
        // Shulker boxes drop themselves preserving container/custom-name/lock (vanilla shape).
        BlockDyeMap.SHULKER_BOX.values().stream()
                .filter(ModLootTableProvider::isModBlock)
                .forEach(block -> this.add(block, createShulkerBoxDrop(block)));
        // Terracotta / concrete / concrete powder self-drop; filtered to mod blocks.
        BlockDyeMap.TERRACOTTA.values().stream().filter(ModLootTableProvider::isModBlock).forEach(this::dropSelf);
        BlockDyeMap.CONCRETE.values().stream().filter(ModLootTableProvider::isModBlock).forEach(this::dropSelf);
        BlockDyeMap.CONCRETE_POWDER.values().stream().filter(ModLootTableProvider::isModBlock).forEach(this::dropSelf);
        // Glazed terracotta self-drops (vanilla glazed terracotta). Filtered to mod blocks.
        BlockDyeMap.GLAZED_TERRACOTTA.values().stream().filter(ModLootTableProvider::isModBlock).forEach(this::dropSelf);
        // Some dye maps mix in vanilla blocks (e.g. 3 vanilla froglights in the 20-colour
        // FROGLIGHT set). Only emit loot for mod blocks; never override vanilla ones.
        BlockDyeMap.FROGLIGHT.values().stream()
                .filter(ModLootTableProvider::isModBlock)
                .forEach(this::dropSelf);

        this.dropSelf(BlockRegistry.BAOBAB_BUTTON);
        this.dropSelf(BlockRegistry.BAOBAB_DOOR);
        this.dropSelf(BlockRegistry.BAOBAB_FENCE);
        this.dropSelf(BlockRegistry.BAOBAB_FENCE_GATE);
        this.dropSelf(BlockRegistry.BAOBAB_HANGING_SIGN);
        this.dropSelf(BlockRegistry.BAOBAB_LOG);
        this.dropSelf(BlockRegistry.BAOBAB_WOOD);
        this.dropSelf(BlockRegistry.STRIPPED_BAOBAB_LOG);
        this.dropSelf(BlockRegistry.STRIPPED_BAOBAB_WOOD);
        this.dropSelf(BlockRegistry.BAOBAB_PLANKS);
        this.dropSelf(BlockRegistry.BAOBAB_PRESSURE_PLATE);
        this.dropSelf(BlockRegistry.BAOBAB_SAPLING);
        this.dropSelf(BlockRegistry.BAOBAB_SIGN);
        this.dropSelf(BlockRegistry.BAOBAB_STAIRS);
        this.dropSelf(BlockRegistry.BAOBAB_TRAPDOOR);
        this.add(BlockRegistry.BAOBAB_SLAB, createSlabItemTable(BlockRegistry.BAOBAB_SLAB));

        // Hollow-log family: all 12 are plain self-drop (their planks craft is via
        // recipes, and the pot-drop is handled in the block entity, not the loot table).
        this.dropSelf(BlockRegistry.HOLLOW_OAK_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_SPRUCE_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_BIRCH_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_JUNGLE_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_ACACIA_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_DARK_OAK_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_MANGROVE_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_CHERRY_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_BAMBOO_BLOCK);
        this.dropSelf(BlockRegistry.HOLLOW_CRIMSON_STEM);
        this.dropSelf(BlockRegistry.HOLLOW_WARPED_STEM);
        this.dropSelf(BlockRegistry.HOLLOW_BAOBAB_LOG);
        // Stripped variants self-drop too (port needs datagen loot so mining them
        // returns the item; upstream 26.x relied on vanilla spill, no loot table).
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_OAK_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_SPRUCE_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_BIRCH_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_JUNGLE_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_ACACIA_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_DARK_OAK_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_MANGROVE_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_CHERRY_LOG);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_BAMBOO_BLOCK);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_CRIMSON_STEM);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_WARPED_STEM);
        this.dropSelf(BlockRegistry.HOLLOW_STRIPPED_BAOBAB_LOG);

        // Simple self-drop + silk-touch tables migrated from the hand-written resources.
        this.dropSelf(BlockRegistry.GLOW_TORCH);
        // glow_wall_torch has no item of its own — mine it and it must drop the standing glow_torch item.
        this.add(BlockRegistry.GLOW_WALL_TORCH, createSingleItemTable(ItemRegistry.GLOW_TORCH));
        this.dropSelf(BlockRegistry.PEARL_BLOCK);
        this.dropSelf(BlockRegistry.ROPE);
        // Geyser is mined silk-touch-only (faithful to main).
        this.add(BlockRegistry.GEYSER, createSilkTouchOnlyTable(BlockRegistry.GEYSER));
        this.dropSelf(BlockRegistry.CORRUPTED_BEACON);
        this.dropSelf(BlockRegistry.KILN);
        this.dropSelf(BlockRegistry.TERMITE_BLOCK);
        this.add(BlockRegistry.TERMITE_HIVE, LootTable.lootTable().withPool(this.applyExplosionCondition(BlockRegistry.TERMITE_HIVE,
                LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(BlockRegistry.TERMITE_HIVE)
                                .apply(CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                                        .include(ComponentRegistry.TERMITES)
                                        .when(this.hasSilkTouch()))))));
        this.dropSelf(BlockRegistry.PYROTECHNICS_TABLE);
        // Ghost pepper shrub: age-gated drops with Fortune (mirrors main's three state pools;
        // ages 0-1 drop nothing).
        Holder<Enchantment> fortune = this.registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
        this.add(BlockRegistry.GHOST_PEPPER_SHRUB, LootTable.lootTable()
                .withPool(ghostPepperPool(4, 2, 3, fortune))
                .withPool(ghostPepperPool(3, 1, 2, fortune))
                .withPool(ghostPepperPool(2, 0, 1, fortune))
                .apply(ApplyExplosionDecay.explosionDecay()));

        // Migrated from the hand-written loot resources: clocks drop the clock item carrying
        // stored_time (copy_components from the BE); the wall clock drops the standing clock item.
        this.add(BlockRegistry.CLOCK, clockDrop());
        this.add(BlockRegistry.WALL_CLOCK, clockDrop());
        // Goat horn block drops nothing.
        this.add(BlockRegistry.GOAT_HORN, LootTable.lootTable());
        // Enderman head: both floor and wall drop the standing head item.
        this.add(BlockRegistry.ENDERMAN_HEAD, createSingleItemTable(ItemRegistry.ENDERMAN_HEAD));
        this.add(BlockRegistry.WALL_ENDERMAN_HEAD, createSingleItemTable(ItemRegistry.ENDERMAN_HEAD));
        // Clams drop themselves carrying their BE data/state.
        this.add(BlockRegistry.CLAM, clamDrop(ItemRegistry.CLAM));
        this.add(BlockRegistry.CLAM_BLUE, clamDrop(ItemRegistry.CLAM_BLUE));
        this.add(BlockRegistry.CLAM_PINK, clamDrop(ItemRegistry.CLAM_PINK));
        this.add(BlockRegistry.CLAM_PURPLE, clamDrop(ItemRegistry.CLAM_PURPLE));
        // Nautilus blocks drop themselves carrying the trapped animal (animal component)
        // plus the occupied block state (main uses copy_components minecraft:animal, which
        // in 1.21.1 resolves to the mod's own animal component with the same path).
        this.add(BlockRegistry.NAUTILUS_BLOCK, nautilusDrop(BlockRegistry.NAUTILUS_BLOCK, ItemRegistry.NAUTILUS_BLOCK));
        this.add(BlockRegistry.ZOMBIE_NAUTILUS_BLOCK, nautilusDrop(BlockRegistry.ZOMBIE_NAUTILUS_BLOCK, ItemRegistry.ZOMBIE_NAUTILUS_BLOCK));
        this.add(BlockRegistry.CORAL_NAUTILUS_BLOCK, nautilusDrop(BlockRegistry.CORAL_NAUTILUS_BLOCK, ItemRegistry.CORAL_NAUTILUS_BLOCK));

        this.add(BlockRegistry.BAOBAB_LEAVES, createLeavesDrops(BlockRegistry.BAOBAB_LEAVES, BlockRegistry.BAOBAB_SAPLING, 0.1F, 0.133F, 0.166F, 0.2F));
        LootItemCondition.Builder ripe = LootItemBlockStatePropertyCondition.hasBlockStateProperties(BlockRegistry.BAOBAB_FRUIT)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(BaobabFruitBlock.AGE, 1));
        this.add(BlockRegistry.BAOBAB_FRUIT, this.applyExplosionDecay(BlockRegistry.BAOBAB_FRUIT, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(ItemRegistry.BAOBAB_FRUIT).when(ripe)
                                .otherwise(LootItem.lootTableItem(ItemRegistry.BAOBAB_SEEDS))))
                .withPool(LootPool.lootPool()
                        .when(ripe)
                        .add(LootItem.lootTableItem(ItemRegistry.BAOBAB_SEEDS)
                                .apply(ApplyBonusCount.addBonusBinomialDistributionCount(fortune, 0.5714286F, 2))))));
        StatePropertiesPredicate.Builder whole = StatePropertiesPredicate.Builder.properties();
        for (BooleanProperty corner : new BooleanProperty[]{MelonBlock.CORNER_1, MelonBlock.CORNER_2, MelonBlock.CORNER_3, MelonBlock.CORNER_4,
                MelonBlock.CORNER_5, MelonBlock.CORNER_6, MelonBlock.CORNER_7, MelonBlock.CORNER_8}) {
            whole.hasProperty(corner, true);
        }
        this.add(BlockRegistry.GLISTERING_MELON, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(BlockRegistry.GLISTERING_MELON)
                                .when(this.hasSilkTouch())
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(BlockRegistry.GLISTERING_MELON).setProperties(whole))
                                .otherwise(this.applyExplosionDecay(BlockRegistry.GLISTERING_MELON, LootItem.lootTableItem(Items.GLISTERING_MELON_SLICE)
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 7)))
                                        .apply(ApplyBonusCount.addUniformBonusCount(fortune))
                                        .apply(LimitCount.limitCount(IntRange.upperBound(9))))))));
    }

    // One age-gated pepper pool: uniform count [min, max] plus the Fortune uniform-bonus roll.
    private LootPool.Builder ghostPepperPool(int age, int min, int max, Holder<Enchantment> fortune) {
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(BlockRegistry.GHOST_PEPPER_SHRUB)
                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(GhostPepperShrubBlock.AGE, age)))
                .add(LootItem.lootTableItem(ItemRegistry.GHOST_PEPPER)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                        .apply(ApplyBonusCount.addUniformBonusCount(fortune, 1)));
    }

    // minecraft:clock / wall_clock drop the clock item + its stored_time from the block entity.
    private LootTable.Builder clockDrop() {
        LootPool.Builder pool = LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(BlockRegistry.CLOCK.asItem())
                        .apply(CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                                .include(ComponentRegistry.STORED_TIME)));
        return LootTable.lootTable().withPool(pool);
    }

    // Clams drop themselves preserving custom name / container / lock / loot + the clam state.
    private LootTable.Builder clamDrop(Item item) {
        LootPool.Builder pool = LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(item)
                        .apply(CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                                .include(DataComponents.CUSTOM_NAME)
                                .include(DataComponents.CONTAINER)
                                .include(DataComponents.LOCK)
                                .include(DataComponents.CONTAINER_LOOT)
                                .include(ComponentRegistry.CLAM_STATE)));
        return LootTable.lootTable().withPool(pool);
    }

    // Nautilus blocks drop themselves preserving the trapped animal + occupied state.
    private LootTable.Builder nautilusDrop(Block block, Item item) {
        LootPool.Builder pool = LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(item)
                        .apply(CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                                .include(DataComponents.CUSTOM_NAME)
                                .include(DataComponents.LOCK)
                                .include(DataComponents.CONTAINER_LOOT)
                                .include(ComponentRegistry.ANIMAL))
                        .apply(CopyBlockState.copyState(block)
                                .copy(net.greenjab.nekomasfixed.registry.block.NautilusBlock.OCCUPIED)));
        return LootTable.lootTable().withPool(pool);
    }
}
