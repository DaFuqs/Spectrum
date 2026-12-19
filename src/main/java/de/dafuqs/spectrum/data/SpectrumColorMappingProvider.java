package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.data_loaders.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.neoforged.neoforge.common.conditions.*;

import java.util.*;
import java.util.concurrent.*;

public abstract class SpectrumColorMappingProvider<T> implements DataProvider {

	protected record Mapping<T>(String path, Map<InkColor, List<T>> mappings) {}
	protected record IdMapping(ResourceLocation location, Map<InkColor, List<ResourceLocation>> mappings, String modId) {}

	private final PackOutput.PathProvider pathProvider;
	private final String name;
	private final Registry<T> registry;

	protected SpectrumColorMappingProvider(PackOutput output, String name, Registry<T> registry) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "ink_color_mapping");
		this.name = name;
		this.registry = registry;
	}

	protected abstract List<Mapping<T>> getMappings();

	protected List<IdMapping> getModCompatMappings() {
		return List.of();
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<CompletableFuture<?>> writes = new ArrayList<>();
		for (Mapping<T> mapping : getMappings()) {
			Map<ResourceLocation, List<ResourceLocation>> resourceIds = new LinkedHashMap<>();
			mapping.mappings().forEach((inkColor, values) -> {
				ResourceLocation inkColorId = Objects.requireNonNull(SpectrumRegistries.INK_COLOR.getKey(inkColor));
				List<ResourceLocation> valueIds = values.stream().map(value -> Objects.requireNonNull(registry.getKey(value))).toList();
				resourceIds.put(inkColorId, valueIds);
			});
			JsonElement json = ColorMappingDataLoader.CODEC.encodeStart(JsonOps.INSTANCE, resourceIds).getOrThrow();
			writes.add(DataProvider.saveStable(output, json, pathProvider.json(SpectrumCommon.locate(mapping.path()))));
		}
		for (IdMapping mapping : getModCompatMappings()) {
			Map<ResourceLocation, List<ResourceLocation>> resourceIds = new LinkedHashMap<>();
			mapping.mappings().forEach((inkColor, values) -> {
				ResourceLocation inkColorId = Objects.requireNonNull(SpectrumRegistries.INK_COLOR.getKey(inkColor));
				resourceIds.put(inkColorId, values);
			});
			JsonElement encoded = ColorMappingDataLoader.CODEC.encodeStart(JsonOps.INSTANCE, resourceIds).getOrThrow();
			JsonObject json = encoded.getAsJsonObject();
			ICondition condition = new SpectrumResourceConditions.IntegrationPackActiveResourceCondition(mapping.modId());
			ICondition.writeConditions(JsonOps.INSTANCE, json, List.of(condition));
			writes.add(DataProvider.saveStable(output, json, pathProvider.json(mapping.location())));
		}
		return CompletableFuture.allOf(writes.toArray(new CompletableFuture<?>[0]));
	}

	@Override
	public String getName() {
		return name;
	}

}
