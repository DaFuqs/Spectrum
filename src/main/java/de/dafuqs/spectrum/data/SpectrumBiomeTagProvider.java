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

public class SpectrumBiomeTagProvider extends SpectrumTagsProvider<net.minecraft.world.level.biome.Biome> {

	public SpectrumBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:worldgen/biome")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addCommonTags();
	}

	private void addMinecraftTags() {
		addTag(BiomeTags.ALLOWS_TROPICAL_FISH_SPAWNS_AT_ANY_HEIGHT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
		});
		addTag(BiomeTags.INCREASED_FIRE_BURNOUT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot_swamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(BiomeTags.REDUCED_WATER_AMBIENT_SPAWNS, false, appender -> {
			appender.addTag(SpectrumBiomeTags.DD_BIOMES);
		});
		addTag(BiomeTags.SPAWNS_COLD_VARIANT_FROGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(BiomeTags.SPAWNS_SNOW_FOXES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(BiomeTags.SPAWNS_WHITE_RABBITS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(BiomeTags.WITHOUT_PATROL_SPAWNS, false, appender -> {
			appender.addTag(SpectrumBiomeTags.DD_BIOMES);
		});
		addTag(BiomeTags.WITHOUT_WANDERING_TRADER_SPAWNS, false, appender -> {
			appender.addTag(SpectrumBiomeTags.DD_BIOMES);
		});
		addTag(BiomeTags.WITHOUT_ZOMBIE_SIEGES, false, appender -> {
			appender.addTag(SpectrumBiomeTags.DD_BIOMES);
		});
	}

	private void addSpectrumTags() {
		addTag(SpectrumBiomeTags.CLOVER_GENERATING_IN, false, appender -> {
			appender.addTag(Tags.Biomes.IS_PLAINS);
		});
		addTag(SpectrumBiomeTags.COLORED_TREES_GENERATING_IN, false, appender -> {
			appender.addTag(BiomeTags.IS_BADLANDS);
			appender.addTag(BiomeTags.IS_FOREST);
			appender.addTag(BiomeTags.IS_HILL);
			appender.addTag(BiomeTags.IS_JUNGLE);
			appender.addTag(BiomeTags.IS_MOUNTAIN);
			appender.addTag(BiomeTags.IS_TAIGA);
			appender.addTag(BiomeTags.IS_SAVANNA);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:plains")));
		});
		addTag(SpectrumBiomeTags.DRAGONBONE_FOSSILS_GENERATING_IN, false, appender -> {
			appender.addTag(Tags.Biomes.IS_DESERT);
			appender.addTag(Tags.Biomes.IS_BADLANDS);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_CITY_BELOW, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:noxshroom_forest")));
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_CONSERVATORY_ENTRANCE, false, appender -> {
			appender.addTag(BiomeTags.IS_OVERWORLD);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_EXCAVATION_SITE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:noxshroom_forest")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:razor_edge")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_FORSAKEN_CATHEDRAL, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot_swamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_langast")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_BASAL_MARBLE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_BLACKSLAG, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_DRIPSTONE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_SHALERITE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:razor_edge")));
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_PEDESTAL_RUINS, false, appender -> {
			appender.addTag(BiomeTags.HAS_MINESHAFT);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_UNDERGROWTH_MANOR, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
		});
		addTag(SpectrumBiomeTags.DD_BIOMES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot_swamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_langast")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:razor_edge")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:noxshroom_forest")));
		});
		addTag(SpectrumBiomeTags.MERMAIDS_BRUSHES_GENERATING_IN, false, appender -> {
			appender.addTag(BiomeTags.IS_OCEAN);
		});
		addTag(SpectrumBiomeTags.QUITOXIC_REEDS_GENERATING_IN, false, appender -> {
			appender.addTag(Tags.Biomes.IS_SWAMP);
		});
	}

	private void addCommonTags() {
		addTag(Tags.Biomes.IS_CAVE, false, appender -> {
			appender.addTag(SpectrumBiomeTags.DD_BIOMES);
		});
		addTag(Tags.Biomes.IS_COLD, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
		});
		addTag(Tags.Biomes.IS_DENSE_VEGETATION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot_swamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:noxshroom_forest")));
		});
		addTag(Tags.Biomes.IS_DRY, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:razor_edge")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
		});
		addTag(Tags.Biomes.IS_FLORAL, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
		});
		addTag(Tags.Biomes.IS_HOT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot_swamp")));
		});
		addTag(Tags.Biomes.IS_SPARSE_VEGETATION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:howling_spires")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:razor_edge")));
		});
		addTag(Tags.Biomes.IS_TEMPERATE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_langast")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_barrens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:noxshroom_forest")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:razor_edge")));
		});
		addTag(Tags.Biomes.IS_WET, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_langast")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crystal_gardens")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deep_dripstone_caves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot_swamp")));
		});
	}

}
