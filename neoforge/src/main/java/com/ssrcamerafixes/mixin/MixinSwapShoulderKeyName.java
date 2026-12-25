package com.ssrcamerafixes.mixin;

import net.minecraft.client.resources.language.ClientLanguage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.Map;

@Mixin(ClientLanguage.class)
public abstract class MixinSwapShoulderKeyName {

    // A lang file of our own loses to SSR's on Forge
    @ModifyArg(method = "loadFrom", at = @At(value = "INVOKE", target = "Lcom/google/common/collect/ImmutableMap;copyOf(Ljava/util/Map;)Lcom/google/common/collect/ImmutableMap;", ordinal = 0, remap = false), require = 0)
    private static Map<String, String> ssrcamerafixes$nameOverhead(Map<String, String> translations) {
        translations.computeIfPresent("key.shouldersurfing.swap_shoulder", (key, name) -> name + " (+ Overhead)");
        return translations;
    }
}
