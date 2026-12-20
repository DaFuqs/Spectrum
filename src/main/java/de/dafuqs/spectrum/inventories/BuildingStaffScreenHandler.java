package de.dafuqs.spectrum.inventories;

import de.dafuqs.spectrum.items.magic_items.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;

public class BuildingStaffScreenHandler extends QuickNavigationGridScreenHandler {

	public static final int FACE_EXTENSION_ANY_BLOCKS = 0;
	public static final int FACE_EXTENSION_MATCHING_BLOCKS = 1;
	public static final int FACE_EXTENSION_MATCHING_STATES = 2;
	public static final int BLOCK_SELECTION_CLICKED_BLOCK = 10;
	public static final int BLOCK_SELECTION_SELECTED_BLOCK = 11;
	public static final int BLOCK_SELECTION_RANDOM_HOTBAR = 12;
	public static final int BUILDING_MODE_AIR_BLOCK_PLACING = 20;
	public static final int BUILDING_MODE_LINE_CREATION = 21;
	public static final int EXCHANGE_MODE_VOLUMETRIC = 30;
	public static final int EXCHANGE_MODE_CONNECTED_EXPOSED = 31;
	public static final int EXCHANGE_MODE_CONNECTED = 32;
	public static final int CLEAR_BLOCK_TARGET = 34;

	private final ItemStack constructorsStaffStack;

	public BuildingStaffScreenHandler(int syncId, Inventory playerInventory) {
		this(syncId, playerInventory, playerInventory.player.getMainHandItem().getItem() instanceof ConstructorsStaffItem ? playerInventory.player.getMainHandItem() : playerInventory.player.getOffhandItem());
	}

	public BuildingStaffScreenHandler(int syncId, Inventory playerInventory, ItemStack constructorsStaffStack) {
		super(SpectrumMenuTypes.BUILDING_STAFF, syncId);
		this.constructorsStaffStack = constructorsStaffStack;
	}

	@Override
	public boolean stillValid(Player player) {
		for (ItemStack itemStack : player.getHandSlots()) {
			if (itemStack == constructorsStaffStack) {
				return true;
			}
		}
		return false;
	}
	
	public ItemStack getConstructorsStaffStack() {
		return constructorsStaffStack;
	}

	public void onSelectionPacket(int itemId) {
		if (!(constructorsStaffStack.getItem() instanceof ConstructorsStaffItem)) {
			return;
		}
		switch (itemId) {
			case FACE_EXTENSION_ANY_BLOCKS -> {
				constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_FACE_EXTENSION_MODE, ConstructorsStaffItem.FaceExtensionMode.ANY_BLOCKS);
				ConstructorsStaffItem.setBuildingMode(constructorsStaffStack, ConstructorsStaffItem.BuildingMode.FACE_EXTENSION);
			}
			case FACE_EXTENSION_MATCHING_BLOCKS -> {
				constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_FACE_EXTENSION_MODE, ConstructorsStaffItem.FaceExtensionMode.MATCHING_BLOCKS);
				ConstructorsStaffItem.setBuildingMode(constructorsStaffStack, ConstructorsStaffItem.BuildingMode.FACE_EXTENSION);
			}
			case FACE_EXTENSION_MATCHING_STATES -> {
				constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_FACE_EXTENSION_MODE, ConstructorsStaffItem.FaceExtensionMode.MATCHING_STATES);
				ConstructorsStaffItem.setBuildingMode(constructorsStaffStack, ConstructorsStaffItem.BuildingMode.FACE_EXTENSION);
			}
			case BLOCK_SELECTION_CLICKED_BLOCK -> constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, ConstructorsStaffItem.BlockSelectionMode.CLICKED_BLOCK);
			case BLOCK_SELECTION_SELECTED_BLOCK -> constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, ConstructorsStaffItem.BlockSelectionMode.SELECTED_BLOCK);
			case BLOCK_SELECTION_RANDOM_HOTBAR -> constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, ConstructorsStaffItem.BlockSelectionMode.RANDOM_HOTBAR);
			case EXCHANGE_MODE_VOLUMETRIC -> ConstructorsStaffItem.setBlockExchangeMode(constructorsStaffStack, ConstructorsStaffItem.ExchangeMode.VOLUMETRIC);
			case EXCHANGE_MODE_CONNECTED_EXPOSED -> ConstructorsStaffItem.setBlockExchangeMode(constructorsStaffStack, ConstructorsStaffItem.ExchangeMode.CONNECTED_EXPOSED);
			case EXCHANGE_MODE_CONNECTED -> ConstructorsStaffItem.setBlockExchangeMode(constructorsStaffStack, ConstructorsStaffItem.ExchangeMode.CONNECTED);
			case CLEAR_BLOCK_TARGET -> constructorsStaffStack.remove(SpectrumDataComponentTypes.STORED_BLOCK);
			case BUILDING_MODE_AIR_BLOCK_PLACING -> ConstructorsStaffItem.setBuildingMode(constructorsStaffStack, ConstructorsStaffItem.BuildingMode.AIR_BLOCK_PLACING);
			case BUILDING_MODE_LINE_CREATION -> ConstructorsStaffItem.setBuildingMode(constructorsStaffStack, ConstructorsStaffItem.BuildingMode.LINE_CREATION);
		}
	}

}