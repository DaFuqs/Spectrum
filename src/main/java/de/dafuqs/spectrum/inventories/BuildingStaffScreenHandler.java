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
	public static final int LINE_CREATION_DIRECT_TO_PLAYER = 22;
	public static final int LINE_CREATION_STRAIGHT = 23;
	public static final int LINE_CREATION_VERTICAL = 24;
	public static final int BLOCK_EXCHANGING_VOLUMETRIC = 30;
	public static final int BLOCK_EXCHANGING_CONNECTED_EXPOSED = 31;
	public static final int BLOCK_EXCHANGING_CONNECTED = 32;
	public static final int CLEAR_BLOCK_TARGET = 34;

	private final ItemStack staffStack;

	public BuildingStaffScreenHandler(int syncId, Inventory playerInventory) {
		this(syncId, playerInventory, playerInventory.player.getMainHandItem().getItem() instanceof ConstructorsStaffItem ? playerInventory.player.getMainHandItem() : playerInventory.player.getOffhandItem());
	}

	public BuildingStaffScreenHandler(int syncId, Inventory playerInventory, ItemStack staffStack) {
		super(SpectrumMenuTypes.BUILDING_STAFF, syncId);
		this.staffStack = staffStack;
	}

	@Override
	public boolean stillValid(Player player) {
		for (ItemStack itemStack : player.getHandSlots()) {
			if (itemStack == staffStack) {
				return true;
			}
		}
		return false;
	}
	
	public ItemStack getStaffStack() {
		return staffStack;
	}

	public void onSelectionPacket(int itemId) {
		if (!(staffStack.getItem() instanceof ConstructorsStaffItem)) {
			return;
		}
		switch (itemId) {
			case FACE_EXTENSION_ANY_BLOCKS -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.FACE_EXTENSION_ANY_BLOCKS);
			case FACE_EXTENSION_MATCHING_BLOCKS -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.FACE_EXTENSION_MATCHING_BLOCKS);
			case FACE_EXTENSION_MATCHING_STATES -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.FACE_EXTENSION_MATCHING_STATES);
			case BLOCK_SELECTION_CLICKED_BLOCK -> staffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, ConstructorsStaffItem.BlockSelectionMode.CLICKED_BLOCK);
			case BLOCK_SELECTION_SELECTED_BLOCK -> staffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, ConstructorsStaffItem.BlockSelectionMode.SELECTED_BLOCK);
			case BLOCK_SELECTION_RANDOM_HOTBAR -> staffStack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, ConstructorsStaffItem.BlockSelectionMode.RANDOM_HOTBAR);
			case BLOCK_EXCHANGING_VOLUMETRIC -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.BLOCK_EXCHANGING_VOLUMETRIC);
			case BLOCK_EXCHANGING_CONNECTED_EXPOSED -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.BLOCK_EXCHANGING_CONNECTED_EXPOSED);
			case BLOCK_EXCHANGING_CONNECTED -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.BLOCK_EXCHANGING_CONNECTED);
			case CLEAR_BLOCK_TARGET -> staffStack.remove(SpectrumDataComponentTypes.STORED_BLOCK);
			case BUILDING_MODE_AIR_BLOCK_PLACING -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.AIR_BLOCK_PLACING);
			case LINE_CREATION_DIRECT_TO_PLAYER -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.LINE_CREATION_DIRECT_TO_PLAYER);
			case LINE_CREATION_STRAIGHT -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.LINE_CREATION_STRAIGHT);
			case LINE_CREATION_VERTICAL -> ConstructorsStaffItem.setBuildingMode(staffStack, ConstructorsStaffItem.BuildingMode.LINE_CREATION_VERTICAL);
		}
	}

}