package com.boundless.hero.nobara.technique;

import com.boundless.ability.Ability;
import com.boundless.hero.nobara.technique.abilities.HairpinAbility;
import com.boundless.hero.nobara.technique.abilities.ResonanceAbility;
import com.boundless.hero.nobara.technique.abilities.NailThrowAbility;
import com.boundless.hero.nobara.technique.abilities.TripleNailThrowAbility;
import com.boundless.registry.AbilityRegistry;

public class StrawdollTechnique {
    public static final Ability HAIRPIN = AbilityRegistry.register(new HairpinAbility());
    public static final Ability RESONANCE = AbilityRegistry.register(new ResonanceAbility());
    public static final Ability THROW_NAIL = AbilityRegistry.register(new NailThrowAbility());
    public static final Ability TRIPLE_NAIL_THROW = AbilityRegistry.register(new TripleNailThrowAbility());
}