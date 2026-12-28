package com.boundless.hero.finger_bearer.technique.abilities;

import com.boundless.BoundlessAPI;
import com.boundless.ability.Ability;
import com.boundless.hero.finger_bearer.FingerBearer;
import com.boundless.hero.finger_bearer.technique.components.FingerBearerComponents;
import com.boundless.util.ComponentUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CursedStrikeAbility extends Ability {
    @Override
    public void activate(LivingEntity user) {
        ComponentUtils.set(user, FingerBearerComponents.CURSED_STRIKE_ACTIVE, true);
    }

    public long getCooldown(LivingEntity user) {
        return FingerBearer.CONFIG.cooldownConfig.cursedStrike.get();
    }

    public int getCost(LivingEntity user) {
        return FingerBearer.CONFIG.costConfig.cursedStrike.get();
    }

    public Text getDisplayText(LivingEntity userEntity) {
        return Text.of("Cursed Strike");
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("cursed_strike");
    }
}
