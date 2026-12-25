package com.boundless.combat;

import com.boundless.ability.Ability;
import com.boundless.ability.generic.KickAbility;
import com.boundless.ability.generic.PunchAbility;
import com.boundless.hero.yuji.technique.abilities.DropkickAbility;
import com.boundless.registry.AbilityRegistry;

public class CombatAbilities {
    public static final Ability PUNCH = AbilityRegistry.register(new PunchAbility());
    public static final Ability ROUNDHOUSE_KICK = AbilityRegistry.register(new KickAbility());
    public static final Ability DROPKICK = AbilityRegistry.register(new DropkickAbility());
    public static void initialize() {}
}
