package com.boundless.registry;

import com.boundless.ability.Ability;
import com.boundless.combat.CombatAbilities;
import net.minecraft.util.Identifier;

import java.util.HashMap;

public class AbilityRegistry {
    private static HashMap<Identifier, Ability> ABILITIES = new HashMap<>();

    public static void initialize() {
        CombatAbilities.initialize();
    }

    public static <T extends Ability> T register(T ability) {
        ABILITIES.put(ability.getId(), ability);
        return ability;
    }

    public static Ability getAbilityFromID(Identifier abilityID) {
        return ABILITIES.get(abilityID);
    }
}
