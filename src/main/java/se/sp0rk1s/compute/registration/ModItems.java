package se.sp0rk1s.compute.registration;

// Neoforge
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

// Compute
import se.sp0rk1s.compute.blocks.*;
import se.sp0rk1s.compute.items.*;

public class ModItems {
		public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("compute");

		// ITEMS

		public static final DeferredItem<Item> ADVANCED_INTEGRATED_CIRCUIT_DIE =
			ITEMS.registerItem(AdvancedIntegratedCircuitDieItem.ID, AdvancedIntegratedCircuitDieItem::new);

		public static final DeferredItem<Item> RANDOM_ACCESS_MEMORY_MODULE =
			ITEMS.registerItem(RandomAccessMemoryModuleItem.ID, RandomAccessMemoryModuleItem::new);

		public static final DeferredItem<Item> READ_ONLY_MEMORY_MODULE =
			ITEMS.registerItem(ReadOnlyMemoryModuleItem.ID, ReadOnlyMemoryModuleItem::new);


		public static final DeferredItem<BucketItem> MAGNETIC_SLURRY_BUCKET =
			ITEMS.registerItem(MagneticSlurryBucketItem.ID, MagneticSlurryBucketItem::new);

		public static final DeferredItem<Item> MAGNETIC_TAPE =
			ITEMS.registerItem(MagneticTapeItem.ID, MagneticTapeItem::new);

		public static final DeferredItem<Item> LARGE_SPOOL =
			ITEMS.registerItem(LargeSpoolItem.ID, LargeSpoolItem::new);

		public static final DeferredItem<Item> MAGNETIC_SPOOL =
			ITEMS.registerItem(MagneticSpoolItem.ID, MagneticSpoolItem::new);


		public static final DeferredItem<Item> PUNCH_CARD_BUNDLE =
			ITEMS.registerItem(PunchCardBundleItem.ID, PunchCardBundleItem::new);


		public static final DeferredItem<Item> CERAMIC_BLEND =
			ITEMS.registerItem(CeramicBlendItem.ID, CeramicBlendItem::new);

		public static final DeferredItem<Item> SODIUM_CARBONATE =
			ITEMS.registerItem(SodiumCarbonateItem.ID, SodiumCarbonateItem::new);


		// OTHER

		public static final DeferredItem<BlockItem> HIGH_SPEED_TAPE_DRIVE_ITEM =
			ITEMS.registerSimpleBlockItem(HighSpeedTapeDriveBlock.ID, ModBlocks.HIGH_SPEED_TAPE_DRIVE);

		public static final DeferredItem<BlockItem> COMPUTER_ITEM =
			ITEMS.registerSimpleBlockItem(ComputerBlock.ID, ModBlocks.COMPUTER);
}
