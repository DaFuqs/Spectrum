package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.worldgen.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.placement.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.common.conditions.*;
import net.neoforged.neoforge.common.world.*;

import java.util.function.*;

public class SpectrumBiomeModifierBootstrap {

	public static void bootstrap(BootstrapContext<BiomeModifier> context) {
		HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
		HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);

		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.TOPAZ_GEODE, Tags.Biomes.IS_OVERWORLD, SpectrumPlacedFeatureKeys.TOPAZ_GEODE, GenerationStep.Decoration.UNDERGROUND_STRUCTURES);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.STRATINE_ORE, Tags.Biomes.IS_NETHER, SpectrumPlacedFeatureKeys.STRATINE_ORE, GenerationStep.Decoration.UNDERGROUND_ORES);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.SHIMMERSTONE_ORE, Tags.Biomes.IS_OVERWORLD, SpectrumPlacedFeatureKeys.SHIMMERSTONE_ORE, GenerationStep.Decoration.UNDERGROUND_ORES);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.QUITOXIC_REEDS, SpectrumBiomeTags.QUITOXIC_REEDS_GENERATING_IN, SpectrumPlacedFeatureKeys.QUITOXIC_REEDS, GenerationStep.Decoration.VEGETAL_DECORATION);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.PALTAERIA_ORE, Tags.Biomes.IS_END, SpectrumPlacedFeatureKeys.PALTAERIA_ORE, GenerationStep.Decoration.UNDERGROUND_ORES);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.MERMAIDS_BRUSHES, SpectrumBiomeTags.MERMAIDS_BRUSHES_GENERATING_IN, SpectrumPlacedFeatureKeys.MERMAIDS_BRUSHES, GenerationStep.Decoration.VEGETAL_DECORATION);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.DRAGON_FOSSIL_OVERWORLD_EXPOSED, SpectrumBiomeTags.DRAGONBONE_FOSSILS_GENERATING_IN, SpectrumPlacedFeatureKeys.DRAGON_FOSSIL_OVERWORLD_EXPOSED, GenerationStep.Decoration.VEGETAL_DECORATION);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.DRAGON_FOSSIL_OVERWORLD_BURIED, SpectrumBiomeTags.DRAGONBONE_FOSSILS_GENERATING_IN, SpectrumPlacedFeatureKeys.DRAGON_FOSSIL_OVERWORLD_BURIED, GenerationStep.Decoration.UNDERGROUND_DECORATION);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.CITRINE_GEODE, Tags.Biomes.IS_OVERWORLD, SpectrumPlacedFeatureKeys.CITRINE_GEODE, GenerationStep.Decoration.UNDERGROUND_STRUCTURES);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.AZURITE_ORE, Tags.Biomes.IS_OVERWORLD, SpectrumPlacedFeatureKeys.AZURITE_ORE, GenerationStep.Decoration.UNDERGROUND_ORES);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.CLOVER_PATCH, SpectrumBiomeTags.CLOVER_GENERATING_IN, SpectrumPlacedFeatureKeys.CLOVER_PATCH, GenerationStep.Decoration.VEGETAL_DECORATION);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.COLORED_TREE_PATCH, SpectrumBiomeTags.COLORED_TREES_GENERATING_IN, SpectrumPlacedFeatureKeys.COLORED_TREE_PATCH, GenerationStep.Decoration.VEGETAL_DECORATION);
		add(context, biomes, placedFeatures, SpectrumBiomeModifierKeys.PALTAERIA_ORE_BEYOND_EXTRA, Tags.Biomes.IS_END, SpectrumPlacedFeatureKeys.PALTAERIA_ORE_BEYOND_EXTRA, GenerationStep.Decoration.UNDERGROUND_ORES);
	}

	public static void addConditions(BiConsumer<ResourceKey<?>, ICondition> conditions) {
		conditions.accept(SpectrumBiomeModifierKeys.PALTAERIA_ORE_BEYOND_EXTRA, new SpectrumResourceConditions.IntegrationPackActiveResourceCondition("the_beyond"));
	}

	private static void add(BootstrapContext<BiomeModifier> context, HolderGetter<Biome> biomes, HolderGetter<PlacedFeature> placedFeatures, ResourceKey<BiomeModifier> key, TagKey<Biome> biomeTag, ResourceKey<PlacedFeature> feature, GenerationStep.Decoration step) {
		context.register(key, new BiomeModifiers.AddFeaturesBiomeModifier(biomes.getOrThrow(biomeTag), HolderSet.direct(placedFeatures.getOrThrow(feature)), step));
	}

}
