package com.github.iunius118.laserbladetools;

import com.github.iunius118.laserbladetools.client.gui.ColorizerScreen;
import com.github.iunius118.laserbladetools.menu.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class LaserBladeToolsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // Register screen for mod menu
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) BuiltInClientRegistries.MENU_SCREEN,
                ModMenuTypes.COLORIZER, ColorizerScreen::new);
    }
}
