package com.boundless.hero.todo;

import com.boundless.BoundlessAPI;
import com.boundless.combat.CombatAbilities;
import com.boundless.combat.attack_modifiers.BlackFlashModifier;
import com.boundless.hero.api.Hero;
import com.boundless.hero.api.HeroData;
import com.boundless.hero.todo.technique.TodoTechnique;
import com.boundless.hero.todo.technique.components.BoogieWoogieComponents;
import com.boundless.loadouts.AbilityKey;
import com.boundless.loadouts.AbilityLoadout;

public class Todo extends Hero {
    public Todo() {
        BoogieWoogieComponents.initialize();

        AbilityLoadout loadout = AbilityLoadout.builder()
                .ability(AbilityKey.ABILITY_ONE, TodoTechnique.BOOGIE_WOOGIE)
                .ability(AbilityKey.ABILITY_THREE, TodoTechnique::getSwapEnabled)
                .ability(AbilityKey.ABILITY_TWO, CombatAbilities.DROPKICK)
                .ability(AbilityKey.ABILITY_FOUR, TodoTechnique.SELECT_TARGET_MENU)
                .ability(AbilityKey.ATTACK, TodoTechnique::getLeftClickAbility)
                .ability(AbilityKey.USE, TodoTechnique::getRightClickAbility)
                .build();

        this.heroData = HeroData.builder()
                .name("todo")
                .defaultAbilityLoadout(loadout)
                .tickHandler(Hero::heroSprintHandler)
                .modelIdentifier(BoundlessAPI.modelID("todo"))
                .textureIdentifier(BoundlessAPI.textureID("todo"))
                .tickHandler(Hero::onHeroTick)
                .maxCursedEnergy(5000)
                .blackFlashChance(0.04f)
                .blackFlashDamageMultiplier(2.0f)
                .meleeStrength(22)
                .bonus_health(630)
                .bonus_size(0.1f)
                .attackModifier(new BlackFlashModifier())
                .build();

        this.registerHero();
    }
}
