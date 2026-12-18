package com.sleep.finalsword;

import java.util.function.Consumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FinalswordFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, FinalswordMod.MODID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(ForgeRegistries.FLUIDS, FinalswordMod.MODID);

    public static final RegistryObject<FluidType> MOLTEN_OCEAN_TYPE = FLUID_TYPES.register("molten_ocean",
        () -> new FinalswordFluidType(FluidType.Properties.create()
            .descriptionId("fluid.finalsword.molten_ocean")
            .density(2000).viscosity(6000).temperature(1050).lightLevel(10),
            "molten_ocean"));
    public static final RegistryObject<FluidType> MOLTEN_SEA_CRYSTAL_TYPE = FLUID_TYPES.register("molten_sea_crystal",
        () -> new FinalswordFluidType(FluidType.Properties.create()
            .descriptionId("fluid.finalsword.molten_sea_crystal")
            .density(2500).viscosity(7000).temperature(1150).lightLevel(12),
            "molten_sea_crystal"));

    public static final RegistryObject<ForgeFlowingFluid> MOLTEN_OCEAN = FLUIDS.register("molten_ocean",
        () -> new ForgeFlowingFluid.Source(moltenOceanProperties()));
    public static final RegistryObject<ForgeFlowingFluid> MOLTEN_OCEAN_FLOWING = FLUIDS.register("flowing_molten_ocean",
        () -> new ForgeFlowingFluid.Flowing(moltenOceanProperties()));
    public static final RegistryObject<ForgeFlowingFluid> MOLTEN_SEA_CRYSTAL = FLUIDS.register("molten_sea_crystal",
        () -> new ForgeFlowingFluid.Source(moltenSeaCrystalProperties()));
    public static final RegistryObject<ForgeFlowingFluid> MOLTEN_SEA_CRYSTAL_FLOWING = FLUIDS.register("flowing_molten_sea_crystal",
        () -> new ForgeFlowingFluid.Flowing(moltenSeaCrystalProperties()));

    private static ForgeFlowingFluid.Properties moltenOceanProperties() {
        return new ForgeFlowingFluid.Properties(MOLTEN_OCEAN_TYPE, MOLTEN_OCEAN, MOLTEN_OCEAN_FLOWING)
            .slopeFindDistance(2).levelDecreasePerBlock(2).tickRate(10);
    }

    private static ForgeFlowingFluid.Properties moltenSeaCrystalProperties() {
        return new ForgeFlowingFluid.Properties(MOLTEN_SEA_CRYSTAL_TYPE, MOLTEN_SEA_CRYSTAL, MOLTEN_SEA_CRYSTAL_FLOWING)
            .slopeFindDistance(2).levelDecreasePerBlock(2).tickRate(10);
    }

    public static class FinalswordFluidType extends FluidType {
        private final String texture;

        public FinalswordFluidType(Properties properties, String texture) {
            super(properties);
            this.texture = texture;
        }

        @Override
        public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
            consumer.accept(new IClientFluidTypeExtensions() {
                @Override
                public ResourceLocation getStillTexture() {
                    return new ResourceLocation(FinalswordMod.MODID, "fluid/" + texture + "_still");
                }

                @Override
                public ResourceLocation getFlowingTexture() {
                    return new ResourceLocation(FinalswordMod.MODID, "fluid/" + texture + "_flowing");
                }

                @Override
                public int getTintColor() {
                    return 0xFFFFFFFF;
                }
            });
        }
    }
}
