package com.ssrcamerafixes.compat;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.lang.reflect.Method;

public final class BetterLockOnHelper {

    private static final String SSR_4_MIXIN = "net/shelmarow/betterlockon/compat/mixins/ShoulderSurfingImplMixin.class";
    private static final String SSR_4_CLASS = "com/github/exopandora/shouldersurfing/client/ShoulderSurfingImpl.class";

    private static boolean resolved;
    private static Method getCameraPos;
    private static ModConfigSpec.BooleanValue dynamicCamera;
    private static ModConfigSpec.DoubleValue pitchOffset;
    private static ModConfigSpec.DoubleValue lowestPitch;
    private static ModConfigSpec.DoubleValue highestPitch;

    private BetterLockOnHelper() {}

    // Better Lock On up to 2.0.8 is written for SSR 4 and stops the game from starting with SSR 5
    public static boolean needsSsr5Port() {
        ClassLoader loader = BetterLockOnHelper.class.getClassLoader();
        return loader.getResource(SSR_4_MIXIN) != null && loader.getResource(SSR_4_CLASS) == null;
    }

    private static void resolve() {
        if (resolved) return;
        resolved = true;
        if (!needsSsr5Port()) return;
        try {
            Class<?> config = Class.forName("net.shelmarow.betterlockon.config.LockOnConfig");
            dynamicCamera = (ModConfigSpec.BooleanValue) config.getField("ENABLE_DYNAMIC_CAMERA").get(null);
            pitchOffset = (ModConfigSpec.DoubleValue) config.getField("PITCH_OFFSET").get(null);
            // the two names are swapped in Better Lock On
            lowestPitch = (ModConfigSpec.DoubleValue) config.getField("MAX_PITCH").get(null);
            highestPitch = (ModConfigSpec.DoubleValue) config.getField("MIN_PITCH").get(null);
            getCameraPos = Class.forName("net.shelmarow.betterlockon.client.control.BLOCameraSetting").getMethod("getCameraPos", float.class);
        } catch (ReflectiveOperationException e) {
            getCameraPos = null;
        }
    }

    public static Vec3 addDynamicCamera(Vec3 offset) {
        resolve();
        if (getCameraPos == null || !dynamicCamera.get()) return offset;
        try {
            Vec3 pos = (Vec3) getCameraPos.invoke(null, Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true));
            return offset.add(0.0, pos.y, Math.sqrt(pos.x * pos.x + pos.z * pos.z));
        } catch (ReflectiveOperationException e) {
            return offset;
        }
    }

    public static float lockOnPitch(float cameraPitch) {
        resolve();
        if (getCameraPos == null) return cameraPitch;
        return Mth.clamp(cameraPitch + pitchOffset.get().floatValue(), lowestPitch.get().floatValue(), highestPitch.get().floatValue());
    }
}
