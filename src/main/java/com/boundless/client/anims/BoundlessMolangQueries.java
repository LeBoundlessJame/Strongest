package com.boundless.client.anims;

import com.boundless.mixin.accessor.WorldRendererAccessor;
import com.zigythebird.playeranimcore.animation.AnimationController;
import com.zigythebird.playeranimcore.molang.MolangLoader;
import com.zigythebird.playeranimcore.molang.QueryBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

import java.util.Arrays;
import java.util.Optional;

import static com.zigythebird.playeranim.molang.MolangQueries.*;

public class   BoundlessMolangQueries {
    public static void setDefaultQueryValues(QueryBinding<AnimationController> binding) {
        MolangLoader.setDoubleQuery(binding, ACTOR_COUNT, actor -> ((WorldRendererAccessor)MinecraftClient.getInstance().worldRenderer).getRegularEntityCount());
        MolangLoader.setDoubleQuery(binding, CARDINAL_PLAYER_FACING, actor -> ((BoundlessAnimationController) actor).getEntity().getHorizontalFacing().ordinal());
        MolangLoader.setDoubleQuery(binding, DAY, actor -> ((BoundlessAnimationController) actor).getEntity().getWorld().getTime() / 24000d);
        MolangLoader.setDoubleQuery(binding, FRAME_ALPHA, actor -> actor.getAnimationData().getPartialTick());
        MolangLoader.setBoolQuery(binding, HAS_CAPE, actor -> {
            if (((BoundlessAnimationController) actor).getEntity() instanceof AbstractClientPlayerEntity player)
                return player.getSkinTextures().capeTexture() != null;
            return false;
        });
        MolangLoader.setBoolQuery(binding, IS_FIRST_PERSON, actor -> {
            if (((BoundlessAnimationController) actor).getEntity() instanceof AbstractClientPlayerEntity player)
                return player.isMainPlayer() && MinecraftClient.getInstance().options.getPerspective() == Perspective.FIRST_PERSON;
            return false;
        });
        MolangLoader.setDoubleQuery(binding, LIFE_TIME, actor -> actor.isActive() ? actor.getAnimationTime() : 0);
        MolangLoader.setDoubleQuery(binding, MOON_BRIGHTNESS, actor -> ((BoundlessAnimationController) actor).getEntity().getWorld().getMoonSize());
        MolangLoader.setDoubleQuery(binding, MOON_PHASE, actor -> ((BoundlessAnimationController) actor).getEntity().getWorld().getMoonPhase());
        MolangLoader.setDoubleQuery(binding, PLAYER_LEVEL, actor -> {
            if (((BoundlessAnimationController) actor).getEntity() instanceof AbstractClientPlayerEntity player)
                return player.experienceLevel;
            return 0;
        });
        MolangLoader.setDoubleQuery(binding, TIME_OF_DAY, actor -> ((BoundlessAnimationController) actor).getEntity().getWorld().getTimeOfDay() / 24000d);
        MolangLoader.setDoubleQuery(binding, TIME_STAMP, actor -> ((BoundlessAnimationController) actor).getEntity().getWorld().getTime());

        setDefaultEntityQueryValues(binding);
        setDefaultLivingEntityQueryValues(binding);
    }

    private static void setDefaultEntityQueryValues(QueryBinding<AnimationController> binding) {
        MolangLoader.setDoubleQuery(binding, BODY_X_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity().getPitch(actor.getAnimationData().getPartialTick()));
        MolangLoader.setDoubleQuery(binding, BODY_Y_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity() instanceof LivingEntity living ? MathHelper.lerp(actor.getAnimationData().getPartialTick(), living.prevBodyYaw, living.bodyYaw) : ((BoundlessAnimationController) actor).getEntity().getYaw(actor.getAnimationData().getPartialTick()));
        MolangLoader.setDoubleQuery(binding, CARDINAL_FACING, actor -> ((BoundlessAnimationController) actor).getEntity().getHorizontalFacing().getId());
        MolangLoader.setDoubleQuery(binding, CARDINAL_FACING_2D, actor -> {
            int directionId = ((BoundlessAnimationController) actor).getEntity().getHorizontalFacing().getId();

            return directionId < 2 ? 6 : directionId;
        });
        MolangLoader.setDoubleQuery(binding, DISTANCE_FROM_CAMERA, actor -> MinecraftClient.getInstance().gameRenderer.getCamera().getPos().distanceTo(((BoundlessAnimationController) actor).getEntity().getPos()));
        MolangLoader.setDoubleQuery(binding, GET_ACTOR_INFO_ID, actor -> ((BoundlessAnimationController) actor).getEntity().getId());
        MolangLoader.setDoubleQuery(binding, EQUIPMENT_COUNT, actor -> ((BoundlessAnimationController) actor).getEntity() instanceof EquipmentHolder armorable ? Arrays.stream(EquipmentSlot.values()).filter(EquipmentSlot::isArmorSlot).filter(slot -> !armorable.getEquippedStack(slot).isEmpty()).count() : 0);
        MolangLoader.setBoolQuery(binding, HAS_COLLISION, actor -> !((BoundlessAnimationController) actor).getEntity().noClip);
        MolangLoader.setBoolQuery(binding, HAS_GRAVITY, actor -> !((BoundlessAnimationController) actor).getEntity().hasNoGravity());
        MolangLoader.setBoolQuery(binding, HAS_OWNER, actor -> ((BoundlessAnimationController) actor).getEntity() instanceof Tameable ownable && ownable.getOwner() != null);
        MolangLoader.setBoolQuery(binding, HAS_PLAYER_RIDER, actor -> ((BoundlessAnimationController) actor).getEntity().hasPassenger(PlayerEntity.class::isInstance));
        MolangLoader.setBoolQuery(binding, HAS_RIDER, actor -> ((BoundlessAnimationController) actor).getEntity().hasPassengers());
        MolangLoader.setBoolQuery(binding, IS_ALIVE, actor -> ((BoundlessAnimationController) actor).getEntity().isAlive());
        MolangLoader.setBoolQuery(binding, IS_ANGRY, actor -> ((BoundlessAnimationController) actor).getEntity() instanceof Angerable neutralMob && neutralMob.hasAngerTime());
        MolangLoader.setBoolQuery(binding, IS_BREATHING, actor -> ((BoundlessAnimationController) actor).getEntity().getAir() >= ((BoundlessAnimationController) actor).getEntity().getMaxAir());
        MolangLoader.setBoolQuery(binding, IS_FIRE_IMMUNE, actor -> ((BoundlessAnimationController) actor).getEntity().getType().isFireImmune());
        MolangLoader.setBoolQuery(binding, IS_INVISIBLE, actor -> ((BoundlessAnimationController) actor).getEntity().isInvisible());
        MolangLoader.setBoolQuery(binding, IS_IN_CONTACT_WITH_WATER, actor -> ((BoundlessAnimationController) actor).getEntity().isTouchingWaterOrRain());
        MolangLoader.setBoolQuery(binding, IS_IN_LAVA, actor -> ((BoundlessAnimationController) actor).getEntity().isInLava());
        MolangLoader.setBoolQuery(binding, IS_IN_WATER, actor -> ((BoundlessAnimationController) actor).getEntity().isTouchingWater());
        MolangLoader.setBoolQuery(binding, IS_IN_WATER_OR_RAIN, actor -> ((BoundlessAnimationController) actor).getEntity().isTouchingWaterOrRain());
        MolangLoader.setBoolQuery(binding, IS_LEASHED, actor -> ((BoundlessAnimationController) actor).getEntity() instanceof Leashable leashable && leashable.isLeashed());
        MolangLoader.setBoolQuery(binding, IS_MOVING, actor -> actor.getAnimationData().isMoving());
        MolangLoader.setBoolQuery(binding, IS_ON_FIRE, actor -> ((BoundlessAnimationController) actor).getEntity().isOnFire());
        MolangLoader.setBoolQuery(binding, IS_ON_GROUND, actor -> ((BoundlessAnimationController) actor).getEntity().isOnGround());
        MolangLoader.setBoolQuery(binding, IS_RIDING, actor -> ((BoundlessAnimationController) actor).getEntity().hasVehicle());
//        MolangLoader.setBoolQuery(binding, IS_SADDLED, actor -> ((BoundlessAnimationController) actor).getEntity() instanceof EquipmentUser saddleable && !saddleable.getItemBySlot(EquipmentSlot.SADDLE).isEmpty());
        MolangLoader.setBoolQuery(binding, IS_SILENT, actor -> ((BoundlessAnimationController) actor).getEntity().isSilent());
        MolangLoader.setBoolQuery(binding, IS_SNEAKING, actor -> ((BoundlessAnimationController) actor).getEntity().isInSneakingPose());
        MolangLoader.setBoolQuery(binding, IS_SPRINTING, actor -> ((BoundlessAnimationController) actor).getEntity().isSprinting());
        MolangLoader.setBoolQuery(binding, IS_SWIMMING, actor -> ((BoundlessAnimationController) actor).getEntity().isSwimming());
        MolangLoader.setDoubleQuery(binding, MOVEMENT_DIRECTION, actor -> actor.getAnimationData().isMoving() ? Direction.getFacing(((BoundlessAnimationController) actor).getEntity().getVelocity()).getId() : 6);
        MolangLoader.setDoubleQuery(binding, RIDER_BODY_X_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity().hasPassengers() ? ((BoundlessAnimationController) actor).getEntity().getFirstPassenger() instanceof LivingEntity ? 0 : ((BoundlessAnimationController) actor).getEntity().getFirstPassenger().getPitch(actor.getAnimationData().getPartialTick()) : 0);
        MolangLoader.setDoubleQuery(binding, RIDER_BODY_Y_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity().hasPassengers() ? ((BoundlessAnimationController) actor).getEntity().getFirstPassenger() instanceof LivingEntity living ? MathHelper.lerp(actor.getAnimationData().getPartialTick(), living.prevBodyYaw, living.bodyYaw) : ((BoundlessAnimationController) actor).getEntity().getFirstPassenger().getYaw(actor.getAnimationData().getPartialTick()) : 0);
        MolangLoader.setDoubleQuery(binding, RIDER_HEAD_X_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity().getFirstPassenger() instanceof LivingEntity living ? living.getPitch(actor.getAnimationData().getPartialTick()) : 0);
        MolangLoader.setDoubleQuery(binding, RIDER_HEAD_Y_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity().getFirstPassenger() instanceof LivingEntity living ? living.getYaw(actor.getAnimationData().getPartialTick()) : 0);
        MolangLoader.setDoubleQuery(binding, VERTICAL_SPEED, actor -> ((BoundlessAnimationController) actor).getEntity().getVelocity().y);
        MolangLoader.setDoubleQuery(binding, YAW_SPEED, actor -> ((BoundlessAnimationController) actor).getEntity().getYaw() - ((BoundlessAnimationController) actor).getEntity().prevYaw);
    }

    private static void setDefaultLivingEntityQueryValues(QueryBinding<AnimationController> binding) {
        MolangLoader.setBoolQuery(binding, BLOCKING, actor -> ((BoundlessAnimationController) actor).getEntity().isBlocking());
        MolangLoader.setDoubleQuery(binding, DEATH_TICKS, actor -> ((BoundlessAnimationController) actor).getEntity().deathTime == 0 ? 0 : ((BoundlessAnimationController) actor).getEntity().deathTime + actor.getAnimationData().getPartialTick());
        MolangLoader.setDoubleQuery(binding, GROUND_SPEED, actor -> ((BoundlessAnimationController) actor).getEntity().getVelocity().horizontalLength());
        MolangLoader.setBoolQuery(binding, HAS_HEAD_GEAR, actor -> !((BoundlessAnimationController) actor).getEntity().getEquippedStack(EquipmentSlot.HEAD).isEmpty());
        MolangLoader.setDoubleQuery(binding, HEAD_X_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity().getPitch(actor.getAnimationData().getPartialTick()));
        MolangLoader.setDoubleQuery(binding, HEAD_Y_ROTATION, actor -> ((BoundlessAnimationController) actor).getEntity().getYaw(actor.getAnimationData().getPartialTick()));
        MolangLoader.setDoubleQuery(binding, HEALTH, actor -> ((BoundlessAnimationController) actor).getEntity().getHealth());
        MolangLoader.setDoubleQuery(binding, HURT_TIME, actor -> ((BoundlessAnimationController) actor).getEntity().hurtTime == 0 ? 0 : ((BoundlessAnimationController) actor).getEntity().hurtTime - actor.getAnimationData().getPartialTick());
        MolangLoader.setDoubleQuery(binding, INVULNERABLE_TICKS, actor -> ((BoundlessAnimationController) actor).getEntity().timeUntilRegen == 0 ? 0 : ((BoundlessAnimationController) actor).getEntity().timeUntilRegen - actor.getAnimationData().getPartialTick());
        MolangLoader.setBoolQuery(binding, IS_BABY, actor -> ((BoundlessAnimationController) actor).getEntity().isBaby());
        MolangLoader.setBoolQuery(binding, IS_SLEEPING, actor -> ((BoundlessAnimationController) actor).getEntity().isSleeping());
        MolangLoader.setBoolQuery(binding, IS_USING_ITEM, actor -> ((BoundlessAnimationController) actor).getEntity().isUsingItem());
        MolangLoader.setBoolQuery(binding, IS_WALL_CLIMBING, actor -> ((BoundlessAnimationController) actor).getEntity().isClimbing());
        MolangLoader.setDoubleQuery(binding, LIMB_SWING, actor -> ((BoundlessAnimationController) actor).getEntity().limbAnimator.getPos());
        MolangLoader.setDoubleQuery(binding, LIMB_SWING_AMOUNT, actor -> ((BoundlessAnimationController) actor).getEntity().limbAnimator.getSpeed(actor.getAnimationData().getPartialTick()));
        MolangLoader.setDoubleQuery(binding, MAIN_HAND_ITEM_MAX_DURATION, actor -> ((BoundlessAnimationController) actor).getEntity().getMainHandStack().getMaxUseTime(((BoundlessAnimationController) actor).getEntity()));
        MolangLoader.setDoubleQuery(binding, MAIN_HAND_ITEM_USE_DURATION, actor -> ((BoundlessAnimationController) actor).getEntity().getActiveHand() == Hand.MAIN_HAND ? ((BoundlessAnimationController) actor).getEntity().getItemUseTime() / 20d + actor.getAnimationData().getPartialTick() : 0);
        MolangLoader.setDoubleQuery(binding, MAX_HEALTH, actor -> ((BoundlessAnimationController) actor).getEntity().getMaxHealth());
        MolangLoader.setDoubleQuery(binding, SCALE, actor -> ((BoundlessAnimationController) actor).getEntity().getScale());
        MolangLoader.setDoubleQuery(binding, SLEEP_ROTATION, actor -> Optional.ofNullable(((BoundlessAnimationController) actor).getEntity().getSleepingDirection()).map(Direction::asRotation).orElse(0f));
    }
}
