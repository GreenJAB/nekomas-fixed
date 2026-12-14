package net.greenjab.nekomasfixed.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.greenjab.nekomasfixed.render.tab.ModWorldGenOptionTab;
import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreateWorldScreen.class)
public class CreateWorldScreenMixin {

    @WrapOperation(
            method = "init",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/components/tabs/MenuTabBar$Builder;build()Lnet/minecraft/client/gui/components/tabs/MenuTabBar;")
    )
    private MenuTabBar createNewTab(MenuTabBar.Builder builder, Operation<MenuTabBar> original) {
        builder.addTab(TabLiterals.WORLD_MENU_TITLE, new ModWorldGenOptionTab((Screen)(Object)this));
        return original.call(builder);
    }

    @Inject(method = "createNewWorld", at = @At("HEAD"))
    private void markNewWorld(CallbackInfoReturnable<Boolean> cir) {
        ModConfigValues.applyToNextWorld = true;
    }

    @Inject(method = "popScreen", at = @At("HEAD"))
    private void onPopingMenu(CallbackInfo ci) {
        ModConfigValues.resetToDefaults();
    }
}
