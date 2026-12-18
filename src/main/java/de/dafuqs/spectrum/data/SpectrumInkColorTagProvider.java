package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumInkColorTagProvider extends SpectrumTagsProvider<de.dafuqs.spectrum.api.ink.color.InkColor> {

	public SpectrumInkColorTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("spectrum:ink_color")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumInkColorTags.COMPOUNDS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray")));
		});
		addTag(SpectrumInkColorTags.ELEMENTALS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white")));
		});
		addTag(SpectrumInkColorTags.TOOLTIP_ORDER, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white")));
		});
	}

}
