package com.boundless.client;

import com.boundless.client.hud.HeroHudRenderer;
import com.boundless.client.util.KeyInputHandler;
import com.boundless.networking.PayloadRegistry;
import com.boundless.registry.ArmorRenderRegistry;
import com.boundless.registry.EntityRenderRegistry;
import com.boundless.registry.KeybindRegistry;
import com.boundless.client.util.AnimationManager;
import net.fabricmc.api.ClientModInitializer;

public class BoundlessAPIClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderRegistry.initialize();
        KeybindRegistry.initialize();
        KeyInputHandler.keyInputs();
        PayloadRegistry.registerS2CPackets();
        HeroHudRenderer.register();
        ArmorRenderRegistry.initialize();
        AnimationManager.init();
    }
}
