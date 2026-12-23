package com.boundless.networking.payloads;

import com.boundless.networking.PayloadRegistry;
import com.boundless.client.util.AnimationManager;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.Uuids;

import java.util.UUID;

public record AnimationStopPayload(UUID user, Identifier animation) implements CustomPayload {
    public static final Id<AnimationStopPayload> ID = new Id<>(PayloadRegistry.ANIMATION_STOP);
    public static final PacketCodec<RegistryByteBuf, AnimationStopPayload> CODEC = PacketCodec.tuple(
            Uuids.PACKET_CODEC, AnimationStopPayload::user,
            Identifier.PACKET_CODEC, AnimationStopPayload::animation,
            AnimationStopPayload::new
    );

    public static void receive(AnimationStopPayload payload, ClientPlayNetworking.Context context) {
        PlayerEntity user = context.player().getWorld().getPlayerByUuid(payload.user);
        if (user == null || context.client() == null) return;

        context.client().execute(() -> {
            AnimationManager.stopAnimationWithFadeIfPresent(user, payload.animation);
        });
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
