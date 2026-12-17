package net.greenjab.nekomasfixed.screen.config;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import net.greenjab.nekomasfixed.util.options.RecipeOption;

public final class RecipeToggles {
   private static boolean registered = false;

   private RecipeToggles() {
   }

   public static void registerAll() {
      if (registered) {
         return;
      }

      registered = true;
      for (String path : RecipeLiterals.PATHS) {
         RecipeOption.forPath(path);
      }
   }

   public static Map<Character, List<RecipeOption>> groupedByLetter() {
      registerAll();
      Map<Character, List<RecipeOption>> groups = new TreeMap<>();
      for (RecipeOption o : RecipeOption.BY_PATH.values()) {
         char c = Character.toUpperCase(o.exactPath().charAt(0));
         groups.computeIfAbsent(c, k -> new ArrayList<>()).add(o);
      }

      return groups;
   }
}
