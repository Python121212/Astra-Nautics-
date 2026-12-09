package com.astranautics.registry;

import com.astranautics.AstraNautics;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * Creative mode tab for Astra Nautics.
 */
public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AstraNautics.MODID);

    public static final RegistryObject<CreativeModeTab> ASTRA_TAB = TABS.register("astra_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.astra_nautics"))
                    .icon(() -> new ItemStack(ModItems.HULL_BLOCK.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.HULL_BLOCK.get());
                        output.accept(ModItems.HULL_REINFORCED.get());
                        output.accept(ModItems.ENGINE_BLOCK.get());
                        output.accept(ModItems.CORE_BLOCK.get());
                    })
                    .build());
}
