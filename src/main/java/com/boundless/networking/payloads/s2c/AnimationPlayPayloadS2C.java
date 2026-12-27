package com.boundless.networking.payloads.s2c;

import com.boundless.networking.PayloadRegistry;
import com.boundless.client.util.AnimationManager;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.Uuids;

import java.util.UUID;

public record AnimationPlayPayloadS2C(UUID user, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, boolean firstPersonFollowsCamera) implements CustomPayload {
    public static final CustomPayload.Id<AnimationPlayPayloadS2C> ID = new CustomPayload.Id<>(PayloadRegistry.ANIMATION_PLAY);
    public static final PacketCodec<RegistryByteBuf, AnimationPlayPayloadS2C> CODEC = PacketCodec.tuple(
            Uuids.PACKET_CODEC, AnimationPlayPayloadS2C::user,
            Identifier.PACKET_CODEC, AnimationPlayPayloadS2C::animation,
            PacketCodecs.FLOAT, AnimationPlayPayloadS2C::speed,
            PacketCodecs.BOOL, AnimationPlayPayloadS2C::mirror,
            PacketCodecs.BOOL, AnimationPlayPayloadS2C::repeatIfPlaying,
            PacketCodecs.BOOL, AnimationPlayPayloadS2C::firstPersonFollowsCamera,
            AnimationPlayPayloadS2C::new
    );

    public static void receive(AnimationPlayPayloadS2C payload, ClientPlayNetworking.Context context) {
        PlayerEntity user = context.player().getWorld().getPlayerByUuid(payload.user);
        if (user == null || context.client() == null) return;

        context.client().execute(() -> {
            AnimationManager.playClientAnimation(user, payload.animation, payload.speed, payload.mirror, payload.repeatIfPlaying, payload.firstPersonFollowsCamera);
        });
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
