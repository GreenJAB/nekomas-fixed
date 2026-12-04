package net.greenjab.nekomasfixed.registry.item.quiver;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public record QuiverContents(List<ItemStack> items) {
    public static final int MAX_ARROWS = 9 * 64;
    public static final QuiverContents EMPTY = new QuiverContents(List.of());
    public static final Codec<QuiverContents> CODEC = ItemStack.CODEC.listOf().xmap(QuiverContents::new, QuiverContents::items);
    public static final StreamCodec<RegistryFriendlyByteBuf, QuiverContents> PACKET_CODEC =
            ItemStack.LIST_STREAM_CODEC.map(QuiverContents::new, QuiverContents::items);

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int count() {
        return items.stream().mapToInt(ItemStack::getCount).sum();
    }

    public Stream<ItemStack> itemsCopy() {
        return items.stream().map(ItemStack::copy);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj instanceof QuiverContents other && ItemStack.listMatches(items, other.items);
    }

    @Override
    public int hashCode() {
        return ItemStack.hashStackList(items);
    }

    public static class Mutable {
        private final List<ItemStack> items;

        public Mutable(QuiverContents contents) {
            this.items = new ArrayList<>(contents.itemsCopy().toList());
        }

        private int space() {
            return MAX_ARROWS - items.stream().mapToInt(ItemStack::getCount).sum();
        }

        public int tryInsert(ItemStack stack) {
            if (!(stack.getItem() instanceof ArrowItem)) return 0;

            int inserted = Math.min(stack.getCount(), space());
            int left = inserted;
            for (ItemStack item : items) {
                if (ItemStack.isSameItemSameComponents(item, stack)) {
                    int moved = Math.min(left, item.getMaxStackSize() - item.getCount());
                    item.grow(moved);
                    stack.shrink(moved);
                    left -= moved;
                    if (left == 0) return inserted;
                }
            }
            if (left > 0) {
                items.addFirst(stack.split(left));
            }
            return inserted;
        }

        public int tryTransfer(Slot slot, Player player) {
            ItemStack stack = slot.getItem();
            if (!(stack.getItem() instanceof ArrowItem)) return 0;
            return tryInsert(slot.safeTake(stack.getCount(), space(), player));
        }

        public ItemStack removeOne() {
            return items.isEmpty() ? ItemStack.EMPTY : items.removeFirst();
        }

        public boolean shrink(ItemStack arrow, int count) {
            for (ItemStack item : items) {
                if (ItemStack.isSameItemSameComponents(item, arrow)) {
                    item.shrink(count);
                    items.removeIf(ItemStack::isEmpty);
                    return true;
                }
            }
            return false;
        }

        public QuiverContents toImmutable() {
            return new QuiverContents(List.copyOf(items));
        }
    }
}
