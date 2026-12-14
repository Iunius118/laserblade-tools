package com.github.iunius118.laserbladetools;

import com.github.iunius118.laserbladetools.client.gui.ColorizerScreen;
import com.github.iunius118.laserbladetools.menu.ColorizerMenu;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;

public class LaserBladeToolsClient {

    public static void initClient(FMLJavaModLoadingContext context) {
        final var modBusGroup = context.getModBusGroup();

        registerMenuScreens(modBusGroup);
    }

    private static void registerMenuScreens(BusGroup modBusGroup) {
        // Register screen for mod menu
        var menuScreens = DeferredRegister.create(ClientRegistries.MENU_SCREEN, Constants.MOD_ID);

        menuScreens.register(Constants.MenuScreens.COLORIZER,
                () -> (MenuScreens.ScreenConstructor<ColorizerMenu, ColorizerScreen>) ColorizerScreen::new);

        menuScreens.register(modBusGroup);
    }
}
