package com.boundless.hero.finger_bearer.technique.components;

import com.boundless.registry.DataComponentRegistry;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;

public class FingerBearerComponents {
    public static ComponentType<Boolean> CURSED_STRIKE_ACTIVE = DataComponentRegistry.registerComponent("cursed_strike_active", builder -> ComponentType.<Boolean>builder().codec(Codec.BOOL));
    public static void initialize(){}
}
