package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.entity.ai.attributes.*;

public class SpectrumAttributeTags {

	public static final TagKey<Attribute> INEXORABLE_ARMOR_EFFECTIVE = spectrum("inexorable_armor_effective");
	public static final TagKey<Attribute> INEXORABLE_HANDHELD_EFFECTIVE = spectrum("inexorable_handheld_effective");
	private static TagKey<Attribute> spectrum(String name) {
		return TagKey.create(Registries.ATTRIBUTE, SpectrumCommon.locate(name));
	}

}
