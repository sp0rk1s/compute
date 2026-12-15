package se.sp0rk1s.compute.items;

// Minecraft
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

// Compute


public class PunchCardBundleItem extends Item {
	public static final String ID = "punch_card_bundle";

	public PunchCardBundleItem(Properties properties) {
		super(properties
		  .rarity(Rarity.COMMON)
		);
	}
}
