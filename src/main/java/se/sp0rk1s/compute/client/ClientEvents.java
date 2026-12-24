package se.sp0rk1s.compute.client;

// Minecraft

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;

// Neoforge
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

// Compute
import se.sp0rk1s.compute.BlockEntityWithoutLevelRenderer.*;
import se.sp0rk1s.compute.Compute;
import se.sp0rk1s.compute.client.renderer.HighSpeedTapeDriveRenderer;
import se.sp0rk1s.compute.client.renderer.TapeDriveRenderer;
import se.sp0rk1s.compute.registration.ModBlockEntities;
import se.sp0rk1s.compute.registration.ModFluids;
import se.sp0rk1s.compute.registration.ModItems;

@EventBusSubscriber(modid = "compute", value = Dist.CLIENT)
public class ClientEvents {
	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ModBlockEntities.HIGH_SPEED_TAPE_DRIVE.get(), HighSpeedTapeDriveRenderer::new);
		event.registerBlockEntityRenderer(ModBlockEntities.TAPE_DRIVE.get(), TapeDriveRenderer::new);
	}

	@SubscribeEvent
	public static void registerModels(ModelEvent.RegisterAdditional event) {
		event.register(HighSpeedTapeDriveRenderer.REEL_MODEL);
	}

	@SubscribeEvent
	public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
		event.registerItem(new IClientItemExtensions() {
			private HighSpeedTapeDriveBlockEntityWithoutLevelRenderer highSpeedTapeDriveRenderer;

			@Override
			public BlockEntityWithoutLevelRenderer getCustomRenderer() {
				if (highSpeedTapeDriveRenderer == null) {
					Minecraft minecraft = Minecraft.getInstance();
					highSpeedTapeDriveRenderer = new HighSpeedTapeDriveBlockEntityWithoutLevelRenderer(
						minecraft.getBlockEntityRenderDispatcher(), minecraft.getEntityModels()
					);
				} return highSpeedTapeDriveRenderer;
			}
		}, ModItems.HIGH_SPEED_TAPE_DRIVE_ITEM.get());

		event.registerItem(new IClientItemExtensions() {
			private TapeDriveBlockEntityWithoutLevelRenderer tapeDriveRenderer;

			@Override
			public BlockEntityWithoutLevelRenderer getCustomRenderer() {
				if (tapeDriveRenderer == null) {
					Minecraft minecraft = Minecraft.getInstance();
					tapeDriveRenderer = new TapeDriveBlockEntityWithoutLevelRenderer(
						minecraft.getBlockEntityRenderDispatcher(), minecraft.getEntityModels()
					);
				} return tapeDriveRenderer;
			}
		}, ModItems.TAPE_DRIVE_ITEM.get());

		event.registerFluidType(new IClientFluidTypeExtensions() {
			private static final ResourceLocation STILL =
				ResourceLocation.fromNamespaceAndPath(Compute.MOD_ID, "block/magnetic_slurry_still");
			private static final ResourceLocation FLOWING =
				ResourceLocation.fromNamespaceAndPath(Compute.MOD_ID, "block/magnetic_slurry_flow");

			@Override
			public ResourceLocation getStillTexture() {
				return STILL;
			}

			@Override
			public ResourceLocation getFlowingTexture() {
				return FLOWING;
			}

			@Override
			public int getTintColor() {
				return 0xFFFFFFFF;
			}
		}, ModFluids.MAGNETIC_SLURRY_TYPE.get());
	}
}