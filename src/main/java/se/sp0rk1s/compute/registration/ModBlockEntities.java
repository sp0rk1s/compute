package se.sp0rk1s.compute.registration;

// Minecraft

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

// Compute
import se.sp0rk1s.compute.Compute;
import se.sp0rk1s.compute.blockEntities.*;
import se.sp0rk1s.compute.blocks.*;

// Java
import java.util.function.Supplier;

public final class ModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
		DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Compute.MOD_ID);

	// BLOCK ENTITIES

	public static final Supplier<BlockEntityType<TapeDriveBlockEntity>> TAPE_DRIVE =
		BLOCK_ENTITIES.register(TapeDriveBlock.ID, () ->
			BlockEntityType.Builder.of(TapeDriveBlockEntity::new, ModBlocks.TAPE_DRIVE.get()).build(null)
		);

	public static final Supplier<BlockEntityType<HighSpeedTapeDriveBlockEntity>> HIGH_SPEED_TAPE_DRIVE =
		BLOCK_ENTITIES.register(HighSpeedTapeDriveBlock.ID, () ->
			BlockEntityType.Builder.of(HighSpeedTapeDriveBlockEntity::new, ModBlocks.HIGH_SPEED_TAPE_DRIVE.get()).build(null)
		);

	public static final Supplier<BlockEntityType<VacuumTubeComputerBlockEntity>> COMPUTER =
		BLOCK_ENTITIES.register(VacuumTubeComputerBlock.ID, () ->
			BlockEntityType.Builder.of(VacuumTubeComputerBlockEntity::new, ModBlocks.COMPUTER.get()).build(null)
		);
}