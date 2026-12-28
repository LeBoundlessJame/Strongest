package com.boundless.config;

import com.boundless.BoundlessAPI;
import com.boundless.hero.finger_bearer.FingerBearerConfig;
import me.fzzyhmstrs.fzzy_config.config.Config;

public class HeroConfig extends Config {
    public HeroConfig() {
        super(BoundlessAPI.id("hero_config"));
    }

    public FingerBearerConfig FINGER_BEARER = new FingerBearerConfig();

    @Override
    public int defaultPermLevel() {
        return 4;
    }
}
