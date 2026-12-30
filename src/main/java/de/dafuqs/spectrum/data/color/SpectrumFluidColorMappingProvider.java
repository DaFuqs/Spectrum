package de.dafuqs.spectrum.data.color;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.world.level.material.*;
import net.neoforged.neoforge.common.*;

import java.util.*;

public class SpectrumFluidColorMappingProvider extends SpectrumColorMappingProvider<Fluid> {

	public SpectrumFluidColorMappingProvider(PackOutput output) {
		super(output, "Spectrum Fluid Color Mappings", BuiltInRegistries.FLUID);
	}

	@Override
	protected List<Mapping<Fluid>> getMappings() {
		return List.of(
				new Mapping<>("fluid/neoforge", Map.of(
						InkColors.WHITE, List.of(NeoForgeMod.MILK.value(), NeoForgeMod.FLOWING_MILK.value())
				)),
				new Mapping<>("fluid/spectrum", Map.of(
						InkColors.PINK, List.of(SpectrumFluids.LIQUID_CRYSTAL.get(), SpectrumFluids.FLOWING_LIQUID_CRYSTAL.get()),
						InkColors.BLACK, List.of(SpectrumFluids.MIDNIGHT_SOLUTION.get(), SpectrumFluids.FLOWING_MIDNIGHT_SOLUTION.get()),
						InkColors.ORANGE, List.of(SpectrumFluids.DRAGONROT.get(), SpectrumFluids.FLOWING_DRAGONROT.get())
				)),
				new Mapping<>("fluid/vanilla", Map.of(
						InkColors.BLUE, List.of(Fluids.WATER, Fluids.FLOWING_WATER),
						InkColors.ORANGE, List.of(Fluids.LAVA, Fluids.FLOWING_LAVA)
				))
		);
	}

}
