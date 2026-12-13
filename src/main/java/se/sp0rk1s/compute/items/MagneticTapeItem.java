package se.sp0rk1s.compute.items;

// Minecraft
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MagneticTapeItem extends Item {
	public static final String ID = "magnetic_tape";

	public MagneticTapeItem(Item.Properties properties) {
		super(properties
		  .rarity(Rarity.COMMON)
		);
	}
}