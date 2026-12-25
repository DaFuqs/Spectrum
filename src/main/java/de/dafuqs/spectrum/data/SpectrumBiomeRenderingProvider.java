package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.data_loaders.client.BiomeRenderingDataLoader.*;
import de.dafuqs.spectrum.registries.SpectrumBiomeKeys;
import de.dafuqs.spectrum.render.biome_rendering.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumBiomeRenderingProvider implements DataProvider {
	
	private final PackOutput.PathProvider pathProvider;
	
	public SpectrumBiomeRenderingProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "biome_rendering_data");
	}
	
	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<Entry> entries = List.of(
				new Entry(SpectrumBiomeKeys.BLACK_LANGAST, Optional.of(new EnvironmentalData(true, 0.6F, 0.6F, 0.1F, 0.3F)), Optional.of(new ColorGrading(0.5F, 0.0F, 60F, 1.0F, 0.1F))),
				new Entry(SpectrumBiomeKeys.CRYSTAL_GARDENS, Optional.of(new EnvironmentalData(true, 1.0F, 1.0F, 0.05F, 0.5F)), Optional.empty()),
				new Entry(SpectrumBiomeKeys.DEEP_BARRENS, Optional.of(new EnvironmentalData(true, 0.75F, 0.75F, 0.75F, 1.0F)), Optional.of(new ColorGrading(0.75F, 0.0F, 55F, 0.7F, 0.2F))),
				new Entry(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES, Optional.of(new EnvironmentalData(true, 0.9F, 0.65F, 0.5F, 0.75F)), Optional.of(new ColorGrading(1.0F, 0.02F, 60F, 0.8F, 0.3F))),
				new Entry(SpectrumBiomeKeys.DRAGONROT_SWAMP, Optional.of(new EnvironmentalData(true, 0.8F, 1.0F, 0.25F, 0.7F)), Optional.of(new ColorGrading(0.85F, 0.05F, 105F, 0.75F, 0.3F))),
				new Entry(SpectrumBiomeKeys.HOWLING_SPIRES, Optional.of(new EnvironmentalData(true, 0.9F, 1.0F, 0.2F, 0.4F)), Optional.of(new ColorGrading(1.0F, 0.0F, 60F, 0.9F, 0.425F))),
				new Entry(SpectrumBiomeKeys.NOXSHROOM_FOREST, Optional.of(new EnvironmentalData(true, 0.8F, 0.8F, 0.5F, 0.75F)), Optional.empty()),
				new Entry(SpectrumBiomeKeys.RAZOR_EDGE, Optional.of(new EnvironmentalData(true, 0.9F, 0.8F, 0.5F, 0.75F)), Optional.empty())
		);
		
		List<CompletableFuture<?>> results = new ArrayList<>();
		for (Entry entry : entries) {
			JsonElement json = Entry.CODEC.encodeStart(JsonOps.INSTANCE, entry).getOrThrow();
			ResourceLocation path = SpectrumCommon.locate(entry.biome().location().getPath());
			results.add(DataProvider.saveStable(output, json, pathProvider.json(path)));
		}
		return CompletableFuture.allOf(results.toArray(new CompletableFuture<?>[0]));
	}
	
	@Override
	public String getName() {
		return "Spectrum Biome Rendering";
	}
	
}
