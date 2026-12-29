package com.boundless.client.geo.renderer.ability;

import com.boundless.BoundlessAPI;
import com.boundless.entity.finger_bearer.FingerBearerAnimator;
import com.boundless.entity.finger_bearer.FingerBearerEntity;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.util.Identifier;

public class NailEntityRenderer extends AzEntityRenderer<PersistentProjectileEntity> {
    private static final Identifier GEO = BoundlessAPI.id("geo/entity/nail.geo.json");
    private static final Identifier TEX = BoundlessAPI.id("textures/entity/nail.png");

    public NailEntityRenderer(EntityRendererFactory.Context context) {
        super(AzEntityRendererConfig.<PersistentProjectileEntity>builder(GEO, TEX).build(), context);
    }
}