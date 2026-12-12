package de.dafuqs.spectrum.blocks.portal;

import de.dafuqs.revelationary.api.advancements.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.util.*;

public record ConservatoryDestination(ResourceLocation structure, BlockPos spawnOffset) {
	
	public static ConservatoryDestination END = new ConservatoryDestination(SpectrumStructureIDs.END_TEST, BlockPos.ZERO);
	
	public static ConservatoryDestination COLOR_MIXING = new ConservatoryDestination(SpectrumStructureIDs.COLOR_MIXING, new BlockPos(17, 4, 8));
	public static ConservatoryDestination DIKE_GATE = new ConservatoryDestination(SpectrumStructureIDs.DIKE_GATE, new BlockPos(5, 10, 1));
	public static ConservatoryDestination WIRELESS_REDSTONE = new ConservatoryDestination(SpectrumStructureIDs.WIRELESS_REDSTONE, new BlockPos(17, 5, 4));
	
	public static ConservatoryDestination getDestinationForPlayer(ServerPlayer player) {
		RandomSource random = player.getRandom();
		
		if(!AdvancementHelper.hasAdvancement(player, SpectrumAdvancements.MIDGAME)) {
			return random.nextBoolean() ? COLOR_MIXING : DIKE_GATE;
		}
		return random.nextBoolean() ? COLOR_MIXING : random.nextBoolean() ? DIKE_GATE : WIRELESS_REDSTONE;
	}
	
}
