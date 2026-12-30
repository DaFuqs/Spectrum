package de.dafuqs.spectrum.data_loaders;

import com.google.gson.*;
import com.mojang.datafixers.util.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import de.dafuqs.spectrum.*;
import net.minecraft.core.component.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.server.packs.resources.*;
import net.minecraft.util.profiling.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.conditions.*;

import java.util.*;

public class CrystalApothecarySimulationsDataLoader extends SimpleJsonResourceReloadListener {
	
	public static final String ID = "crystal_apothecary_simulation";
	public static final CrystalApothecarySimulationsDataLoader INSTANCE = new CrystalApothecarySimulationsDataLoader();
	
	public static final HashMap<Block, SimulatedBlockGrowthEntry> COMPENSATIONS = new HashMap<>();
	
	public record CompensatedLoot(ResourceLocation itemId, int count, DataComponentPatch components) {

		public static final Codec<CompensatedLoot> CODEC = RecordCodecBuilder.create(i -> i.group(
				ResourceLocation.CODEC.fieldOf("id").forGetter(CompensatedLoot::itemId),
				Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(CompensatedLoot::count),
				DataComponentPatch.CODEC.optionalFieldOf("components", DataComponentPatch.EMPTY).forGetter(CompensatedLoot::components)
		).apply(i, CompensatedLoot::new));

		public ItemStack asItemStack() {
			Item item = BuiltInRegistries.ITEM.getOptional(this.itemId)
					.orElseThrow(() -> new IllegalStateException("Unregistered crystal apothecary item: " + this.itemId));
			ItemStack stack = new ItemStack(item, this.count);
			stack.applyComponentsAndValidate(this.components);
			return stack;
		}

	}

	public record SimulatedBlockGrowthEntry(ResourceLocation buddingBlockId, List<ResourceLocation> validNeighborBlockIds, int ticksForCompensationLootPerValidNeighbor, CompensatedLoot compensatedLoot) {

		public static final Codec<SimulatedBlockGrowthEntry> CODEC = RecordCodecBuilder.create(i -> i.group(
				ResourceLocation.CODEC.fieldOf("budding_block").forGetter(SimulatedBlockGrowthEntry::buddingBlockId),
				ResourceLocation.CODEC.listOf().fieldOf("valid_neighbor_blocks").forGetter(SimulatedBlockGrowthEntry::validNeighborBlockIds),
				Codec.INT.optionalFieldOf("ticks_for_compensation_loot_per_valid_neighbor", 10000).forGetter(SimulatedBlockGrowthEntry::ticksForCompensationLootPerValidNeighbor),
				CompensatedLoot.CODEC.fieldOf("compensated_loot").forGetter(SimulatedBlockGrowthEntry::compensatedLoot)
		).apply(i, SimulatedBlockGrowthEntry::new));

		public Block buddingBlock() {
			return BuiltInRegistries.BLOCK.getOptional(this.buddingBlockId)
					.orElseThrow(() -> new IllegalStateException("Unregistered crystal apothecary block: " + this.buddingBlockId));
		}

		public Collection<Block> validNeighbors() {
			return this.validNeighborBlockIds.stream()
					.map(id -> BuiltInRegistries.BLOCK.getOptional(id)
							.orElseThrow(() -> new IllegalStateException("Unregistered crystal apothecary block: " + id)))
					.toList();
		}

		public ItemStack compensatedStack() {
			return this.compensatedLoot.asItemStack();
		}

	}

	private CrystalApothecarySimulationsDataLoader() {
		super(new Gson(), ID);
	}
	
	@Override
	protected void apply(Map<ResourceLocation, JsonElement> prepared, ResourceManager manager, ProfilerFiller profiler) {
		COMPENSATIONS.clear();
		prepared.forEach((identifier, jsonElement) -> {
			DataResult<Pair<Optional<SimulatedBlockGrowthEntry>, JsonElement>> result = ConditionalOps.createConditionalCodec(SimulatedBlockGrowthEntry.CODEC).decode(JsonOps.INSTANCE, jsonElement.getAsJsonObject());
			// ConditionalOps.createConditionalCodec makes the data loader respect load conditions. Hooooray!
			if (result.isSuccess() && result.getOrThrow().getFirst().isPresent()) {
				SimulatedBlockGrowthEntry entry = result.getOrThrow().getFirst().get();
				try {
					Block buddingBlock = entry.buddingBlock();
					entry.validNeighbors();
					entry.compensatedStack();
					COMPENSATIONS.put(buddingBlock, entry);
				} catch (IllegalStateException exception) {
					SpectrumCommon.logError("Crystal Apothecary Simulation error for " + identifier + ": " + exception.getMessage() + ". Ignoring that one.");
					return;
				}
			}
			
		});
	}
	
}
