package se.sp0rk1s.compute.items;

// Minecraft
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.storage.LevelResource;
import se.sp0rk1s.compute.logic.Utility;
import se.sp0rk1s.compute.registration.ModComponents;

import java.nio.file.Path;
import java.util.List;

import static se.sp0rk1s.compute.registration.ModComponents.DISK_CAPACITY;

public class DiskItem extends Item {
	private static Path Directory;

	public DiskItem(Properties properties) {
		super(properties
			.rarity(Rarity.COMMON)
			.stacksTo(16)
			.component(ModComponents.DISK_ID, 0) //TODO
			.component(ModComponents.DISK_CAPACITY, 8 * 1024 * 1024)
		);
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
		tooltipComponents.add(Component.literal("Capacity:").withStyle(ChatFormatting.GRAY));
		int capacity = this.components().getOrDefault(DISK_CAPACITY.get(), 0);
		tooltipComponents.add(Component.literal(" " + Utility.MetricPrefix(capacity)).withStyle(ChatFormatting.BLUE));
	}
}