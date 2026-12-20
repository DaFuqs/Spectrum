package de.dafuqs.spectrum.inventories;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.items.magic_items.*;
import de.dafuqs.spectrum.networking.c2s_payloads.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.client.*;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.network.*;

public class BuildingStaffScreen extends QuickNavigationGridScreen<BuildingStaffScreenHandler> {

	private static final Grid BLOCK_SELECTION_GRID = new Grid(
			GridEntry.BACK,
			GridEntry.item(Items.DISPENSER, Component.translatable("item.spectrum.constructors_staff.block_selection.random_hotbar"), (screen) -> select(BuildingStaffScreenHandler.BLOCK_SELECTION_RANDOM_HOTBAR)),
			GridEntry.item(Items.STRUCTURE_VOID, Component.translatable("item.spectrum.constructors_staff.clear_block_target"), (screen) -> select(BuildingStaffScreenHandler.CLEAR_BLOCK_TARGET)),
			GridEntry.item(Items.TARGET, Component.translatable("item.spectrum.constructors_staff.block_selection.clicked_block"), (screen) -> select(BuildingStaffScreenHandler.BLOCK_SELECTION_CLICKED_BLOCK)),
			GridEntry.item(Items.CHEST, Component.translatable("item.spectrum.constructors_staff.block_selection.selected_block"), (screen) -> select(BuildingStaffScreenHandler.BLOCK_SELECTION_SELECTED_BLOCK))
	);
	private static final Grid BLOCK_EXCHANGING_GRID = new Grid(
			GridEntry.BACK,
			GridEntry.sprite(SpectrumCommon.locate("container/building/exchanging_volumetric"), Component.translatable("item.spectrum.architects_staff.mode.volumetric"), (screen) -> select(BuildingStaffScreenHandler.BLOCK_EXCHANGING_VOLUMETRIC)),
			GridEntry.sprite(SpectrumCommon.locate("container/building/exchanging_exposed"), Component.translatable("item.spectrum.architects_staff.mode.connected_exposed"), (screen) -> select(BuildingStaffScreenHandler.BLOCK_EXCHANGING_CONNECTED_EXPOSED)),
			GridEntry.sprite(SpectrumCommon.locate("container/building/exchanging_connected"), Component.translatable("item.spectrum.architects_staff.mode.connected"), (screen) -> select(BuildingStaffScreenHandler.BLOCK_EXCHANGING_CONNECTED)),
			GridEntry.BACK
	);
	private static final Grid BLOCK_MATCHING_GRID = new Grid(
			GridEntry.BACK,
			GridEntry.item(Items.GLASS, Component.translatable("item.spectrum.constructors_staff.face_mode.any_block"), (screen) -> select(BuildingStaffScreenHandler.FACE_EXTENSION_ANY_BLOCKS)),
			GridEntry.item(Items.STONE_BRICKS, Component.translatable("item.spectrum.constructors_staff.face_mode.matching_blocks"), (screen) -> select(BuildingStaffScreenHandler.FACE_EXTENSION_MATCHING_BLOCKS)),
			GridEntry.BACK,
			GridEntry.item(Items.STONE_BRICK_STAIRS, Component.translatable("item.spectrum.constructors_staff.face_mode.matching_states"), (screen) -> select(BuildingStaffScreenHandler.FACE_EXTENSION_MATCHING_STATES))
	);
	private static final Grid LINE_CREATION_GRID = new Grid(
			GridEntry.BACK,
			GridEntry.sprite(SpectrumCommon.locate("container/building/line_straight"), Component.translatable("item.spectrum.constructors_staff.line_mode.straight"), (screen) -> select(BuildingStaffScreenHandler.LINE_CREATION_STRAIGHT)),
			GridEntry.BACK,
			GridEntry.sprite(SpectrumCommon.locate("container/building/line_vertical"), Component.translatable("item.spectrum.constructors_staff.line_mode.vertical"), (screen) -> select(BuildingStaffScreenHandler.LINE_CREATION_VERTICAL)),
			GridEntry.sprite(SpectrumCommon.locate("container/building/line_direct"), Component.translatable("item.spectrum.constructors_staff.line_mode.direct_to_player"), (screen) -> select(BuildingStaffScreenHandler.LINE_CREATION_DIRECT_TO_PLAYER))
	);
	
	public BuildingStaffScreen(BuildingStaffScreenHandler handler, Inventory playerInventory, Component title) {
		super(handler, playerInventory, title);
		
		boolean showAirBlockPlacing = handler.getStaffStack().is(SpectrumItems.ARCHITECTS_STAFF);
		
		gridStack.push(new Grid(
				GridEntry.item(Items.CHEST, Component.translatable("item.spectrum.constructors_staff.menu.block_selection"), (screen) -> screen.selectGrid(BLOCK_SELECTION_GRID)),
				GridEntry.item(SpectrumItems.CONSTRUCTORS_STAFF.get(), Component.translatable("item.spectrum.constructors_staff.building_mode.face_extension"), (screen) -> screen.selectGrid(BLOCK_MATCHING_GRID)),
				GridEntry.item(SpectrumItems.ARCHITECTS_STAFF.get(), Component.translatable("item.spectrum.constructors_staff.menu.block_exchanging"), (screen) -> screen.selectGrid(BLOCK_EXCHANGING_GRID)),
				showAirBlockPlacing
						? GridEntry.item(Items.FEATHER, Component.translatable("item.spectrum.constructors_staff.building_mode.air_block_placing"), (screen) -> select(BuildingStaffScreenHandler.BUILDING_MODE_AIR_BLOCK_PLACING))
						: GridEntry.EMPTY,
				GridEntry.item(Items.ARROW, Component.translatable("item.spectrum.constructors_staff.building_mode.line_creation"), (screen) -> screen.selectGrid(LINE_CREATION_GRID))
		));
	}

	protected static void select(int id) {
		PacketDistributor.sendToServer(new QuickNavigationItemSelectedPayload(id));
		Minecraft client = Minecraft.getInstance();
		client.level.playSound(null, client.player.blockPosition(), SpectrumSoundEvents.PAINTBRUSH_SELECT, SoundSource.NEUTRAL, 0.6F, 1.0F);
		client.player.closeContainer();
	}

}