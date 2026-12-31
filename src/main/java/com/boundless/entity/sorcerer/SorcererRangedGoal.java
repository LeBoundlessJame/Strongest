package com.boundless.entity.sorcerer;

import com.boundless.ability.Ability;
import com.boundless.interfaces.TechniqueUser;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;

public class SorcererRangedGoal<T extends PathAwareEntity & TechniqueUser> extends Goal {
    private final T entity;

    public SorcererRangedGoal(T entity) {
        this.entity = entity;
    }

    @Override
    public boolean canStart() {
        LivingEntity livingEntity = this.entity.getTarget();
        return livingEntity != null && livingEntity.isAlive() && this.entity.canTarget(livingEntity);
    }

    @Override
    public boolean shouldContinue() {
        return false;
    }

    @Override
    public void stop() {
        super.stop();
        this.entity.setAttacking(false);
    }

    @Override
    public void start() {
        this.entity.setAttacking(true);

        for (Ability ability: this.entity.getAbilities()) {
            System.out.println(String.valueOf("Using ability: " + ability.getId().toString()));
            ability.activate(this.entity);
        }
    }
}
