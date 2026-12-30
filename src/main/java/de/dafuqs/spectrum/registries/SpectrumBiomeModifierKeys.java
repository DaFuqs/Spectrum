package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import net.minecraft.resources.*;
import net.neoforged.neoforge.common.world.*;
import net.neoforged.neoforge.registries.*;

public class SpectrumBiomeModifierKeys {

	public static final ResourceKey<BiomeModifier> AZURITE_ORE = of("azurite_ore");
	public static final ResourceKey<BiomeModifier> CITRINE_GEODE = of("citrine_geode");
	public static final ResourceKey<BiomeModifier> CLOVER_PATCH = of("clover_patch");
	public static final ResourceKey<BiomeModifier> COLORED_TREE_PATCH = of("colored_tree_patch");
	public static final ResourceKey<BiomeModifier> DRAGON_FOSSIL_OVERWORLD_BURIED = of("dragon_fossil_overworld_buried");
	public static final ResourceKey<BiomeModifier> DRAGON_FOSSIL_OVERWORLD_EXPOSED = of("dragon_fossil_overworld_exposed");
	public static final ResourceKey<BiomeModifier> MERMAIDS_BRUSHES = of("mermaids_brushes");
	public static final ResourceKey<BiomeModifier> PALTAERIA_ORE = of("paltaeria_ore");
	public static final ResourceKey<BiomeModifier> PALTAERIA_ORE_BEYOND_EXTRA = of("compat/paltaeria_ore_beyond_extra");
	public static final ResourceKey<BiomeModifier> QUITOXIC_REEDS = of("quitoxic_reeds");
	public static final ResourceKey<BiomeModifier> SHIMMERSTONE_ORE = of("shimmerstone_ore");
	public static final ResourceKey<BiomeModifier> STRATINE_ORE = of("stratine_ore");
	public static final ResourceKey<BiomeModifier> TOPAZ_GEODE = of("topaz_geode");

	private static ResourceKey<BiomeModifier> of(String name) {
		return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, SpectrumCommon.locate(name));
	}

}
