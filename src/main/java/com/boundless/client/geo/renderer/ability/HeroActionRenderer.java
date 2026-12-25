package com.boundless.client.geo.renderer.ability;

import com.boundless.BoundlessAPI;
import com.boundless.entity.ability.HeroActionEntity;
import com.boundless.registry.RenderLogicRegistry;
import com.boundless.registry.RenderLogicRegistry.RenderInterface;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.util.Identifier;

public class HeroActionRenderer extends EntityRenderer<PersistentProjectileEntity> {
    public HeroActionRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public void render(PersistentProjectileEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        if (entity instanceof HeroActionEntity heroAction) {
            DataTracker dataTracker = heroAction.getDataTracker();
            if (!dataTracker.get(HeroActionEntity.RENDER_LOGIC_ID).isEmpty()) {
                RenderInterface renderLogic = RenderLogicRegistry.getRenderEntry(dataTracker.get(HeroActionEntity.RENDER_LOGIC_ID));
                if (renderLogic == null) return;
                renderLogic.render(heroAction, yaw, tickDelta, matrices, vertexConsumers, light);
            }
        }
    }

    @Override
    public Identifier getTexture(PersistentProjectileEntity entity) {
        return BoundlessAPI.id("hero_action");
    }
}
