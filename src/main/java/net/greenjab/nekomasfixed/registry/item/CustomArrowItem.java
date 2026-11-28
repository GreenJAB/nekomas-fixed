package net.greenjab.nekomasfixed.registry.item;

import net.greenjab.nekomasfixed.registry.other.TippedArrowCustomComponent;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class CustomArrowItem extends ArrowItem {
    public CustomArrowItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        TippedArrowCustomComponent component = stack.get(ComponentRegistry.TIPPED_POTION_CONTENTS);
        if (component != null) {
            component.addToTooltip(context, tooltip::add, flag);
        }
    }
}
