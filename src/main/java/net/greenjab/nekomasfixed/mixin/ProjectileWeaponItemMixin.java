package net.greenjab.nekomasfixed.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.greenjab.nekomasfixed.registry.item.quiver.QuiverItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(ProjectileWeaponItem.class)
public class ProjectileWeaponItemMixin {

    @WrapMethod(method = "draw")
    private static List<ItemStack> drawFromQuiver(ItemStack weapon, ItemStack ammo, LivingEntity shooter, Operation<List<ItemStack>> original) {
        if (!(shooter instanceof Player player) || isCarried(player.getInventory(), ammo)) {
            return original.call(weapon, ammo, shooter);
        }
        ItemStack arrow = ammo.copy();
        List<ItemStack> drawn = original.call(weapon, ammo, shooter);
        int used = arrow.getCount() - ammo.getCount();
        if (used > 0) {
            QuiverItem.useArrows(player, arrow, used);
        }
        return drawn;
    }

    @Unique
    private static boolean isCarried(Inventory inventory, ItemStack ammo) {
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i) == ammo) return true;
        }
        return false;
    }
}
