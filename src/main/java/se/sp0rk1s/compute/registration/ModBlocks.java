package se.sp0rk1s.compute.registration;

// Neoforge

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

// Compute
import se.sp0rk1s.compute.Compute;
import se.sp0rk1s.compute.blocks.*;
import se.sp0rk1s.compute.flowingFluids.MagneticSlurryFlowingFluid;

public final class ModBlocks {
	public static final DeferredRegister.Blocks BLOCKS =
		DeferredRegister.createBlocks(Compute.MOD_ID);


	// BLOCK ENTITIES

	public static final DeferredBlock<TapeDriveBlock> TAPE_DRIVE =
		BLOCKS.registerBlock(TapeDriveBlock.ID, TapeDriveBlock::new);

	public static final DeferredBlock<HighSpeedTapeDriveBlock> HIGH_SPEED_TAPE_DRIVE =
		BLOCKS.registerBlock(HighSpeedTapeDriveBlock.ID, HighSpeedTapeDriveBlock::new);

	public static final DeferredBlock<VacuumTubeComputerBlock> COMPUTER =
		BLOCKS.registerBlock(VacuumTubeComputerBlock.ID, VacuumTubeComputerBlock::new);


	// OTHER

	public static final DeferredBlock<LiquidBlock> MAGNETIC_SLURRY_BLOCK =
		BLOCKS.registerBlock(
			MagneticSlurryFlowingFluid.ID,
			properties -> new LiquidBlock(ModFluids.SOURCE_MAGNETIC_SLURRY.get(), properties), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
		);
}