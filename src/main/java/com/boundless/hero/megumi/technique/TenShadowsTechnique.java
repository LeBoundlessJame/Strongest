package com.boundless.hero.megumi.technique;

import com.boundless.ability.Ability;
import com.boundless.ability.generic.SummonShikigamiAbility;
import com.boundless.hero.megumi.technique.abilities.GamaGrappleAbility;
import com.boundless.hero.megumi.technique.abilities.GamaPullAbility;
import com.boundless.hero.megumi.technique.abilities.ShikigamiOrderAbility;
import com.boundless.hero.megumi.technique.abilities.ShikigamiOrdersMenuAbility;
import com.boundless.registry.EntityRegistry;
import com.boundless.registry.AbilityRegistry;

public class TenShadowsTechnique {
    public static final Ability KURO = AbilityRegistry.register(new SummonShikigamiAbility(EntityRegistry.DIVINE_DOG_KURO, 200, 5));
    public static final Ability SHIRO = AbilityRegistry.register(new SummonShikigamiAbility(EntityRegistry.DIVINE_DOG_SHIRO, 200, 5));
    public static final Ability GAMA = AbilityRegistry.register(new SummonShikigamiAbility(EntityRegistry.GAMA, 300, 5));
    public static final Ability GAMA_GRAPPLE = AbilityRegistry.register(new GamaGrappleAbility());
    public static final Ability GAMA_PULL = AbilityRegistry.register(new GamaPullAbility());
    public static final Ability TOGGLE_SHIKIGAMI_ORDERS_MENU = AbilityRegistry.register(new ShikigamiOrdersMenuAbility());
    public static final Ability SHIKIGAMI_ORDER_LEFT = AbilityRegistry.register(new ShikigamiOrderAbility("L"));
    public static final Ability SHIKIGAMI_ORDER_RIGHT = AbilityRegistry.register(new ShikigamiOrderAbility("R"));
}
