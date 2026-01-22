package com.leclowndu93150.terrariadamage.init;

import com.leclowndu93150.terrariadamage.Terrariadamage;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class TDTags {

    public static class Items {
        public static final TagKey<Item> MELEE = tag("damage_class/melee");
        public static final TagKey<Item> RANGED = tag("damage_class/ranged");
        public static final TagKey<Item> MAGIC = tag("damage_class/magic");
        public static final TagKey<Item> SUMMON = tag("damage_class/summon");
        public static final TagKey<Item> GENERIC = tag("damage_class/generic");

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(new ResourceLocation(Terrariadamage.MODID, name));
        }
    }
}
