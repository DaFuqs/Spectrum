package de.dafuqs.spectrum.data_loaders.client;

import com.google.gson.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import de.dafuqs.revelationary.api.advancements.*;
import de.dafuqs.spectrum.*;
import net.minecraft.core.particles.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.server.packs.resources.*;
import net.minecraft.util.profiling.*;
import net.minecraft.world.entity.player.*;
import org.jspecify.annotations.*;

import java.util.*;

public class ParticleSpawnerParticlesDataLoader extends SimpleJsonResourceReloadListener {
	
	public static final String ID = "particle_spawner_particle";
	public static final ParticleSpawnerParticlesDataLoader INSTANCE = new ParticleSpawnerParticlesDataLoader();
	
	/**
	 * Defines an entry that appears in the particle spawners gui to be selected as particle
	 *
	 * @param particleType      The particle type to dynamically fetch textures from
	 * @param textureIdentifier The texture shown in its gui entry
	 * @param supportsColoring  Weather the Particle Spawner enables CMY coloring for this particle (should be true, if grayscale)
	 * @param unlockIdentifier  The advancement identifier required to being able to select this entry
	 */
	public record ParticleSpawnerEntry(ParticleType<?> particleType, ResourceLocation textureIdentifier, boolean supportsColoring, @Nullable ResourceLocation unlockIdentifier) {}
	
	public static final Codec<ParticleSpawnerEntry> CODEC = RecordCodecBuilder.create(i -> i.group(
			BuiltInRegistries.PARTICLE_TYPE.byNameCodec().fieldOf("particle_type").forGetter(ParticleSpawnerEntry::particleType),
			ResourceLocation.CODEC.fieldOf("gui_texture").forGetter(ParticleSpawnerEntry::textureIdentifier),
			Codec.BOOL.optionalFieldOf("supports_coloring", false).forGetter(ParticleSpawnerEntry::supportsColoring),
			ResourceLocation.CODEC.optionalFieldOf("unlock_identifier")
					.xmap(optional -> optional.orElse(null), Optional::ofNullable)
					.forGetter(ParticleSpawnerEntry::unlockIdentifier)
	).apply(i, ParticleSpawnerEntry::new));

	protected static final List<ParticleSpawnerEntry> PARTICLES = new ArrayList<>();
	
	private ParticleSpawnerParticlesDataLoader() {
		super(new Gson(), ID);
	}
	
	@Override
	protected void apply(Map<ResourceLocation, JsonElement> prepared, ResourceManager manager, ProfilerFiller profiler) {
		PARTICLES.clear();
		prepared.forEach((identifier, jsonElement) -> {
			DataResult<ParticleSpawnerEntry> result = CODEC.parse(JsonOps.INSTANCE, jsonElement);
			if (result.error().isPresent()) {
				SpectrumCommon.LOGGER.error("[Particle Spawner Data] Error loading entry [{}]: {}", identifier, result.error().get().message());
				return;
			}
			PARTICLES.add(result.getOrThrow());
		});
	}
	
	public static List<ParticleSpawnerEntry> getAllUnlocked(Player player) {
		List<ParticleSpawnerEntry> list = new ArrayList<>();
		for (ParticleSpawnerParticlesDataLoader.ParticleSpawnerEntry entry : PARTICLES) {
			if (AdvancementHelper.hasAdvancement(player, entry.unlockIdentifier())) {
				list.add(entry);
			}
		}
		return list;
	}
	
}