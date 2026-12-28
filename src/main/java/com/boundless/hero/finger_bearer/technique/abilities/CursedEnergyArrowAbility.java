package com.boundless.hero.finger_bearer.technique.abilities;

import com.boundless.BoundlessAPI;
import com.boundless.ability.Ability;
import com.boundless.entity.ability.CursedEnergyArrowEntity;
import com.boundless.hero.finger_bearer.FingerBearer;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.util.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public class CursedEnergyArrowAbility extends Ability {
    @Override
    public void activate(LivingEntity user) {
        ComponentUtils.incrementInt(DataComponentRegistry.ATTACK_COUNT, user, 1);
        int attackCount = HeroUtils.getHeroStack(user).getOrDefault(DataComponentRegistry.ATTACK_COUNT, 0);
        ServerAnimationUtils.playSyncedAnimation(user, BoundlessAPI.id("dismantle_1"), 1.5f, attackCount % 2 == 0, true, true);

        TickScheduler.schedule(user.getWorld(), 1, () -> {
            CursedEnergyArrowEntity arrow = new CursedEnergyArrowEntity(user, user.getWorld());
            arrow.setVelocity(user.getRotationVector().multiply(4));
            arrow.setPosition(user.getPos().add(user.getRotationVector().multiply(2).x, user.getHeight() / 1.5, user.getRotationVector().multiply(2).z));
            arrow.setNoGravity(true);
            arrow.setPitch(user.getPitch());
            arrow.setYaw(user.getYaw());
            EffekUtils.playBoundRotatedEffect(BoundlessAPI.id("cursed_energy_arrow"), arrow, new Vec3d(0.5, 0.5, 0.5), new Vec3d(user.getPitch(), user.getYaw() * -1, 0));
            user.getWorld().spawnEntity(arrow);
        });
    }

    public long getCooldown(LivingEntity user) {
        return FingerBearer.CONFIG.cooldownConfig.cursedEnergyArrow.get();
    }

    public int getCost(LivingEntity user) {
        return FingerBearer.CONFIG.costConfig.cursedEnergyArrow.get();
    }

    public Text getDisplayText(LivingEntity userEntity) {
        return Text.of("Cursed Energy Arrow");
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("cursed_energy_arrow");
    }
}
