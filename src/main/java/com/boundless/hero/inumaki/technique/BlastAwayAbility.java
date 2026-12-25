package com.boundless.hero.inumaki.technique;

import com.boundless.BoundlessAPI;
import com.boundless.registry.StatusEffectRegistry;
import com.boundless.util.TickScheduler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.List;

public class BlastAwayAbility extends CursedSpeechAbility {
    @Override
    public void cursedSpeechEffect(LivingEntity user, LivingEntity target) {
        Vec3d knockbackMultiplier = new Vec3d(24, 2, 24);
        // Todo: add status effect to targets as well later with packets
        target.setVelocity(user.getRotationVector().add(0, 0.5f, 0).multiply(knockbackMultiplier));
        target.velocityModified = true;
    }

    @Override
    public void onSpeechTrigger(LivingEntity user, List<LivingEntity> targets) {
        TickScheduler.schedule(user.getWorld(), 4, () -> {
            user.addStatusEffect(new StatusEffectInstance(StatusEffectRegistry.CLAP_IMPACT_FRAME_EFFECT, 4, 4, true, false, false));
        });
    }

    @Override
    public int getCost(LivingEntity user) {
        return 2000;
    }

    @Override
    public long getCooldown(LivingEntity user) {
        return 2000;
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("blast_away");
    }

    @Override
    public Text getDisplayText(LivingEntity user) {
        return Text.of("Say 'Blast away'");
    }
}
