package com.ssrcamerafixes.mixin;

import com.ssrcamerafixes.compat.CombatRollHelper;
import com.ssrcamerafixes.compat.ShoulderSurfingHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Combat Roll's Minecraft mixin is priority 449; lower makes this TAIL hook run right before its roll check
@Mixin(value = Minecraft.class, priority = 400)
public abstract class MixinCombatRollDirection {

    private static float ssrcamerafixes$savedYRot = Float.NaN;
    private static float ssrcamerafixes$swappedYRot = Float.NaN;

    // swapping for all of handleKeybinds also turned item use and attacks, so only cover the roll itself
    @Inject(method = "handleKeybinds", at = @At("TAIL"))
    private void ssrcamerafixes$beforeRoll(CallbackInfo ci) {
        if (!CombatRollHelper.isRollKeyDown()) return;
        if (!ShoulderSurfingHelper.isShoulderSurfingActive()) return;

        LocalPlayer player = ((Minecraft) (Object) this).player;
        if (player == null) return;

        ssrcamerafixes$savedYRot = player.getYRot();
        ssrcamerafixes$swappedYRot = player.yBodyRot;
        player.setYRot(player.yBodyRot);
    }

    @Inject(
        method = "tick",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/Minecraft;handleKeybinds()V",
            shift = At.Shift.AFTER
        )
    )
    private void ssrcamerafixes$afterHandleKeybinds(CallbackInfo ci) {
        float saved = ssrcamerafixes$savedYRot;
        float swapped = ssrcamerafixes$swappedYRot;
        ssrcamerafixes$savedYRot = Float.NaN;
        ssrcamerafixes$swappedYRot = Float.NaN;
        if (Float.isNaN(saved)) return;

        LocalPlayer player = ((Minecraft) (Object) this).player;
        if (player == null) return;

        if (player.getYRot() != swapped) return;

        player.setYRot(saved);
    }
}
