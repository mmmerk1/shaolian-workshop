package com.shaolian.item;

import net.minecraft.util.StringRepresentable;

public enum TemplateShape implements StringRepresentable {
    SWORD("sword"),
    AXE("axe"),
    PICKAXE("pickaxe"),
    SHOVEL("shovel"),
    HOE("hoe"),
    HELMET("helmet"),
    CHESTPLATE("chestplate"),
    LEGGINGS("leggings"),
    BOOTS("boots");

    private final String name;

    TemplateShape(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    public static TemplateShape byName(String name) {
        for (TemplateShape shape : values()) {
            if (shape.name.equals(name)) {
                return shape;
            }
        }
        return SWORD;
    }
}
