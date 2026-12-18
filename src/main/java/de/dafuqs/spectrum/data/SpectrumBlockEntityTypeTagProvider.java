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

public class SpectrumBlockEntityTypeTagProvider extends SpectrumTagsProvider<net.minecraft.world.level.block.entity.BlockEntityType<?>> {

	public SpectrumBlockEntityTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:block_entity_type")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addProjectETags();
	}

	private void addProjectETags() {
		addTag(tag("projecte:blacklist/time_watch"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:memory")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pedestal_block_entity")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fusion_shrine_block_entity")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:enchanter_block_entity")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:item_bowl_block_entity")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cinderhearth")));
		});
	}

}
