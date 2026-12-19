package de.dafuqs.spectrum.items.magic_items;

import net.minecraft.network.chat.*;

public enum ExchangeMode {
	VOLUMETRIC(Component.translatable("item.spectrum.exchanging_staff.mode.volumetric")),
	CONNECTED(Component.translatable("item.spectrum.exchanging_staff.mode.connected")),
	CONNECTED_EXPOSED(Component.translatable("item.spectrum.exchanging_staff.mode.connected_exposed"));

	public final MutableComponent tooltip;

	ExchangeMode(MutableComponent tooltip) {
		this.tooltip = tooltip;
	}
}
