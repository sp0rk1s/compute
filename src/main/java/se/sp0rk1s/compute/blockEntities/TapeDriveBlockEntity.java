package se.sp0rk1s.compute.blockEntities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import se.sp0rk1s.compute.blocks.TapeDriveBlock;
import se.sp0rk1s.compute.registration.ModBlockEntities;
import se.sp0rk1s.compute.registration.ModItems;

import javax.annotation.Nullable;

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

	@Override
	protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
		super.saveAdditional(tag, registries);
		tag.put("tape", this.tape.serializeNBT(registries));
	}

	@Override
	protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
		super.loadAdditional(tag, registries);
		if (tag.contains("tape")) {
			this.tape.deserializeNBT(registries, tag.getCompound("tape"));
		}
	}

	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
		CompoundTag tag = new CompoundTag();
		saveAdditional(tag, registries);
		return tag;
	}

	@Override
	public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}
}
