package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.item.*;
import net.greenjab.nekomasfixed.registry.other.AnimalComponent;
import net.greenjab.nekomasfixed.util.*;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.*;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.component.*;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.waypoints.Waypoint;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

public class ItemRegistry {


    public static final Item CLAM = register(BlockRegistry.CLAM, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
    public static final Item CLAM_BLUE = register(BlockRegistry.CLAM_BLUE, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
    public static final Item CLAM_PINK = register(BlockRegistry.CLAM_PINK, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
    public static final Item CLAM_PURPLE = register(BlockRegistry.CLAM_PURPLE, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
    public static final Item PEARL = register("pearl");
    public static final Item PEARL_BLOCK = register(BlockRegistry.PEARL_BLOCK);

    public static final Item NAUTILUS_BLOCK = register(BlockRegistry.NAUTILUS_BLOCK, new Item.Properties().stacksTo(1).component(ComponentRegistry.ANIMAL, AnimalComponent.DEFAULT));
    public static final Item ZOMBIE_NAUTILUS_BLOCK = register(BlockRegistry.ZOMBIE_NAUTILUS_BLOCK, new Item.Properties().stacksTo(1).component(ComponentRegistry.ANIMAL, AnimalComponent.DEFAULT));
    public static final Item CORAL_NAUTILUS_BLOCK = register(BlockRegistry.CORAL_NAUTILUS_BLOCK, new Item.Properties().stacksTo(1).component(ComponentRegistry.ANIMAL, AnimalComponent.DEFAULT));
    public static final Item GLISTERING_MELON = register(BlockRegistry.GLISTERING_MELON, new Item.Properties());
    public static final Item GEYSER = register(BlockRegistry.GEYSER);
    public static final Item KILN = register(BlockRegistry.KILN);
    public static final Item PYROTECHNICS_TABLE = register(BlockRegistry.PYROTECHNICS_TABLE);
    public static final Item ENDERMAN_HEAD = register(BlockRegistry.ENDERMAN_HEAD,(block, settings) ->
            new StandingAndWallBlockItem(block, BlockRegistry.WALL_ENDERMAN_HEAD, Direction.DOWN,
                    Waypoint.addHideAttribute(settings)), new Item.Properties().rarity(Rarity.UNCOMMON).equippableUnswappable(EquipmentSlot.HEAD));
    public static final Item REDSTONE_STRIKER = register("redstone_striker", RedstoneStrikerItem::new, new Item.Properties().stacksTo(1).durability(64));
    public static final Item GLOW_TORCH = register(BlockRegistry.GLOW_TORCH, ((block, settings) ->
            new StandingAndWallBlockItem(block, BlockRegistry.GLOW_WALL_TORCH, Direction.DOWN, settings)));
    public static final Item TARGET_DUMMY = register("target_dummy", TargetDummyItem::new, new Item.Properties().stacksTo(1));
    public static final Item TURTLE_CHESTPLATE = register("turtle_chestplate", new Item.Properties().humanoidArmor(ArmorMaterials.TURTLE_SCUTE, ArmorType.CHESTPLATE));
    public static final Item TURTLE_LEGGINGS = register("turtle_leggings", new Item.Properties().humanoidArmor(ArmorMaterials.TURTLE_SCUTE, ArmorType.LEGGINGS));
    public static final Item TURTLE_BOOTS = register("turtle_boots", new Item.Properties().humanoidArmor(ArmorMaterials.TURTLE_SCUTE, ArmorType.BOOTS));

    public static final Item MOOBLOOM_SPAWN_EGG = registerSpawnEgg(EntityTypeRegistry.MOOBLOOM);
    public static final Item DRENCHED_SPAWN_EGG = registerSpawnEgg(EntityTypeRegistry.DRENCHED);
    public static final Item RIME_SPAWN_EGG = registerSpawnEgg(EntityTypeRegistry.RIME);
    public static final Item DERELICT_SPAWN_EGG = registerSpawnEgg(EntityTypeRegistry.DERELICT);
    public static final Item ANCHOR = register("anchor", AnchorItem::new, ModItemSettings.anchor(12.0f, -3.5f));
    public static final Item SUSPICIOUS_SPIDER_SPAWN_EGG = registerSpawnEgg(EntityTypeRegistry.SUSPICIOUS_SPIDER);
    public static final Item WILDFIRE_SPAWN_EGG = registerSpawnEgg(EntityTypeRegistry.WILDFIRE);
    public static final Item NETHER_HEART = register(
            "nether_heart", settings -> new SmithingTemplateItem(
                    Component.translatable(
                            Util.makeDescriptionId("item", NekomasFixed.id("smithing_template.ingredients_shield_trident"))
                    ).withStyle(ChatFormatting.BLUE),
                    Component.translatable(
                            Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.netherite_upgrade.ingredients"))
                    ).withStyle(ChatFormatting.BLUE),
                    Component.nullToEmpty(""),
                    Component.nullToEmpty(""),
                    List.of(NekomasFixed.id("container/slot/trident"),NekomasFixed.id("container/slot/shield")),
                    List.of(Identifier.withDefaultNamespace("container/slot/ingot")),
                    settings),new Item.Properties().rarity(Rarity.UNCOMMON).fireResistant().delayedComponent(DataComponents.DAMAGE_RESISTANT, (context) -> new DamageResistant(context.getOrThrow(DamageTypeTags.IS_EXPLOSION)))
    );
    public static final Item WILDFIRE_TRIDENT = register("wildfire_trident", WildfireTridentItem::new, new Item.Properties()
            .rarity(Rarity.RARE).durability(1000).attributes(WildfireTridentItem.createAttributeModifiers())
            .component(DataComponents.TOOL, WildfireTridentItem.createToolComponent()).enchantable(1)
            .component(DataComponents.WEAPON, new Weapon(1)).fireResistant());
    public static final Item WILDFIRE_SHIELD = register("wildfire_shield", WildfireShieldItem::new,
            new Item.Properties().rarity(Rarity.RARE).durability(336).repairable(ItemTags.REPAIRS_NETHERITE_ARMOR).equippableUnswappable(EquipmentSlot.OFFHAND)
                    .delayedComponent(DataComponents.BLOCKS_ATTACKS,context ->
                            new BlocksAttacks(
                                    0.25F,1.0F,
                                    List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F)),
                                    new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F),
                                    Optional.of(context.getOrThrow(DamageTypeTags.BYPASSES_SHIELD)),
                                    Optional.of(SoundEvents.SHIELD_BLOCK),
                                    Optional.of(SoundEvents.SHIELD_BREAK)))
                    .component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BREAK).fireResistant());
    public static final Item JEWEL_ARMOR_TRIM_SMITHING_TEMPLATE = register("jewel_armor_trim_smithing_template", SmithingTemplateItem::createArmorTrimTemplate, new Item.Properties().rarity(Rarity.UNCOMMON).fireResistant().delayedComponent(DataComponents.DAMAGE_RESISTANT, (context) -> new DamageResistant(context.getOrThrow(DamageTypeTags.IS_EXPLOSION))));

    public static final Item CROWN_SMITHING_TEMPLATE = register("crown_smithing_template", settings ->
            new SmithingTemplateItem(Component.translatable(Util.makeDescriptionId("item", NekomasFixed.id("helmets")))
                    .withStyle(ChatFormatting.BLUE), Component.translatable(Util.makeDescriptionId("item", NekomasFixed.id("nether_heart")))
                    .withStyle(ChatFormatting.BLUE), Component.nullToEmpty(""), Component.nullToEmpty(""), List.of(NekomasFixed.id("container/slot/helmet")),
                    List.of(NekomasFixed.id("container/slot/nether_heart")), settings),new Item.Properties().rarity(Rarity.UNCOMMON).fireResistant().delayedComponent(DataComponents.DAMAGE_RESISTANT, (context) -> new DamageResistant(context.getOrThrow(DamageTypeTags.IS_EXPLOSION))));
    public static final Item COPPER_CROWN = register("copper_crown", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.COPPER, ArmorType.HELMET)
            .component(DataComponents.EQUIPPABLE, Equippable.builder(ArmorType.HELMET.getSlot()).setEquipSound(SoundEvents.ARMOR_EQUIP_COPPER)
                    .setAsset(ModEquipmentAssetKeys.COPPER_CROWN).build()));
    public static final Item IRON_CROWN = register("iron_crown", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.IRON, ArmorType.HELMET)
            .component(DataComponents.EQUIPPABLE, Equippable.builder(ArmorType.HELMET.getSlot()).setEquipSound(SoundEvents.ARMOR_EQUIP_IRON)
                    .setAsset(ModEquipmentAssetKeys.IRON_CROWN).build()));
    public static final Item GOLDEN_CROWN = register("golden_crown", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.GOLD, ArmorType.HELMET)
            .component(DataComponents.EQUIPPABLE, Equippable.builder(ArmorType.HELMET.getSlot()).setEquipSound(SoundEvents.ARMOR_EQUIP_GOLD)
                    .setAsset(ModEquipmentAssetKeys.GOLDEN_CROWN).build()));
    public static final Item DIAMOND_CROWN = register("diamond_crown", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.HELMET)
            .component(DataComponents.EQUIPPABLE, Equippable.builder(ArmorType.HELMET.getSlot()).setEquipSound(SoundEvents.ARMOR_EQUIP_DIAMOND)
                    .setAsset(ModEquipmentAssetKeys.DIAMOND_CROWN).build()));
    public static final Item NETHERITE_CROWN = register("netherite_crown", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.NETHERITE, ArmorType.HELMET)
            .component(DataComponents.EQUIPPABLE, Equippable.builder(ArmorType.HELMET.getSlot()).setEquipSound(SoundEvents.ARMOR_EQUIP_NETHERITE)
                    .setAsset(ModEquipmentAssetKeys.NETHERITE_CROWN).build()));

    public static final Item SLINGSHOT = register("slingshot", SlingshotItem::new, new Item.Properties().durability(384));
    public static final Item WOODEN_SICKLE = register("wooden_sickle", SickleItem::new, ModItemSettings.sickle(ToolMaterial.WOOD, SickleItem.SPEED));
    public static final Item STONE_SICKLE = register("stone_sickle", SickleItem::new, ModItemSettings.sickle(ToolMaterial.STONE, SickleItem.SPEED));
    public static final Item COPPER_SICKLE = register("copper_sickle", SickleItem::new, ModItemSettings.sickle(ToolMaterial.COPPER, SickleItem.SPEED));
    public static final Item IRON_SICKLE = register("iron_sickle", SickleItem::new, ModItemSettings.sickle(ToolMaterial.IRON, SickleItem.SPEED));
    public static final Item GOLDEN_SICKLE = register("golden_sickle", SickleItem::new, ModItemSettings.sickle(ToolMaterial.GOLD, SickleItem.SPEED));
    public static final Item DIAMOND_SICKLE = register("diamond_sickle", SickleItem::new, ModItemSettings.sickle(ToolMaterial.DIAMOND, SickleItem.SPEED));
    public static final Item NETHERITE_SICKLE = register("netherite_sickle", SickleItem::new, ModItemSettings.sickle(ToolMaterial.NETHERITE, SickleItem.SPEED).fireResistant());

    public static final Item SWEETBERRY_CAKE = register(BlockRegistry.SWEETBERRY_CAKE, new Item.Properties().stacksTo(1));
    public static final Item PAN_CAKE = register(BlockRegistry.PAN_CAKE, new Item.Properties().stacksTo(1));
    public static final Item GLOWBERRY_CAKE = register(BlockRegistry.GLOWBERRY_CAKE, new Item.Properties().stacksTo(1));
    public static final Item APPLE_CAKE = register(BlockRegistry.APPLE_CAKE, new Item.Properties().stacksTo(1));
    public static final Item VANILLA_CAKE = register(BlockRegistry.VANILLA_CAKE, new Item.Properties().stacksTo(1));
    public static final Item COOKIE_CAKE = register(BlockRegistry.COOKIE_CAKE, new Item.Properties().stacksTo(1));
    public static final Item CHOCOLATE_CAKE = register(BlockRegistry.CHOCOLATE_CAKE, new Item.Properties().stacksTo(1));
    public static final Item BEETROOT_CAKE = register(BlockRegistry.BEETROOT_CAKE, new Item.Properties().stacksTo(1));

    public static final Item BAOBAB_LOG = register(BlockRegistry.BAOBAB_LOG);
    public static final Item BAOBAB_WOOD = register(BlockRegistry.BAOBAB_WOOD);
    public static final Item STRIPPED_BAOBAB_LOG = register(BlockRegistry.STRIPPED_BAOBAB_LOG);
    public static final Item STRIPPED_BAOBAB_WOOD = register(BlockRegistry.STRIPPED_BAOBAB_WOOD);
    public static final Item BAOBAB_PLANKS = register(BlockRegistry.BAOBAB_PLANKS);
    public static final Item BAOBAB_STAIRS = register(BlockRegistry.BAOBAB_STAIRS);
    public static final Item BAOBAB_SLAB = register(BlockRegistry.BAOBAB_SLAB);
    public static final Item BAOBAB_FENCE = register(BlockRegistry.BAOBAB_FENCE);
    public static final Item BAOBAB_FENCE_GATE = register(BlockRegistry.BAOBAB_FENCE_GATE);
    public static final Item BAOBAB_DOOR = register(BlockRegistry.BAOBAB_DOOR, DoubleHighBlockItem::new);
    public static final Item BAOBAB_TRAPDOOR = register(BlockRegistry.BAOBAB_TRAPDOOR);
    public static final Item BAOBAB_PRESSURE_PLATE = register(BlockRegistry.BAOBAB_PRESSURE_PLATE);
    public static final Item BAOBAB_BUTTON = register(BlockRegistry.BAOBAB_BUTTON);
    public static final Item BAOBAB_LEAVES = register(BlockRegistry.BAOBAB_LEAVES);
    public static final Item BAOBAB_SAPLING = register(BlockRegistry.BAOBAB_SAPLING);
    public static final Item BAOBAB_SEEDS = register("baobab_seeds", BaobabSeedsItem::new, new Item.Properties().stacksTo(64));
    public static final FoodProperties BAOBAB_FRUIT_FOOD = new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build();
    public static final Item BAOBAB_FRUIT = register("baobab_fruit", new Item.Properties().food(BAOBAB_FRUIT_FOOD));
    public static final Item ROPE = register(BlockRegistry.ROPE, RopeItem::new);
    public static final Item BAOBAB_SHELF = register(BlockRegistry.BAOBAB_SHELF);
    public static final Item BAOBAB_SIGN = register(BlockRegistry.BAOBAB_SIGN, (block, settings) ->
            new SignItem(block, BlockRegistry.BAOBAB_WALL_SIGN, settings), new Item.Properties().stacksTo(16));
    public static final Item BAOBAB_HANGING_SIGN = register(BlockRegistry.BAOBAB_HANGING_SIGN,(block, settings) ->
            new HangingSignItem(block, BlockRegistry.BAOBAB_WALL_HANGING_SIGN, settings), new Item.Properties().stacksTo(16));
    public static final Item BAOBAB_BOAT = register("baobab_boat", settings ->
            new BoatItem(EntityTypeRegistry.BAOBAB_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BAOBAB_CHEST_BOAT = register("baobab_chest_boat", settings ->
            new BoatItem(EntityTypeRegistry.BAOBAB_CHEST_BOAT, settings), new Item.Properties().stacksTo(1));

    public static final Item TERMITE_SPAWN_EGG = registerSpawnEgg(EntityTypeRegistry.TERMITE);
    public static final Item TERMITE_BLOCK = register(BlockRegistry.TERMITE_BLOCK);
    public static final Item TERMITE_HIVE = register(BlockRegistry.TERMITE_HIVE);
    public static final Item HOLLOW_OAK_LOG = register(BlockRegistry.HOLLOW_OAK_LOG);
    public static final Item HOLLOW_SPRUCE_LOG = register(BlockRegistry.HOLLOW_SPRUCE_LOG);
    public static final Item HOLLOW_BIRCH_LOG = register(BlockRegistry.HOLLOW_BIRCH_LOG);
    public static final Item HOLLOW_JUNGLE_LOG = register(BlockRegistry.HOLLOW_JUNGLE_LOG);
    public static final Item HOLLOW_ACACIA_LOG = register(BlockRegistry.HOLLOW_ACACIA_LOG);
    public static final Item HOLLOW_DARK_OAK_LOG = register(BlockRegistry.HOLLOW_DARK_OAK_LOG);
    public static final Item HOLLOW_MANGROVE_LOG = register(BlockRegistry.HOLLOW_MANGROVE_LOG);
    public static final Item HOLLOW_CHERRY_LOG = register(BlockRegistry.HOLLOW_CHERRY_LOG);
    public static final Item HOLLOW_PALE_OAK_LOG = register(BlockRegistry.HOLLOW_PALE_OAK_LOG);
    public static final Item HOLLOW_BAMBOO_BLOCK = register(BlockRegistry.HOLLOW_BAMBOO_BLOCK);
    public static final Item HOLLOW_WARPED_STEM = register(BlockRegistry.HOLLOW_WARPED_STEM);
    public static final Item HOLLOW_CRIMSON_STEM = register(BlockRegistry.HOLLOW_CRIMSON_STEM);
    public static final Item HOLLOW_BAOBAB_LOG = register(BlockRegistry.HOLLOW_BAOBAB_LOG);

    public static final Item BOAT_UPGRADE_TEMPLATE = register("boat_upgrade_template", settings ->
            new SmithingTemplateItem(Component.translatable(Util.makeDescriptionId("item", NekomasFixed.id("boat")))
                    .withStyle(ChatFormatting.BLUE), Component.translatable(Util.makeDescriptionId("item", NekomasFixed.id("planks")))
                    .withStyle(ChatFormatting.BLUE), Component.nullToEmpty(""), Component.nullToEmpty(""), List.of(NekomasFixed.id("container/slot/boat")),
                    List.of(NekomasFixed.id("container/slot/planks")), settings),new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final Item BIG_OAK_BOAT = register("big_oak_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_OAK_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_SPRUCE_BOAT = register("big_spruce_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_SPRUCE_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_BIRCH_BOAT = register("big_birch_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_BIRCH_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_JUNGLE_BOAT = register("big_jungle_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_JUNGLE_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_ACACIA_BOAT = register("big_acacia_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_ACACIA_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_DARK_OAK_BOAT = register("big_dark_oak_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_DARK_OAK_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_MANGROVE_BOAT = register("big_mangrove_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_MANGROVE_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_CHERRY_BOAT = register("big_cherry_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_CHERRY_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_PALE_OAK_BOAT = register("big_pale_oak_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_PALE_OAK_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_BAMBOO_BOAT = register("big_bamboo_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_BAMBOO_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item BIG_BAOBAB_BOAT = register("big_baobab_boat", settings -> new BoatItem(EntityTypeRegistry.BIG_BAOBAB_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_OAK_BOAT = register("huge_oak_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_OAK_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_SPRUCE_BOAT = register("huge_spruce_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_SPRUCE_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_BIRCH_BOAT = register("huge_birch_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_BIRCH_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_JUNGLE_BOAT = register("huge_jungle_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_JUNGLE_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_ACACIA_BOAT = register("huge_acacia_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_ACACIA_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_DARK_OAK_BOAT = register("huge_dark_oak_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_DARK_OAK_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_MANGROVE_BOAT = register("huge_mangrove_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_MANGROVE_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_CHERRY_BOAT = register("huge_cherry_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_CHERRY_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_PALE_OAK_BOAT = register("huge_pale_oak_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_PALE_OAK_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_BAMBOO_BOAT = register("huge_bamboo_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_BAMBOO_BOAT, settings), new Item.Properties().stacksTo(1));
    public static final Item HUGE_BAOBAB_BOAT = register("huge_baobab_boat", settings -> new BoatItem(EntityTypeRegistry.HUGE_BAOBAB_BOAT, settings), new Item.Properties().stacksTo(1));

    public static final Item SPECIAL_STEW = register("special_stew",SpecialSoupItem::new, new Item.Properties().stacksTo(1).food((new FoodProperties.Builder()).nutrition(0).saturationModifier(0.0F).build()).usingConvertsTo(Items.BOWL));
    public static final Holder<Potion> LIGHTNING = register("lightning", new Potion("lightning", new MobEffectInstance(EffectRegistry.LIGHTNING, 1)));
    public static final Item CLEAR_ITEM_FRAME = register("clear_item_frame",
            settings -> new ClearItemFrameItem(EntityTypeRegistry.CLEAR_ITEM_FRAME, settings), new Item.Properties());

    private static Holder<Potion> register(String name, Potion potion) {
        return Registry.registerForHolder(BuiltInRegistries.POTION, NekomasFixed.id(name), potion);
    }



    public static final Item AMBER_WOOL = register(BlockRegistry.AMBER_WOOL);
    public static final Item AQUA_WOOL = register(BlockRegistry.AQUA_WOOL);
    public static final Item INDIGO_WOOL = register(BlockRegistry.INDIGO_WOOL);
    public static final Item MAROON_WOOL = register(BlockRegistry.MAROON_WOOL);
    public static final Item AMBER_CARPET = register(BlockRegistry.AMBER_CARPET);
    public static final Item AQUA_CARPET = register(BlockRegistry.AQUA_CARPET);
    public static final Item INDIGO_CARPET = register(BlockRegistry.INDIGO_CARPET);
    public static final Item MAROON_CARPET = register(BlockRegistry.MAROON_CARPET);

    public static final Item AMBER_TERRACOTTA = register(BlockRegistry.AMBER_TERRACOTTA);
    public static final Item AQUA_TERRACOTTA = register(BlockRegistry.AQUA_TERRACOTTA);
    public static final Item INDIGO_TERRACOTTA = register(BlockRegistry.INDIGO_TERRACOTTA);
    public static final Item MAROON_TERRACOTTA = register(BlockRegistry.MAROON_TERRACOTTA);

    public static final Item AMBER_CONCRETE = register(BlockRegistry.AMBER_CONCRETE);
    public static final Item AQUA_CONCRETE = register(BlockRegistry.AQUA_CONCRETE);
    public static final Item INDIGO_CONCRETE = register(BlockRegistry.INDIGO_CONCRETE);
    public static final Item MAROON_CONCRETE = register(BlockRegistry.MAROON_CONCRETE);
    public static final Item AMBER_CONCRETE_POWDER = register(BlockRegistry.AMBER_CONCRETE_POWDER);
    public static final Item AQUA_CONCRETE_POWDER = register(BlockRegistry.AQUA_CONCRETE_POWDER);
    public static final Item INDIGO_CONCRETE_POWDER = register(BlockRegistry.INDIGO_CONCRETE_POWDER);
    public static final Item MAROON_CONCRETE_POWDER = register(BlockRegistry.MAROON_CONCRETE_POWDER);

    public static final Item AMBER_GLAZED_TERRACOTTA = register(BlockRegistry.AMBER_GLAZED_TERRACOTTA);
    public static final Item AQUA_GLAZED_TERRACOTTA = register(BlockRegistry.AQUA_GLAZED_TERRACOTTA);
    public static final Item INDIGO_GLAZED_TERRACOTTA = register(BlockRegistry.INDIGO_GLAZED_TERRACOTTA);
    public static final Item MAROON_GLAZED_TERRACOTTA = register(BlockRegistry.MAROON_GLAZED_TERRACOTTA);

    public static final Item AMBER_STAINED_GLASS = register(BlockRegistry.AMBER_STAINED_GLASS);
    public static final Item AQUA_STAINED_GLASS = register(BlockRegistry.AQUA_STAINED_GLASS);
    public static final Item INDIGO_STAINED_GLASS = register(BlockRegistry.INDIGO_STAINED_GLASS);
    public static final Item MAROON_STAINED_GLASS = register(BlockRegistry.MAROON_STAINED_GLASS);
    public static final Item AMBER_STAINED_GLASS_PANE = register(BlockRegistry.AMBER_STAINED_GLASS_PANE);
    public static final Item AQUA_STAINED_GLASSS_PANE = register(BlockRegistry.AQUA_STAINED_GLASS_PANE);
    public static final Item INDIGO_STAINED_GLASSS_PANE = register(BlockRegistry.INDIGO_STAINED_GLASS_PANE);
    public static final Item MAROON_STAINED_GLASSS_PANE = register(BlockRegistry.MAROON_STAINED_GLASS_PANE);

    public static final Item AMBER_SHULKER_BOX = register(BlockRegistry.AMBER_SHULKER_BOX, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
    public static final Item AQUA_SHULKER_BOX = register(BlockRegistry.AQUA_SHULKER_BOX, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
    public static final Item INDIGO_SHULKER_BOX = register(BlockRegistry.INDIGO_SHULKER_BOX, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));
    public static final Item MAROON_SHULKER_BOX = register(BlockRegistry.MAROON_SHULKER_BOX, new Item.Properties().stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY));

    public static final Item AMBER_BED = register(BlockRegistry.AMBER_BED, BedItem::new, (new Item.Properties()).stacksTo(1));
    public static final Item AQUA_BED = register(BlockRegistry.AQUA_BED, BedItem::new, (new Item.Properties()).stacksTo(1));
    public static final Item INDIGO_BED = register(BlockRegistry.INDIGO_BED, BedItem::new, (new Item.Properties()).stacksTo(1));
    public static final Item MAROON_BED = register(BlockRegistry.MAROON_BED, BedItem::new, (new Item.Properties()).stacksTo(1));

    public static final Item AMBER_CANDLE = register(BlockRegistry.AMBER_CANDLE);
    public static final Item AQUA_CANDLE = register(BlockRegistry.AQUA_CANDLE);
    public static final Item INDIGO_CANDLE = register(BlockRegistry.INDIGO_CANDLE);
    public static final Item MAROON_CANDLE = register(BlockRegistry.MAROON_CANDLE);

    public static final Item AMBER_BUNDLE = register("amber_bundle", BundleItem::new, (new Item.Properties()).stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item AQUA_BUNDLE = register("aqua_bundle", BundleItem::new, (new Item.Properties()).stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item INDIGO_BUNDLE = register("indigo_bundle", BundleItem::new, (new Item.Properties()).stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    public static final Item MAROON_BUNDLE = register("maroon_bundle", BundleItem::new, (new Item.Properties()).stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));

    public static final Item AMBER_HARNESS = register("amber_harness",(new Item.Properties()).stacksTo(1).component(DataComponents.EQUIPPABLE, HarnessHelper.ofHarness(ModColors.AMBER)));
    public static final Item AQUA_HARNESS = register("aqua_harness",(new Item.Properties()).stacksTo(1).component(DataComponents.EQUIPPABLE, HarnessHelper.ofHarness(ModColors.AQUA)));
    public static final Item INDIGO_HARNESS = register("indigo_harness",(new Item.Properties()).stacksTo(1).component(DataComponents.EQUIPPABLE,HarnessHelper.ofHarness(ModColors.INDIGO)));
    public static final Item MAROON_HARNESS = register("maroon_harness",(new Item.Properties()).stacksTo(1).component(DataComponents.EQUIPPABLE,HarnessHelper.ofHarness(ModColors.MAROON)));

    public static final Item AMBER_DYE = registerDye("amber_dye", ExtraDyes.AMBER);
    public static final Item AQUA_DYE = registerDye("aqua_dye", ExtraDyes.AQUA);
    public static final Item INDIGO_DYE = registerDye("indigo_dye", ExtraDyes.INDIGO);
    public static final Item MAROON_DYE = registerDye("maroon_dye", ExtraDyes.MAROON);


    public static final Item WHITE_DYED_BRUSH = register("white_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.WHITE, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item LIGHT_GRAY_DYED_BRUSH = register("light_gray_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.LIGHT_GRAY, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item GRAY_DYED_BRUSH = register("gray_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.GRAY, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item BLACK_DYED_BRUSH = register("black_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.BLACK, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item BROWN_DYED_BRUSH = register("brown_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.BROWN, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item RED_DYED_BRUSH = register("red_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.RED, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item ORANGE_DYED_BRUSH = register("orange_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.ORANGE, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item YELLOW_DYED_BRUSH = register("yellow_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.YELLOW, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item LIME_DYED_BRUSH = register("lime_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.LIME, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item GREEN_DYED_BRUSH = register("green_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.GREEN, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item CYAN_DYED_BRUSH = register("cyan_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.CYAN, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item LIGHT_BLUE_DYED_BRUSH = register("light_blue_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.LIGHT_BLUE, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item BLUE_DYED_BRUSH = register("blue_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.BLUE, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item PURPLE_DYED_BRUSH = register("purple_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.PURPLE, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item MAGENTA_DYED_BRUSH = register("magenta_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.MAGENTA, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item PINK_DYED_BRUSH = register("pink_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.PINK, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item AMBER_DYED_BRUSH = register("amber_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.AMBER, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item AQUA_DYED_BRUSH = register("aqua_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.AQUA, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item INDIGO_DYED_BRUSH = register("indigo_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.INDIGO, settings), new Item.Properties().stacksTo(1).durability(64));
    public static final Item MAROON_DYED_BRUSH = register("maroon_dyed_brush", (settings) -> new DyedBrushItem(AllDyes.MAROON, settings), new Item.Properties().stacksTo(1).durability(64));

    public static final Item WHITE_BRICKS = register(BlockRegistry.WHITE_BRICKS);
    public static final Item LIGHT_GRAY_BRICKS = register(BlockRegistry.LIGHT_GRAY_BRICKS);
    public static final Item GRAY_BRICKS = register(BlockRegistry.GRAY_BRICKS);
    public static final Item BLACK_BRICKS = register(BlockRegistry.BLACK_BRICKS);
    public static final Item BROWN_BRICKS = register(BlockRegistry.BROWN_BRICKS);
    public static final Item RED_BRICKS = register(BlockRegistry.RED_BRICKS);
    public static final Item ORANGE_BRICKS = register(BlockRegistry.ORANGE_BRICKS);
    public static final Item YELLOW_BRICKS = register(BlockRegistry.YELLOW_BRICKS);
    public static final Item LIME_BRICKS = register(BlockRegistry.LIME_BRICKS);
    public static final Item GREEN_BRICKS = register(BlockRegistry.GREEN_BRICKS);
    public static final Item CYAN_BRICKS = register(BlockRegistry.CYAN_BRICKS);
    public static final Item LIGHT_BLUE_BRICKS = register(BlockRegistry.LIGHT_BLUE_BRICKS);
    public static final Item BLUE_BRICKS = register(BlockRegistry.BLUE_BRICKS);
    public static final Item PURPLE_BRICKS = register(BlockRegistry.PURPLE_BRICKS);
    public static final Item MAGENTA_BRICKS = register(BlockRegistry.MAGENTA_BRICKS);
    public static final Item PINK_BRICKS = register(BlockRegistry.PINK_BRICKS);
    public static final Item AMBER_BRICKS = register(BlockRegistry.AMBER_BRICKS);
    public static final Item AQUA_BRICKS = register(BlockRegistry.AQUA_BRICKS);
    public static final Item INDIGO_BRICKS = register(BlockRegistry.INDIGO_BRICKS);
    public static final Item MAROON_BRICKS = register(BlockRegistry.MAROON_BRICKS);

    public static final Item WHITE_BRICK_SLAB = register(BlockRegistry.WHITE_BRICK_SLAB);
    public static final Item LIGHT_GRAY_BRICK_SLAB = register(BlockRegistry.LIGHT_GRAY_BRICK_SLAB);
    public static final Item GRAY_BRICK_SLAB = register(BlockRegistry.GRAY_BRICK_SLAB);
    public static final Item BLACK_BRICK_SLAB = register(BlockRegistry.BLACK_BRICK_SLAB);
    public static final Item BROWN_BRICK_SLAB = register(BlockRegistry.BROWN_BRICK_SLAB);
    public static final Item RED_BRICK_SLAB = register(BlockRegistry.RED_BRICK_SLAB);
    public static final Item ORANGE_BRICK_SLAB = register(BlockRegistry.ORANGE_BRICK_SLAB);
    public static final Item YELLOW_BRICK_SLAB = register(BlockRegistry.YELLOW_BRICK_SLAB);
    public static final Item LIME_BRICK_SLAB = register(BlockRegistry.LIME_BRICK_SLAB);
    public static final Item GREEN_BRICK_SLAB = register(BlockRegistry.GREEN_BRICK_SLAB);
    public static final Item CYAN_BRICK_SLAB = register(BlockRegistry.CYAN_BRICK_SLAB);
    public static final Item LIGHT_BLUE_BRICK_SLAB = register(BlockRegistry.LIGHT_BLUE_BRICK_SLAB);
    public static final Item BLUE_BRICK_SLAB = register(BlockRegistry.BLUE_BRICK_SLAB);
    public static final Item PURPLE_BRICK_SLAB = register(BlockRegistry.PURPLE_BRICK_SLAB);
    public static final Item MAGENTA_BRICK_SLAB = register(BlockRegistry.MAGENTA_BRICK_SLAB);
    public static final Item PINK_BRICK_SLAB = register(BlockRegistry.PINK_BRICK_SLAB);
    public static final Item AMBER_BRICK_SLAB = register(BlockRegistry.AMBER_BRICK_SLAB);
    public static final Item AQUA_BRICK_SLAB = register(BlockRegistry.AQUA_BRICK_SLAB);
    public static final Item INDIGO_BRICK_SLAB = register(BlockRegistry.INDIGO_BRICK_SLAB);
    public static final Item MAROON_BRICK_SLAB = register(BlockRegistry.MAROON_BRICK_SLAB);

    public static final Item WHITE_BRICK_STAIRS = register(BlockRegistry.WHITE_BRICK_STAIRS);
    public static final Item LIGHT_GRAY_BRICK_STAIRS = register(BlockRegistry.LIGHT_GRAY_BRICK_STAIRS);
    public static final Item GRAY_BRICK_STAIRS = register(BlockRegistry.GRAY_BRICK_STAIRS);
    public static final Item BLACK_BRICK_STAIRS = register(BlockRegistry.BLACK_BRICK_STAIRS);
    public static final Item BROWN_BRICK_STAIRS = register(BlockRegistry.BROWN_BRICK_STAIRS);
    public static final Item RED_BRICK_STAIRS = register(BlockRegistry.RED_BRICK_STAIRS);
    public static final Item ORANGE_BRICK_STAIRS = register(BlockRegistry.ORANGE_BRICK_STAIRS);
    public static final Item YELLOW_BRICK_STAIRS = register(BlockRegistry.YELLOW_BRICK_STAIRS);
    public static final Item LIME_BRICK_STAIRS = register(BlockRegistry.LIME_BRICK_STAIRS);
    public static final Item GREEN_BRICK_STAIRS = register(BlockRegistry.GREEN_BRICK_STAIRS);
    public static final Item CYAN_BRICK_STAIRS = register(BlockRegistry.CYAN_BRICK_STAIRS);
    public static final Item LIGHT_BLUE_BRICK_STAIRS = register(BlockRegistry.LIGHT_BLUE_BRICK_STAIRS);
    public static final Item BLUE_BRICK_STAIRS = register(BlockRegistry.BLUE_BRICK_STAIRS);
    public static final Item PURPLE_BRICK_STAIRS = register(BlockRegistry.PURPLE_BRICK_STAIRS);
    public static final Item MAGENTA_BRICK_STAIRS = register(BlockRegistry.MAGENTA_BRICK_STAIRS);
    public static final Item PINK_BRICK_STAIRS = register(BlockRegistry.PINK_BRICK_STAIRS);
    public static final Item AMBER_BRICK_STAIRS = register(BlockRegistry.AMBER_BRICK_STAIRS);
    public static final Item AQUA_BRICK_STAIRS = register(BlockRegistry.AQUA_BRICK_STAIRS);
    public static final Item INDIGO_BRICK_STAIRS = register(BlockRegistry.INDIGO_BRICK_STAIRS);
    public static final Item MAROON_BRICK_STAIRS = register(BlockRegistry.MAROON_BRICK_STAIRS);

    public static final Item WHITE_BRICK_WALL = register(BlockRegistry.WHITE_BRICK_WALL);
    public static final Item LIGHT_GRAY_BRICK_WALL = register(BlockRegistry.LIGHT_GRAY_BRICK_WALL);
    public static final Item GRAY_BRICK_WALL = register(BlockRegistry.GRAY_BRICK_WALL);
    public static final Item BLACK_BRICK_WALL = register(BlockRegistry.BLACK_BRICK_WALL);
    public static final Item BROWN_BRICK_WALL = register(BlockRegistry.BROWN_BRICK_WALL);
    public static final Item RED_BRICK_WALL = register(BlockRegistry.RED_BRICK_WALL);
    public static final Item ORANGE_BRICK_WALL = register(BlockRegistry.ORANGE_BRICK_WALL);
    public static final Item YELLOW_BRICK_WALL = register(BlockRegistry.YELLOW_BRICK_WALL);
    public static final Item LIME_BRICK_WALL = register(BlockRegistry.LIME_BRICK_WALL);
    public static final Item GREEN_BRICK_WALL = register(BlockRegistry.GREEN_BRICK_WALL);
    public static final Item CYAN_BRICK_WALL = register(BlockRegistry.CYAN_BRICK_WALL);
    public static final Item LIGHT_BLUE_BRICK_WALL = register(BlockRegistry.LIGHT_BLUE_BRICK_WALL);
    public static final Item BLUE_BRICK_WALL = register(BlockRegistry.BLUE_BRICK_WALL);
    public static final Item PURPLE_BRICK_WALL = register(BlockRegistry.PURPLE_BRICK_WALL);
    public static final Item MAGENTA_BRICK_WALL = register(BlockRegistry.MAGENTA_BRICK_WALL);
    public static final Item PINK_BRICK_WALL = register(BlockRegistry.PINK_BRICK_WALL);
    public static final Item AMBER_BRICK_WALL = register(BlockRegistry.AMBER_BRICK_WALL);
    public static final Item AQUA_BRICK_WALL = register(BlockRegistry.AQUA_BRICK_WALL);
    public static final Item INDIGO_BRICK_WALL = register(BlockRegistry.INDIGO_BRICK_WALL);
    public static final Item MAROON_BRICK_WALL = register(BlockRegistry.MAROON_BRICK_WALL);


    public static final Item CLEAR_FROGLIGHT = register(BlockRegistry.CLEAR_FROGLIGHT);
    public static final Item CLOUDY_FROGLIGHT = register(BlockRegistry.CLOUDY_FROGLIGHT);
    public static final Item CASCADING_FROGLIGHT = register(BlockRegistry.CASCADING_FROGLIGHT);
    public static final Item CLOUDBURST_FROGLIGHT = register(BlockRegistry.CLOUDBURST_FROGLIGHT);
    public static final Item CHAMOISEE_FROGLIGHT = register(BlockRegistry.CHAMOISEE_FROGLIGHT);
    public static final Item SANGUINE_FROGLIGHT = register(BlockRegistry.SANGUINE_FROGLIGHT);
    public static final Item VERMILION_FROGLIGHT = register(BlockRegistry.VERMILION_FROGLIGHT);
    public static final Item MANDARIN_FROGLIGHT = register(BlockRegistry.MANDARIN_FROGLIGHT);
    public static final Item LEMON_FROGLIGHT = register(BlockRegistry.LEMON_FROGLIGHT);
    public static final Item KIWI_FROGLIGHT = register(BlockRegistry.KIWI_FROGLIGHT);
    public static final Item SEAFOAM_FROGLIGHT = register(BlockRegistry.SEAFOAM_FROGLIGHT);
    public static final Item TEAL_FROGLIGHT = register(BlockRegistry.TEAL_FROGLIGHT);
    public static final Item CERULEAN_FROGLIGHT = register(BlockRegistry.CERULEAN_FROGLIGHT);
    public static final Item NAVY_FROGLIGHT = register(BlockRegistry.NAVY_FROGLIGHT);
    public static final Item LAVENDER_FROGLIGHT = register(BlockRegistry.LAVENDER_FROGLIGHT);
    public static final Item THULIAN_FROGLIGHT = register(BlockRegistry.THULIAN_FROGLIGHT);
    public static final Item SAKURA_FROGLIGHT = register(BlockRegistry.SAKURA_FROGLIGHT);

    public static final Item WHITE_SPOTTED_WOOL = register(BlockRegistry.WHITE_SPOTTED_WOOL);
    public static final Item LIGHT_GRAY_SPOTTED_WOOL = register(BlockRegistry.LIGHT_GRAY_SPOTTED_WOOL);
    public static final Item GRAY_SPOTTED_WOOL = register(BlockRegistry.GRAY_SPOTTED_WOOL);
    public static final Item BLACK_SPOTTED_WOOL = register(BlockRegistry.BLACK_SPOTTED_WOOL);
    public static final Item BROWN_SPOTTED_WOOL = register(BlockRegistry.BROWN_SPOTTED_WOOL);
    public static final Item RED_SPOTTED_WOOL = register(BlockRegistry.RED_SPOTTED_WOOL);
    public static final Item ORANGE_SPOTTED_WOOL = register(BlockRegistry.ORANGE_SPOTTED_WOOL);
    public static final Item YELLOW_SPOTTED_WOOL = register(BlockRegistry.YELLOW_SPOTTED_WOOL);
    public static final Item LIME_SPOTTED_WOOL = register(BlockRegistry.LIME_SPOTTED_WOOL);
    public static final Item GREEN_SPOTTED_WOOL = register(BlockRegistry.GREEN_SPOTTED_WOOL);
    public static final Item CYAN_SPOTTED_WOOL = register(BlockRegistry.CYAN_SPOTTED_WOOL);
    public static final Item LIGHT_BLUE_SPOTTED_WOOL = register(BlockRegistry.LIGHT_BLUE_SPOTTED_WOOL);
    public static final Item BLUE_SPOTTED_WOOL = register(BlockRegistry.BLUE_SPOTTED_WOOL);
    public static final Item PURPLE_SPOTTED_WOOL = register(BlockRegistry.PURPLE_SPOTTED_WOOL);
    public static final Item MAGENTA_SPOTTED_WOOL = register(BlockRegistry.MAGENTA_SPOTTED_WOOL);
    public static final Item PINK_SPOTTED_WOOL = register(BlockRegistry.PINK_SPOTTED_WOOL);
    public static final Item AMBER_SPOTTED_WOOL = register(BlockRegistry.AMBER_SPOTTED_WOOL);
    public static final Item AQUA_SPOTTED_WOOL = register(BlockRegistry.AQUA_SPOTTED_WOOL);
    public static final Item INDIGO_SPOTTED_WOOL = register(BlockRegistry.INDIGO_SPOTTED_WOOL);
    public static final Item MAROON_SPOTTED_WOOL = register(BlockRegistry.MAROON_SPOTTED_WOOL);

    public static final Item WHITE_SPOTTED_CARPET = registerCarpet(BlockRegistry.WHITE_SPOTTED_CARPET, DyeColor.WHITE);
    public static final Item LIGHT_GRAY_SPOTTED_CARPET = registerCarpet(BlockRegistry.LIGHT_GRAY_SPOTTED_CARPET, DyeColor.LIGHT_GRAY);
    public static final Item GRAY_SPOTTED_CARPET = registerCarpet(BlockRegistry.GRAY_SPOTTED_CARPET, DyeColor.GRAY);
    public static final Item BLACK_SPOTTED_CARPET = registerCarpet(BlockRegistry.BLACK_SPOTTED_CARPET, DyeColor.BLACK);
    public static final Item BROWN_SPOTTED_CARPET = registerCarpet(BlockRegistry.BROWN_SPOTTED_CARPET, DyeColor.BROWN);
    public static final Item RED_SPOTTED_CARPET = registerCarpet(BlockRegistry.RED_SPOTTED_CARPET, DyeColor.RED);
    public static final Item ORANGE_SPOTTED_CARPET = registerCarpet(BlockRegistry.ORANGE_SPOTTED_CARPET, DyeColor.ORANGE);
    public static final Item YELLOW_SPOTTED_CARPET = registerCarpet(BlockRegistry.YELLOW_SPOTTED_CARPET, DyeColor.YELLOW);
    public static final Item LIME_SPOTTED_CARPET = registerCarpet(BlockRegistry.LIME_SPOTTED_CARPET, DyeColor.LIME);
    public static final Item GREEN_SPOTTED_CARPET = registerCarpet(BlockRegistry.GREEN_SPOTTED_CARPET, DyeColor.GREEN);
    public static final Item CYAN_SPOTTED_CARPET = registerCarpet(BlockRegistry.CYAN_SPOTTED_CARPET, DyeColor.CYAN);
    public static final Item LIGHT_BLUE_SPOTTED_CARPET = registerCarpet(BlockRegistry.LIGHT_BLUE_SPOTTED_CARPET, DyeColor.LIGHT_BLUE);
    public static final Item BLUE_SPOTTED_CARPET = registerCarpet(BlockRegistry.BLUE_SPOTTED_CARPET, DyeColor.BLUE);
    public static final Item PURPLE_SPOTTED_CARPET = registerCarpet(BlockRegistry.PURPLE_SPOTTED_CARPET, DyeColor.PURPLE);
    public static final Item MAGENTA_SPOTTED_CARPET = registerCarpet(BlockRegistry.MAGENTA_SPOTTED_CARPET, DyeColor.MAGENTA);
    public static final Item PINK_SPOTTED_CARPET = registerCarpet(BlockRegistry.PINK_SPOTTED_CARPET, DyeColor.PINK);
    public static final Item AMBER_SPOTTED_CARPET = registerCarpet(BlockRegistry.AMBER_SPOTTED_CARPET, ExtraDyes.AMBER);
    public static final Item AQUA_SPOTTED_CARPET = registerCarpet(BlockRegistry.AQUA_SPOTTED_CARPET, ExtraDyes.AQUA);
    public static final Item INDIGO_SPOTTED_CARPET = registerCarpet(BlockRegistry.INDIGO_SPOTTED_CARPET, ExtraDyes.INDIGO);
    public static final Item MAROON_SPOTTED_CARPET = registerCarpet(BlockRegistry.MAROON_SPOTTED_CARPET, ExtraDyes.MAROON);

    public static final Item GLOWING_WHITE_WOOL = register(BlockRegistry.GLOWING_WHITE_WOOL);
    public static final Item GLOWING_LIGHT_GRAY_WOOL = register(BlockRegistry.GLOWING_LIGHT_GRAY_WOOL);
    public static final Item GLOWING_GRAY_WOOL = register(BlockRegistry.GLOWING_GRAY_WOOL);
    public static final Item GLOWING_BLACK_WOOL = register(BlockRegistry.GLOWING_BLACK_WOOL);
    public static final Item GLOWING_BROWN_WOOL = register(BlockRegistry.GLOWING_BROWN_WOOL);
    public static final Item GLOWING_RED_WOOL = register(BlockRegistry.GLOWING_RED_WOOL);
    public static final Item GLOWING_ORANGE_WOOL = register(BlockRegistry.GLOWING_ORANGE_WOOL);
    public static final Item GLOWING_YELLOW_WOOL = register(BlockRegistry.GLOWING_YELLOW_WOOL);
    public static final Item GLOWING_LIME_WOOL = register(BlockRegistry.GLOWING_LIME_WOOL);
    public static final Item GLOWING_GREEN_WOOL = register(BlockRegistry.GLOWING_GREEN_WOOL);
    public static final Item GLOWING_CYAN_WOOL = register(BlockRegistry.GLOWING_CYAN_WOOL);
    public static final Item GLOWING_LIGHT_BLUE_WOOL = register(BlockRegistry.GLOWING_LIGHT_BLUE_WOOL);
    public static final Item GLOWING_BLUE_WOOL = register(BlockRegistry.GLOWING_BLUE_WOOL);
    public static final Item GLOWING_PURPLE_WOOL = register(BlockRegistry.GLOWING_PURPLE_WOOL);
    public static final Item GLOWING_MAGENTA_WOOL = register(BlockRegistry.GLOWING_MAGENTA_WOOL);
    public static final Item GLOWING_PINK_WOOL = register(BlockRegistry.GLOWING_PINK_WOOL);
    public static final Item GLOWING_AMBER_WOOL = register(BlockRegistry.GLOWING_AMBER_WOOL);
    public static final Item GLOWING_AQUA_WOOL = register(BlockRegistry.GLOWING_AQUA_WOOL);
    public static final Item GLOWING_INDIGO_WOOL = register(BlockRegistry.GLOWING_INDIGO_WOOL);
    public static final Item GLOWING_MAROON_WOOL = register(BlockRegistry.GLOWING_MAROON_WOOL);

    public static final Item GLOWING_WHITE_CARPET = registerCarpet(BlockRegistry.GLOWING_WHITE_CARPET, DyeColor.WHITE);
    public static final Item GLOWING_LIGHT_GRAY_CARPET = registerCarpet(BlockRegistry.GLOWING_LIGHT_GRAY_CARPET, DyeColor.LIGHT_GRAY);
    public static final Item GLOWING_GRAY_CARPET = registerCarpet(BlockRegistry.GLOWING_GRAY_CARPET, DyeColor.GRAY);
    public static final Item GLOWING_BLACK_CARPET = registerCarpet(BlockRegistry.GLOWING_BLACK_CARPET, DyeColor.BLACK);
    public static final Item GLOWING_BROWN_CARPET = registerCarpet(BlockRegistry.GLOWING_BROWN_CARPET, DyeColor.BROWN);
    public static final Item GLOWING_RED_CARPET = registerCarpet(BlockRegistry.GLOWING_RED_CARPET, DyeColor.RED);
    public static final Item GLOWING_ORANGE_CARPET = registerCarpet(BlockRegistry.GLOWING_ORANGE_CARPET, DyeColor.ORANGE);
    public static final Item GLOWING_YELLOW_CARPET = registerCarpet(BlockRegistry.GLOWING_YELLOW_CARPET, DyeColor.YELLOW);
    public static final Item GLOWING_LIME_CARPET = registerCarpet(BlockRegistry.GLOWING_LIME_CARPET, DyeColor.LIME);
    public static final Item GLOWING_GREEN_CARPET = registerCarpet(BlockRegistry.GLOWING_GREEN_CARPET, DyeColor.GREEN);
    public static final Item GLOWING_CYAN_CARPET = registerCarpet(BlockRegistry.GLOWING_CYAN_CARPET, DyeColor.CYAN);
    public static final Item GLOWING_LIGHT_BLUE_CARPET = registerCarpet(BlockRegistry.GLOWING_LIGHT_BLUE_CARPET, DyeColor.LIGHT_BLUE);
    public static final Item GLOWING_BLUE_CARPET = registerCarpet(BlockRegistry.GLOWING_BLUE_CARPET, DyeColor.BLUE);
    public static final Item GLOWING_PURPLE_CARPET = registerCarpet(BlockRegistry.GLOWING_PURPLE_CARPET, DyeColor.PURPLE);
    public static final Item GLOWING_MAGENTA_CARPET = registerCarpet(BlockRegistry.GLOWING_MAGENTA_CARPET, DyeColor.MAGENTA);
    public static final Item GLOWING_PINK_CARPET = registerCarpet(BlockRegistry.GLOWING_PINK_CARPET, DyeColor.PINK);
    public static final Item GLOWING_AMBER_CARPET = registerCarpet(BlockRegistry.GLOWING_AMBER_CARPET, ExtraDyes.AMBER);
    public static final Item GLOWING_AQUA_CARPET = registerCarpet(BlockRegistry.GLOWING_AQUA_CARPET, ExtraDyes.AQUA);
    public static final Item GLOWING_INDIGO_CARPET = registerCarpet(BlockRegistry.GLOWING_INDIGO_CARPET, ExtraDyes.INDIGO);
    public static final Item GLOWING_MAROON_CARPET = registerCarpet(BlockRegistry.GLOWING_MAROON_CARPET, ExtraDyes.MAROON);

    public static final Item GLOWING_SPOTTED_WHITE_WOOL = register(BlockRegistry.GLOWING_SPOTTED_WHITE_WOOL);
    public static final Item GLOWING_SPOTTED_LIGHT_GRAY_WOOL = register(BlockRegistry.GLOWING_SPOTTED_LIGHT_GRAY_WOOL);
    public static final Item GLOWING_SPOTTED_GRAY_WOOL = register(BlockRegistry.GLOWING_SPOTTED_GRAY_WOOL);
    public static final Item GLOWING_SPOTTED_BLACK_WOOL = register(BlockRegistry.GLOWING_SPOTTED_BLACK_WOOL);
    public static final Item GLOWING_SPOTTED_BROWN_WOOL = register(BlockRegistry.GLOWING_SPOTTED_BROWN_WOOL);
    public static final Item GLOWING_SPOTTED_RED_WOOL = register(BlockRegistry.GLOWING_SPOTTED_RED_WOOL);
    public static final Item GLOWING_SPOTTED_ORANGE_WOOL = register(BlockRegistry.GLOWING_SPOTTED_ORANGE_WOOL);
    public static final Item GLOWING_SPOTTED_YELLOW_WOOL = register(BlockRegistry.GLOWING_SPOTTED_YELLOW_WOOL);
    public static final Item GLOWING_SPOTTED_LIME_WOOL = register(BlockRegistry.GLOWING_SPOTTED_LIME_WOOL);
    public static final Item GLOWING_SPOTTED_GREEN_WOOL = register(BlockRegistry.GLOWING_SPOTTED_GREEN_WOOL);
    public static final Item GLOWING_SPOTTED_CYAN_WOOL = register(BlockRegistry.GLOWING_SPOTTED_CYAN_WOOL);
    public static final Item GLOWING_SPOTTED_LIGHT_BLUE_WOOL = register(BlockRegistry.GLOWING_SPOTTED_LIGHT_BLUE_WOOL);
    public static final Item GLOWING_SPOTTED_BLUE_WOOL = register(BlockRegistry.GLOWING_SPOTTED_BLUE_WOOL);
    public static final Item GLOWING_SPOTTED_PURPLE_WOOL = register(BlockRegistry.GLOWING_SPOTTED_PURPLE_WOOL);
    public static final Item GLOWING_SPOTTED_MAGENTA_WOOL = register(BlockRegistry.GLOWING_SPOTTED_MAGENTA_WOOL);
    public static final Item GLOWING_SPOTTED_PINK_WOOL = register(BlockRegistry.GLOWING_SPOTTED_PINK_WOOL);
    public static final Item GLOWING_SPOTTED_AMBER_WOOL = register(BlockRegistry.GLOWING_SPOTTED_AMBER_WOOL);
    public static final Item GLOWING_SPOTTED_AQUA_WOOL = register(BlockRegistry.GLOWING_SPOTTED_AQUA_WOOL);
    public static final Item GLOWING_SPOTTED_INDIGO_WOOL = register(BlockRegistry.GLOWING_SPOTTED_INDIGO_WOOL);
    public static final Item GLOWING_SPOTTED_MAROON_WOOL = register(BlockRegistry.GLOWING_SPOTTED_MAROON_WOOL);

    public static final Item GLOWING_SPOTTED_WHITE_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_WHITE_CARPET, DyeColor.WHITE);
    public static final Item GLOWING_SPOTTED_LIGHT_GRAY_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_LIGHT_GRAY_CARPET, DyeColor.LIGHT_GRAY);
    public static final Item GLOWING_SPOTTED_GRAY_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_GRAY_CARPET, DyeColor.GRAY);
    public static final Item GLOWING_SPOTTED_BLACK_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_BLACK_CARPET, DyeColor.BLACK);
    public static final Item GLOWING_SPOTTED_BROWN_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_BROWN_CARPET, DyeColor.BROWN);
    public static final Item GLOWING_SPOTTED_RED_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_RED_CARPET, DyeColor.RED);
    public static final Item GLOWING_SPOTTED_ORANGE_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_ORANGE_CARPET, DyeColor.ORANGE);
    public static final Item GLOWING_SPOTTED_YELLOW_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_YELLOW_CARPET, DyeColor.YELLOW);
    public static final Item GLOWING_SPOTTED_LIME_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_LIME_CARPET, DyeColor.LIME);
    public static final Item GLOWING_SPOTTED_GREEN_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_GREEN_CARPET, DyeColor.GREEN);
    public static final Item GLOWING_SPOTTED_CYAN_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_CYAN_CARPET, DyeColor.CYAN);
    public static final Item GLOWING_SPOTTED_LIGHT_BLUE_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_LIGHT_BLUE_CARPET, DyeColor.LIGHT_BLUE);
    public static final Item GLOWING_SPOTTED_BLUE_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_BLUE_CARPET, DyeColor.BLUE);
    public static final Item GLOWING_SPOTTED_PURPLE_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_PURPLE_CARPET, DyeColor.PURPLE);
    public static final Item GLOWING_SPOTTED_MAGENTA_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_MAGENTA_CARPET, DyeColor.MAGENTA);
    public static final Item GLOWING_SPOTTED_PINK_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_PINK_CARPET, DyeColor.PINK);
    public static final Item GLOWING_SPOTTED_AMBER_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_AMBER_CARPET, ExtraDyes.AMBER);
    public static final Item GLOWING_SPOTTED_AQUA_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_AQUA_CARPET, ExtraDyes.AQUA);
    public static final Item GLOWING_SPOTTED_INDIGO_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_INDIGO_CARPET, ExtraDyes.INDIGO);
    public static final Item GLOWING_SPOTTED_MAROON_CARPET = registerCarpet(BlockRegistry.GLOWING_SPOTTED_MAROON_CARPET, ExtraDyes.MAROON);

    public static final Item GLOWING_WHITE_BED = registerBed(BlockRegistry.GLOWING_WHITE_BED);
    public static final Item GLOWING_LIGHT_GRAY_BED = registerBed(BlockRegistry.GLOWING_LIGHT_GRAY_BED);
    public static final Item GLOWING_GRAY_BED = registerBed(BlockRegistry.GLOWING_GRAY_BED);
    public static final Item GLOWING_BLACK_BED = registerBed(BlockRegistry.GLOWING_BLACK_BED);
    public static final Item GLOWING_BROWN_BED = registerBed(BlockRegistry.GLOWING_BROWN_BED);
    public static final Item GLOWING_RED_BED = registerBed(BlockRegistry.GLOWING_RED_BED);
    public static final Item GLOWING_ORANGE_BED = registerBed(BlockRegistry.GLOWING_ORANGE_BED);
    public static final Item GLOWING_YELLOW_BED = registerBed(BlockRegistry.GLOWING_YELLOW_BED);
    public static final Item GLOWING_LIME_BED = registerBed(BlockRegistry.GLOWING_LIME_BED);
    public static final Item GLOWING_GREEN_BED = registerBed(BlockRegistry.GLOWING_GREEN_BED);
    public static final Item GLOWING_CYAN_BED = registerBed(BlockRegistry.GLOWING_CYAN_BED);
    public static final Item GLOWING_LIGHT_BLUE_BED = registerBed(BlockRegistry.GLOWING_LIGHT_BLUE_BED);
    public static final Item GLOWING_BLUE_BED = registerBed(BlockRegistry.GLOWING_BLUE_BED);
    public static final Item GLOWING_PURPLE_BED = registerBed(BlockRegistry.GLOWING_PURPLE_BED);
    public static final Item GLOWING_MAGENTA_BED = registerBed(BlockRegistry.GLOWING_MAGENTA_BED);
    public static final Item GLOWING_PINK_BED = registerBed(BlockRegistry.GLOWING_PINK_BED);
    public static final Item GLOWING_AMBER_BED = register(BlockRegistry.GLOWING_AMBER_BED);
    public static final Item GLOWING_AQUA_BED = register(BlockRegistry.GLOWING_AQUA_BED);
    public static final Item GLOWING_INDIGO_BED = register(BlockRegistry.GLOWING_INDIGO_BED);
    public static final Item GLOWING_MAROON_BED = register(BlockRegistry.GLOWING_MAROON_BED);

    public static final Item GLOWING_WHITE_BANNER = registerBanner(BlockRegistry.GLOWING_WHITE_BANNER, BlockRegistry.GLOWING_WHITE_WALL_BANNER);
    public static final Item GLOWING_LIGHT_GRAY_BANNER = registerBanner(BlockRegistry.GLOWING_LIGHT_GRAY_BANNER, BlockRegistry.GLOWING_LIGHT_GRAY_WALL_BANNER);
    public static final Item GLOWING_GRAY_BANNER = registerBanner(BlockRegistry.GLOWING_GRAY_BANNER, BlockRegistry.GLOWING_GRAY_WALL_BANNER);
    public static final Item GLOWING_BLACK_BANNER = registerBanner(BlockRegistry.GLOWING_BLACK_BANNER, BlockRegistry.GLOWING_BLACK_WALL_BANNER);
    public static final Item GLOWING_BROWN_BANNER = registerBanner(BlockRegistry.GLOWING_BROWN_BANNER, BlockRegistry.GLOWING_BROWN_WALL_BANNER);
    public static final Item GLOWING_RED_BANNER = registerBanner(BlockRegistry.GLOWING_RED_BANNER, BlockRegistry.GLOWING_RED_WALL_BANNER);
    public static final Item GLOWING_ORANGE_BANNER = registerBanner(BlockRegistry.GLOWING_ORANGE_BANNER, BlockRegistry.GLOWING_ORANGE_WALL_BANNER);
    public static final Item GLOWING_YELLOW_BANNER = registerBanner(BlockRegistry.GLOWING_YELLOW_BANNER, BlockRegistry.GLOWING_YELLOW_WALL_BANNER);
    public static final Item GLOWING_LIME_BANNER = registerBanner(BlockRegistry.GLOWING_LIME_BANNER, BlockRegistry.GLOWING_LIME_WALL_BANNER);
    public static final Item GLOWING_GREEN_BANNER = registerBanner(BlockRegistry.GLOWING_GREEN_BANNER, BlockRegistry.GLOWING_GREEN_WALL_BANNER);
    public static final Item GLOWING_CYAN_BANNER = registerBanner(BlockRegistry.GLOWING_CYAN_BANNER, BlockRegistry.GLOWING_CYAN_WALL_BANNER);
    public static final Item GLOWING_LIGHT_BLUE_BANNER = registerBanner(BlockRegistry.GLOWING_LIGHT_BLUE_BANNER, BlockRegistry.GLOWING_LIGHT_BLUE_WALL_BANNER);
    public static final Item GLOWING_BLUE_BANNER = registerBanner(BlockRegistry.GLOWING_BLUE_BANNER, BlockRegistry.GLOWING_BLUE_WALL_BANNER);
    public static final Item GLOWING_PURPLE_BANNER = registerBanner(BlockRegistry.GLOWING_PURPLE_BANNER, BlockRegistry.GLOWING_PURPLE_WALL_BANNER);
    public static final Item GLOWING_MAGENTA_BANNER = registerBanner(BlockRegistry.GLOWING_MAGENTA_BANNER, BlockRegistry.GLOWING_MAGENTA_WALL_BANNER);
    public static final Item GLOWING_PINK_BANNER = registerBanner(BlockRegistry.GLOWING_PINK_BANNER, BlockRegistry.GLOWING_PINK_WALL_BANNER);
    public static final Item GLOWING_AMBER_BANNER = registerBanner(BlockRegistry.GLOWING_AMBER_BANNER, BlockRegistry.GLOWING_AMBER_WALL_BANNER);
    public static final Item GLOWING_AQUA_BANNER = registerBanner(BlockRegistry.GLOWING_AQUA_BANNER, BlockRegistry.GLOWING_AQUA_WALL_BANNER);
    public static final Item GLOWING_INDIGO_BANNER = registerBanner(BlockRegistry.GLOWING_INDIGO_BANNER, BlockRegistry.GLOWING_INDIGO_WALL_BANNER);
    public static final Item GLOWING_MAROON_BANNER = registerBanner(BlockRegistry.GLOWING_MAROON_BANNER, BlockRegistry.GLOWING_MAROON_WALL_BANNER);

    public static final Item AMBER_BANNER = registerBanner(BlockRegistry.AMBER_BANNER, BlockRegistry.AMBER_WALL_BANNER);
    public static final Item AQUA_BANNER = registerBanner(BlockRegistry.AQUA_BANNER, BlockRegistry.AQUA_WALL_BANNER);
    public static final Item INDIGO_BANNER = registerBanner(BlockRegistry.INDIGO_BANNER, BlockRegistry.INDIGO_WALL_BANNER);
    public static final Item MAROON_BANNER = registerBanner(BlockRegistry.MAROON_BANNER, BlockRegistry.MAROON_WALL_BANNER);

    public static Item register(String id, Item.Properties settings) {
        return register(keyOf(id), Item::new, settings);
    }

    public static Item register(String id, Function<Item.Properties, Item> factory, Item.Properties settings) {
        return register(keyOf(id), factory, settings);
    }
    private static ResourceKey<Item> keyOf(String id) {
        return ResourceKey.create(Registries.ITEM, NekomasFixed.id(id));
    }
    public static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> factory, Item.Properties settings) {
        Item item = factory.apply(settings.setId(key));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static Item register(Block block) {
        return register(block, BlockItem::new, new Item.Properties());
    }
    public static Item register(String id) {
        return register(keyOf(id), Item::new, new Item.Properties());
    }
    public static Item register(Block block, Item.Properties settings) {
        return register(block, BlockItem::new, settings);
    }
    public static Item register(Block block, BiFunction<Block, Item.Properties, Item> factory) {
        return register(block, factory, new Item.Properties());
    }
    public static DyeItem registerDye(String id, DyeColor color) {
        return (DyeItem) register(keyOf(id), ModDyeItems::new,new Item.Properties().component(DataComponents.DYE, color));
    }


    public static void registerItems() {
        NekomasFixed.LOGGER.info("Registering items...");

        try {
            Class.forName(ItemRegistry.class.getName());
            NekomasFixed.LOGGER.info("Items registered successfully");
        } catch (ClassNotFoundException e) {
            NekomasFixed.LOGGER.error("Failed to register items", e);
        }
    }
    public static Item register(Block block, BiFunction<Block, Item.Properties, Item> factory, Item.Properties settings) {
        return register(
                keyOf(block.builtInRegistryHolder().key()),
                itemSettings -> factory.apply(block, itemSettings),
                settings.useBlockDescriptionPrefix()
        );
    }
    private static ResourceKey<Item> keyOf(ResourceKey<Block> blockKey) {
        return ResourceKey.create(Registries.ITEM, blockKey.identifier());
    }
    private static Item registerSpawnEgg(EntityType<?> type) {
        return register(
                ResourceKey.create(Registries.ITEM, EntityType.getKey(type).withSuffix("_spawn_egg")), SpawnEggItem::new, new Item.Properties().spawnEgg(type)
        );
    }
    private static Item registerCarpet(Block carpet, DyeColor color) {
        return register(carpet, (block, settings) -> new BlockItem(block, settings.component(DataComponents.EQUIPPABLE, Equippable.llamaSwag(color))));
    }
    private static Item registerBed(Block block) {
        return register(block, BedItem::new, (new Item.Properties()).stacksTo(1));
    }
    private static Item registerBanner(Block banner, Block wallBanner) {
        return register(banner,
                (block, settings) -> new BannerItem(block, wallBanner, settings),
                (new Item.Properties()).stacksTo(16)
                        .component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY));

    }
}
