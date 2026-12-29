package com.boundless.client.hud;

import com.boundless.BoundlessAPI;
import com.boundless.client.util.GUIUtils;
import com.boundless.hero.nanami.technique.RatioComponents;
import com.boundless.hero.nanami.technique.RatioSkillcheck;
import com.boundless.hero.nobara.technique.components.StrawdollComponents;
import com.boundless.util.HeroUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;

public class NobaraHUD {
    private static final Identifier CURSED_NAIL = BoundlessAPI.hudPNG("cursed_nail");
    private static final Identifier NAIL = BoundlessAPI.hudPNG("nail");

    public static void render(MinecraftClient client, DrawContext context, RenderTickCounter renderTickCounter) {
        Integer nailCount = HeroUtils.getHeroStack(client.player).get(StrawdollComponents.NAIL_COUNT);
        if (nailCount == null) return;

        int x = context.getScaledWindowWidth() / 2 - 8;
        int y = context.getScaledWindowHeight() / 2 + 8;

        context.drawTexture(CURSED_NAIL, x, y, 0, 0, 16, 16, 16, 16);
        GUIUtils.drawLabelledOutlinedText(context, client, nailCount.toString(), 0xffffff, x + 9, y + 11, 0, 0, 0.0f);
    }
}
