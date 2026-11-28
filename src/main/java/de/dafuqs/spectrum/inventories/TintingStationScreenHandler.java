package de.dafuqs.spectrum.inventories;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.blocks.ink.sink.*;
import de.dafuqs.spectrum.inventories.slots.*;
import net.minecraft.core.*;
import net.minecraft.network.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;

import java.util.*;

public class TintingStationScreenHandler extends BaseInkScreenHandler {
	
	public static final int INK_SLOT_X = -19;
	public static final int INK_SLOT_Y = 21;
	
	// clientside
	public TintingStationScreenHandler(int syncId, Inventory playerInventory, RegistryFriendlyByteBuf buf) {
		super(SpectrumMenuTypes.TINTING_STATION, syncId, playerInventory, ScreenOpeningData.STREAM_CODEC.decode(buf), TintingStationBlockEntity.INVENTORY_SIZE);
	}
	
	// serverside
	public TintingStationScreenHandler(int syncId, Inventory playerInventory, TintingStationBlockEntity blockEntity, Optional<Holder<InkColor>> selectedColor) {
		super(SpectrumMenuTypes.TINTING_STATION, syncId, playerInventory, blockEntity, selectedColor, TintingStationBlockEntity.INVENTORY_SIZE);
	}
	
	@Override
	public void addBlockEntitySlots() {
		this.addSlot(new Slot(blockEntity, TintingStationBlockEntity.INPUT_SLOT_ID, 40, 33));
		this.addSlot(new Slot(blockEntity, TintingStationBlockEntity.OUTPUT_SLOT_ID, 102, 33));
		this.addSlot(new InkStorageSlot(blockEntity, TintingStationBlockEntity.INK_SLOT_ID, INK_SLOT_X, INK_SLOT_Y));
	}
	
}
