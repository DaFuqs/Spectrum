package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.server.packs.PackType;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumAdvancementProvider extends AdvancementProvider {

	public SpectrumAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, ExistingFileHelper existingFileHelper) {
		super(output, registries, existingFileHelper, generators(existingFileHelper));
	}

	private static List<AdvancementGenerator> generators(ExistingFileHelper existingFileHelper) {
        SpectrumAdvancements.all().forEach(id -> existingFileHelper.trackGenerated(id, PackType.SERVER_DATA, ".json", "advancement"));
		return List.of(new SpectrumAdvancementGenerator());
	}

	public static <T> T decode(Codec<T> codec, HolderLookup.Provider registries, String json) {
		return codec.parse(RegistryOps.create(JsonOps.INSTANCE, registries), JsonParser.parseString(json)).getOrThrow(IllegalArgumentException::new);
	}

}