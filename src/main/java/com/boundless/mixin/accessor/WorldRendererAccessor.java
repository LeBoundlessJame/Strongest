package com.boundless.mixin.accessor;

import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(net.minecraft.client.render.WorldRenderer.class)
public interface WorldRendererAccessor {
    @Accessor
    int getRegularEntityCount();
}
