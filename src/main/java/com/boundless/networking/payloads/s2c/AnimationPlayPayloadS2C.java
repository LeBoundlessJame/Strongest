package com.boundless.networking.payloads.s2c;

import com.boundless.networking.PayloadRegistry;
import com.boundless.client.util.AnimationUtils;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record AnimationPlayPayloadS2C(int entityID, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, boolean firstPersonFollowsCamera) implements CustomPayload {
    public static final CustomPayload.Id<AnimationPlayPayloadS2C> ID = new CustomPayload.Id<>(PayloadRegistry.ANIMATION_PLAY);
    public static final PacketCodec<RegistryByteBuf, AnimationPlayPayloadS2C> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, AnimationPlayPayloadS2C::entityID,
            Identifier.PACKET_CODEC, AnimationPlayPayloadS2C::animation,
            PacketCodecs.FLOAT, AnimationPlayPayloadS2C::speed,
            PacketCodecs.BOOL, AnimationPlayPayloadS2C::mirror,
            PacketCodecs.BOOL, AnimationPlayPayloadS2C::repeatIfPlaying,
            PacketCodecs.BOOL, AnimationPlayPayloadS2C::firstPersonFollowsCamera,
            AnimationPlayPayloadS2C::new
    );

    public static void receive(AnimationPlayPayloadS2C payload, ClientPlayNetworking.Context context) {
        Entity user = context.player().getWorld().getEntityById(payload.entityID);
        if (user == null || context.client() == null || !(user instanceof LivingEntity livingEntity)) return;

        context.client().execute(() -> {
            AnimationUtils.playClientAnimation(livingEntity, payload.animation, payload.speed, payload.mirror, payload.repeatIfPlaying, payload.firstPersonFollowsCamera);
        });
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
