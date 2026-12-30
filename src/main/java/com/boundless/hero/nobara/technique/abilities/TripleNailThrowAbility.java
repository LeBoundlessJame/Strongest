package com.boundless.hero.nobara.technique.abilities;

import com.boundless.BoundlessAPI;
import com.boundless.ability.Ability;
import com.boundless.entity.ability.NailEntity;
import com.boundless.hero.nobara.Nobara;
import com.boundless.hero.nobara.technique.components.StrawdollComponents;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.util.TickScheduler;
import com.boundless.util.ServerAnimationUtils;
import com.boundless.util.ComponentUtils;
import com.boundless.util.EffekUtils;
import com.boundless.util.HeroUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.List;

public class TripleNailThrowAbility extends Ability {
    @Override
    public void activate(LivingEntity user) {
        if (ComponentUtils.getOrSet(user, StrawdollComponents.NAIL_COUNT, Nobara.CONFIG.nailCapacity.get()) < 3) return;

        ComponentUtils.incrementInt(DataComponentRegistry.ATTACK_COUNT, user, 1);
        int attackCount = HeroUtils.getHeroStack(user).getOrDefault(DataComponentRegistry.ATTACK_COUNT, 0);
        ServerAnimationUtils.playSyncedAnimation(user, BoundlessAPI.id("dismantle_1"), 1.5f, attackCount % 2 == 0, true, true);

        List<Float> rotations = List.of(-45f, 0f, 45f);

        TickScheduler.schedule(user.getWorld(), 1, () -> {
            for (float rotation: rotations) {
                Vec3d direction = user.getRotationVector().rotateY((float) Math.toRadians(-rotation / 6));
                NailEntity nailEntity = new NailEntity(user, user.getWorld());
                nailEntity.setVelocity(direction.multiply(4));
                nailEntity.setPosition(user.getPos().add(direction.multiply(2).x, 1, direction.multiply(2).z));
                nailEntity.setNoGravity(true);
                nailEntity.setPitch(user.getPitch());
                nailEntity.setYaw(user.getYaw() + rotation);
                EffekUtils.playBoundRotatedEffect(BoundlessAPI.id("curse_fire"), nailEntity, new Vec3d(0.25f, 0.25f, 0.25f), new Vec3d(user.getPitch(), user.getYaw() * -1, 0));
                user.getWorld().spawnEntity(nailEntity);
            }

            ComponentUtils.incrementInt(StrawdollComponents.NAIL_COUNT, user, -3);
        });
    }

    public long getCooldown(LivingEntity user) {
        return Nobara.CONFIG.cooldownConfig.tripleNailThrow.get();
    }

    public int getCost(LivingEntity user) {
        return Nobara.CONFIG.costConfig.tripleNailThrow.get();
    }

    public Text getDisplayText(LivingEntity userEntity) {
        return Text.of("Triple nail throw");
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("triple_nail_throw");
    }
}
