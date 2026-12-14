package com.github.iunius118.laserbladetools;

import com.github.iunius118.laserbladetools.data.*;
import net.minecraft.DetectedVersion;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@Mod(Constants.MOD_ID)
public class LaserBladeTools {
    public static IEventBus modEventBus;

    public LaserBladeTools(IEventBus modEventBus, ModContainer modContainer) {
        LaserBladeTools.modEventBus = modEventBus;

        // Use NeoForge to bootstrap the Common mod.
        //Constants.LOG.info("Hello DataGen world!");
        CommonClass.init();

        // Register mod event listeners
        modEventBus.addListener(this::gatherDataRegistryEntries);
        modEventBus.addListener(this::gatherData);
    }

    private void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        // Register reloadable data providers
        event.add(Registries.LOOT_TABLE, new ModLootTableProvider());
        event.add(ModRecipeProvider.create());
    }

    private void gatherData(final GatherDataEvent.Client event) {
        // Generate pack.mcmeta for Forge version
        event.addProvider(o -> new PackMetadataGenerator(o).add(
                PackMetadataSection.SERVER_TYPE,
                new PackMetadataSection(
                        Component.literal("${mod_id} resources"),
                        DetectedVersion.BUILT_IN.packVersion(PackType.SERVER_DATA).minorRange()
                )
        ));

        // Data
        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagsProvider::new);

        // Assets
        event.addProvider(ModLanguageProvider::new);
        event.addProvider(ModModelProvider::new);
    }
}
