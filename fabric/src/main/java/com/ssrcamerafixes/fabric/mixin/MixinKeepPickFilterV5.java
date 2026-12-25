package com.ssrcamerafixes.fabric.mixin;

import com.ssrcamerafixes.fabric.compat.PickFilterHelper;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Predicate;

// SSR's redirect drops the filter other mods change here (Saint's Dragons skips its hitbox parts), so run after them
@Mixin(value = GameRenderer.class, priority = 1500)
public abstract class MixinKeepPickFilterV5 {

    @ModifyArg(method = "pick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/ProjectileUtil;getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;"), index = 4, require = 0)
    private Predicate<Entity> ssrcamerafixes$saveFilter(Predicate<Entity> filter) {
        PickFilterHelper.activeFilter = filter;
        return filter;
    }

    @Inject(method = "pick", at = @At("RETURN"), require = 0)
    private void ssrcamerafixes$clearFilter(float partialTick, CallbackInfo ci) {
        PickFilterHelper.activeFilter = null;
    }
}
