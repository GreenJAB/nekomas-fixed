package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.pot.EngravingMaterial;
import net.greenjab.nekomasfixed.registry.other.pot.PotRegistry;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.entity.PotDecorations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;
import java.util.function.Consumer;

@Mixin(PotDecorations.class)
public class PotDecorationsMixin {

    @Inject(method = "addToTooltip", at = @At("HEAD"), cancellable = true)
    private void addToCustomTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components, CallbackInfo ci) {
        PotDecorations decorations = (PotDecorations) (Object) this;
        PotEngravingDecoration engravingDecorations = components.get(ComponentRegistry.POT_ENGRAVED_DECORATIONS) == null ? PotEngravingDecoration.EMPTY :
                components.get(ComponentRegistry.POT_ENGRAVED_DECORATIONS);

        if (!decorations.equals(PotDecorations.EMPTY)) {
            consumer.accept(CommonComponents.EMPTY);
            addCustomSideDetailsToTooltip(consumer, decorations.front(), engravingDecorations.getFront(), SpriteFacing.BACK);
            addCustomSideDetailsToTooltip(consumer, decorations.left(), engravingDecorations.getLeft(), SpriteFacing.LEFT);
            addCustomSideDetailsToTooltip(consumer, decorations.right(), engravingDecorations.getRight(), SpriteFacing.RIGHT);
            addCustomSideDetailsToTooltip(consumer, decorations.back(), engravingDecorations.getBack(), SpriteFacing.FRONT);
        }
        ci.cancel();
    }

    @Unique
    private static void addCustomSideDetailsToTooltip(final Consumer<Component> consumer, final Optional<ItemStackTemplate> side, Item item, SpriteFacing facing) {
        EngravingMaterial engraving = PotRegistry.engraving(item);
        Integer formatting = engraving != null ? engraving.chatColor() : null;
        Component hoverName = side.map(template -> template.create().getHoverName())
                .orElseGet(() -> new ItemStack(Items.BRICK).getHoverName());

        consumer.accept(Component.translatable("terracotta_decorated_pot." + facing.toString())
                .append(hoverName.plainCopy()
                        .withColor(formatting != null ? formatting : TextColor.GRAY.getValue())
                        .withStyle(formatting != null ? ChatFormatting.BOLD : ChatFormatting.GRAY)));
    }
}