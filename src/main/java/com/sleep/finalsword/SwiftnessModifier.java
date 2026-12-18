package com.sleep.finalsword;

import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** 迅捷：蓄力终剑时不再减速 */
public class SwiftnessModifier extends Modifier {
    public static boolean isActive(IToolStackView tool) {
        return tool.getModifiers().getLevel(FinalswordMod.SWIFTNESS.getId()) > 0;
    }
}
