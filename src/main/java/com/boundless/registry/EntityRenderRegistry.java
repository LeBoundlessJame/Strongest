package com.boundless.registry;

import com.boundless.BoundlessAPI;
import com.boundless.client.geo.renderer.ability.DivineDogEntityRenderer;
import com.boundless.client.geo.renderer.entity.FingerBearerEntityRenderer;
import com.boundless.client.geo.renderer.entity.GamaEntityRenderer;
import com.boundless.client.geo.renderer.ability.GrappleEntityRenderer;
import com.boundless.client.geo.renderer.ability.HeroActionRenderer;
import com.boundless.client.geo.renderer.ability.NailEntityRenderer;
import com.boundless.client.geo.renderer.ability.OpenEntityRenderer;
import com.boundless.entity.ability.NailEntity;
import net.fabricmc.fabric.api.client.rendereregistry.v1.EntityRendererRegistry;
import com.boundless.entity.malevolent_shrine.MalevolentShrineEntityRenderer;

public class EntityRenderRegistry {
    public static void initialize() {
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.HERO_ACTION_ENTITY, HeroActionRenderer::new);
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.DIVINE_DOG_KURO, ctx -> new DivineDogEntityRenderer<>(ctx, BoundlessAPI.id("textures/entity/divine_dog_black.png")));
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.DIVINE_DOG_SHIRO, ctx -> new DivineDogEntityRenderer<>(ctx, BoundlessAPI.id("textures/entity/divine_dog_white.png")));
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.GAMA, ctx -> new GamaEntityRenderer<>(ctx));
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.GRAPPLE, ctx -> new GrappleEntityRenderer(ctx));
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.OPEN, ctx -> new OpenEntityRenderer(ctx));
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.MALEVOLENT_SHRINE, MalevolentShrineEntityRenderer::new);
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.NAIL, NailEntityRenderer::new);
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.FINGER_BEARER, FingerBearerEntityRenderer::new);
        EntityRendererRegistry.INSTANCE.register(EntityRegistry.CURSED_ENERGY_ARROW, NailEntityRenderer::new);
    }
}
