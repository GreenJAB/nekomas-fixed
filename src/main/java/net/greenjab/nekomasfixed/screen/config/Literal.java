package net.greenjab.nekomasfixed.screen.config;

import net.minecraft.network.chat.Component;

public class Literal {
    public static Component compText(String text, String id){
        return Component.translatable("config."+id+".button."+text);
    }

    public static Component compDesc(String text, String id){
        return Component.translatable("config."+id+".desc."+text);
    }

    // full name is compose separations -> compSeps
    public static Component compSeps(String text, int color) {
        return Component.translatable("config.separator." + text).withColor(color);
    }

    public static Component compSeps(String text) {
        return compSeps(text, 0xFFFFFF);
    }


    public static Component compNetherText(String text){
        return compText(text, "nether");
    }

    public static Component compWorldText(String text){
        return compText(text, "worldgen");
    }

    public static Component compEntityText(String text){
        return compText(text, "entity");
    }

    public static Component compEntityDesc(String text){
        return compDesc(text, "entity");
    }

    public static Component compWorldDesc(String text){
        return compDesc(text, "worldgen");
    }

    public static Component compOtherText(String text){
        return compText(text, "other");
    }

    public static Component compItemDesc(String text){
        return compDesc(text, "item");
    }

    public static Component compItemText(String text){
        return compText(text, "item");
    }

    public static Component compSubCat(String text){
        return Component.translatable("config.sub_category."+text);
    }

    public static Component compSlider(String text){
        return Component.translatable("config.slider."+text);
    }

    public static Component compSliderDesc(String text){
        return Component.translatable("config.slider.desc."+text);
    }



    public static Component compBlockDesc(String text){
        return compDesc(text, "blocks");
    }

    public static Component compBlockText(String text){
        return compText(text, "blocks");
    }

    public static Component compOtherDesc(String text){
        return compDesc(text, "other");
    }

    public static Component compNetherDesc(String text){
        return compDesc(text, "nether");
    }

    public static Component compMainTitle(String text){
        return Component.translatable("config.main_title."+text);
    }

   public static Component compGoToText(String text){
        return Component.translatable("config.go_to."+text);
   }

    public static Component compRecipeText(String path) {
        return Component.literal(prettify(path));
    }

    public static Component compRecipeDesc(String path) {
        return Component.translatable("config.recipe.desc.generic", "nekomasfixed:" + path);
    }

    public static Component compRecipeGroup(char letter, int count) {
        return Component.literal(letter + "  (" + count + ")");
    }

    private static String prettify(String path) {
        StringBuilder sb = new StringBuilder();
        for (String word : path.split("_")) {
            if (word.isEmpty()) continue;
            if (sb.length() > 0) sb.append(' ');
            sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        return sb.toString();
    }
}
