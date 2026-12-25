package com.boundless.client.util;

import com.boundless.interfaces.CameraShakeAccessor;
import com.boundless.networking.payloads.s2c.CameraShakePayloadS2C;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public class CameraUtils {
    public static void playCameraShake(PlayerEntity player) {
        if (!player.getWorld().isClient) {
            ServerPlayNetworking.send((ServerPlayerEntity) player, new CameraShakePayloadS2C());
        }
    }

    public static void addCameraShake(MinecraftClient client, long duration, float intensity) {
        if (client.player == null || client.world == null || !client.player.getWorld().isClient) return;
        long worldTime = client.world.getTime();
        CameraShake cameraShake = new CameraShake();
        cameraShake.setStartTimestamp(worldTime);
        cameraShake.setEndTimestamp(worldTime + duration);
        cameraShake.setIntensity(intensity);
        ((CameraShakeAccessor)client.gameRenderer).boundless$addCameraShake(cameraShake);
    }

    public static void addCameraShake(MinecraftClient client, CameraShake cameraShake) {
        if (client.player == null || client.world == null || !client.player.getWorld().isClient) return;
        ((CameraShakeAccessor)client.gameRenderer).boundless$addCameraShake(cameraShake);
    }
}
