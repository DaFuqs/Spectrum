package de.dafuqs.spectrum.api.ink.color;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.tags.*;

public class InkColorTags {
	
	// all ink colors should be added there
	// this tag is responsible for the order of Ink entries in Ink widgets and similar
	public static final TagKey<InkColor> TOOLTIP_ORDER = getReference("tooltip_order");
	
	public static final TagKey<InkColor> ELEMENTAL_COLORS = getReference("elementals");
	public static final TagKey<InkColor> COMPOUND_COLORS = getReference("compounds");
	
	private static TagKey<InkColor> getReference(String name) {
		return TagKey.create(SpectrumRegistries.INK_COLOR.key(), SpectrumCommon.locate(name));
	}
	
}
