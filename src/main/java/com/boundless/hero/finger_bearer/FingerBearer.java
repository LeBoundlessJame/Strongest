package com.boundless.hero.finger_bearer;

import com.boundless.BoundlessAPI;
import com.boundless.combat.CombatAbilities;
import com.boundless.combat.attack_modifiers.BlackFlashModifier;
import com.boundless.combat.attack_modifiers.ResonanceTrackingModifier;
import com.boundless.hero.api.Hero;
import com.boundless.hero.api.HeroData;
import com.boundless.hero.finger_bearer.technique.FingerBearerTechnique;
import com.boundless.hero.nobara.technique.StrawdollTechnique;
import com.boundless.hero.nobara.technique.components.StrawdollComponents;
import com.boundless.loadouts.AbilityKey;
import com.boundless.loadouts.AbilityLoadout;

public class FingerBearer extends Hero {
    public FingerBearer() {
        StrawdollComponents.initialize();

        AbilityLoadout loadout = AbilityLoadout.builder()
                .ability(AbilityKey.ABILITY_ONE, FingerBearerTechnique.CURSED_ENERGY_ARROW)
                .ability(AbilityKey.ABILITY_TWO, FingerBearerTechnique.CURSED_ENERGY_BLAST)
                .ability(AbilityKey.ATTACK, CombatAbilities.PUNCH)
                .ability(AbilityKey.USE, CombatAbilities.ROUNDHOUSE_KICK)
                .build();

        this.heroData = HeroData.builder()
                .name("finger_bearer")
                .defaultAbilityLoadout(loadout)
                .tickHandler(Hero::heroSprintHandler)
                .textureIdentifier(BoundlessAPI.textureID("finger_bearer"))
                .tickHandler(Hero::onHeroTick)
                .maxCursedEnergy(15000)
                .blackFlashChance(0.04f)
                .blackFlashDamageMultiplier(2.0f)
                .meleeStrength(22)
                .bonus_health(680)
                .attackModifier(new BlackFlashModifier())
                .attackModifier(new ResonanceTrackingModifier())
                .build();

        this.registerHero();
    }
}
