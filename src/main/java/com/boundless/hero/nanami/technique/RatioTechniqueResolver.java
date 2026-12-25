package com.boundless.hero.nanami.technique;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;

public class RatioTechniqueResolver {
    public static Identifier getOvertimeAbility(PlayerEntity player) {
        long time = player.getWorld().getTimeOfDay() % 24000;
        boolean isWorkingHours = time >= 3000 && time <= 11000;
        return isWorkingHours ? null : RatioTechnique.OVERTIME.getId();
    }
}
