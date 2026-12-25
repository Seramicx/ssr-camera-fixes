package com.ssrcamerafixes.mixin;

import com.github.exopandora.shouldersurfing.client.ShoulderSurfingCamera;
import com.ssrcamerafixes.compat.BetterLockOnHelper;
import com.ssrcamerafixes.compat.EpicFightHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(value = ShoulderSurfingCamera.class, remap = false)
public abstract class MixinBetterLockOnPitchV5 {

    @Inject(method = "tick", at = @At("HEAD"), require = 0, remap = false)
    private void ssrcamerafixes$applyLockOnPitch(CallbackInfo ci) {
        if (EpicFightHelper.isLockOnTargeting()) {
            ((ShoulderSurfingCamera) (Object) this).setXRot(BetterLockOnHelper.lockOnPitch(EpicFightHelper.getLockOnXRot(1.0F)));
        }
    }
}
