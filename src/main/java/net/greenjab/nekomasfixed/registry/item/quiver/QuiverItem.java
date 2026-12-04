package net.greenjab.nekomasfixed.registry.item.quiver;

import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class QuiverItem extends Item {
    private static final int FULL_BAR_COLOR = Mth.color(1.0F, 0.33F, 0.33F);
    private static final int BAR_COLOR = Mth.color(0.44F, 0.53F, 1.0F);

    public QuiverItem(Properties properties) {
        super(properties);
    }

    public static QuiverContents getContents(ItemStack stack) {
        return stack.getOrDefault(ComponentRegistry.QUIVER_CONTENTS, QuiverContents.EMPTY);
    }

    private static void setContents(ItemStack stack, QuiverContents.Mutable contents) {
        stack.set(ComponentRegistry.QUIVER_CONTENTS, contents.toImmutable());
    }

    public static ItemStack findArrow(Player player, Predicate<ItemStack> predicate) {
        Inventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            for (ItemStack arrow : getContents(inventory.getItem(i)).items()) {
                if (predicate.test(arrow)) {
                    return arrow.copy();
                }
            }
        }
        return ItemStack.EMPTY;
    }

    public static void useArrows(Player player, ItemStack arrow, int count) {
        Inventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            QuiverContents.Mutable contents = new QuiverContents.Mutable(getContents(stack));
            if (contents.shrink(arrow, count)) {
                setContents(stack, contents);
                return;
            }
        }
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction action, Player player) {
        if (action != ClickAction.SECONDARY) return false;

        QuiverContents.Mutable contents = new QuiverContents.Mutable(getContents(stack));
        if (slot.hasItem()) {
            if (contents.tryTransfer(slot, player) > 0) {
                playSound(player, SoundEvents.BUNDLE_INSERT);
            }
        } else {
            ItemStack removed = contents.removeOne();
            if (!removed.isEmpty()) {
                playSound(player, SoundEvents.BUNDLE_REMOVE_ONE);
                contents.tryInsert(slot.safeInsert(removed));
            }
        }
        setContents(stack, contents);
        return true;
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack stack, ItemStack other, Slot slot, ClickAction action, Player player, SlotAccess access) {
        if (action != ClickAction.SECONDARY || !slot.allowModification(player)) return false;

        QuiverContents.Mutable contents = new QuiverContents.Mutable(getContents(stack));
        if (other.isEmpty()) {
            ItemStack removed = contents.removeOne();
            if (!removed.isEmpty()) {
                playSound(player, SoundEvents.BUNDLE_REMOVE_ONE);
                access.set(removed);
            }
        } else if (contents.tryInsert(other) > 0) {
            playSound(player, SoundEvents.BUNDLE_INSERT);
        }
        setContents(stack, contents);
        return true;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (getContents(stack).isEmpty()) return InteractionResultHolder.fail(stack);
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingTicks) {
        if (level.isClientSide() || !(entity instanceof Player player)) return;

        int duration = getUseDuration(stack, entity);
        if (remainingTicks == duration || remainingTicks < duration - 10 && remainingTicks % 2 == 0) {
            QuiverContents.Mutable contents = new QuiverContents.Mutable(getContents(stack));
            ItemStack removed = contents.removeOne();
            if (removed.isEmpty()) return;
            setContents(stack, contents);
            player.drop(removed, true);
            level.playSound(null, player.blockPosition(), SoundEvents.BUNDLE_DROP_CONTENTS, SoundSource.PLAYERS,
                    0.8F, 0.8F + level.getRandom().nextFloat() * 0.4F);
            player.awardStat(Stats.ITEM_USED.get(this));
        }
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 200;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return !getContents(stack).isEmpty();
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.min(1 + getContents(stack).count() * 12 / QuiverContents.MAX_ARROWS, 13);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return getContents(stack).count() >= QuiverContents.MAX_ARROWS ? FULL_BAR_COLOR : BAR_COLOR;
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        QuiverContents contents = getContents(stack);
        return contents.isEmpty() || stack.has(DataComponents.HIDE_TOOLTIP) || stack.has(DataComponents.HIDE_ADDITIONAL_TOOLTIP)
                ? Optional.empty()
                : Optional.of(new QuiverTooltip(contents));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.minecraft.bundle.fullness", getContents(stack).count(), QuiverContents.MAX_ARROWS)
                .withStyle(ChatFormatting.GRAY));
    }

    @Override
    public void onDestroyed(ItemEntity entity) {
        QuiverContents contents = getContents(entity.getItem());
        entity.getItem().set(ComponentRegistry.QUIVER_CONTENTS, QuiverContents.EMPTY);
        ItemUtils.onContainerDestroyed(entity, contents.itemsCopy().toList());
    }

    private static void playSound(Player player, SoundEvent sound) {
        player.playSound(sound, 0.8F, 0.8F + player.level().getRandom().nextFloat() * 0.4F);
    }
}
