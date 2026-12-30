package com.boundless.hero.nobara;

import com.boundless.BoundlessAPI;
import com.boundless.combat.CombatAbilities;
import com.boundless.combat.attack_modifiers.BlackFlashModifier;
import com.boundless.combat.attack_modifiers.ResonanceTrackingModifier;
import com.boundless.hero.api.Hero;
import com.boundless.hero.api.HeroData;
import com.boundless.hero.nobara.technique.NobaraConfig;
import com.boundless.hero.nobara.technique.StrawdollTechnique;
import com.boundless.hero.nobara.technique.components.StrawdollComponents;
import com.boundless.loadouts.AbilityKey;
import com.boundless.loadouts.AbilityLoadout;
import com.boundless.registry.ConfigRegistry;
import me.fzzyhmstrs.fzzy_config.config.ConfigSection;

public class Nobara extends Hero {
    public static NobaraConfig CONFIG = ConfigRegistry.HERO_CONFIG.nobara;

    public Nobara() {
        StrawdollComponents.initialize();

        AbilityLoadout loadout = AbilityLoadout.builder()
                .ability(AbilityKey.ABILITY_ONE, StrawdollTechnique.HAIRPIN)
                .ability(AbilityKey.ABILITY_TWO, StrawdollTechnique.RESONANCE)
                .ability(AbilityKey.ABILITY_THREE, StrawdollTechnique.THROW_NAIL)
                .ability(AbilityKey.ABILITY_FOUR, StrawdollTechnique.TRIPLE_NAIL_THROW)
                .ability(AbilityKey.ATTACK, CombatAbilities.PUNCH)
                .ability(AbilityKey.USE, CombatAbilities.ROUNDHOUSE_KICK)
                .build();

        this.heroData = HeroData.builder()
                .name("nobara")
                .defaultAbilityLoadout(loadout)
                .tickHandler(Hero::heroSprintHandler)
                .modelIdentifier(BoundlessAPI.modelID("nobara"))
                .textureIdentifier(BoundlessAPI.textureID("nobara"))
                .tickHandler(Hero::onHeroTick)
                .maxCursedEnergy(15000)
                .blackFlashChance(0.04f)
                .blackFlashDamageMultiplier(2.0f)
                .meleeStrength(CONFIG.meleeStrength.get())
                .bonus_health(CONFIG.health.get())
                .attackModifier(new BlackFlashModifier())
                .attackModifier(new ResonanceTrackingModifier())
                .build();

        this.registerHero();
    }
}
