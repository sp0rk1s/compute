package se.sp0rk1s.compute.items;

// Minecraft
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class LargeSpoolItem extends Item {
	public static final String ID = "large_spool";

	public LargeSpoolItem(Properties properties) {
		super(properties
			.rarity(Rarity.COMMON)
		);
	}
}