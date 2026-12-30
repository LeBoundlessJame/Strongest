package com.boundless.client.anims;

import com.zigythebird.playeranim.util.RenderUtil;
import com.zigythebird.playeranimcore.animation.AnimationData;
import com.zigythebird.playeranimcore.animation.layered.AnimationStack;
import com.zigythebird.playeranimcore.animation.layered.IAnimation;
import com.zigythebird.playeranimcore.bones.PlayerAnimBone;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.ApiStatus;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The animation data collection for a given Boundless entity instance
 * <p>
 * Generally speaking, a single working-instance of a Boundless entity will have a single instance of {@code BoundlessAnimManager} associated with it
 */
public class BoundlessAnimManager extends AnimationStack {
    private static final List<WeakReference<LivingEntity>> REGISTERED_ENTITIES = new ArrayList<>();
    private final Map<Identifier, IAnimation> idToLayer = new HashMap<>();

    private final LivingEntity entity;

    private float lastEntityPosX;
    private float lastEntityPosZ;
    private float lastUpdateTime;
    private boolean isFirstTick = true;
    private float tickDelta;

    public BoundlessAnimManager(LivingEntity entity) {
        this.entity = entity;
        REGISTERED_ENTITIES.add(new WeakReference<>(entity));
    }

    public void addAnimLayer(Identifier id, int priority, IAnimation layer) {
        this.idToLayer.put(id, layer);
        this.addAnimLayer(priority, layer);
    }

    public void removeLayer(Identifier id) {
        IAnimation layer = idToLayer.get(id);
        if (layer != null) {
            this.idToLayer.remove(id);
            this.removeLayer(layer);
        }
    }

    public IAnimation getLayer(Identifier id) {
        return this.idToLayer.get(id);
    }

    public float getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public void updatedAt(float updateTime) {
        this.lastUpdateTime = updateTime;
    }

    public boolean isFirstTick() {
        return this.isFirstTick;
    }

    protected void finishFirstTick() {
        this.isFirstTick = false;
    }

    public float getTickDelta() {
        return this.tickDelta;
    }

    /**
     * If you touch this, you're a horrible person.
     */
    @ApiStatus.Internal
    public void setTickDelta(float tickDelta) {
        this.tickDelta = tickDelta;
    }

    public LivingEntity getEntity() {
        return entity;
    }

    public void updatePart(ModelPart part, ModelPart secondLayer, PlayerAnimBone bone) {
        ModelTransform initialPose = part.getDefaultTransform();
        bone = this.get3DTransform(bone);
        RenderUtil.translatePartToBone(part, bone, initialPose);
        RenderUtil.translatePartToBone(secondLayer, bone, initialPose);
    }

    /**
     * Tick and apply transformations to the model based on the current state of the {@link com.zigythebird.playeranimcore.animation.layered.AnimationContainer}
     *
     * @param state	            An {@link AnimationData} instance applied to this render frame
     */
    @ApiStatus.Internal
    public void tickAnimation(AnimationData state) {
        this.getLayers().removeIf(pair -> pair.right() == null || pair.right().canRemove());
        for (Pair<Integer, IAnimation> pair : this.getLayers()) {
            IAnimation animation = pair.right();

            if (animation.isActive())
                animation.setupAnim(state.copy());
        }
        finishFirstTick();
    }

    @ApiStatus.Internal
    public void handleAnimations(float partialTick, boolean fullTick) {
        // TODO Velocity calculation also counts velocity not from intentionally walking, like knockback, which may not be ideal
        float velocityX = 0;
        float velocityZ = 0;

        if (!this.isFirstTick) {
            velocityX = (float) (entity.getX() - this.lastEntityPosX);
            velocityZ = (float) (entity.getZ() - this.lastEntityPosZ);
            this.lastEntityPosX = (float) entity.getX();
            this.lastEntityPosZ = (float) entity.getZ();
        }

        int currentTick = entity.age;

        float currentFrameTime = currentTick + partialTick;

        AnimationData animationData = new AnimationData((Math.abs(velocityX) + Math.abs(velocityZ)) / 2f, partialTick);

        if (fullTick)
            this.tick(animationData.copy());

        if (!this.isFirstTick() && currentFrameTime == this.getLastUpdateTime())
            return;

        if (!MinecraftClient.getInstance().isPaused()) {
            this.updatedAt(currentFrameTime);
        }

        this.tickAnimation(animationData);
    }

    @ApiStatus.Internal
    public static void staticTick() {
        REGISTERED_ENTITIES.removeIf(livingEntityWeakReference -> livingEntityWeakReference.refersTo(null));
        for (WeakReference<LivingEntity> entityWeakReference : REGISTERED_ENTITIES) {
            if (entityWeakReference.get() instanceof IBoundlessAnimatable animatable)
                animatable.getBoundlessAnimManager().handleAnimations(0, true);
        }
    }
}
