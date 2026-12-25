package com.ssrcamerafixes.mixin;

import com.github.exopandora.shouldersurfing.client.ShoulderSurfing;
import com.ssrcamerafixes.compat.EpicFightHelper;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// SSR turns the player to the camera or the crosshair in the same tick the lock-on turns them to the target
@Pseudo
@Mixin(value = ShoulderSurfing.class, remap = false)
public abstract class MixinEpicFightLockOnFacingV5 {

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lcom/github/exopandora/shouldersurfing/client/ShoulderSurfing;isLookFollowingCrosshairTarget()Z"), require = 0, remap = false)
    private boolean ssrcamerafixes$skipCrosshairTurn(ShoulderSurfing instance) {
        return instance.isLookFollowingCrosshairTarget() && !EpicFightHelper.isLockOnTargeting();
    }

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;setXRot(F)V", remap = true), require = 0, remap = false)
    private void ssrcamerafixes$keepLockOnPitch(LocalPlayer player, float xRot) {
        if (!EpicFightHelper.isLockOnTargeting()) player.setXRot(xRot);
    }

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;setYRot(F)V", remap = true), require = 0, remap = false)
    private void ssrcamerafixes$keepLockOnYaw(LocalPlayer player, float yRot) {
        if (!EpicFightHelper.isLockOnTargeting()) player.setYRot(yRot);
    }
}
