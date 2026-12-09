package com.astranautics.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;

/**
 * Common config for Astra Nautics.
 *
 * <p>The ship physics values are placeholders for the future lightweight physics system;
 * they already exist so the config file is generated and tunable from day one.
 */
public class ModConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue SHIP_PHYSICS_TICK_RATE;
    public static final ForgeConfigSpec.IntValue MAX_SHIP_BLOCKS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("ship");
        SHIP_PHYSICS_TICK_RATE = builder
                .comment("Ship physics update interval in ticks. Lower = smoother flight, heavier computation.")
                .defineInRange("physicsTickRate", 1, 1, 20);
        MAX_SHIP_BLOCKS = builder
                .comment("Maximum number of blocks that can be assembled into a single ship.")
                .defineInRange("maxShipBlocks", 4096, 16, 65536);
        builder.pop();

        SPEC = builder.build();
    }

    /** Registers the common config. Called from the mod constructor. */
    public static void register() {
        ModLoadingContext.get().registerConfig(
                net.minecraftforge.fml.config.ModConfig.Type.COMMON, SPEC);
    }
}
