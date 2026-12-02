package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ShaolianMod.MOD_ID);

    public static final DeferredItem<Item> FORGING_INGOT = ITEMS.registerSimpleItem("forging_ingot", new Item.Properties());

    public static final DeferredItem<BlockItem> FORGING_ORE = ITEMS.register("forging_ore",
            () -> new BlockItem(ModBlocks.FORGING_ORE.get(), new Item.Properties()));

    public static final DeferredItem<BlockItem> SMELT_BLOCK = ITEMS.register("smelt_block",
            () -> new BlockItem(ModBlocks.SMELT_BLOCK.get(), new Item.Properties()));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
