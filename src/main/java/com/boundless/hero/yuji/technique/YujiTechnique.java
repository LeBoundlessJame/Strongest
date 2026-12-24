package com.boundless.hero.yuji.technique;

import com.boundless.ability.Ability;
import com.boundless.combat.CombatAbilities;
import com.boundless.hero.yuji.technique.abilities.BarrageComboAbility;
import com.boundless.hero.yuji.technique.abilities.DivergentFistAbility;
import com.boundless.hero.yuji.technique.abilities.ManjiKickAbility;
import com.boundless.registry.AbilityRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;

public class YujiTechnique {
    public static final Ability DIVERGENT_FIST = AbilityRegistry.register(new DivergentFistAbility());
    public static final Ability MANJI_KICK = AbilityRegistry.register(new ManjiKickAbility());
    public static final Ability BARRAGE_COMBO = AbilityRegistry.register(new BarrageComboAbility());

    public static Identifier kickAbilityResolver(PlayerEntity player) {
        return player.isOnGround() ? MANJI_KICK.getId() : CombatAbilities.DROPKICK.getId();
    }
}
