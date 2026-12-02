package com.shaolian;

import com.shaolian.registry.ModBlocks;
import com.shaolian.registry.ModCreativeTabs;
import com.shaolian.registry.ModItems;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ShaolianMod.MOD_ID)
public class ShaolianMod {
    public static final String MOD_ID = "shaolian";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ShaolianMod(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        LOGGER.info("[Shaolian Workshop] loaded");
    }
}
