package com.boundless.combat.attack_modifiers;

import com.boundless.combat.AttackModifier;
import com.boundless.combat.Hit;
import com.boundless.hero.finger_bearer.FingerBearer;
import com.boundless.hero.finger_bearer.technique.components.FingerBearerComponents;
import com.boundless.registry.StatusEffectRegistry;
import com.boundless.util.ComponentUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class CursedStrikeModifier implements AttackModifier {
    @Override
    public boolean shouldTrigger(LivingEntity user) {
        return ComponentUtils.getOr(user, FingerBearerComponents.CURSED_STRIKE_ACTIVE, false);
    }

    @Override
    public void apply(Hit hit) {
        hit.multiplyDamage(FingerBearer.CONFIG.damageConfig.cursedStrikeMultiplier.get());
        hit.getTarget().addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 40, 1, false, false, true));
        hit.getTarget().addStatusEffect(new StatusEffectInstance(StatusEffectRegistry.BLEED, 20, 2, false, false, true));
    }

    @Override
    public void postTrigger(LivingEntity user) {
        ComponentUtils.set(user, FingerBearerComponents.CURSED_STRIKE_ACTIVE, false);
    }
}
