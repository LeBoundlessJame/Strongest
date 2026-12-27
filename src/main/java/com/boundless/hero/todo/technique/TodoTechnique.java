package com.boundless.hero.todo.technique;

import com.boundless.ability.Ability;
import com.boundless.combat.CombatAbilities;
import com.boundless.hero.todo.technique.abilities.*;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.registry.AbilityRegistry;
import com.boundless.util.ComponentUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;

public class TodoTechnique {
    public static final Ability BOOGIE_WOOGIE = AbilityRegistry.register(new BoogieWoogieAbility());
    public static final Ability SUPLEX = AbilityRegistry.register(new SuplexAbility());
    public static final Ability BOOGIE_WOOGIE_SWAP_TWO = AbilityRegistry.register(new SwapTwoAbility());
    public static final Ability SELECT_PRIMARY_TARGET = AbilityRegistry.register(new SelectTargetAbility(SelectTargetAbility.Target.PRIMARY));
    public static final Ability SELECT_SECONDARY_TARGET = AbilityRegistry.register(new SelectTargetAbility(SelectTargetAbility.Target.SECONDARY));
    public static final Ability SELECT_TARGET_MENU = AbilityRegistry.register(new SelectTargetMenu());

    public static Identifier getSwapEnabled(PlayerEntity player) {
        if (menuOpen(player)) return BOOGIE_WOOGIE_SWAP_TWO.getId();
        return SUPLEX.getId();
    }

    public static Identifier getLeftClickAbility(PlayerEntity player) {
        if (menuOpen(player)) return SELECT_PRIMARY_TARGET.getId();
        return CombatAbilities.PUNCH.getId();
    }

    public static Identifier getRightClickAbility(PlayerEntity player) {
        if (menuOpen(player)) return SELECT_SECONDARY_TARGET.getId();
        return CombatAbilities.ROUNDHOUSE_KICK.getId();
    }

    private static boolean menuOpen(PlayerEntity player) {
        return ComponentUtils.getOr(player, DataComponentRegistry.MENU_TOGGLE, false);
    }
}
