package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumBannerPatternTagProvider extends SpectrumTagsProvider<net.minecraft.world.level.block.entity.BannerPattern> {

	public SpectrumBannerPatternTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, Registries.BANNER_PATTERN);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumBannerPatternTags.AMETHYST_CLUSTER_TAG, false, appender -> {
			appender.add(SpectrumBannerPatternKeys.AMETHYST_CLUSTER);
		});
		addTag(SpectrumBannerPatternTags.AMETHYST_SHARD_TAG, false, appender -> {
			appender.add(SpectrumBannerPatternKeys.AMETHYST_SHARD);
		});
		addTag(SpectrumBannerPatternTags.ASTROLOGER_TAG, false, appender -> {
			appender.add(SpectrumBannerPatternKeys.ASTROLOGER);
		});
		addTag(SpectrumBannerPatternTags.DEEP_LIGHT_TAG, false, appender -> {
			appender.add(SpectrumBannerPatternKeys.DEEP_LIGHT);
		});
		addTag(SpectrumBannerPatternTags.SPECTRUM_LOGO_TAG, false, appender -> {
			appender.add(SpectrumBannerPatternKeys.SPECTRUM_LOGO);
		});
		addTag(SpectrumBannerPatternTags.POISONBLOOM_TAG, false, appender -> {
			appender.add(SpectrumBannerPatternKeys.POISONBLOOM);
		});
		addTag(SpectrumBannerPatternTags.VELVET_ASTROLOGER_TAG, false, appender -> {
			appender.add(SpectrumBannerPatternKeys.VELVET_ASTROLOGER);
		});
	}

}
