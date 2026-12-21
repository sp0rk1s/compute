package se.sp0rk1s.compute.blocks;

// Minecraft
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

// Compute
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import se.sp0rk1s.compute.blockEntities.HighSpeedTapeDriveBlockEntity;
import se.sp0rk1s.compute.blockEntities.TapeDriveBlockEntity;
import se.sp0rk1s.compute.registration.ModBlockEntities;
import se.sp0rk1s.compute.registration.ModItems;

// Java
import javax.annotation.Nullable;

public class TapeDriveBlock extends BaseEntityBlock {
	public static final String ID = "tape_drive";
	public static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 16, 16);
	public static final MapCodec<TapeDriveBlock> CODEC = simpleCodec(TapeDriveBlock::new);

	public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
	public static final BooleanProperty LOADED = BooleanProperty.create("loaded");
	public static final BooleanProperty RUNNING = BooleanProperty.create("running");
	public static final BooleanProperty READING = BooleanProperty.create("reading");

	public TapeDriveBlock(BlockBehaviour.Properties properties) {
		super(properties
			.destroyTime(4.0f)
			.explosionResistance(3.0f)
			.sound(SoundType.COPPER)
		);

		registerDefaultState(stateDefinition.any()
			.setValue(FACING, Direction.NORTH)
			.setValue(LOADED, false)
			.setValue(RUNNING, false)
			.setValue(READING, false)
		);
	}

	@Nullable
	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide
			? createTickerHelper(type, ModBlockEntities.TAPE_DRIVE.get(), TapeDriveBlockEntity::clientTick)
			: null;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, LOADED, RUNNING, READING);
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		return super.playerWillDestroy(level, pos, state, player);
	}

	@Nullable
	@Override
	public BlockState getStateForPlacement(BlockPlaceContext ctx) {
		return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
	}

	@Override
	protected MapCodec<? extends BaseEntityBlock> codec() {
		return CODEC;
	}

	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new TapeDriveBlockEntity(pos, state);
	}

	@Override
	protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
		super.onRemove(state, level, pos, newState, movedByPiston);
	}


	@Override
	protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
		// Fail conditions
		if (state.getValue(LOADED) || !stack.is(ModItems.MAGNETIC_SPOOL)) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
		TapeDriveBlockEntity blockEntity = ModBlockEntities.TAPE_DRIVE.get().getBlockEntity(level, pos);
		if (blockEntity == null) return ItemInteractionResult.FAIL;

		// Server
		if (!level.isClientSide) {
			blockEntity.tape.setStackInSlot(0, stack.copyWithCount(1));
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
			}
			blockEntity.setChanged();
			level.setBlock(pos, state.setValue(LOADED, true), Block.UPDATE_ALL);
			level.playSound(null, pos, SoundEvents.COPPER_GRATE_PLACE, SoundSource.BLOCKS, 1.0f, 1.0f);
		}

		return ItemInteractionResult.sidedSuccess(level.isClientSide);
	}


	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		// Fail conditions
		if (!state.getValue(LOADED)) return InteractionResult.PASS;
		TapeDriveBlockEntity blockEntity = ModBlockEntities.TAPE_DRIVE.get().getBlockEntity(level, pos);
		if (blockEntity == null) return InteractionResult.FAIL;

		// Server
		if (!level.isClientSide) {
			ItemStack spool = blockEntity.tape.extractItem(0, 1, false);
			if (!spool.isEmpty()) {
				level.playSound(null, pos, SoundEvents.COPPER_GRATE_HIT, SoundSource.BLOCKS, 1.0f, 1.0f);
				if (player.getMainHandItem().isEmpty()) {
					player.setItemInHand(InteractionHand.MAIN_HAND, spool);
				} else {
					player.getInventory().placeItemBackInInventory(spool);
				}
			}
			level.setBlock(pos, state.setValue(LOADED, false), Block.UPDATE_ALL);
		}

		return InteractionResult.sidedSuccess(level.isClientSide);
	}


	@Override
	protected RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}
}