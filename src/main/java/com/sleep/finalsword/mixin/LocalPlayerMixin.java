package com.sleep.finalsword.mixin;

import com.sleep.finalsword.SwiftnessModifier;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    /** 带「迅捷」的终剑或弓，蓄力时不再把移动输入乘 0.2 */
    @Redirect(method = "m_8107_",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;m_6117_()Z"),
        remap = false)
    private boolean finalsword$noChargeSlowdown(LocalPlayer self) {
        boolean using = self.m_6117_();
        if (!using) return false;
        ItemStack stack = self.m_21211_();
        if (stack.m_41720_() instanceof IModifiable && SwiftnessModifier.isActive(ToolStack.from(stack))) {
            return false;
        }
        return true;
    }
}
