package com.boundless.ability.generic;

import com.boundless.BoundlessAPI;
import com.boundless.ability.Ability;
import com.boundless.combat.HitEffects;
import com.boundless.registry.SoundRegistry;
import com.boundless.util.TickScheduler;
import com.boundless.util.AOEUtils;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.List;
import java.util.function.BiConsumer;

@Getter @Setter @Accessors(chain = true)
public class AOEAbility extends Ability {
    private Identifier animation;
    private float damage;
    private int impactTick = 10;
    private int duration = 10;
    private Vec3d radius = new Vec3d(3, 3, 3);
    private Vec3d knockback = new Vec3d(1, 0.5, 1);
    private BiConsumer<LivingEntity, LivingEntity> onHit = (user, target) -> {};
    private HitEffects hitEffects = new HitEffects(List.of(BoundlessAPI.id("melee_impact")), List.of(SoundRegistry.IMPACT_HEAVY_1));

    @Override
    public void activate(LivingEntity user) {
        if (user.getWorld().isClient) return;

        TickScheduler.schedule(user.getWorld(), this.impactTick, () -> activateAOE(user));
    }

    public void activateAOE(LivingEntity user) {
        AOEUtils.doAOEAttack(user, radius, damage, knockback, onHit, hitEffects);
    }

    @Override
    public Identifier getId() {
        return this.getId();
    }
}
