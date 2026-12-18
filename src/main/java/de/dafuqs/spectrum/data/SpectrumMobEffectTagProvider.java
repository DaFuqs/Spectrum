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
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:eternal_slumber")));
		});
		addTag(SpectrumMobEffectTags.BYPASSES_IMMUNITY, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:immunity")));
		});
		addTag(SpectrumMobEffectTags.BYPASSES_NECTAR_GLOVES, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
		});
		addTag(SpectrumMobEffectTags.BYPASSES_WHISPY_CIRCLET, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
		});
		addTag(SpectrumMobEffectTags.NIGHT_ALCHEMY, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:calming")));
		});
		addTag(SpectrumMobEffectTags.NO_DURATION_EXTENSION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ascension")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:divinity")));
		});
		addTag(SpectrumMobEffectTags.SOPORIFIC, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:somnolence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:eternal_slumber")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fatal_slumber")));
		});
		addTag(SpectrumMobEffectTags.STACKING, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frenzy")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:effect_prolonging")));
		});
		addTag(SpectrumMobEffectTags.UNCURABLE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:eternal_slumber")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fatal_slumber")));
		});
	}

}
