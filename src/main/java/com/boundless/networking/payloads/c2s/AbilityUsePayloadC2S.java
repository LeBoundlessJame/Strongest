package com.boundless.networking.payloads.c2s;

import com.boundless.mechanics.AbilityManager;
import com.boundless.networking.PayloadRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record AbilityUsePayloadC2S(Identifier abilityID) implements CustomPayload {
    public static final CustomPayload.Id<AbilityUsePayloadC2S> ID = new CustomPayload.Id<>(PayloadRegistry.ABILITY_USE);

    public static final PacketCodec<RegistryByteBuf, AbilityUsePayloadC2S> CODEC = PacketCodec.tuple(
            Identifier.PACKET_CODEC, AbilityUsePayloadC2S::abilityID,
            AbilityUsePayloadC2S::new);

    public static void receive(AbilityUsePayloadC2S payload, ServerPlayNetworking.Context context) {
        AbilityManager.checkAndUseAbility(context.player(), payload.abilityID);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
