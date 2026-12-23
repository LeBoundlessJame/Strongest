package com.boundless.client.util;

import com.boundless.BoundlessAPI;
import com.zigythebird.playeranim.animation.PlayerAnimResources;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;

public class AnimationManager {
    public static final Identifier ABILITY_ANIMATION_LAYER_ID = BoundlessAPI.id("ability_anim_layer");
    public static final Identifier FADE_OUT_LAYER_ID = BoundlessAPI.id("fade_anim_layer");

    public static void init() {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(ABILITY_ANIMATION_LAYER_ID, 3000,
                player -> new PlayerAnimationController(player,
                        (controller, state, animSetter) -> PlayState.STOP
                )
        );

        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(FADE_OUT_LAYER_ID, 1990,
                player -> new AnimationContainer<>()
        );
    }

    public static void playClientAnimation(PlayerEntity user, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, boolean firstPersonFollowsCamera) {
        if (!repeatIfPlaying && animationAlreadyPlaying(user, animation)) return;

        PlayerAnimationController abilityAnimationController = getAbilityLayer(user);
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
        // TODO Probably shouldn't be on for every anim so make it customizable
        abilityAnimationController.setFirstPersonFollowsCamera(firstPersonFollowsCamera);
        abilityAnimationController.setFirstPersonTransitionLength(5);
        abilityAnimationController.replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn(5, EasingType.EASE_IN_OUT_SINE), animation);
    }

    public static boolean animationAlreadyPlaying(PlayerEntity user, Identifier identifier) {
        var animationController = getAbilityLayer(user);
        return animationController.isActive() && animationController.getCurrentAnimationInstance() == PlayerAnimResources.getAnimation(identifier);
    }

    public static void stopAnimationWithFadeIfPresent(PlayerEntity user, Identifier animation) {
        PlayerAnimationController abilityLayer = getAbilityLayer(user);
        if (abilityLayer.isActive() && PlayerAnimResources.getAnimation(animation) == abilityLayer.getCurrentAnimationInstance()) {
            stopAnimationWithFade(user);
        }
    }

    // TODO Surely I can add a simpler and better way to do this built into PAL...
    public static void stopAnimationWithFade(PlayerEntity user) {
        PlayerAnimationController abilityLayer = getAbilityLayer(user);
        if (!abilityLayer.isActive()) return;
        AnimationSnapshot snapshot = abilityLayer.getAnimationSnapshot();
        abilityLayer.stop();
        AnimationContainer fadeContainer = (AnimationContainer<?>) PlayerAnimationAccess.getPlayerAnimationLayer((AbstractClientPlayerEntity) user, FADE_OUT_LAYER_ID);
        ModifierLayer<?> fadeLayer = new ModifierLayer<>();
        AbstractFadeModifier fadeModifier = AbstractFadeModifier.standardFadeIn(5, EasingType.EASE_IN_OUT_CIRC);
        if (fadeContainer.isActive()) {
            AnimationStack animStack = new AnimationStack();
            animStack.addAnimLayer(0, fadeContainer.getAnim());
            animStack.addAnimLayer(1, snapshot);
            fadeModifier.setTransitionAnimation(animStack);
        }
        else
            fadeModifier.setTransitionAnimation(snapshot);
        fadeLayer.addModifierLast(fadeModifier);
        fadeContainer.setAnim(fadeLayer);
    }

    public static PlayerAnimationController getAbilityLayer(PlayerEntity user) {
        return (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer((AbstractClientPlayerEntity) user, ABILITY_ANIMATION_LAYER_ID);
    }
}