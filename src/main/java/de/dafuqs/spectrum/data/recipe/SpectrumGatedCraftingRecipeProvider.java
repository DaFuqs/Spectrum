package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.recipe.crafting.*;
import de.dafuqs.spectrum.registries.SpectrumResourceConditions;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.neoforged.neoforge.common.crafting.CompoundIngredient;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumGatedCraftingRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumGatedCraftingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		shaped(output, "spectrum:crafting_table/bismuth/bismuth_block", "compacting", "spectrum:lategame/collect_bismuth_crystal", null, result("spectrum:bismuth_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:bismuth_crystal"))));
		shaped(output, "spectrum:crafting_table/bismuth/bismuth_bricks", null, "spectrum:lategame/collect_bismuth_crystal", null, result("spectrum:bismuth_bricks", 4), new String[] {"BB", "BB"}, Map.ofEntries(Map.entry('B', itemIngredient("spectrum:bismuth_block"))));
		shaped(output, "spectrum:crafting_table/compacting/amethyst_powder_block", "compacting", "spectrum:hidden/collect_shards/amethyst", null, result("spectrum:amethyst_powder_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:amethyst_powder"))));
		shaped(output, "spectrum:crafting_table/compacting/bedrock_dust_block", "compacting", "spectrum:midgame/break_decayed_bedrock", null, result("spectrum:bedrock_dust_block", 1), new String[] {"BBB", "BBB", "BBB"}, Map.ofEntries(Map.entry('B', itemIngredient("spectrum:bedrock_dust"))));
		shaped(output, "spectrum:crafting_table/compacting/citrine_powder_block", "compacting", "spectrum:hidden/collect_shards/citrine", null, result("spectrum:citrine_powder_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:citrine_powder"))));
		shaped(output, "spectrum:crafting_table/compacting/moonstone_powder_block", "compacting", "spectrum:lategame/collect_moonstone", null, result("spectrum:moonstone_powder_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:moonstone_powder"))));
		shaped(output, "spectrum:crafting_table/compacting/neolith_block", "compacting", "spectrum:midgame/collect_neolith", null, result("spectrum:neolith_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:neolith"))));
		shaped(output, "spectrum:crafting_table/compacting/onyx_powder_block", "compacting", "spectrum:create_onyx_shard", null, result("spectrum:onyx_powder_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:onyx_powder"))));
		shaped(output, "spectrum:crafting_table/compacting/paltaeria_floatblock", "compacting", "spectrum:lategame/carry_too_many_low_gravity_blocks", null, result("spectrum:paltaeria_floatblock", 1), new String[] {"###", "###", "###"}, Map.ofEntries(Map.entry('#', itemIngredient("spectrum:paltaeria_fragments"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_azurite_block", "compacting", "spectrum:midgame/collect_azurite", null, result("spectrum:pure_azurite_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:pure_azurite"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_bloodstone_block", "compacting", "spectrum:grow_bloodstone_in_crystallarieum", null, result("spectrum:pure_bloodstone_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:pure_bloodstone"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_coal_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_coal_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_coal"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_copper_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_copper_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_copper"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_diamond_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_diamond_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_diamond"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_echo_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_echo_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_echo"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_emerald_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_emerald_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_emerald"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_glowstone_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_glowstone_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_glowstone"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_gold_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_gold_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_gold"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_iron_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_iron_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_iron"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_lapis_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_lapis_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_lapis"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_malachite_block", "compacting", "spectrum:lategame/grow_malachite_in_crystallarieum", null, result("spectrum:pure_malachite_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_malachite"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_netherite_scrap_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_netherite_scrap_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_netherite_scrap"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_prismarine_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_prismarine_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_prismarine"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_quartz_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_quartz_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_quartz"))));
		shaped(output, "spectrum:crafting_table/compacting/pure_redstone_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_redstone_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pure_redstone"))));
		shaped(output, "spectrum:crafting_table/compacting/raw_azurite_block", "compacting", "spectrum:midgame/collect_azurite", null, result("spectrum:raw_azurite_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:raw_azurite"))));
		shaped(output, "spectrum:crafting_table/compacting/raw_bloodstone_block", "compacting", "spectrum:grow_bloodstone_in_crystallarieum", null, result("spectrum:raw_bloodstone_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:raw_bloodstone"))));
		shaped(output, "spectrum:crafting_table/compacting/raw_malachite_block", "compacting", "spectrum:lategame/grow_malachite_in_crystallarieum", null, result("spectrum:raw_malachite_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:raw_malachite"))));
		shaped(output, "spectrum:crafting_table/compacting/shimmerstone_block", "compacting", "spectrum:collect_shimmerstone", null, result("spectrum:shimmerstone_block", 1), new String[] {"SSS", "SSS", "SSS"}, Map.ofEntries(Map.entry('S', itemIngredient("spectrum:shimmerstone_gem"))));
		shaped(output, "spectrum:crafting_table/compacting/stardust_block", "compacting", "spectrum:hidden/collect_stardust", null, result("spectrum:stardust_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:stardust"))));
		shaped(output, "spectrum:crafting_table/compacting/stratine_floatblock", "compacting", "spectrum:midgame/carry_too_many_heavy_gravity_blocks", null, result("spectrum:stratine_floatblock", 1), new String[] {"###", "###", "###"}, Map.ofEntries(Map.entry('#', itemIngredient("spectrum:stratine_fragments"))));
		shaped(output, "spectrum:crafting_table/compacting/topaz_powder_block", "compacting", "spectrum:hidden/collect_shards/topaz", null, result("spectrum:topaz_powder_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:topaz_powder"))));
		shaped(output, "spectrum:crafting_table/compacting/vegetal_block", "compacting", "spectrum:collect_vegetal", null, result("spectrum:vegetal_block", 1), new String[] {"AAA", "AAA", "AAA"}, Map.ofEntries(Map.entry('A', itemIngredient("spectrum:vegetal"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/amethyst_bricks", "gemstone_bricks", "spectrum:hidden/collect_shards/amethyst", null, result("spectrum:amethyst_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("minecraft:amethyst_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/amethyst_pillar", null, "spectrum:hidden/collect_shards/amethyst", null, result("spectrum:amethyst_pillar", 2), new String[] {"W", "W"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_amethyst"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/azurite_bricks", "gemstone_bricks", "spectrum:midgame/grow_azurite_in_crystallarieum", null, result("spectrum:azurite_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("spectrum:pure_azurite_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/bloodstone_bricks", "gemstone_bricks", "spectrum:grow_bloodstone_in_crystallarieum", null, result("spectrum:bloodstone_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("spectrum:pure_bloodstone_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/chiseled_amethyst", null, "spectrum:hidden/collect_shards/amethyst", null, result("spectrum:chiseled_amethyst", 4), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_amethyst"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/chiseled_citrine", null, "spectrum:hidden/collect_shards/citrine", null, result("spectrum:chiseled_citrine", 4), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_citrine"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/chiseled_moonstone", null, "spectrum:lategame/collect_moonstone", null, result("spectrum:chiseled_moonstone", 4), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_moonstone"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/chiseled_onyx", null, "spectrum:create_onyx_shard", null, result("spectrum:chiseled_onyx", 4), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_onyx"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/chiseled_topaz", null, "spectrum:hidden/collect_shards/topaz", null, result("spectrum:chiseled_topaz", 4), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_topaz"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/citrine_block", null, "spectrum:hidden/collect_shards/citrine", null, result("spectrum:citrine_block", 1), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', tagIngredient("c:gems/citrine"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/citrine_bricks", "gemstone_bricks", "spectrum:hidden/collect_shards/citrine", null, result("spectrum:citrine_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("spectrum:citrine_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/citrine_pillar", null, "spectrum:hidden/collect_shards/citrine", null, result("spectrum:citrine_pillar", 2), new String[] {"W", "W"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_citrine"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/malachite_bricks", "gemstone_bricks", "spectrum:lategame/grow_malachite_in_crystallarieum", null, result("spectrum:malachite_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("spectrum:pure_malachite_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/moonstone_block", null, "spectrum:lategame/collect_moonstone", null, result("spectrum:moonstone_block", 1), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:moonstone_shard"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/moonstone_bricks", "gemstone_bricks", "spectrum:lategame/collect_moonstone", null, result("spectrum:moonstone_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("spectrum:moonstone_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/moonstone_pillar", null, "spectrum:lategame/collect_moonstone", null, result("spectrum:moonstone_pillar", 2), new String[] {"W", "W"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_moonstone"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/onyx_block", null, "spectrum:create_onyx_shard", null, result("spectrum:onyx_block", 1), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:onyx_shard"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/onyx_bricks", "gemstone_bricks", "spectrum:create_onyx_shard", null, result("spectrum:onyx_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("spectrum:onyx_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/onyx_pillar", null, "spectrum:create_onyx_shard", null, result("spectrum:onyx_pillar", 2), new String[] {"W", "W"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_onyx"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/polished_amethyst", null, "spectrum:hidden/collect_shards/amethyst", null, result("spectrum:polished_amethyst", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("minecraft:amethyst_shard"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/polished_citrine", null, "spectrum:hidden/collect_shards/citrine", null, result("spectrum:polished_citrine", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', tagIngredient("c:gems/citrine"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/polished_moonstone", null, "spectrum:lategame/collect_moonstone", null, result("spectrum:polished_moonstone", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:moonstone_shard"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/polished_onyx", null, "spectrum:create_onyx_shard", null, result("spectrum:polished_onyx", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:onyx_shard"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/polished_topaz", null, "spectrum:hidden/collect_shards/topaz", null, result("spectrum:polished_topaz", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', tagIngredient("c:gems/topaz"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/topaz_block", null, "spectrum:hidden/collect_shards/topaz", null, result("spectrum:topaz_block", 1), new String[] {"WW", "WW"}, Map.ofEntries(Map.entry('W', tagIngredient("c:gems/topaz"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/topaz_bricks", "gemstone_bricks", "spectrum:hidden/collect_shards/topaz", null, result("spectrum:topaz_bricks", 4), new String[] {"XX", "XX"}, Map.ofEntries(Map.entry('X', itemIngredient("spectrum:topaz_block"))));
		shaped(output, "spectrum:crafting_table/gem_blocks/topaz_pillar", null, "spectrum:hidden/collect_shards/topaz", null, result("spectrum:topaz_pillar", 2), new String[] {"W", "W"}, Map.ofEntries(Map.entry('W', itemIngredient("spectrum:polished_topaz"))));
		shaped(output, "spectrum:crafting_table/guidebook", null, "spectrum:spectrum", null, result("spectrum:guidebook", 1), new String[] {" S ", "SBS", " S "}, Map.ofEntries(Map.entry('S', CompoundIngredient.of(itemIngredient("minecraft:amethyst_shard"), tagIngredient("c:gems/citrine"), tagIngredient("c:gems/topaz"))), Map.entry('B', itemIngredient("minecraft:book"))));
		shaped(output, "spectrum:crafting_table/paintbrush", null, "spectrum:spectrum", null, result("spectrum:paintbrush", 1), new String[] {"  R", " E ", "F  "}, Map.ofEntries(Map.entry('E', itemIngredient("minecraft:stick")), Map.entry('F', itemIngredient("minecraft:gold_ingot")), Map.entry('R', tagIngredient("minecraft:wool"))));
		shaped(output, "spectrum:crafting_table/pedestal_basic_amethyst", null, "spectrum:spectrum", null, result("spectrum:pedestal_basic_amethyst", 1), new String[] {"SSS", "WTW", "CRC"}, Map.ofEntries(Map.entry('S', itemIngredient("minecraft:amethyst_shard")), Map.entry('C', itemIngredient("spectrum:polished_calcite")), Map.entry('W', itemIngredient("spectrum:polished_basalt")), Map.entry('R', itemIngredient("minecraft:redstone")), Map.entry('T', tagIngredient("minecraft:planks"))));
		shaped(output, "spectrum:crafting_table/pedestal_basic_citrine", null, "spectrum:spectrum", null, result("spectrum:pedestal_basic_citrine", 1), new String[] {"SSS", "WTW", "CRC"}, Map.ofEntries(Map.entry('S', tagIngredient("c:gems/citrine")), Map.entry('C', itemIngredient("spectrum:polished_calcite")), Map.entry('W', itemIngredient("spectrum:polished_basalt")), Map.entry('R', itemIngredient("minecraft:redstone")), Map.entry('T', tagIngredient("minecraft:planks"))));
		shaped(output, "spectrum:crafting_table/pedestal_basic_topaz", null, "spectrum:spectrum", null, result("spectrum:pedestal_basic_topaz", 1), new String[] {"SSS", "WTW", "CRC"}, Map.ofEntries(Map.entry('S', tagIngredient("c:gems/topaz")), Map.entry('C', itemIngredient("spectrum:polished_calcite")), Map.entry('W', itemIngredient("spectrum:polished_basalt")), Map.entry('R', itemIngredient("minecraft:redstone")), Map.entry('T', tagIngredient("minecraft:planks"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/black_block", "pigment_compacting", "spectrum:hidden/collect_pigment/black", null, result("spectrum:black_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:black_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/blue_block", "pigment_compacting", "spectrum:hidden/collect_pigment/blue", null, result("spectrum:blue_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:blue_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/brown_block", "pigment_compacting", "spectrum:hidden/collect_pigment/brown", null, result("spectrum:brown_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:brown_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/cyan_block", "pigment_compacting", "spectrum:hidden/collect_pigment/cyan", null, result("spectrum:cyan_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:cyan_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/gray_block", "pigment_compacting", "spectrum:hidden/collect_pigment/gray", null, result("spectrum:gray_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:gray_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/green_block", "pigment_compacting", "spectrum:hidden/collect_pigment/green", null, result("spectrum:green_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:green_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/light_blue_block", "pigment_compacting", "spectrum:hidden/collect_pigment/light_blue", null, result("spectrum:light_blue_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:light_blue_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/light_gray_block", "pigment_compacting", "spectrum:hidden/collect_pigment/light_gray", null, result("spectrum:light_gray_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:light_gray_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/lime_block", "pigment_compacting", "spectrum:hidden/collect_pigment/lime", null, result("spectrum:lime_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:lime_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/magenta_block", "pigment_compacting", "spectrum:hidden/collect_pigment/magenta", null, result("spectrum:magenta_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:magenta_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/orange_block", "pigment_compacting", "spectrum:hidden/collect_pigment/orange", null, result("spectrum:orange_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:orange_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/pink_block", "pigment_compacting", "spectrum:hidden/collect_pigment/pink", null, result("spectrum:pink_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:pink_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/purple_block", "pigment_compacting", "spectrum:hidden/collect_pigment/purple", null, result("spectrum:purple_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:purple_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/red_block", "pigment_compacting", "spectrum:hidden/collect_pigment/red", null, result("spectrum:red_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:red_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/white_block", "pigment_compacting", "spectrum:hidden/collect_pigment/white", null, result("spectrum:white_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:white_pigment"))));
		shaped(output, "spectrum:crafting_table/pigment_blocks/yellow_block", "pigment_compacting", "spectrum:hidden/collect_pigment/yellow", null, result("spectrum:yellow_block", 1), new String[] {"GGG", "GGG", "GGG"}, Map.ofEntries(Map.entry('G', itemIngredient("spectrum:yellow_pigment"))));
		shapeless(output, "spectrum:crafting_table/bismuth/bismuth_crystals_from_bismuth_block", "compacting", "spectrum:lategame/collect_bismuth_crystal", null, result("spectrum:bismuth_crystal", 9), new Ingredient[] {itemIngredient("spectrum:bismuth_block")});
		shapeless(output, "spectrum:crafting_table/compacting/amethyst_powder_from_amethyst_powder_block", "compacting", "spectrum:hidden/collect_shards/amethyst", null, result("spectrum:amethyst_powder", 9), new Ingredient[] {itemIngredient("spectrum:amethyst_powder_block")});
		shapeless(output, "spectrum:crafting_table/compacting/bedrock_dust_block_uncrafting", "compacting", "spectrum:midgame/break_decayed_bedrock", null, result("spectrum:bedrock_dust", 9), new Ingredient[] {itemIngredient("spectrum:bedrock_dust_block")});
		shapeless(output, "spectrum:crafting_table/compacting/citrine_powder_from_citrine_powder_block", "compacting", "spectrum:hidden/collect_shards/citrine", null, result("spectrum:citrine_powder", 9), new Ingredient[] {itemIngredient("spectrum:citrine_powder_block")});
		shapeless(output, "spectrum:crafting_table/compacting/moonstone_powder_from_moonstone_powder_block", "compacting", "spectrum:lategame/collect_moonstone", null, result("spectrum:moonstone_powder", 9), new Ingredient[] {itemIngredient("spectrum:moonstone_powder_block")});
		shapeless(output, "spectrum:crafting_table/compacting/neolith_from_neolith_block", "compacting", "spectrum:midgame/collect_neolith", null, result("spectrum:neolith", 9), new Ingredient[] {itemIngredient("spectrum:neolith_block")});
		shapeless(output, "spectrum:crafting_table/compacting/onyx_powder_from_onyx_powder_block", "compacting", "spectrum:create_onyx_shard", null, result("spectrum:onyx_powder", 9), new Ingredient[] {itemIngredient("spectrum:onyx_powder_block")});
		shapeless(output, "spectrum:crafting_table/compacting/paltaeria_fragments_from_paltaeria_floatblock", "compacting", "spectrum:lategame/carry_too_many_low_gravity_blocks", null, result("spectrum:paltaeria_fragments", 9), new Ingredient[] {itemIngredient("spectrum:paltaeria_floatblock")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_azurite_from_pure_azurite_block", "compacting", "spectrum:midgame/collect_azurite", null, result("spectrum:pure_azurite", 9), new Ingredient[] {itemIngredient("spectrum:pure_azurite_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_bloodstone_from_pure_bloodstone_block", "compacting", "spectrum:grow_bloodstone_in_crystallarieum", null, result("spectrum:pure_bloodstone", 9), new Ingredient[] {itemIngredient("spectrum:pure_bloodstone_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_coal_from_pure_coal_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_coal", 9), new Ingredient[] {itemIngredient("spectrum:pure_coal_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_copper_from_pure_copper_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_copper", 9), new Ingredient[] {itemIngredient("spectrum:pure_copper_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_diamond_from_pure_diamond_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_diamond", 9), new Ingredient[] {itemIngredient("spectrum:pure_diamond_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_echo_from_pure_echo_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_echo", 9), new Ingredient[] {itemIngredient("spectrum:pure_echo_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_emerald_from_pure_emerald_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_emerald", 9), new Ingredient[] {itemIngredient("spectrum:pure_emerald_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_glowstone_from_pure_glowstone_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_glowstone", 9), new Ingredient[] {itemIngredient("spectrum:pure_glowstone_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_gold_from_pure_gold_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_gold", 9), new Ingredient[] {itemIngredient("spectrum:pure_gold_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_iron_from_pure_iron_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_iron", 9), new Ingredient[] {itemIngredient("spectrum:pure_iron_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_lapis_from_pure_lapis_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_lapis", 9), new Ingredient[] {itemIngredient("spectrum:pure_lapis_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_malachite_from_pure_malachite_block", "compacting", "spectrum:lategame/grow_malachite_in_crystallarieum", null, result("spectrum:pure_malachite", 9), new Ingredient[] {itemIngredient("spectrum:pure_malachite_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_netherite_scrap_from_pure_netherite_scrap_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_netherite_scrap", 9), new Ingredient[] {itemIngredient("spectrum:pure_netherite_scrap_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_prismarine_from_pure_prismarine_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_prismarine", 9), new Ingredient[] {itemIngredient("spectrum:pure_prismarine_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_quartz_from_pure_quartz_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_quartz", 9), new Ingredient[] {itemIngredient("spectrum:pure_quartz_block")});
		shapeless(output, "spectrum:crafting_table/compacting/pure_redstone_from_pure_redstone_block", "compacting", "spectrum:lategame/collect_pure_resource", null, result("spectrum:pure_redstone", 9), new Ingredient[] {itemIngredient("spectrum:pure_redstone_block")});
		shapeless(output, "spectrum:crafting_table/compacting/raw_azurite_from_raw_azurite_block", "compacting", "spectrum:midgame/collect_azurite", null, result("spectrum:raw_azurite", 9), new Ingredient[] {itemIngredient("spectrum:raw_azurite_block")});
		shapeless(output, "spectrum:crafting_table/compacting/raw_bloodstone_from_raw_bloodstone_block", "compacting", "spectrum:grow_bloodstone_in_crystallarieum", null, result("spectrum:raw_bloodstone", 9), new Ingredient[] {itemIngredient("spectrum:raw_bloodstone_block")});
		shapeless(output, "spectrum:crafting_table/compacting/raw_malachite_from_raw_malachite_block", "compacting", "spectrum:lategame/grow_malachite_in_crystallarieum", null, result("spectrum:raw_malachite", 9), new Ingredient[] {itemIngredient("spectrum:raw_malachite_block")});
		shapeless(output, "spectrum:crafting_table/compacting/shimmerstone_gems_from_shimmerstone_block", "compacting", "spectrum:collect_shimmerstone", null, result("spectrum:shimmerstone_gem", 9), new Ingredient[] {itemIngredient("spectrum:shimmerstone_block")});
		shapeless(output, "spectrum:crafting_table/compacting/stardust_from_stardust_block", "compacting", "spectrum:hidden/collect_stardust", null, result("spectrum:stardust", 9), new Ingredient[] {itemIngredient("spectrum:stardust_block")});
		shapeless(output, "spectrum:crafting_table/compacting/stratine_fragments_from_stratine_floatblock", "compacting", "spectrum:midgame/carry_too_many_heavy_gravity_blocks", null, result("spectrum:stratine_fragments", 9), new Ingredient[] {itemIngredient("spectrum:stratine_floatblock")});
		shapeless(output, "spectrum:crafting_table/compacting/topaz_powder_from_topaz_powder_block", "compacting", "spectrum:hidden/collect_shards/topaz", null, result("spectrum:topaz_powder", 9), new Ingredient[] {itemIngredient("spectrum:topaz_powder_block")});
		shapeless(output, "spectrum:crafting_table/compacting/vegetal_from_vegetal_block", "compacting", "spectrum:collect_vegetal", null, result("spectrum:vegetal", 9), new Ingredient[] {itemIngredient("spectrum:vegetal_block")});
		shapeless(output, "spectrum:crafting_table/gem_blocks/amethyst_shards_from_polished_amethyst", "compacting", "spectrum:hidden/collect_shards/amethyst", null, result("minecraft:amethyst_shard", 9), new Ingredient[] {itemIngredient("spectrum:polished_amethyst")});
		shapeless(output, "spectrum:crafting_table/gem_blocks/citrine_shards_from_polished_citrine", "compacting", "spectrum:hidden/collect_shards/citrine", null, result("spectrum:citrine_shard", 9), new Ingredient[] {itemIngredient("spectrum:polished_citrine")});
		shapeless(output, "spectrum:crafting_table/gem_blocks/mixed_gemstone_bricks", "gemstone_bricks", "spectrum:lategame/collect_moonstone", null, result("spectrum:mixed_gemstone_bricks", 5), new Ingredient[] {itemIngredient("spectrum:topaz_block"), itemIngredient("minecraft:amethyst_block"), itemIngredient("spectrum:citrine_block"), itemIngredient("spectrum:onyx_block"), itemIngredient("spectrum:moonstone_block")});
		shapeless(output, "spectrum:crafting_table/gem_blocks/mixed_refined_crystal_bricks", "gemstone_bricks", "spectrum:hidden/collect_all_refined_rgb_resources", null, result("spectrum:mixed_refined_crystal_bricks", 16), new Ingredient[] {itemIngredient("spectrum:pure_azurite_block"), itemIngredient("spectrum:pure_malachite_block"), itemIngredient("spectrum:pure_bloodstone_block")});
		shapeless(output, "spectrum:crafting_table/gem_blocks/moonstone_shards_from_polished_moonstone", "compacting", "spectrum:lategame/collect_moonstone", null, result("spectrum:moonstone_shard", 9), new Ingredient[] {itemIngredient("spectrum:polished_moonstone")});
		shapeless(output, "spectrum:crafting_table/gem_blocks/onyx_shards_from_polished_onyx", "compacting", "spectrum:create_onyx_shard", null, result("spectrum:onyx_shard", 9), new Ingredient[] {itemIngredient("spectrum:polished_onyx")});
		shapeless(output, "spectrum:crafting_table/gem_blocks/topaz_shards_from_polished_topaz", "compacting", "spectrum:hidden/collect_shards/topaz", null, result("spectrum:topaz_shard", 9), new Ingredient[] {itemIngredient("spectrum:polished_topaz")});
		shapeless(output, "spectrum:crafting_table/mushroom_stew", null, "spectrum:lategame/collect_noxwood", null, result("minecraft:mushroom_stew", 1), new Ingredient[] {tagIngredient("spectrum:noxshrooms"), tagIngredient("spectrum:noxshrooms"), itemIngredient("minecraft:bowl")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/black_block_to_black_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/black", null, result("spectrum:black_pigment", 9), new Ingredient[] {itemIngredient("spectrum:black_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/blue_block_to_blue_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/blue", null, result("spectrum:blue_pigment", 9), new Ingredient[] {itemIngredient("spectrum:blue_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/brown_block_to_brown_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/brown", null, result("spectrum:brown_pigment", 9), new Ingredient[] {itemIngredient("spectrum:brown_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/cyan_block_to_cyan_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/cyan", null, result("spectrum:cyan_pigment", 9), new Ingredient[] {itemIngredient("spectrum:cyan_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/gray_block_to_gray_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/gray", null, result("spectrum:gray_pigment", 9), new Ingredient[] {itemIngredient("spectrum:gray_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/green_block_to_green_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/green", null, result("spectrum:green_pigment", 9), new Ingredient[] {itemIngredient("spectrum:green_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/light_blue_block_to_light_blue_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/light_blue", null, result("spectrum:light_blue_pigment", 9), new Ingredient[] {itemIngredient("spectrum:light_blue_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/light_gray_block_to_light_gray_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/light_gray", null, result("spectrum:light_gray_pigment", 9), new Ingredient[] {itemIngredient("spectrum:light_gray_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/lime_block_to_lime_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/lime", null, result("spectrum:lime_pigment", 9), new Ingredient[] {itemIngredient("spectrum:lime_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/magenta_block_to_magenta_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/magenta", null, result("spectrum:magenta_pigment", 9), new Ingredient[] {itemIngredient("spectrum:magenta_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/orange_block_to_orange_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/orange", null, result("spectrum:orange_pigment", 9), new Ingredient[] {itemIngredient("spectrum:orange_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/pink_block_to_pink_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/pink", null, result("spectrum:pink_pigment", 9), new Ingredient[] {itemIngredient("spectrum:pink_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/purple_block_to_purple_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/purple", null, result("spectrum:purple_pigment", 9), new Ingredient[] {itemIngredient("spectrum:purple_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/red_block_to_red_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/red", null, result("spectrum:red_pigment", 9), new Ingredient[] {itemIngredient("spectrum:red_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/white_block_to_white_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/white", null, result("spectrum:white_pigment", 9), new Ingredient[] {itemIngredient("spectrum:white_block")});
		shapeless(output, "spectrum:crafting_table/pigment_blocks/yellow_block_to_yellow_pigment", "pigment_compacting", "spectrum:hidden/collect_pigment/yellow", null, result("spectrum:yellow_pigment", 9), new Ingredient[] {itemIngredient("spectrum:yellow_block")});
	}

	public void generateRecipes(RecipeOutput output) {
		buildRecipes(output);
	}

	private static void shaped(RecipeOutput output, String id, String group, String requiredAdvancement, String integrationPack, ItemStack result, String[] pattern, Map<Character, Ingredient> keys) {
		ShapedGatedCraftingRecipe recipe = new ShapedGatedCraftingRecipe(
				group == null ? "" : group,
				advancement(requiredAdvancement),
				Optional.empty(),
				List.of(),
				CraftingBookCategory.MISC,
				result,
				ShapedRecipePattern.of(keys, pattern)
		);
		recipeOutput(output, integrationPack).accept(ResourceLocation.parse(id), recipe, null);
	}

	private static void shapeless(RecipeOutput output, String id, String group, String requiredAdvancement, String integrationPack, ItemStack result, Ingredient... ingredients) {
		NonNullList<Ingredient> recipeIngredients = NonNullList.create();
		Collections.addAll(recipeIngredients, ingredients);
		ShapelessGatedCraftingRecipe recipe = new ShapelessGatedCraftingRecipe(
				group == null ? "" : group,
				advancement(requiredAdvancement),
				Optional.empty(),
				List.of(),
				CraftingBookCategory.MISC,
				result,
				recipeIngredients
		);
		recipeOutput(output, integrationPack).accept(ResourceLocation.parse(id), recipe, null);
	}

	private static RecipeOutput recipeOutput(RecipeOutput output, String integrationPack) {
		return integrationPack == null ? output : output.withConditions(new SpectrumResourceConditions.IntegrationPackActiveResourceCondition(integrationPack));
	}

	private static Optional<ResourceLocation> advancement(String id) {
		return id == null ? Optional.empty() : Optional.of(ResourceLocation.parse(id));
	}

	private static Ingredient itemIngredient(String id) {
		return Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse(id)));
	}

	private static Ingredient tagIngredient(String id) {
		return Ingredient.of(TagKey.create(Registries.ITEM, ResourceLocation.parse(id)));
	}

	private static ItemStack result(String id, int count) {
		return new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(id)), count);
	}
}