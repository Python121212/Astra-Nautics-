package com.astranautics.registry;

import com.astranautics.AstraNautics;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Items for Astra Nautics. v0.1.0 only contains the block items of the hull blocks.
 */
public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AstraNautics.MODID);

    public static final RegistryObject<Item> HULL_BLOCK = ITEMS.register("hull_block",
            () -> new BlockItem(ModBlocks.HULL_BLOCK.get(), new Item.Properties()));

    public static final RegistryObject<Item> HULL_REINFORCED = ITEMS.register("hull_reinforced",
            () -> new BlockItem(ModBlocks.HULL_REINFORCED.get(), new Item.Properties()));

    public static final RegistryObject<Item> ENGINE_BLOCK = ITEMS.register("engine_block",
            () -> new BlockItem(ModBlocks.ENGINE_BLOCK.get(), new Item.Properties()));

    public static final RegistryObject<Item> CORE_BLOCK = ITEMS.register("core_block",
            () -> new BlockItem(ModBlocks.CORE_BLOCK.get(), new Item.Properties()));
}
