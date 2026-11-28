package net.greenjab.nekomasfixed.registry.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.greenjab.nekomasfixed.registry.other.TippedArrowCustomComponent;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import static net.greenjab.nekomasfixed.registry.registries.RecipeRegistry.CUSTOM_TIPPED_ARROW_RECIPE;

public record CustomTippedArrowRecipe(Ingredient arrow, Ingredient potion, ItemStack result) implements CraftingRecipe {

    @Override
    public boolean matches(@NotNull CraftingInput input, @NotNull Level level) {
        boolean foundArrow = false;
        List<Potion> potions = new ArrayList<>();
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (arrow.test(stack)) {
                if (foundArrow) return false;
                foundArrow = true;
            } else if (potion.test(stack)) {
                PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
                if (contents == null || contents.potion().isEmpty()) return false;
                potions.add(contents.potion().get().value());
            } else {
                return false;
            }
        }
        if (!foundArrow || potions.isEmpty()) return false;
        for (int i = 0; i < potions.size(); i++) {
            for (int j = i + 1; j < potions.size(); j++) {
                if (!checkPotions(potions.get(i), potions.get(j))) return false;
            }
        }
        return true;
    }

    private static boolean checkPotions(Potion first, Potion second) {
        List<MobEffectInstance> firstEffects = first.getEffects();
        List<MobEffectInstance> secondEffects = second.getEffects();
        if (firstEffects.size() != secondEffects.size()) return true;
        for (int i = 0; i < firstEffects.size(); i++) {
            if (firstEffects.get(i).getEffect().value().equals(secondEffects.get(i).getEffect().value())) return false;
        }
        return true;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull CraftingInput input, HolderLookup.@NotNull Provider registries) {
        List<PotionContents> contents = new ArrayList<>();
        int count = 0;
        for (ItemStack stack : input.items()) {
            if (arrow.test(stack)) {
                count = stack.getCount();
            } else if (potion.test(stack)) {
                contents.add(stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY));
            }
        }
        ItemStack output = result.copyWithCount(count);
        output.set(ComponentRegistry.TIPPED_POTION_CONTENTS, new TippedArrowCustomComponent(contents));
        return output;
    }

    @Override
    public @NotNull NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        for (int i = 0; i < input.size(); i++) {
            if (potion.test(input.getItem(i))) {
                remaining.set(i, new ItemStack(Items.GLASS_BOTTLE));
            }
        }
        return remaining;
    }

    @Override
    public @NotNull NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(Ingredient.EMPTY, arrow, potion);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public @NotNull ItemStack getResultItem(HolderLookup.@NotNull Provider registries) {
        return result.copy();
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return CUSTOM_TIPPED_ARROW_RECIPE;
    }

    @Override
    public @NotNull CraftingBookCategory category() {
        return CraftingBookCategory.MISC;
    }

    public static class Serializer implements RecipeSerializer<CustomTippedArrowRecipe> {
        private static final MapCodec<CustomTippedArrowRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
                instance.group(
                        Ingredient.CODEC_NONEMPTY.fieldOf("arrow").forGetter(CustomTippedArrowRecipe::arrow),
                        Ingredient.CODEC_NONEMPTY.fieldOf("potion").forGetter(CustomTippedArrowRecipe::potion),
                        ItemStack.SINGLE_ITEM_CODEC.fieldOf("result").forGetter(CustomTippedArrowRecipe::result)
                ).apply(instance, CustomTippedArrowRecipe::new));
        private static final StreamCodec<RegistryFriendlyByteBuf, CustomTippedArrowRecipe> PACKET_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, CustomTippedArrowRecipe::arrow,
                Ingredient.CONTENTS_STREAM_CODEC, CustomTippedArrowRecipe::potion,
                ItemStack.STREAM_CODEC, CustomTippedArrowRecipe::result,
                CustomTippedArrowRecipe::new);

        @Override
        public @NotNull MapCodec<CustomTippedArrowRecipe> codec() {
            return CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, CustomTippedArrowRecipe> streamCodec() {
            return PACKET_CODEC;
        }
    }
}
