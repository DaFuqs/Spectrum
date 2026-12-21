package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumStructureTagProvider extends SpectrumTagsProvider<net.minecraft.world.level.levelgen.structure.Structure> {

	public SpectrumStructureTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:worldgen/structure")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
		addCommonTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumStructureTags.CONSERVATORY_ENTRANCES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_entrance/chains")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_entrance/fountain")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_entrance/green")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_entrance/library")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_entrance/sewer")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_entrance/shaft")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_entrance/shrine")));
		});
		addTag(SpectrumStructureTags.CONSERVATORY_REMNANTS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_remnant/color_mixing")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_remnant/dike_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:conservatory_remnant/wireless_redstone")));
		});
		addTag(SpectrumStructureTags.EXCAVATION_SITE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("excavation_site")));
		});
		addTag(SpectrumStructureTags.CITY_BELOW, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("city_below")));
		});
		addTag(SpectrumStructureTags.UNDERGROWTH_MANOR, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("undergrowth_manor")));
		});
		addTag(SpectrumStructureTags.END_CITIES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:end_city")));
		});
		addTag(SpectrumStructureTags.LIZARD_DENS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_den/blackslag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_den/dripstone")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_den/shalerite")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_den/basal_marble")));
		});
		addTag(SpectrumStructureTags.MYSTERIOUS_COMPASS_LOCATED, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:forsaken_cathedral")));
		});
		addTag(SpectrumStructureTags.ON_SURVEILLANCE_MAPS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:undergrowth_manor")));
		});
		addTag(SpectrumStructureTags.PEDESTAL_RUINS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pedestal_ruins_stone")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pedestal_ruins_deepslate")));
		});
	}

	private void addCommonTags() {
		addTag(Tags.Structures.HIDDEN_FROM_DISPLAYERS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:forsaken_cathedral")));
		});
		addTag(Tags.Structures.HIDDEN_FROM_LOCATOR_SELECTION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:forsaken_cathedral")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:buried_treasure")));
		});
	}

}
