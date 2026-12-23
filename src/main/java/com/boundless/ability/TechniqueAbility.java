package com.boundless.ability;

import com.boundless.mechanics.CooldownManager;
import com.boundless.mechanics.CursedEnergyManager;
import com.boundless.registry.StatusEffectRegistry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public abstract class TechniqueAbility {
    public abstract void activate(LivingEntity user);
    public abstract Identifier getId();
    public Text getDisplayText(LivingEntity user) { return null; }

    public final void use(LivingEntity user) {
        if (!canActivate(user)) return;
        activate(user);

        boolean isCreative = user instanceof PlayerEntity player && player.isCreative();

        if (this.getCost(user) > 0 && !isCreative) CursedEnergyManager.addCursedEnergy(user, -this.getCost(user));
        CooldownManager.setAbilityCooldownIfHigher(user, this.getId(), this.getCooldown(user));
        if (!canUseAlongsideAtTheSameTimeAsOtherAbilities())
            CooldownManager.setAbilityDuration(user, getDuration(user));
    }

    public boolean canActivate(LivingEntity user) {
        boolean isCreative = user instanceof PlayerEntity player && player.isCreative();

        return !CooldownManager.isOnCooldown(user, this.getId())
                && (canUseAlongsideAtTheSameTimeAsOtherAbilities() && !CooldownManager.isBusy(user))
                && (this.getCost(user) == 0 || isCreative || CursedEnergyManager.getCursedEnergy(user) >= this.getCost(user))
                && !user.hasStatusEffect(StatusEffectRegistry.STUN);
    }

    public long getCooldown(LivingEntity user) {
        return 0;
    }

    /**
     * The maximum duration of your ability, before another ability can be used.
     * If the duration of your ability can be changed mid-use you can set this to a high number,
     * and use {@link CooldownManager#stopUsingAbility(LivingEntity)} once the ability is done.
     */
    public int getDuration(LivingEntity user) {
        return 1;
    }

    /**
     * When true makes it so that this ability can be used even if another one is active.
     * The idea is that some abilities are very minor, like for example a skill check that makes your next attack stronger.
     * So since these kinds of abilities don't have their own player animations it's fine for them to be able to trigger on top of other abilities.
     */
    public boolean canUseAlongsideAtTheSameTimeAsOtherAbilities() {
        return false;
    }

    public int getCost(LivingEntity user) {
        return 0;
    }
}
