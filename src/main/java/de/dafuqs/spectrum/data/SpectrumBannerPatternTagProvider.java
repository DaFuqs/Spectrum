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

public class SpectrumBannerPatternTagProvider extends SpectrumTagsProvider<net.minecraft.world.level.block.entity.BannerPattern> {

	public SpectrumBannerPatternTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:banner_pattern")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumBannerPatternTags.AMETHYST_CLUSTER_TAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:amethyst_cluster")));
		});
		addTag(SpectrumBannerPatternTags.AMETHYST_SHARD_TAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:amethyst_shard")));
		});
		addTag(SpectrumBannerPatternTags.ASTROLOGER_TAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:astrologer")));
		});
		addTag(SpectrumBannerPatternTags.DEEP_LIGHT_TAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_light")));
		});
		addTag(SpectrumBannerPatternTags.SPECTRUM_LOGO_TAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:logo")));
		});
		addTag(SpectrumBannerPatternTags.POISONBLOOM_TAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:poisonbloom")));
		});
		addTag(SpectrumBannerPatternTags.VELVET_ASTROLOGER_TAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:velvet_astrologer")));
		});
	}

}
