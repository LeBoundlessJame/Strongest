package com.boundless.networking.payloads.s2c;

import com.boundless.networking.PayloadRegistry;
import com.boundless.networking.payloads.c2s.EvasionPayloadC2S;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Uuids;

import java.util.UUID;

public record EvasionPayloadS2C(UUID user) implements CustomPayload {
    public static final CustomPayload.Id<EvasionPayloadS2C> ID = new CustomPayload.Id<>(PayloadRegistry.EVASION_CLIENT);

    public static final PacketCodec<RegistryByteBuf, EvasionPayloadS2C> CODEC = PacketCodec.tuple(
            Uuids.PACKET_CODEC, EvasionPayloadS2C::user,
            EvasionPayloadS2C::new
    );

    public static void receive(EvasionPayloadS2C payload, ClientPlayNetworking.Context context) {
        PlayerEntity user = context.player().getWorld().getPlayerByUuid(payload.user());

        context.client().execute(() -> {
            if (user.getUuid().equals(context.client().player.getUuid())) {
                String direction = context.client().options.backKey.isPressed() ? "back" : "forward";
                ClientPlayNetworking.send(new EvasionPayloadC2S(direction));
            }
        });
    }

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
