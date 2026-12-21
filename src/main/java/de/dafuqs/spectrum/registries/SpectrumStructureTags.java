package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.levelgen.structure.*;

import java.util.*;

public class SpectrumStructureTags {

	public static final List<TagKey<Structure>> LOCATED_BY_TAG = new ArrayList<>() {{
		add(minecraft("ruined_portal"));
		add(minecraft("shipwreck"));
		add(minecraft("village"));
		add(minecraft("ocean_ruin"));
		add(minecraft("abandoned_camp"));
		add(CONSERVATORY_ENTRANCES);
	}}; // mutable, in case someone wants to add to it
	public static final TagKey<Structure> CONSERVATORY_ENTRANCES = spectrum("conservatory_entrances");
	public static final TagKey<Structure> CONSERVATORY_REMNANTS = spectrum("conservatory_remnants");
	public static final TagKey<Structure> END_CITIES = spectrum("end_cities");
	public static final TagKey<Structure> EXCAVATION_SITE = spectrum("excavation_site");
	public static final TagKey<Structure> CITY_BELOW = spectrum("city_below");
	public static final TagKey<Structure> UNDERGROWTH_MANOR = spectrum("undergrowth_manor");
	public static final TagKey<Structure> LIZARD_DENS = spectrum("lizard_dens");
	public static final TagKey<Structure> MYSTERIOUS_COMPASS_LOCATED = spectrum("mysterious_compass_located");
	public static final TagKey<Structure> ON_SURVEILLANCE_MAPS = spectrum("on_surveillance_maps");
	public static final TagKey<Structure> PEDESTAL_RUINS = spectrum("pedestal_ruins");
	
	private static TagKey<Structure> minecraft(String name) {
		return TagKey.create(Registries.STRUCTURE, ResourceLocation.withDefaultNamespace(name));
	}

	private static TagKey<Structure> spectrum(String name) {
		return TagKey.create(Registries.STRUCTURE, SpectrumCommon.locate(name));
	}

	private static TagKey<Structure> c(String name) {
		return TagKey.create(Registries.STRUCTURE, ResourceLocation.fromNamespaceAndPath("c", name));
	}

	public static Optional<HolderSet.Named<Structure>> entriesOf(Level world, TagKey<Structure> tag) {
		Registry<Structure> registry = world.registryAccess().registryOrThrow(Registries.STRUCTURE);
		return registry.getTag(tag);
	}

	public static boolean isIn(Level world, ResourceLocation id, TagKey<Structure> tag) {
		Registry<Structure> registry = world.registryAccess().registryOrThrow(Registries.STRUCTURE);
		Structure structure = registry.get(id);
		Optional<HolderSet.Named<Structure>> tagEntries = entriesOf(world, tag);

		if (tagEntries.isPresent()) {
			for (Holder<Structure> entry : tagEntries.get()) {
				if (entry.value().equals(structure)) {
					return true;
				}
			}
		}
		return false;
	}

}
