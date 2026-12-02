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
                        output.accept(ModItems.SMELT_FAUCET.get());
                        output.accept(ModItems.SMELT_PIPE.get());
                        output.accept(ModItems.SMELT_BUCKET.get());
                        output.accept(ModItems.CASTING_TABLE.get());
                        output.accept(ModItems.UPGRADE_TABLE.get());
                        output.accept(ModItems.ENERGY_TUBE.get());
                        output.accept(ModItems.ENERGY_TUBE_LEFT.get());
                        output.accept(ModItems.ENERGY_TUBE_RIGHT.get());
                        output.accept(ModItems.FAUCET_UPGRADE_CARD.get());
                        output.accept(ModItems.UPGRADE_TEMPLATE.get());
                        ModItems.TEMPLATES.values().forEach(item -> output.accept(item.get()));
                    })
                    .build());

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
