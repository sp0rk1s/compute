package se.sp0rk1s.compute.blockEntities;

// Minecraft
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

// Compute
import se.sp0rk1s.compute.registration.ModBlockEntities;

public class ComputerBlockEntity extends BlockEntity {
    public static final String ID = "computer";

    public ComputerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.COMPUTER.get(), pos, state);
    }
}
