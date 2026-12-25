package com.boundless.hero.inumaki.technique;

import com.boundless.ability.Ability;
import com.boundless.registry.AbilityRegistry;

public class CursedSpeechTechnique {
    public static final Ability DONT_MOVE = AbilityRegistry.register(new DontMoveAbility());
    public static final Ability BLAST_AWAY = AbilityRegistry.register(new BlastAwayAbility());
    public static final Ability EXPLODE = AbilityRegistry.register(new ExplodeAbility());
}
