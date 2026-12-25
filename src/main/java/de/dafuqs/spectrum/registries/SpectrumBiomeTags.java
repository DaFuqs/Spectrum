package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import net.minecraft.core.registries.*;
import net.minecraft.tags.*;
import net.minecraft.world.level.biome.*;

@SuppressWarnings("unused")
public class SpectrumBiomeTags {

	public static final TagKey<Biome> CLOVER_GENERATING_IN = getReference("clover_generating_in");
	public static final TagKey<Biome> COLORED_TREES_GENERATING_IN = getReference("colored_trees_generating_in");
	public static final TagKey<Biome> DD_BIOMES = getReference("in_deeper_down");
	public static final TagKey<Biome> DRAGONBONE_FOSSILS_GENERATING_IN = getReference("dragonbone_fossils_generating_in");
	public static final TagKey<Biome> HAS_STRUCTURE_CITY_BELOW = getReference("has_structure/city_below");
	public static final TagKey<Biome> HAS_STRUCTURE_CONSERVATORY_ENTRANCE = getReference("has_structure/conservatory_entrance");
	public static final TagKey<Biome> HAS_STRUCTURE_EXCAVATION_SITE = getReference("has_structure/excavation_site");
	public static final TagKey<Biome> HAS_STRUCTURE_FORSAKEN_CATHEDRAL = getReference("has_structure/forsaken_cathedral");
	public static final TagKey<Biome> HAS_STRUCTURE_LIZARD_DEN_BASAL_MARBLE = getReference("has_structure/lizard_den_basal_marble");
	public static final TagKey<Biome> HAS_STRUCTURE_LIZARD_DEN_BLACKSLAG = getReference("has_structure/lizard_den_blackslag");
	public static final TagKey<Biome> HAS_STRUCTURE_LIZARD_DEN_DRIPSTONE = getReference("has_structure/lizard_den_dripstone");
	public static final TagKey<Biome> HAS_STRUCTURE_LIZARD_DEN_SHALERITE = getReference("has_structure/lizard_den_shalerite");
	public static final TagKey<Biome> HAS_STRUCTURE_PEDESTAL_RUINS = getReference("has_structure/pedestal_ruins");
	public static final TagKey<Biome> HAS_STRUCTURE_UNDERGROWTH_MANOR = getReference("has_structure/undergrowth_manor");
	public static final TagKey<Biome> MERMAIDS_BRUSHES_GENERATING_IN = getReference("mermaids_brushes_generating_in");
	public static final TagKey<Biome> QUITOXIC_REEDS_GENERATING_IN = getReference("quitoxic_reeds_generating_in");
	
	private static TagKey<Biome> getReference(String id) {
		return TagKey.create(Registries.BIOME, SpectrumCommon.locate(id));
	}

}
