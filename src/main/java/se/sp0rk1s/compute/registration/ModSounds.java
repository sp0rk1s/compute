package se.sp0rk1s.compute.registration;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import se.sp0rk1s.compute.Compute;

public class ModSounds {
	public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
		DeferredRegister.create(Registries.SOUND_EVENT, Compute.MOD_ID);

	public static final DeferredHolder<SoundEvent, SoundEvent> SPINNING_TAPE =
		SOUND_EVENTS.register("spinning_tape", SoundEvent::createVariableRangeEvent);
}
