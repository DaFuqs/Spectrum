package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.color.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;

public class SpectrumInkColorTags {

	public static final TagKey<InkColor> COMPOUNDS = spectrum("compounds");
	public static final TagKey<InkColor> ELEMENTALS = spectrum("elementals");
	public static final TagKey<InkColor> TOOLTIP_ORDER = spectrum("tooltip_order");
	private static TagKey<InkColor> spectrum(String name) {
		return TagKey.create(SpectrumRegistryKeys.INK_COLOR, SpectrumCommon.locate(name));
	}

}
