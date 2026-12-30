package net.greenjab.nekomasfixed.registry.registries;

import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.block.*;
import net.greenjab.nekomasfixed.registry.block.cauldron.*;
import net.greenjab.nekomasfixed.registry.block.enums.ClamType;
import net.greenjab.nekomasfixed.registry.block.enums.NautilusBlockType;
import net.greenjab.nekomasfixed.registry.worldgen.ModConfiguredFeatures;
import net.greenjab.nekomasfixed.util.EctolumBlockDyeMap;
import net.greenjab.nekomasfixed.util.ExtraDyes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jspecify.annotations.NonNull;

import java.util.HashSet;
import java.util.Optional;
import java.util.function.Function;

import static com.google.common.collect.Sets.union;
import static net.greenjab.nekomasfixed.util.EctolumBlockDyeMap.*;
import static net.minecraft.world.level.block.Blocks.buttonProperties;
import static net.minecraft.world.level.block.Blocks.leavesProperties;
import static net.minecraft.world.level.block.entity.BlockEntityType.BED;

public class BlockRegistry {

    public static final Block CLAM = register("clam", settings -> new ClamBlock(ClamType.REGULAR, settings),
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1F).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY));
    public static final Block CLAM_BLUE = register("clam_blue", settings -> new ClamBlock(ClamType.BLUE, settings),
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(1F).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY));
    public static final Block CLAM_PINK = register("clam_pink", settings -> new ClamBlock(ClamType.PINK, settings),
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1F).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY));
    public static final Block CLAM_PURPLE = register("clam_purple", settings -> new ClamBlock(ClamType.PURPLE, settings),
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1F).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY));
    public static final Block PEARL_BLOCK = register("pearl_block", BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).instrument(NoteBlockInstrument.BASEDRUM)
            .sound(SoundType.CALCITE).requiresCorrectToolForDrops().strength(0.75F));

    public static final Block NAUTILUS_BLOCK = register("nautilus_block", settings -> new NautilusBlock(NautilusBlockType.REGULAR, settings), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1F).sound(SoundType.CORAL_BLOCK).pushReaction(PushReaction.DESTROY));
    public static final Block ZOMBIE_NAUTILUS_BLOCK = register("zombie_nautilus_block", settings -> new NautilusBlock(NautilusBlockType.ZOMBIE, settings), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1F).sound(SoundType.CORAL_BLOCK).pushReaction(PushReaction.DESTROY));
    public static final Block CORAL_NAUTILUS_BLOCK = register("coral_nautilus_block",settings -> new NautilusBlock(NautilusBlockType.CORAL, settings), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1F).sound(SoundType.CORAL_BLOCK).pushReaction(PushReaction.DESTROY));
    public static final Block GLISTERING_MELON = register("glistering_melon", settings -> new MelonBlock(true, settings), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1F).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY));
    public static final Block GEYSER = register("geyser", GeyserBlock::new , BlockBehaviour.Properties.of().randomTicks().strength(0.5f, 0.5f).lightLevel(state -> Blocks.LAVA.defaultBlockState().getLightEmission()));
    public static final Block KILN = register("kiln", KilnBlock::new,BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM)
            .sound(SoundType.GILDED_BLACKSTONE).requiresCorrectToolForDrops().strength(3.5f));
    public static final Block PYROTECHNICS_TABLE = register("pyrotechnics_table", PyrotechnicsTableBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.5F).sound(SoundType.WOOD).ignitedByLava());
    public static final Block ENDERMAN_HEAD = register("enderman_head", FloorEndermanHeadHead::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(1F).sound(SoundType.METAL).pushReaction(PushReaction.DESTROY).instrument(NoteBlockInstrument.CUSTOM_HEAD));
    public static final Block WALL_ENDERMAN_HEAD = register("wall_enderman_head", WallEndermanHeadHead::new, copyLootTable(ENDERMAN_HEAD, true).mapColor(MapColor.COLOR_BLACK).strength(1F).sound(SoundType.METAL).pushReaction(PushReaction.DESTROY));
    public static final Block GLOW_TORCH = register(
            "glow_torch",
            GlowTorchBlock::new,
            BlockBehaviour.Properties.of()
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> state.getValue(BlockStateProperties.WATERLOGGED) ? 13 : 0)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block GLOW_WALL_TORCH = register(
            "glow_wall_torch",
            WallGlowTorchBlock::new,
            copyLootTable(GLOW_TORCH, true)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> state.getValue(BlockStateProperties.WATERLOGGED) ? 13 : 0)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block SWEETBERRY_CAKE = register("sweetberry_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));
    public static final Block PAN_CAKE = register("pan_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));
    public static final Block GLOWBERRY_CAKE = register("glowberry_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));
    public static final Block APPLE_CAKE = register("apple_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));
    public static final Block VANILLA_CAKE = register("vanilla_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));
    public static final Block COOKIE_CAKE = register("cookie_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));
    public static final Block CHOCOLATE_CAKE = register("chocolate_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));
    public static final Block BEETROOT_CAKE = register("beetroot_cake", StackedCakeBlock::new, BlockBehaviour.Properties.of().lightLevel(state -> state.getValue(StackedCakeBlock.LIT)?3:0));

    static BlockSetType BAOBAB_BLOCKSETTYPE = BlockSetType.register(new BlockSetType("baobab"));
    static WoodType BAOBAB_WOODTYPE = WoodType.register(new WoodType("baobab", BAOBAB_BLOCKSETTYPE));
    public static final Block BAOBAB_LOG = register("baobab_log", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(MapColor.WOOD));
    public static final Block BAOBAB_WOOD = register("baobab_wood", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD));
    public static final Block STRIPPED_BAOBAB_LOG = register(
            "stripped_baobab_log", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG));
    public static final Block STRIPPED_BAOBAB_WOOD = register(
            "stripped_baobab_wood", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD));
    public static final Block BAOBAB_PLANKS = register("baobab_planks", BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));
    public static final Block BAOBAB_STAIRS = registerOldStairsBlock("baobab_stairs", BAOBAB_PLANKS);
    public static final Block BAOBAB_SLAB = register(
            "baobab_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BAOBAB_FENCE = register(
            "baobab_fence",
            FenceBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(BAOBAB_PLANKS.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BAOBAB_FENCE_GATE = register(
            "baobab_fence_gate",
            settings -> new FenceGateBlock(BAOBAB_WOODTYPE, settings),
            BlockBehaviour.Properties.of().mapColor(BAOBAB_PLANKS.defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BAOBAB_DOOR = register(
            "baobab_door",
            settings -> new DoorBlock(BAOBAB_BLOCKSETTYPE, settings),
            BlockBehaviour.Properties.of()
                    .mapColor(BAOBAB_PLANKS.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(3.0F)
                    .noOcclusion()
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BAOBAB_TRAPDOOR = register(
            "baobab_trapdoor",
            settings -> new TrapDoorBlock(BAOBAB_BLOCKSETTYPE, settings),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(3.0F)
                    .noOcclusion()
                    .isValidSpawn(Blocks::never)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BAOBAB_PRESSURE_PLATE = register(
            "baobab_pressure_plate",
            settings -> new PressurePlateBlock(BAOBAB_BLOCKSETTYPE, settings),
            BlockBehaviour.Properties.of()
                    .mapColor(BAOBAB_PLANKS.defaultMapColor())
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(0.5F)
                    .pushReaction(PushReaction.DESTROY).ignitedByLava()
    );
    public static final Block BAOBAB_BUTTON = register(
            "baobab_button",settings -> new ButtonBlock(BAOBAB_BLOCKSETTYPE, 30, settings), buttonProperties().ignitedByLava()
    );
    public static final Block BAOBAB_LEAVES = register("baobab_leaves", settings -> new UntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), settings), leavesProperties(SoundType.GRASS));
    public static final Block BAOBAB_SAPLING = register("baobab_sapling",(settings) -> new SaplingBlock(new TreeGrower("nekomasfixed:baobab",  Optional.of(ModConfiguredFeatures.BAOBAB_KEY),Optional.empty(), Optional.empty()),  settings), BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_SAPLING));
    public static final Block BAOBAB_FRUIT = register("baobab_fruit", BaobabFruitBlock::new, BlockBehaviour.Properties.of().randomTicks().strength(0.2f).isViewBlocking(BlockRegistry::never).ignitedByLava().instabreak());
    public static final Block ROPE = register("rope", RopeBlock::new, BlockBehaviour.Properties.of().strength(0.2f).isRedstoneConductor(BlockRegistry::never).ignitedByLava().noCollision());
    public static final Block BAOBAB_SHELF = register(
            "baobab_shelf",
            ShelfBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(BAOBAB_PLANKS.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2f,3.0F)
                    .sound(SoundType.SHELF).ignitedByLava()
    );
    public static final Block BAOBAB_SIGN = register(
            "baobab_sign",
            settings -> new StandingSignBlock(BAOBAB_WOODTYPE, settings),
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).ignitedByLava()
    );
    public static final Block BAOBAB_WALL_SIGN = register(
            "baobab_wall_sign",
            settings -> new WallSignBlock(BAOBAB_WOODTYPE, settings),
            copyLootTable(BAOBAB_SIGN, true).mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).ignitedByLava()
    );
    public static final Block BAOBAB_HANGING_SIGN = register(
            "baobab_hanging_sign",
            settings -> new CeilingHangingSignBlock(BAOBAB_WOODTYPE, settings),
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).ignitedByLava()
    );
    public static final Block BAOBAB_WALL_HANGING_SIGN = register(
            "baobab_wall_hanging_sign",
            settings -> new WallHangingSignBlock(BAOBAB_WOODTYPE, settings),
            copyLootTable(BAOBAB_HANGING_SIGN, true).mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).ignitedByLava()
    );

    public static final Block TERMITE_BLOCK = register("termite_block", BlockBehaviour.Properties.of().strength(1f));
    public static final Block TERMITE_HIVE = register("termite_hive", TermitehiveBlock::new, BlockBehaviour.Properties.of().strength(1f));
    public static final Block HOLLOW_OAK_LOG = register("hollow_oak_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_SPRUCE_LOG = register("hollow_spruce_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_BIRCH_LOG = register("hollow_birch_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_JUNGLE_LOG = register("hollow_jungle_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_ACACIA_LOG = register("hollow_acacia_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_DARK_OAK_LOG = register("hollow_dark_oak_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_MANGROVE_LOG = register("hollow_mangrove_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_CHERRY_LOG = register("hollow_cherry_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_PALE_OAK_LOG = register("hollow_pale_oak_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.PALE_OAK_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_BAMBOO_BLOCK = register("hollow_bamboo_block", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_BLOCK).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_CRIMSON_STEM = register("hollow_crimson_stem", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_HYPHAE).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_WARPED_STEM = register("hollow_warped_stem", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_HYPHAE).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));
    public static final Block HOLLOW_BAOBAB_LOG = register("hollow_baobab_log", HollowLogBlock::new , BlockBehaviour.Properties.ofFullCopy(BAOBAB_LOG).lightLevel(state -> state.getValue(HollowLogBlock.LIGHT_LEVEL)));


    public static final Block GOAT_HORN = register("horn", GoatHornBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).lightLevel(state -> state.getValue(GoatHornBlock.TORCH).getLight()).strength(0.2F).sound(SoundType.TUFF).pushReaction(PushReaction.DESTROY));
    public static final Block CLOCK = registerVanilla("clock", FloorClockBlock::new, BlockBehaviour.Properties.of().noCollision().mapColor(MapColor.COLOR_YELLOW).strength(0.2F).sound(SoundType.METAL).pushReaction(PushReaction.DESTROY));
    public static final Block WALL_CLOCK = registerVanilla("wall_clock", WallClockBlock::new, copyLootTable(CLOCK, true).noCollision().mapColor(MapColor.COLOR_YELLOW).strength(0.2F).sound(SoundType.METAL).pushReaction(PushReaction.DESTROY));
    public static Block HONEY_CAULDRON = null;
    public static Block MAGMA_CAULDRON = null;
    public static Block SLIME_CAULDRON = null;
    public static Block ICE_CAULDRON = null;
    public static Block SOUP_CAULDRON = null;




    public static final Block AMBER_WOOL = register("amber_wool", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sound(SoundType.WOOL).ignitedByLava());
    public static final Block AQUA_WOOL = register("aqua_wool", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sound(SoundType.WOOL).ignitedByLava());
    public static final Block INDIGO_WOOL = register("indigo_wool", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sound(SoundType.WOOL).ignitedByLava());
    public static final Block MAROON_WOOL = register("maroon_wool", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sound(SoundType.WOOL).ignitedByLava());
    public static final Block AMBER_CARPET = register("amber_carpet", (settings) -> new WoolCarpetBlock(DyeColor.YELLOW, settings), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.1F).sound(SoundType.WOOL).ignitedByLava());
    public static final Block AQUA_CARPET = register("aqua_carpet", (settings) -> new WoolCarpetBlock(DyeColor.LIGHT_BLUE, settings),BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.1F).sound(SoundType.WOOL).ignitedByLava());
    public static final Block INDIGO_CARPET = register("indigo_carpet", (settings) -> new WoolCarpetBlock(DyeColor.MAGENTA, settings), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).strength(0.1F).sound(SoundType.WOOL).ignitedByLava());
    public static final Block MAROON_CARPET = register("maroon_carpet", (settings) -> new WoolCarpetBlock(DyeColor.RED, settings), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.1F).sound(SoundType.WOOL).ignitedByLava());

    public static final Block AMBER_TERRACOTTA = register("amber_terracotta", BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).strength(0.70F).explosionResistance(4.2F).requiresCorrectToolForDrops());
    public static final Block AQUA_TERRACOTTA = register("aqua_terracotta", BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).strength(0.70F).explosionResistance(4.2F).requiresCorrectToolForDrops());
    public static final Block INDIGO_TERRACOTTA = register("indigo_terracotta", BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).strength(0.70F).explosionResistance(4.2F).requiresCorrectToolForDrops());
    public static final Block MAROON_TERRACOTTA = register("maroon_terracotta", BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).strength(0.70F).explosionResistance(4.2F).requiresCorrectToolForDrops());

    public static final Block AMBER_CONCRETE = register("amber_concrete", BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.8F));
    public static final Block AQUA_CONCRETE = register("aqua_concrete", BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.8F));
    public static final Block INDIGO_CONCRETE = register("indigo_concrete", BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.8F));
    public static final Block MAROON_CONCRETE = register("maroon_concrete", BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.8F));
    public static final Block AMBER_CONCRETE_POWDER = register("amber_concrete_powder", (settings) -> new ConcretePowderBlock(AMBER_CONCRETE, settings), BlockBehaviour.Properties.of().mapColor(DyeColor.YELLOW).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND));
    public static final Block AQUA_CONCRETE_POWDER = register("aqua_concrete_powder", (settings) -> new ConcretePowderBlock(AQUA_CONCRETE, settings), BlockBehaviour.Properties.of().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND));
    public static final Block MAROON_CONCRETE_POWDER = register("maroon_concrete_powder", (settings) -> new ConcretePowderBlock(MAROON_CONCRETE, settings), BlockBehaviour.Properties.of().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND));
    public static final Block INDIGO_CONCRETE_POWDER = register("indigo_concrete_powder", (settings) -> new ConcretePowderBlock(INDIGO_CONCRETE, settings), BlockBehaviour.Properties.of().mapColor(DyeColor.MAGENTA).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sound(SoundType.SAND));

    public static final Block AMBER_GLAZED_TERRACOTTA = register("amber_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).strength(1.4F).explosionResistance(4.2F).requiresCorrectToolForDrops());
    public static final Block AQUA_GLAZED_TERRACOTTA = register("aqua_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).strength(1.4F).explosionResistance(4.2F).requiresCorrectToolForDrops());
    public static final Block INDIGO_GLAZED_TERRACOTTA = register("indigo_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).strength(1.4F).explosionResistance(4.2F).requiresCorrectToolForDrops());
    public static final Block MAROON_GLAZED_TERRACOTTA = register("maroon_glazed_terracotta", GlazedTerracottaBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).strength(1.4F).explosionResistance(4.2F).requiresCorrectToolForDrops());

    public static final Block AMBER_STAINED_GLASS = registerStainedGlassBlock("amber_stained_glass", DyeColor.YELLOW);
    public static final Block AQUA_STAINED_GLASS = registerStainedGlassBlock("aqua_stained_glass", DyeColor.LIGHT_BLUE);
    public static final Block INDIGO_STAINED_GLASS = registerStainedGlassBlock("indigo_stained_glass", DyeColor.MAGENTA);
    public static final Block MAROON_STAINED_GLASS = registerStainedGlassBlock("maroon_stained_glass", DyeColor.RED);
    public static final Block AMBER_STAINED_GLASS_PANE = registerStainedGlassPaneBlock("amber_stained_glass_pane", DyeColor.YELLOW);
    public static final Block AQUA_STAINED_GLASS_PANE = registerStainedGlassPaneBlock("aqua_stained_glass_pane", DyeColor.LIGHT_BLUE);
    public static final Block INDIGO_STAINED_GLASS_PANE = registerStainedGlassPaneBlock("indigo_stained_glass_pane", DyeColor.MAGENTA);
    public static final Block MAROON_STAINED_GLASS_PANE = registerStainedGlassPaneBlock("maroon_stained_glass_pane", DyeColor.RED);

    public static final Block AMBER_SHULKER_BOX = registerShulkerBoxBlock("amber_shulker_box", DyeColor.YELLOW);
    public static final Block AQUA_SHULKER_BOX = registerShulkerBoxBlock("aqua_shulker_box", DyeColor.LIGHT_BLUE);
    public static final Block INDIGO_SHULKER_BOX = registerShulkerBoxBlock("indigo_shulker_box", DyeColor.MAGENTA);
    public static final Block MAROON_SHULKER_BOX = registerShulkerBoxBlock("maroon_shulker_box", DyeColor.RED);

    public static final Block AMBER_BED = registerBed("amber_bed", DyeColor.YELLOW);
    public static final Block AQUA_BED = registerBed("aqua_bed", DyeColor.LIGHT_BLUE);
    public static final Block INDIGO_BED = registerBed("indigo_bed", DyeColor.MAGENTA);
    public static final Block MAROON_BED = registerBed("maroon_bed", DyeColor.RED);

    public static final Block AMBER_CANDLE = register("amber_candle", CandleBlock::new, createCandleSettings(MapColor.COLOR_YELLOW));
    public static final Block AQUA_CANDLE = register("aqua_candle", CandleBlock::new, createCandleSettings(MapColor.WARPED_NYLIUM));
    public static final Block INDIGO_CANDLE = register("indigo_candle", CandleBlock::new, createCandleSettings(MapColor.ICE));
    public static final Block MAROON_CANDLE = register("maroon_candle", CandleBlock::new, createCandleSettings(MapColor.CRIMSON_HYPHAE));


    public static final Block WHITE_BRICKS = registerBricks("white_bricks", DyeColor.WHITE);
    public static final Block ORANGE_BRICKS = registerBricks("orange_bricks", DyeColor.ORANGE);
    public static final Block MAGENTA_BRICKS = registerBricks("magenta_bricks", DyeColor.MAGENTA);
    public static final Block LIGHT_BLUE_BRICKS = registerBricks("light_blue_bricks", DyeColor.LIGHT_BLUE);
    public static final Block YELLOW_BRICKS = registerBricks("yellow_bricks", DyeColor.YELLOW);
    public static final Block LIME_BRICKS = registerBricks("lime_bricks", DyeColor.LIME);
    public static final Block PINK_BRICKS = registerBricks("pink_bricks", DyeColor.PINK);
    public static final Block GRAY_BRICKS = registerBricks("gray_bricks", DyeColor.GRAY);
    public static final Block LIGHT_GRAY_BRICKS = registerBricks("light_gray_bricks", DyeColor.LIGHT_GRAY);
    public static final Block CYAN_BRICKS = registerBricks("cyan_bricks", DyeColor.CYAN);
    public static final Block PURPLE_BRICKS = registerBricks("purple_bricks", DyeColor.PURPLE);
    public static final Block BLUE_BRICKS = registerBricks("blue_bricks", DyeColor.BLUE);
    public static final Block BROWN_BRICKS = registerBricks("brown_bricks", DyeColor.BROWN);
    public static final Block GREEN_BRICKS = registerBricks("green_bricks", DyeColor.GREEN);
    public static final Block RED_BRICKS = registerBricks("red_bricks", DyeColor.RED);
    public static final Block BLACK_BRICKS = registerBricks("black_bricks", DyeColor.BLACK);
    public static final Block AMBER_BRICKS = registerBricks("amber_bricks", ExtraDyes.AMBER);
    public static final Block AQUA_BRICKS = registerBricks("aqua_bricks", ExtraDyes.AQUA);
    public static final Block INDIGO_BRICKS = registerBricks("indigo_bricks", ExtraDyes.INDIGO);
    public static final Block MAROON_BRICKS = registerBricks("maroon_bricks", ExtraDyes.MAROON);

    public static final Block WHITE_BRICK_SLAB = registerBrickSlab("white_brick_slab", DyeColor.WHITE);
    public static final Block LIGHT_GRAY_BRICK_SLAB = registerBrickSlab("light_gray_brick_slab", DyeColor.LIGHT_GRAY);
    public static final Block GRAY_BRICK_SLAB = registerBrickSlab("gray_brick_slab", DyeColor.GRAY);
    public static final Block BLACK_BRICK_SLAB = registerBrickSlab("black_brick_slab", DyeColor.BLACK);
    public static final Block BROWN_BRICK_SLAB = registerBrickSlab("brown_brick_slab", DyeColor.BROWN);
    public static final Block RED_BRICK_SLAB = registerBrickSlab("red_brick_slab", DyeColor.RED);
    public static final Block ORANGE_BRICK_SLAB = registerBrickSlab("orange_brick_slab", DyeColor.ORANGE);
    public static final Block YELLOW_BRICK_SLAB = registerBrickSlab("yellow_brick_slab", DyeColor.YELLOW);
    public static final Block LIME_BRICK_SLAB = registerBrickSlab("lime_brick_slab", DyeColor.LIME);
    public static final Block GREEN_BRICK_SLAB = registerBrickSlab("green_brick_slab", DyeColor.GREEN);
    public static final Block CYAN_BRICK_SLAB = registerBrickSlab("cyan_brick_slab", DyeColor.CYAN);
    public static final Block LIGHT_BLUE_BRICK_SLAB = registerBrickSlab("light_blue_brick_slab", DyeColor.LIGHT_BLUE);
    public static final Block BLUE_BRICK_SLAB = registerBrickSlab("blue_brick_slab", DyeColor.BLUE);
    public static final Block PURPLE_BRICK_SLAB = registerBrickSlab("purple_brick_slab", DyeColor.PURPLE);
    public static final Block MAGENTA_BRICK_SLAB = registerBrickSlab("magenta_brick_slab", DyeColor.MAGENTA);
    public static final Block PINK_BRICK_SLAB = registerBrickSlab("pink_brick_slab", DyeColor.PINK);
    public static final Block AMBER_BRICK_SLAB = registerBrickSlab("amber_brick_slab", ExtraDyes.AMBER);
    public static final Block AQUA_BRICK_SLAB = registerBrickSlab("aqua_brick_slab", ExtraDyes.AQUA);
    public static final Block INDIGO_BRICK_SLAB = registerBrickSlab("indigo_brick_slab", ExtraDyes.INDIGO);
    public static final Block MAROON_BRICK_SLAB = registerBrickSlab("maroon_brick_slab", ExtraDyes.MAROON);

    public static final Block WHITE_BRICK_STAIRS = registerBrickStairs("white_brick_stairs", DyeColor.WHITE, WHITE_BRICKS);
    public static final Block LIGHT_GRAY_BRICK_STAIRS = registerBrickStairs("light_gray_brick_stairs", DyeColor.LIGHT_GRAY, LIGHT_GRAY_BRICKS);
    public static final Block GRAY_BRICK_STAIRS = registerBrickStairs("gray_brick_stairs", DyeColor.GRAY, GRAY_BRICKS);
    public static final Block BLACK_BRICK_STAIRS = registerBrickStairs("black_brick_stairs", DyeColor.BLACK, BLACK_BRICKS);
    public static final Block BROWN_BRICK_STAIRS = registerBrickStairs("brown_brick_stairs", DyeColor.BROWN, BROWN_BRICKS);
    public static final Block RED_BRICK_STAIRS = registerBrickStairs("red_brick_stairs", DyeColor.RED, RED_BRICKS);
    public static final Block ORANGE_BRICK_STAIRS = registerBrickStairs("orange_brick_stairs", DyeColor.ORANGE, ORANGE_BRICKS);
    public static final Block YELLOW_BRICK_STAIRS = registerBrickStairs("yellow_brick_stairs", DyeColor.YELLOW, YELLOW_BRICKS);
    public static final Block LIME_BRICK_STAIRS = registerBrickStairs("lime_brick_stairs", DyeColor.LIME, LIME_BRICKS);
    public static final Block GREEN_BRICK_STAIRS = registerBrickStairs("green_brick_stairs", DyeColor.GREEN, GREEN_BRICKS);
    public static final Block CYAN_BRICK_STAIRS = registerBrickStairs("cyan_brick_stairs", DyeColor.CYAN, CYAN_BRICKS);
    public static final Block LIGHT_BLUE_BRICK_STAIRS = registerBrickStairs("light_blue_brick_stairs", DyeColor.LIGHT_BLUE, LIGHT_BLUE_BRICKS);
    public static final Block BLUE_BRICK_STAIRS = registerBrickStairs("blue_brick_stairs", DyeColor.BLUE, BLUE_BRICKS);
    public static final Block PURPLE_BRICK_STAIRS = registerBrickStairs("purple_brick_stairs", DyeColor.PURPLE, PURPLE_BRICKS);
    public static final Block MAGENTA_BRICK_STAIRS = registerBrickStairs("magenta_brick_stairs", DyeColor.MAGENTA, MAGENTA_BRICKS);
    public static final Block PINK_BRICK_STAIRS = registerBrickStairs("pink_brick_stairs", DyeColor.PINK, PINK_BRICKS);
    public static final Block AMBER_BRICK_STAIRS = registerBrickStairs("amber_brick_stairs", ExtraDyes.AMBER, AMBER_BRICKS);
    public static final Block AQUA_BRICK_STAIRS = registerBrickStairs("aqua_brick_stairs", ExtraDyes.AQUA, AQUA_BRICKS);
    public static final Block INDIGO_BRICK_STAIRS = registerBrickStairs("indigo_brick_stairs", ExtraDyes.INDIGO, INDIGO_BRICKS);
    public static final Block MAROON_BRICK_STAIRS = registerBrickStairs("maroon_brick_stairs", ExtraDyes.MAROON, MAROON_BRICKS);
    
    public static final Block WHITE_BRICK_WALL = registerBrickWall("white_brick_wall", DyeColor.WHITE, WHITE_BRICKS);
    public static final Block LIGHT_GRAY_BRICK_WALL = registerBrickWall("light_gray_brick_wall", DyeColor.LIGHT_GRAY, LIGHT_GRAY_BRICKS);
    public static final Block GRAY_BRICK_WALL = registerBrickWall("gray_brick_wall", DyeColor.GRAY, GRAY_BRICKS);
    public static final Block BLACK_BRICK_WALL = registerBrickWall("black_brick_wall", DyeColor.BLACK, BLACK_BRICKS);
    public static final Block BROWN_BRICK_WALL = registerBrickWall("brown_brick_wall", DyeColor.BROWN, BROWN_BRICKS);
    public static final Block RED_BRICK_WALL = registerBrickWall("red_brick_wall", DyeColor.RED, RED_BRICKS);
    public static final Block ORANGE_BRICK_WALL = registerBrickWall("orange_brick_wall", DyeColor.ORANGE, ORANGE_BRICKS);
    public static final Block YELLOW_BRICK_WALL = registerBrickWall("yellow_brick_wall", DyeColor.YELLOW, YELLOW_BRICKS);
    public static final Block LIME_BRICK_WALL = registerBrickWall("lime_brick_wall", DyeColor.LIME, LIME_BRICKS);
    public static final Block GREEN_BRICK_WALL = registerBrickWall("green_brick_wall", DyeColor.GREEN, GREEN_BRICKS);
    public static final Block CYAN_BRICK_WALL = registerBrickWall("cyan_brick_wall", DyeColor.CYAN, CYAN_BRICKS);
    public static final Block LIGHT_BLUE_BRICK_WALL = registerBrickWall("light_blue_brick_wall", DyeColor.LIGHT_BLUE, LIGHT_BLUE_BRICKS);
    public static final Block BLUE_BRICK_WALL = registerBrickWall("blue_brick_wall", DyeColor.BLUE, BLUE_BRICKS);
    public static final Block PURPLE_BRICK_WALL = registerBrickWall("purple_brick_wall", DyeColor.PURPLE, PURPLE_BRICKS);
    public static final Block MAGENTA_BRICK_WALL = registerBrickWall("magenta_brick_wall", DyeColor.MAGENTA, MAGENTA_BRICKS);
    public static final Block PINK_BRICK_WALL = registerBrickWall("pink_brick_wall", DyeColor.PINK, PINK_BRICKS);
    public static final Block AMBER_BRICK_WALL = registerBrickWall("amber_brick_wall", ExtraDyes.AMBER, AMBER_BRICKS);
    public static final Block AQUA_BRICK_WALL = registerBrickWall("aqua_brick_wall", ExtraDyes.AQUA, AQUA_BRICKS);
    public static final Block INDIGO_BRICK_WALL = registerBrickWall("indigo_brick_wall", ExtraDyes.INDIGO, INDIGO_BRICKS);
    public static final Block MAROON_BRICK_WALL = registerBrickWall("maroon_brick_wall", ExtraDyes.MAROON, MAROON_BRICKS);

    public static final Block CLEAR_FROGLIGHT = register("clear_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block CLOUDY_FROGLIGHT = register("cloudy_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block CASCADING_FROGLIGHT = register("cascading_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block CLOUDBURST_FROGLIGHT = register("cloudburst_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(0.3F).lightLevel((state) -> 10).sound(SoundType.FROGLIGHT));
    public static final Block CHAMOISEE_FROGLIGHT = register("chamoisee_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block SANGUINE_FROGLIGHT = register("sanguine_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block VERMILION_FROGLIGHT = register("vermilion_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block MANDARIN_FROGLIGHT = register("mandarin_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block LEMON_FROGLIGHT = register("lemon_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block KIWI_FROGLIGHT = register("kiwi_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block SEAFOAM_FROGLIGHT = register("seafoam_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_NYLIUM).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block TEAL_FROGLIGHT = register("teal_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block CERULEAN_FROGLIGHT = register("cerulean_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block NAVY_FROGLIGHT = register("navy_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block LAVENDER_FROGLIGHT = register("lavender_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_HYPHAE).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block THULIAN_FROGLIGHT = register("thulian_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));
    public static final Block SAKURA_FROGLIGHT = register("sakura_froglight", RotatedPillarBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(0.3F).lightLevel((state) -> 15).sound(SoundType.FROGLIGHT));

    //TODO fix order of adjectives (should be "spotted white wool")
    public static final Block WHITE_SPOTTED_WOOL = registerSpottedWool("white_spotted_wool", DyeColor.WHITE);
    public static final Block LIGHT_GRAY_SPOTTED_WOOL = registerSpottedWool("light_gray_spotted_wool", DyeColor.LIGHT_GRAY);
    public static final Block GRAY_SPOTTED_WOOL = registerSpottedWool("gray_spotted_wool", DyeColor.GRAY);
    public static final Block BLACK_SPOTTED_WOOL = registerSpottedWool("black_spotted_wool", DyeColor.BLACK);
    public static final Block BROWN_SPOTTED_WOOL = registerSpottedWool("brown_spotted_wool", DyeColor.BROWN);
    public static final Block RED_SPOTTED_WOOL = registerSpottedWool("red_spotted_wool", DyeColor.RED);
    public static final Block ORANGE_SPOTTED_WOOL = registerSpottedWool("orange_spotted_wool", DyeColor.ORANGE);
    public static final Block YELLOW_SPOTTED_WOOL = registerSpottedWool("yellow_spotted_wool", DyeColor.YELLOW);
    public static final Block LIME_SPOTTED_WOOL = registerSpottedWool("lime_spotted_wool", DyeColor.LIME);
    public static final Block GREEN_SPOTTED_WOOL = registerSpottedWool("green_spotted_wool", DyeColor.GREEN);
    public static final Block CYAN_SPOTTED_WOOL = registerSpottedWool("cyan_spotted_wool", DyeColor.CYAN);
    public static final Block LIGHT_BLUE_SPOTTED_WOOL = registerSpottedWool("light_blue_spotted_wool", DyeColor.LIGHT_BLUE);
    public static final Block BLUE_SPOTTED_WOOL = registerSpottedWool("blue_spotted_wool", DyeColor.BLUE);
    public static final Block PURPLE_SPOTTED_WOOL = registerSpottedWool("purple_spotted_wool", DyeColor.PURPLE);
    public static final Block MAGENTA_SPOTTED_WOOL = registerSpottedWool("magenta_spotted_wool", DyeColor.MAGENTA);
    public static final Block PINK_SPOTTED_WOOL = registerSpottedWool("pink_spotted_wool", DyeColor.PINK);
    public static final Block AMBER_SPOTTED_WOOL = registerSpottedWool("amber_spotted_wool", ExtraDyes.AMBER);
    public static final Block AQUA_SPOTTED_WOOL = registerSpottedWool("aqua_spotted_wool", ExtraDyes.AQUA);
    public static final Block INDIGO_SPOTTED_WOOL = registerSpottedWool("indigo_spotted_wool", ExtraDyes.INDIGO);
    public static final Block MAROON_SPOTTED_WOOL = registerSpottedWool("maroon_spotted_wool", ExtraDyes.MAROON);

    public static final Block WHITE_SPOTTED_CARPET = registerSpottedCarpet("white_spotted_carpet", DyeColor.WHITE);
    public static final Block LIGHT_GRAY_SPOTTED_CARPET = registerSpottedCarpet("light_gray_spotted_carpet", DyeColor.LIGHT_GRAY);
    public static final Block GRAY_SPOTTED_CARPET = registerSpottedCarpet("gray_spotted_carpet", DyeColor.GRAY);
    public static final Block BLACK_SPOTTED_CARPET = registerSpottedCarpet("black_spotted_carpet", DyeColor.BLACK);
    public static final Block BROWN_SPOTTED_CARPET = registerSpottedCarpet("brown_spotted_carpet", DyeColor.BROWN);
    public static final Block RED_SPOTTED_CARPET = registerSpottedCarpet("red_spotted_carpet", DyeColor.RED);
    public static final Block ORANGE_SPOTTED_CARPET = registerSpottedCarpet("orange_spotted_carpet", DyeColor.ORANGE);
    public static final Block YELLOW_SPOTTED_CARPET = registerSpottedCarpet("yellow_spotted_carpet", DyeColor.YELLOW);
    public static final Block LIME_SPOTTED_CARPET = registerSpottedCarpet("lime_spotted_carpet", DyeColor.LIME);
    public static final Block GREEN_SPOTTED_CARPET = registerSpottedCarpet("green_spotted_carpet", DyeColor.GREEN);
    public static final Block CYAN_SPOTTED_CARPET = registerSpottedCarpet("cyan_spotted_carpet", DyeColor.CYAN);
    public static final Block LIGHT_BLUE_SPOTTED_CARPET = registerSpottedCarpet("light_blue_spotted_carpet", DyeColor.LIGHT_BLUE);
    public static final Block BLUE_SPOTTED_CARPET = registerSpottedCarpet("blue_spotted_carpet", DyeColor.BLUE);
    public static final Block PURPLE_SPOTTED_CARPET = registerSpottedCarpet("purple_spotted_carpet", DyeColor.PURPLE);
    public static final Block MAGENTA_SPOTTED_CARPET = registerSpottedCarpet("magenta_spotted_carpet", DyeColor.MAGENTA);
    public static final Block PINK_SPOTTED_CARPET = registerSpottedCarpet("pink_spotted_carpet", DyeColor.PINK);
    public static final Block AMBER_SPOTTED_CARPET = registerSpottedCarpet("amber_spotted_carpet", ExtraDyes.AMBER);
    public static final Block AQUA_SPOTTED_CARPET = registerSpottedCarpet("aqua_spotted_carpet", ExtraDyes.AQUA);
    public static final Block INDIGO_SPOTTED_CARPET = registerSpottedCarpet("indigo_spotted_carpet", ExtraDyes.INDIGO);
    public static final Block MAROON_SPOTTED_CARPET = registerSpottedCarpet("maroon_spotted_carpet", ExtraDyes.MAROON);

   public static final Block AMBER_BANNER = registerBannerBlock("amber_banner", ExtraDyes.AMBER);
   public static final Block AQUA_BANNER = registerBannerBlock("aqua_banner", ExtraDyes.AQUA);
   public static final Block MAROON_BANNER = registerBannerBlock("maroon_banner", ExtraDyes.MAROON);
   public static final Block INDIGO_BANNER = registerBannerBlock("indigo_banner", ExtraDyes.INDIGO);

    public static final Block AMBER_WALL_BANNER = registerWallBannerBlock("amber_wall_banner", ExtraDyes.AMBER);
    public static final Block AQUA_WALL_BANNER = registerWallBannerBlock("aqua_wall_banner", ExtraDyes.AQUA);
    public static final Block MAROON_WALL_BANNER = registerWallBannerBlock("maroon_wall_banner", ExtraDyes.MAROON);
    public static final Block INDIGO_WALL_BANNER = registerWallBannerBlock("indigo_wall_banner", ExtraDyes.INDIGO);

    public static final Block GLOWING_WHITE_WOOL = registerGlowingWool("glowing_white_wool", DyeColor.WHITE);
    public static final Block GLOWING_LIGHT_GRAY_WOOL = registerGlowingWool("glowing_light_gray_wool", DyeColor.LIGHT_GRAY);
    public static final Block GLOWING_GRAY_WOOL = registerGlowingWool("glowing_gray_wool", DyeColor.GRAY);
    public static final Block GLOWING_BLACK_WOOL = registerGlowingWool("glowing_black_wool", DyeColor.BLACK);
    public static final Block GLOWING_BROWN_WOOL = registerGlowingWool("glowing_brown_wool", DyeColor.BROWN);
    public static final Block GLOWING_RED_WOOL = registerGlowingWool("glowing_red_wool", DyeColor.RED);
    public static final Block GLOWING_ORANGE_WOOL = registerGlowingWool("glowing_orange_wool", DyeColor.ORANGE);
    public static final Block GLOWING_YELLOW_WOOL = registerGlowingWool("glowing_yellow_wool", DyeColor.YELLOW);
    public static final Block GLOWING_LIME_WOOL = registerGlowingWool("glowing_lime_wool", DyeColor.LIME);
    public static final Block GLOWING_GREEN_WOOL = registerGlowingWool("glowing_green_wool", DyeColor.GREEN);
    public static final Block GLOWING_CYAN_WOOL = registerGlowingWool("glowing_cyan_wool", DyeColor.CYAN);
    public static final Block GLOWING_LIGHT_BLUE_WOOL = registerGlowingWool("glowing_light_blue_wool", DyeColor.LIGHT_BLUE);
    public static final Block GLOWING_BLUE_WOOL = registerGlowingWool("glowing_blue_wool", DyeColor.BLUE);
    public static final Block GLOWING_PURPLE_WOOL = registerGlowingWool("glowing_purple_wool", DyeColor.PURPLE);
    public static final Block GLOWING_MAGENTA_WOOL = registerGlowingWool("glowing_magenta_wool", DyeColor.MAGENTA);
    public static final Block GLOWING_PINK_WOOL = registerGlowingWool("glowing_pink_wool", DyeColor.PINK);
    public static final Block GLOWING_AMBER_WOOL = registerGlowingWool("glowing_amber_wool", ExtraDyes.AMBER);
    public static final Block GLOWING_AQUA_WOOL = registerGlowingWool("glowing_aqua_wool", ExtraDyes.AQUA);
    public static final Block GLOWING_MAROON_WOOL = registerGlowingWool("glowing_maroon_wool", ExtraDyes.MAROON);
    public static final Block GLOWING_INDIGO_WOOL = registerGlowingWool("glowing_indigo_wool", ExtraDyes.INDIGO);

    public static final Block GLOWING_WHITE_CARPET = registerGlowingCarpet("glowing_white_carpet", DyeColor.WHITE);
    public static final Block GLOWING_LIGHT_GRAY_CARPET = registerGlowingCarpet("glowing_light_gray_carpet", DyeColor.LIGHT_GRAY);
    public static final Block GLOWING_GRAY_CARPET = registerGlowingCarpet("glowing_gray_carpet", DyeColor.GRAY);
    public static final Block GLOWING_BLACK_CARPET = registerGlowingCarpet("glowing_black_carpet", DyeColor.BLACK);
    public static final Block GLOWING_BROWN_CARPET = registerGlowingCarpet("glowing_brown_carpet", DyeColor.BROWN);
    public static final Block GLOWING_RED_CARPET = registerGlowingCarpet("glowing_red_carpet", DyeColor.RED);
    public static final Block GLOWING_ORANGE_CARPET = registerGlowingCarpet("glowing_orange_carpet", DyeColor.ORANGE);
    public static final Block GLOWING_YELLOW_CARPET = registerGlowingCarpet("glowing_yellow_carpet", DyeColor.YELLOW);
    public static final Block GLOWING_LIME_CARPET = registerGlowingCarpet("glowing_lime_carpet", DyeColor.LIME);
    public static final Block GLOWING_GREEN_CARPET = registerGlowingCarpet("glowing_green_carpet", DyeColor.GREEN);
    public static final Block GLOWING_CYAN_CARPET = registerGlowingCarpet("glowing_cyan_carpet", DyeColor.CYAN);
    public static final Block GLOWING_LIGHT_BLUE_CARPET = registerGlowingCarpet("glowing_light_blue_carpet", DyeColor.LIGHT_BLUE);
    public static final Block GLOWING_BLUE_CARPET = registerGlowingCarpet("glowing_blue_carpet", DyeColor.BLUE);
    public static final Block GLOWING_PURPLE_CARPET = registerGlowingCarpet("glowing_purple_carpet", DyeColor.PURPLE);
    public static final Block GLOWING_MAGENTA_CARPET = registerGlowingCarpet("glowing_magenta_carpet", DyeColor.MAGENTA);
    public static final Block GLOWING_PINK_CARPET = registerGlowingCarpet("glowing_pink_carpet", DyeColor.PINK);
    public static final Block GLOWING_AMBER_CARPET = registerGlowingCarpet("glowing_amber_carpet", ExtraDyes.AMBER);
    public static final Block GLOWING_AQUA_CARPET = registerGlowingCarpet("glowing_aqua_carpet", ExtraDyes.AQUA);
    public static final Block GLOWING_MAROON_CARPET = registerGlowingCarpet("glowing_maroon_carpet", ExtraDyes.MAROON);
    public static final Block GLOWING_INDIGO_CARPET = registerGlowingCarpet("glowing_indigo_carpet", ExtraDyes.INDIGO);

    public static final Block GLOWING_SPOTTED_WHITE_WOOL = registerGlowingSpottedWool("glowing_spotted_white_wool", DyeColor.WHITE);
    public static final Block GLOWING_SPOTTED_LIGHT_GRAY_WOOL = registerGlowingSpottedWool("glowing_spotted_light_gray_wool", DyeColor.LIGHT_GRAY);
    public static final Block GLOWING_SPOTTED_GRAY_WOOL = registerGlowingSpottedWool("glowing_spotted_gray_wool", DyeColor.GRAY);
    public static final Block GLOWING_SPOTTED_BLACK_WOOL = registerGlowingSpottedWool("glowing_spotted_black_wool", DyeColor.BLACK);
    public static final Block GLOWING_SPOTTED_BROWN_WOOL = registerGlowingSpottedWool("glowing_spotted_brown_wool", DyeColor.BROWN);
    public static final Block GLOWING_SPOTTED_RED_WOOL = registerGlowingSpottedWool("glowing_spotted_red_wool", DyeColor.RED);
    public static final Block GLOWING_SPOTTED_ORANGE_WOOL = registerGlowingSpottedWool("glowing_spotted_orange_wool", DyeColor.ORANGE);
    public static final Block GLOWING_SPOTTED_YELLOW_WOOL = registerGlowingSpottedWool("glowing_spotted_yellow_wool", DyeColor.YELLOW);
    public static final Block GLOWING_SPOTTED_LIME_WOOL = registerGlowingSpottedWool("glowing_spotted_lime_wool", DyeColor.LIME);
    public static final Block GLOWING_SPOTTED_GREEN_WOOL = registerGlowingSpottedWool("glowing_spotted_green_wool", DyeColor.GREEN);
    public static final Block GLOWING_SPOTTED_CYAN_WOOL = registerGlowingSpottedWool("glowing_spotted_cyan_wool", DyeColor.CYAN);
    public static final Block GLOWING_SPOTTED_LIGHT_BLUE_WOOL = registerGlowingSpottedWool("glowing_spotted_light_blue_wool", DyeColor.LIGHT_BLUE);
    public static final Block GLOWING_SPOTTED_BLUE_WOOL = registerGlowingSpottedWool("glowing_spotted_blue_wool", DyeColor.BLUE);
    public static final Block GLOWING_SPOTTED_PURPLE_WOOL = registerGlowingSpottedWool("glowing_spotted_purple_wool", DyeColor.PURPLE);
    public static final Block GLOWING_SPOTTED_MAGENTA_WOOL = registerGlowingSpottedWool("glowing_spotted_magenta_wool", DyeColor.MAGENTA);
    public static final Block GLOWING_SPOTTED_PINK_WOOL = registerGlowingSpottedWool("glowing_spotted_pink_wool", DyeColor.PINK);
    public static final Block GLOWING_SPOTTED_AMBER_WOOL = registerGlowingSpottedWool("glowing_spotted_amber_wool", ExtraDyes.AMBER);
    public static final Block GLOWING_SPOTTED_AQUA_WOOL = registerGlowingSpottedWool("glowing_spotted_aqua_wool", ExtraDyes.AQUA);
    public static final Block GLOWING_SPOTTED_MAROON_WOOL = registerGlowingSpottedWool("glowing_spotted_maroon_wool", ExtraDyes.MAROON);
    public static final Block GLOWING_SPOTTED_INDIGO_WOOL = registerGlowingSpottedWool("glowing_spotted_indigo_wool", ExtraDyes.INDIGO);

    public static final Block GLOWING_SPOTTED_WHITE_CARPET = registerGlowingSpottedCarpet("glowing_spotted_white_carpet", DyeColor.WHITE);
    public static final Block GLOWING_SPOTTED_LIGHT_GRAY_CARPET = registerGlowingSpottedCarpet("glowing_spotted_light_gray_carpet", DyeColor.LIGHT_GRAY);
    public static final Block GLOWING_SPOTTED_GRAY_CARPET = registerGlowingSpottedCarpet("glowing_spotted_gray_carpet", DyeColor.GRAY);
    public static final Block GLOWING_SPOTTED_BLACK_CARPET = registerGlowingSpottedCarpet("glowing_spotted_black_carpet", DyeColor.BLACK);
    public static final Block GLOWING_SPOTTED_BROWN_CARPET = registerGlowingSpottedCarpet("glowing_spotted_brown_carpet", DyeColor.BROWN);
    public static final Block GLOWING_SPOTTED_RED_CARPET = registerGlowingSpottedCarpet("glowing_spotted_red_carpet", DyeColor.RED);
    public static final Block GLOWING_SPOTTED_ORANGE_CARPET = registerGlowingSpottedCarpet("glowing_spotted_orange_carpet", DyeColor.ORANGE);
    public static final Block GLOWING_SPOTTED_YELLOW_CARPET = registerGlowingSpottedCarpet("glowing_spotted_yellow_carpet", DyeColor.YELLOW);
    public static final Block GLOWING_SPOTTED_LIME_CARPET = registerGlowingSpottedCarpet("glowing_spotted_lime_carpet", DyeColor.LIME);
    public static final Block GLOWING_SPOTTED_GREEN_CARPET = registerGlowingSpottedCarpet("glowing_spotted_green_carpet", DyeColor.GREEN);
    public static final Block GLOWING_SPOTTED_CYAN_CARPET = registerGlowingSpottedCarpet("glowing_spotted_cyan_carpet", DyeColor.CYAN);
    public static final Block GLOWING_SPOTTED_LIGHT_BLUE_CARPET = registerGlowingSpottedCarpet("glowing_spotted_light_blue_carpet", DyeColor.LIGHT_BLUE);
    public static final Block GLOWING_SPOTTED_BLUE_CARPET = registerGlowingSpottedCarpet("glowing_spotted_blue_carpet", DyeColor.BLUE);
    public static final Block GLOWING_SPOTTED_PURPLE_CARPET = registerGlowingSpottedCarpet("glowing_spotted_purple_carpet", DyeColor.PURPLE);
    public static final Block GLOWING_SPOTTED_MAGENTA_CARPET = registerGlowingSpottedCarpet("glowing_spotted_magenta_carpet", DyeColor.MAGENTA);
    public static final Block GLOWING_SPOTTED_PINK_CARPET = registerGlowingSpottedCarpet("glowing_spotted_pink_carpet", DyeColor.PINK);
    public static final Block GLOWING_SPOTTED_AMBER_CARPET = registerGlowingSpottedCarpet("glowing_spotted_amber_carpet", ExtraDyes.AMBER);
    public static final Block GLOWING_SPOTTED_AQUA_CARPET = registerGlowingSpottedCarpet("glowing_spotted_aqua_carpet", ExtraDyes.AQUA);
    public static final Block GLOWING_SPOTTED_MAROON_CARPET = registerGlowingSpottedCarpet("glowing_spotted_maroon_carpet", ExtraDyes.MAROON);
    public static final Block GLOWING_SPOTTED_INDIGO_CARPET = registerGlowingSpottedCarpet("glowing_spotted_indigo_carpet", ExtraDyes.INDIGO);

    public static final Block GLOWING_WHITE_BED = registerGlowingBed("glowing_white_bed", DyeColor.WHITE);
    public static final Block GLOWING_LIGHT_GRAY_BED = registerGlowingBed("glowing_light_gray_bed", DyeColor.LIGHT_GRAY);
    public static final Block GLOWING_GRAY_BED = registerGlowingBed("glowing_gray_bed", DyeColor.GRAY);
    public static final Block GLOWING_BLACK_BED = registerGlowingBed("glowing_black_bed", DyeColor.BLACK);
    public static final Block GLOWING_BROWN_BED = registerGlowingBed("glowing_brown_bed", DyeColor.BROWN);
    public static final Block GLOWING_RED_BED = registerGlowingBed("glowing_red_bed", DyeColor.RED);
    public static final Block GLOWING_ORANGE_BED = registerGlowingBed("glowing_orange_bed", DyeColor.ORANGE);
    public static final Block GLOWING_YELLOW_BED = registerGlowingBed("glowing_yellow_bed", DyeColor.YELLOW);
    public static final Block GLOWING_LIME_BED = registerGlowingBed("glowing_lime_bed", DyeColor.LIME);
    public static final Block GLOWING_GREEN_BED = registerGlowingBed("glowing_green_bed", DyeColor.GREEN);
    public static final Block GLOWING_CYAN_BED = registerGlowingBed("glowing_cyan_bed", DyeColor.CYAN);
    public static final Block GLOWING_LIGHT_BLUE_BED = registerGlowingBed("glowing_light_blue_bed", DyeColor.LIGHT_BLUE);
    public static final Block GLOWING_BLUE_BED = registerGlowingBed("glowing_blue_bed", DyeColor.BLUE);
    public static final Block GLOWING_PURPLE_BED = registerGlowingBed("glowing_purple_bed", DyeColor.PURPLE);
    public static final Block GLOWING_MAGENTA_BED = registerGlowingBed("glowing_magenta_bed", DyeColor.MAGENTA);
    public static final Block GLOWING_PINK_BED = registerGlowingBed("glowing_pink_bed", DyeColor.PINK);
    public static final Block GLOWING_AMBER_BED = registerGlowingBed("glowing_amber_bed", ExtraDyes.AMBER);
    public static final Block GLOWING_AQUA_BED = registerGlowingBed("glowing_aqua_bed", ExtraDyes.AQUA);
    public static final Block GLOWING_MAROON_BED = registerGlowingBed("glowing_maroon_bed", ExtraDyes.MAROON);
    public static final Block GLOWING_INDIGO_BED = registerGlowingBed("glowing_indigo_bed", ExtraDyes.INDIGO);

    public static final Block GLOWING_WHITE_BANNER = registerGlowingBanner("glowing_white_banner", DyeColor.WHITE);
    public static final Block GLOWING_LIGHT_GRAY_BANNER = registerGlowingBanner("glowing_light_gray_banner", DyeColor.LIGHT_GRAY);
    public static final Block GLOWING_GRAY_BANNER = registerGlowingBanner("glowing_gray_banner", DyeColor.GRAY);
    public static final Block GLOWING_BLACK_BANNER = registerGlowingBanner("glowing_black_banner", DyeColor.BLACK);
    public static final Block GLOWING_BROWN_BANNER = registerGlowingBanner("glowing_brown_banner", DyeColor.BROWN);
    public static final Block GLOWING_RED_BANNER = registerGlowingBanner("glowing_red_banner", DyeColor.RED);
    public static final Block GLOWING_ORANGE_BANNER = registerGlowingBanner("glowing_orange_banner", DyeColor.ORANGE);
    public static final Block GLOWING_YELLOW_BANNER = registerGlowingBanner("glowing_yellow_banner", DyeColor.YELLOW);
    public static final Block GLOWING_LIME_BANNER = registerGlowingBanner("glowing_lime_banner", DyeColor.LIME);
    public static final Block GLOWING_GREEN_BANNER = registerGlowingBanner("glowing_green_banner", DyeColor.GREEN);
    public static final Block GLOWING_CYAN_BANNER = registerGlowingBanner("glowing_cyan_banner", DyeColor.CYAN);
    public static final Block GLOWING_LIGHT_BLUE_BANNER = registerGlowingBanner("glowing_light_blue_banner", DyeColor.LIGHT_BLUE);
    public static final Block GLOWING_BLUE_BANNER = registerGlowingBanner("glowing_blue_banner", DyeColor.BLUE);
    public static final Block GLOWING_PURPLE_BANNER = registerGlowingBanner("glowing_purple_banner", DyeColor.PURPLE);
    public static final Block GLOWING_MAGENTA_BANNER = registerGlowingBanner("glowing_magenta_banner", DyeColor.MAGENTA);
    public static final Block GLOWING_PINK_BANNER = registerGlowingBanner("glowing_pink_banner", DyeColor.PINK);
    public static final Block GLOWING_AMBER_BANNER = registerGlowingBanner("glowing_amber_banner", ExtraDyes.AMBER);
    public static final Block GLOWING_AQUA_BANNER = registerGlowingBanner("glowing_aqua_banner", ExtraDyes.AQUA);
    public static final Block GLOWING_MAROON_BANNER = registerGlowingBanner("glowing_maroon_banner", ExtraDyes.MAROON);
    public static final Block GLOWING_INDIGO_BANNER = registerGlowingBanner("glowing_indigo_banner", ExtraDyes.INDIGO);

    public static final Block GLOWING_WHITE_WALL_BANNER = registerGlowingWallBanner("glowing_white_wall_banner", GLOWING_WHITE_BANNER);
    public static final Block GLOWING_LIGHT_GRAY_WALL_BANNER = registerGlowingWallBanner("glowing_light_gray_wall_banner", GLOWING_LIGHT_GRAY_BANNER);
    public static final Block GLOWING_GRAY_WALL_BANNER = registerGlowingWallBanner("glowing_gray_wall_banner", GLOWING_GRAY_BANNER);
    public static final Block GLOWING_BLACK_WALL_BANNER = registerGlowingWallBanner("glowing_black_wall_banner", GLOWING_BLACK_BANNER);
    public static final Block GLOWING_BROWN_WALL_BANNER = registerGlowingWallBanner("glowing_brown_wall_banner", GLOWING_BROWN_BANNER);
    public static final Block GLOWING_RED_WALL_BANNER = registerGlowingWallBanner("glowing_red_wall_banner", GLOWING_RED_BANNER);
    public static final Block GLOWING_ORANGE_WALL_BANNER = registerGlowingWallBanner("glowing_orange_wall_banner", GLOWING_ORANGE_BANNER);
    public static final Block GLOWING_YELLOW_WALL_BANNER = registerGlowingWallBanner("glowing_yellow_wall_banner", GLOWING_YELLOW_BANNER);
    public static final Block GLOWING_LIME_WALL_BANNER = registerGlowingWallBanner("glowing_lime_wall_banner", GLOWING_LIME_BANNER);
    public static final Block GLOWING_GREEN_WALL_BANNER = registerGlowingWallBanner("glowing_green_wall_banner", GLOWING_GREEN_BANNER);
    public static final Block GLOWING_CYAN_WALL_BANNER = registerGlowingWallBanner("glowing_cyan_wall_banner", GLOWING_CYAN_BANNER);
    public static final Block GLOWING_LIGHT_BLUE_WALL_BANNER = registerGlowingWallBanner("glowing_light_blue_wall_banner", GLOWING_LIGHT_BLUE_BANNER);
    public static final Block GLOWING_BLUE_WALL_BANNER = registerGlowingWallBanner("glowing_blue_wall_banner", GLOWING_BLUE_BANNER);
    public static final Block GLOWING_PURPLE_WALL_BANNER = registerGlowingWallBanner("glowing_purple_wall_banner", GLOWING_PURPLE_BANNER);
    public static final Block GLOWING_MAGENTA_WALL_BANNER = registerGlowingWallBanner("glowing_magenta_wall_banner", GLOWING_MAGENTA_BANNER);
    public static final Block GLOWING_PINK_WALL_BANNER = registerGlowingWallBanner("glowing_pink_wall_banner", GLOWING_PINK_BANNER);
    public static final Block GLOWING_AMBER_WALL_BANNER = registerGlowingWallBanner("glowing_amber_wall_banner", GLOWING_AMBER_BANNER);
    public static final Block GLOWING_AQUA_WALL_BANNER = registerGlowingWallBanner("glowing_aqua_wall_banner", GLOWING_AQUA_BANNER);
    public static final Block GLOWING_MAROON_WALL_BANNER = registerGlowingWallBanner("glowing_maroon_wall_banner", GLOWING_MAROON_BANNER);
    public static final Block GLOWING_INDIGO_WALL_BANNER = registerGlowingWallBanner("glowing_indigo_wall_banner", GLOWING_INDIGO_BANNER);


    private static Block register(String id, BlockBehaviour.Properties settings) {
        return register(id, Block::new, settings);
    }
    private static Block register(String id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
        return register(keyOf(id), factory, settings);
    }

    private static Block registerVanilla(String id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
        return register(vanillaKeyOf(id), factory, settings);
    }
    private static ResourceKey<Block> keyOf(String id) {
        return ResourceKey.create(Registries.BLOCK, NekomasFixed.id(id));
    }
    private static ResourceKey<Block> vanillaKeyOf(String id) {
        return ResourceKey.create(Registries.BLOCK, Identifier.withDefaultNamespace(id));
    }
    public static Block register(ResourceKey<Block> key, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
        Block block = factory.apply(settings.setId(key));
        return Registry.register(BuiltInRegistries.BLOCK, key, block);
    }
    private static Block registerBannerBlock(String id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
        return register(id, factory, settings
                .mapColor(MapColor.WOOD)
                .forceSolidOn()
                .instrument(NoteBlockInstrument.BASS)
                .noCollision()
                .strength(1.0F)
                .sound(SoundType.WOOD)
                .ignitedByLava());
    }
    private static Block registerBannerBlock(String str, DyeColor color){
        return registerBannerBlock(str, prop -> new BannerBlock(color, prop), BlockBehaviour.Properties.of());
    }
    private static Block registerWallBannerBlock(String str, DyeColor color){
        return registerBannerBlock(str, prop -> new WallBannerBlock(color, prop), BlockBehaviour.Properties.of());
    }
    private static Block registerGlowingBanner(String id, DyeColor color){
        Block block = registerBannerBlock(id, prop -> new BannerBlock(color, prop), glowingWoolProperties());
        GLOWING_BANNER.put(color, block);
        return block;
    }
    private static Block registerGlowingWallBanner(String id, Block baseBanner){
        DyeColor color = ((BannerBlock)baseBanner).getColor();
        Block block = registerBannerBlock(id, prop -> new WallBannerBlock(color, prop), copyLootTable(baseBanner, true).emissiveRendering(Blocks::always).lightLevel(_ -> 2));
        GLOWING_WALL_BANNER.put(color, block);
        return block;
    }

    public static BlockBehaviour.Properties createCandleSettings(MapColor mapColor) {
        return BlockBehaviour.Properties.of().mapColor(mapColor).noOcclusion().strength(0.1F).sound(SoundType.CANDLE).lightLevel(CandleBlock.LIGHT_EMISSION).pushReaction(PushReaction.DESTROY);
    }
    private static BlockBehaviour.Properties copyLootTable(Block block, boolean copyTranslationKey) {
        BlockBehaviour.Properties settings = BlockBehaviour.Properties.of().overrideLootTable(block.getLootTable());
        if (copyTranslationKey) {
            settings = settings.overrideDescription(block.getDescriptionId());
        }

        return settings;
    }



    private static Block registerStainedGlassBlock(String id, DyeColor color) {
        return register(id, (settings) -> new StainedGlassBlock(color, settings), BlockBehaviour.Properties.of().mapColor(color).instrument(NoteBlockInstrument.HAT).strength(0.3F).sound(SoundType.GLASS).noOcclusion().isValidSpawn(Blocks::never).isRedstoneConductor(Blocks::never).isSuffocating(Blocks::never).isViewBlocking(Blocks::never));
    }

    private static Block registerStainedGlassPaneBlock(String id, DyeColor color) {
        return register(id, (settings) -> new StainedGlassPaneBlock(color, settings), BlockBehaviour.Properties.of().mapColor(color).instrument(NoteBlockInstrument.HAT).strength(0.3F).sound(SoundType.GLASS).noOcclusion());
    }
    private static Block registerShulkerBoxBlock(String id, DyeColor color) {
        return register(id, settings -> new ShulkerBoxBlock(color, settings), Blocks.shulkerBoxProperties(color.getMapColor()));
    }
    private static Block registerOldStairsBlock(String id, Block base) {
        return register(id, settings -> new StairBlock(base.defaultBlockState(), settings), BlockBehaviour.Properties.ofLegacyCopy(base));
    }
    public static boolean never(BlockState state, BlockGetter world, BlockPos pos) {
        return false;
    }

    private static Block registerBedBlock(String id, DyeColor color, BlockBehaviour.Properties settings) {
        return register(id,
                prop -> new BedBlock(color, prop),
                        settings
                        .mapColor((state) -> state.getValue(BedBlock.PART) == BedPart.FOOT
                                ? color.getMapColor()
                                : MapColor.WOOL)
                        .sound(SoundType.WOOD)
                        .strength(0.2F)
                        .noOcclusion()
                        .ignitedByLava()
                        .pushReaction(PushReaction.DESTROY)
        );
    }
    private static Block registerBed(String id, DyeColor color) {
        return registerBedBlock(id, color, BlockBehaviour.Properties.of());
    }
    private static Block registerGlowingBed(String id, DyeColor color) {
        Block block = registerBedBlock(id, color, glowingWoolProperties());
        GLOWING_BED.put(color, block);
        return block;
    }
    private static Block registerBricks(String id, DyeColor color) {
        Block block = register(id, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(color));
        BRICKS.put(color, block);
        return block;
    }
    private static Block registerBrickStairs(String id, DyeColor color, Block bricks) {
        Block block = registerOldStairsBlock(id, bricks);
        BRICK_STAIRS.put(color, block);
        return block;
    }
    private static Block registerBrickSlab(String id, DyeColor color) {
        Block block = register(id, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_SLAB).mapColor(color));
        BRICK_SLAB.put(color, block);
        return block;
    }
    private static Block registerBrickWall(String id, DyeColor color, Block bricks) {
        Block block = register(id, WallBlock::new, BlockBehaviour.Properties.ofLegacyCopy(bricks).forceSolidOn());
        BRICK_WALL.put(color, block);
        return block;
    }
    private static Block registerWoolBlock(String id, DyeColor color, BlockBehaviour.Properties settings) {
        return register(id,
                settings
                        .mapColor(color)
                        .instrument(NoteBlockInstrument.GUITAR)
                        .strength(0.8F)
                        .sound(SoundType.WOOL)
                        .ignitedByLava());
    }
    private static Block registerSpottedWool(String id, DyeColor color) {
        Block block = registerWoolBlock(id, color, BlockBehaviour.Properties.of());
        SPOTTED_WOOL.put(color, block);
        return block;
    }
    private static Block registerGlowingWool(String id, DyeColor color) {
        Block block = registerWoolBlock(id, color, glowingWoolProperties());
        GLOWING_WOOL.put(color, block);
        return block;
    }
    private static Block registerGlowingSpottedWool(String id, DyeColor color) {
        Block block = registerWoolBlock(id, color, glowingWoolProperties());
        GLOWING_SPOTTED_WOOL.put(color, block);
        return block;
    }

    private static Block registerCarpetBlock(String id, DyeColor color, BlockBehaviour.Properties settings) {
        return register(id,
                properties -> new WoolCarpetBlock(color, properties),
                settings
                        .mapColor(color)
                        .strength(0.1F)
                        .sound(SoundType.WOOL)
                        .ignitedByLava());
    }
    private static Block registerSpottedCarpet(String id, DyeColor color) {
        Block block = registerCarpetBlock(id, color, BlockBehaviour.Properties.of());
        SPOTTED_CARPET.put(color, block);
        return block;
    }
    private static Block registerGlowingCarpet(String id, DyeColor color) {
        Block block = registerCarpetBlock(id, color, glowingWoolProperties());
        GLOWING_CARPET.put(color, block);
        return block;
    }
    private static Block registerGlowingSpottedCarpet(String id, DyeColor color) {
        Block block = registerCarpetBlock(id, color, glowingWoolProperties());
        GLOWING_SPOTTED_CARPET.put(color, block);
        return block;
    }

    private static BlockBehaviour.@NonNull Properties glowingWoolProperties() {
        return BlockBehaviour.Properties.of().lightLevel(_ -> 2).emissiveRendering(Blocks::always);
    }

    public static void registerBlocks() {
        System.out.println("register Blocks");
        HONEY_CAULDRON = register("honey_cauldron", HoneyCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));
        MAGMA_CAULDRON = register("magma_cauldron", MagmaCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));
        SLIME_CAULDRON = register("slime_cauldron", SlimeCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));
        ICE_CAULDRON = register("ice_cauldron", IceCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));
        SOUP_CAULDRON = register("soup_cauldron", SoupCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));

        FireBlock fireBlock = (FireBlock)Blocks.FIRE;
        fireBlock.setFlammable(BAOBAB_PLANKS, 5, 20);
        fireBlock.setFlammable(BAOBAB_SLAB, 5, 20);
        fireBlock.setFlammable(BAOBAB_FENCE_GATE, 5, 20);
        fireBlock.setFlammable(BAOBAB_FENCE, 5, 20);
        fireBlock.setFlammable(BAOBAB_STAIRS, 5, 20);
        fireBlock.setFlammable(BAOBAB_LOG, 5, 5);
        fireBlock.setFlammable(BAOBAB_WOOD, 5, 5);
        fireBlock.setFlammable(STRIPPED_BAOBAB_LOG, 5, 5);
        fireBlock.setFlammable(STRIPPED_BAOBAB_LOG, 5, 5);

        StrippableBlockRegistry.register(BAOBAB_LOG, STRIPPED_BAOBAB_LOG);
        StrippableBlockRegistry.register(BAOBAB_WOOD, STRIPPED_BAOBAB_WOOD);

        BlockEntityType.BANNER.validBlocks = union(BlockEntityType.BANNER.validBlocks,
                union(new HashSet<>(GLOWING_BANNER.values()), new HashSet<>(GLOWING_WALL_BANNER.values())));
        BED.validBlocks = union(BED.validBlocks, new HashSet<>(GLOWING_BED.values()));

    }
}
