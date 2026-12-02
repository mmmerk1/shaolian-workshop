package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import com.shaolian.blockentity.CastingTableBlockEntity;
import com.shaolian.blockentity.SmeltBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ShaolianMod.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SmeltBlockEntity>> SMELT_BLOCK =
            BLOCK_ENTITIES.register("smelt_block", () -> BlockEntityType.Builder
                    .of(SmeltBlockEntity::new, ModBlocks.SMELT_BLOCK.get())
                    .build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CastingTableBlockEntity>> CASTING_TABLE =
            BLOCK_ENTITIES.register("casting_table", () -> BlockEntityType.Builder
                    .of(CastingTableBlockEntity::new, ModBlocks.CASTING_TABLE.get())
                    .build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<com.shaolian.blockentity.UpgradeTableBlockEntity>> UPGRADE_TABLE =
            BLOCK_ENTITIES.register("upgrade_table", () -> BlockEntityType.Builder
                    .of(com.shaolian.blockentity.UpgradeTableBlockEntity::new, ModBlocks.UPGRADE_TABLE.get())
                    .build(null));

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}
