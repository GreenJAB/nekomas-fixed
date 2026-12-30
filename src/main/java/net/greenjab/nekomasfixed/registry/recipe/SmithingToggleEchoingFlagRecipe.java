package net.greenjab.nekomasfixed.registry.recipe;

import net.greenjab.nekomasfixed.registry.other.EchoingEffects;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.util.EchoingKeyframe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import org.jspecify.annotations.NonNull;

public abstract class SmithingToggleEchoingFlagRecipe extends SmithingEchoingRecipe {

    public SmithingToggleEchoingFlagRecipe(Recipe.CommonInfo commonInfo, Ingredient template, Ingredient base, Ingredient addition) {
        super(commonInfo, template, base, addition);
    }

    public abstract EchoingEffects addEchoingLayer(EchoingEffects echoingEffects, EchoingKeyframe keyFrame);

    @Override
    public @NonNull ItemStack assemble(SmithingRecipeInput smithingRecipeInput) {
        ItemStack itemStack = smithingRecipeInput.base();
        EchoingKeyframe last = EchoingKeyframe.buildLast(itemStack);

        EchoingEffects echoingEffects;
        try {
            echoingEffects = addEchoingLayer(
                    itemStack.getOrDefault(ComponentRegistry.ECHOING_EFFECTS, EchoingEffects.empty()),
                    last);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Echoing layer limit exceeded
            return ItemStack.EMPTY;
        }

        ItemStack newStack = itemStack.copyWithCount(1);
        newStack.set(ComponentRegistry.ECHOING_EFFECTS, echoingEffects);
        return newStack;
    }
}

