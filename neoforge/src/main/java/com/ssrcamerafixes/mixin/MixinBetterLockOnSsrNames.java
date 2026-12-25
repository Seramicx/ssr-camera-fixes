package com.ssrcamerafixes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

// Empty on purpose: the mixin plugin swaps the SSR 4 class names in these two for the SSR 5 ones
@Pseudo
@Mixin(targets = {
        "net.shelmarow.betterlockon.compat.HandlerShoulderSurfingCompat",
        "net.shelmarow.betterlockon.client.control.LockOnControl"
}, remap = false)
public abstract class MixinBetterLockOnSsrNames {
}
