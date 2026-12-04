package net.greenjab.nekomasfixed.render.other;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverContents;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import java.util.List;

@Environment(EnvType.CLIENT)
public class QuiverTooltipComponent implements ClientTooltipComponent {

    private static final ResourceLocation BACKGROUND_SPRITE =
            ResourceLocation.withDefaultNamespace("container/bundle/background");
    private static final ResourceLocation SLOT_SPRITE =
            ResourceLocation.withDefaultNamespace("container/bundle/slot");
    private static final int COLUMNS = 4;
    private static final int MAX_SLOTS = 12;
    private final List<ItemStack> items;

    public QuiverTooltipComponent(QuiverContents contents) {
        this.items = contents.items();
    }

    @Override
    public int getHeight() {
        return this.backgroundHeight() + 4;
    }

    @Override
    public int getWidth(@NotNull Font font) {
        return this.backgroundWidth();
    }

    @Override
    public void renderImage(@NotNull Font font, int x, int y, @NotNull GuiGraphics guiGraphics) {
        guiGraphics.blitSprite(BACKGROUND_SPRITE, x, y, this.backgroundWidth(), this.backgroundHeight());
        int shown = this.items.size() > MAX_SLOTS ? MAX_SLOTS - 1 : this.items.size();
        for (int i = 0; i < this.slots(); i++) {
            int slotX = x + i % COLUMNS * 18 + 1;
            int slotY = y + i / COLUMNS * 20 + 1;
            guiGraphics.blitSprite(SLOT_SPRITE, slotX, slotY, 18, 20);
            if (i < shown) {
                guiGraphics.renderItem(this.items.get(i), slotX + 1, slotY + 1, i);
                guiGraphics.renderItemDecorations(font, this.items.get(i), slotX + 1, slotY + 1);
            } else {
                int hidden = this.items.stream().skip(shown).mapToInt(ItemStack::getCount).sum();
                guiGraphics.drawCenteredString(font, "+" + hidden, slotX + 9, slotY + 6, 0xFFFFFF);
            }
        }
    }

    private int slots() {
        return Math.min(this.items.size(), MAX_SLOTS);
    }

    private int backgroundWidth() {
        return Math.min(this.slots(), COLUMNS) * 18 + 2;
    }

    private int backgroundHeight() {
        return Mth.positiveCeilDiv(this.slots(), COLUMNS) * 20 + 2;
    }
}
