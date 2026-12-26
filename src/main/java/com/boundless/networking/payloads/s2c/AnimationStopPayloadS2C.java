package com.boundless.networking.payloads.s2c;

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

public record AnimationStopPayloadS2C(UUID user, Identifier animation) implements CustomPayload {
    public static final Id<AnimationStopPayloadS2C> ID = new Id<>(PayloadRegistry.ANIMATION_STOP);
    public static final PacketCodec<RegistryByteBuf, AnimationStopPayloadS2C> CODEC = PacketCodec.tuple(
            Uuids.PACKET_CODEC, AnimationStopPayloadS2C::user,
            Identifier.PACKET_CODEC, AnimationStopPayloadS2C::animation,
            AnimationStopPayloadS2C::new
    );

    public static void receive(AnimationStopPayloadS2C payload, ClientPlayNetworking.Context context) {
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
