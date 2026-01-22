package com.leclowndu93150.terrariadamage.init;

import com.leclowndu93150.terrariadamage.Terrariadamage;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TDAttributes {

    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(ForgeRegistries.ATTRIBUTES, Terrariadamage.MODID);

    public static final RegistryObject<Attribute> MELEE_DAMAGE_BONUS = ATTRIBUTES.register("melee_damage_bonus",
            () -> new RangedAttribute("attribute.terrariadamage.melee_damage_bonus", 1.0D, 0.0D, 100.0D).setSyncable(true));

    public static final RegistryObject<Attribute> RANGED_DAMAGE_BONUS = ATTRIBUTES.register("ranged_damage_bonus",
            () -> new RangedAttribute("attribute.terrariadamage.ranged_damage_bonus", 1.0D, 0.0D, 100.0D).setSyncable(true));

    public static final RegistryObject<Attribute> MAGIC_DAMAGE_BONUS = ATTRIBUTES.register("magic_damage_bonus",
            () -> new RangedAttribute("attribute.terrariadamage.magic_damage_bonus", 1.0D, 0.0D, 100.0D).setSyncable(true));

    public static final RegistryObject<Attribute> SUMMON_DAMAGE_BONUS = ATTRIBUTES.register("summon_damage_bonus",
            () -> new RangedAttribute("attribute.terrariadamage.summon_damage_bonus", 1.0D, 0.0D, 100.0D).setSyncable(true));

    public static final RegistryObject<Attribute> ALL_DAMAGE_BONUS = ATTRIBUTES.register("all_damage_bonus",
            () -> new RangedAttribute("attribute.terrariadamage.all_damage_bonus", 1.0D, 0.0D, 100.0D).setSyncable(true));

    public static final RegistryObject<Attribute> KNOCKBACK_BONUS = ATTRIBUTES.register("knockback_bonus",
            () -> new RangedAttribute("attribute.terrariadamage.knockback_bonus", 1.0D, 0.0D, 100.0D).setSyncable(true));

    public static final RegistryObject<Attribute> CRIT_CHANCE = ATTRIBUTES.register("crit_chance",
            () -> new RangedAttribute("attribute.terrariadamage.crit_chance", 0.0D, 0.0D, 1.0D).setSyncable(true));

    public static final RegistryObject<Attribute> ATTACK_SPEED_BONUS = ATTRIBUTES.register("attack_speed_bonus",
            () -> new RangedAttribute("attribute.terrariadamage.attack_speed_bonus", 1.0D, 0.0D, 100.0D).setSyncable(true));

    public static void register(IEventBus modEventBus) {
        ATTRIBUTES.register(modEventBus);
    }
}
