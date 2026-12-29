package com.boundless.client.geo.renderer.ability;

import com.boundless.BoundlessAPI;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.util.Identifier;

public class BlankEntityRenderer <T extends Entity> extends EntityRenderer<T> {
    public BlankEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(T entity) {
        return BoundlessAPI.id("hero_action");
    }
}