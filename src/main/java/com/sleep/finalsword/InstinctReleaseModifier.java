package com.sleep.finalsword;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeDamageModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.ranged.ProjectileLaunchModifierHook;
import slimeknights.tconstruct.library.modifiers.impl.NoLevelsModifier;
import slimeknights.tconstruct.library.module.ModuleHookMap;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

@Mod.EventBusSubscriber(modid = FinalswordMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class InstinctReleaseModifier extends NoLevelsModifier implements MeleeDamageModifierHook, ProjectileLaunchModifierHook {
    @Override
    protected void registerHooks(ModuleHookMap.Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.MELEE_DAMAGE, ModifierHooks.PROJECTILE_LAUNCH);
    }

    @Override
    public float getMeleeDamage(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float baseDamage, float damage) {
        LivingEntity attacker = context.getAttacker();
        if (attacker != null && attacker.m_20072_()) {
            return damage * 1.5f;
        }
        return damage;
    }

    @Override
    public void onProjectileLaunch(IToolStackView tool, ModifierEntry modifier, LivingEntity shooter, Projectile projectile, AbstractArrow arrow, ModDataNBT persistentData, boolean primary) {
        if (arrow != null && shooter.m_20072_()) {
            arrow.m_36781_(arrow.m_36789_() * 1.5);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (!player.m_6084_() || !player.m_6117_()) return;
        ItemStack stack = player.m_21211_();
        if (!(stack.m_41720_() instanceof IModifiable)) return;
        ToolStack tool = ToolStack.from(stack);
        if (tool.getModifiers().getLevel(FinalswordMod.INSTINCT_RELEASE.getId()) <= 0) return;
        UseAnim anim = stack.m_41780_();
        if (anim != UseAnim.BOW && anim != UseAnim.CROSSBOW) return;
        float full;
        if (stack.m_41720_() instanceof ZhongjianItem) {
            full = ZhongjianItem.getChargeTicks(stack);
        } else {
            int drawtime = tool.getPersistentData().getInt(new net.minecraft.resources.ResourceLocation("tconstruct", "drawtime"));
            full = drawtime > 0 ? drawtime : (anim == UseAnim.CROSSBOW ? 25.0f : 20.0f);
        }
        int elapsed = stack.m_41779_() - player.m_21212_();
        if (elapsed >= full) {
            player.m_21253_();
        }
    }
}
