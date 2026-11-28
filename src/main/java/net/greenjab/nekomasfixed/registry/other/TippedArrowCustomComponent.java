package net.greenjab.nekomasfixed.registry.other;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.TooltipProvider;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.function.Consumer;

public record TippedArrowCustomComponent(List<PotionContents> potionContents) implements TooltipProvider {
    public static final Codec<TippedArrowCustomComponent> CODEC = PotionContents.CODEC.listOf()
            .xmap(TippedArrowCustomComponent::new, TippedArrowCustomComponent::potionContents);
    public static final StreamCodec<RegistryFriendlyByteBuf, TippedArrowCustomComponent> PACKET_CODEC = PotionContents.STREAM_CODEC
            .apply(ByteBufCodecs.list())
            .map(TippedArrowCustomComponent::new, TippedArrowCustomComponent::potionContents);

    @Override
    public void addToTooltip(Item.@NonNull TooltipContext context, @NonNull Consumer<Component> textConsumer, @NonNull TooltipFlag flag) {
        for (PotionContents potion : potionContents) {
            String name = Potion.getName(potion.potion(), "").replace('_', ' ');
            textConsumer.accept(Component.literal(Character.toUpperCase(name.charAt(0)) + name.substring(1)).withColor(potion.getColor()));
        }
    }

    public int getColor() {
        int r = 0, g = 0, b = 0;
        for (PotionContents potion : potionContents) {
            int color = potion.getColor();
            r += FastColor.ARGB32.red(color);
            g += FastColor.ARGB32.green(color);
            b += FastColor.ARGB32.blue(color);
        }
        int n = Math.max(potionContents.size(), 1);
        return FastColor.ARGB32.color(255, r / n, g / n, b / n);
    }
}
