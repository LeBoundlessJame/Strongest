package com.boundless.client.events;

import com.boundless.BoundlessAPI;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAttachmentType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class NobaraWorldOverlayEvent {
    public static Identifier STRAWDOLL = BoundlessAPI.hudPNG("strawdoll");
    public static Identifier CHARGED_STRAWDOLL = BoundlessAPI.hudPNG("charged_strawdoll");
    public static Identifier CURSED_NAIL = BoundlessAPI.hudPNG("cursed_nail");

    public static void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            Camera camera = context.camera();
            MatrixStack matrixStack = context.matrixStack();
            float tickDelta = context.tickCounter().getTickDelta(false);

            for (Entity entity : context.world().getEntities()) {
                Vec3d pos = entity.getLerpedPos(tickDelta).add(0, entity.getHeight() + 0.7, 0);

                Vec3d nailOffset = new Vec3d(0.5, 0, 0);
                Vec3d strawdollOffset = new Vec3d(-0.5, 0, 0);

                drawBillboardSprite(matrixStack, context.consumers(), camera, CURSED_NAIL, pos, nailOffset, 0.8f);
                drawBillboardSprite(matrixStack, context.consumers(), camera, STRAWDOLL, pos, strawdollOffset, 0.8f);
            }
        });
    }

    // Todo: make some sort of renderUtils and add this
    private static void drawBillboardSprite(MatrixStack matrixStack, VertexConsumerProvider consumer, Camera camera, Identifier texture, Vec3d pos, Vec3d offset, float size) {
        Vec3d renderPos = pos.subtract(camera.getPos());
        float halfSize = size / 2;

        matrixStack.push();
        matrixStack.translate(renderPos.x, renderPos.y, renderPos.z);
        matrixStack.multiply(camera.getRotation());
        matrixStack.translate(offset.x, offset.y, offset.z);
        Matrix4f matrix4f = matrixStack.peek().getPositionMatrix();
        VertexConsumer vertexConsumer = consumer.getBuffer(RenderLayer.getText(texture));

        drawVertex(vertexConsumer, matrix4f, -halfSize, -halfSize, 0, 0, 1);
        drawVertex(vertexConsumer, matrix4f, halfSize, -halfSize, 0, 1, 1);
        drawVertex(vertexConsumer, matrix4f, halfSize, halfSize, 0, 1, 0);
        drawVertex(vertexConsumer, matrix4f, -halfSize, halfSize, 0, 0, 0);

        matrixStack.pop();
    }

    private static void drawVertex(VertexConsumer consumer, Matrix4f matrix4f, float x, float y, float z, float u, float v) {
        consumer.vertex(matrix4f, x, y, 0).color(255, 255, 255, 255).texture(u, v).light(LightmapTextureManager.MAX_LIGHT_COORDINATE);
    }
}
