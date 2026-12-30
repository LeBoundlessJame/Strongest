package com.boundless.entity.finger_bearer;

import com.boundless.BoundlessAPI;
import com.boundless.client.anims.*;
import com.boundless.client.util.AnimationUtils;
import com.boundless.entity.divine_dogs.goals.SorcererMeleeGoal;
import com.zigythebird.playeranimcore.animation.RawAnimation;
import com.zigythebird.playeranimcore.enums.PlayState;
import mod.azure.azurelib.common.util.MoveAnalysis;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class FingerBearerEntity extends HostileEntity implements IBoundlessAnimatable {
    public static final Identifier CHARGE_UP_ANIM_ID = BoundlessAPI.id("finger_bearer_charge_up");
    // TODO Bring this back
//    public static final RawAnimation WALK_ANIM = BoundlessRawAnimationBuilder.begin().thenLoop(BoundlessAPI.id("finger_bearer_walk")).build();

    public final MoveAnalysis moveAnalysis;
    public final BoundlessAnimManager animManager;

    private final ServerBossBar bossBar = (ServerBossBar)new ServerBossBar(this.getDisplayName(), BossBar.Color.RED, BossBar.Style.PROGRESS).setDarkenSky(false);

    public FingerBearerEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.moveAnalysis = new MoveAnalysis(this);

        if (world.isClient) {
            this.animManager = new BoundlessAnimManager(this);
            initAnimations();
        }
        else
            animManager = null;
    }

    public void initAnimations() {
        this.animManager.addAnimLayer(AnimationUtils.ABILITY_ANIMATION_LAYER_ID, 3000, new BoundlessAnimationController(this,
                (controller, state, animSetter) -> PlayState.STOP
        ));

        // TODO State machine thingy beyond fucked, so imma just fix this later
//        this.animManager.addAnimLayer(0, new BoundlessAnimationController(this,
//                (controller, state, animSetter) -> {
//                    if (state.isMovingLenient()) {
//                        return animSetter.setAnimation(RawAnimation.begin().thenLoop(BoundlessAnimResources.getAnimation(BoundlessAPI.id("finger_bearer_walk"))));
//                    }
//                    return PlayState.STOP;
//                }
//        ));
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new SorcererMeleeGoal<>(this, 1.0, true));
        this.goalSelector.add(8, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(10, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(10, new LookAroundGoal(this));
        this.targetSelector.add(3, new RevengeGoal(this).setGroupRevenge());
        this.targetSelector.add(4, new ActiveTargetGoal<>(this, PlayerEntity.class, 10, true, false, this::shouldAngerAt));
    }

    public boolean shouldAngerAt(LivingEntity entity) {
        return true;
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        if (this.hasCustomName()) {
            this.bossBar.setName(this.getDisplayName());
        }
    }

    @Override
    public void setCustomName(@Nullable Text name) {
        super.setCustomName(name);
        this.bossBar.setName(this.getDisplayName());
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    public void tick() {
        super.tick();
        this.moveAnalysis.update();
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.5)
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 435.0)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 10.0)
                .add(EntityAttributes.GENERIC_SCALE, 1.2)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 64)
                .add(EntityAttributes.GENERIC_SAFE_FALL_DISTANCE, 64);
    }

    @Override
    public BoundlessAnimManager getBoundlessAnimManager() {
        return this.animManager;
    }
}
