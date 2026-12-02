package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import com.shaolian.data.CastData;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, ShaolianMod.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<CastData>> CAST_DATA =
            DATA_COMPONENTS.register("cast_data", () ->
                    DataComponentType.<CastData>builder()
                            .persistent(CastData.CODEC)
                            .build());

    public static void register(IEventBus bus) {
        DATA_COMPONENTS.register(bus);
    }
}
