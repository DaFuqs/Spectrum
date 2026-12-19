package de.dafuqs.spectrum.inventories;

import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.items.tools.*;
import de.dafuqs.spectrum.networking.c2s_payloads.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.client.*;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;
import net.neoforged.neoforge.network.*;


public class ExchangeStaffScreen extends QuickNavigationGridScreen<ExchangeStaffScreenHandler> {
	
	private static final Grid GRID = new Grid(
			GridEntry.CLOSE,
			GridEntry.text(Component.literal("volumetric"), Component.translatable("volumetric"), (screen) -> ExchangeStaffScreen.select(0)),
			GridEntry.text(Component.literal("connected"), Component.translatable("connected"), (screen) -> ExchangeStaffScreen.select(1)),
			GridEntry.text(Component.literal("clear_block"), Component.translatable("clear_block"), (screen) -> ExchangeStaffScreen.select(3)),
			GridEntry.text(Component.literal("connected_exposed"), Component.translatable("connected_exposed"), (screen) -> ExchangeStaffScreen.select(2))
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