package com.boundless.entity.divine_dogs.goals;

import com.boundless.entity.finger_bearer.FingerBearerEntity;
import com.boundless.util.ServerAnimationUtils;
import com.boundless.util.TickScheduler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.Hand;

public class SorcererMeleeGoal <T extends PathAwareEntity> extends MeleeAttackGoal {
    public SorcererMeleeGoal(T entity, double speed, boolean pauseWhenMobIdle) {
        super(entity, speed, pauseWhenMobIdle);
    }

    @Override
    protected int getTickCount(int ticks) {
        return ticks;
    }

    @Override
    public void start() {
        super.start();
    }

    @Override
    public void stop() {
        super.stop();
    }

    protected void attack(LivingEntity target) {
        if (this.canAttack(target)) {
            this.resetCooldown();

            ServerAnimationUtils.playSyncedAnimation(this.mob, FingerBearerEntity.CHARGE_UP_ANIM_ID, false);

            TickScheduler.schedule(this.mob.getWorld(), 17, () -> {
                this.mob.swingHand(Hand.MAIN_HAND);
                // Todo: ensure they're still within range at this stage
                this.mob.tryAttack(target);
            });
        }
    }
}
