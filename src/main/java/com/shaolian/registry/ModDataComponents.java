package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import com.shaolian.data.CastData;
import net.minecraft.core.component.DataComponentType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(ShaolianMod.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<CastData>> CAST_DATA =
            DATA_COMPONENTS.registerComponentType("cast_data", builder -> builder
                    .persistent(CastData.CODEC)
                    .networkSynthetic());

    public static void register(IEventBus bus) {
        DATA_COMPONENTS.register(bus);
    }
}
