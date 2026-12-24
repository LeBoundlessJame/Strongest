package com.boundless.hero.sukuna.technique;

import com.boundless.ability.Ability;
import com.boundless.hero.sukuna.technique.abilities.*;
import com.boundless.registry.AbilityRegistry;

public class SukunaTechnique {
    public static final Ability DISMANTLE = AbilityRegistry.register(new DismantleAbility());
    public static final Ability CLEAVE = AbilityRegistry.register(new CleaveAbility());
    public static final Ability OPEN = AbilityRegistry.register(new OpenAbility());
    public static final Ability MALEVOLENT_SHRINE = AbilityRegistry.register(new MalevolentShrineAbility());
}
