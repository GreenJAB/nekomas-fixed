package net.greenjab.nekomasfixed.util.options;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.resources.Identifier;

public class RecipeOption extends Option<Boolean> {
   public static final List<RecipeOption> ALL_RECIPES = new ArrayList<>();
   public static final Map<String, RecipeOption> BY_PATH = new LinkedHashMap<>();

   private final Predicate<String> pathMatcher;
   private final String exactPath;

   public RecipeOption(String name, Predicate<String> pathMatcher, boolean defaultValue) {
      super(name, defaultValue);
      this.pathMatcher = pathMatcher;
      this.exactPath = null;
      ALL_RECIPES.add(this);
   }

   private RecipeOption(String path) {
      super("recipe." + path, true);
      this.pathMatcher = p -> p.equals(path);
      this.exactPath = path;
      BY_PATH.put(path, this);
   }

   public static RecipeOption forPath(String path) {
      RecipeOption existing = BY_PATH.get(path);
      return existing != null ? existing : new RecipeOption(path);
   }

   public String exactPath() {
      return this.exactPath;
   }

   public boolean controls(Identifier id) {
      return id.getNamespace().equals("nekomasfixed") && this.pathMatcher.test(id.getPath());
   }
}
