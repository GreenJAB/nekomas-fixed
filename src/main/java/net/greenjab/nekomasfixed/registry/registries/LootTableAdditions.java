package net.greenjab.nekomasfixed.registry.registries;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.greenjab.nekomasfixed.registry.loot.SheepPredicate;
import net.greenjab.nekomasfixed.util.EctolumBlockDyeMap;
import net.minecraft.advancements.criterion.*;
import net.minecraft.core.Holder;
import net.minecraft.core.component.predicates.EnchantmentsPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.AbstractBannerBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static net.minecraft.core.component.predicates.DataComponentPredicates.ENCHANTMENTS;

public class LootTableAdditions {
    private static final Set<ResourceKey<LootTable>> BANNERS_LOOT_TABLE_IDS = BuiltInRegistries.BLOCK.stream()
            .filter((block -> block instanceof AbstractBannerBlock))
            .map(BlockBehaviour::getLootTable)
            .filter(Optional::isPresent)
            .map(Optional::get)
            .collect(Collectors.toSet());

    public static void registerLootTableAdds() {
        System.out.println("register LootTableAdds");
        
        ResourceKey<LootTable> potLoot = Blocks.DECORATED_POT.getLootTable().orElse(null);
        BiMap<ResourceKey<LootTable>, DyeColor> sheepDyeColorFromDrops =
                HashBiMap.create(BuiltInLootTables.SHEEP_BY_DYE).inverse();
        BiMap<ResourceKey<LootTable>, DyeColor> sheepDyeColorFromShearing =
                HashBiMap.create(BuiltInLootTables.SHEAR_SHEEP_BY_DYE).inverse();

        LootTableEvents.MODIFY.register((key, tableBuilder, _, holder) -> {
            var enchantmentRegistry = holder.lookup(Registries.ENCHANTMENT);
            if (enchantmentRegistry.isEmpty()) return;
            var optionalEnchantment = enchantmentRegistry.get().get(Enchantments.SILK_TOUCH);
            if (optionalEnchantment.isEmpty()) return;
            Holder<Enchantment> silkTouch = optionalEnchantment.get();
            
            if (key == BuiltInLootTables.CHARGED_CREEPER) {
                LootItemCondition.Builder predicate = LootItemEntityPropertyCondition.hasProperties(
                        LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().entityType(EntityTypePredicate.of(holder.lookupOrThrow(Registries.ENTITY_TYPE), EntityType.ENDERMAN)));
                LootPool.Builder poolBuilder = LootPool.lootPool().add(NestedLootTable.lootTableReference(LootTableRegistry.SUPER_CHARGED_CREEPER_ENDERMAN_LOOT_TABLE).when(predicate));
                tableBuilder.pool(poolBuilder.build());
            } else if (key == BuiltInLootTables.SHIPWRECK_TREASURE) {
                tableBuilder.pool(LootPool.lootPool().add(LootItem.lootTableItem(ItemRegistry.BOAT_UPGRADE_TEMPLATE)).add(LootItem.lootTableItem(Items.AIR)).build());
            } else if (key == BuiltInLootTables.STRONGHOLD_LIBRARY) {
                tableBuilder.pool(LootPool.lootPool().add(LootItem.lootTableItem(Items.BOOK).apply(EnchantRandomlyFunction.randomApplicableEnchantment(holder).withEnchantment(holder.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(EnchantmentRegistry.LEECHING)))).add(LootItem.lootTableItem(Items.AIR)).build());
            } else
            if (key == potLoot) {
                // Decorated pots should keep sherd glow overrides
                LootItemFunction function = CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY)
                        .include(ComponentRegistry.SHERD_GLOW_OVERRIDES)
                        .when(toolEnchantedWith(silkTouch))
                        .build();
                tableBuilder.apply(function);

            } else if (BANNERS_LOOT_TABLE_IDS.contains(key)) {
                // Banners should keep sherd their effects
                LootItemFunction function = CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY)
                        .include(ComponentRegistry.BANNER_EFFECTS)
                        .when(toolEnchantedWith(silkTouch))
                        .build();
                tableBuilder.apply(function);

            }
        });
    }

    private static LootItemCondition.Builder toolEnchantedWith(Holder<Enchantment> enchantment) {
        return MatchTool.toolMatches(
                ItemPredicate.Builder.item()
                        .withComponents(DataComponentMatchers.Builder.components()
                                .partial(ENCHANTMENTS, EnchantmentsPredicate.Enchantments.enchantments(
                                        List.of(new EnchantmentPredicate(
                                                enchantment,
                                                MinMaxBounds.Ints.atLeast(1)
                                        ))
                                ))
                                .build()
                        )
        );
    }
}
