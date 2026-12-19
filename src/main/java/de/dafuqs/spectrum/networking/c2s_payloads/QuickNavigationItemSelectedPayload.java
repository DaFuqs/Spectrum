package de.dafuqs.spectrum.networking.c2s_payloads;

import de.dafuqs.spectrum.inventories.*;
import de.dafuqs.spectrum.networking.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.*;
import net.minecraft.network.protocol.common.custom.*;
import net.minecraft.server.level.*;
import net.neoforged.neoforge.network.handling.*;

public record QuickNavigationItemSelectedPayload(int itemId) implements CustomPacketPayload {
	
	public static final Type<QuickNavigationItemSelectedPayload> ID = SpectrumC2SPackets.makeId("quick_navigation_item_selected");
	public static final StreamCodec<RegistryFriendlyByteBuf, QuickNavigationItemSelectedPayload> CODEC = StreamCodec.composite(
			ByteBufCodecs.INT, QuickNavigationItemSelectedPayload::itemId,
			QuickNavigationItemSelectedPayload::new
	);
	
	@Override
	public Type<? extends CustomPacketPayload> type() {
		return ID;
	}
	
	public static IPayloadHandler<QuickNavigationItemSelectedPayload> getPayloadHandler() {
		return (payload, context) -> {
			ServerPlayer player = (ServerPlayer) context.player();
			if (player.containerMenu instanceof WorkstaffScreenHandler screenHandler) {
				screenHandler.onSelectionPacket(payload.itemId);
			}
			if (player.containerMenu instanceof ExchangeStaffScreenHandler screenHandler) {
				screenHandler.onSelectionPacket(payload.itemId);
			}
		};
	}
	
}