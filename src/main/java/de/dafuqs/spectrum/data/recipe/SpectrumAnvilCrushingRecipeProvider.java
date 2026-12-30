package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.recipe.anvil_crushing.AnvilCrushingRecipe;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import de.dafuqs.spectrum.registries.SpectrumItemTags;
import de.dafuqs.spectrum.registries.SpectrumSoundEvents;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.core.particles.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.sounds.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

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
		crushing(output, "amaranth_grains", "", SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL, itemIngredient(SpectrumBlocks.AMARANTH_BUSHEL.get()), SpectrumItems.AMARANTH_GRAINS.get(), 2, 2.0F, 0.25F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "bone_meal_from_dragonbone", "", SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE, itemIngredient(SpectrumItems.DRAGONBONE_CHUNK.get()), Items.BONE_MEAL, 32, 0.3F, 0.1F, ParticleTypes.CLOUD, 1, SoundEvents.BONE_BLOCK_BREAK);
		crushing(output, "frostbite_essence_from_frostbite_crystal", "", SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_CRYSTAL, itemIngredient(SpectrumBlocks.FROSTBITE_CRYSTAL.get()), SpectrumItems.FROSTBITE_ESSENCE.get(), 16, 1.5F, 4.0F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.GLASS_BREAK);
		crushing(output, "frostbite_essence_from_ice", "", null, tagIngredient(SpectrumItemTags.ICES), SpectrumItems.FROSTBITE_ESSENCE.get(), 1, 1.5F, 0.25F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.GLASS_BREAK);
		crushing(output, "gold_nugget_from_glistering_melon", "", null, itemIngredient(SpectrumBlocks.GLISTERING_MELON.get()), Items.GOLD_NUGGET, 12, 3.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.WOOD_BREAK);
		crushing(output, "incandescent_essence_from_blazing_crystal", "", SpectrumAdvancements.HIDDEN_COLLECT_BLAZING_CRYSTAL, itemIngredient(SpectrumBlocks.BLAZING_CRYSTAL.get()), SpectrumItems.INCANDESCENT_ESSENCE.get(), 16, 1.5F, 4.0F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.GLASS_BREAK);
		crushing(output, "incandescent_essence_from_magma_block", "", null, itemIngredient(Items.MAGMA_BLOCK), SpectrumItems.INCANDESCENT_ESSENCE.get(), 1, 1.5F, 0.25F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.STONE_BREAK);
		crushing(output, "nether_wart_from_nether_wart_block", "", null, itemIngredient(Items.NETHER_WART_BLOCK), Items.NETHER_WART, 9, 1.5F, 0.0F, ParticleTypes.CRIMSON_SPORE, 4, SoundEvents.WART_BLOCK_BREAK);
		crushing(output, "paltaeria_fragments", "", SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM, itemIngredient(SpectrumItems.PALTAERIA_GEM.get()), SpectrumItems.PALTAERIA_FRAGMENTS.get(), 8, 1.0F, 0.5F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.GLASS_BREAK);
		crushing(output, "quitoxic_powder", "", SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS, itemIngredient(SpectrumBlocks.QUITOXIC_REEDS.get()), SpectrumItems.QUITOXIC_POWDER.get(), 2, 1.5F, 0.4F, ParticleTypes.WITCH, 10, SoundEvents.GRASS_BREAK);
		crushing(output, "star_fragment", "", SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT, tagIngredient(SpectrumItemTags.SHOOTING_STARS), SpectrumItems.STAR_FRAGMENT.get(), 2, 0.3F, 5.0F, ParticleTypes.EXPLOSION, 2, SoundEvents.STONE_BREAK);
		crushing(output, "stratine_fragments", "", SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM, itemIngredient(SpectrumItems.STRATINE_GEM.get()), SpectrumItems.STRATINE_FRAGMENTS.get(), 8, 1.0F, 0.5F, ParticleTypes.EXPLOSION, 1, SoundEvents.GLASS_BREAK);
	}

	private static void generateBismuthRecipes(RecipeOutput output) {
		crushing(output, "bismuth/bismuth_from_buds", "bismuth_crushing", SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH, itemIngredient(SpectrumBlocks.SMALL_BISMUTH_BUD.get(), SpectrumBlocks.LARGE_BISMUTH_BUD.get()), SpectrumItems.BISMUTH_FLAKE.get(), 1, 0.75F, 0.25F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.CHAIN_BREAK);
		crushing(output, "bismuth/bismuth_from_cluster", "bismuth_crushing", SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH, itemIngredient(SpectrumBlocks.BISMUTH_CLUSTER.get()), SpectrumItems.BISMUTH_CRYSTAL.get(), 4, 0.75F, 1.0F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.CHAIN_BREAK);
		crushing(output, "bismuth/bismuth_from_crystal", "bismuth_crushing", SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH, itemIngredient(SpectrumItems.BISMUTH_CRYSTAL.get()), SpectrumItems.BISMUTH_FLAKE.get(), 2, 0.75F, 1.0F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.CHAIN_BREAK);
	}

	private static void generateColoredLeavesRecipes(RecipeOutput output) {
		crushing(output, "colored_leaves/black", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLACK, itemIngredient(SpectrumBlocks.BLACK_LEAVES.get()), SpectrumItems.BLACK_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/blue", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLUE, itemIngredient(SpectrumBlocks.BLUE_LEAVES.get()), SpectrumItems.BLUE_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/brown", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN, itemIngredient(SpectrumBlocks.BROWN_LEAVES.get()), SpectrumItems.BROWN_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/cyan", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_CYAN, itemIngredient(SpectrumBlocks.CYAN_LEAVES.get()), SpectrumItems.CYAN_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/gray", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY, itemIngredient(SpectrumBlocks.GRAY_LEAVES.get()), SpectrumItems.GRAY_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/green", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GREEN, itemIngredient(SpectrumBlocks.GREEN_LEAVES.get()), SpectrumItems.GREEN_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/light_blue", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE, itemIngredient(SpectrumBlocks.LIGHT_BLUE_LEAVES.get()), SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/light_gray", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY, itemIngredient(SpectrumBlocks.LIGHT_GRAY_LEAVES.get()), SpectrumItems.LIGHT_GRAY_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/lime", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIME, itemIngredient(SpectrumBlocks.LIME_LEAVES.get()), SpectrumItems.LIME_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/magenta", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_MAGENTA, itemIngredient(SpectrumBlocks.MAGENTA_LEAVES.get()), SpectrumItems.MAGENTA_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/orange", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE, itemIngredient(SpectrumBlocks.ORANGE_LEAVES.get()), SpectrumItems.ORANGE_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/pink", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PINK, itemIngredient(SpectrumBlocks.PINK_LEAVES.get()), SpectrumItems.PINK_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/purple", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PURPLE, itemIngredient(SpectrumBlocks.PURPLE_LEAVES.get()), SpectrumItems.PURPLE_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/red", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_RED, itemIngredient(SpectrumBlocks.RED_LEAVES.get()), SpectrumItems.RED_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/white", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE, itemIngredient(SpectrumBlocks.WHITE_LEAVES.get()), SpectrumItems.WHITE_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
		crushing(output, "colored_leaves/yellow", "", SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_YELLOW, itemIngredient(SpectrumBlocks.YELLOW_LEAVES.get()), SpectrumItems.YELLOW_PIGMENT.get(), 1, 1.0F, 0.01F, ParticleTypes.ENCHANTED_HIT, 10, SoundEvents.MOSS_BREAK);
	}

	private static void generateCrystallarieumGrowablesRecipes(RecipeOutput output) {
		crushing(output, "crystallarieum_growables/coal_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_COAL_BUD.get(), SpectrumBlocks.LARGE_COAL_BUD.get()), Items.COAL, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/coal_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.COAL_CLUSTER.get()), Items.COAL, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/copper_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_COPPER_BUD.get(), SpectrumBlocks.LARGE_COPPER_BUD.get()), Items.COPPER_INGOT, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/copper_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.COPPER_CLUSTER.get()), Items.COPPER_INGOT, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/diamond_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_DIAMOND_BUD.get(), SpectrumBlocks.LARGE_DIAMOND_BUD.get()), Items.DIAMOND, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/diamond_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.DIAMOND_CLUSTER.get()), Items.DIAMOND, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/echo_shard_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_ECHO_BUD.get(), SpectrumBlocks.LARGE_ECHO_BUD.get()), Items.ECHO_SHARD, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/echo_shard_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.ECHO_CLUSTER.get()), Items.ECHO_SHARD, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/emerald_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_EMERALD_BUD.get(), SpectrumBlocks.LARGE_EMERALD_BUD.get()), Items.EMERALD, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/emerald_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.EMERALD_CLUSTER.get()), Items.EMERALD, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/glowstone_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_GLOWSTONE_BUD.get(), SpectrumBlocks.LARGE_GLOWSTONE_BUD.get()), Items.GLOWSTONE_DUST, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/glowstone_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.GLOWSTONE_CLUSTER.get()), Items.GLOWSTONE_DUST, 12, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/gold_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_GOLD_BUD.get(), SpectrumBlocks.LARGE_GOLD_BUD.get()), Items.GOLD_INGOT, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/gold_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.GOLD_CLUSTER.get()), Items.GOLD_INGOT, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/iron_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_IRON_BUD.get(), SpectrumBlocks.LARGE_IRON_BUD.get()), Items.IRON_INGOT, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/iron_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.IRON_CLUSTER.get()), Items.IRON_INGOT, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/lapis_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_LAPIS_BUD.get(), SpectrumBlocks.LARGE_LAPIS_BUD.get()), Items.LAPIS_LAZULI, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/lapis_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.LAPIS_CLUSTER.get()), Items.LAPIS_LAZULI, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/netherite_scrap_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_NETHERITE_SCRAP_BUD.get(), SpectrumBlocks.LARGE_NETHERITE_SCRAP_BUD.get()), Items.NETHERITE_SCRAP, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/netherite_scrap_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.NETHERITE_SCRAP_CLUSTER.get()), Items.NETHERITE_SCRAP, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/prismarine_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_PRISMARINE_BUD.get(), SpectrumBlocks.LARGE_PRISMARINE_BUD.get()), Items.PRISMARINE_CRYSTALS, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/prismarine_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.PRISMARINE_CLUSTER.get()), Items.PRISMARINE_CRYSTALS, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/quartz_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_QUARTZ_BUD.get(), SpectrumBlocks.LARGE_QUARTZ_BUD.get()), Items.QUARTZ, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/quartz_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.QUARTZ_CLUSTER.get()), Items.QUARTZ, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/redstone_from_buds", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.SMALL_REDSTONE_BUD.get(), SpectrumBlocks.LARGE_REDSTONE_BUD.get()), Items.REDSTONE, 1, 1.0F, 2.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "crystallarieum_growables/redstone_from_cluster", "crystallarieum_growable_crushing", SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM, itemIngredient(SpectrumBlocks.REDSTONE_CLUSTER.get()), Items.REDSTONE, 6, 1.0F, 3.0F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
	}

	private static void generateDyeRecipes(RecipeOutput output) {
		crushing(output, "dye/black_dye_from_wither_rose", "", null, itemIngredient(Items.WITHER_ROSE), Items.BLACK_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/blue_dye_from_cornflower", "", null, itemIngredient(Items.CORNFLOWER), Items.BLUE_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/brown_dye_from_cocoa_beans", "", null, itemIngredient(Items.COCOA_BEANS), Items.BROWN_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/glow_dye_from_humming_bell", "", null, itemIngredient(SpectrumBlocks.HUMMING_BELL.get()), Items.GLOW_INK_SAC, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/green_dye_from_cactus", "", null, itemIngredient(Items.CACTUS), Items.GREEN_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/green_dye_from_clover", "", null, itemIngredient(SpectrumBlocks.CLOVER.get()), Items.GREEN_DYE, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/green_dye_from_four_leaf_clover", "", SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER, itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), Items.GREEN_DYE, 4, 1.0F, 0.8F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/light_blue_dye_from_blue_orchid", "", null, itemIngredient(Items.BLUE_ORCHID), Items.LIGHT_BLUE_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/light_gray_dye_from_azure_bluet", "", null, itemIngredient(Items.AZURE_BLUET), Items.LIGHT_GRAY_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/light_gray_dye_from_oxeye_daisy", "", null, itemIngredient(Items.OXEYE_DAISY), Items.LIGHT_GRAY_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/light_gray_dye_from_white_tulip", "", null, itemIngredient(Items.WHITE_TULIP), Items.LIGHT_GRAY_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/lime_dye_from_sea_pickle", "", null, itemIngredient(Items.SEA_PICKLE), Items.LIME_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/magenta_dye_from_allium", "", null, itemIngredient(Items.ALLIUM), Items.MAGENTA_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/magenta_dye_from_lilac", "", null, itemIngredient(Items.LILAC), Items.MAGENTA_DYE, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/orange_dye_from_apricotti", "", null, itemIngredient(SpectrumBlocks.APRICOTTI.get()), Items.ORANGE_DYE, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/orange_dye_from_orange_tulip", "", null, itemIngredient(Items.ORANGE_TULIP), Items.ORANGE_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/pink_dye_from_peony", "", null, itemIngredient(Items.PEONY), Items.PINK_DYE, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/pink_dye_from_pink_tulip", "", null, itemIngredient(Items.PINK_TULIP), Items.PINK_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/pink_dye_from_sweet_pea", "", null, itemIngredient(SpectrumBlocks.SWEET_PEA.get()), Items.PINK_DYE, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/red_dye_from_beetroot", "", null, itemIngredient(Items.BEETROOT), Items.RED_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/red_dye_from_poppy", "", null, itemIngredient(Items.POPPY), Items.RED_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/red_dye_from_red_tulip", "", null, itemIngredient(Items.RED_TULIP), Items.RED_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/red_dye_from_rose_bush", "", null, itemIngredient(Items.ROSE_BUSH), Items.RED_DYE, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/white_dye_from_bone_meal", "", null, itemIngredient(Items.BONE_MEAL), Items.WHITE_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/white_dye_from_lily_of_the_valley", "", null, itemIngredient(Items.LILY_OF_THE_VALLEY), Items.WHITE_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/yellow_dye_from_dandelion", "", null, itemIngredient(Items.DANDELION), Items.YELLOW_DYE, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "dye/yellow_dye_from_sunflower", "", null, itemIngredient(Items.SUNFLOWER), Items.YELLOW_DYE, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
	}

	private static void generateGemstonePowderRecipes(RecipeOutput output) {
		crushing(output, "gemstone_powder/amethyst_powder_from_amethyst_block", "gemstone_crushing", SpectrumAdvancements.COLLECT_AMETHYST, itemIngredient(Items.AMETHYST_BLOCK), SpectrumItems.AMETHYST_POWDER.get(), 1, 0.4F, 0.2F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/amethyst_powder_from_amethyst_cluster", "gemstone_crushing", SpectrumAdvancements.COLLECT_AMETHYST, itemIngredient(Items.AMETHYST_CLUSTER), SpectrumItems.AMETHYST_POWDER.get(), 16, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SoundEvents.AMETHYST_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/amethyst_powder_from_amethyst_shard", "gemstone_crushing", SpectrumAdvancements.COLLECT_AMETHYST, itemIngredient(Items.AMETHYST_SHARD), SpectrumItems.AMETHYST_POWDER.get(), 2, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SoundEvents.SMALL_AMETHYST_BUD_BREAK);
		crushing(output, "gemstone_powder/amethyst_powder_from_large_amethyst_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_AMETHYST, itemIngredient(Items.LARGE_AMETHYST_BUD), SpectrumItems.AMETHYST_POWDER.get(), 8, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SoundEvents.LARGE_AMETHYST_BUD_BREAK);
		crushing(output, "gemstone_powder/amethyst_powder_from_medium_amethyst_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_AMETHYST, itemIngredient(Items.MEDIUM_AMETHYST_BUD), SpectrumItems.AMETHYST_POWDER.get(), 6, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SoundEvents.MEDIUM_AMETHYST_BUD_BREAK);
		crushing(output, "gemstone_powder/amethyst_powder_from_small_amethyst_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_AMETHYST, itemIngredient(Items.SMALL_AMETHYST_BUD), SpectrumItems.AMETHYST_POWDER.get(), 4, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SoundEvents.SMALL_AMETHYST_BUD_BREAK);
		crushing(output, "gemstone_powder/citrine_powder_from_citrine_block", "gemstone_crushing", SpectrumAdvancements.COLLECT_CITRINE, itemIngredient(SpectrumBlocks.CITRINE_BLOCK.get()), SpectrumItems.CITRINE_POWDER.get(), 1, 0.4F, 0.2F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_CITRINE_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/citrine_powder_from_citrine_cluster", "gemstone_crushing", SpectrumAdvancements.COLLECT_CITRINE, itemIngredient(SpectrumBlocks.CITRINE_CLUSTER.get()), SpectrumItems.CITRINE_POWDER.get(), 16, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_CITRINE_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/citrine_powder_from_citrine_shard", "gemstone_crushing", SpectrumAdvancements.COLLECT_CITRINE, tagIngredient(SpectrumItemTags.GEMS_CITRINE), SpectrumItems.CITRINE_POWDER.get(), 2, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_CITRINE_BUD_BREAK);
		crushing(output, "gemstone_powder/citrine_powder_from_large_citrine_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_CITRINE, itemIngredient(SpectrumBlocks.LARGE_CITRINE_BUD.get()), SpectrumItems.CITRINE_POWDER.get(), 8, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_LARGE_CITRINE_BUD_BREAK);
		crushing(output, "gemstone_powder/citrine_powder_from_medium_citrine_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_CITRINE, itemIngredient(SpectrumBlocks.MEDIUM_CITRINE_BUD.get()), SpectrumItems.CITRINE_POWDER.get(), 6, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_MEDIUM_CITRINE_BUD_BREAK);
		crushing(output, "gemstone_powder/citrine_powder_from_small_citrine_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_CITRINE, itemIngredient(SpectrumBlocks.SMALL_CITRINE_BUD.get()), SpectrumItems.CITRINE_POWDER.get(), 4, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_CITRINE_BUD_BREAK);
		crushing(output, "gemstone_powder/moonstone_powder_from_large_moonstone_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_MOONSTONE, itemIngredient(SpectrumBlocks.LARGE_MOONSTONE_BUD.get()), SpectrumItems.MOONSTONE_POWDER.get(), 8, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_LARGE_MOONSTONE_BUD_BREAK);
		crushing(output, "gemstone_powder/moonstone_powder_from_medium_moonstone_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_MOONSTONE, itemIngredient(SpectrumBlocks.MEDIUM_MOONSTONE_BUD.get()), SpectrumItems.MOONSTONE_POWDER.get(), 6, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_MEDIUM_MOONSTONE_BUD_BREAK);
		crushing(output, "gemstone_powder/moonstone_powder_from_moonstone_block", "gemstone_crushing", SpectrumAdvancements.COLLECT_MOONSTONE, itemIngredient(SpectrumBlocks.MOONSTONE_BLOCK.get()), SpectrumItems.MOONSTONE_POWDER.get(), 1, 0.4F, 0.2F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_MOONSTONE_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/moonstone_powder_from_moonstone_cluster", "gemstone_crushing", SpectrumAdvancements.COLLECT_MOONSTONE, itemIngredient(SpectrumBlocks.MOONSTONE_CLUSTER.get()), SpectrumItems.MOONSTONE_POWDER.get(), 16, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_MOONSTONE_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/moonstone_powder_from_moonstone_shard", "gemstone_crushing", SpectrumAdvancements.COLLECT_MOONSTONE, itemIngredient(SpectrumItems.MOONSTONE_SHARD.get()), SpectrumItems.MOONSTONE_POWDER.get(), 2, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_MOONSTONE_BUD_BREAK);
		crushing(output, "gemstone_powder/moonstone_powder_from_small_moonstone_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_MOONSTONE, itemIngredient(SpectrumBlocks.SMALL_MOONSTONE_BUD.get()), SpectrumItems.MOONSTONE_POWDER.get(), 4, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_MOONSTONE_BUD_BREAK);
		crushing(output, "gemstone_powder/onyx_powder_from_large_onyx_bud", "gemstone_crushing", SpectrumAdvancements.CREATE_ONYX, itemIngredient(SpectrumBlocks.LARGE_ONYX_BUD.get()), SpectrumItems.ONYX_POWDER.get(), 8, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_LARGE_ONYX_BUD_BREAK);
		crushing(output, "gemstone_powder/onyx_powder_from_medium_onyx_bud", "gemstone_crushing", SpectrumAdvancements.CREATE_ONYX, itemIngredient(SpectrumBlocks.MEDIUM_ONYX_BUD.get()), SpectrumItems.ONYX_POWDER.get(), 6, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_MEDIUM_ONYX_BUD_BREAK);
		crushing(output, "gemstone_powder/onyx_powder_from_onyx_block", "gemstone_crushing", SpectrumAdvancements.CREATE_ONYX, itemIngredient(SpectrumBlocks.ONYX_BLOCK.get()), SpectrumItems.ONYX_POWDER.get(), 1, 0.4F, 0.2F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_ONYX_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/onyx_powder_from_onyx_cluster", "gemstone_crushing", SpectrumAdvancements.CREATE_ONYX, itemIngredient(SpectrumBlocks.ONYX_CLUSTER.get()), SpectrumItems.ONYX_POWDER.get(), 16, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_ONYX_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/onyx_powder_from_onyx_shard", "gemstone_crushing", SpectrumAdvancements.CREATE_ONYX, itemIngredient(SpectrumItems.ONYX_SHARD.get()), SpectrumItems.ONYX_POWDER.get(), 2, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_ONYX_BUD_BREAK);
		crushing(output, "gemstone_powder/onyx_powder_from_small_onyx_bud", "gemstone_crushing", SpectrumAdvancements.CREATE_ONYX, itemIngredient(SpectrumBlocks.SMALL_ONYX_BUD.get()), SpectrumItems.ONYX_POWDER.get(), 4, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_ONYX_BUD_BREAK);
		crushing(output, "gemstone_powder/topaz_powder_from_large_topaz_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_TOPAZ, itemIngredient(SpectrumBlocks.LARGE_TOPAZ_BUD.get()), SpectrumItems.TOPAZ_POWDER.get(), 8, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_LARGE_TOPAZ_BUD_BREAK);
		crushing(output, "gemstone_powder/topaz_powder_from_medium_topaz_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_TOPAZ, itemIngredient(SpectrumBlocks.MEDIUM_TOPAZ_BUD.get()), SpectrumItems.TOPAZ_POWDER.get(), 6, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_MEDIUM_TOPAZ_BUD_BREAK);
		crushing(output, "gemstone_powder/topaz_powder_from_small_topaz_bud", "gemstone_crushing", SpectrumAdvancements.COLLECT_TOPAZ, itemIngredient(SpectrumBlocks.SMALL_TOPAZ_BUD.get()), SpectrumItems.TOPAZ_POWDER.get(), 4, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_TOPAZ_BUD_BREAK);
		crushing(output, "gemstone_powder/topaz_powder_from_topaz_block", "gemstone_crushing", SpectrumAdvancements.COLLECT_TOPAZ, itemIngredient(SpectrumBlocks.TOPAZ_BLOCK.get()), SpectrumItems.TOPAZ_POWDER.get(), 1, 0.4F, 0.2F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_TOPAZ_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/topaz_powder_from_topaz_cluster", "gemstone_crushing", SpectrumAdvancements.COLLECT_TOPAZ, itemIngredient(SpectrumBlocks.TOPAZ_CLUSTER.get()), SpectrumItems.TOPAZ_POWDER.get(), 16, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_TOPAZ_CLUSTER_BREAK);
		crushing(output, "gemstone_powder/topaz_powder_from_topaz_shard", "gemstone_crushing", SpectrumAdvancements.COLLECT_TOPAZ, tagIngredient(SpectrumItemTags.GEMS_TOPAZ), SpectrumItems.TOPAZ_POWDER.get(), 2, 0.6F, 0.4F, ParticleTypes.EXPLOSION, 1, SpectrumSoundEvents.BLOCK_SMALL_TOPAZ_BUD_BREAK);
	}

	private static void generateSpectrumPulverisingRecipes(RecipeOutput output) {
		crushing(output, "spectrum_pulverising/cobbled_blackslag_from_blackslag", "cobbled_blackslag", SpectrumAdvancements.HIDDEN_COLLECT_BLACKSLAG, itemIngredient(SpectrumBlocks.BLACKSLAG.get()), SpectrumBlocks.COBBLED_BLACKSLAG.get(), 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/cobbled_blackslag_from_infested_blackslag", "cobbled_blackslag", SpectrumAdvancements.HIDDEN_COLLECT_BLACKSLAG, itemIngredient(SpectrumBlocks.INFESTED_BLACKSLAG.get()), SpectrumBlocks.COBBLED_BLACKSLAG.get(), 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/cracked_basalt_bricks", "block_cracking", null, itemIngredient(SpectrumBlocks.BASALT_BRICKS.get()), SpectrumBlocks.CRACKED_BASALT_BRICKS.get(), 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/cracked_basalt_tiles", "block_cracking", null, itemIngredient(SpectrumBlocks.BASALT_TILES.get()), SpectrumBlocks.CRACKED_BASALT_TILES.get(), 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/cracked_blackslag_bricks", "block_cracking", null, itemIngredient(SpectrumBlocks.BLACKSLAG_BRICKS.get()), SpectrumBlocks.CRACKED_BLACKSLAG_BRICKS.get(), 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/cracked_blackslag_tiles", "block_cracking", null, itemIngredient(SpectrumBlocks.BLACKSLAG_TILES.get()), SpectrumBlocks.CRACKED_BLACKSLAG_TILES.get(), 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/cracked_calcite_bricks", "block_cracking", null, itemIngredient(SpectrumBlocks.CALCITE_BRICKS.get()), SpectrumBlocks.CRACKED_CALCITE_BRICKS.get(), 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/cracked_calcite_tiles", "block_cracking", null, itemIngredient(SpectrumBlocks.CALCITE_TILES.get()), SpectrumBlocks.CRACKED_CALCITE_TILES.get(), 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "spectrum_pulverising/quartz_from_rock_crystal", "", null, itemIngredient(SpectrumBlocks.ROCK_CRYSTAL.get()), Items.QUARTZ, 7, 0.2F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GLASS_BREAK);
	}

	private static void generateVanillaItemsRecipes(RecipeOutput output) {
		crushing(output, "vanilla_items/blaze_powder_from_blaze_rod", "", null, itemIngredient(Items.BLAZE_ROD), Items.BLAZE_POWDER, 4, 2.0F, 0.0F, ParticleTypes.LAVA, 3, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_items/bone_meal_from_bone", "", null, itemIngredient(Items.BONE), Items.BONE_MEAL, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.BONE_BLOCK_BREAK);
		crushing(output, "vanilla_items/diamonds_from_diamond_horse_armor", "", null, itemIngredient(Items.DIAMOND_HORSE_ARMOR), Items.DIAMOND, 3, 0.05F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.METAL_BREAK);
		crushing(output, "vanilla_items/gold_ingots_from_golden_horse_armor", "", null, itemIngredient(Items.GOLDEN_HORSE_ARMOR), Items.GOLD_INGOT, 3, 0.2F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.METAL_BREAK);
		crushing(output, "vanilla_items/gold_nuggets_from_glistering_melon", "", null, itemIngredient(Items.GLISTERING_MELON_SLICE), Items.GOLD_NUGGET, 3, 3.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.WOOD_BREAK);
		crushing(output, "vanilla_items/iron_ingots_from_iron_horse_armor", "", null, itemIngredient(Items.IRON_HORSE_ARMOR), Items.IRON_INGOT, 3, 0.2F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.METAL_BREAK);
		crushing(output, "vanilla_items/iron_nuggets_from_chain", "", null, itemIngredient(Items.CHAIN), Items.IRON_NUGGET, 6, 0.2F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.METAL_BREAK);
		crushing(output, "vanilla_items/leather_from_leather_horse_armor", "", null, itemIngredient(Items.LEATHER_HORSE_ARMOR), Items.LEATHER, 3, 0.3F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.METAL_BREAK);
		crushing(output, "vanilla_items/leather_from_saddle", "", null, itemIngredient(Items.SADDLE), Items.LEATHER, 3, 0.3F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.METAL_BREAK);
		crushing(output, "vanilla_items/sugar_from_sugar_cane", "", null, itemIngredient(Items.SUGAR_CANE), Items.SUGAR, 2, 4.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRASS_BREAK);
		crushing(output, "vanilla_items/wind_charge_from_breeze_rod", "", null, itemIngredient(Items.BREEZE_ROD), Items.WIND_CHARGE, 8, 2.0F, 0.0F, ParticleTypes.GUST_EMITTER_SMALL, 3, SoundEvents.WIND_CHARGE_BURST.value());
	}

	private static void generateVanillaPulverisingRecipes(RecipeOutput output) {
		crushing(output, "vanilla_pulverising/black_concrete_powder_from_black_concrete", "", null, itemIngredient(Items.BLACK_CONCRETE), Items.BLACK_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/blue_concrete_powder_from_blue_concrete", "", null, itemIngredient(Items.BLUE_CONCRETE), Items.BLUE_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/bone_meal_from_bone_block", "", null, itemIngredient(Items.BONE_BLOCK), Items.BONE_MEAL, 9, 1.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.BONE_BLOCK_BREAK);
		crushing(output, "vanilla_pulverising/brown_concrete_powder_from_brown_concrete", "", null, itemIngredient(Items.BROWN_CONCRETE), Items.BROWN_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/clay_balls_from_clay", "", null, itemIngredient(Items.CLAY), Items.CLAY_BALL, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRAVEL_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_chiseled_deepslate", "", null, itemIngredient(Items.CHISELED_DEEPSLATE), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_cracked_deepslate_bricks", "", null, itemIngredient(Items.CRACKED_DEEPSLATE_BRICKS), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_cracked_deepslate_tiles", "", null, itemIngredient(Items.CRACKED_DEEPSLATE_TILES), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate", "", null, itemIngredient(Items.DEEPSLATE), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_brick_stairs", "", null, itemIngredient(Items.DEEPSLATE_BRICK_STAIRS), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_brick_wall", "", null, itemIngredient(Items.DEEPSLATE_BRICK_WALL), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_bricks", "", null, itemIngredient(Items.DEEPSLATE_BRICKS), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_tile_stairs", "", null, itemIngredient(Items.DEEPSLATE_TILE_STAIRS), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_tile_wall", "", null, itemIngredient(Items.DEEPSLATE_TILE_WALL), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_deepslate_tiles", "", null, itemIngredient(Items.DEEPSLATE_TILES), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_infested_deepslate", "", null, itemIngredient(Items.INFESTED_DEEPSLATE), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_polished_deepslate", "", null, itemIngredient(Items.POLISHED_DEEPSLATE), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_polished_deepslate_stairs", "", null, itemIngredient(Items.POLISHED_DEEPSLATE_STAIRS), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobbled_deepslate_from_polished_deepslate_wall", "", null, itemIngredient(Items.POLISHED_DEEPSLATE_WALL), Items.COBBLED_DEEPSLATE, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cobblestone_from_cracked_stone_bricks", "", null, itemIngredient(Items.CRACKED_STONE_BRICKS), Items.COBBLESTONE, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cobblestone_from_infested_cracked_stone_bricks", "", null, itemIngredient(Items.INFESTED_CRACKED_STONE_BRICKS), Items.COBBLESTONE, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cobblestone_from_infested_stone", "", null, itemIngredient(Items.INFESTED_STONE), Items.COBBLESTONE, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cobblestone_from_smooth_stone", "", null, itemIngredient(Items.SMOOTH_STONE), Items.COBBLESTONE, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cobblestone_from_stone", "", null, itemIngredient(Items.STONE), Items.COBBLESTONE, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cobblestone_from_stone_stairs", "", null, itemIngredient(Items.STONE_STAIRS), Items.COBBLESTONE, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_deepslate_bricks_from_deepslate_bricks", "", null, itemIngredient(Items.DEEPSLATE_BRICKS), Items.CRACKED_DEEPSLATE_BRICKS, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_deepslate_tiles_from_deepslate_tiles", "", null, itemIngredient(Items.DEEPSLATE_TILES), Items.CRACKED_DEEPSLATE_TILES, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.DEEPSLATE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_chiseled_nether_bricks", "", null, itemIngredient(Items.CHISELED_NETHER_BRICKS), Items.CRACKED_NETHER_BRICKS, 1, 0.4F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.NETHER_BRICKS_BREAK);
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_brick_fence", "", null, itemIngredient(Items.NETHER_BRICK_FENCE), Items.CRACKED_NETHER_BRICKS, 1, 0.4F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.NETHER_BRICKS_BREAK);
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_brick_stairs", "", null, itemIngredient(Items.NETHER_BRICK_STAIRS), Items.CRACKED_NETHER_BRICKS, 1, 0.4F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.NETHER_BRICKS_BREAK);
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_brick_wall", "", null, itemIngredient(Items.NETHER_BRICK_WALL), Items.CRACKED_NETHER_BRICKS, 1, 0.4F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.NETHER_BRICKS_BREAK);
		crushing(output, "vanilla_pulverising/cracked_nether_bricks_from_nether_bricks", "", null, itemIngredient(Items.NETHER_BRICKS), Items.CRACKED_NETHER_BRICKS, 1, 0.4F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.NETHER_BRICKS_BREAK);
		crushing(output, "vanilla_pulverising/cracked_polished_blackstone_bricks_from_polished_blackstone_bricks", "", null, itemIngredient(Items.POLISHED_BLACKSTONE_BRICKS), Items.CRACKED_POLISHED_BLACKSTONE_BRICKS, 1, 0.9F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_chiseled_stone_bricks", "", null, itemIngredient(Items.CHISELED_STONE_BRICKS), Items.CRACKED_STONE_BRICKS, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_infested_chiseled_stone_bricks", "", null, itemIngredient(Items.INFESTED_CHISELED_STONE_BRICKS), Items.CRACKED_STONE_BRICKS, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_infested_mossy_stone_bricks", "", null, itemIngredient(Items.INFESTED_MOSSY_STONE_BRICKS), Items.CRACKED_STONE_BRICKS, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_infested_stone_bricks", "", null, itemIngredient(Items.INFESTED_STONE_BRICKS), Items.CRACKED_STONE_BRICKS, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_stone_brick_stairs", "", null, itemIngredient(Items.STONE_BRICK_STAIRS), Items.CRACKED_STONE_BRICKS, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_stone_brick_wall", "", null, itemIngredient(Items.STONE_BRICK_WALL), Items.CRACKED_STONE_BRICKS, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cracked_stone_bricks_from_stone_bricks", "", null, itemIngredient(Items.STONE_BRICKS), Items.CRACKED_STONE_BRICKS, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/cyan_concrete_powder_from_cyan_concrete", "", null, itemIngredient(Items.CYAN_CONCRETE), Items.CYAN_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/glowstone_dust_from_glowstone", "", null, itemIngredient(Items.GLOWSTONE), Items.GLOWSTONE_DUST, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GLASS_BREAK);
		crushing(output, "vanilla_pulverising/gold_nugget_from_gilded_blackstone", "", null, itemIngredient(Items.GILDED_BLACKSTONE), Items.GOLD_NUGGET, 4, 0.9F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GILDED_BLACKSTONE_BREAK);
		crushing(output, "vanilla_pulverising/gravel_from_cobblestone", "", null, itemIngredient(Items.COBBLESTONE), Items.GRAVEL, 1, 2.0F, 0.05F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/gravel_from_cobblestone_stairs", "", null, itemIngredient(Items.COBBLESTONE_STAIRS), Items.GRAVEL, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/gravel_from_cobblestone_wall", "", null, itemIngredient(Items.COBBLESTONE_WALL), Items.GRAVEL, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/gravel_from_infested_cobblestone", "", null, itemIngredient(Items.INFESTED_COBBLESTONE), Items.GRAVEL, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/gravel_from_mossy_cobblestone", "", null, itemIngredient(Items.MOSSY_COBBLESTONE), Items.GRAVEL, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/gravel_from_mossy_cobblestone_wall", "", null, itemIngredient(Items.MOSSY_COBBLESTONE_WALL), Items.GRAVEL, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/gray_concrete_powder_from_gray_concrete", "", null, itemIngredient(Items.GRAY_CONCRETE), Items.GRAY_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/green_concrete_powder_from_green_concrete", "", null, itemIngredient(Items.GREEN_CONCRETE), Items.GREEN_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/honeycomb_from_honeycomb_block", "", null, itemIngredient(Items.HONEYCOMB_BLOCK), Items.HONEYCOMB, 4, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.CORAL_BLOCK_BREAK);
		crushing(output, "vanilla_pulverising/light_blue_concrete_powder_from_light_blue_concrete", "", null, itemIngredient(Items.LIGHT_BLUE_CONCRETE), Items.LIGHT_BLUE_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/light_gray_concrete_powder_from_light_gray_concrete", "", null, itemIngredient(Items.LIGHT_GRAY_CONCRETE), Items.LIGHT_GRAY_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/lime_concrete_powder_from_lime_concrete", "", null, itemIngredient(Items.LIME_CONCRETE), Items.LIME_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/magenta_concrete_powder_from_magenta_concrete", "", null, itemIngredient(Items.MAGENTA_CONCRETE), Items.MAGENTA_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/melon_seeds_from_melon", "", null, itemIngredient(Items.MELON), Items.MELON_SEEDS, 8, 3.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.WOOD_BREAK);
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_infested_mossy_stone_bricks", "", null, itemIngredient(Items.INFESTED_MOSSY_STONE_BRICKS), Items.MOSSY_COBBLESTONE, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_mossy_cobblestone_stairs", "", null, itemIngredient(Items.MOSSY_COBBLESTONE_STAIRS), Items.MOSSY_COBBLESTONE, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_mossy_cobblestone_wall", "", null, itemIngredient(Items.MOSSY_COBBLESTONE_WALL), Items.MOSSY_COBBLESTONE, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/mossy_cobblestone_from_mossy_stone_bricks", "", null, itemIngredient(Items.MOSSY_STONE_BRICKS), Items.MOSSY_COBBLESTONE, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/mossy_cobblestone_stairs_from_mossy_stone_brick_stairs", "", null, itemIngredient(Items.MOSSY_STONE_BRICK_STAIRS), Items.MOSSY_COBBLESTONE_STAIRS, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/mossy_cobblestone_wall_from_mossy_stone_brick_wall", "", null, itemIngredient(Items.MOSSY_STONE_BRICK_WALL), Items.MOSSY_COBBLESTONE_WALL, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/nether_brick_from_cracked_nether_bricks", "", null, itemIngredient(Items.CRACKED_NETHER_BRICKS), Items.NETHER_BRICK, 4, 0.4F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.NETHER_BRICKS_BREAK);
		crushing(output, "vanilla_pulverising/orange_concrete_powder_from_orange_concrete", "", null, itemIngredient(Items.ORANGE_CONCRETE), Items.ORANGE_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/pink_concrete_powder_from_pink_concrete", "", null, itemIngredient(Items.PINK_CONCRETE), Items.PINK_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_crystals_from_sea_lantern", "", null, itemIngredient(Items.SEA_LANTERN), Items.PRISMARINE_CRYSTALS, 3, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GLASS_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_dark_prismarine", "", null, itemIngredient(Items.DARK_PRISMARINE), Items.PRISMARINE_SHARD, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_dark_prismarine_slab", "", null, itemIngredient(Items.DARK_PRISMARINE_SLAB), Items.PRISMARINE_SHARD, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_dark_prismarine_stairs", "", null, itemIngredient(Items.DARK_PRISMARINE_STAIRS), Items.PRISMARINE_SHARD, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine", "", null, itemIngredient(Items.PRISMARINE), Items.PRISMARINE_SHARD, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_brick_slab", "", null, itemIngredient(Items.PRISMARINE_BRICK_SLAB), Items.PRISMARINE_SHARD, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_brick_stairs", "", null, itemIngredient(Items.PRISMARINE_BRICK_STAIRS), Items.PRISMARINE_SHARD, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_bricks", "", null, itemIngredient(Items.PRISMARINE_BRICKS), Items.PRISMARINE_SHARD, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_slab", "", null, itemIngredient(Items.PRISMARINE_SLAB), Items.PRISMARINE_SHARD, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_stairs", "", null, itemIngredient(Items.PRISMARINE_STAIRS), Items.PRISMARINE_SHARD, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/prismarine_shard_from_prismarine_wall", "", null, itemIngredient(Items.PRISMARINE_WALL), Items.PRISMARINE_SHARD, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/pumpkin_seeds_from_pumpkin", "", null, itemIngredient(Items.PUMPKIN), Items.PUMPKIN_SEEDS, 8, 3.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.WOOD_BREAK);
		crushing(output, "vanilla_pulverising/purple_concrete_powder_from_purple_concrete", "", null, itemIngredient(Items.PURPLE_CONCRETE), Items.PURPLE_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_chiseled_quartz_block", "", null, itemIngredient(Items.CHISELED_QUARTZ_BLOCK), Items.QUARTZ, 2, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_quartz_block", "", null, itemIngredient(Items.QUARTZ_BLOCK), Items.QUARTZ, 2, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_quartz_bricks", "", null, itemIngredient(Items.QUARTZ_BRICKS), Items.QUARTZ, 2, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_quartz_pillar", "", null, itemIngredient(Items.QUARTZ_PILLAR), Items.QUARTZ, 2, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_quartz_slab", "", null, itemIngredient(Items.QUARTZ_SLAB), Items.QUARTZ, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_quartz_stairs", "", null, itemIngredient(Items.QUARTZ_STAIRS), Items.QUARTZ, 2, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_smooth_quartz", "", null, itemIngredient(Items.SMOOTH_QUARTZ), Items.QUARTZ, 2, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_smooth_quartz_slab", "", null, itemIngredient(Items.SMOOTH_QUARTZ_SLAB), Items.QUARTZ, 1, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/quartz_from_smooth_quartz_stairs", "", null, itemIngredient(Items.SMOOTH_QUARTZ_STAIRS), Items.QUARTZ, 2, 0.8F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_concrete_powder_from_red_concrete", "", null, itemIngredient(Items.RED_CONCRETE), Items.RED_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_chiseled_red_sandstone", "", null, itemIngredient(Items.CHISELED_RED_SANDSTONE), Items.RED_SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_netherrack", "", null, itemIngredient(Items.NETHERRACK), Items.RED_SAND, 1, 4.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.NETHERRACK_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone", "", null, itemIngredient(Items.RED_SANDSTONE), Items.RED_SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone_slab", "", null, itemIngredient(Items.RED_SANDSTONE_SLAB), Items.RED_SAND, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone_stairs", "", null, itemIngredient(Items.RED_SANDSTONE_STAIRS), Items.RED_SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_red_sandstone_wall", "", null, itemIngredient(Items.RED_SANDSTONE_WALL), Items.RED_SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_smooth_red_sandstone", "", null, itemIngredient(Items.SMOOTH_RED_SANDSTONE), Items.RED_SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_smooth_red_sandstone_slab", "", null, itemIngredient(Items.SMOOTH_RED_SANDSTONE_SLAB), Items.RED_SAND, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/red_sand_from_smooth_red_sandstone_stairs", "", null, itemIngredient(Items.SMOOTH_RED_SANDSTONE_STAIRS), Items.RED_SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_chiseled_sandstone", "", null, itemIngredient(Items.CHISELED_SANDSTONE), Items.SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_cut_sandstone", "", null, itemIngredient(Items.CUT_SANDSTONE), Items.SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_cut_sandstone_slab", "", null, itemIngredient(Items.CUT_STANDSTONE_SLAB), Items.SAND, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_end_stone", "", null, itemIngredient(Items.END_STONE), Items.SAND, 1, 1.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_end_stone_brick_stairs", "", null, itemIngredient(Items.END_STONE_BRICK_STAIRS), Items.SAND, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_end_stone_brick_wall", "", null, itemIngredient(Items.END_STONE_BRICK_WALL), Items.SAND, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_end_stone_bricks", "", null, itemIngredient(Items.END_STONE_BRICKS), Items.SAND, 1, 0.5F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_gravel", "", null, itemIngredient(Items.GRAVEL), Items.SAND, 1, 2.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.GRAVEL_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_sandstone", "", null, itemIngredient(Items.SANDSTONE), Items.SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_sandstone_slab", "", null, itemIngredient(Items.SANDSTONE_SLAB), Items.SAND, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_sandstone_stairs", "", null, itemIngredient(Items.SANDSTONE_STAIRS), Items.SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_sandstone_wall", "", null, itemIngredient(Items.SANDSTONE_WALL), Items.SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_smooth_sandstone", "", null, itemIngredient(Items.SMOOTH_SANDSTONE), Items.SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_smooth_sandstone_slab", "", null, itemIngredient(Items.SMOOTH_SANDSTONE_SLAB), Items.SAND, 2, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/sand_from_smooth_sandstone_stairs", "", null, itemIngredient(Items.SMOOTH_SANDSTONE_STAIRS), Items.SAND, 4, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/slime_ball_from_slime_block", "", null, itemIngredient(Items.SLIME_BLOCK), Items.SLIME_BALL, 9, 4.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.SLIME_BLOCK_BREAK);
		crushing(output, "vanilla_pulverising/snow_balls_from_snow_block", "", null, itemIngredient(Items.SNOW_BLOCK), Items.SNOWBALL, 4, 4.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.SNOW_BREAK);
		crushing(output, "vanilla_pulverising/white_concrete_powder_from_white_concrete", "", null, itemIngredient(Items.WHITE_CONCRETE), Items.WHITE_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
		crushing(output, "vanilla_pulverising/yellow_concrete_powder_from_yellow_concrete", "", null, itemIngredient(Items.YELLOW_CONCRETE), Items.YELLOW_CONCRETE_POWDER, 1, 1.0F, 0.0F, ParticleTypes.CLOUD, 1, SoundEvents.STONE_BREAK);
	}

	private static void crushing(RecipeOutput output, String id, String group, ResourceLocation requiredAdvancement, Ingredient ingredient, ItemLike resultItem, int resultCount, float crushedItemsPerPointOfDamage, float experience, ParticleType<?> particleEffect, int particleCount, SoundEvent soundEvent) {
		AnvilCrushingRecipe recipe = new AnvilCrushingRecipe(
				group,
				advancement(requiredAdvancement),
				Optional.empty(),
				List.of(),
				ingredient,
				new ItemStack(resultItem, resultCount),
				crushedItemsPerPointOfDamage,
				experience,
				Optional.ofNullable(particleEffect).map(BuiltInRegistries.PARTICLE_TYPE::getKey),
				particleCount,
				soundEvent.getLocation()
		);
		output.accept(ResourceLocation.fromNamespaceAndPath("spectrum", "anvil_crushing/" + id), recipe, null);
	}

	private static Optional<ResourceLocation> advancement(ResourceLocation id) {
		return Optional.ofNullable(id);
	}

	private static Ingredient itemIngredient(ItemLike... items) {
		return Ingredient.of(items);
	}

	private static Ingredient tagIngredient(TagKey<Item> tag) {
		return Ingredient.of(tag);
	}
}
