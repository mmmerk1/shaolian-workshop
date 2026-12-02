package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ShaolianMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.shaolian"))
                    .icon(() -> new ItemStack(ModItems.FORGING_INGOT.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.FORGING_INGOT.get());
                        output.accept(ModItems.FORGING_ORE.get());
                        output.accept(ModItems.SMELT_BLOCK.get());
                    })
                    .build());

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
