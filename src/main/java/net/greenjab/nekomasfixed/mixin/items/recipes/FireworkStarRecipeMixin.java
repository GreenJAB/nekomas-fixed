package net.greenjab.nekomasfixed.mixin.items.recipes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.ints.IntList;
import net.greenjab.nekomasfixed.registry.registries.ItemRegistry;
import net.greenjab.nekomasfixed.util.ExtraDyes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.FireworkStarRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireworkStarRecipe.class)
public class FireworkStarRecipeMixin {

    @WrapOperation(method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;)Lnet/minecraft/world/item/ItemStack;",
            at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/ints/IntList;add(I)Z"))
    private boolean craftCustom(IntList instance, int i, Operation<Boolean> original, @Local ItemStack itemStack) {
        Item item = itemStack.getItem();
        if (item.equals(ItemRegistry.AMBER_DYE)) i= ExtraDyes.AMBER.getTextureDiffuseColor();
        if (item.equals(ItemRegistry.AQUA_DYE)) i= ExtraDyes.AQUA.getTextureDiffuseColor();
        if (item.equals(ItemRegistry.MAROON_DYE)) i= ExtraDyes.MAROON.getTextureDiffuseColor();
        if (item.equals(ItemRegistry.INDIGO_DYE)) i= ExtraDyes.INDIGO.getTextureDiffuseColor();
        return original.call(instance, i);
    }
}