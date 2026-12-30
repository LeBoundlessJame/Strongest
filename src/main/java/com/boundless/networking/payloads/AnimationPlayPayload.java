package com.boundless.networking.payloads;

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

public record AnimationPlayPayload(int entityID, Identifier animation, float speed, boolean mirror, boolean repeatIfPlaying, boolean firstPersonFollowsCamera) implements CustomPayload {
    public static final CustomPayload.Id<AnimationPlayPayload> ID = new CustomPayload.Id<>(PayloadRegistry.ANIMATION_PLAY);
    public static final PacketCodec<RegistryByteBuf, AnimationPlayPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, AnimationPlayPayload::entityID,
            Identifier.PACKET_CODEC, AnimationPlayPayload::animation,
            PacketCodecs.FLOAT, AnimationPlayPayload::speed,
            PacketCodecs.BOOL, AnimationPlayPayload::mirror,
            PacketCodecs.BOOL, AnimationPlayPayload::repeatIfPlaying,
            PacketCodecs.BOOL, AnimationPlayPayload::firstPersonFollowsCamera,
            AnimationPlayPayload::new
    );

    public static void receive(AnimationPlayPayload payload, ClientPlayNetworking.Context context) {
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
