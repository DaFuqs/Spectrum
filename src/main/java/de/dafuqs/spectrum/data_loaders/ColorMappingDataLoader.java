package de.dafuqs.spectrum.data_loaders;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.resources.*;
import net.minecraft.server.packs.resources.*;
import net.minecraft.util.profiling.*;

import java.util.*;

public class ColorMappingDataLoader<T> extends SimpleJsonResourceReloadListener {
	
	public static final String ID = "ink_color_mapping/%s";
	public static final Codec<Map<ResourceLocation, List<ResourceLocation>>> CODEC =
			Codec.unboundedMap(ResourceLocation.CODEC, ResourceLocation.CODEC.listOf());
	
	protected final String directory;
	protected final Registry<T> registry;
	protected final HashMap<T, InkColor> mappings = new HashMap<>();
	
	public ColorMappingDataLoader(String name, Registry<T> registry) {
		super(new Gson(), ID.formatted(name));
		this.directory = ID.formatted(name);
		this.registry = registry;
	}
	
	@Override
	protected void apply(Map<ResourceLocation, JsonElement> prepared, ResourceManager manager, ProfilerFiller profiler) {
		mappings.clear();
		prepared.forEach((identifier, jsonElement) -> {

			DataResult<Map<ResourceLocation, List<ResourceLocation>>> result = CODEC.parse(JsonOps.INSTANCE, jsonElement);
			if (result.error().isPresent()) {
				SpectrumCommon.LOGGER.error("[ColorMappingDataLoader] Invalid color mapping at {}: {}", getFileStringForLocation(identifier), result.error().get().message());
				return;
			}

			result.getOrThrow().forEach((inkColorId, valueIds) -> {
				InkColor inkColor = SpectrumRegistries.INK_COLOR.get(inkColorId);
				if(inkColor == null) {
					SpectrumCommon.LOGGER.error("[ColorMappingDataLoader] Invalid ink color: {} at: {}", inkColorId, getFileStringForLocation(identifier));
					return;
				}

				for (ResourceLocation valueId : valueIds) {
					Optional<T> value = this.registry.getOptional(valueId);
					if(value.isEmpty()) {
						SpectrumCommon.LOGGER.error("[ColorMappingDataLoader] Invalid value for ink color {}: {} at: {}", inkColorId, valueId, getFileStringForLocation(identifier));
						continue;
					}

					mappings.put(value.get(), inkColor);
				}
			});
		});
	}
	
	protected String getFileStringForLocation(ResourceLocation identifier) {
		return identifier.getNamespace() + ":" + this.directory + "/" + identifier.getPath() + ".json";
	}
	
	public Optional<InkColor> getInkColor(T value) {
		return Optional.ofNullable(mappings.get(value));
	}
	
	public InkColor getInkColor(T value, InkColor fallback) {
		return mappings.getOrDefault(value, fallback);
	}
	
}
