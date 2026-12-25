package com.ssrcamerafixes.compat;

import com.bawnorton.mixinsquared.api.MixinCanceller;

import java.util.List;

public class BetterLockOnMixinCanceller implements MixinCanceller {

    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        return switch (mixinClassName) {
            case "net.shelmarow.betterlockon.compat.mixins.ClientEventHandlerMixin",
                 "net.shelmarow.betterlockon.compat.mixins.ShoulderSurfingCameraMixin",
                 "net.shelmarow.betterlockon.compat.mixins.ShoulderSurfingImplMixin" -> BetterLockOnHelper.needsSsr5Port();
            default -> false;
        };
    }
}
