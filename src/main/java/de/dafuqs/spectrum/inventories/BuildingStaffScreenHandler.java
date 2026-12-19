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
		this(syncId, playerInventory, ItemStack.EMPTY);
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

	public void onSelectionPacket(int itemId) {
		if (!(constructorsStaffStack.getItem() instanceof BuildingStaffItem)) {
			return;
		}
		switch (itemId) {
			case FACE_EXTENSION_ANY_BLOCKS -> {
				constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_FACE_EXTENSION_MODE, BuildingStaffItem.FaceExtensionMode.ANY_BLOCKS);
				BuildingStaffItem.setBuildingMode(constructorsStaffStack, BuildingStaffItem.BuildingMode.FACE_EXTENSION);
			}
			case FACE_EXTENSION_MATCHING_BLOCKS -> {
				constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_FACE_EXTENSION_MODE, BuildingStaffItem.FaceExtensionMode.MATCHING_BLOCKS);
				BuildingStaffItem.setBuildingMode(constructorsStaffStack, BuildingStaffItem.BuildingMode.FACE_EXTENSION);
			}
			case FACE_EXTENSION_MATCHING_STATES -> {
				constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_FACE_EXTENSION_MODE, BuildingStaffItem.FaceExtensionMode.MATCHING_STATES);
				BuildingStaffItem.setBuildingMode(constructorsStaffStack, BuildingStaffItem.BuildingMode.FACE_EXTENSION);
			}
			case BLOCK_SELECTION_CLICKED_BLOCK -> constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, BuildingStaffItem.BlockSelectionMode.CLICKED_BLOCK);
			case BLOCK_SELECTION_SELECTED_BLOCK -> constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, BuildingStaffItem.BlockSelectionMode.SELECTED_BLOCK);
			case BLOCK_SELECTION_RANDOM_HOTBAR -> constructorsStaffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, BuildingStaffItem.BlockSelectionMode.RANDOM_HOTBAR);
			case EXCHANGE_MODE_VOLUMETRIC -> BuildingStaffItem.setBlockExchangeMode(constructorsStaffStack, ExchangeMode.VOLUMETRIC);
			case EXCHANGE_MODE_CONNECTED_EXPOSED -> BuildingStaffItem.setBlockExchangeMode(constructorsStaffStack, ExchangeMode.CONNECTED_EXPOSED);
			case EXCHANGE_MODE_CONNECTED -> BuildingStaffItem.setBlockExchangeMode(constructorsStaffStack, ExchangeMode.CONNECTED);
			case CLEAR_BLOCK_TARGET -> constructorsStaffStack.remove(SpectrumDataComponentTypes.STORED_BLOCK);
			case BUILDING_MODE_AIR_BLOCK_PLACING -> BuildingStaffItem.setBuildingMode(constructorsStaffStack, BuildingStaffItem.BuildingMode.AIR_BLOCK_PLACING);
			case BUILDING_MODE_LINE_CREATION -> BuildingStaffItem.setBuildingMode(constructorsStaffStack, BuildingStaffItem.BuildingMode.LINE_CREATION);
		}
	}

}