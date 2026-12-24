package com.boundless.util;

import com.boundless.hero.api.HeroArmor;
import com.boundless.hero.api.HeroData;
import com.boundless.loadouts.AbilityLoadout;
import com.boundless.registry.DataComponentRegistry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

public class HeroUtils {
    public static boolean isHero(LivingEntity user) {
        return getHeroStack(user).getItem() instanceof HeroArmor;
    }

    public static ItemStack getHeroStack(LivingEntity user) {
        return user.getEquippedStack(EquipmentSlot.CHEST);
    }

    public static HeroData getHeroData(LivingEntity user) {
        if (!isHero(user)) return null;
        HeroArmor heroArmor = (HeroArmor) user.getEquippedStack(EquipmentSlot.CHEST).getItem();
        return heroArmor.getHeroData();
    }

    public static AbilityLoadout getAbilityLoadout(LivingEntity user) {
        HeroData heroData = HeroUtils.getHeroData(user);
        if (heroData == null) return null;
        return heroData.getDefaultAbilityLoadout();
    }

    public static boolean combatModeEnabled(LivingEntity user) {
        return HeroUtils.getHeroStack(user).getOrDefault(DataComponentRegistry.COMBAT_MODE_ENABLED, false);
    }
}
