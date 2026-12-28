package com.boundless.hero.finger_bearer.technique;

import com.boundless.ability.Ability;
import com.boundless.hero.finger_bearer.technique.abilities.CursedEnergyArrowAbility;
import com.boundless.hero.finger_bearer.technique.abilities.CursedEnergyBlastAbility;
import com.boundless.hero.finger_bearer.technique.abilities.CursedStrikeAbility;
import com.boundless.hero.nobara.technique.abilities.HairpinAbility;
import com.boundless.hero.nobara.technique.abilities.NailThrowAbility;
import com.boundless.hero.nobara.technique.abilities.ResonanceAbility;
import com.boundless.hero.nobara.technique.abilities.TripleNailThrowAbility;
import com.boundless.registry.AbilityRegistry;

public class FingerBearerTechnique {
    public static final Ability CURSED_ENERGY_ARROW = AbilityRegistry.register(new CursedEnergyArrowAbility());
    public static final Ability CURSED_ENERGY_BLAST = AbilityRegistry.register(new CursedEnergyBlastAbility());
    public static final Ability CURSED_STRIKE = AbilityRegistry.register(new CursedStrikeAbility());
}