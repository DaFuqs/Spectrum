package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.entity.variants.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;

public class SpectrumLizardHornVariantTags {

	public static final TagKey<LizardHornVariant> NATURAL = spectrum("natural");
	private static TagKey<LizardHornVariant> spectrum(String name) {
		return TagKey.create(SpectrumRegistryKeys.LIZARD_HORN_VARIANT, SpectrumCommon.locate(name));
	}

}
