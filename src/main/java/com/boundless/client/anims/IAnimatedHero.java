package com.boundless.client.anims;

import net.minecraft.util.Identifier;

public interface IAnimatedHero { ;
    Identifier boundless$getLastTriggeredAnimation();
    void boundless$setLastTriggeredAnimation(Identifier identifier);
    int boundless$getAnimationPriority(Identifier identifier, int defaultValue);
    void boundless$setAnimationPriority(Identifier identifier, int priority);
}
