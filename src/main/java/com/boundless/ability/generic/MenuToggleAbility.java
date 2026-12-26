package com.boundless.ability.generic;

import com.boundless.BoundlessAPI;
import com.boundless.ability.Ability;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.util.ComponentUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class MenuToggleAbility extends Ability {
    @Override
    public void activate(LivingEntity user) {
        if (user.getWorld().isClient) return;
        ComponentUtils.toggleBoolean(user, DataComponentRegistry.MENU_TOGGLE,false);
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("menu_toggle");
    }

    public Text getDisplayText(LivingEntity user) {
        return ComponentUtils.getOr(user, DataComponentRegistry.MENU_TOGGLE,false) ? Text.of("Open menu") : Text.of("Close menu");
    }

    @Override
    public long getCooldown(LivingEntity user) {
        return 5;
    }
}
