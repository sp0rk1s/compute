package se.sp0rk1s.compute.blockEntities;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import se.sp0rk1s.compute.blocks.TapeDriveBlock;
import se.sp0rk1s.compute.registration.ModBlockEntities;
import se.sp0rk1s.compute.registration.ModItems;

public class TapeDriveBlockEntity extends BlockEntity {
	public static final String ID = "tape_drive";

	public int position, previousPosition;

	public TapeDriveBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.TAPE_DRIVE.get(), pos, state);
	}

	public static void clientTick(Level level, BlockPos pos, BlockState state, TapeDriveBlockEntity blockEntity) {
		blockEntity.previousPosition = blockEntity.position;
		if (blockEntity.getBlockState().getValue(TapeDriveBlock.LOADED)){
			blockEntity.position += 1024;   // degrees per tick, change for speed
		}
		if (blockEntity.position >= 8388608) {
			blockEntity.position -= 8388608;
		}
	}

	public final ItemStackHandler tape = new ItemStackHandler(1) {
		@Override
		protected int getStackLimit(int slot, ItemStack stack) {
			return 1;
		}

		@Override
		protected void onContentsChanged(int slot) {
			super.onContentsChanged(slot);
		}

		@Override
		public boolean isItemValid(int slot, ItemStack stack) {
			return stack.is(ModItems.MAGNETIC_SPOOL);
		}
	};
}
