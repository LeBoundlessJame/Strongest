package com.boundless.client.util;

import com.boundless.BoundlessAPI;
import com.boundless.client.anims.BoundlessAnimResources;
import com.boundless.client.anims.BoundlessAnimationController;
import com.boundless.client.anims.IBoundlessAnimatable;
import com.zigythebird.playeranim.animation.layered.modifier.MirrorIfLeftHandModifier;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.animation.layered.AnimationContainer;
import com.zigythebird.playeranimcore.animation.layered.AnimationSnapshot;
import com.zigythebird.playeranimcore.animation.layered.AnimationStack;
import com.zigythebird.playeranimcore.animation.layered.ModifierLayer;
import com.zigythebird.playeranimcore.animation.layered.modifier.AbstractFadeModifier;
import com.zigythebird.playeranimcore.animation.layered.modifier.MirrorModifier;
import com.zigythebird.playeranimcore.animation.layered.modifier.SpeedModifier;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonConfiguration;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonMode;
import com.zigythebird.playeranimcore.easing.EasingType;
import com.zigythebird.playeranimcore.enums.PlayState;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

public class AnimationUtils {
    public static final Identifier ABILITY_ANIMATION_LAYER_ID = BoundlessAPI.id("ability_anim_layer");
    public static final Identifier FADE_OUT_LAYER_ID = BoundlessAPI.id("fade_anim_layer");

    public static void init() {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(ABILITY_ANIMATION_LAYER_ID, 3000,
                player -> new BoundlessAnimationController(player,
                        (controller, state, animSetter) -> PlayState.STOP
                )
        );

        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(FADE_OUT_LAYER_ID, 2990,
                player -> new AnimationContainer<>()
        );
    }

    public static void playClientAnimation(LivingEntity entity, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, boolean firstPersonFollowsCamera) {
        if (!repeatIfPlaying && animationAlreadyPlaying(entity, animation)) return;

        BoundlessAnimationController abilityAnimationController = getAbilityLayer(entity);
        abilityAnimationController.removeAllModifiers();
        abilityAnimationController.addModifierBefore(new SpeedModifier(speed));
        if (mirror)
            abilityAnimationController.addModifierBefore(new MirrorModifier());
        // TODO See if this MirrorIfLeftHandModifier is any good
        abilityAnimationController.addModifierBefore(new MirrorIfLeftHandModifier());
        abilityAnimationController.setFirstPersonMode(FirstPersonMode.THIRD_PERSON_MODEL);
        // TODO Could be cool if we turned on show armor so players can see their outfit, but doesn't look like it works with AzureLib
        // IIRC it does work with GeckoLib but not too sure
        abilityAnimationController.setFirstPersonConfiguration(new FirstPersonConfiguration(true, true, true, true, false));
        abilityAnimationController.setFirstPersonFollowsCamera(firstPersonFollowsCamera);
        abilityAnimationController.setFirstPersonTransitionLength(5);
        abilityAnimationController.replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn(5, EasingType.EASE_IN_OUT_SINE), animation);
    }

    public static boolean animationAlreadyPlaying(LivingEntity entity, Identifier identifier) {
        var animationController = getAbilityLayer(entity);
        return animationController.isActive() && animationController.getCurrentAnimationInstance() == BoundlessAnimResources.getAnimation(identifier);
    }

    public static void stopAnimationWithFadeIfPresent(LivingEntity entity, Identifier animation) {
        BoundlessAnimationController abilityLayer = getAbilityLayer(entity);
        if (abilityLayer.isActive() && BoundlessAnimResources.getAnimation(animation) == abilityLayer.getCurrentAnimationInstance()) {
            stopAnimationWithFade(entity);
        }
    }

    // TODO Surely I can add a simpler and better way to do this built into PAL...
    public static void stopAnimationWithFade(LivingEntity entity) {
        BoundlessAnimationController abilityLayer = getAbilityLayer(entity);
        if (!abilityLayer.isActive()) return;
        AnimationSnapshot snapshot = abilityLayer.getAnimationSnapshot();
        abilityLayer.stop();
        // TODO Make this work with non-player entities
        if (entity instanceof AbstractClientPlayerEntity player) {
            AnimationContainer fadeContainer = (AnimationContainer<?>) PlayerAnimationAccess.getPlayerAnimationLayer(player, FADE_OUT_LAYER_ID);
            ModifierLayer<?> fadeLayer = new ModifierLayer<>();
            AbstractFadeModifier fadeModifier = AbstractFadeModifier.standardFadeIn(5, EasingType.EASE_IN_OUT_CIRC);
            if (fadeContainer.isActive()) {
                AnimationStack animStack = new AnimationStack();
                animStack.addAnimLayer(0, fadeContainer.getAnim());
                animStack.addAnimLayer(1, snapshot);
                fadeModifier.setTransitionAnimation(animStack);
            } else
                fadeModifier.setTransitionAnimation(snapshot);
            fadeLayer.addModifierLast(fadeModifier);
            fadeContainer.setAnim(fadeLayer);
        }
    }

    public static BoundlessAnimationController getAbilityLayer(LivingEntity entity) {
        if (entity instanceof AbstractClientPlayerEntity player)
            return (BoundlessAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(player, ABILITY_ANIMATION_LAYER_ID);
        if (entity instanceof IBoundlessAnimatable animatable) {
            return (BoundlessAnimationController) animatable.getBoundlessAnimManager().getLayer(ABILITY_ANIMATION_LAYER_ID);
        }
        return null;
    }
}