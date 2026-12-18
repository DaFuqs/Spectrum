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

public class SpectrumFluidTagProvider extends SpectrumTagsProvider<net.minecraft.world.level.material.Fluid> {

	public SpectrumFluidTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:fluid")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
		addCommonTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumFluidTags.BEDROCK_ROD_FISHABLE_IN, false, appender -> {
			appender.addTag(FluidTags.WATER);
			appender.addTag(FluidTags.LAVA);
			appender.addTag(SpectrumFluidTags.LIQUID_CRYSTAL);
			appender.addTag(SpectrumFluidTags.MIDNIGHT_SOLUTION);
			appender.addTag(SpectrumFluidTags.DRAGONROT);
		});
		addTag(SpectrumFluidTags.DRAGONROT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:flowing_dragonrot")));
		});
		addTag(SpectrumFluidTags.LAGOON_ROD_FISHABLE_IN, false, appender -> {
			appender.addTag(FluidTags.WATER);
			appender.addTag(SpectrumFluidTags.LIQUID_CRYSTAL);
		});
		addTag(SpectrumFluidTags.LIQUID_CRYSTAL, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:liquid_crystal")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:flowing_liquid_crystal")));
		});
		addTag(SpectrumFluidTags.MIDNIGHT_SOLUTION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:flowing_midnight_solution")));
		});
		addTag(SpectrumFluidTags.MIDNIGHT_SOLUTION_CONVERTED, false, appender -> {
			appender.addTag(SpectrumFluidTags.LIQUID_CRYSTAL);
		});
		addTag(SpectrumFluidTags.MOLTEN_ROD_FISHABLE_IN, false, appender -> {
			appender.addTag(FluidTags.WATER);
			appender.addTag(FluidTags.LAVA);
			appender.addTag(SpectrumFluidTags.LIQUID_CRYSTAL);
			appender.addTag(SpectrumFluidTags.DRAGONROT);
		});
		addTag(SpectrumFluidTags.WATER_PATH_NODES, false, appender -> {
			appender.addTag(FluidTags.WATER);
			appender.addTag(SpectrumFluidTags.LIQUID_CRYSTAL);
		});
	}

	private void addCommonTags() {
		addTag(Tags.Fluids.MILK, false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("milk:still_milk")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:milk")));
		});
	}

}
