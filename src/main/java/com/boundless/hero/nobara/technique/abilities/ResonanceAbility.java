package com.boundless.hero.nobara.technique.abilities;


import com.boundless.BoundlessAPI;
import com.boundless.ability.Ability;
import com.boundless.hero.nobara.Nobara;
import com.boundless.hero.nobara.technique.components.ResonanceData;
import com.boundless.hero.nobara.technique.components.StrawdollComponents;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.registry.SoundRegistry;
import com.boundless.registry.StatusEffectRegistry;
import com.boundless.util.TickScheduler;
import com.boundless.util.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public class ResonanceAbility extends Ability {
    @Override
    public void activate(LivingEntity user) {
        ComponentUtils.incrementInt(DataComponentRegistry.ATTACK_COUNT, user, 1);
        int attackCount = HeroUtils.getHeroStack(user).getOrDefault(DataComponentRegistry.ATTACK_COUNT, 0);
        ServerAnimationUtils.playSyncedAnimation(user, BoundlessAPI.id("dismantle_1"), 1.5f, attackCount % 2 == 0, true, true);

        TickScheduler.schedule(user.getWorld(), 10, () -> {
            Map<UUID, ResonanceData> resonanceTracker = ComponentUtils.getOr(user, StrawdollComponents.RESONANCE_TRACKER, new HashMap<>());
            resonanceTracker = new HashMap<>(resonanceTracker);

            Iterator<Map.Entry<UUID, ResonanceData>> iterator = resonanceTracker.entrySet().iterator();

            while (iterator.hasNext()) {
                Map.Entry<UUID, ResonanceData> entry = iterator.next();
                ResonanceData data = entry.getValue();

                if (data.isExpired(user.getWorld().getTime())) {
                    iterator.remove();
                } else if (data.isResonanceReady() && user.getWorld() instanceof ServerWorld world) {
                    Entity target = world.getEntity(entry.getKey());
                    if (target instanceof LivingEntity livingEntity) {
                        SoundUtils.playSound(user, SoundRegistry.RATIO_IMPACT_2, 20, 21);
                        SoundUtils.playSound(user, SoundRegistry.RATIO_IMPACT_1, 10, 11);

                        livingEntity.damage(target.getDamageSources().mobAttack(user), getResonanceDamage(livingEntity));

                        user.addStatusEffect(new StatusEffectInstance(StatusEffectRegistry.INVERT, 3, 0, true, false, false));
                        // TODO: FIX ASAP CameraUtils.playCameraShake(user);
                        EffekUtils.playRandomRotatedEffect(BoundlessAPI.id("resonance_impact"), target, target.getPos().add(0, target.getHeight() / 2, 0), new Vec3d(0.5, 0.5, 0.5));
                        EffekUtils.playEffect(BoundlessAPI.id("dismantle_impact"), target, target.getPos().add(0, target.getHeight() / 2, 0), target.getHeight() / 16);
                    }
                    iterator.remove();
                }
            }

            ComponentUtils.set(user, StrawdollComponents.RESONANCE_TRACKER, resonanceTracker);
        });
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("resonance");
    }

    public float getResonanceDamage(LivingEntity target) {
        return Nobara.CONFIG.damageConfig.resonance.get() + (target.getMaxHealth() * Nobara.CONFIG.damageConfig.resonanceMaxHealthPercentage.get());
    }

    public int getCost(LivingEntity user) {
        return Nobara.CONFIG.costConfig.resonance.get();
    }

    public long getCooldown(LivingEntity user) {
        return Nobara.CONFIG.cooldownConfig.resonance.get();
    }

    public Text getDisplayText(LivingEntity userEntity) {
        return Text.of("Resonance");
    }
}