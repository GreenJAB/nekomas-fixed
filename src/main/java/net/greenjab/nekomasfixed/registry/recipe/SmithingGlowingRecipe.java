package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.registry.other.EchoingEffects;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.registry.registries.RecipeRegistry;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Optional;

public class SmithingGlowingRecipe extends SmithingEchoingRecipe {

    public SmithingGlowingRecipe(Recipe.CommonInfo commonInfo, Ingredient template, Ingredient base, Ingredient addition) {
        super(commonInfo, template, base, addition);
    }

    @Override
    public @NonNull ItemStack assemble(SmithingRecipeInput smithingRecipeInput) {
        ItemStack itemStack = smithingRecipeInput.base();
            EchoingEffects echoingEffects = new EchoingEffects(List.of(new EchoingEffects.EchoingLayer(
                    Optional.of(true),
                    Optional.empty(),
                    Optional.empty()
            )));
            ItemStack newStack = itemStack.copyWithCount(1);
            newStack.set(ComponentRegistry.ECHOING_EFFECTS, echoingEffects);
            return newStack;
    }

    @Override
    public @NonNull RecipeSerializer<? extends SimpleSmithingRecipe> getSerializer() {
        return RecipeRegistry.SMITHING_GLOWING_RECIPE;
    }
}

