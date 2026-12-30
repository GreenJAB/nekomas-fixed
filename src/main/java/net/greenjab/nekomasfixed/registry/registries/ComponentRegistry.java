package net.greenjab.nekomasfixed.registry.registries;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.greenjab.nekomasfixed.registry.other.*;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;

import java.util.List;
import java.util.function.UnaryOperator;

public class ComponentRegistry {
    public static void registerComponents() {
        System.out.println("register Component");
        ItemComponentTooltipProviderRegistry.addAfter(DataComponents.BANNER_PATTERNS, BANNER_EFFECTS);
        ItemComponentTooltipProviderRegistry.addAfter(DataComponents.TRIM, ECHOING_EFFECTS);
    }

    public static final DataComponentType<AnimalComponent> ANIMAL = registerComponent(
            "animal", builder -> builder.persistent(AnimalComponent.CODEC).networkSynchronized(AnimalComponent.PACKET_CODEC).cacheEncoding());
    public static final DataComponentType<TermitesComponent> TERMITES = registerComponent(
            "termites", builder -> builder.persistent(TermitesComponent.CODEC).networkSynchronized(TermitesComponent.PACKET_CODEC).cacheEncoding());

    public static final DataComponentType<Integer> CLAM_STATE = registerComponent(
            "clam_state", builder -> builder.persistent(ExtraCodecs.intRange(0, 3)).networkSynchronized(ByteBufCodecs.INT));
    public static final DataComponentType<StoredTimeComponent> STORED_TIME = registerComponent("stored_time", builder -> builder.persistent(StoredTimeComponent.CODEC).networkSynchronized(StoredTimeComponent.PACKET_CODEC).cacheEncoding());

    public static final DataComponentType<ComboComponent> COMBO_MULTIPLIER = registerComponent(
            "combo_multiplier", builder -> builder.persistent(ComboComponent.CODEC).networkSynchronized(ComboComponent.PACKET_CODEC).cacheEncoding());

    public static final DataComponentType<List<Boolean>> SHERD_GLOW_OVERRIDES = registerComponent(
            "sherd_glow_overrides", builder -> builder
                    .persistent(Codec.list(Codec.BOOL))
                    .networkSynchronized(StreamCodec.ofMember(
                            (value, buf) -> value.forEach(buf::writeBoolean),
                            buf -> List.of(buf.readBoolean(), buf.readBoolean(), buf.readBoolean(), buf.readBoolean())
                    ))
                    .cacheEncoding());
    public static final DataComponentType<BannerEffects> BANNER_EFFECTS = registerComponent(
            "banner_effects", builder -> builder
                    .persistent(BannerEffects.CODEC)
                    .networkSynchronized(BannerEffects.PACKET_CODEC)
                    .cacheEncoding());
    public static final DataComponentType<EchoingEffects> ECHOING_EFFECTS = registerComponent(
            "echoing_layers", builder -> builder
                    .persistent(EchoingEffects.CODEC)
                    .networkSynchronized(EchoingEffects.STREAM_CODEC)
                    .cacheEncoding());
    public static final List<Boolean> DEFAULT_SHERD_GLOW_OVERRIDES = List.of(false, false, false, false);


    private static <T> DataComponentType<T> registerComponent(String id, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, builderOperator.apply(DataComponentType.builder()).build());}
}
