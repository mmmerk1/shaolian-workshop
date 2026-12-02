package com.shaolian.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class CastTemplateItem extends Item {
    private final TemplateShape shape;

    public CastTemplateItem(TemplateShape shape, Properties properties) {
        super(properties);
        this.shape = shape;
    }

    public TemplateShape getShape() {
        return shape;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.shaolian.template.shape", Component.translatable("shape.shaolian." + shape.getSerializedName()))
                .withStyle(ChatFormatting.GRAY));
    }
}
