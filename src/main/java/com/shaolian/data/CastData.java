package com.shaolian.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

public record CastData(String shape, List<String> materials) {
    public static final Codec<CastData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("shape").forGetter(CastData::shape),
            Codec.STRING.listOf().fieldOf("materials").forGetter(CastData::materials)
    ).apply(instance, CastData::new));

    public boolean has(String material) {
        return materials.contains(material);
    }

    public String primaryMaterial() {
        return materials.isEmpty() ? "smelt" : materials.get(0);
    }
}
