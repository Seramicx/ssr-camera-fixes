package com.ssrcamerafixes.mixin;

import com.github.exopandora.shouldersurfing.client.InputHandler;
import com.github.exopandora.shouldersurfing.client.ShoulderSurfing;
import com.ssrcamerafixes.compat.CombatFocusHelper;
import com.ssrcamerafixes.compat.OverheadView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(value = ShoulderSurfing.class, remap = false)
public abstract class MixinSwapShoulderOverheadV5 {

    // Combat Focus can share the key, and locking on shouldn't move the camera to another shoulder
    @Inject(method = "swapShoulder", at = @At("HEAD"), cancellable = true, remap = false)
    private void ssrcamerafixes$addOverhead(CallbackInfo ci) {
        if (CombatFocusHelper.isLockKey(InputHandler.SWAP_SHOULDER) || OverheadView.INSTANCE.enterAfterLeft()) ci.cancel();
    }
}
