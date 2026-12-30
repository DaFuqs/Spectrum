package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.entity.variants.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;

public class SpectrumLizardFrillVariantTags {

	public static final TagKey<LizardFrillVariant> NATURAL = spectrum("natural");
	private static TagKey<LizardFrillVariant> spectrum(String name) {
		return TagKey.create(SpectrumRegistryKeys.LIZARD_FRILL_VARIANT, SpectrumCommon.locate(name));
	}

}
