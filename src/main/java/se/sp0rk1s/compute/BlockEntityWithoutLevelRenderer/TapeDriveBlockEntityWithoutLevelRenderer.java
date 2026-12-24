package se.sp0rk1s.compute.BlockEntityWithoutLevelRenderer;

// Minecraft
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;

// Compute
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.data.ModelData;
import se.sp0rk1s.compute.blockEntities.HighSpeedTapeDriveBlockEntity;
import se.sp0rk1s.compute.blockEntities.TapeDriveBlockEntity;
import se.sp0rk1s.compute.registration.ModBlocks;

import static se.sp0rk1s.compute.client.ClientModels.TAPE_DRIVE_ITEM;

public class TapeDriveBlockEntityWithoutLevelRenderer extends BlockEntityWithoutLevelRenderer {

	public TapeDriveBlockEntityWithoutLevelRenderer(BlockEntityRenderDispatcher dispatcher, EntityModelSet modelSet) {
		super(dispatcher, modelSet);
	}

	@Override
	public void renderByItem(
		ItemStack stack,
		ItemDisplayContext displayContext,
		PoseStack poseStack,
		MultiBufferSource bufferSource,
		int packedLight,
		int packedOverlay
	) {
		BakedModel model = Minecraft.getInstance().getModelManager().getModel(TAPE_DRIVE_ITEM);
		poseStack.pushPose();

		boolean leftHand = displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
			|| displayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;

		model = model.applyTransform(displayContext, poseStack, leftHand);
		poseStack.translate(-0.5, -0.5, -0.5);

		VertexConsumer buffer = bufferSource.getBuffer(RenderType.cutout());
		Minecraft.getInstance().getBlockRenderer().getModelRenderer().renderModel(
			poseStack.last(),
			buffer,
			null,
			model,
			1.0F, 1.0F, 1.0F,
			packedLight,
			packedOverlay,
			ModelData.EMPTY,
			RenderType.cutout()
		);
		poseStack.popPose();
	}
}