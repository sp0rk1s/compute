package se.sp0rk1s.compute.registration;

// Minecraft
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;

// Neoforge
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

// Compute
import se.sp0rk1s.compute.Compute;
import se.sp0rk1s.compute.flowingFluids.*;
import se.sp0rk1s.compute.fluidtypes.*;

public class ModFluids {
	public static final DeferredRegister<Fluid> FLUIDS =
		DeferredRegister.create(BuiltInRegistries.FLUID, Compute.MOD_ID);

	public static final DeferredRegister<FluidType> FLUID_TYPES =
		DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, Compute.MOD_ID);

	// FLUID TYPES

	public static final DeferredHolder<FluidType, MagneticSlurryFluidType> MAGNETIC_SLURRY_TYPE =
		FLUID_TYPES.register(MagneticSlurryFlowingFluid.ID, () -> new MagneticSlurryFluidType(FluidType.Properties.create()));

	// FLUIDS

	public static final DeferredHolder<Fluid, MagneticSlurryFlowingFluid> SOURCE_MAGNETIC_SLURRY =
		FLUIDS.register(MagneticSlurryFlowingFluid.ID, () -> new MagneticSlurryFlowingFluid.Source(magneticFluidProperties()));

	public static final DeferredHolder<Fluid, MagneticSlurryFlowingFluid> FLOWING_MAGNETIC_SLURRY =
		FLUIDS.register(MagneticSlurryFlowingFluid.FLOWING_ID, () -> new MagneticSlurryFlowingFluid.Flowing(magneticFluidProperties()));

	public static BaseFlowingFluid.Properties magneticFluidProperties() {
		return new BaseFlowingFluid.Properties(
			MAGNETIC_SLURRY_TYPE,
			SOURCE_MAGNETIC_SLURRY,
			FLOWING_MAGNETIC_SLURRY
		)
			.bucket(ModItems.MAGNETIC_SLURRY_BUCKET)
			.block(ModBlocks.MAGNETIC_SLURRY_BLOCK)
			.tickRate(25)
			.levelDecreasePerBlock(2)
			.slopeFindDistance(2);
	}
}



