package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumInkColorTagProvider extends SpectrumTagsProvider<de.dafuqs.spectrum.api.ink.color.InkColor> {

	public SpectrumInkColorTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(SpectrumCommon.locate("ink_color")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumInkColorTags.COMPOUNDS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("orange")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("lime")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("pink")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("red")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("light_blue")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("green")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("blue")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("purple")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("brown")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("light_gray")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("gray")));
		});
		addTag(SpectrumInkColorTags.ELEMENTALS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("cyan")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("magenta")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("yellow")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("black")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("white")));
		});
		addTag(SpectrumInkColorTags.TOOLTIP_ORDER, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("cyan")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("light_blue")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("blue")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("purple")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("magenta")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("pink")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("red")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("orange")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("yellow")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("lime")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("green")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("brown")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("black")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("gray")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("light_gray")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("white")));
		});
	}

}
