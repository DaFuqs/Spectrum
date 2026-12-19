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

public class SpectrumPoiTypeTagProvider extends SpectrumTagsProvider<net.minecraft.world.entity.ai.village.poi.PoiType> {

	public SpectrumPoiTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:point_of_interest_type")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumPoiTypeTags.LIZARD_DENS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:lodestone")));
		});
	}

}
