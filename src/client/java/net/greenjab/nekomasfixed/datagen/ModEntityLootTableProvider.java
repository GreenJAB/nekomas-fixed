package net.greenjab.nekomasfixed.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.registry.registries.LootTableRegistry;
import net.greenjab.nekomasfixed.util.AllDyes;
import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.greenjab.nekomasfixed.util.ModColors;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModEntityLootTableProvider extends SimpleFabricLootTableProvider {
    private final CompletableFuture<HolderLookup.Provider> registryLookup;

    public ModEntityLootTableProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup, LootContextParamSets.ENTITY);
        this.registryLookup = registryLookup;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> exporter) {
        BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output = (key, table) -> exporter.accept(key, table.setRandomSequence(key.location()));
        output.accept(EntityTypeRegistry.WILDFIRE.getDefaultLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .when(LootItemKilledByPlayerCondition.killedByPlayer())
                        .add(LootItem.lootTableItem(ItemRegistry.NETHER_HEART))
                        .add(LootItem.lootTableItem(ItemRegistry.JEWEL_ARMOR_TRIM_SMITHING_TEMPLATE))));
        output.accept(EntityTypeRegistry.DERELICT.getDefaultLootTable(), commonDrop(Items.ROTTEN_FLESH));
        output.accept(EntityTypeRegistry.RIME.getDefaultLootTable(), commonDrop(Items.ROTTEN_FLESH));
        output.accept(EntityTypeRegistry.DRENCHED.getDefaultLootTable(), commonDrop(Items.BONE));
        ModColors.VALUES.forEach(color -> output.accept(LootTableRegistry.sheep(color.getDye()),
                EntityLootSubProvider.createSheepTable(BlockDyeMap.WOOL.get(AllDyes.valueOf(color.getDye().name())))));
    }

    private LootTable.Builder commonDrop(Item item) {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(0, 2)))
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(registryLookup.join(), UniformGenerator.between(0, 1)))));
    }
}
