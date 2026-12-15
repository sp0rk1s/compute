package se.sp0rk1s.compute.flowingFluids;

// Minecraft
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

// Neoforge
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import java.util.Optional;

public abstract class MagneticSlurryFlowingFluid extends BaseFlowingFluid {
	public static final String ID = "magnetic_slurry";
	public static final String FLOWING_ID = "flowing_" + ID;

	protected MagneticSlurryFlowingFluid(Properties properties) {
		super(properties);
	}

	public static class Source extends MagneticSlurryFlowingFluid {
		public Source(BaseFlowingFluid.Properties properties) {
			super(properties);
		}

		@Override
		public int getAmount(FluidState state) {
			return 8;
		}

		@Override
		public boolean isSource(FluidState state) {
			return true;
		}
	}

	@Override
	public Optional<SoundEvent> getPickupSound() {
		return Optional.of(SoundEvents.BUCKET_FILL);
	}


	public static class Flowing extends MagneticSlurryFlowingFluid {
		public Flowing(Properties properties) {
			super(properties);
		}

		@Override
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		@Override
		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		@Override
		public boolean isSource(FluidState state) {
			return false;
		}
	}
}