package com.shaolian;

import com.shaolian.registry.ModBlockEntities;
import com.shaolian.registry.ModBlocks;
import com.shaolian.registry.ModCreativeTabs;
import com.shaolian.registry.ModDataComponents;
import com.shaolian.registry.ModFluids;
import com.shaolian.registry.ModItems;
import com.shaolian.registry.ModMenus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@Mod(ShaolianMod.MOD_ID)
public class ShaolianMod {
    public static final String MOD_ID = "shaolian";

    public ShaolianMod(IEventBus modEventBus, ModContainer modContainer) {
        ModFluids.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModItems.register(modEventBus);
        ModMenus.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD)
    public static class ModCapabilities {
        @SubscribeEvent
        public static void register(RegisterCapabilitiesEvent event) {
            event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, ModBlockEntities.SMELT_BLOCK.get(),
                    (be, side) -> be.tank);
            event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.SMELT_BLOCK.get(),
                    (be, side) -> new InvWrapper(be));
        }
    }
}
