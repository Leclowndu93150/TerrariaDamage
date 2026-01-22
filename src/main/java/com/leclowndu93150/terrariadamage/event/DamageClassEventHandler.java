package com.leclowndu93150.terrariadamage.event;

import com.leclowndu93150.terrariadamage.Terrariadamage;
import com.leclowndu93150.terrariadamage.api.DamageClass;
import com.leclowndu93150.terrariadamage.api.TDamageAPI;
import com.leclowndu93150.terrariadamage.data.ItemModifierManager;
import com.leclowndu93150.terrariadamage.init.TDAttributes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.ItemAttributeModifierEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.player.CriticalHitEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.UUID;

@Mod.EventBusSubscriber(modid = Terrariadamage.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class DamageClassEventHandler {

    private static final UUID DAMAGE_CLASS_MODIFIER_UUID = UUID.fromString("b3f71c5a-9c1d-4e8a-a7f2-3d6e8b9c0a1f");

    @SubscribeEvent
    public static void onItemAttributeModifier(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();

        var modifiers = ItemModifierManager.INSTANCE.getModifiers(stack.getItem());
        for (var entry : modifiers) {
            if (entry.slot().equals(event.getSlotType().getName()) || entry.slot().equals("any")) {
                event.addModifier(entry.attribute(), entry.createModifier());
            }
        }

        if (event.getSlotType() != EquipmentSlot.MAINHAND) {
            return;
        }

        DamageClass damageClass = TDamageAPI.getDamageClass(stack);
        if (damageClass == null) {
            return;
        }

        Player player = net.minecraft.client.Minecraft.getInstance().player;
        if (player == null) {
            return;
        }

        double classMultiplier = getClassMultiplier(player, damageClass);
        double allMultiplier = getAllDamageMultiplier(player);
        double totalMultiplier = classMultiplier * allMultiplier;

        if (totalMultiplier != 1.0) {
            double baseAttackDamage = getBaseAttackDamage(event);
            double bonusDamage = baseAttackDamage * (totalMultiplier - 1.0);

            event.addModifier(Attributes.ATTACK_DAMAGE, new AttributeModifier(
                    DAMAGE_CLASS_MODIFIER_UUID,
                    "Damage class bonus",
                    bonusDamage,
                    AttributeModifier.Operation.ADDITION
            ));
        }

    }

    private static double getBaseAttackDamage(ItemAttributeModifierEvent event) {
        double total = 0.0;
        for (AttributeModifier modifier : event.getModifiers().get(Attributes.ATTACK_DAMAGE)) {
            if (modifier.getOperation() == AttributeModifier.Operation.ADDITION) {
                total += modifier.getAmount();
            }
        }
        return total;
    }

    @SubscribeEvent
    public static void onLivingKnockBack(LivingKnockBackEvent event) {
        LivingEntity target = event.getEntity();
        if (target.getLastHurtByMob() instanceof Player player) {
            ItemStack mainHand = player.getMainHandItem();
            DamageClass damageClass = TDamageAPI.getDamageClass(mainHand);

            if (damageClass == DamageClass.MELEE) {
                double knockbackMultiplier = getKnockbackMultiplier(player);
                if (knockbackMultiplier != 1.0) {
                    float newStrength = (float) (event.getStrength() * knockbackMultiplier);
                    event.setStrength(newStrength);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onCriticalHit(CriticalHitEvent event) {
        Player player = event.getEntity();
        double critChance = getCritChance(player);

        if (critChance > 0 && player.getRandom().nextDouble() < critChance) {
            event.setResult(Event.Result.ALLOW);
            event.setDamageModifier(1.5f);
        }
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) {
            return;
        }

        if (event.getSource().getDirectEntity() instanceof Projectile) {
            ItemStack mainHand = player.getMainHandItem();
            DamageClass damageClass = TDamageAPI.getDamageClass(mainHand);
            if (damageClass == null) {
                damageClass = DamageClass.RANGED;
            }

            double classMultiplier = getClassMultiplier(player, damageClass);
            double allMultiplier = getAllDamageMultiplier(player);
            double totalMultiplier = classMultiplier * allMultiplier;

            float damage = event.getAmount();
            damage *= (float) totalMultiplier;
            event.setAmount(damage);
        }
    }

    private static double getClassMultiplier(LivingEntity entity, DamageClass damageClass) {
        if (damageClass == null || !damageClass.hasAttribute()) {
            return 1.0;
        }

        var attribute = damageClass.getAttribute();
        if (attribute != null && entity.getAttributes().hasAttribute(attribute)) {
            return entity.getAttributeValue(attribute);
        }
        return 1.0;
    }

    private static double getAllDamageMultiplier(LivingEntity entity) {
        var attribute = TDAttributes.ALL_DAMAGE_BONUS.get();
        if (entity.getAttributes().hasAttribute(attribute)) {
            return entity.getAttributeValue(attribute);
        }
        return 1.0;
    }

    private static double getCritChance(LivingEntity entity) {
        var attribute = TDAttributes.CRIT_CHANCE.get();
        if (entity.getAttributes().hasAttribute(attribute)) {
            return entity.getAttributeValue(attribute);
        }
        return 0.0;
    }

    private static double getKnockbackMultiplier(LivingEntity entity) {
        var attribute = TDAttributes.KNOCKBACK_BONUS.get();
        if (entity.getAttributes().hasAttribute(attribute)) {
            return entity.getAttributeValue(attribute);
        }
        return 1.0;
    }
}
