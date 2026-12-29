package com.boundless.util;

import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedFloat;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedNumber;

public class ConfigUtils {
    public static ValidatedInt intField(int value) {
        return new ValidatedInt(value, Integer.MAX_VALUE, Integer.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
    }

    public static ValidatedFloat floatField(float value) {
        return new ValidatedFloat(value, Float.MAX_VALUE, Float.MIN_VALUE, ValidatedNumber.WidgetType.TEXTBOX);
    }
}
