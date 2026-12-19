package de.dafuqs.spectrum.items.magic_items;

import de.dafuqs.spectrum.config.*;
import de.dafuqs.spectrum.inventories.*;
import net.minecraft.core.*;
import net.minecraft.network.chat.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

public class HigherConstructorsStaffItem extends BuildingStaffItem {
	
	public HigherConstructorsStaffItem(Properties settings) {
		super(settings);
	}

	@Override
	public int getRange(@Nullable Player playerEntity) {
		return 8;
	}
	
	@Override
	public int getMaxHardness() {
		return 20;
	}
	
	@Override
	public int getInkCost() {
		return SpectrumConfig.CONFIG.ExchangingStaffInkCostPerBlock.get();
	}
	
	@Override
	public boolean isEnchantable(ItemStack stack) {
		return stack.getCount() == 1;
	}
	
	@Override
	public int getEnchantmentValue(ItemStack stack) {
		return 3;
	}
	
	@Override
	public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
		return super.supportsEnchantment(stack, enchantment) || enchantment.is(Enchantments.FORTUNE) || enchantment.is(Enchantments.SILK_TOUCH);
	}
	
}
