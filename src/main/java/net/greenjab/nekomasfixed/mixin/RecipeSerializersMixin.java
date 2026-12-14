package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.recipe.CustomTippedArrowRecipe;
import net.greenjab.nekomasfixed.registry.recipe.ArmorGlintRecipe;
import net.greenjab.nekomasfixed.registry.recipe.KilnRecipe;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeSerializers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RecipeSerializers.class)
public abstract class RecipeSerializersMixin {

    @Inject(method = "bootstrap", at = @At("HEAD"))
    private static void addRecipe(WritableRegistry<RecipeSerializer<?>> registry, CallbackInfo ci) {
        Registry.register(registry, NekomasFixed.id("kilning"), KilnRecipe.SERIALIZER);
        Registry.register(registry, NekomasFixed.id("tipped_custom_arrow"), CustomTippedArrowRecipe.SERIALIZER);
        Registry.register(registry, NekomasFixed.id("armor_glint"), ArmorGlintRecipe.SERIALIZER);
    }
}
