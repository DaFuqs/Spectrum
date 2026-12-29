package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumInkColorTagProvider extends SpectrumTagsProvider<InkColor> {

	public SpectrumInkColorTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, SpectrumRegistryKeys.INK_COLOR);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumInkColorTags.COMPOUNDS, false, appender -> {
			appender.add(key(InkColors.ORANGE));
			appender.add(key(InkColors.LIME));
			appender.add(key(InkColors.PINK));
			appender.add(key(InkColors.RED));
			appender.add(key(InkColors.LIGHT_BLUE));
			appender.add(key(InkColors.GREEN));
			appender.add(key(InkColors.BLUE));
			appender.add(key(InkColors.PURPLE));
			appender.add(key(InkColors.BROWN));
			appender.add(key(InkColors.LIGHT_GRAY));
			appender.add(key(InkColors.GRAY));
		});
		addTag(SpectrumInkColorTags.ELEMENTALS, false, appender -> {
			appender.add(key(InkColors.CYAN));
			appender.add(key(InkColors.MAGENTA));
			appender.add(key(InkColors.YELLOW));
			appender.add(key(InkColors.BLACK));
			appender.add(key(InkColors.WHITE));
		});
		addTag(SpectrumInkColorTags.TOOLTIP_ORDER, false, appender -> {
			appender.add(key(InkColors.CYAN));
			appender.add(key(InkColors.LIGHT_BLUE));
			appender.add(key(InkColors.BLUE));
			appender.add(key(InkColors.PURPLE));
			appender.add(key(InkColors.MAGENTA));
			appender.add(key(InkColors.PINK));
			appender.add(key(InkColors.RED));
			appender.add(key(InkColors.ORANGE));
			appender.add(key(InkColors.YELLOW));
			appender.add(key(InkColors.LIME));
			appender.add(key(InkColors.GREEN));
			appender.add(key(InkColors.BROWN));
			appender.add(key(InkColors.BLACK));
			appender.add(key(InkColors.GRAY));
			appender.add(key(InkColors.LIGHT_GRAY));
			appender.add(key(InkColors.WHITE));
		});
	}

	private ResourceKey<InkColor> key(InkColor inkColor) {
		return ResourceKey.create(registryKey, inkColor.getID());
	}

}
