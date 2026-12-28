package com.boundless.hero.finger_bearer.technique.abilities;

import com.boundless.BoundlessAPI;
import com.boundless.ability.generic.AOEAbility;
import com.boundless.combat.HitEffects;
import com.boundless.hero.finger_bearer.FingerBearer;
import com.boundless.util.CombatUtils;
import com.boundless.util.EffekUtils;
import com.boundless.util.ServerAnimationUtils;
import com.boundless.util.TickScheduler;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.WorldEvents;

@Getter @Setter @Accessors(chain = true)
public class CursedEnergyBlastAbility extends AOEAbility {
    public CursedEnergyBlastAbility() {
        this.setRadius(new Vec3d(5, 3, 5));
        this.setDamage(FingerBearer.CONFIG.damageConfig.cursedEnergyBlast.get());
        this.setImpactTick(35);
        this.setHitEffects(new HitEffects());
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("cursed_energy_blast");
    }

    // Todo: I hate the unclearness of 'activate' vs 'activateAOE'. Definitely gonna clear this up soon frfr
    @Override
    public void activate(LivingEntity user) {
        super.activate(user);
        ServerAnimationUtils.playSyncedAnimation(user, BoundlessAPI.id("cursed_energy_blast"));
        CombatUtils.slow(user, 25, 2);
    }

    public void activateAOE(LivingEntity user) {
        super.activateAOE(user);
        TickScheduler.schedule(user.getWorld(), 25, () -> {
            EffekUtils.playEffect(BoundlessAPI.id("cursed_energy_blast"), user, user.getPos(), new Vec3d(0.5f, 0.5f, 0.5f));
            user.getWorld().syncWorldEvent(WorldEvents.SMASH_ATTACK, user.getSteppingPos(), 750);
        });
    }

    public int getCost(LivingEntity user) {
        return FingerBearer.CONFIG.costConfig.cursedEnergyBlast.get();
    }

    public long getCooldown(LivingEntity user) {
        return FingerBearer.CONFIG.cooldownConfig.cursedEnergyBlast.get();
    }

    @Override
    public Text getDisplayText(LivingEntity user) {
        return Text.of("Cursed Energy Blast");
    }
}
