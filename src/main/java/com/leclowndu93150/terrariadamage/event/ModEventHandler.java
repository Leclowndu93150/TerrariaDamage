package com.leclowndu93150.terrariadamage.event;

import com.leclowndu93150.terrariadamage.Terrariadamage;
import com.leclowndu93150.terrariadamage.init.TDAttributes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Terrariadamage.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventHandler {

    @SubscribeEvent
    public static void onEntityAttributeModification(EntityAttributeModificationEvent event) {
        for (EntityType<? extends LivingEntity> entityType : event.getTypes()) {
            if (event.has(entityType, Attributes.ATTACK_DAMAGE)) {
                event.add(entityType, TDAttributes.MELEE_DAMAGE_BONUS.get());
                event.add(entityType, TDAttributes.RANGED_DAMAGE_BONUS.get());
                event.add(entityType, TDAttributes.MAGIC_DAMAGE_BONUS.get());
                event.add(entityType, TDAttributes.SUMMON_DAMAGE_BONUS.get());
                event.add(entityType, TDAttributes.ALL_DAMAGE_BONUS.get());
                event.add(entityType, TDAttributes.KNOCKBACK_BONUS.get());
                event.add(entityType, TDAttributes.CRIT_CHANCE.get());
                event.add(entityType, TDAttributes.ATTACK_SPEED_BONUS.get());
            }
        }
    }
}
