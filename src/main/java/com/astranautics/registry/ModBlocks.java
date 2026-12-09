package com.astranautics.registry;

import com.astranautics.AstraNautics;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Blocks for Astra Nautics.
 *
 * <p>v0.1.0: basic hull building blocks that will later be assembled into ships.
 */
public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, AstraNautics.MODID);

    /** Basic hull plating - the main structural block for ships. */
    public static final RegistryObject<Block> HULL_BLOCK = BLOCKS.register("hull_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()));

    /** Reinforced hull plating - tougher variant for large battleships. */
    public static final RegistryObject<Block> HULL_REINFORCED = BLOCKS.register("hull_reinforced",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(8.0F, 12.0F)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops()));

    /** Engine block - decorative for now, will become a thruster later. */
    public static final RegistryObject<Block> ENGINE_BLOCK = BLOCKS.register("engine_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4.0F, 5.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 7)));

    /** Ship core block - will be the heart of ship assembly/control later. */
    public static final RegistryObject<Block> CORE_BLOCK = BLOCKS.register("core_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(6.0F, 8.0F)
                    .sound(SoundType.METAL)
                    .lightLevel(state -> 10)));
}
