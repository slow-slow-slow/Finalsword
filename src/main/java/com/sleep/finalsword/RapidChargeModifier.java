package com.sleep.finalsword;

import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.build.ToolStatsModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap;
import slimeknights.tconstruct.library.tools.nbt.IToolContext;
import slimeknights.tconstruct.library.tools.stat.ModifierStatsBuilder;
import slimeknights.tconstruct.library.tools.stat.ToolStats;

/** 快速蓄力：每级减少 10% 蓄力时间（终剑的 charge_time 和弓的拉弓时间都算） */
public class RapidChargeModifier extends Modifier implements ToolStatsModifierHook {
    @Override
    protected void registerHooks(ModuleHookMap.Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.TOOL_STATS);
    }

    @Override
    public void addToolStats(IToolContext context, ModifierEntry modifier, ModifierStatsBuilder builder) {
        float reduction = Math.min(0.9f, 0.1f * modifier.getEffectiveLevel());
        FinalswordMod.CHARGE_TIME.percent(builder, -reduction);
        ToolStats.DRAW_SPEED.multiply(builder, 1.0f / (1.0f - reduction));
    }
}
