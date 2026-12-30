package com.boundless.networking.payloads.s2c;

import com.boundless.networking.PayloadRegistry;
import com.boundless.client.util.CameraUtils;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.packet.CustomPayload;

public record CameraShakePayloadS2C() implements CustomPayload {
    public static final CustomPayload.Id<CameraShakePayloadS2C> ID = new CustomPayload.Id<>(PayloadRegistry.CAMERA_SHAKE);

    public static void receive(CameraShakePayloadS2C payload, ClientPlayNetworking.Context context) {
        CameraUtils.addCameraShake(context.client(), 40, 1.2f);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
