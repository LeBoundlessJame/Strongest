package com.boundless.hero.todo.technique.abilities;

import com.boundless.ability.generic.MenuToggleAbility;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.util.ComponentUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;

public class SelectTargetMenu extends MenuToggleAbility {
    @Override
    public Text getDisplayText(LivingEntity user) {
        return ComponentUtils.getOr(user, DataComponentRegistry.MENU_TOGGLE,false) ? Text.of("Target selection ON") : Text.of("Target selection OFF");
    }
}
