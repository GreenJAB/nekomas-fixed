package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.target_access.DecoratedPotAccess;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.entity.PotDecorations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

@Mixin(PotDecorations.class)
public abstract class PotDecorationsMixin {
    @Shadow
    public abstract Optional<Item> front();
    @Shadow
    public abstract Optional<Item> left();
    @Shadow
    public abstract Optional<Item> right();
    @Shadow
    public abstract Optional<Item> back();

    @Inject(method = "addToTooltip", at = @At("HEAD"), cancellable = true)
    private void appendTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components, CallbackInfo ci) {
        if (!PotDecorations.EMPTY.equals(this)) {
            List<Boolean> overrides = components.getOrDefault(ComponentRegistry.SHERD_GLOW_OVERRIDES, ComponentRegistry.DEFAULT_SHERD_GLOW_OVERRIDES);
            consumer.accept(CommonComponents.EMPTY);
            nekomasfixed$appendSherdTooltip(consumer, front(), overrides.get(DecoratedPotAccess.FRONT));
            nekomasfixed$appendSherdTooltip(consumer, left(), overrides.get(DecoratedPotAccess.LEFT));
            nekomasfixed$appendSherdTooltip(consumer, right(), overrides.get(DecoratedPotAccess.RIGHT));
            nekomasfixed$appendSherdTooltip(consumer, back(), overrides.get(DecoratedPotAccess.BACK));
        }
        ci.cancel();
    }

    @Unique
    private static void nekomasfixed$appendSherdTooltip(Consumer<Component> textConsumer, Optional<Item> sherdItem, boolean glowing) {
        textConsumer.accept((new ItemStack(sherdItem.orElse(Items.BRICK), 1)).getHoverName().plainCopy().withStyle(glowing ? ChatFormatting.WHITE : ChatFormatting.GRAY));
    }
}
