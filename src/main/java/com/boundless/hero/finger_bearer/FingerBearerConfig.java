package com.boundless.hero.finger_bearer;

import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedFloat;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedNumber;

public class FingerBearerConfig extends ConfigSection {
    public FingerBearerConfig() {
        super();
    }

    public ValidatedFloat meleeStrength = new ValidatedFloat(21, Float.MAX_VALUE, Float.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
    public ValidatedFloat health = new ValidatedFloat(580, Float.MAX_VALUE, Float.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);

    public AbilityDamageConfig abilityDamageConfig = new AbilityDamageConfig();
    public AbilityCooldownConfig abilityCooldownConfig = new AbilityCooldownConfig();

    public static class AbilityCooldownConfig extends ConfigSection {
        public ValidatedInt cursedEnergyArrow = new ValidatedInt(40, Integer.MAX_VALUE, Integer.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
        public ValidatedInt cursedEnergyBlast = new ValidatedInt(300, Integer.MAX_VALUE, Integer.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
        public ValidatedInt cursedStrike = new ValidatedInt(300, Integer.MAX_VALUE, Integer.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
    }

    public static class AbilityDamageConfig extends ConfigSection {
        public ValidatedFloat cursedEnergyArrow = new ValidatedFloat(50.0f, Float.MAX_VALUE, Float.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
        public ValidatedFloat cursedEnergyBlast = new ValidatedFloat(160.0f, Float.MAX_VALUE, Float.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
        public ValidatedFloat cursedStrikeMultiplier = new ValidatedFloat(2.0f, Float.MAX_VALUE, Float.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
    }
}