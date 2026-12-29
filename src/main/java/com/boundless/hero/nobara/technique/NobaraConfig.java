package com.boundless.hero.nobara.technique;

import com.boundless.util.ConfigUtils;
import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedFloat;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedNumber;

public class NobaraConfig extends ConfigSection {
    public NobaraConfig() {
        super();
    }

    public ValidatedFloat meleeStrength = ConfigUtils.floatField(18.0f);
    public ValidatedFloat health = ConfigUtils.floatField(530);
    public ValidatedInt nailCapacity = ConfigUtils.intField(18);
    public ValidatedInt nailRegenerationTime = ConfigUtils.intField(80);

    public DamageConfig damageConfig = new DamageConfig();
    public CooldownConfig cooldownConfig = new CooldownConfig();
    public CostConfig costConfig = new CostConfig();

    public static class CooldownConfig extends ConfigSection {
        public ValidatedInt hairpin = ConfigUtils.intField(20);
        public ValidatedInt resonance = ConfigUtils.intField(300);
        public ValidatedInt nailThrow = ConfigUtils.intField(20);
        public ValidatedInt tripleNailThrow = ConfigUtils.intField(160);
    }

    public static class DamageConfig extends ConfigSection {
        public ValidatedFloat damagePerNail = ConfigUtils.floatField(7.5f);
        public ValidatedFloat nailExplosion = ConfigUtils.floatField(20);
        public ValidatedFloat resonance = ConfigUtils.floatField(80);
        public ValidatedFloat resonanceMaxHealthPercentage = ConfigUtils.floatField(10);
    }

    public static class CostConfig extends ConfigSection {
        public ValidatedInt hairpin = ConfigUtils.intField(50);
        public ValidatedInt resonance = ConfigUtils.intField(800);
        public ValidatedInt nailThrow = ConfigUtils.intField(20);
        public ValidatedInt tripleNailThrow = ConfigUtils.intField(60);
    }
}