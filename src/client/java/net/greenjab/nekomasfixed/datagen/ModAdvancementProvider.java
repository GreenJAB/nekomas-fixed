package net.greenjab.nekomasfixed.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.greenjab.nekomasfixed.util.EchoingLayer;
import net.greenjab.nekomasfixed.util.ModTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.ItemUsedOnLocationTrigger;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.PlayerInteractTrigger;
import net.minecraft.advancements.critereon.RecipeCraftedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.item.armortrim.TrimPatterns;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.PotDecorations;
import net.minecraft.world.level.storage.loot.IntRange;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.TimeCheck;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

// parent(ResourceLocation) is deprecated, but the datagen lookup has no advancement registry to resolve vanilla parents from.
@SuppressWarnings("removal")
public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer) {
        allFroglights(consumer);
        ancientDyes(consumer);
        adventure(registries, consumer);
        sheepGlow(consumer);
    }

    private static Advancement.Builder task(String parent, ItemStack icon, String key) {
        return Advancement.Builder.advancement()
                .parent(ResourceLocation.parse(parent))
                .display(icon,
                        Component.translatable("advancements.nekomasfixed." + key + ".title"),
                        Component.translatable("advancements.nekomasfixed." + key + ".description"),
                        null, AdvancementType.TASK, true, true, false)
                .sendsTelemetryEvent();
    }

    private void allFroglights(Consumer<AdvancementHolder> consumer) {
        ItemLike[] frogs = BlockDyeMap.FROGLIGHT.values().stream().map(Block::asItem).toArray(ItemLike[]::new);
        Advancement.Builder.advancement()
                .parent(ResourceLocation.withDefaultNamespace("husbandry/froglights"))
                .display(Items.PEARLESCENT_FROGLIGHT,
                        Component.translatable("advancements.husbandry.all_froglights.title"),
                        Component.translatable("advancements.husbandry.all_froglights.description"),
                        null, AdvancementType.CHALLENGE, true, true, false)
                .addCriterion("all_froglights", InventoryChangeTrigger.TriggerInstance.hasItems(frogs))
                .requirements(AdvancementRequirements.allOf(List.of("all_froglights")))
                .sendsTelemetryEvent()
                .save(consumer, NekomasFixed.id("husbandry/all_froglights").toString());
    }

    private void ancientDyes(Consumer<AdvancementHolder> consumer) {
        Advancement.Builder.advancement()
                .parent(ResourceLocation.withDefaultNamespace("husbandry/plant_any_sniffer_seed"))
                .display(new ItemStack(ItemRegistry.MAROON_DYE),
                        Component.translatable("advancements.husbandry.ancient_dyes.title"),
                        Component.translatable("advancements.husbandry.ancient_dyes.description"),
                        null, AdvancementType.TASK, true, true, false)
                .addCriterion("ancient_dyes", InventoryChangeTrigger.TriggerInstance.hasItems(
                        ItemRegistry.AMBER_DYE, ItemRegistry.AQUA_DYE, ItemRegistry.MAROON_DYE, ItemRegistry.INDIGO_DYE))
                .requirements(AdvancementRequirements.allOf(List.of("ancient_dyes")))
                .sendsTelemetryEvent()
                .save(consumer, NekomasFixed.id("husbandry/ancient_dyes").toString());
    }

    private static ItemStack trimmedChestplate(HolderLookup.Provider registries, ResourceKey<TrimMaterial> material, List<EchoingLayer> layers) {
        ItemStack stack = new ItemStack(Items.NETHERITE_CHESTPLATE);
        stack.set(DataComponents.TRIM, new ArmorTrim(
                registries.lookupOrThrow(Registries.TRIM_MATERIAL).getOrThrow(material),
                registries.lookupOrThrow(Registries.TRIM_PATTERN).getOrThrow(TrimPatterns.DUNE)));
        stack.set(ComponentRegistry.ECHOING_LAYERS, layers);
        return stack;
    }

    private void adventure(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer) {
        ItemStack pot = new ItemStack(Items.DECORATED_POT);
        pot.set(DataComponents.POT_DECORATIONS, new PotDecorations(Items.BRICK, Items.HEART_POTTERY_SHERD, Items.BRICK, Items.EXPLORER_POTTERY_SHERD));
        pot.set(ComponentRegistry.SHERD_GLOW_OVERRIDES, List.of(true, true, true, true));
        task("adventure/craft_decorated_pot_using_only_sherds", pot, "adventure.make_decorated_pot_glow")
                .addCriterion("make_decorated_pot_glow", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                        LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(Blocks.DECORATED_POT)),
                        ItemPredicate.Builder.item().of(Items.GLOW_INK_SAC)))
                .save(consumer, NekomasFixed.id("adventure/make_decorated_pot_glow").toString());

        AdvancementHolder trimGlow = task("adventure/trim_with_any_armor_pattern",
                trimmedChestplate(registries, TrimMaterials.DIAMOND, List.of(new EchoingLayer(Optional.of(true), Optional.empty(), Optional.empty()))),
                "adventure.make_trim_glow")
                .addCriterion("make_trim_glow", RecipeCraftedTrigger.TriggerInstance.craftedItem(NekomasFixed.id("glowing_smithing")))
                .save(consumer, NekomasFixed.id("adventure/make_trim_glow").toString());

        task(trimGlow.id().toString(),
                trimmedChestplate(registries, TrimMaterials.GOLD, List.of(
                        new EchoingLayer(Optional.empty(), Optional.empty(), Optional.empty()),
                        new EchoingLayer(Optional.empty(), Optional.of(true), Optional.empty()))),
                "adventure.make_echoing_trim")
                .addCriterion("make_it_fade", RecipeCraftedTrigger.TriggerInstance.craftedItem(NekomasFixed.id("echoing_fade_smithing")))
                .addCriterion("make_it_twinkle", RecipeCraftedTrigger.TriggerInstance.craftedItem(NekomasFixed.id("echoing_twinkle_smithing")))
                .requirements(AdvancementRequirements.Strategy.OR)
                .save(consumer, NekomasFixed.id("adventure/make_echoing_trim").toString());

        task("adventure/root", new ItemStack(Items.PHANTOM_MEMBRANE), "adventure.make_wall_decoration_dissappear")
                .addCriterion("disappear_wall_sign", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                        LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(BlockTags.WALL_SIGNS)),
                        ItemPredicate.Builder.item().of(Items.PHANTOM_MEMBRANE)))
                .addCriterion("disappear_wall_banner", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                        LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(ModTags.WALL_BANNERS)),
                        ItemPredicate.Builder.item().of(Items.PHANTOM_MEMBRANE)))
                .requirements(AdvancementRequirements.Strategy.OR)
                .save(consumer, NekomasFixed.id("adventure/make_wall_decoration_dissappear").toString());
    }

    private void sheepGlow(Consumer<AdvancementHolder> consumer) {
        task("husbandry/make_a_sign_glow", new ItemStack(Items.WHITE_WOOL), "husbandry.make_sheep_glow_at_night")
                .addCriterion("make_sheep_glow_at_night", PlayerInteractTrigger.TriggerInstance.itemUsedOnEntity(
                        ItemPredicate.Builder.item().of(Items.GLOW_INK_SAC),
                        Optional.of(ContextAwarePredicate.create(
                                TimeCheck.time(IntRange.range(13670, 22330)).setPeriod(24000).build(),
                                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                                        EntityPredicate.Builder.entity().of(EntityType.SHEEP)).build()))))
                .save(consumer, NekomasFixed.id("husbandry/make_sheep_glow_at_night").toString());
    }
}
