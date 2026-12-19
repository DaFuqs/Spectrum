package de.dafuqs.spectrum.inventories;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.networking.c2s_payloads.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.client.*;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.network.*;


public class ExchangeStaffScreen extends QuickNavigationGridScreen<ExchangeStaffScreenHandler> {
	
	private static final Grid GRID = new Grid(
			GridEntry.CLOSE,
			GridEntry.sprite(SpectrumCommon.locate("container/exchanging_staff/volumetric"), Component.translatable("item.spectrum.exchanging_staff.menu.volumetric"), (screen) -> ExchangeStaffScreen.select(0)),
			GridEntry.sprite(SpectrumCommon.locate("container/exchanging_staff/exposed"), Component.translatable("item.spectrum.exchanging_staff.menu.connected_exposed"), (screen) -> ExchangeStaffScreen.select(2)),
			GridEntry.item(Items.STRUCTURE_VOID, Component.translatable("item.spectrum.exchanging_staff.menu.clear_block"), (screen) -> ExchangeStaffScreen.select(3)),
			GridEntry.sprite(SpectrumCommon.locate("container/exchanging_staff/connected"), Component.translatable("item.spectrum.exchanging_staff.menu.connected"), (screen) -> ExchangeStaffScreen.select(1))
	);
	
	public ExchangeStaffScreen(ExchangeStaffScreenHandler handler, Inventory playerInventory, Component title) {
		super(handler, playerInventory, title);
		
		gridStack.push(GRID);
	}
	
	protected static void select(int id) {
		PacketDistributor.sendToServer(new QuickNavigationItemSelectedPayload(id));
		Minecraft client = Minecraft.getInstance();
		client.level.playSound(null, client.player.blockPosition(), SpectrumSoundEvents.PAINTBRUSH_SELECT, SoundSource.NEUTRAL, 0.6F, 1.0F);
		client.player.closeContainer();
	}
	
}