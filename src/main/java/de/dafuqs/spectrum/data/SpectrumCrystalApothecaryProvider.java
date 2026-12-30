package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.data_loaders.CrystalApothecarySimulationsDataLoader.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.component.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumCrystalApothecaryProvider implements DataProvider {

	private record Entry(String path, ResourceLocation buddingBlock, List<ResourceLocation> validNeighbors, int ticksPerNeighbor, ResourceLocation compensatedLoot, int count, String requiredModId) {}

	private static final int DEFAULT_TICKS_PER_NEIGHBOR = 10000;
	private static final int EXTENDED_TICKS_PER_NEIGHBOR = 20000;
	private static final int DEFAULT_COMPENSATED_LOOT_COUNT = 2;
	private static final int SINGLE_COMPENSATED_LOOT_COUNT = 1;

	private static List<Entry> definitions() {
		List<Entry> entries = new ArrayList<>();
		entries.addAll(vanilla());
		entries.addAll(ae2());
		entries.addAll(biomemakeover());
		entries.addAll(byg());
		entries.addAll(geodePlus());
		entries.addAll(geore());
		entries.addAll(geodes());
		entries.addAll(mythicupgrades());
		entries.addAll(nomansland());
		entries.addAll(tconstruct());
		return entries;
	}

	private static List<Entry> vanilla() {
		return List.of(
			new Entry(
				"amethyst",
				blockId(Blocks.BUDDING_AMETHYST),
				List.of(blockId(Blocks.SMALL_AMETHYST_BUD), blockId(Blocks.MEDIUM_AMETHYST_BUD), blockId(Blocks.LARGE_AMETHYST_BUD), blockId(Blocks.AMETHYST_CLUSTER), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				itemId(Items.AMETHYST_SHARD),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				""
			),
			new Entry(
				"citrine",
				blockId(SpectrumBlocks.BUDDING_CITRINE.get()),
				List.of(blockId(SpectrumBlocks.SMALL_CITRINE_BUD.get()), blockId(SpectrumBlocks.MEDIUM_CITRINE_BUD.get()), blockId(SpectrumBlocks.LARGE_CITRINE_BUD.get()), blockId(SpectrumBlocks.CITRINE_CLUSTER.get()), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				itemId(SpectrumItems.CITRINE_SHARD.get()),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				""
			),
			new Entry(
				"moonstone",
				blockId(SpectrumBlocks.BUDDING_MOONSTONE.get()),
				List.of(blockId(SpectrumBlocks.SMALL_MOONSTONE_BUD.get()), blockId(SpectrumBlocks.MEDIUM_MOONSTONE_BUD.get()), blockId(SpectrumBlocks.LARGE_MOONSTONE_BUD.get()), blockId(SpectrumBlocks.MOONSTONE_CLUSTER.get()), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				itemId(SpectrumItems.MOONSTONE_SHARD.get()),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				""
			),
			new Entry(
				"onyx",
				blockId(SpectrumBlocks.BUDDING_ONYX.get()),
				List.of(blockId(SpectrumBlocks.SMALL_ONYX_BUD.get()), blockId(SpectrumBlocks.MEDIUM_ONYX_BUD.get()), blockId(SpectrumBlocks.LARGE_ONYX_BUD.get()), blockId(SpectrumBlocks.ONYX_CLUSTER.get()), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				itemId(SpectrumItems.ONYX_SHARD.get()),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				""
			),
			new Entry(
				"topaz",
				blockId(SpectrumBlocks.BUDDING_TOPAZ.get()),
				List.of(blockId(SpectrumBlocks.SMALL_TOPAZ_BUD.get()), blockId(SpectrumBlocks.MEDIUM_TOPAZ_BUD.get()), blockId(SpectrumBlocks.LARGE_TOPAZ_BUD.get()), blockId(SpectrumBlocks.TOPAZ_CLUSTER.get()), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				itemId(SpectrumItems.TOPAZ_SHARD.get()),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				""
			)
		);
	}

	private static List<Entry> ae2() {
		return List.of(
			new Entry(
				"ae2/chipped_budding_quartz",
				id("ae2:chipped_budding_quartz"),
				List.of(id("ae2:small_quartz_bud"), id("ae2:medium_quartz_bud"), id("ae2:large_quartz_bud"), id("ae2:quartz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				40000,
				id("ae2:certus_quartz_crystal"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"ae2"
			),
			new Entry(
				"ae2/damaged_budding_quartz",
				id("ae2:damaged_budding_quartz"),
				List.of(id("ae2:small_quartz_bud"), id("ae2:medium_quartz_bud"), id("ae2:large_quartz_bud"), id("ae2:quartz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				160000,
				id("ae2:certus_quartz_crystal"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"ae2"
			),
			new Entry(
				"ae2/flawed_budding_quartz",
				id("ae2:flawed_budding_quartz"),
				List.of(id("ae2:small_quartz_bud"), id("ae2:medium_quartz_bud"), id("ae2:large_quartz_bud"), id("ae2:quartz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("ae2:certus_quartz_crystal"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"ae2"
			),
			new Entry(
				"ae2/flawless_budding_quartz",
				id("ae2:flawless_budding_quartz"),
				List.of(id("ae2:small_quartz_bud"), id("ae2:medium_quartz_bud"), id("ae2:large_quartz_bud"), id("ae2:quartz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("ae2:certus_quartz_crystal"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"ae2"
			)
		);
	}

	private static List<Entry> biomemakeover() {
		return List.of(
			new Entry(
				"biome_makeover/illunite",
				id("biomemakeover:budding_illunite"),
				List.of(id("biomemakeover:small_illunite_bud"), id("biomemakeover:medium_illunite_bud"), id("biomemakeover:large_illunite_bud"), id("biomemakeover:illunite_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("biomemakeover:illunite_shard"),
				4,
				"biomemakeover"
			)
		);
	}

	private static List<Entry> byg() {
		return List.of(
			new Entry(
				"byg/ametrine",
				id("byg:budding_ametrine_ore"),
				List.of(blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("byg:ametrine_gems"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"byg"
			),
			new Entry(
				"byg/subzero_crystal",
				id("byg:budding_subzero_crystal"),
				List.of(id("byg:small_subzero_crystal_bud"), id("byg:medium_subzero_crystal_bud"), id("byg:large_subzero_crystal_bud"), id("byg:subzero_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("byg:subzero_crystal_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"byg"
			),
			new Entry(
				"byg/therium",
				id("byg:budding_therium_crystal"),
				List.of(id("byg:small_therium_crystal_bud"), id("byg:medium_therium_crystal_bud"), id("byg:large_therium_crystal_bud"), id("byg:therium_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("byg:therium_crystal_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"byg"
			)
		);
	}

	private static List<Entry> geodePlus() {
		return List.of(
			new Entry(
				"geode_plus/basalt_ancient_debris",
				id("geode_plus:budding_basalt_ancient_debris"),
				List.of(id("geode_plus:small_nether_ancient_debris_bud"), id("geode_plus:medium_nether_ancient_debris_bud"), id("geode_plus:large_nether_ancient_debris_bud"), id("geode_plus:nether_ancient_debris_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.NETHERITE_SCRAP),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/basalt_glowstone",
				id("geode_plus:budding_basalt_glowstone"),
				List.of(id("geode_plus:small_nether_glowstone_bud"), id("geode_plus:medium_nether_glowstone_bud"), id("geode_plus:large_nether_glowstone_bud"), id("geode_plus:nether_glowstone_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.GLOWSTONE_DUST),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/basalt_gold_nugget",
				id("geode_plus:budding_basalt_gold_nugget"),
				List.of(id("geode_plus:small_nether_gold_nugget_bud"), id("geode_plus:medium_nether_gold_nugget_bud"), id("geode_plus:large_nether_gold_nugget_bud"), id("geode_plus:nether_gold_nugget_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.GOLD_NUGGET),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/basalt_quartz",
				id("geode_plus:budding_basalt_quartz"),
				List.of(id("geode_plus:small_nether_quartz_bud"), id("geode_plus:medium_nether_quartz_bud"), id("geode_plus:large_nether_quartz_bud"), id("geode_plus:nether_quartz_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.QUARTZ),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/blackstone_ancient_debris",
				id("geode_plus:budding_blackstone_ancient_debris"),
				List.of(id("geode_plus:small_nether_ancient_debris_bud"), id("geode_plus:medium_nether_ancient_debris_bud"), id("geode_plus:large_nether_ancient_debris_bud"), id("geode_plus:nether_ancient_debris_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.NETHERITE_SCRAP),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/blackstone_glowstone",
				id("geode_plus:budding_blackstone_glowstone"),
				List.of(id("geode_plus:small_nether_glowstone_bud"), id("geode_plus:medium_nether_glowstone_bud"), id("geode_plus:large_nether_glowstone_bud"), id("geode_plus:nether_glowstone_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.GLOWSTONE_DUST),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/blackstone_gold_nugget",
				id("geode_plus:budding_blackstone_gold_nugget"),
				List.of(id("geode_plus:small_nether_gold_nugget_bud"), id("geode_plus:medium_nether_gold_nugget_bud"), id("geode_plus:large_nether_gold_nugget_bud"), id("geode_plus:nether_gold_nugget_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.GOLD_NUGGET),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/blackstone_quartz",
				id("geode_plus:budding_blackstone_quartz"),
				List.of(id("geode_plus:small_nether_quartz_bud"), id("geode_plus:medium_nether_quartz_bud"), id("geode_plus:large_nether_quartz_bud"), id("geode_plus:nether_quartz_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.QUARTZ),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/celestite",
				id("geode_plus:budding_celestite"),
				List.of(id("geode_plus:small_celestite_bud"), id("geode_plus:medium_celestite_bud"), id("geode_plus:large_celestite_bud"), id("geode_plus:celestite_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geode_plus:celestite_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/deepslate_diamond",
				id("geode_plus:budding_deepslate_diamond"),
				List.of(id("geode_plus:small_diamond_bud"), id("geode_plus:medium_diamond_bud"), id("geode_plus:large_diamond_bud"), id("geode_plus:diamond_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.DIAMOND),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/deepslate_emerald",
				id("geode_plus:budding_deepslate_emerald"),
				List.of(id("geode_plus:small_emerald_bud"), id("geode_plus:medium_emerald_bud"), id("geode_plus:large_emerald_bud"), id("geode_plus:emerald_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.EMERALD),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/deepslate_lapis",
				id("geode_plus:budding_deepslate_lapis"),
				List.of(id("geode_plus:small_lapis_bud"), id("geode_plus:medium_lapis_bud"), id("geode_plus:large_lapis_bud"), id("geode_plus:lapis_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.LAPIS_LAZULI),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/deepslate_redstone",
				id("geode_plus:budding_deepslate_redstone"),
				List.of(id("geode_plus:small_redstone_bud"), id("geode_plus:medium_redstone_bud"), id("geode_plus:large_redstone_bud"), id("geode_plus:redstone_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.REDSTONE),
				3,
				"geode_plus"
			),
			new Entry(
				"geode_plus/diamond",
				id("geode_plus:budding_diamond"),
				List.of(id("geode_plus:small_diamond_bud"), id("geode_plus:medium_diamond_bud"), id("geode_plus:large_diamond_bud"), id("geode_plus:diamond_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.DIAMOND),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/echo",
				id("geode_plus:budding_echo"),
				List.of(id("geode_plus:small_echo_bud"), id("geode_plus:medium_echo_bud"), id("geode_plus:large_echo_bud"), id("geode_plus:echo_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.ECHO_SHARD),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/emerald",
				id("geode_plus:budding_emerald"),
				List.of(id("geode_plus:small_emerald_bud"), id("geode_plus:medium_emerald_bud"), id("geode_plus:large_emerald_bud"), id("geode_plus:emerald_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.EMERALD),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/lapis",
				id("geode_plus:budding_lapis"),
				List.of(id("geode_plus:small_lapis_bud"), id("geode_plus:medium_lapis_bud"), id("geode_plus:large_lapis_bud"), id("geode_plus:lapis_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.LAPIS_LAZULI),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/nether_ancient_debris",
				id("geode_plus:budding_nether_ancient_debris"),
				List.of(id("geode_plus:small_nether_ancient_debris_bud"), id("geode_plus:medium_nether_ancient_debris_bud"), id("geode_plus:large_nether_ancient_debris_bud"), id("geode_plus:nether_ancient_debris_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.NETHERITE_SCRAP),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/nether_glowstone",
				id("geode_plus:budding_nether_glowstone"),
				List.of(id("geode_plus:small_nether_glowstone_bud"), id("geode_plus:medium_nether_glowstone_bud"), id("geode_plus:large_nether_glowstone_bud"), id("geode_plus:nether_glowstone_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.GLOWSTONE_DUST),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/nether_gold_nugget",
				id("geode_plus:budding_nether_gold_nugget"),
				List.of(id("geode_plus:small_nether_gold_nugget_bud"), id("geode_plus:medium_nether_gold_nugget_bud"), id("geode_plus:large_nether_gold_nugget_bud"), id("geode_plus:nether_gold_nugget_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.GOLD_NUGGET),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/nether_quartz",
				id("geode_plus:budding_nether_quartz"),
				List.of(id("geode_plus:small_nether_quartz_bud"), id("geode_plus:medium_nether_quartz_bud"), id("geode_plus:large_nether_quartz_bud"), id("geode_plus:nether_quartz_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.QUARTZ),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/pink_topaz",
				id("geode_plus:budding_pink_topaz"),
				List.of(id("geode_plus:small_pink_topaz_bud"), id("geode_plus:medium_pink_topaz_bud"), id("geode_plus:large_pink_topaz_bud"), id("geode_plus:pink_topaz_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geode_plus:pink_topaz"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/prismarine",
				id("geode_plus:budding_prismarine"),
				List.of(id("geode_plus:small_prismarine_bud"), id("geode_plus:medium_prismarine_bud"), id("geode_plus:large_prismarine_bud"), id("geode_plus:prismarine_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.PRISMARINE_SHARD),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/redstone",
				id("geode_plus:budding_redstone"),
				List.of(id("geode_plus:small_redstone_bud"), id("geode_plus:medium_redstone_bud"), id("geode_plus:large_redstone_bud"), id("geode_plus:redstone_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.REDSTONE),
				3,
				"geode_plus"
			),
			new Entry(
				"geode_plus/sculk_diamond",
				id("geode_plus:budding_sculk_diamond"),
				List.of(id("geode_plus:small_diamond_bud"), id("geode_plus:medium_diamond_bud"), id("geode_plus:large_diamond_bud"), id("geode_plus:diamond_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.DIAMOND),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/sculk_emerald",
				id("geode_plus:budding_sculk_emerald"),
				List.of(id("geode_plus:small_emerald_bud"), id("geode_plus:medium_emerald_bud"), id("geode_plus:large_emerald_bud"), id("geode_plus:emerald_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.EMERALD),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/sculk_lapis",
				id("geode_plus:budding_sculk_lapis"),
				List.of(id("geode_plus:small_lapis_bud"), id("geode_plus:medium_lapis_bud"), id("geode_plus:large_lapis_bud"), id("geode_plus:lapis_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.LAPIS_LAZULI),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			),
			new Entry(
				"geode_plus/sculk_redstone",
				id("geode_plus:budding_sculk_redstone"),
				List.of(id("geode_plus:small_redstone_bud"), id("geode_plus:medium_redstone_bud"), id("geode_plus:large_redstone_bud"), id("geode_plus:redstone_crystal"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.REDSTONE),
				3,
				"geode_plus"
			),
			new Entry(
				"geode_plus/wrappist",
				id("geode_plus:budding_wrappist"),
				List.of(id("geode_plus:small_wrappist_bud"), id("geode_plus:medium_wrappist_bud"), id("geode_plus:large_wrappist_bud"), id("geode_plus:wrappist_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geode_plus:wrappist_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geode_plus"
			)
		);
	}

	private static List<Entry> geore() {
		return List.of(
			new Entry(
				"geore/allthemodium",
				id("geore:budding_allthemodium"),
				List.of(id("geore:small_allthemodium_bud"), id("geore:medium_allthemodium_bud"), id("geore:large_allthemodium_bud"), id("geore:allthemodium_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:allthemodium_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/aluminum",
				id("geore:budding_aluminum"),
				List.of(id("geore:small_aluminum_bud"), id("geore:medium_aluminum_bud"), id("geore:large_aluminum_bud"), id("geore:aluminum_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:aluminum_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/ancient_debris",
				id("geore:budding_ancient_debris"),
				List.of(id("geore:small_ancient_debris_bud"), id("geore:medium_ancient_debris_bud"), id("geore:large_ancient_debris_bud"), id("geore:ancient_debris_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:ancient_debris_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/black_quartz",
				id("geore:budding_black_quartz"),
				List.of(id("geore:small_black_quartz_bud"), id("geore:medium_black_quartz_bud"), id("geore:large_black_quartz_bud"), id("geore:black_quartz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:black_quartz_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/coal",
				id("geore:budding_coal"),
				List.of(id("geore:small_coal_bud"), id("geore:medium_coal_bud"), id("geore:large_coal_bud"), id("geore:coal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:coal_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/copper",
				id("geore:budding_copper"),
				List.of(id("geore:small_copper_bud"), id("geore:medium_copper_bud"), id("geore:large_copper_bud"), id("geore:copper_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:copper_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/diamond",
				id("geore:budding_diamond"),
				List.of(id("geore:small_diamond_bud"), id("geore:medium_diamond_bud"), id("geore:large_diamond_bud"), id("geore:diamond_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:diamond_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/emerald",
				id("geore:budding_emerald"),
				List.of(id("geore:small_emerald_bud"), id("geore:medium_emerald_bud"), id("geore:large_emerald_bud"), id("geore:emerald_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:emerald_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/gold",
				id("geore:budding_gold"),
				List.of(id("geore:small_gold_bud"), id("geore:medium_gold_bud"), id("geore:large_gold_bud"), id("geore:gold_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:gold_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/iron",
				id("geore:budding_iron"),
				List.of(id("geore:small_iron_bud"), id("geore:medium_iron_bud"), id("geore:large_iron_bud"), id("geore:iron_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:iron_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/lapis",
				id("geore:budding_lapis"),
				List.of(id("geore:small_lapis_bud"), id("geore:medium_lapis_bud"), id("geore:large_lapis_bud"), id("geore:lapis_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:lapis_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/lead",
				id("geore:budding_lead"),
				List.of(id("geore:small_lead_bud"), id("geore:medium_lead_bud"), id("geore:large_lead_bud"), id("geore:lead_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:lead_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/monazite",
				id("geore:budding_monazite"),
				List.of(id("geore:small_monazite_bud"), id("geore:medium_monazite_bud"), id("geore:large_monazite_bud"), id("geore:monazite_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:monazite_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/nickel",
				id("geore:budding_nickel"),
				List.of(id("geore:small_nickel_bud"), id("geore:medium_nickel_bud"), id("geore:large_nickel_bud"), id("geore:nickel_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:nickel_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/osmium",
				id("geore:budding_osmium"),
				List.of(id("geore:small_osmium_bud"), id("geore:medium_osmium_bud"), id("geore:large_osmium_bud"), id("geore:osmium_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:osmium_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/platinum",
				id("geore:budding_platinum"),
				List.of(id("geore:small_platinum_bud"), id("geore:medium_platinum_bud"), id("geore:large_platinum_bud"), id("geore:platinum_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:platinum_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/quartz",
				id("geore:budding_quartz"),
				List.of(id("geore:small_quartz_bud"), id("geore:medium_quartz_bud"), id("geore:large_quartz_bud"), id("geore:quartz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:quartz_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/redstone",
				id("geore:budding_redstone"),
				List.of(id("geore:small_redstone_bud"), id("geore:medium_redstone_bud"), id("geore:large_redstone_bud"), id("geore:redstone_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:redstone_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/ruby",
				id("geore:budding_ruby"),
				List.of(id("geore:small_ruby_bud"), id("geore:medium_ruby_bud"), id("geore:large_ruby_bud"), id("geore:ruby_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:ruby_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/sapphire",
				id("geore:budding_sapphire"),
				List.of(id("geore:small_sapphire_bud"), id("geore:medium_sapphire_bud"), id("geore:large_sapphire_bud"), id("geore:sapphire_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:sapphire_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/silver",
				id("geore:budding_silver"),
				List.of(id("geore:small_silver_bud"), id("geore:medium_silver_bud"), id("geore:large_silver_bud"), id("geore:silver_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:silver_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/tin",
				id("geore:budding_tin"),
				List.of(id("geore:small_tin_bud"), id("geore:medium_tin_bud"), id("geore:large_tin_bud"), id("geore:tin_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:tin_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/topaz",
				id("geore:budding_topaz"),
				List.of(id("geore:small_topaz_bud"), id("geore:medium_topaz_bud"), id("geore:large_topaz_bud"), id("geore:topaz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:topaz_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/tungsten",
				id("geore:budding_tungsten"),
				List.of(id("geore:small_tungsten_bud"), id("geore:medium_tungsten_bud"), id("geore:large_tungsten_bud"), id("geore:tungsten_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:tungsten_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/unobtainium",
				id("geore:budding_unobtanium"),
				List.of(id("geore:small_unobtainium_bud"), id("geore:medium_unobtainium_bud"), id("geore:large_unobtainium_bud"), id("geore:unobtainium_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:unobtainium_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/uraninite",
				id("geore:budding_uraninite"),
				List.of(id("geore:small_uraninite_bud"), id("geore:medium_uraninite_bud"), id("geore:large_uraninite_bud"), id("geore:uraninite_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:uraninite_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/uranium",
				id("geore:budding_uranium"),
				List.of(id("geore:small_uranium_bud"), id("geore:medium_uranium_bud"), id("geore:large_uranium_bud"), id("geore:uranium_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:uranium_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/vibranium",
				id("geore:budding_vibranium"),
				List.of(id("geore:small_vibranium_bud"), id("geore:medium_vibranium_bud"), id("geore:large_vibranium_bud"), id("geore:vibranium_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:vibranium_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			),
			new Entry(
				"geore/zinc",
				id("geore:budding_zinc"),
				List.of(id("geore:small_zinc_bud"), id("geore:medium_zinc_bud"), id("geore:large_zinc_bud"), id("geore:zinc_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geore:zinc_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geore"
			)
		);
	}

	private static List<Entry> geodes() {
		return List.of(
			new Entry(
				"more_geodes/echo",
				id("geodes:budding_echo_block"),
				List.of(id("geodes:small_echo_bud"), id("geodes:medium_echo_bud"), id("geodes:large_echo_bud"), id("geodes:echo_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.ECHO_SHARD),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"geodes"
			),
			new Entry(
				"more_geodes/emerald",
				id("geodes:budding_emerald"),
				List.of(id("geodes:small_emerald_bud"), id("geodes:medium_emerald_bud"), id("geodes:large_emerald_bud"), id("geodes:emerald_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.EMERALD),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geodes"
			),
			new Entry(
				"more_geodes/gypsum",
				id("geodes:budding_gypsum"),
				List.of(id("geodes:small_gypsum_bud"), id("geodes:medium_gypsum_bud"), id("geodes:large_gypsum_bud"), id("geodes:gypsum_rose"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("geodes:gypsum_shard"),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geodes"
			),
			new Entry(
				"more_geodes/lapis",
				id("geodes:budding_lapis"),
				List.of(id("geodes:small_lapis_bud"), id("geodes:medium_lapis_bud"), id("geodes:large_lapis_bud"), id("geodes:lapis_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.LAPIS_LAZULI),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geodes"
			),
			new Entry(
				"more_geodes/quartz",
				id("geodes:budding_quartz"),
				List.of(id("geodes:small_quartz_bud"), id("geodes:medium_quartz_bud"), id("geodes:large_quartz_bud"), id("geodes:quartz_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				itemId(Items.QUARTZ),
				DEFAULT_COMPENSATED_LOOT_COUNT,
				"geodes"
			)
		);
	}

	private static List<Entry> mythicupgrades() {
		return List.of(
			new Entry(
				"mythicupgrades/ametrine_crystal",
				id("mythicupgrades:budding_ametrine_crystal"),
				List.of(id("mythicupgrades:small_ametrine_crystal_bud"), id("mythicupgrades:medium_ametrine_crystal_bud"), id("mythicupgrades:large_ametrine_crystal_bud"), id("mythicupgrades:ametrine_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("mythicupgrades:ametrine_crystal_shard"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"mythicupgrades"
			),
			new Entry(
				"mythicupgrades/aquamarine_crystal",
				id("mythicupgrades:budding_aquamarine_crystal"),
				List.of(id("mythicupgrades:small_aquamarine_crystal_bud"), id("mythicupgrades:medium_aquamarine_crystal_bud"), id("mythicupgrades:large_aquamarine_crystal_bud"), id("mythicupgrades:aquamarine_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("mythicupgrades:aquamarine_crystal_shard"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"mythicupgrades"
			),
			new Entry(
				"mythicupgrades/jade_crystal",
				id("mythicupgrades:budding_jade_crystal"),
				List.of(id("mythicupgrades:small_jade_crystal_bud"), id("mythicupgrades:medium_jade_crystal_bud"), id("mythicupgrades:large_jade_crystal_bud"), id("mythicupgrades:jade_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("mythicupgrades:jade_crystal_shard"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"mythicupgrades"
			),
			new Entry(
				"mythicupgrades/ruby_crystal",
				id("mythicupgrades:budding_ruby_crystal"),
				List.of(id("mythicupgrades:small_ruby_crystal_bud"), id("mythicupgrades:medium_ruby_crystal_bud"), id("mythicupgrades:large_ruby_crystal_bud"), id("mythicupgrades:ruby_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("mythicupgrades:ruby_crystal_shard"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"mythicupgrades"
			),
			new Entry(
				"mythicupgrades/sapphire_crystal",
				id("mythicupgrades:budding_sapphire_crystal"),
				List.of(id("mythicupgrades:small_sapphire_crystal_bud"), id("mythicupgrades:medium_sapphire_crystal_bud"), id("mythicupgrades:large_sapphire_crystal_bud"), id("mythicupgrades:sapphire_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("mythicupgrades:sapphire_crystal_shard"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"mythicupgrades"
			),
			new Entry(
				"mythicupgrades/topaz_crystal",
				id("mythicupgrades:budding_topaz_crystal"),
				List.of(id("mythicupgrades:small_topaz_crystal_bud"), id("mythicupgrades:medium_topaz_crystal_bud"), id("mythicupgrades:large_topaz_crystal_bud"), id("mythicupgrades:topaz_crystal_cluster"), blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				EXTENDED_TICKS_PER_NEIGHBOR,
				id("mythicupgrades:topaz_crystal_shard"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"mythicupgrades"
			)
		);
	}

	private static List<Entry> nomansland() {
		return List.of(
			new Entry(
				"nomansland/quartzite",
				id("nomansland:budding_quartzite"),
				List.of(blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				itemId(Items.QUARTZ),
				4,
				"nomansland"
			)
		);
	}

	private static List<Entry> tconstruct() {
		return List.of(
			new Entry(
				"tconstruct/earth_slime_crystal",
				id("tconstruct:budding_earth_slime_crystal"),
				List.of(blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("tconstruct:earth_slime_crystal"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"tconstruct"
			),
			new Entry(
				"tconstruct/ender_slime_crystal",
				id("tconstruct:budding_ender_slime_crystal"),
				List.of(blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("tconstruct:ender_slime_crystal"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"tconstruct"
			),
			new Entry(
				"tconstruct/ichor_slime_crystal",
				id("tconstruct:budding_ichor_slime_crystal"),
				List.of(blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("tconstruct:ichor_slime_crystal"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"tconstruct"
			),
			new Entry(
				"tconstruct/sky_slime_crystal",
				id("tconstruct:budding_sky_slime_crystal"),
				List.of(blockId(Blocks.AIR), blockId(Blocks.CAVE_AIR), blockId(Blocks.WATER)),
				DEFAULT_TICKS_PER_NEIGHBOR,
				id("tconstruct:sky_slime_crystal"),
				SINGLE_COMPENSATED_LOOT_COUNT,
				"tconstruct"
			)
		);
	}
	private final PackOutput.PathProvider pathProvider;

	public SpectrumCrystalApothecaryProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "crystal_apothecary_simulation");
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<CompletableFuture<?>> writes = new ArrayList<>();
		for (Entry definition : definitions()) {
			SimulatedBlockGrowthEntry entry = new SimulatedBlockGrowthEntry(
					definition.buddingBlock(),
					definition.validNeighbors(),
					definition.ticksPerNeighbor(),
					new CompensatedLoot(definition.compensatedLoot(), definition.count(), DataComponentPatch.EMPTY)
			);
			JsonObject json = SimulatedBlockGrowthEntry.CODEC.encodeStart(JsonOps.INSTANCE, entry).getOrThrow().getAsJsonObject();
			if (!definition.requiredModId().isEmpty()) {
				JsonObject condition = new JsonObject();
				condition.addProperty("type", "neoforge:mod_loaded");
				condition.addProperty("modid", definition.requiredModId());
				JsonArray conditions = new JsonArray();
				conditions.add(condition);
				json.add("neoforge:conditions", conditions);
			}
			ResourceLocation path = SpectrumCommon.locate(definition.path());
			writes.add(DataProvider.saveStable(output, json, pathProvider.json(path)));
		}
		return CompletableFuture.allOf(writes.toArray(new CompletableFuture<?>[0]));
	}

	private static ResourceLocation blockId(Block block) {
		return BuiltInRegistries.BLOCK.getKey(block);
	}

	private static ResourceLocation itemId(Item item) {
		return BuiltInRegistries.ITEM.getKey(item);
	}

	private static ResourceLocation id(String id) {
		return ResourceLocation.parse(id);
	}

	@Override
	public String getName() {
		return "Spectrum Crystal Apothecary Simulations";
	}

}
