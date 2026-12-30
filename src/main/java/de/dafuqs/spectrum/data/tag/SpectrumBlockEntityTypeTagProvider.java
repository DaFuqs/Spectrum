package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumBlockEntityTypeTagProvider extends SpectrumTagsProvider<net.minecraft.world.level.block.entity.BlockEntityType<?>> {

	public SpectrumBlockEntityTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, Registries.BLOCK_ENTITY_TYPE);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addProjectETags();
	}

	private void addProjectETags() {
		addTag(tag("projecte:blacklist/time_watch"), false, appender -> {
			appender.add(SpectrumBlockEntities.MEMORY.getKey());
			appender.add(SpectrumBlockEntities.PEDESTAL.getKey());
			appender.add(SpectrumBlockEntities.FUSION_SHRINE.getKey());
			appender.add(SpectrumBlockEntities.ENCHANTER.getKey());
			appender.add(SpectrumBlockEntities.ITEM_BOWL.getKey());
			appender.add(SpectrumBlockEntities.CINDERHEARTH.getKey());
		});
	}

}
