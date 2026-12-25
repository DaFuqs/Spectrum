package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.recipe.anvil_crushing.AnvilCrushingRecipe;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumAnvilCrushingRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumAnvilCrushingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateRootRecipes(output);
		generateBismuthRecipes(output);
		generateColoredLeavesRecipes(output);
		generateCrystallarieumGrowablesRecipes(output);
		generateDyeRecipes(output);
		generateGemstonePowderRecipes(output);
		generateSpectrumPulverisingRecipes(output);
		generateVanillaItemsRecipes(output);
		generateVanillaPulverisingRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		buildRecipes(output);
	}

	private static void generateRootRecipes(RecipeOutput output) {
		crushing(output, "amaranth_grains", "", "spectrum:collect_amaranth_bushel", itemIngredient("spectrum:amaranth_bushel"), "spectrum:amaranth_grains", 2, 2.0F, 0.25F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "bone_meal_from_dragonbone", "", "spectrum:break_cracked_dragonbone", itemIngredient("spectrum:dragonbone_chunk"), "minecraft:bone_meal", 32, 0.3F, 0.1F, "cloud", 1, "block.bone_block.break");
		crushing(output, "frostbite_essence_from_frostbite_crystal", "", "spectrum:hidden/collect_frostbite_crystal", itemIngredient("spectrum:frostbite_crystal"), "spectrum:frostbite_essence", 16, 1.5F, 4.0F, "enchanted_hit", 10, "block.glass.break");
		crushing(output, "frostbite_essence_from_ice", "", null, tagIngredient("c:ices"), "spectrum:frostbite_essence", 1, 1.5F, 0.25F, "enchanted_hit", 10, "block.glass.break");
		crushing(output, "gold_nugget_from_glistering_melon", "", null, itemIngredient("spectrum:glistering_melon"), "minecraft:gold_nugget", 12, 3.0F, 0.0F, "cloud", 1, "block.wood.break");
		crushing(output, "incandescent_essence_from_blazing_crystal", "", "spectrum:hidden/collect_blazing_crystal", itemIngredient("spectrum:blazing_crystal"), "spectrum:incandescent_essence", 16, 1.5F, 4.0F, "enchanted_hit", 10, "block.glass.break");
		crushing(output, "incandescent_essence_from_magma_block", "", null, itemIngredient("minecraft:magma_block"), "spectrum:incandescent_essence", 1, 1.5F, 0.25F, "enchanted_hit", 10, "block.stone.break");
		crushing(output, "nether_wart_from_nether_wart_block", "", null, itemIngredient("minecraft:nether_wart_block"), "minecraft:nether_wart", 9, 1.5F, 0.0F, "crimson_spore", 4, "block.wart_block.break");
		crushing(output, "paltaeria_fragments", "", "spectrum:hidden/collect_paltaeria_gem", itemIngredient("spectrum:paltaeria_gem"), "spectrum:paltaeria_fragments", 8, 1.0F, 0.5F, "enchanted_hit", 10, "block.glass.break");
		crushing(output, "quitoxic_powder", "", "spectrum:collect_quitoxic_reeds", itemIngredient("spectrum:quitoxic_reeds"), "spectrum:quitoxic_powder", 2, 1.5F, 0.4F, "witch", 10, "block.grass.break");
		crushing(output, "star_fragment", "", "spectrum:collect_star_fragment", tagIngredient("spectrum:shooting_stars"), "spectrum:star_fragment", 2, 0.3F, 5.0F, "explosion", 2, "block.stone.break");
		crushing(output, "stratine_fragments", "", "spectrum:hidden/collect_stratine_gem", itemIngredient("spectrum:stratine_gem"), "spectrum:stratine_fragments", 8, 1.0F, 0.5F, "explosion", 1, "block.glass.break");
	}

	private static void generateBismuthRecipes(RecipeOutput output) {
		crushing(output, "bismuth/bismuth_from_buds", "bismuth_crushing", "spectrum:lategame/collect_bismuth", itemIngredient("spectrum:small_bismuth_bud", "spectrum:large_bismuth_bud"), "spectrum:bismuth_flake", 1, 0.75F, 0.25F, "enchanted_hit", 10, "block.chain.break");
		crushing(output, "bismuth/bismuth_from_cluster", "bismuth_crushing", "spectrum:lategame/collect_bismuth", itemIngredient("spectrum:bismuth_cluster"), "spectrum:bismuth_crystal", 4, 0.75F, 1.0F, "enchanted_hit", 10, "block.chain.break");
		crushing(output, "bismuth/bismuth_from_crystal", "bismuth_crushing", "spectrum:lategame/collect_bismuth", itemIngredient("spectrum:bismuth_crystal"), "spectrum:bismuth_flake", 2, 0.75F, 1.0F, "enchanted_hit", 10, "block.chain.break");
	}

	private static void generateColoredLeavesRecipes(RecipeOutput output) {
		crushing(output, "colored_leaves/black", "", "spectrum:hidden/collect_pigment/black", itemIngredient("spectrum:black_leaves"), "spectrum:black_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/blue", "", "spectrum:hidden/collect_pigment/blue", itemIngredient("spectrum:blue_leaves"), "spectrum:blue_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/brown", "", "spectrum:hidden/collect_pigment/brown", itemIngredient("spectrum:brown_leaves"), "spectrum:brown_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/cyan", "", "spectrum:hidden/collect_pigment/cyan", itemIngredient("spectrum:cyan_leaves"), "spectrum:cyan_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/gray", "", "spectrum:hidden/collect_pigment/gray", itemIngredient("spectrum:gray_leaves"), "spectrum:gray_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/green", "", "spectrum:hidden/collect_pigment/green", itemIngredient("spectrum:green_leaves"), "spectrum:green_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/light_blue", "", "spectrum:hidden/collect_pigment/light_blue", itemIngredient("spectrum:light_blue_leaves"), "spectrum:light_blue_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/light_gray", "", "spectrum:hidden/collect_pigment/light_gray", itemIngredient("spectrum:light_gray_leaves"), "spectrum:light_gray_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/lime", "", "spectrum:hidden/collect_pigment/lime", itemIngredient("spectrum:lime_leaves"), "spectrum:lime_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/magenta", "", "spectrum:hidden/collect_pigment/magenta", itemIngredient("spectrum:magenta_leaves"), "spectrum:magenta_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/orange", "", "spectrum:hidden/collect_pigment/orange", itemIngredient("spectrum:orange_leaves"), "spectrum:orange_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/pink", "", "spectrum:hidden/collect_pigment/pink", itemIngredient("spectrum:pink_leaves"), "spectrum:pink_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/purple", "", "spectrum:hidden/collect_pigment/purple", itemIngredient("spectrum:purple_leaves"), "spectrum:purple_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/red", "", "spectrum:hidden/collect_pigment/red", itemIngredient("spectrum:red_leaves"), "spectrum:red_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/white", "", "spectrum:hidden/collect_pigment/white", itemIngredient("spectrum:white_leaves"), "spectrum:white_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
		crushing(output, "colored_leaves/yellow", "", "spectrum:hidden/collect_pigment/yellow", itemIngredient("spectrum:yellow_leaves"), "spectrum:yellow_pigment", 1, 1.0F, 0.01F, "enchanted_hit", 10, "block.moss.break");
	}

	private static void generateCrystallarieumGrowablesRecipes(RecipeOutput output) {
		crushing(output, "crystallarieum_growables/coal_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_coal_bud", "spectrum:large_coal_bud"), "minecraft:coal", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/coal_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:coal_cluster"), "minecraft:coal", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/copper_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_copper_bud", "spectrum:large_copper_bud"), "minecraft:copper_ingot", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/copper_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:copper_cluster"), "minecraft:copper_ingot", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/diamond_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_diamond_bud", "spectrum:large_diamond_bud"), "minecraft:diamond", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/diamond_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:diamond_cluster"), "minecraft:diamond", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/echo_shard_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_echo_bud", "spectrum:large_echo_bud"), "minecraft:echo_shard", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/echo_shard_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:echo_cluster"), "minecraft:echo_shard", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/emerald_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_emerald_bud", "spectrum:large_emerald_bud"), "minecraft:emerald", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/emerald_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:emerald_cluster"), "minecraft:emerald", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/glowstone_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_glowstone_bud", "spectrum:large_glowstone_bud"), "minecraft:glowstone_dust", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/glowstone_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:glowstone_cluster"), "minecraft:glowstone_dust", 12, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/gold_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_gold_bud", "spectrum:large_gold_bud"), "minecraft:gold_ingot", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/gold_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:gold_cluster"), "minecraft:gold_ingot", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/iron_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_iron_bud", "spectrum:large_iron_bud"), "minecraft:iron_ingot", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/iron_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:iron_cluster"), "minecraft:iron_ingot", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/lapis_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_lapis_bud", "spectrum:large_lapis_bud"), "minecraft:lapis_lazuli", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/lapis_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:lapis_cluster"), "minecraft:lapis_lazuli", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/netherite_scrap_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_netherite_scrap_bud", "spectrum:large_netherite_scrap_bud"), "minecraft:netherite_scrap", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/netherite_scrap_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:netherite_scrap_cluster"), "minecraft:netherite_scrap", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/prismarine_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_prismarine_bud", "spectrum:large_prismarine_bud"), "minecraft:prismarine_crystals", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/prismarine_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:prismarine_cluster"), "minecraft:prismarine_crystals", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/quartz_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_quartz_bud", "spectrum:large_quartz_bud"), "minecraft:quartz", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/quartz_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:quartz_cluster"), "minecraft:quartz", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/redstone_from_buds", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:small_redstone_bud", "spectrum:large_redstone_bud"), "minecraft:redstone", 1, 1.0F, 2.0F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "crystallarieum_growables/redstone_from_cluster", "crystallarieum_growable_crushing", "spectrum:unlocks/blocks/crystallarieum", itemIngredient("spectrum:redstone_cluster"), "minecraft:redstone", 6, 1.0F, 3.0F, "explosion", 1, "block.amethyst_cluster.break");
	}

	private static void generateDyeRecipes(RecipeOutput output) {
		crushing(output, "dye/black_dye_from_wither_rose", "", null, itemIngredient("minecraft:wither_rose"), "minecraft:black_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/blue_dye_from_cornflower", "", null, itemIngredient("minecraft:cornflower"), "minecraft:blue_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/brown_dye_from_cocoa_beans", "", null, itemIngredient("minecraft:cocoa_beans"), "minecraft:brown_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/glow_dye_from_humming_bell", "", null, itemIngredient("spectrum:humming_bell"), "minecraft:glow_ink_sac", 4, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/green_dye_from_cactus", "", null, itemIngredient("minecraft:cactus"), "minecraft:green_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/green_dye_from_clover", "", null, itemIngredient("spectrum:clover"), "minecraft:green_dye", 1, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/green_dye_from_four_leaf_clover", "", "spectrum:collect_four_leaf_clover", itemIngredient("spectrum:four_leaf_clover"), "minecraft:green_dye", 4, 1.0F, 0.8F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/light_blue_dye_from_blue_orchid", "", null, itemIngredient("minecraft:blue_orchid"), "minecraft:light_blue_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/light_gray_dye_from_azure_bluet", "", null, itemIngredient("minecraft:azure_bluet"), "minecraft:light_gray_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/light_gray_dye_from_oxeye_daisy", "", null, itemIngredient("minecraft:oxeye_daisy"), "minecraft:light_gray_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/light_gray_dye_from_white_tulip", "", null, itemIngredient("minecraft:white_tulip"), "minecraft:light_gray_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/lime_dye_from_sea_pickle", "", null, itemIngredient("minecraft:sea_pickle"), "minecraft:lime_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/magenta_dye_from_allium", "", null, itemIngredient("minecraft:allium"), "minecraft:magenta_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/magenta_dye_from_lilac", "", null, itemIngredient("minecraft:lilac"), "minecraft:magenta_dye", 4, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/orange_dye_from_apricotti", "", null, itemIngredient("spectrum:apricotti"), "minecraft:orange_dye", 4, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/orange_dye_from_orange_tulip", "", null, itemIngredient("minecraft:orange_tulip"), "minecraft:orange_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/pink_dye_from_peony", "", null, itemIngredient("minecraft:peony"), "minecraft:pink_dye", 4, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/pink_dye_from_pink_tulip", "", null, itemIngredient("minecraft:pink_tulip"), "minecraft:pink_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/pink_dye_from_sweet_pea", "", null, itemIngredient("spectrum:sweet_pea"), "minecraft:pink_dye", 4, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/red_dye_from_beetroot", "", null, itemIngredient("minecraft:beetroot"), "minecraft:red_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/red_dye_from_poppy", "", null, itemIngredient("minecraft:poppy"), "minecraft:red_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/red_dye_from_red_tulip", "", null, itemIngredient("minecraft:red_tulip"), "minecraft:red_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/red_dye_from_rose_bush", "", null, itemIngredient("minecraft:rose_bush"), "minecraft:red_dye", 4, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/white_dye_from_bone_meal", "", null, itemIngredient("minecraft:bone_meal"), "minecraft:white_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/white_dye_from_lily_of_the_valley", "", null, itemIngredient("minecraft:lily_of_the_valley"), "minecraft:white_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/yellow_dye_from_dandelion", "", null, itemIngredient("minecraft:dandelion"), "minecraft:yellow_dye", 2, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "dye/yellow_dye_from_sunflower", "", null, itemIngredient("minecraft:sunflower"), "minecraft:yellow_dye", 4, 2.0F, 0.0F, "cloud", 1, "block.grass.break");
	}

	private static void generateGemstonePowderRecipes(RecipeOutput output) {
		crushing(output, "gemstone_powder/amethyst_powder_from_amethyst_block", "gemstone_crushing", "spectrum:hidden/collect_shards/amethyst", itemIngredient("minecraft:amethyst_block"), "spectrum:amethyst_powder", 1, 0.4F, 0.2F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "gemstone_powder/amethyst_powder_from_amethyst_cluster", "gemstone_crushing", "spectrum:hidden/collect_shards/amethyst", itemIngredient("minecraft:amethyst_cluster"), "spectrum:amethyst_powder", 16, 0.6F, 0.4F, "explosion", 1, "block.amethyst_cluster.break");
		crushing(output, "gemstone_powder/amethyst_powder_from_amethyst_shard", "gemstone_crushing", "spectrum:hidden/collect_shards/amethyst", itemIngredient("minecraft:amethyst_shard"), "spectrum:amethyst_powder", 2, 0.6F, 0.4F, "explosion", 1, "block.small_amethyst_bud.break");
		crushing(output, "gemstone_powder/amethyst_powder_from_large_amethyst_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/amethyst", itemIngredient("minecraft:large_amethyst_bud"), "spectrum:amethyst_powder", 8, 0.6F, 0.4F, "explosion", 1, "block.large_amethyst_bud.break");
		crushing(output, "gemstone_powder/amethyst_powder_from_medium_amethyst_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/amethyst", itemIngredient("minecraft:medium_amethyst_bud"), "spectrum:amethyst_powder", 6, 0.6F, 0.4F, "explosion", 1, "block.medium_amethyst_bud.break");
		crushing(output, "gemstone_powder/amethyst_powder_from_small_amethyst_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/amethyst", itemIngredient("minecraft:small_amethyst_bud"), "spectrum:amethyst_powder", 4, 0.6F, 0.4F, "explosion", 1, "block.small_amethyst_bud.break");
		crushing(output, "gemstone_powder/citrine_powder_from_citrine_block", "gemstone_crushing", "spectrum:hidden/collect_shards/citrine", itemIngredient("spectrum:citrine_block"), "spectrum:citrine_powder", 1, 0.4F, 0.2F, "explosion", 1, "spectrum:block.citrine_cluster.break");
		crushing(output, "gemstone_powder/citrine_powder_from_citrine_cluster", "gemstone_crushing", "spectrum:hidden/collect_shards/citrine", itemIngredient("spectrum:citrine_cluster"), "spectrum:citrine_powder", 16, 0.6F, 0.4F, "explosion", 1, "spectrum:block.citrine_cluster.break");
		crushing(output, "gemstone_powder/citrine_powder_from_citrine_shard", "gemstone_crushing", "spectrum:hidden/collect_shards/citrine", tagIngredient("c:gems/citrine"), "spectrum:citrine_powder", 2, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_citrine_bud.break");
		crushing(output, "gemstone_powder/citrine_powder_from_large_citrine_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/citrine", itemIngredient("spectrum:large_citrine_bud"), "spectrum:citrine_powder", 8, 0.6F, 0.4F, "explosion", 1, "spectrum:block.large_citrine_bud.break");
		crushing(output, "gemstone_powder/citrine_powder_from_medium_citrine_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/citrine", itemIngredient("spectrum:medium_citrine_bud"), "spectrum:citrine_powder", 6, 0.6F, 0.4F, "explosion", 1, "spectrum:block.medium_citrine_bud.break");
		crushing(output, "gemstone_powder/citrine_powder_from_small_citrine_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/citrine", itemIngredient("spectrum:small_citrine_bud"), "spectrum:citrine_powder", 4, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_citrine_bud.break");
		crushing(output, "gemstone_powder/moonstone_powder_from_large_moonstone_bud", "gemstone_crushing", "spectrum:lategame/collect_moonstone", itemIngredient("spectrum:large_moonstone_bud"), "spectrum:moonstone_powder", 8, 0.6F, 0.4F, "explosion", 1, "spectrum:block.large_moonstone_bud.break");
		crushing(output, "gemstone_powder/moonstone_powder_from_medium_moonstone_bud", "gemstone_crushing", "spectrum:lategame/collect_moonstone", itemIngredient("spectrum:medium_moonstone_bud"), "spectrum:moonstone_powder", 6, 0.6F, 0.4F, "explosion", 1, "spectrum:block.medium_moonstone_bud.break");
		crushing(output, "gemstone_powder/moonstone_powder_from_moonstone_block", "gemstone_crushing", "spectrum:lategame/collect_moonstone", itemIngredient("spectrum:moonstone_block"), "spectrum:moonstone_powder", 1, 0.4F, 0.2F, "explosion", 1, "spectrum:block.moonstone_cluster.break");
		crushing(output, "gemstone_powder/moonstone_powder_from_moonstone_cluster", "gemstone_crushing", "spectrum:lategame/collect_moonstone", itemIngredient("spectrum:moonstone_cluster"), "spectrum:moonstone_powder", 16, 0.6F, 0.4F, "explosion", 1, "spectrum:block.moonstone_cluster.break");
		crushing(output, "gemstone_powder/moonstone_powder_from_moonstone_shard", "gemstone_crushing", "spectrum:lategame/collect_moonstone", itemIngredient("spectrum:moonstone_shard"), "spectrum:moonstone_powder", 2, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_moonstone_bud.break");
		crushing(output, "gemstone_powder/moonstone_powder_from_small_moonstone_bud", "gemstone_crushing", "spectrum:lategame/collect_moonstone", itemIngredient("spectrum:small_moonstone_bud"), "spectrum:moonstone_powder", 4, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_moonstone_bud.break");
		crushing(output, "gemstone_powder/onyx_powder_from_large_onyx_bud", "gemstone_crushing", "spectrum:create_onyx_shard", itemIngredient("spectrum:large_onyx_bud"), "spectrum:onyx_powder", 8, 0.6F, 0.4F, "explosion", 1, "spectrum:block.large_onyx_bud.break");
		crushing(output, "gemstone_powder/onyx_powder_from_medium_onyx_bud", "gemstone_crushing", "spectrum:create_onyx_shard", itemIngredient("spectrum:medium_onyx_bud"), "spectrum:onyx_powder", 6, 0.6F, 0.4F, "explosion", 1, "spectrum:block.medium_onyx_bud.break");
		crushing(output, "gemstone_powder/onyx_powder_from_onyx_block", "gemstone_crushing", "spectrum:create_onyx_shard", itemIngredient("spectrum:onyx_block"), "spectrum:onyx_powder", 1, 0.4F, 0.2F, "explosion", 1, "spectrum:block.onyx_cluster.break");
		crushing(output, "gemstone_powder/onyx_powder_from_onyx_cluster", "gemstone_crushing", "spectrum:create_onyx_shard", itemIngredient("spectrum:onyx_cluster"), "spectrum:onyx_powder", 16, 0.6F, 0.4F, "explosion", 1, "spectrum:block.onyx_cluster.break");
		crushing(output, "gemstone_powder/onyx_powder_from_onyx_shard", "gemstone_crushing", "spectrum:create_onyx_shard", itemIngredient("spectrum:onyx_shard"), "spectrum:onyx_powder", 2, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_onyx_bud.break");
		crushing(output, "gemstone_powder/onyx_powder_from_small_onyx_bud", "gemstone_crushing", "spectrum:create_onyx_shard", itemIngredient("spectrum:small_onyx_bud"), "spectrum:onyx_powder", 4, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_onyx_bud.break");
		crushing(output, "gemstone_powder/topaz_powder_from_large_topaz_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/topaz", itemIngredient("spectrum:large_topaz_bud"), "spectrum:topaz_powder", 8, 0.6F, 0.4F, "explosion", 1, "spectrum:block.large_topaz_bud.break");
		crushing(output, "gemstone_powder/topaz_powder_from_medium_topaz_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/topaz", itemIngredient("spectrum:medium_topaz_bud"), "spectrum:topaz_powder", 6, 0.6F, 0.4F, "explosion", 1, "spectrum:block.medium_topaz_bud.break");
		crushing(output, "gemstone_powder/topaz_powder_from_small_topaz_bud", "gemstone_crushing", "spectrum:hidden/collect_shards/topaz", itemIngredient("spectrum:small_topaz_bud"), "spectrum:topaz_powder", 4, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_topaz_bud.break");
		crushing(output, "gemstone_powder/topaz_powder_from_topaz_block", "gemstone_crushing", "spectrum:hidden/collect_shards/topaz", itemIngredient("spectrum:topaz_block"), "spectrum:topaz_powder", 1, 0.4F, 0.2F, "explosion", 1, "spectrum:block.topaz_cluster.break");
		crushing(output, "gemstone_powder/topaz_powder_from_topaz_cluster", "gemstone_crushing", "spectrum:hidden/collect_shards/topaz", itemIngredient("spectrum:topaz_cluster"), "spectrum:topaz_powder", 16, 0.6F, 0.4F, "explosion", 1, "spectrum:block.topaz_cluster.break");
		crushing(output, "gemstone_powder/topaz_powder_from_topaz_shard", "gemstone_crushing", "spectrum:hidden/collect_shards/topaz", tagIngredient("c:gems/topaz"), "spectrum:topaz_powder", 2, 0.6F, 0.4F, "explosion", 1, "spectrum:block.small_topaz_bud.break");
	}

	private static void generateSpectrumPulverisingRecipes(RecipeOutput output) {
		crushing(output, "spectrum_pulverising/cobbled_blackslag_from_blackslag", "cobbled_blackslag", "spectrum:hidden/collect_blackslag", itemIngredient("spectrum:blackslag"), "spectrum:cobbled_blackslag", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/cobbled_blackslag_from_infested_blackslag", "cobbled_blackslag", "spectrum:hidden/collect_blackslag", itemIngredient("spectrum:infested_blackslag"), "spectrum:cobbled_blackslag", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/cracked_basalt_bricks", "block_cracking", null, itemIngredient("spectrum:basalt_bricks"), "spectrum:cracked_basalt_bricks", 1, 1.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/cracked_basalt_tiles", "block_cracking", null, itemIngredient("spectrum:basalt_tiles"), "spectrum:cracked_basalt_tiles", 1, 1.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/cracked_blackslag_bricks", "block_cracking", null, itemIngredient("spectrum:blackslag_bricks"), "spectrum:cracked_blackslag_bricks", 1, 1.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/cracked_blackslag_tiles", "block_cracking", null, itemIngredient("spectrum:blackslag_tiles"), "spectrum:cracked_blackslag_tiles", 1, 1.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/cracked_calcite_bricks", "block_cracking", null, itemIngredient("spectrum:calcite_bricks"), "spectrum:cracked_calcite_bricks", 1, 1.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/cracked_calcite_tiles", "block_cracking", null, itemIngredient("spectrum:calcite_tiles"), "spectrum:cracked_calcite_tiles", 1, 1.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "spectrum_pulverising/quartz_from_rock_crystal", "", null, itemIngredient("spectrum:rock_crystal"), "minecraft:quartz", 7, 0.2F, 0.0F, "cloud", 1, "block.glass.break");
	}

	private static void generateVanillaItemsRecipes(RecipeOutput output) {
		crushing(output, "vanilla_items/blaze_powder_from_blaze_rod", "", null, itemIngredient("minecraft:blaze_rod"), "minecraft:blaze_powder", 4, 2.0F, 0.0F, "lava", 3, "block.stone.break");
		crushing(output, "vanilla_items/bone_meal_from_bone", "", null, itemIngredient("minecraft:bone"), "minecraft:bone_meal", 4, 2.0F, 0.0F, "cloud", 1, "block.bone_block.break");
		crushing(output, "vanilla_items/diamonds_from_diamond_horse_armor", "", null, itemIngredient("minecraft:diamond_horse_armor"), "minecraft:diamond", 3, 0.05F, 0.0F, "cloud", 1, "block.metal.break");
		crushing(output, "vanilla_items/gold_ingots_from_golden_horse_armor", "", null, itemIngredient("minecraft:golden_horse_armor"), "minecraft:gold_ingot", 3, 0.2F, 0.0F, "cloud", 1, "block.metal.break");
		crushing(output, "vanilla_items/gold_nuggets_from_glistering_melon", "", null, itemIngredient("minecraft:glistering_melon_slice"), "minecraft:gold_nugget", 3, 3.0F, 0.0F, "cloud", 1, "block.wood.break");
		crushing(output, "vanilla_items/iron_ingots_from_iron_horse_armor", "", null, itemIngredient("minecraft:iron_horse_armor"), "minecraft:iron_ingot", 3, 0.2F, 0.0F, "cloud", 1, "block.metal.break");
		crushing(output, "vanilla_items/iron_nuggets_from_chain", "", null, itemIngredient("minecraft:chain"), "minecraft:iron_nugget", 6, 0.2F, 0.0F, "cloud", 1, "block.metal.break");
		crushing(output, "vanilla_items/leather_from_leather_horse_armor", "", null, itemIngredient("minecraft:leather_horse_armor"), "minecraft:leather", 3, 0.3F, 0.0F, "cloud", 1, "block.metal.break");
		crushing(output, "vanilla_items/leather_from_saddle", "", null, itemIngredient("minecraft:saddle"), "minecraft:leather", 3, 0.3F, 0.0F, "cloud", 1, "block.metal.break");
		crushing(output, "vanilla_items/sugar_from_sugar_cane", "", null, itemIngredient("minecraft:sugar_cane"), "minecraft:sugar", 2, 4.0F, 0.0F, "cloud", 1, "block.grass.break");
		crushing(output, "vanilla_items/wind_charge_from_breeze_rod", "", null, itemIngredient("minecraft:breeze_rod"), "minecraft:wind_charge", 8, 2.0F, 0.0F, "gust_emitter_small", 3, "entity.wind_charge.wind_burst");
	}

	private static void generateVanillaPulverisingRecipes(RecipeOutput output) {
		crushing(output, "vanilla_pulverising/black_concrete_powder_from_black_concrete", "", null, itemIngredient("minecraft:black_concrete"), "minecraft:black_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/blue_concrete_powder_from_blue_concrete", "", null, itemIngredient("minecraft:blue_concrete"), "minecraft:blue_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/bone_meal_from_bone_block", "", null, itemIngredient("minecraft:bone_block"), "minecraft:bone_meal", 9, 1.5F, 0.0F, "cloud", 1, "block.bone_block.break");
		crushing(output, "vanilla_pulverising/brown_concrete_powder_from_brown_concrete", "", null, itemIngredient("minecraft:brown_concrete"), "minecraft:brown_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/clay_balls_from_clay", "", null, itemIngredient("minecraft:clay"), "minecraft:clay_ball", 4, 2.0F, 0.0F, "cloud", 1, "block.gravel.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_chiseled_deepslate", "", null, itemIngredient("minecraft:chiseled_deepslate"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_cracked_deepslate_bricks", "", null, itemIngredient("minecraft:cracked_deepslate_bricks"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_cracked_deepslate_tiles", "", null, itemIngredient("minecraft:cracked_deepslate_tiles"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate", "", null, itemIngredient("minecraft:deepslate"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_brick_stairs", "", null, itemIngredient("minecraft:deepslate_brick_stairs"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_brick_wall", "", null, itemIngredient("minecraft:deepslate_brick_wall"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_bricks", "", null, itemIngredient("minecraft:deepslate_bricks"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_tile_stairs", "", null, itemIngredient("minecraft:deepslate_tile_stairs"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_tile_wall", "", null, itemIngredient("minecraft:deepslate_tile_wall"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_tiles", "", null, itemIngredient("minecraft:deepslate_tiles"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_infested_deepslate", "", null, itemIngredient("minecraft:infested_deepslate"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_polished_deepslate", "", null, itemIngredient("minecraft:polished_deepslate"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_polished_deepslate_stairs", "", null, itemIngredient("minecraft:polished_deepslate_stairs"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_polished_deepslate_wall", "", null, itemIngredient("minecraft:polished_deepslate_wall"), "minecraft:cobbled_deepslate", 1, 0.8F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cobblestone_from_cracked_stone_bricks", "", null, itemIngredient("minecraft:cracked_stone_bricks"), "minecraft:cobblestone", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cobblestone_from_infested_cracked_stone_bricks", "", null, itemIngredient("minecraft:infested_cracked_stone_bricks"), "minecraft:cobblestone", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cobblestone_from_infested_stone", "", null, itemIngredient("minecraft:infested_stone"), "minecraft:cobblestone", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cobblestone_from_smooth_stone", "", null, itemIngredient("minecraft:smooth_stone"), "minecraft:cobblestone", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cobblestone_from_stone", "", null, itemIngredient("minecraft:stone"), "minecraft:cobblestone", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cobblestone_from_stone_stairs", "", null, itemIngredient("minecraft:stone_stairs"), "minecraft:cobblestone", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_deepslate_bricks_from_deepslate_bricks", "", null, itemIngredient("minecraft:deepslate_bricks"), "minecraft:cracked_deepslate_bricks", 1, 2.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cracked_deepslate_tiles_from_deepslate_tiles", "", null, itemIngredient("minecraft:deepslate_tiles"), "minecraft:cracked_deepslate_tiles", 1, 2.0F, 0.0F, "cloud", 1, "block.deepslate.break");
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_chiseled_nether_bricks", "", null, itemIngredient("minecraft:chiseled_nether_bricks"), "minecraft:cracked_nether_bricks", 1, 0.4F, 0.0F, "cloud", 1, "block.nether_bricks.break");
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_brick_fence", "", null, itemIngredient("minecraft:nether_brick_fence"), "minecraft:cracked_nether_bricks", 1, 0.4F, 0.0F, "cloud", 1, "block.nether_bricks.break");
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_brick_stairs", "", null, itemIngredient("minecraft:nether_brick_stairs"), "minecraft:cracked_nether_bricks", 1, 0.4F, 0.0F, "cloud", 1, "block.nether_bricks.break");
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_brick_wall", "", null, itemIngredient("minecraft:nether_brick_wall"), "minecraft:cracked_nether_bricks", 1, 0.4F, 0.0F, "cloud", 1, "block.nether_bricks.break");
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_bricks", "", null, itemIngredient("minecraft:nether_bricks"), "minecraft:cracked_nether_bricks", 1, 0.4F, 0.0F, "cloud", 1, "block.nether_bricks.break");
		crushing(output, "vanilla_pulverising/cracked_polished_blackstone_bricks_from_polished_blackstone_bricks", "", null, itemIngredient("minecraft:polished_blackstone_bricks"), "minecraft:cracked_polished_blackstone_bricks", 1, 0.9F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_chiseled_stone_bricks", "", null, itemIngredient("minecraft:chiseled_stone_bricks"), "minecraft:cracked_stone_bricks", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_infested_chiseled_stone_bricks", "", null, itemIngredient("minecraft:infested_chiseled_stone_bricks"), "minecraft:cracked_stone_bricks", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_infested_mossy_stone_bricks", "", null, itemIngredient("minecraft:infested_mossy_stone_bricks"), "minecraft:cracked_stone_bricks", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_infested_stone_bricks", "", null, itemIngredient("minecraft:infested_stone_bricks"), "minecraft:cracked_stone_bricks", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_stone_brick_stairs", "", null, itemIngredient("minecraft:stone_brick_stairs"), "minecraft:cracked_stone_bricks", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_stone_brick_wall", "", null, itemIngredient("minecraft:stone_brick_wall"), "minecraft:cracked_stone_bricks", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_stone_bricks", "", null, itemIngredient("minecraft:stone_bricks"), "minecraft:cracked_stone_bricks", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/cyan_concrete_powder_from_cyan_concrete", "", null, itemIngredient("minecraft:cyan_concrete"), "minecraft:cyan_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/glowstone_dust_from_glowstone", "", null, itemIngredient("minecraft:glowstone"), "minecraft:glowstone_dust", 4, 2.0F, 0.0F, "cloud", 1, "block.glass.break");
		crushing(output, "vanilla_pulverising/gold_nugget_from_gilded_blackstone", "", null, itemIngredient("minecraft:gilded_blackstone"), "minecraft:gold_nugget", 4, 0.9F, 0.0F, "cloud", 1, "block.gilded_blackstone.break");
		crushing(output, "vanilla_pulverising/gravel_from_cobblestone", "", null, itemIngredient("minecraft:cobblestone"), "minecraft:gravel", 1, 2.0F, 0.05F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/gravel_from_cobblestone_stairs", "", null, itemIngredient("minecraft:cobblestone_stairs"), "minecraft:gravel", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/gravel_from_cobblestone_wall", "", null, itemIngredient("minecraft:cobblestone_wall"), "minecraft:gravel", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/gravel_from_infested_cobblestone", "", null, itemIngredient("minecraft:infested_cobblestone"), "minecraft:gravel", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/gravel_from_mossy_cobblestone", "", null, itemIngredient("minecraft:mossy_cobblestone"), "minecraft:gravel", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/gravel_from_mossy_cobblestone_wall", "", null, itemIngredient("minecraft:mossy_cobblestone_wall"), "minecraft:gravel", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/gray_concrete_powder_from_gray_concrete", "", null, itemIngredient("minecraft:gray_concrete"), "minecraft:gray_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/green_concrete_powder_from_green_concrete", "", null, itemIngredient("minecraft:green_concrete"), "minecraft:green_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/honeycomb_from_honeycomb_block", "", null, itemIngredient("minecraft:honeycomb_block"), "minecraft:honeycomb", 4, 2.0F, 0.0F, "cloud", 1, "block.coral_block.break");
		crushing(output, "vanilla_pulverising/light_blue_concrete_powder_from_light_blue_concrete", "", null, itemIngredient("minecraft:light_blue_concrete"), "minecraft:light_blue_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/light_gray_concrete_powder_from_light_gray_concrete", "", null, itemIngredient("minecraft:light_gray_concrete"), "minecraft:light_gray_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/lime_concrete_powder_from_lime_concrete", "", null, itemIngredient("minecraft:lime_concrete"), "minecraft:lime_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/magenta_concrete_powder_from_magenta_concrete", "", null, itemIngredient("minecraft:magenta_concrete"), "minecraft:magenta_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/melon_seeds_from_melon", "", null, itemIngredient("minecraft:melon"), "minecraft:melon_seeds", 8, 3.0F, 0.0F, "cloud", 1, "block.wood.break");
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_infested_mossy_stone_bricks", "", null, itemIngredient("minecraft:infested_mossy_stone_bricks"), "minecraft:mossy_cobblestone", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_mossy_cobblestone_stairs", "", null, itemIngredient("minecraft:mossy_cobblestone_stairs"), "minecraft:mossy_cobblestone", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_mossy_cobblestone_wall", "", null, itemIngredient("minecraft:mossy_cobblestone_wall"), "minecraft:mossy_cobblestone", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_mossy_stone_bricks", "", null, itemIngredient("minecraft:mossy_stone_bricks"), "minecraft:mossy_cobblestone", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/mossy_cobblestone_stairs_from_mossy_stone_brick_stairs", "", null, itemIngredient("minecraft:mossy_stone_brick_stairs"), "minecraft:mossy_cobblestone_stairs", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/mossy_cobblestone_wall_from_mossy_stone_brick_wall", "", null, itemIngredient("minecraft:mossy_stone_brick_wall"), "minecraft:mossy_cobblestone_wall", 1, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/nether_brick_from_cracked_nether_bricks", "", null, itemIngredient("minecraft:cracked_nether_bricks"), "minecraft:nether_brick", 4, 0.4F, 0.0F, "cloud", 1, "block.nether_bricks.break");
		crushing(output, "vanilla_pulverising/orange_concrete_powder_from_orange_concrete", "", null, itemIngredient("minecraft:orange_concrete"), "minecraft:orange_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/pink_concrete_powder_from_pink_concrete", "", null, itemIngredient("minecraft:pink_concrete"), "minecraft:pink_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_crystals_from_sea_lantern", "", null, itemIngredient("minecraft:sea_lantern"), "minecraft:prismarine_crystals", 3, 1.0F, 0.0F, "cloud", 1, "block.glass.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_dark_prismarine", "", null, itemIngredient("minecraft:dark_prismarine"), "minecraft:prismarine_shard", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_dark_prismarine_slab", "", null, itemIngredient("minecraft:dark_prismarine_slab"), "minecraft:prismarine_shard", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_dark_prismarine_stairs", "", null, itemIngredient("minecraft:dark_prismarine_stairs"), "minecraft:prismarine_shard", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine", "", null, itemIngredient("minecraft:prismarine"), "minecraft:prismarine_shard", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_brick_slab", "", null, itemIngredient("minecraft:prismarine_brick_slab"), "minecraft:prismarine_shard", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_brick_stairs", "", null, itemIngredient("minecraft:prismarine_brick_stairs"), "minecraft:prismarine_shard", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_bricks", "", null, itemIngredient("minecraft:prismarine_bricks"), "minecraft:prismarine_shard", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_slab", "", null, itemIngredient("minecraft:prismarine_slab"), "minecraft:prismarine_shard", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_stairs", "", null, itemIngredient("minecraft:prismarine_stairs"), "minecraft:prismarine_shard", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_wall", "", null, itemIngredient("minecraft:prismarine_wall"), "minecraft:prismarine_shard", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/pumpkin_seeds_from_pumpkin", "", null, itemIngredient("minecraft:pumpkin"), "minecraft:pumpkin_seeds", 8, 3.0F, 0.0F, "cloud", 1, "block.wood.break");
		crushing(output, "vanilla_pulverising/purple_concrete_powder_from_purple_concrete", "", null, itemIngredient("minecraft:purple_concrete"), "minecraft:purple_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_chiseled_quartz_block", "", null, itemIngredient("minecraft:chiseled_quartz_block"), "minecraft:quartz", 2, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_quartz_block", "", null, itemIngredient("minecraft:quartz_block"), "minecraft:quartz", 2, 2.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_quartz_bricks", "", null, itemIngredient("minecraft:quartz_bricks"), "minecraft:quartz", 2, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_quartz_pillar", "", null, itemIngredient("minecraft:quartz_pillar"), "minecraft:quartz", 2, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_quartz_slab", "", null, itemIngredient("minecraft:quartz_slab"), "minecraft:quartz", 1, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_quartz_stairs", "", null, itemIngredient("minecraft:quartz_stairs"), "minecraft:quartz", 2, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_smooth_quartz", "", null, itemIngredient("minecraft:smooth_quartz"), "minecraft:quartz", 2, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_smooth_quartz_slab", "", null, itemIngredient("minecraft:smooth_quartz_slab"), "minecraft:quartz", 1, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/quartz_from_smooth_quartz_stairs", "", null, itemIngredient("minecraft:smooth_quartz_stairs"), "minecraft:quartz", 2, 0.8F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_concrete_powder_from_red_concrete", "", null, itemIngredient("minecraft:red_concrete"), "minecraft:red_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_chiseled_red_sandstone", "", null, itemIngredient("minecraft:chiseled_red_sandstone"), "minecraft:red_sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_netherrack", "", null, itemIngredient("minecraft:netherrack"), "minecraft:red_sand", 1, 4.0F, 0.0F, "cloud", 1, "block.netherrack.break");
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone", "", null, itemIngredient("minecraft:red_sandstone"), "minecraft:red_sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone_slab", "", null, itemIngredient("minecraft:red_sandstone_slab"), "minecraft:red_sand", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone_stairs", "", null, itemIngredient("minecraft:red_sandstone_stairs"), "minecraft:red_sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone_wall", "", null, itemIngredient("minecraft:red_sandstone_wall"), "minecraft:red_sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_smooth_red_sandstone", "", null, itemIngredient("minecraft:smooth_red_sandstone"), "minecraft:red_sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_smooth_red_sandstone_slab", "", null, itemIngredient("minecraft:smooth_red_sandstone_slab"), "minecraft:red_sand", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/red_sand_from_smooth_red_sandstone_stairs", "", null, itemIngredient("minecraft:smooth_red_sandstone_stairs"), "minecraft:red_sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_chiseled_sandstone", "", null, itemIngredient("minecraft:chiseled_sandstone"), "minecraft:sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_cut_sandstone", "", null, itemIngredient("minecraft:cut_sandstone"), "minecraft:sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_cut_sandstone_slab", "", null, itemIngredient("minecraft:cut_sandstone_slab"), "minecraft:sand", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_end_stone", "", null, itemIngredient("minecraft:end_stone"), "minecraft:sand", 1, 1.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_end_stone_brick_stairs", "", null, itemIngredient("minecraft:end_stone_brick_stairs"), "minecraft:sand", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_end_stone_brick_wall", "", null, itemIngredient("minecraft:end_stone_brick_wall"), "minecraft:sand", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_end_stone_bricks", "", null, itemIngredient("minecraft:end_stone_bricks"), "minecraft:sand", 1, 0.5F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_gravel", "", null, itemIngredient("minecraft:gravel"), "minecraft:sand", 1, 2.0F, 0.0F, "cloud", 1, "block.gravel.break");
		crushing(output, "vanilla_pulverising/sand_from_sandstone", "", null, itemIngredient("minecraft:sandstone"), "minecraft:sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_sandstone_slab", "", null, itemIngredient("minecraft:sandstone_slab"), "minecraft:sand", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_sandstone_stairs", "", null, itemIngredient("minecraft:sandstone_stairs"), "minecraft:sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_sandstone_wall", "", null, itemIngredient("minecraft:sandstone_wall"), "minecraft:sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_smooth_sandstone", "", null, itemIngredient("minecraft:smooth_sandstone"), "minecraft:sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_smooth_sandstone_slab", "", null, itemIngredient("minecraft:smooth_sandstone_slab"), "minecraft:sand", 2, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/sand_from_smooth_sandstone_stairs", "", null, itemIngredient("minecraft:smooth_sandstone_stairs"), "minecraft:sand", 4, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/slime_ball_from_slime_block", "", null, itemIngredient("minecraft:slime_block"), "minecraft:slime_ball", 9, 4.0F, 0.0F, "cloud", 1, "block.slime_block.break");
		crushing(output, "vanilla_pulverising/snow_balls_from_snow_block", "", null, itemIngredient("minecraft:snow_block"), "minecraft:snowball", 4, 4.0F, 0.0F, "cloud", 1, "block.snow.break");
		crushing(output, "vanilla_pulverising/white_concrete_powder_from_white_concrete", "", null, itemIngredient("minecraft:white_concrete"), "minecraft:white_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
		crushing(output, "vanilla_pulverising/yellow_concrete_powder_from_yellow_concrete", "", null, itemIngredient("minecraft:yellow_concrete"), "minecraft:yellow_concrete_powder", 1, 1.0F, 0.0F, "cloud", 1, "block.stone.break");
	}

	private static void crushing(RecipeOutput output, String id, String group, String requiredAdvancement, Ingredient ingredient, String resultId, int resultCount, float crushedItemsPerPointOfDamage, float experience, String particleEffectIdentifier, int particleCount, String soundEventIdentifier) {
		AnvilCrushingRecipe recipe = new AnvilCrushingRecipe(
				group,
				advancement(requiredAdvancement),
				Optional.empty(),
				List.of(),
				ingredient,
				new ItemStack(item(resultId), resultCount),
				crushedItemsPerPointOfDamage,
				experience,
				Optional.ofNullable(particleEffectIdentifier).map(ResourceLocation::parse),
				particleCount,
				ResourceLocation.parse(soundEventIdentifier)
		);
		output.accept(ResourceLocation.fromNamespaceAndPath("spectrum", "anvil_crushing/" + id), recipe, null);
	}

	private static Optional<ResourceLocation> advancement(String id) {
		return id == null ? Optional.empty() : Optional.of(ResourceLocation.parse(id));
	}

	private static Ingredient itemIngredient(String... ids) {
		return Ingredient.of(Arrays.stream(ids).map(SpectrumAnvilCrushingRecipeProvider::item).toArray(Item[]::new));
	}

	private static Ingredient tagIngredient(String id) {
		return Ingredient.of(TagKey.create(Registries.ITEM, ResourceLocation.parse(id)));
	}

	private static Item item(String id) {
		return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
	}
}
