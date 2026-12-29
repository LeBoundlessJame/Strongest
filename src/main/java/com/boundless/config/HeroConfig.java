package com.boundless.config;

import com.boundless.BoundlessAPI;
import com.boundless.hero.finger_bearer.FingerBearerConfig;
import com.boundless.hero.nobara.technique.NobaraConfig;
import me.fzzyhmstrs.fzzy_config.config.Config;

public class HeroConfig extends Config {
    public HeroConfig() {
        super(BoundlessAPI.id("hero_config"));
    }

    public FingerBearerConfig fingerBearer = new FingerBearerConfig();
    public NobaraConfig nobara = new NobaraConfig();

    @Override
    public int defaultPermLevel() {
        return 4;
    }
}
