package com.boundless.hero.inumaki.technique;

import com.boundless.BoundlessAPI;
import com.boundless.util.CombatUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class DontMoveAbility extends CursedSpeechAbility {
    @Override
    public void cursedSpeechEffect(LivingEntity user, LivingEntity target) {
        CombatUtils.slow(target, 80, 255);
    }

    @Override
    public long getCooldown(LivingEntity user) {
        return 400;
    }

    @Override
    public int getCost(LivingEntity user) {
        return 1000;
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("dont_move");
    }

    @Override
    public Text getDisplayText(LivingEntity user) {
        return Text.of("Say 'Don't move'");
    }
}
