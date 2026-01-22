package com.leclowndu93150.terrariadamage.mixin;

import com.leclowndu93150.terrariadamage.init.TDAttributes;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerAttackSpeedMixin {

    @Inject(method = "getCurrentItemAttackStrengthDelay", at = @At("RETURN"), cancellable = true)
    private void terrariadamage$modifyAttackSpeedDelay(CallbackInfoReturnable<Float> cir) {
        Player player = (Player) (Object) this;
        var attribute = TDAttributes.ATTACK_SPEED_BONUS.get();
        if (player.getAttributes().hasAttribute(attribute)) {
            double multiplier = player.getAttributeValue(attribute);
            if (multiplier != 1.0) {
                cir.setReturnValue(cir.getReturnValue() / (float) multiplier);
            }
        }
    }
}
