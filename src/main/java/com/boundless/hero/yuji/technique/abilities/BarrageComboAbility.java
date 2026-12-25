package com.boundless.hero.yuji.technique.abilities;

import com.boundless.BoundlessAPI;
import com.boundless.ability.Ability;
import com.boundless.mechanics.ComboManager;
import com.boundless.registry.DataComponentRegistry;
import com.boundless.util.AnimationPacketUtils;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class BarrageComboAbility extends Ability {
    public String target = "LLLRR";

    @Override
    public void activate(LivingEntity user) {
        AnimationPacketUtils.playSyncedAnimation(user, BoundlessAPI.id("barrage_combo"));
        ComboManager.resetProgress(user, DataComponentRegistry.MELEE_COMBO);
    }

    @Override
    public Identifier getId() {
        return BoundlessAPI.id("barrage_combo");
    }

    @Override
    public boolean canActivate(LivingEntity user) {
        return ComboManager.getProgress(user, DataComponentRegistry.MELEE_COMBO).equals(target);
    }

    @Override
    public Text getDisplayText(LivingEntity user) {
        return Text.literal("Barrage: ").append(ComboManager.formattedComboText(target, ComboManager.getProgress(user, DataComponentRegistry.MELEE_COMBO)));
    }
}
