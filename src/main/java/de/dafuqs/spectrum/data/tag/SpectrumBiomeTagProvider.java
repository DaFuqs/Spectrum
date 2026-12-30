package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.tags.*;
import net.minecraft.world.level.biome.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumBiomeTagProvider extends SpectrumTagsProvider<Biome> {

	public SpectrumBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, Registries.BIOME);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addCommonTags();
	}

	private void addMinecraftTags() {
		addTag(BiomeTags.ALLOWS_TROPICAL_FISH_SPAWNS_AT_ANY_HEIGHT, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
		});
		addTag(BiomeTags.INCREASED_FIRE_BURNOUT, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
			appender.add(SpectrumBiomeKeys.DRAGONROT_SWAMP);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
		});
		addTag(BiomeTags.REDUCED_WATER_AMBIENT_SPAWNS, false, appender -> {
			appender.addTag(SpectrumBiomeTags.DD_BIOMES);
		});
		addTag(BiomeTags.SPAWNS_COLD_VARIANT_FROGS, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
		});
		addTag(BiomeTags.SPAWNS_SNOW_FOXES, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
		});
		addTag(BiomeTags.SPAWNS_WHITE_RABBITS, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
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
			appender.add(Biomes.PLAINS);
		});
		addTag(SpectrumBiomeTags.DRAGONBONE_FOSSILS_GENERATING_IN, false, appender -> {
			appender.addTag(Tags.Biomes.IS_DESERT);
			appender.addTag(Tags.Biomes.IS_BADLANDS);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_CITY_BELOW, false, appender -> {
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
			appender.add(SpectrumBiomeKeys.NOXSHROOM_FOREST);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_CONSERVATORY_ENTRANCE, false, appender -> {
			appender.addTag(BiomeTags.IS_OVERWORLD);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_EXCAVATION_SITE, false, appender -> {
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
			appender.add(SpectrumBiomeKeys.NOXSHROOM_FOREST);
			appender.add(SpectrumBiomeKeys.RAZOR_EDGE);
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_FORSAKEN_CATHEDRAL, false, appender -> {
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
			appender.add(SpectrumBiomeKeys.DRAGONROT_SWAMP);
			appender.add(SpectrumBiomeKeys.BLACK_LANGAST);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_BASAL_MARBLE, false, appender -> {
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_BLACKSLAG, false, appender -> {
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_DRIPSTONE, false, appender -> {
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_LIZARD_DEN_SHALERITE, false, appender -> {
			appender.add(SpectrumBiomeKeys.RAZOR_EDGE);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_PEDESTAL_RUINS, false, appender -> {
			appender.addTag(BiomeTags.HAS_MINESHAFT);
		});
		addTag(SpectrumBiomeTags.HAS_STRUCTURE_UNDERGROWTH_MANOR, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
		});
		addTag(SpectrumBiomeTags.DD_BIOMES, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
			appender.add(SpectrumBiomeKeys.DRAGONROT_SWAMP);
			appender.add(SpectrumBiomeKeys.BLACK_LANGAST);
			appender.add(SpectrumBiomeKeys.RAZOR_EDGE);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
			appender.add(SpectrumBiomeKeys.NOXSHROOM_FOREST);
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
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
		});
		addTag(Tags.Biomes.IS_DENSE_VEGETATION, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.DRAGONROT_SWAMP);
			appender.add(SpectrumBiomeKeys.NOXSHROOM_FOREST);
		});
		addTag(Tags.Biomes.IS_DRY, false, appender -> {
			appender.add(SpectrumBiomeKeys.RAZOR_EDGE);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
		});
		addTag(Tags.Biomes.IS_FLORAL, false, appender -> {
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
		});
		addTag(Tags.Biomes.IS_HOT, false, appender -> {
			appender.add(SpectrumBiomeKeys.DRAGONROT_SWAMP);
		});
		addTag(Tags.Biomes.IS_SPARSE_VEGETATION, false, appender -> {
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
			appender.add(SpectrumBiomeKeys.HOWLING_SPIRES);
			appender.add(SpectrumBiomeKeys.RAZOR_EDGE);
		});
		addTag(Tags.Biomes.IS_TEMPERATE, false, appender -> {
			appender.add(SpectrumBiomeKeys.BLACK_LANGAST);
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.DEEP_BARRENS);
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
			appender.add(SpectrumBiomeKeys.NOXSHROOM_FOREST);
			appender.add(SpectrumBiomeKeys.RAZOR_EDGE);
		});
		addTag(Tags.Biomes.IS_WET, false, appender -> {
			appender.add(SpectrumBiomeKeys.BLACK_LANGAST);
			appender.add(SpectrumBiomeKeys.CRYSTAL_GARDENS);
			appender.add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES);
			appender.add(SpectrumBiomeKeys.DRAGONROT_SWAMP);
		});
	}

}
