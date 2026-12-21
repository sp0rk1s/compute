package se.sp0rk1s.compute.items;

// Minecraft
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import se.sp0rk1s.compute.logic.Utility;
import se.sp0rk1s.compute.registration.ModComponents;

import java.util.List;

import static se.sp0rk1s.compute.registration.ModComponents.MEMORY_SIZE;

public class MagneticSpoolItem extends Item {
	public static final String ID = "magnetic_spool";

	public MagneticSpoolItem(Properties properties) {
		super(properties
			.rarity(Rarity.COMMON)
			.stacksTo(16)
			.component(ModComponents.DISK_ID, 0) //TODO
		);
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
		tooltipComponents.add(Component.literal("Capacity:").withStyle(ChatFormatting.GRAY));
		tooltipComponents.add(Component.literal(" 8 MB").withStyle(ChatFormatting.BLUE));
	}
}