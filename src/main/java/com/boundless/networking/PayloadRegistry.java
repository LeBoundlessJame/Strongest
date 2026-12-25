package com.boundless.networking;

import com.boundless.BoundlessAPI;
import com.boundless.networking.payloads.c2s.AbilityUsePayloadC2S;
import com.boundless.networking.payloads.c2s.UpdateHoldStatePayloadC2S;
import com.boundless.networking.payloads.s2c.*;
import com.boundless.networking.payloads.c2s.EvasionPayloadC2S;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Identifier;

public class PayloadRegistry {
    public static final Identifier ABILITY_USE = BoundlessAPI.id("ability_use");
    public static final Identifier ANIMATION_PLAY = BoundlessAPI.id("animation_play");
    public static final Identifier ANIMATION_STOP = BoundlessAPI.id("animation_stop");
    public static final Identifier EVASION_CLIENT = BoundlessAPI.id("evasion_client");
    public static final Identifier EVASION_SERVER = BoundlessAPI.id("evasion_server");
    public static final Identifier UPDATE_HOLD_STATE = BoundlessAPI.id("update_hold_state");
    public static final Identifier CAMERA_SHAKE = BoundlessAPI.id("camera_shake");
    public static final Identifier UPDATE_DRAG = BoundlessAPI.id("update_drag");

    public static void registerPayloads() {
        PayloadTypeRegistry.playC2S().register(AbilityUsePayloadC2S.ID, AbilityUsePayloadC2S.CODEC);
        PayloadTypeRegistry.playC2S().register(EvasionPayloadC2S.ID, EvasionPayloadC2S.CODEC);
        PayloadTypeRegistry.playC2S().register(UpdateHoldStatePayloadC2S.ID, UpdateHoldStatePayloadC2S.CODEC);

        PayloadTypeRegistry.playS2C().register(CameraShakePayloadS2C.ID, PacketCodec.unit(new CameraShakePayloadS2C()));
        PayloadTypeRegistry.playS2C().register(AnimationPlayPayloadS2C.ID, AnimationPlayPayloadS2C.CODEC);
        PayloadTypeRegistry.playS2C().register(AnimationStopPayloadS2C.ID, AnimationStopPayloadS2C.CODEC);
        PayloadTypeRegistry.playS2C().register(EvasionPayloadS2C.ID, EvasionPayloadS2C.CODEC);
        PayloadTypeRegistry.playS2C().register(UpdateDragPayloadS2C.ID, UpdateDragPayloadS2C.CODEC);
    }

    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(AbilityUsePayloadC2S.ID, AbilityUsePayloadC2S::receive);
        ServerPlayNetworking.registerGlobalReceiver(EvasionPayloadC2S.ID, EvasionPayloadC2S::receive);
        ServerPlayNetworking.registerGlobalReceiver(UpdateHoldStatePayloadC2S.ID, UpdateHoldStatePayloadC2S::receive);
    }

    public static void registerS2CPackets() {
        ClientPlayNetworking.registerGlobalReceiver(CameraShakePayloadS2C.ID, CameraShakePayloadS2C::receive);
        ClientPlayNetworking.registerGlobalReceiver(AnimationPlayPayloadS2C.ID, AnimationPlayPayloadS2C::receive);
        ClientPlayNetworking.registerGlobalReceiver(AnimationStopPayloadS2C.ID, AnimationStopPayloadS2C::receive);
        ClientPlayNetworking.registerGlobalReceiver(EvasionPayloadS2C.ID, EvasionPayloadS2C::receive);
        ClientPlayNetworking.registerGlobalReceiver(UpdateDragPayloadS2C.ID, UpdateDragPayloadS2C::receive);
    }
}
