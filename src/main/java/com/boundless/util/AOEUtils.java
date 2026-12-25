package com.boundless.util;

import com.boundless.combat.HitEffects;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class AOEUtils {
    // TODO Maybe add a way to give a single int for knockback like vanilla
    public static void doAOEAttack(LivingEntity user, Vec3d radius, float damage, Vec3d knockback, BiConsumer<LivingEntity, LivingEntity> onHit, HitEffects hitEffects) {
        List<LivingEntity> targets = AOEUtils.getTargetsInRadius(user, user.getWorld(), user.getPos(), radius, entity -> true);
        CombatUtils.applyHits(user, targets, damage, knockback, onHit, hitEffects);
    }

    public static List<LivingEntity> getTargetsInRadius(LivingEntity user, World world, Vec3d center, Vec3d radius, Predicate<Entity> predicate) {
        Box box = new Box(center.subtract(radius), center.add(radius));
        return world.getEntitiesByClass(LivingEntity.class, box, entity -> CombatUtils.isValidTarget(user, entity) && predicate.test(entity));
    }

    // Todo: can use generics to simplify invocation
    public static List<Entity> getEntitiesInRadius(LivingEntity user, World world, Vec3d center, Vec3d radius, Predicate<Entity> predicate) {
        Box box = new Box(center.subtract(radius), center.add(radius));
        return world.getEntitiesByClass(Entity.class, box, entity -> entity != user && predicate.test(entity));
    }

    public static List<BlockPos> getBlocksInRadius(World world, Vec3d center, Vec3d radius, Predicate<BlockState> predicate) {
        BlockPos min = BlockPos.ofFloored(center.subtract(radius));
        BlockPos max = BlockPos.ofFloored(center.add(radius));

        List<BlockPos> blocks = new ArrayList<>();
        BlockPos.iterate(min, max).forEach(pos -> {
            if (predicate.test(world.getBlockState(pos))) {
                blocks.add(pos.toImmutable());
            }
        });

        return blocks;
    }
}
