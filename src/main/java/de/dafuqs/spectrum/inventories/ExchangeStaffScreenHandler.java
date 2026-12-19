package de.dafuqs.spectrum.inventories;

import de.dafuqs.spectrum.items.magic_items.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;

public class ExchangeStaffScreenHandler extends QuickNavigationGridScreenHandler {
	
	private final ItemStack exchangeStaffStack;
	
	public ExchangeStaffScreenHandler(int syncId, Inventory playerInventory) {
		this(syncId, playerInventory, ItemStack.EMPTY);
	}
	
	public ExchangeStaffScreenHandler(int syncId, Inventory playerInventory, ItemStack exchangeStaffStack) {
		super(SpectrumMenuTypes.EXCHANGE_STAFF, syncId);
		this.exchangeStaffStack = exchangeStaffStack;
	}
	
	@Override
	public boolean stillValid(Player player) {
		for (ItemStack itemStack : player.getHandSlots()) {
			if (itemStack == exchangeStaffStack) {
				return true;
			}
		}
		return false;
	}
	
	public void onSelectionPacket(int itemId) {
		switch (itemId) {
			case 0:
				exchangeStaffStack.set(SpectrumDataComponentTypes.EXCHANGE_STAFF_MODE, ExchangeStaffItem.ExchangeMode.VOLUMETRIC);
			case 1:
				exchangeStaffStack.set(SpectrumDataComponentTypes.EXCHANGE_STAFF_MODE, ExchangeStaffItem.ExchangeMode.CONNECTED);
			case 2:
				exchangeStaffStack.set(SpectrumDataComponentTypes.EXCHANGE_STAFF_MODE, ExchangeStaffItem.ExchangeMode.CONNECTED_EXPOSED);
			default:
				exchangeStaffStack.remove(SpectrumDataComponentTypes.STORED_BLOCK);
		}
	}
	
}
