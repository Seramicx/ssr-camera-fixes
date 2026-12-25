package com.ssrcamerafixes.fabric.compat;

import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public final class PickFilterHelper {

    @Nullable public static Predicate<Entity> activeFilter;

    private PickFilterHelper() {}
}
