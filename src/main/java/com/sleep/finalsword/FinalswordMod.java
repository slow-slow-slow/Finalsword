package com.sleep.finalsword;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import slimeknights.tconstruct.library.modifiers.util.ModifierDeferredRegister;
import slimeknights.tconstruct.library.modifiers.util.StaticModifier;
import slimeknights.tconstruct.library.tools.definition.ToolDefinition;
import slimeknights.tconstruct.library.tools.item.ModifiableItem;
import slimeknights.tconstruct.library.tools.stat.FloatToolStat;
import slimeknights.tconstruct.library.tools.stat.ToolStatId;
import slimeknights.tconstruct.library.tools.stat.ToolStats;

@Mod(FinalswordMod.MODID)
public class FinalswordMod {
    public static final String MODID = "finalsword";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.f_279569_, MODID);
    public static final ModifierDeferredRegister MODIFIERS = ModifierDeferredRegister.create(MODID);

    public static final StaticModifier<InstinctReleaseModifier> INSTINCT_RELEASE = MODIFIERS.register("instinct_release", InstinctReleaseModifier::new);
    public static final StaticModifier<TideSurgeModifier> TIDE_SURGE = MODIFIERS.register("tide_surge", TideSurgeModifier::new);
    public static final StaticModifier<SwiftnessModifier> SWIFTNESS = MODIFIERS.register("swiftness", SwiftnessModifier::new);
    public static final StaticModifier<RapidChargeModifier> RAPID_CHARGE = MODIFIERS.register("rapid_charge", RapidChargeModifier::new);
    /** 终剑蓄满所需 tick，默认 20；后续材料/修改器可通过工具属性改它 */
    public static final FloatToolStat CHARGE_TIME = ToolStats.register(new FloatToolStat(new ToolStatId(MODID, "charge_time"), 0x66FFCC, 20.0f, 1.0f, 200.0f));

    public static final ToolDefinition ZHONGJIAN_DEF = ToolDefinition.create(new ResourceLocation(MODID, "zhongjian"));
    public static final RegistryObject<ModifiableItem> ZHONGJIAN = ITEMS.register("zhongjian",
        () -> new ZhongjianItem(new Item.Properties().m_41487_(1), ZHONGJIAN_DEF));
    public static final RegistryObject<Item> OCEAN_INGOT = ITEMS.register("ocean_ingot",
        () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SEA_CRYSTAL_INGOT = ITEMS.register("sea_crystal_ingot",
        () -> new Item(new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("main", () -> CreativeModeTab.builder()
        .m_257941_(Component.m_237115_("itemGroup.finalsword"))
        .m_257737_(() -> new ItemStack(ZHONGJIAN.get()))
        .m_257501_((params, out) -> {
            out.m_246326_(ZHONGJIAN.get());
            out.m_246326_(OCEAN_INGOT.get());
            out.m_246326_(SEA_CRYSTAL_INGOT.get());
        })
        .m_257652_());

    public FinalswordMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        TABS.register(bus);
        MODIFIERS.register(bus);
        FinalswordFluids.FLUID_TYPES.register(bus);
        FinalswordFluids.FLUIDS.register(bus);
    }
}
