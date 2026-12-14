package com.github.iunius118.laserbladetools;

import com.github.iunius118.laserbladetools.client.ModRenderTypes;
import com.github.iunius118.laserbladetools.client.gui.ColorizerScreen;
import com.github.iunius118.laserbladetools.menu.ColorizerMenu;
import com.github.iunius118.laserbladetools.registry.ModRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class LaserBladeToolsClient {

    public LaserBladeToolsClient(IEventBus modEventBus, ModContainer modContainer) {
        registerMenuScreens(modEventBus);
        modEventBus.addListener(this::onRegisterRenderPipelinesEvent);
    }

    private void registerMenuScreens(IEventBus modEventBus) {
        // Register screen for mod menu
        DependentDeferredRegister.MenuScreen menuScreens =
                DependentDeferredRegister.createMenuScreens(Constants.MOD_ID);

        menuScreens.registerScreen(
                (DeferredHolder<MenuType<?>, MenuType<ColorizerMenu>>) ModRegistries.COLORIZER.getHolder(),
                ColorizerScreen::new);

        menuScreens.register(modEventBus);
    }

    private void onRegisterRenderPipelinesEvent(RegisterRenderPipelinesEvent event) {
        event.registerDynamicPipelines((r, c) -> r.registerOit(ModRenderTypes.UNLIT_TRANSLUCENT_PIPELINE));
    }
}
