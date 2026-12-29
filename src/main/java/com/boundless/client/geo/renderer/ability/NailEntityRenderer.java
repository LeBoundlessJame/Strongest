package com.boundless.client.geo.renderer.ability;

import com.boundless.BoundlessAPI;
import com.boundless.entity.finger_bearer.FingerBearerAnimator;
import com.boundless.entity.finger_bearer.FingerBearerEntity;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.common.util.client.RenderUtils;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

public class NailEntityRenderer extends AzEntityRenderer<PersistentProjectileEntity> {
    private static final Identifier GEO = BoundlessAPI.id("geo/entity/nail.geo.json");
    private static final Identifier TEX = BoundlessAPI.id("textures/entity/nail.png");

    public NailEntityRenderer(EntityRendererFactory.Context context) {
        super(AzEntityRendererConfig.<PersistentProjectileEntity>builder(GEO, TEX).setRenderEntry((pipelineContext) -> {
            RenderUtils.faceRotation(pipelineContext.poseStack(), pipelineContext.animatable(), pipelineContext.partialTick());
            return pipelineContext;
        }).build(), context);
    }
}