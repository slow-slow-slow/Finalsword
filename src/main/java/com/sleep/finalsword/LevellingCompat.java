package com.sleep.finalsword;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import pyre.tinkerslevellingaddon.config.Config;
import pyre.tinkerslevellingaddon.util.ToolLevellingUtil;
import pyre.tinkerslevellingaddon.util.ToolUtil;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

/** Optional bridge to Tinkers' Levelling Addon; only loaded when the addon is present. */
public final class LevellingCompat {
    private LevellingCompat() {}

    public static void awardAttackExperience(ServerPlayer player, ItemStack stack, LivingEntity target, float damageDealt) {
        if (damageDealt <= 0.0f) return;
        if (target instanceof ArmorStand) return;
        if (!Config.enableAttackingXp.get()) return;
        if (!Config.enablePvp.get() && target instanceof Player) return;
        if (target == player) return;
        if (!ToolUtil.hasImprovable(stack)) return;
        ToolStack tool = ToolStack.from(stack);
        if (tool.isBroken()) return;
        int xp = Config.damageDealt.get() ? Math.round(damageDealt) : 1;
        xp += Config.bonusAttackingXp.get();
        if (xp > 0) {
            ToolLevellingUtil.addExperience(tool, xp);
        }
    }
}
