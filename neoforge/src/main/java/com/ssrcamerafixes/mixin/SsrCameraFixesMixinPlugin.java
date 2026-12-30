package com.ssrcamerafixes.mixin;

import com.ssrcamerafixes.compat.BetterLockOnHelper;
import com.ssrcamerafixes.compat.CompatSwitches;
import com.ssrcamerafixes.compat.SableGuard;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class SsrCameraFixesMixinPlugin implements IMixinConfigPlugin {

    private boolean hasEpicFight = false;
    private boolean hasTacz = false;
    private boolean hasRadialAggro = false;
    private boolean hasFocus = false;
    private boolean hasConfluence = false;
    private boolean hasIronsSpells = false;
    private boolean hasScorchedGuns = false;
    private boolean hasSuperbWarfare = false;
    private boolean hasJeg = false;
    private boolean hasBetterMountSteering = false;
    private boolean hasSsrV5 = false;
    private boolean hasOldBetterLockOn = false;

    @Override
    public void onLoad(String mixinPackage) {
        ClassLoader loader = this.getClass().getClassLoader();
        hasSsrV5 = loader.getResource("com/github/exopandora/shouldersurfing/api/event/IEventBus.class") != null;
        hasEpicFight = loader.getResource("yesman/epicfight/api/client/camera/EpicFightCameraAPI.class") != null;
        hasTacz = loader.getResource("com/tacz/guns/compat/shouldersurfing/ShoulderSurfingPlugin.class") != null;
        hasRadialAggro = loader.getResource("com/mrbysco/radialaggroindicator/client/HudHandler.class") != null;
        hasFocus = loader.getResource("com/jvn/focus/client/hud/VanillaCrosshairSuppressor.class") != null;
        hasConfluence = loader.getResource("org/confluence/mod/common/item/mana/ManaStaffItem.class") != null
                || loader.getResource("org/confluence/mod/common/item/gun/BaseGun.class") != null;
        hasIronsSpells = loader.getResource("io/redspace/ironsspellbooks/player/ClientMagicData.class") != null;
        hasScorchedGuns = loader.getResource("top/ribs/scguns/client/handler/ShootingHandler.class") != null;
        hasSuperbWarfare = loader.getResource("com/atsuishio/superbwarfare/event/ClientEventHandler.class") != null;
        hasJeg = loader.getResource("ttv/migami/jeg/network/NetworkHandler.class") != null;
        hasBetterMountSteering = loader.getResource("com/bettermountsteering/handler/MountSteeringHandler.class") != null;
        hasOldBetterLockOn = BetterLockOnHelper.needsSsr5Port();
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (!CompatSwitches.mixinEnabled(mixinClassName)) return false;
        boolean versionOk = true;
        if (mixinClassName.endsWith("V5")) {
            versionOk = hasSsrV5;
        } else if (mixinClassName.endsWith("V4")) {
            versionOk = !hasSsrV5;
        }
        return versionOk && appliesForDependencies(mixinClassName);
    }

    private boolean appliesForDependencies(String mixinClassName) {
        if (mixinClassName.contains("MixinDisableEpicFightSsrLockOnTick") || mixinClassName.contains("MixinForceSsrOffsetDuringLockOn") || mixinClassName.contains("MixinEpicFightForwardRotation") || mixinClassName.contains("MixinEpicFightModelYRotSnap") || mixinClassName.contains("MixinEpicFightLockOnFacing") || mixinClassName.contains("MixinEpicFightAttackCoupling") || mixinClassName.contains("MixinPhantomAscentForwardRoll") || mixinClassName.contains("MixinSyncLockOnCamera") || mixinClassName.contains("MixinSsrDodgeDirection") || mixinClassName.contains("MixinSsrAttackDirection")) {
            return hasEpicFight;
        }
        if (mixinClassName.contains("MixinTaczGunHoldDecouple")) {
            return hasTacz;
        }
        if (mixinClassName.contains("MixinRadialAggroCameraYaw")) {
            return hasRadialAggro;
        }
        if (mixinClassName.contains("MixinFocusKeepCrosshairForSsr") || mixinClassName.contains("MixinFocusPickOnlyWhenLockedOn")) {
            return hasFocus;
        }
        if (mixinClassName.contains("MixinConfluenceWandFaceCamera") || mixinClassName.contains("MixinConfluenceGunFaceCamera")) {
            return hasConfluence;
        }
        if (mixinClassName.contains("MixinIronsInstantCastFaceCamera") || mixinClassName.contains("MixinIronsCastPacketFaceCamera") || mixinClassName.contains("MixinIronsQuickCastPacketFaceCamera")) {
            return hasIronsSpells;
        }
        if (mixinClassName.contains("MixinScorchedGunsFaceCamera")) {
            return hasScorchedGuns;
        }
        if (mixinClassName.contains("MixinSuperbWarfareGunFaceCamera")) {
            return hasSuperbWarfare;
        }
        if (mixinClassName.contains("MixinJegGunFaceCamera") || mixinClassName.contains("MixinJegCrosshairInShoulder")) {
            return hasJeg;
        }
        if (mixinClassName.contains("MixinSsrSuppressFollowDuringMountRotate") || mixinClassName.contains("MixinSsrSuppressTurnSnapback")) {
            return hasBetterMountSteering;
        }
        if (mixinClassName.contains("MixinBetterLockOn")) {
            return hasOldBetterLockOn;
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        if (mixinClassName.endsWith("MixinSableCameraPerspectiveOf")) SableGuard.perspectiveGuard = true;
        if (mixinClassName.endsWith("MixinBetterLockOnSsrNames")) useSsr5Names(targetClass);
    }

    private static void useSsr5Names(ClassNode targetClass) {
        ClassNode renamed = new ClassNode();
        targetClass.accept(new ClassRemapper(renamed, new SimpleRemapper(Map.of(
                "com/github/exopandora/shouldersurfing/client/ShoulderSurfingImpl", "com/github/exopandora/shouldersurfing/client/ShoulderSurfing",
                "com/github/exopandora/shouldersurfing/api/model/Perspective", "com/github/exopandora/shouldersurfing/api/client/Perspective"))));
        targetClass.methods = renamed.methods;
    }
}
