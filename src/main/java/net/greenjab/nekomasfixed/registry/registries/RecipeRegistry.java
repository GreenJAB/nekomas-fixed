package net.greenjab.nekomasfixed.registry.registries;

import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.fabricmc.loader.api.FabricLoader;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.recipe.*;
import net.greenjab.nekomasfixed.util.ModRecipeBookType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.*;

public class RecipeRegistry {

    public static void registerRecipes() {
        System.out.println("Registering Mod Recipes");
    }

    public static final ResourceKey<RecipePropertySet> KILN_INPUT = registerRecipePropertySet("kiln_input");
    private static ResourceKey<RecipePropertySet> registerRecipePropertySet(String id) {
        return ResourceKey.create(RecipePropertySet.TYPE_KEY, NekomasFixed.id(id));
    }

    public static final RecipeType<KilnRecipe> KILN = registerRecipeType("kiln");

    static <T extends Recipe<?>> RecipeType<T> registerRecipeType(final String id) {
        return Registry.register(
                BuiltInRegistries.RECIPE_TYPE,
                NekomasFixed.id(id),
                new RecipeType<>() {
                    @Override
                    public String toString() {
                        return "nekomasfixed:" + id;
                    }
                }
        );
    }

    public static RecipeBookCategory KILNING_BLOCK = Registry.register(
            BuiltInRegistries.RECIPE_BOOK_CATEGORY,
            NekomasFixed.id("kilning_block"),
            new RecipeBookCategory()
    );
    public static RecipeBookCategory KILNING_MISC = Registry.register(
            BuiltInRegistries.RECIPE_BOOK_CATEGORY,
            NekomasFixed.id("kilning_misc"),
            new RecipeBookCategory()
    );
    public static final ModRecipeBookType KILNING = new ModRecipeBookType(RecipeRegistry.KILNING_BLOCK, RecipeRegistry.KILNING_MISC);


    public static RecipeSerializer<SmithingEchoingFadeRecipe> SMITHING_ECHOING_FADE_RECIPE = register("smithing_echoing_fade", SmithingEchoingRecipe.serializer(SmithingEchoingFadeRecipe::new));
    public static RecipeSerializer<SmithingEchoingPigmentRecipe> SMITHING_ECHOING_PIGMENT_RECIPE = register("smithing_echoing_pigment", SmithingEchoingRecipe.serializer(SmithingEchoingPigmentRecipe::new));
    public static RecipeSerializer<SmithingEchoingTwinkleRecipe> SMITHING_ECHOING_TWINKLE_RECIPE = register("smithing_echoing_twinkle", SmithingEchoingRecipe.serializer(SmithingEchoingTwinkleRecipe::new));
    public static RecipeSerializer<SmithingGlowingRecipe> SMITHING_GLOWING_RECIPE = register("smithing_glowing", SmithingEchoingRecipe.serializer(SmithingGlowingRecipe::new));

    static <S extends RecipeSerializer<T>, T extends Recipe<?>> S register(String name, S serializer) {
        // JEI requires recipes to be synced with client
        if (FabricLoader.getInstance().isModLoaded("jei"))
            RecipeSynchronization.synchronizeRecipeSerializer(serializer);

        return Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, NekomasFixed.id(name), serializer);
    }
}