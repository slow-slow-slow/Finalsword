package com.sleep.finalsword;

import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.fml.ModList;
import slimeknights.tconstruct.library.tools.definition.ToolDefinition;
import slimeknights.tconstruct.library.tools.item.ModifiableItem;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

public class ZhongjianItem extends ModifiableItem {
    private static final double BASE_RANGE = 20.0;

    public static float getChargeTicks(ItemStack stack) {
        return Math.max(1.0f, ToolStack.from(stack).getStats().get(FinalswordMod.CHARGE_TIME));
    }

    public ZhongjianItem(Properties properties, ToolDefinition definition) {
        super(properties, definition);
    }

    @Override
    public UseAnim m_6164_(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public int m_8105_(ItemStack stack) {
        return Integer.MAX_VALUE;
    }

    @Override
    public InteractionResultHolder<ItemStack> m_7203_(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.m_21120_(hand);
        if (ToolStack.from(stack).isBroken()) {
            return InteractionResultHolder.m_19100_(stack);
        }
        player.m_6672_(hand);
        return InteractionResultHolder.m_19096_(stack);
    }

    @Override
    public void m_5551_(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (level.m_5776_() || !(entity instanceof ServerPlayer player)) return;
        int elapsed = m_8105_(stack) - timeLeft;
        float charge = Math.min(1.0f, (float) elapsed / getChargeTicks(stack));
        if (charge <= 0.0f) return;

        double px = player.m_20185_();
        double py = player.m_20186_();
        double pz = player.m_20189_();
        ToolStack tool = ToolStack.from(stack);
        double range = BASE_RANGE * TideSurgeModifier.getRangeMultiplier(tool);
        double rangeSq = range * range;
        AABB area = new AABB(px - range, py - range, pz - range, px + range, py + range, pz + range);
        List<Entity> nearby = level.m_6249_(player, area, e -> e instanceof LivingEntity && e.m_6084_());
        float damage = (float) (player.m_21133_(Attributes.f_22281_) * 2.0 * charge);
        if (tool.getModifiers().getLevel(FinalswordMod.INSTINCT_RELEASE.getId()) > 0 && player.m_20072_()) {
            damage *= 1.5f;
        }
        if (damage <= 0.0f) return;

        for (Entity e : nearby) {
            if (!(e instanceof LivingEntity target)) continue;
            if (target instanceof Player) continue;
            if (target.m_20275_(px, py, pz) > rangeSq) continue;
            float before = target.m_21223_();
            boolean hurt = target.m_6469_(player.m_269291_().m_269075_(player), damage);
            if (hurt && ModList.get().isLoaded("tinkerslevellingaddon")) {
                float dealt = before - target.m_21223_();
                LevellingCompat.awardAttackExperience(player, stack, target, dealt);
            }
        }
    }
}
