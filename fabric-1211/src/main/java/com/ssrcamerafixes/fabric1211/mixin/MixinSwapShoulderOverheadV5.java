package com.ssrcamerafixes.fabric1211.mixin;

import com.github.exopandora.shouldersurfing.client.ShoulderSurfing;
import com.ssrcamerafixes.compat.OverheadView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(value = ShoulderSurfing.class, remap = false)
public abstract class MixinSwapShoulderOverheadV5 {

    @Inject(method = "swapShoulder", at = @At("HEAD"), cancellable = true, remap = false)
    private void ssrcamerafixes$addOverhead(CallbackInfo ci) {
        if (OverheadView.INSTANCE.enterAfterLeft()) ci.cancel();
    }
}
