package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumMobEffectTagProvider extends SpectrumTagsProvider<net.minecraft.world.effect.MobEffect> {

	public SpectrumMobEffectTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:mob_effect")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumMobEffectTags.ALWAYS_INFINITE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("eternal_slumber")));
		});
		addTag(SpectrumMobEffectTags.BYPASSES_IMMUNITY, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("immunity")));
		});
		addTag(SpectrumMobEffectTags.BYPASSES_NECTAR_GLOVES, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
		});
		addTag(SpectrumMobEffectTags.BYPASSES_WHISPY_CIRCLET, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
		});
		addTag(SpectrumMobEffectTags.NIGHT_ALCHEMY, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("calming")));
		});
		addTag(SpectrumMobEffectTags.NO_DURATION_EXTENSION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("ascension")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("divinity")));
		});
		addTag(SpectrumMobEffectTags.SOPORIFIC, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("somnolence")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("eternal_slumber")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("fatal_slumber")));
		});
		addTag(SpectrumMobEffectTags.STACKING, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("frenzy")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("effect_prolonging")));
		});
		addTag(SpectrumMobEffectTags.UNCURABLE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("eternal_slumber")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("fatal_slumber")));
		});
	}

}
