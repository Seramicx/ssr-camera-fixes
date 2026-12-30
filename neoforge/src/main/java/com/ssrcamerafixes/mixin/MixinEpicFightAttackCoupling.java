package com.ssrcamerafixes.mixin;

import com.ssrcamerafixes.compat.EpicFightHelper;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "yesman.epicfight.compat.shouldersurfing.ShoulderSurfingCompat$CameraCouplingOnAttack", remap = false)
public abstract class MixinEpicFightAttackCoupling {

    @Inject(method = "isForcingCameraCoupling", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private void ssrcamerafixes$ignoreMenuClicks(Minecraft minecraft, CallbackInfoReturnable<Boolean> cir) {
        if (!EpicFightHelper.isAttackKeyActive()) cir.setReturnValue(false);
    }
}
