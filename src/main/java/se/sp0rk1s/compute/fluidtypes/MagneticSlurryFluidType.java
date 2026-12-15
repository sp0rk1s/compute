package se.sp0rk1s.compute.fluidtypes;

import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;
import se.sp0rk1s.compute.Compute;

public class MagneticSlurryFluidType extends FluidType {
	public static final String ID = "magnetic_slurry";

	public MagneticSlurryFluidType(Properties properties) {
		super(applyProperties(properties));
	}

	public static Properties applyProperties(Properties properties) {
		return properties
			.descriptionId("fluid." + Compute.MOD_ID + "." + ID)
			.canPushEntity(true)
			.canSwim(false)
			.density(2000)
			.viscosity(3000)
			.sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY);
	}
}