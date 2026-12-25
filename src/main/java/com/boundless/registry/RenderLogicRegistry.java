package com.boundless.registry;

import com.boundless.entity.ability.HeroActionEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;

import java.util.HashMap;

public class RenderLogicRegistry {
    public static HashMap<String, RenderInterface> CUSTOM_RENDER_LOGIC = new HashMap<>();

    public static void addRenderEntry(String ID, RenderInterface entry) {
        CUSTOM_RENDER_LOGIC.put(ID, entry);
    }

    public static RenderInterface getRenderEntry(String ID) {
        return CUSTOM_RENDER_LOGIC.get(ID);
    }

    public static void initialize() {}

    public interface RenderInterface {
        void render(HeroActionEntity user, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light);
    }
}
