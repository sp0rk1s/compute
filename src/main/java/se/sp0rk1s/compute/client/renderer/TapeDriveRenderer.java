package se.sp0rk1s.compute.client.renderer;


// Minecraft

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;
import se.sp0rk1s.compute.blockEntities.TapeDriveBlockEntity;
import se.sp0rk1s.compute.blocks.TapeDriveBlock;

import static se.sp0rk1s.compute.client.ClientModels.*;

// Compute

public class TapeDriveRenderer implements BlockEntityRenderer<TapeDriveBlockEntity> {
	public TapeDriveRenderer(BlockEntityRendererProvider.Context context) {
		// grab things you need here, e.g. context.getBlockRenderDispatcher()
	}

	private static double reelAngleFromPosition(double position) {
		return (1024.0 / 3.0) * (Math.sqrt(1.0 + 24.0 * position) - 1.0);
	}

	private void renderReel(
		boolean loaded,
		boolean main,
		int bytePosition,
		int light,
		int overlay,
		PoseStack poseStack,
		VertexConsumer vc
	) {
		// Largest circumference   1.00 m
		// Smallets circumference  0.25 m
		// Capacity								 8,388,608 B
		// Bytes per meter tape    8,192 B

		int specificBytePosition = main ? 8388608 - bytePosition : bytePosition;
		double position = specificBytePosition / 8388608d;

		// reel size
		double reelArea = position * (Math.PI * 2.5 * 2.5 - 1) + 1;
		double reelRadius = Math.sqrt(reelArea / Math.PI);
		float reelScale = (float)reelRadius / 2.5f;
		// reel angle
		double reelAngle = reelAngleFromPosition(position);
		reelAngle = main ? reelAngle : -reelAngle;

		poseStack.pushPose();
		// right or left reel
		if (main) poseStack.translate(11.5 / 16, 11.5 / 16, 0);
		else poseStack.translate(4.5 / 16, 11.5 / 16, 0);

		// only load straight mounts if loaded
		if (!loaded) {
			Minecraft.getInstance().getBlockRenderer().getModelRenderer()
				.renderModel(poseStack.last(), vc, null, reelMount, 1f, 1f, 1f, light, overlay, ModelData.EMPTY, null);
			poseStack.popPose();
			return;
		}
		// rotation
		poseStack.mulPose(Axis.ZP.rotation((float)reelAngle));
		// mount
		Minecraft.getInstance().getBlockRenderer().getModelRenderer()
			.renderModel(poseStack.last(), vc, null, reelMount, 1f, 1f, 1f, light, overlay, ModelData.EMPTY, null);
		// reel
		poseStack.scale(reelScale, reelScale, 1);
		Minecraft.getInstance().getBlockRenderer().getModelRenderer()
			.renderModel(poseStack.last(), vc, null, reel, 1f, 1f, 1f, light, overlay, ModelData.EMPTY, null);
		poseStack.popPose();
		// head tape
		poseStack.pushPose();
		double anchorX = (main ? 10.0 : 6.0) / 16.0;
		double anchorY = 6.0 / 16.0;
		double reelCenterX = (main ? 11.5 : 4.5) / 16.0;
		double radius = reelRadius / 16.0;
		double targetX = main ? (reelCenterX + radius) : (reelCenterX - radius);
		double targetY = 11.5 / 16.0;

		double dx = targetX - anchorX;
		double dy = targetY - anchorY;
		double length = Math.hypot(dx, dy);
		float angle = (float) Math.atan2(dy, dx);
		// 1. Move origin to the bottom guide anchor
		poseStack.translate(anchorX, anchorY, 0.0);
		// 2. Rotate around Z so local +X points straight at the reel edge
		poseStack.mulPose(Axis.ZP.rotation(angle));
		// 3. Scale along local +X to span from anchor to reel
		if (!main) poseStack.translate(0.0, -0.25 / 16.0, 0.0);
		poseStack.scale((float) (length * 16.0F), 1.0F, 1.0F);

		Minecraft.getInstance().getBlockRenderer().getModelRenderer()
			.renderModel(poseStack.last(), vc, null, reelTape, 1f, 1f, 1f, light, overlay, ModelData.EMPTY, null);

		poseStack.popPose();
	}

	@Override
	public void render(
		TapeDriveBlockEntity blockEntity,
		float partialTick,
		PoseStack poseStack,
		MultiBufferSource buffer,
		int packedLight,
		int packedOverlay
	) {
		ModelManager modelManager = Minecraft.getInstance().getModelManager();

		BlockState state = blockEntity.getBlockState();
		VertexConsumer vc = buffer.getBuffer(RenderType.cutout());
		int position = (int)Mth.lerp(partialTick, blockEntity.previousPosition, blockEntity.position);
		boolean loaded = state.getValue(TapeDriveBlock.LOADED);

		// Rotate to match facing
		poseStack.pushPose();
		poseStack.translate(0.5, 0.0, 0.5);
		Direction direction = state.getValue(TapeDriveBlock.FACING);
		poseStack.mulPose(Axis.YP.rotationDegrees(-direction.toYRot() + 180.0f));
		poseStack.translate(-0.5, 0.0, -0.5);

		// Render
		renderReel(loaded, true, position, packedLight, packedOverlay, poseStack, vc);
		renderReel(loaded, false, position, packedLight, packedOverlay, poseStack, vc);

		poseStack.popPose();
	}
}