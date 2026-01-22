package com.leclowndu93150.terrariadamage.api;

import com.leclowndu93150.terrariadamage.init.TDAttributes;
import com.leclowndu93150.terrariadamage.init.TDTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public enum DamageClass {
    MELEE(TDTags.Items.MELEE, TDAttributes.MELEE_DAMAGE_BONUS),
    RANGED(TDTags.Items.RANGED, TDAttributes.RANGED_DAMAGE_BONUS),
    MAGIC(TDTags.Items.MAGIC, TDAttributes.MAGIC_DAMAGE_BONUS),
    SUMMON(TDTags.Items.SUMMON, TDAttributes.SUMMON_DAMAGE_BONUS),
    GENERIC(TDTags.Items.GENERIC, null);

    private final TagKey<Item> tag;
    private final Supplier<Attribute> attributeSupplier;

    DamageClass(TagKey<Item> tag, RegistryObject<Attribute> attribute) {
        this.tag = tag;
        this.attributeSupplier = attribute != null ? attribute : () -> null;
    }

    public TagKey<Item> getTag() {
        return tag;
    }

    public Attribute getAttribute() {
        return attributeSupplier.get();
    }

    public boolean hasAttribute() {
        return this != GENERIC;
    }
}
