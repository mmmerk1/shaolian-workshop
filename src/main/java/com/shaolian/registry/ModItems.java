package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import com.shaolian.item.CastItem;
import com.shaolian.item.CastTemplateItem;
import com.shaolian.item.TemplateShape;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ShaolianMod.MOD_ID);

    public static final DeferredItem<Item> FORGING_INGOT = ITEMS.registerSimpleItem("forging_ingot", new Item.Properties());

    public static final DeferredItem<BlockItem> FORGING_ORE = ITEMS.register("forging_ore",
            () -> new BlockItem(ModBlocks.FORGING_ORE.get(), new Item.Properties()));

    public static final DeferredItem<BlockItem> SMELT_BLOCK = ITEMS.register("smelt_block",
            () -> new BlockItem(ModBlocks.SMELT_BLOCK.get(), new Item.Properties()));

    public static final DeferredItem<BlockItem> SMELT_FAUCET = ITEMS.register("smelt_faucet",
            () -> new BlockItem(ModBlocks.SMELT_FAUCET.get(), new Item.Properties()));

    public static final DeferredItem<BlockItem> SMELT_PIPE = ITEMS.register("smelt_pipe",
            () -> new BlockItem(ModBlocks.SMELT_PIPE.get(), new Item.Properties()));

    public static final DeferredItem<BlockItem> CASTING_TABLE = ITEMS.register("casting_table",
            () -> new BlockItem(ModBlocks.CASTING_TABLE.get(), new Item.Properties()));

    public static final DeferredItem<BlockItem> UPGRADE_TABLE = ITEMS.register("upgrade_table",
            () -> new BlockItem(ModBlocks.UPGRADE_TABLE.get(), new Item.Properties()));

    public static final DeferredItem<BucketItem> SMELT_BUCKET = ITEMS.register("smelt_bucket",
            () -> new BucketItem(ModFluids.SMELT_FLUID.get(),
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final DeferredItem<Item> ENERGY_TUBE = ITEMS.registerSimpleItem("energy_tube", new Item.Properties());

    public static final DeferredItem<Item> ENERGY_TUBE_LEFT = ITEMS.registerSimpleItem("energy_tube_left", new Item.Properties());

    public static final DeferredItem<Item> ENERGY_TUBE_RIGHT = ITEMS.registerSimpleItem("energy_tube_right", new Item.Properties());

    public static final DeferredItem<Item> FAUCET_UPGRADE_CARD = ITEMS.registerSimpleItem("faucet_upgrade_card", new Item.Properties());

    public static final DeferredItem<Item> UPGRADE_TEMPLATE = ITEMS.registerSimpleItem("upgrade_template", new Item.Properties());

    public static final DeferredItem<CastItem> CAST_ITEM = ITEMS.register("cast_item",
            () -> new CastItem(new Item.Properties().stacksTo(1)));

    public static final Map<TemplateShape, DeferredItem<CastTemplateItem>> TEMPLATES = new EnumMap<>(TemplateShape.class);

    static {
        for (TemplateShape shape : TemplateShape.values()) {
            TEMPLATES.put(shape, ITEMS.register("template_" + shape.getSerializedName(),
                    () -> new CastTemplateItem(shape, new Item.Properties())));
        }
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
