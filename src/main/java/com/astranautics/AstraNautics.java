package com.astranautics;

import com.astranautics.config.ModConfig;
import com.astranautics.registry.ModBlocks;
import com.astranautics.registry.ModCreativeTabs;
import com.astranautics.registry.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.ModConfigSpec;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Astra Nautics - build your own spaceships and space battleships.
 *
 * <p>Design goals:
 * <ul>
 *   <li>Ship physics that is lighter than Create Aeronautics (original implementation, no Create required).</li>
 *   <li>Seamless travel to space: no dimension loading screens, space rendered in a realistic shape.</li>
 * </ul>
 *
 * <p>This class is the mod entry point. v0.1.0 only registers the basic building blocks;
 * the ship/space systems will be added under {@code com.astranautics.ship} and
 * {@code com.astranautics.space}.
 */
@net.minecraftforge.fml.common.Mod(AstraNautics.MODID)
public class AstraNautics {
    public static final String MODID = "astra_nautics";
    private static final Logger LOGGER = LogUtils.getLogger();

    public AstraNautics() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register blocks, items and the creative tab
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);

        // Common config (ship physics tuning placeholders)
        ModLoadingContext.get().registerConfig(ModConfigSpec.Type.COMMON, ModConfig.SPEC);

        // Register the setup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Astra Nautics v0.1.0 - preparing for launch!");
    }
}
