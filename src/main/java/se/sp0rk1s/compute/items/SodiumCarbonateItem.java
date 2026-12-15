package se.sp0rk1s.compute.items;

// Minecraft
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

// Compute


public class SodiumCarbonateItem extends Item {
	public static final String ID = "sodium_carbonate";

	public SodiumCarbonateItem(Properties properties) {
		super(properties
		  .rarity(Rarity.COMMON)
		);
	}
}
