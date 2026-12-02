package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Consumer;

public class ModFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, ShaolianMod.MOD_ID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, ShaolianMod.MOD_ID);

    public static final DeferredHolder<FluidType, FluidType> SMELT_FLUID_TYPE = FLUID_TYPES.register("smelt_fluid",
            () -> new FluidType(FluidType.Properties.create()
                    .density(3000)
                    .viscosity(6000)
                    .temperature(1300)
                    .canDrown(false)
                    .canSwim(false)
                    .lightLevel(5)) {
                @Override
                public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                    consumer.accept(new IClientFluidTypeExtensions() {
                        @Override
                        public int getTintColor() {
                            return 0xFF7A32C0;
                        }

                        @Override
                        public ResourceLocation getStillTexture() {
                            return ResourceLocation.withDefaultNamespace("block/water_still");
                        }

                        @Override
                        public ResourceLocation getFlowingTexture() {
                            return ResourceLocation.withDefaultNamespace("block/water_flow");
                        }
                    });
                }
            });

    public static final DeferredHolder<Fluid, FlowingFluid> SMELT_FLUID = FLUIDS.register("smelt_fluid", SmeltFluid.Source::new);
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SMELT_FLUID = FLUIDS.register("flowing_smelt_fluid", SmeltFluid.Flowing::new);

    public static void register(IEventBus bus) {
        FLUID_TYPES.register(bus);
        FLUIDS.register(bus);
    }
}
