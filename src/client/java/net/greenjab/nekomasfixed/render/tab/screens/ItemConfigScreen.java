package net.greenjab.nekomasfixed.render.tab.screens;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.greenjab.nekomasfixed.screen.config.Literal;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.RecipeToggles;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.greenjab.nekomasfixed.util.options.RecipeOption;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ItemConfigScreen {
   public static Screen create(Screen parentScreen) {
      ConfigBuilder builder = ConfigBuilder.create()
              .setParentScreen(parentScreen)
              .setTitle(TabLiterals.ITEM_TITLE)
              .setSavingRunnable(ModConfigValues::saveCurrentWorld);
      ConfigEntryBuilder entryBuilder = builder.entryBuilder();
      ConfigCategory category = builder.getOrCreateCategory(TabLiterals.ITEM_TITLE);

      category.addEntry(entryBuilder.startTextDescription(TabLiterals.TOOLTIPS).build());

      category.addEntry(
              entryBuilder.startBooleanToggle(TabLiterals.SHOW_SHULKER_TOOLTIPS, ModConfigValues.showShulkerTooltip.get())
                      .setDefaultValue(true)
                      .setTooltip(TabLiterals.SHOW_SHULKER_TOOLTIPS_DESC)
                      .setSaveConsumer(ModConfigValues.showShulkerTooltip::set)
                      .build()
      );

      category.addEntry(entryBuilder.startTextDescription(TabLiterals.RECIPE_INDIVIDUAL).build());

      RecipeToggles.registerAll();
      for (RecipeOption option : RecipeOption.BY_PATH.values()) {
         String path = option.exactPath();
         category.addEntry(
                 entryBuilder.startBooleanToggle(Literal.compRecipeText(path), (Boolean) option.get())
                         .setDefaultValue(true)
                         .setTooltip(new Component[]{Literal.compRecipeDesc(path)})
                         .setSaveConsumer(option::set)
                         .build()
         );
      }

      return builder.build();
   }
}