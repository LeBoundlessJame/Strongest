package com.boundless.hero.finger_bearer;

import com.boundless.BoundlessAPI;
import com.boundless.combat.CombatAbilities;
import com.boundless.combat.attack_modifiers.BlackFlashModifier;
import com.boundless.combat.attack_modifiers.CursedStrikeModifier;
import com.boundless.hero.api.Hero;
import com.boundless.hero.api.HeroData;
import com.boundless.hero.finger_bearer.technique.FingerBearerTechnique;
import com.boundless.hero.finger_bearer.technique.components.FingerBearerComponents;
import com.boundless.loadouts.AbilityKey;
import com.boundless.loadouts.AbilityLoadout;
import com.boundless.registry.ConfigRegistry;

public class FingerBearer extends Hero {
    public static FingerBearerConfig CONFIG = ConfigRegistry.HERO_CONFIG.FINGER_BEARER;

    public FingerBearer() {
        FingerBearerComponents.initialize();

        AbilityLoadout loadout = AbilityLoadout.builder()
                .ability(AbilityKey.ABILITY_ONE, FingerBearerTechnique.CURSED_ENERGY_ARROW)
                .ability(AbilityKey.ABILITY_TWO, FingerBearerTechnique.CURSED_ENERGY_BLAST)
                .ability(AbilityKey.ABILITY_THREE, FingerBearerTechnique.CURSED_STRIKE)
                .ability(AbilityKey.ATTACK, CombatAbilities.PUNCH)
                .ability(AbilityKey.USE, CombatAbilities.ROUNDHOUSE_KICK)
                .build();

        this.heroData = HeroData.builder()
                .name("finger_bearer")
                .defaultAbilityLoadout(loadout)
                .tickHandler(Hero::heroSprintHandler)
                .textureIdentifier(BoundlessAPI.textureID("finger_bearer"))
                .tickHandler(Hero::onHeroTick)
                .maxCursedEnergy(10000)
                .blackFlashChance(0.01f)
                .blackFlashDamageMultiplier(2.0f)
                .meleeStrength(CONFIG.meleeStrength.get())
                .bonus_health(CONFIG.health.get())
                .attackModifier(new BlackFlashModifier())
                .attackModifier(new CursedStrikeModifier())
                .build();

        this.registerHero();
    }
}
