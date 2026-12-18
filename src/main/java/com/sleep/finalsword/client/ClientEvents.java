package com.sleep.finalsword.client;

import com.sleep.finalsword.FinalswordMod;
import com.sleep.finalsword.ZhongjianItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import slimeknights.tconstruct.library.client.model.tools.ToolModel;

@Mod.EventBusSubscriber(modid = FinalswordMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientEvents {
    @SubscribeEvent
    public static void onItemColors(RegisterColorHandlersEvent.Item event) {
        ToolModel.registerItemColors(event.getItemColors(), () -> FinalswordMod.ZHONGJIAN.get());
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ItemProperties.register(FinalswordMod.ZHONGJIAN.get(),
            new ResourceLocation(FinalswordMod.MODID, "charge"),
            (stack, level, entity, seed) -> {
                if (entity == null || !entity.m_6117_()) return 0.0F;
                if (entity.m_21211_() != stack) return 0.0F;
                float full = Math.max(1.0F, ZhongjianItem.getChargeTicks(stack));
                return Math.min(1.0F, (float) (stack.m_41779_() - entity.m_21212_()) / full);
            }));
    }
}
