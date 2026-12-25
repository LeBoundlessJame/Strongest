package com.boundless.util;

import com.boundless.networking.payloads.s2c.AnimationPlayPayloadS2C;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;

public class AnimationPacketUtils {
    /**
     * Plays an animation and sends a packet for multiplayer display
     **/
    public static void playSyncedAnimation(LivingEntity user, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, boolean firstPersonFollowCamera) {
        if (user.getWorld().isClient) return;

        if (user instanceof PlayerEntity player) {
            for (ServerPlayerEntity target : PlayerLookup.tracking((ServerWorld) user.getWorld(), new ChunkPos((int) user.getPos().x / 16, (int) user.getPos().z / 16))) {
                ServerPlayNetworking.send(target, new AnimationPlayPayloadS2C(user.getUuid(), animation, speed, mirror, repeatIfPlaying, firstPersonFollowCamera));
            }
        } else {
            System.out.println("Support for non-player entity animation not yet complete; WIP");
        }
    }

    public static void playSyncedAnimation(LivingEntity user, Identifier animation) {
        if (user instanceof PlayerEntity player) {
            playSyncedAnimation(player, animation, 1.0f, false, true, true);
        } else {
            System.out.println("Support for non-player entity animation not yet complete; WIP");
        }
    }

    public static void playSyncedAnimation(LivingEntity user, Identifier animation, boolean repeatIfPlaying) {
        if (user instanceof PlayerEntity player) {
            playSyncedAnimation(player, animation, 1.0f, false, repeatIfPlaying, true);
        } else {
            System.out.println("Support for non-player entity animation not yet complete; WIP");
        }
    }
}
