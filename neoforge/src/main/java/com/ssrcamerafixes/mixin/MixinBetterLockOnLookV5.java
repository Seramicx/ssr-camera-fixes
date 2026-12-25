package com.ssrcamerafixes.mixin;

import com.github.exopandora.shouldersurfing.client.ShoulderSurfing;
import com.ssrcamerafixes.compat.EpicFightHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(value = ShoulderSurfing.class, remap = false)
public abstract class MixinBetterLockOnLookV5 {

    @Inject(method = "lookAtCrosshairTargetInternal", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private void ssrcamerafixes$keepFacingTarget(CallbackInfo ci) {
        if (EpicFightHelper.isLockOnTargeting()) ci.cancel();
    }
}
