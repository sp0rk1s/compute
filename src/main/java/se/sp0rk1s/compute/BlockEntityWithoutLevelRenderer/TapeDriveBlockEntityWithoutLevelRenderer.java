package se.sp0rk1s.compute.BlockEntityWithoutLevelRenderer;

// Minecraft
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;

// Compute
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.data.ModelData;
import se.sp0rk1s.compute.blockEntities.HighSpeedTapeDriveBlockEntity;
import se.sp0rk1s.compute.registration.ModBlocks;

public class TapeDriveBlockEntityWithoutLevelRenderer extends BlockEntityWithoutLevelRenderer {
	//private final BlockEntityRenderDispatcher dispatcher;
	private final BlockRenderDispatcher blockRenderer;
	private HighSpeedTapeDriveBlockEntity dummyBlockEntity;

	public TapeDriveBlockEntityWithoutLevelRenderer(BlockEntityRenderDispatcher dispatcher, EntityModelSet modelSet) {
		super(dispatcher, modelSet);
		//this.dispatcher = dispatcher;
		this.blockRenderer = Minecraft.getInstance().getBlockRenderer();
	}
}
