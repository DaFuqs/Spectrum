package de.dafuqs.spectrum.data;

import com.google.gson.*;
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
	
	private record Definition(String path, ParticleType<?> particle, ResourceLocation texture, boolean supportsColoring, @Nullable ResourceLocation unlock) {}
	
	private final PackOutput.PathProvider pathProvider;
	
	public SpectrumParticleSpawnerProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "particle_spawner_particle");
	}
	
	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<Definition> definitions = List.of(
				particle("spectrum/falling_ash", SpectrumParticleTypes.FALLING_ASH, spectrum("ash_flake_0"), false, SpectrumAdvancements.VISIT_HOWLING_SPIRES),
				particle("spectrum/jade_vines", SpectrumParticleTypes.JADE_VINES, spectrum("jade_vines1"), false, SpectrumAdvancements.COLLECT_SHIMMERSTONE),
				particle("spectrum/light_trail", SpectrumParticleTypes.LIGHT_TRAIL, spectrum("light_trail_0"), false, SpectrumAdvancements.UNLOCK_GLASS_AMPOULES),
				particle("spectrum/primordial_cosy_smoke", SpectrumParticleTypes.PRIMORDIAL_COSY_SMOKE, spectrum("large_primordial_smoke_0"), false, SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM),
				particle("spectrum/primordial_flame", SpectrumParticleTypes.PRIMORDIAL_FLAME, spectrum("primordial_flame"), false, SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM),
				particle("spectrum/primordial_smoke", SpectrumParticleTypes.PRIMORDIAL_SMOKE, spectrum("primordial_smoke_0"), false, SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM),
				particle("spectrum/shimmerstone_sparkle", SpectrumParticleTypes.SHIMMERSTONE_SPARKLE, spectrum("shimmerstone_sparkle"), false, SpectrumAdvancements.COLLECT_SHIMMERSTONE),
				particle("spectrum/void_fog", SpectrumParticleTypes.VOID_FOG, spectrum("void_fog"), false, SpectrumAdvancements.LATEGAME),
				particle("spectrum_colorable/mirror_image", SpectrumParticleTypes.MIRROR_IMAGE, spectrum("mirror_image"), true, SpectrumAdvancements.ENTER_LIQUID_CRYSTAL),
				particle("spectrum_colorable/runes", SpectrumParticleTypes.RUNES, spectrum("generic_rune_0"), true, SpectrumAdvancements.GET_AZURE_DIKE_CHARGE),
				particle("spectrum_colorable/shooting_star", SpectrumParticleTypes.SHOOTING_STAR, spectrum("shooting_star"), true, null),
				particle("vanilla/angry_villager", ParticleTypes.ANGRY_VILLAGER, vanilla("angry"), false, null),
				particle("vanilla/bubble", ParticleTypes.BUBBLE, vanilla("bubble"), false, null),
				particle("vanilla/campfire_cozy_smoke", ParticleTypes.CAMPFIRE_COSY_SMOKE, vanilla("big_smoke_3"), false, null),
				particle("vanilla/cherry_leaves", ParticleTypes.CHERRY_LEAVES, vanilla("cherry_1"), false, null),
				particle("vanilla/damage_indicator", ParticleTypes.DAMAGE_INDICATOR, vanilla("damage"), false, null),
				particle("vanilla/flame", ParticleTypes.FLAME, vanilla("flame"), false, null),
				particle("vanilla/happy_villager", ParticleTypes.HAPPY_VILLAGER, vanilla("glint"), false, null),
				particle("vanilla/heart", ParticleTypes.HEART, vanilla("heart"), false, null),
				particle("vanilla/lava", ParticleTypes.LAVA, vanilla("lava"), false, null),
				particle("vanilla/nautilus", ParticleTypes.NAUTILUS, vanilla("nautilus"), false, SpectrumAdvancements.COLLECT_VANILLA_NAUTILUS_SHELL),
				particle("vanilla/sculk_charge_pop", ParticleTypes.SCULK_CHARGE_POP, vanilla("sculk_charge_pop_3"), false, SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD),
				particle("vanilla/sculk_soul", ParticleTypes.SCULK_SOUL, vanilla("sculk_soul_6"), false, SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD),
				particle("vanilla_colorable/cloud", ParticleTypes.CLOUD, vanilla("generic_7"), true, null),
				particle("vanilla_colorable/crit", ParticleTypes.CRIT, vanilla("critical_hit"), true, null),
				particle("vanilla_colorable/effect", ParticleTypes.EFFECT, vanilla("effect_5"), true, null),
				particle("vanilla_colorable/electric_spark", ParticleTypes.ELECTRIC_SPARK, vanilla("glow"), true, null),
				particle("vanilla_colorable/enchant", ParticleTypes.ENCHANT, vanilla("sga_k"), true, null),
				particle("vanilla_colorable/enchanted_hit", ParticleTypes.ENCHANTED_HIT, vanilla("enchanted_hit"), true, null),
				particle("vanilla_colorable/end_rod", ParticleTypes.END_ROD, vanilla("glitter_7"), true, null),
				particle("vanilla_colorable/firework", ParticleTypes.FIREWORK, vanilla("spark_2"), true, null),
				particle("vanilla_colorable/note", ParticleTypes.NOTE, vanilla("note"), true, null)
		);
		
		List<CompletableFuture<?>> results = new ArrayList<>();
		for (Definition definition : definitions) {
			ParticleSpawnerEntry entry = new ParticleSpawnerEntry(definition.particle(), definition.texture(), definition.supportsColoring(), definition.unlock());
			JsonElement json = ParticleSpawnerParticlesDataLoader.CODEC.encodeStart(JsonOps.INSTANCE, entry).getOrThrow();
			ResourceLocation path = SpectrumCommon.locate(definition.path());
			results.add(DataProvider.saveStable(output, json, pathProvider.json(path)));
		}
		return CompletableFuture.allOf(results.toArray(new CompletableFuture<?>[0]));
	}
	
	private static Definition particle(String path, ParticleType<?> particle, ResourceLocation texture, boolean supportsColoring, @Nullable ResourceLocation unlock) {
		return new Definition(path, particle, texture, supportsColoring, unlock);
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
