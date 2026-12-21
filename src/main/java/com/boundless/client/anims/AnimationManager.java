package com.boundless.client.anims;

import com.boundless.BoundlessAPI;
import com.boundless.networking.payloads.AnimationPlayPayload;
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
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;

import java.util.HashMap;

public class AnimationManager {
    public static final Identifier ANIMATION_LAYER_ID = BoundlessAPI.id("main_anim_layer");
    public static final Identifier FADE_OUT_LAYER_ID = BoundlessAPI.id("fade_anim_layer");

    public static void init() {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(ANIMATION_LAYER_ID, 2000,
                player -> new PlayerAnimationController(player,
                        (controller, state, animSetter) -> PlayState.STOP
                )
        );

        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(FADE_OUT_LAYER_ID, 1990,
                player -> new AnimationContainer<>()
        );
    }

    /**
     * Plays an animation and sends a packet for multiplayer display
     **/
    public static void playSyncedAnimation(LivingEntity user, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, int priority) {
        if (user.getWorld().isClient) return;

        if (user instanceof PlayerEntity player) {
            for (ServerPlayerEntity target : PlayerLookup.tracking((ServerWorld) user.getWorld(), new ChunkPos((int) user.getPos().x / 16, (int) user.getPos().z / 16))) {
                ServerPlayNetworking.send(target, new AnimationPlayPayload(user.getUuid(), animation, speed, mirror, repeatIfPlaying, priority));
            }
        } else {
            System.out.println("Support for non-player entity animation not yet complete; WIP");
        }
    }

    public static void playSyncedAnimation(LivingEntity user, Identifier animation) {
        if (user instanceof PlayerEntity player) {
            playSyncedAnimation(player, animation, 1.0f, false, true, 1000);
        } else {
            System.out.println("Support for non-player entity animation not yet complete; WIP");
        }
    }

    public static void playSyncedAnimation(LivingEntity user, Identifier animation, boolean repeatIfPlaying, int priority) {
        if (user instanceof PlayerEntity player) {
            playSyncedAnimation(player, animation, 1.0f, false, repeatIfPlaying, priority);
        } else {
            System.out.println("Support for non-player entity animation not yet complete; WIP");
        }
    }

    public static void playClientAnimation(PlayerEntity user, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, int priority) {
        if (!repeatIfPlaying && animationAlreadyPlaying(user, animation)) return;

        PlayerAnimationController currentAnimationContainer = getMainLayer(user);
        Identifier lastTriggeredAnimation = ((IAnimatedHero) user).boundless$getLastTriggeredAnimation();
        int lastPriority = ((IAnimatedHero) user).boundless$getAnimationPriority(lastTriggeredAnimation, 1000);
        if (priority < lastPriority && currentAnimationContainer.isActive()) return;

        currentAnimationContainer.removeAllModifiers();

        currentAnimationContainer.addModifierBefore(new SpeedModifier(speed));
        if (mirror)
            currentAnimationContainer.addModifierBefore(new MirrorModifier());
        // TODO See if this MirrorIfLeftHandModifier is any good
        currentAnimationContainer.addModifierBefore(new MirrorIfLeftHandModifier());
        currentAnimationContainer.setFirstPersonMode(FirstPersonMode.THIRD_PERSON_MODEL);
        // TODO Could be cool if we turned on show armor so players can see their outfit, but doesn't look like it works with AzureLib
        // IIRC it does work with GeckoLib but not too sure
        currentAnimationContainer.setFirstPersonConfiguration(new FirstPersonConfiguration(true, true, true, true, false));
        // TODO Probably shouldn't be on for every anim so make it customizable
        currentAnimationContainer.setFirstPersonFollowsCamera(true);
        currentAnimationContainer.setFirstPersonTransitionLength(5);
        currentAnimationContainer.replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn(5, EasingType.EASE_IN_OUT_SINE), animation);

        ((IAnimatedHero) user).boundless$setLastTriggeredAnimation(animation);
        ((IAnimatedHero) user).boundless$setAnimationPriority(animation, priority);
    }

    public static boolean animationAlreadyPlaying(PlayerEntity user, Identifier identifier) {
        var currentAnimationContainer = getMainLayer(user);
        Identifier lastTriggeredAnimation = ((IAnimatedHero) user).boundless$getLastTriggeredAnimation();
        return currentAnimationContainer.isActive() && lastTriggeredAnimation.equals(identifier);
    }

    public static void stopAnimationIfPresent(PlayerEntity user, HashMap<Identifier, Integer> animations) {
        Identifier lastTriggeredAnimation = ((IAnimatedHero) user).boundless$getLastTriggeredAnimation();
        if (animations.containsKey(lastTriggeredAnimation)) {
            PlayerAnimationController mainLayer = getMainLayer(user);
            if (mainLayer.isActive()) {
                // TODO Surely I can add a simpler and better way to do this built into the mod...
                AnimationSnapshot snapshot = mainLayer.getAnimationSnapshot();
                mainLayer.stop();
                ((IAnimatedHero) user).boundless$setLastTriggeredAnimation(null);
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
        }
    }

    public static Identifier getLastTriggeredAnimation(PlayerEntity user) {
        return ((IAnimatedHero) user).boundless$getLastTriggeredAnimation();
    }

    public static PlayerAnimationController getMainLayer(PlayerEntity user) {
        return (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer((AbstractClientPlayerEntity) user, ANIMATION_LAYER_ID);
    }
}