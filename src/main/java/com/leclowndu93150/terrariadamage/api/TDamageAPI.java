package com.leclowndu93150.terrariadamage.api;

import com.leclowndu93150.terrariadamage.init.TDAttributes;
import com.leclowndu93150.terrariadamage.init.TDTags;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;
import java.util.UUID;

public final class TDamageAPI {

    private TDamageAPI() {}

    @Nullable
    public static DamageClass getDamageClass(ItemStack stack) {
        if (stack.isEmpty()) {
            return null;
        }

        if (stack.is(TDTags.Items.MELEE)) {
            return DamageClass.MELEE;
        }
        if (stack.is(TDTags.Items.RANGED)) {
            return DamageClass.RANGED;
        }
        if (stack.is(TDTags.Items.MAGIC)) {
            return DamageClass.MAGIC;
        }
        if (stack.is(TDTags.Items.SUMMON)) {
            return DamageClass.SUMMON;
        }
        if (stack.is(TDTags.Items.GENERIC)) {
            return DamageClass.GENERIC;
        }

        return null;
    }

    public static boolean isMeleeWeapon(ItemStack stack) {
        return stack.is(TDTags.Items.MELEE);
    }

    public static boolean isRangedWeapon(ItemStack stack) {
        return stack.is(TDTags.Items.RANGED);
    }

    public static boolean isMagicWeapon(ItemStack stack) {
        return stack.is(TDTags.Items.MAGIC);
    }

    public static boolean isSummonWeapon(ItemStack stack) {
        return stack.is(TDTags.Items.SUMMON);
    }

    public static Attribute getMeleeDamageBonusAttribute() {
        return TDAttributes.MELEE_DAMAGE_BONUS.get();
    }

    public static Attribute getRangedDamageBonusAttribute() {
        return TDAttributes.RANGED_DAMAGE_BONUS.get();
    }

    public static Attribute getMagicDamageBonusAttribute() {
        return TDAttributes.MAGIC_DAMAGE_BONUS.get();
    }

    public static Attribute getSummonDamageBonusAttribute() {
        return TDAttributes.SUMMON_DAMAGE_BONUS.get();
    }

    public static Attribute getAllDamageBonusAttribute() {
        return TDAttributes.ALL_DAMAGE_BONUS.get();
    }

    public static AttributeModifier createDamageBonus(UUID uuid, String name, double amount) {
        return new AttributeModifier(uuid, name, amount, AttributeModifier.Operation.ADDITION);
    }
}
