package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumMobEffectTagProvider extends SpectrumTagsProvider<net.minecraft.world.effect.MobEffect> {

	public SpectrumMobEffectTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, Registries.MOB_EFFECT);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumMobEffectTags.ALWAYS_INFINITE, false, appender -> {
			appender.add(SpectrumMobEffects.ETERNAL_SLUMBER.unwrapKey().orElseThrow());
		});
		addTag(SpectrumMobEffectTags.BYPASSES_IMMUNITY, false, appender -> {
			appender.add(SpectrumMobEffects.IMMUNITY.unwrapKey().orElseThrow());
		});
		addTag(SpectrumMobEffectTags.BYPASSES_NECTAR_GLOVES, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
		});
		addTag(SpectrumMobEffectTags.BYPASSES_WHISPY_CIRCLET, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
		});
		addTag(SpectrumMobEffectTags.NIGHT_ALCHEMY, false, appender -> {
			appender.addTag(SpectrumMobEffectTags.SOPORIFIC);
			appender.add(SpectrumMobEffects.CALMING.unwrapKey().orElseThrow());
		});
		addTag(SpectrumMobEffectTags.NO_DURATION_EXTENSION, false, appender -> {
			appender.add(SpectrumMobEffects.ASCENSION.unwrapKey().orElseThrow());
			appender.add(SpectrumMobEffects.DIVINITY.unwrapKey().orElseThrow());
		});
		addTag(SpectrumMobEffectTags.SOPORIFIC, false, appender -> {
			appender.add(SpectrumMobEffects.SOMNOLENCE.unwrapKey().orElseThrow());
			appender.add(SpectrumMobEffects.ETERNAL_SLUMBER.unwrapKey().orElseThrow());
			appender.add(SpectrumMobEffects.FATAL_SLUMBER.unwrapKey().orElseThrow());
		});
		addTag(SpectrumMobEffectTags.STACKING, false, appender -> {
			appender.add(SpectrumMobEffects.FRENZY.unwrapKey().orElseThrow());
			appender.add(SpectrumMobEffects.EFFECT_PROLONGING.unwrapKey().orElseThrow());
		});
		addTag(SpectrumMobEffectTags.UNCURABLE, false, appender -> {
			appender.add(SpectrumMobEffects.ETERNAL_SLUMBER.unwrapKey().orElseThrow());
			appender.add(SpectrumMobEffects.FATAL_SLUMBER.unwrapKey().orElseThrow());
		});
	}

}
