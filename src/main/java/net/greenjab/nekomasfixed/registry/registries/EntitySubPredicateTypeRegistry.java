package net.greenjab.nekomasfixed.registry.registries;

import com.mojang.serialization.MapCodec;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.loot.SheepPredicate;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class EntitySubPredicateTypeRegistry {
    public static final MapCodec<SheepPredicate> SHEEP = Registry.register(
            BuiltInRegistries.ENTITY_SUB_PREDICATE_TYPE,
            NekomasFixed.id("sheep"),
            SheepPredicate.CODEC);

    public static void register() {

    }
}
