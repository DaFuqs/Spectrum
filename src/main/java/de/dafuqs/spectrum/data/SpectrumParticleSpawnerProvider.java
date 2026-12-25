package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.datafixers.util.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.data_loaders.client.ParticleSpawnerParticlesDataLoader;
import de.dafuqs.spectrum.data_loaders.client.ParticleSpawnerParticlesDataLoader.*;
import de.dafuqs.spectrum.particle.SpectrumParticleTypes;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import net.minecraft.core.particles.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import org.jspecify.annotations.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumParticleSpawnerProvider implements DataProvider {
	
	private final PackOutput.PathProvider pathProvider;
	
	public SpectrumParticleSpawnerProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "particle_spawner_particle");
	}
	
	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<Pair<String, ParticleSpawnerEntry>> entries = List.of(
				new Pair<>("spectrum/falling_ash", particle(SpectrumParticleTypes.FALLING_ASH, spectrum("ash_flake_0"), false, SpectrumAdvancements.VISIT_HOWLING_SPIRES)),
				new Pair<>("spectrum/jade_vines",particle( SpectrumParticleTypes.JADE_VINES, spectrum("jade_vines1"), false, SpectrumAdvancements.COLLECT_SHIMMERSTONE)),
				new Pair<>("spectrum/light_trail", particle(SpectrumParticleTypes.LIGHT_TRAIL, spectrum("light_trail_0"), false, SpectrumAdvancements.UNLOCK_GLASS_AMPOULES)),
				new Pair<>("spectrum/primordial_cosy_smoke", particle(SpectrumParticleTypes.PRIMORDIAL_COSY_SMOKE, spectrum("large_primordial_smoke_0"), false, SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM)),
				new Pair<>("spectrum/primordial_flame", particle(SpectrumParticleTypes.PRIMORDIAL_FLAME, spectrum("primordial_flame"), false, SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM)),
				new Pair<>("spectrum/primordial_smoke", particle(SpectrumParticleTypes.PRIMORDIAL_SMOKE, spectrum("primordial_smoke_0"), false, SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM)),
				new Pair<>("spectrum/shimmerstone_sparkle", particle(SpectrumParticleTypes.SHIMMERSTONE_SPARKLE, spectrum("shimmerstone_sparkle"), false, SpectrumAdvancements.COLLECT_SHIMMERSTONE)),
				new Pair<>("spectrum/void_fog", particle(SpectrumParticleTypes.VOID_FOG, spectrum("void_fog"), false, SpectrumAdvancements.LATEGAME)),
				
				new Pair<>("spectrum_colorable/mirror_image", particle(SpectrumParticleTypes.MIRROR_IMAGE, spectrum("mirror_image"), true, SpectrumAdvancements.ENTER_LIQUID_CRYSTAL)),
				new Pair<>("spectrum_colorable/runes", particle(SpectrumParticleTypes.RUNES, spectrum("generic_rune_0"), true, SpectrumAdvancements.GET_AZURE_DIKE_CHARGE)),
				new Pair<>("spectrum_colorable/shooting_star", particle(SpectrumParticleTypes.SHOOTING_STAR, spectrum("shooting_star"), true)),
				
				new Pair<>("vanilla/angry_villager", particle(ParticleTypes.ANGRY_VILLAGER, vanilla("angry"), false)),
				new Pair<>("vanilla/bubble", particle(ParticleTypes.BUBBLE, vanilla("bubble"), false)),
				new Pair<>("vanilla/campfire_cozy_smoke", particle(ParticleTypes.CAMPFIRE_COSY_SMOKE, vanilla("big_smoke_3"), false)),
				new Pair<>("vanilla/cherry_leaves", particle(ParticleTypes.CHERRY_LEAVES, vanilla("cherry_1"), false)),
				new Pair<>("vanilla/damage_indicator", particle(ParticleTypes.DAMAGE_INDICATOR, vanilla("damage"), false)),
				new Pair<>("vanilla/flame", particle(ParticleTypes.FLAME, vanilla("flame"), false)),
				new Pair<>("vanilla/happy_villager", particle(ParticleTypes.HAPPY_VILLAGER, vanilla("glint"), false)),
				new Pair<>("vanilla/heart", particle(ParticleTypes.HEART, vanilla("heart"), false)),
				new Pair<>("vanilla/lava", particle(ParticleTypes.LAVA, vanilla("lava"), false)),
				new Pair<>("vanilla/nautilus", particle(ParticleTypes.NAUTILUS, vanilla("nautilus"), false, SpectrumAdvancements.COLLECT_VANILLA_NAUTILUS_SHELL)),
				new Pair<>("vanilla/sculk_charge_pop", particle(ParticleTypes.SCULK_CHARGE_POP, vanilla("sculk_charge_pop_3"), false, SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD)),
				new Pair<>("vanilla/sculk_soul", particle(ParticleTypes.SCULK_SOUL, vanilla("sculk_soul_6"), false, SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD)),
				
				new Pair<>("vanilla_colorable/cloud", particle(ParticleTypes.CLOUD, vanilla("generic_7"), true)),
				new Pair<>("vanilla_colorable/crit", particle(ParticleTypes.CRIT, vanilla("critical_hit"), true)),
				new Pair<>("vanilla_colorable/effect", particle(ParticleTypes.EFFECT, vanilla("effect_5"), true)),
				new Pair<>("vanilla_colorable/electric_spark", particle(ParticleTypes.ELECTRIC_SPARK, vanilla("glow"), true)),
				new Pair<>("vanilla_colorable/enchant", particle(ParticleTypes.ENCHANT, vanilla("sga_k"), true)),
				new Pair<>("vanilla_colorable/enchanted_hit", particle(ParticleTypes.ENCHANTED_HIT, vanilla("enchanted_hit"), true)),
				new Pair<>("vanilla_colorable/end_rod", particle(ParticleTypes.END_ROD, vanilla("glitter_7"), true)),
				new Pair<>("vanilla_colorable/firework", particle(ParticleTypes.FIREWORK, vanilla("spark_2"), true)),
				new Pair<>("vanilla_colorable/note", particle(ParticleTypes.NOTE, vanilla("note"), true))
		);
		
		List<CompletableFuture<?>> results = new ArrayList<>();
		for (Pair<String, ParticleSpawnerEntry> entry : entries) {
			JsonElement json = ParticleSpawnerParticlesDataLoader.CODEC.encodeStart(JsonOps.INSTANCE, entry.getSecond()).getOrThrow();
			ResourceLocation path = SpectrumCommon.locate(entry.getFirst());
			results.add(DataProvider.saveStable(output, json, pathProvider.json(path)));
		}
		return CompletableFuture.allOf(results.toArray(new CompletableFuture<?>[0]));
	}
	
	private static ParticleSpawnerEntry particle(ParticleType<?> particle, ResourceLocation texture, boolean supportsColoring) {
		return new ParticleSpawnerEntry(particle, texture, supportsColoring, Optional.empty());
	}
	
	private static ParticleSpawnerEntry particle(ParticleType<?> particle, ResourceLocation texture, boolean supportsColoring, ResourceLocation unlock) {
		return new ParticleSpawnerEntry(particle, texture, supportsColoring, Optional.of(unlock));
	}

	private static ResourceLocation spectrum(String sprite) {
		return SpectrumCommon.locate(sprite);
	}

	private static ResourceLocation vanilla(String sprite) {
		return ResourceLocation.withDefaultNamespace(sprite);
	}
	
	@Override
	public String getName() {
		return "Spectrum Particle Spawner";
	}
	
}
