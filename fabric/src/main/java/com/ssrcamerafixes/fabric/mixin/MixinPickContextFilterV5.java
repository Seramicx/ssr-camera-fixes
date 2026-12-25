package com.ssrcamerafixes.fabric.mixin;

import com.github.exopandora.shouldersurfing.api.client.world.phys.PickContext;
import com.ssrcamerafixes.fabric.compat.PickFilterHelper;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Pseudo
@Mixin(value = PickContext.class, remap = false)
public abstract class MixinPickContextFilterV5 {

    @Inject(method = "entityFilter", at = @At("RETURN"), cancellable = true, require = 0, remap = false)
    private void ssrcamerafixes$applyFilter(CallbackInfoReturnable<Predicate<Entity>> cir) {
        if (PickFilterHelper.activeFilter != null) {
            cir.setReturnValue(cir.getReturnValue().and(PickFilterHelper.activeFilter));
        }
    }
}
