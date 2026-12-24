package se.sp0rk1s.compute.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(modid = "compute", value = Dist.CLIENT)
public class ClientModels {
  public static final ModelResourceLocation REEL =
    ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath("compute", "other/reel"));
  public static final ModelResourceLocation REEL_MOUNT =
    ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath("compute", "other/reel_mount"));
  public static final ModelResourceLocation REEL_TAPE =
    ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath("compute", "other/reel_tape"));
  public static final ModelResourceLocation TAPE_DRIVE_ITEM =
    ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath("compute", "item/tape_drive"));

  public static BakedModel reel;
  public static BakedModel reelMount;
  public static BakedModel reelTape;
  public static BakedModel tapeDriveItem;

  @SubscribeEvent
  public static void onRegisterAdditional(ModelEvent.RegisterAdditional event) {
    event.register(REEL);
    event.register(REEL_MOUNT);
    event.register(REEL_TAPE);
    event.register(TAPE_DRIVE_ITEM);
  }

  @SubscribeEvent
  public static void onBakingCompleted(ModelEvent.BakingCompleted event) {
    var models = event.getModels();
    reel = models.get(REEL);
    reelMount = models.get(REEL_MOUNT);
    reelTape = models.get(REEL_TAPE);
    tapeDriveItem = models.get(TAPE_DRIVE_ITEM);
  }
}