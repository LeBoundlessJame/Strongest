package com.boundless.mixin;

import com.boundless.BoundlessAPI;
import com.boundless.client.anims.IAnimatedHero;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.HashMap;

@Mixin(AbstractClientPlayerEntity.class)
public class AbstractClientPlayerEntityMixin implements IAnimatedHero {
    @Unique
    private Identifier lastTriggeredAnimation = BoundlessAPI.id("null");
    @Unique
    private final HashMap<Identifier, Integer> animationPriorityMap = new HashMap<>();

    @Override
    public Identifier boundless$getLastTriggeredAnimation() {
        return this.lastTriggeredAnimation;
    }

    @Override
    public void boundless$setLastTriggeredAnimation(Identifier identifier) {
        this.lastTriggeredAnimation = identifier;
    }

    @Override
    public int boundless$getAnimationPriority(Identifier identifier, int defaultValue) {
        return this.animationPriorityMap.getOrDefault(identifier, defaultValue);
    }

    @Override
    public void boundless$setAnimationPriority(Identifier identifier, int priority) {
        this.animationPriorityMap.put(identifier, priority);
    }
}
