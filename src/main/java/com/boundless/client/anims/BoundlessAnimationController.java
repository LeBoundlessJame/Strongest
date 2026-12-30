package com.boundless.client.anims;

import com.zigythebird.playeranim.PlayerAnimLibMod;
import com.zigythebird.playeranimcore.animation.AnimationController;
import com.zigythebird.playeranimcore.animation.layered.modifier.AbstractFadeModifier;
import com.zigythebird.playeranimcore.bones.AdvancedPlayerAnimBone;
import com.zigythebird.playeranimcore.bones.PlayerAnimBone;
import com.zigythebird.playeranimcore.math.Vec3f;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static com.zigythebird.playeranim.animation.PlayerAnimationController.BONE_POSITIONS;

public class BoundlessAnimationController extends AnimationController {
    private final LivingEntity entity;

    public BoundlessAnimationController(LivingEntity entity, AnimationStateHandler animationHandler) {
        super(animationHandler, BoundlessMolangLoader::createNewEngine);
        this.entity = entity;
    }

    public LivingEntity getEntity() {
        return this.entity;
    }

    public boolean triggerAnimation(Identifier newAnimation, float startAnimFrom) {
        if (BoundlessAnimResources.hasAnimation(newAnimation)) {
            triggerAnimation(BoundlessAnimResources.getAnimation(newAnimation), startAnimFrom);
            return true;
        }
        PlayerAnimLibMod.LOGGER.error("Could not find animation with the name:" + newAnimation);
        return false;
    }

    public boolean triggerAnimation(Identifier newAnimation) {
        return triggerAnimation(newAnimation, 0);
    }

    public boolean replaceAnimationWithFade(@NotNull AbstractFadeModifier fadeModifier, @Nullable Identifier newAnimation, boolean fadeFromNothing) {
        if (BoundlessAnimResources.hasAnimation(newAnimation)) {
            replaceAnimationWithFade(fadeModifier, BoundlessAnimResources.getAnimation(newAnimation), fadeFromNothing);
            return true;
        }
        return false;
    }

    public boolean replaceAnimationWithFade(@NotNull AbstractFadeModifier fadeModifier, @Nullable Identifier newAnimation) {
        return replaceAnimationWithFade(fadeModifier, newAnimation, true);
    }

    @Override
    public PlayerAnimBone get3DTransform(@NotNull PlayerAnimBone bone) {
        // TODO Remove this chud ass code
        PlayerAnimBone boneWithCorrectName;
        if ("body".equals(bone.getName())) {
            boneWithCorrectName = new AdvancedPlayerAnimBone("all");
        } else if (!bone.getName().startsWith("_") && !"all".equals(bone.getName())) {
            boneWithCorrectName = new AdvancedPlayerAnimBone("_" + bone.getName());
        }
        else {
            return super.get3DTransform(bone);
        }
        super.get3DTransform(boneWithCorrectName);
        return bone.copyOtherBone(boneWithCorrectName);
    }

    @Override
    protected void setupNewAnimation() {
        this.bones.clear();
        this.registerBones();

        // TODO Complete this
        if (this.getCurrentAnimation() != null) {
            for (String bone : this.getCurrentAnimation().animation().boneAnimations().keySet()) {
                if (!this.bones.containsKey(bone) && !this.getCurrentAnimation().animation().parents().containsValue(bone))
                    registerPlayerAnimBone(bone);
            }
        }

        super.setupNewAnimation();
    }

    @Override
    public void registerBones() {}

    // TODO Make this work with non-player entities
    // Not sure if that's even necessary, but it would be neat
    @Override
    public Vec3f getBonePosition(String name) {
        if (BONE_POSITIONS.containsKey(name)) return BONE_POSITIONS.get(name);
        if (pivotBones.containsKey(name)) return pivotBones.get(name).getPivot();
        return Vec3f.ZERO;
    }
}
