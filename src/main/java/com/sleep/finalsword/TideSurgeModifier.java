package com.sleep.finalsword;

import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** 潮涌强化：终剑的攻击范围每级 +50%，最高 4 级 */
public class TideSurgeModifier extends Modifier {
    public static final int MAX_LEVEL = 4;
    public static final float RANGE_PER_LEVEL = 0.5f;

    public static float getRangeMultiplier(IToolStackView tool) {
        int raw = tool.getModifiers().getLevel(FinalswordMod.TIDE_SURGE.getId());
        int level = Math.max(0, Math.min(MAX_LEVEL, raw));
        return 1.0f + RANGE_PER_LEVEL * level;
    }
}
