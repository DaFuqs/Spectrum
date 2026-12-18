package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.data_loaders.EntityFishingDataLoader;
import de.dafuqs.spectrum.data_loaders.EntityFishingDataLoader.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.nbt.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.minecraft.util.random.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.material.*;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class SpectrumEntityFishingProvider implements DataProvider {
	
	private final PackOutput.PathProvider pathProvider;
	
	public SpectrumEntityFishingProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, EntityFishingDataLoader.ID);
	}
	
	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<Map.Entry<String, EntityFishingEntry>> entries = List.of(
				Map.entry("dragonrot", entry(
						List.of(SpectrumFluids.DRAGONROT.get(), SpectrumFluids.FLOWING_DRAGONROT.get()), Optional.empty(), 0.5F,
						fishingEntity(EntityType.CREEPER, 5, nbt -> nbt.putBoolean("powered", true)),
						fishingEntity(EntityType.CREEPER, 2),
						fishingEntity(SpectrumEntityTypes.MARROW.get(), 2),
						fishingEntity(EntityType.DROWNED, 2),
						fishingEntity(EntityType.SKELETON, 2),
						fishingEntity(EntityType.WITHER_SKELETON, 2),
						fishingEntity(EntityType.ZOMBIE_HORSE, 1),
						fishingEntity(EntityType.SKELETON_HORSE, 1)
				)),
				Map.entry("lava", entry(
						List.of(Fluids.LAVA, Fluids.FLOWING_LAVA), Optional.empty(), 0.02F,
						fishingEntity(EntityType.MAGMA_CUBE, 10),
						fishingEntity(EntityType.BLAZE, 1)
				)),
				Map.entry("lava_nether", entry(
						List.of(Fluids.LAVA, Fluids.FLOWING_LAVA), Optional.of(Level.NETHER), 0.02F,
						fishingEntity(EntityType.MAGMA_CUBE, 1, nbt -> nbt.putInt("Size", 4)),
						fishingEntity(EntityType.BLAZE, 2),
						fishingEntity(EntityType.STRIDER, 2),
						fishingEntity(EntityType.FIREBALL, 1)
				)),
				Map.entry("liquid_crystal", entry(
						List.of(SpectrumFluids.LIQUID_CRYSTAL.get(), SpectrumFluids.FLOWING_LIQUID_CRYSTAL.get()), Optional.empty(), 0.05F,
						fishingEntity(EntityType.SALMON, 10),
						fishingEntity(EntityType.GLOW_SQUID, 4),
						fishingEntity(SpectrumEntityTypes.KOI.get(), 100),
						fishingEntity(SpectrumEntityTypes.CRAWFISH.get(), 1),
						fishingEntity(EntityType.ALLAY, 1)
				)),
				Map.entry("midnight_solution", entry(
						List.of(SpectrumFluids.MIDNIGHT_SOLUTION.get(), SpectrumFluids.FLOWING_MIDNIGHT_SOLUTION.get()), Optional.empty(), 0.25F,
						fishingEntity(EntityType.WITHER_SKELETON, 5),
						fishingEntity(EntityType.DROWNED, 5),
						fishingEntity(SpectrumEntityTypes.ERASER.get(), 5),
						fishingEntity(EntityType.SKELETON, 5),
						fishingEntity(EntityType.CREEPER, 2)
				)),
				Map.entry("water_deeper_down", entry(
						List.of(Fluids.WATER, Fluids.FLOWING_WATER), Optional.of(SpectrumDimensionKeys.DEEPER_DOWN_KEY), 0.05F,
						fishingEntity(SpectrumEntityTypes.CRAWFISH.get(), 20),
						fishingEntity(EntityType.COD, 5),
						fishingEntity(EntityType.SALMON, 5),
						fishingEntity(EntityType.PUFFERFISH, 5),
						fishingEntity(EntityType.TROPICAL_FISH, 3),
						fishingEntity(EntityType.GLOW_SQUID, 2),
						fishingEntity(EntityType.TADPOLE, 1),
						fishingEntity(EntityType.AXOLOTL, 2),
						fishingEntity(EntityType.DROWNED, 2)
				)),
				Map.entry("water_end", entry(
						List.of(Fluids.WATER, Fluids.FLOWING_WATER), Optional.of(Level.END), 0.02F,
						fishingEntity(EntityType.COD, 10),
						fishingEntity(EntityType.SALMON, 10),
						fishingEntity(EntityType.PUFFERFISH, 1),
						fishingEntity(EntityType.SHULKER, 1),
						fishingEntity(EntityType.ENDERMAN, 1)
				)),
				Map.entry("water_overworld", entry(
						List.of(Fluids.WATER, Fluids.FLOWING_WATER), Optional.of(Level.OVERWORLD), 0.05F,
						fishingEntity(EntityType.COD, 20),
						fishingEntity(EntityType.SALMON, 20),
						fishingEntity(EntityType.PUFFERFISH, 8),
						fishingEntity(EntityType.TROPICAL_FISH, 5),
						fishingEntity(SpectrumEntityTypes.CRAWFISH.get(), 5),
						fishingEntity(EntityType.SQUID, 4),
						fishingEntity(EntityType.TURTLE, 2),
						fishingEntity(EntityType.DOLPHIN, 1),
						fishingEntity(EntityType.AXOLOTL, 1),
						fishingEntity(EntityType.DROWNED, 4),
						fishingEntity(EntityType.GUARDIAN, 1)
				))
		);
		
		List<CompletableFuture<?>> writes = new ArrayList<>();
		for (Map.Entry<String, EntityFishingEntry> entry : entries) {
			JsonElement json = EntityFishingEntry.CODEC.encodeStart(JsonOps.INSTANCE, entry.getValue()).getOrThrow();
			ResourceLocation path = SpectrumCommon.locate(entry.getKey());
			writes.add(DataProvider.saveStable(output, json, pathProvider.json(path)));
		}
		return CompletableFuture.allOf(writes.toArray(new CompletableFuture<?>[0]));
	}
	
	@SafeVarargs
	private static EntityFishingEntry entry(List<Fluid> fluids, Optional<ResourceKey<Level>> dimension, float chance, WeightedEntry.Wrapper<EntityFishingEntity>... entities) {
		return new EntityFishingEntry(fluids, dimension, chance, WeightedRandomList.create(List.of(entities)));
	}
	
	private static WeightedEntry.Wrapper<EntityFishingEntity> fishingEntity(EntityType<?> entityType, int weight) {
		return fishingEntity(entityType, weight, new CompoundTag());
	}
	
	private static WeightedEntry.Wrapper<EntityFishingEntity> fishingEntity(EntityType<?> entityType, int weight, Consumer<CompoundTag> nbtInitializer) {
		CompoundTag nbt = new CompoundTag();
		nbtInitializer.accept(nbt);
		return fishingEntity(entityType, weight, nbt);
	}
	
	private static WeightedEntry.Wrapper<EntityFishingEntity> fishingEntity(EntityType<?> entityType, int weight, CompoundTag nbt) {
		Holder<EntityType<?>> holder = BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(entityType);
		return new WeightedEntry.Wrapper<>(new EntityFishingEntity(holder, nbt), Weight.of(weight));
	}
	
	@Override
	public String getName() {
		return "Spectrum Entity Fishing";
	}
	
}
