package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.world.level.levelgen.placement.*;

public class SpectrumPlacedFeatureKeys {

	public static final ResourceKey<PlacedFeature> AZURITE_ORE = of("azurite_ore");
	public static final ResourceKey<PlacedFeature> CITRINE_GEODE = of("citrine_geode");
	public static final ResourceKey<PlacedFeature> CLOVER_PATCH = of("clover_patch");
	public static final ResourceKey<PlacedFeature> COLORED_TREE_PATCH = of("colored_tree_patch");
	public static final ResourceKey<PlacedFeature> DRAGON_FOSSIL_OVERWORLD_BURIED = of("dragon_fossil_overworld_buried");
	public static final ResourceKey<PlacedFeature> DRAGON_FOSSIL_OVERWORLD_EXPOSED = of("dragon_fossil_overworld_exposed");
	public static final ResourceKey<PlacedFeature> MERMAIDS_BRUSHES = of("mermaids_brushes");
	public static final ResourceKey<PlacedFeature> PALTAERIA_ORE = of("paltaeria_ore");
	public static final ResourceKey<PlacedFeature> PALTAERIA_ORE_BEYOND_EXTRA = of("compat/paltaeria_ore_beyond_extra");
	public static final ResourceKey<PlacedFeature> QUITOXIC_REEDS = of("quitoxic_reeds");
	public static final ResourceKey<PlacedFeature> SHIMMERSTONE_ORE = of("shimmerstone_ore");
	public static final ResourceKey<PlacedFeature> STRATINE_ORE = of("stratine_ore");
	public static final ResourceKey<PlacedFeature> TOPAZ_GEODE = of("topaz_geode");

	private static ResourceKey<PlacedFeature> of(String name) {
		return ResourceKey.create(Registries.PLACED_FEATURE, SpectrumCommon.locate(name));
	}

}
