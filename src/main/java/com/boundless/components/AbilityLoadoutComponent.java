package com.boundless.components;


import com.mojang.serialization.Codec;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.Set;

public record AbilityLoadoutComponent(Set<Identifier> abilities) {
    private static final Codec<Set<Identifier>> ABILITY_SET_CODEC =
            Identifier.CODEC.listOf().xmap(Set::copyOf, List::copyOf);

    public static final Codec<AbilityLoadoutComponent> CODEC = ABILITY_SET_CODEC.xmap(AbilityLoadoutComponent::new, AbilityLoadoutComponent::abilities);
}
