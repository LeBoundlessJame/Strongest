package com.boundless.hero.api;

import com.boundless.BoundlessAPI;
import com.boundless.mechanics.CursedEnergyManager;
import com.boundless.mechanics.HealthManager;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.registry.HeroRegistry;
import com.boundless.util.HeroUtils;
import com.boundless.util.RegistryUtils;
import lombok.Getter;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;

public abstract class Hero {
    @Getter
    ArrayList<Item> armorSet;
    @Getter
    public HeroData heroData;

    public void registerHero() {
        this.armorSet = RegistryUtils.registerHero(this);

        HeroRegistry.HEROES.add(this);
        BoundlessAPI.LOGGER.info("Registered {}", this.heroData.getName());
    }

    public static void heroSprintHandler(PlayerEntity player) {
        ItemStack heroStack = HeroUtils.getHeroStack(player);
        if (player.isSprinting()) {
            heroStack.set(DataComponentRegistry.SPRINT_TICKS, heroStack.getOrDefault(DataComponentRegistry.SPRINT_TICKS, 0) + 1);
        } else {
            heroStack.set(DataComponentRegistry.SPRINT_TICKS, 0);
        }
    }

    public static void onHeroTick(PlayerEntity player) {
        CursedEnergyManager.regenCursedEnergyTick(player);
        HealthManager.regenCursedEnergyTick(player);
    }
}
