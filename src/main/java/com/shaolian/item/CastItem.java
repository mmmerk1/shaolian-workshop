package com.shaolian.item;

import com.shaolian.data.CastData;
import com.shaolian.registry.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class CastItem extends Item {
    public CastItem(Properties properties) {
        super(properties);
    }

    public static ItemStack create(String shape, List<String> materials) {
        ItemStack stack = new ItemStack(com.shaolian.registry.ModItems.CAST_ITEM.get());
        stack.set(ModDataComponents.CAST_DATA.get(), new CastData(shape, List.copyOf(materials)));
        return stack;
    }

    @Override
    public Component getName(ItemStack stack) {
        CastData data = stack.get(ModDataComponents.CAST_DATA.get());
        if (data == null) {
            return Component.translatable("item.shaolian.cast_item");
        }
        String material = Component.translatable("material.shaolian." + data.primaryMaterial()).getString();
        String shape = Component.translatable("shape.shaolian." + data.shape()).getString();
        return Component.literal(material + shape);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        CastData data = stack.get(ModDataComponents.CAST_DATA.get());
        if (data == null) {
            return;
        }
        for (String material : data.materials()) {
            tooltip.add(Component.translatable("material.shaolian." + material).withStyle(ChatFormatting.GRAY));
        }
    }
}
