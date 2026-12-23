package com.boundless.ability.generic;

import com.boundless.BoundlessAPI;
import com.boundless.ability.TechniqueAbility;
import com.boundless.mechanics.ShikigamiManager;
import com.boundless.util.Shikigami;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class SummonShikigamiAbility<T extends TameableEntity & Shikigami> extends TechniqueAbility {
    private EntityType<T> shikigamiType;
    private int cooldown;
    public int cost;

    public SummonShikigamiAbility(EntityType<T> shikigamiType, int cost, int cooldown) {
        this.shikigamiType = shikigamiType;
        this.cooldown = cooldown;
        this.cost = cost;
    }

    @Override
    public void activate(LivingEntity user) {
        ShikigamiManager.toggleShikigami(user, this.shikigamiType);
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("summon_" + shikigamiType.toString());
    }

    @Override
    public Text getDisplayText(LivingEntity user) {
        return Text.literal("Summon " + Text.translatable(shikigamiType.getTranslationKey()).getString());
    }

    @Override
    public long getCooldown(LivingEntity user) {
        return this.cooldown;
    }

    @Override
    public int getCost(LivingEntity user) {
        return this.cost;
    }
}
