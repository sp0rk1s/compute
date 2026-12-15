package se.sp0rk1s.compute.items;

// Minecraft
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;

// Neoforge
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;

// Compuute
import se.sp0rk1s.compute.Compute;
import se.sp0rk1s.compute.registration.ModFluids;
import se.sp0rk1s.compute.registration.ModItems;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = Compute.MOD_ID)
public class MagneticSlurryBucketItem extends BucketItem {
	public static final String ID = "magnetic_slurry_bucket";

	public MagneticSlurryBucketItem(Properties properties) {
		super(ModFluids.SOURCE_MAGNETIC_SLURRY.get(), properties
			.rarity(Rarity.COMMON)
			.stacksTo(1)
			.craftRemainder(Items.BUCKET)
		);
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(
			Capabilities.FluidHandler.ITEM,
			(stack, context) -> new FluidBucketWrapper(stack),
			ModItems.MAGNETIC_SLURRY_BUCKET.get()
		);
	}

	@Override
	protected void playEmptySound(@Nullable Player player, LevelAccessor level, BlockPos pos) {
		SoundEvent sound = this.content.getFluidType().getSound(player, level, pos, SoundActions.BUCKET_EMPTY);
		if (sound == null) {
			sound = SoundEvents.BUCKET_EMPTY;
		}
		level.playSound(player, pos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);
		level.gameEvent(player, GameEvent.FLUID_PLACE, pos);
	}
}