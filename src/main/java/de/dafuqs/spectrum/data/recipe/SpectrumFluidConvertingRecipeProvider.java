package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.recipe.fluid_converting.*;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import de.dafuqs.spectrum.registries.SpectrumItemTags;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumFluidConvertingRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumFluidConvertingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateFluidConvertingRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generateFluidConvertingRecipes(output);
	}

	private static void generateFluidConvertingRecipes(RecipeOutput output) {
		add(output, "dragonrot_converting/ash_from_bone_ash", new DragonrotConvertingRecipe("", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(), itemIngredient(SpectrumItems.BONE_ASH.get()), itemStack(SpectrumItems.ASH_FLAKES.get(), 1)));
		add(output, "dragonrot_converting/blackslag_from_deepslate", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.DEEPSLATE), itemStack(SpectrumBlocks.BLACKSLAG.get(), 1)));
		add(output, "dragonrot_converting/blackstone_from_stone", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.STONE), itemStack(Items.BLACKSTONE, 1)));
		add(output, "dragonrot_converting/lilypad_from_dripleaf", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.BIG_DRIPLEAF), itemStack(Items.LILY_PAD, 1)));
		add(output, "dragonrot_converting/meat_rotting", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient(SpectrumItemTags.ROTTABLE_MEAT), itemStack(Items.ROTTEN_FLESH, 1)));
		add(output, "dragonrot_converting/mud_from_sand", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient(ItemTags.SAND), itemStack(Items.MUD, 1)));
		add(output, "liquid_crystal_converting/bone", new LiquidCrystalConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.ARMADILLO_SCUTE, Items.TURTLE_SCUTE), itemStack(Items.BONE, 4)));
		add(output, "liquid_crystal_converting/raw_bloodstone", new LiquidCrystalConvertingRecipe("", optionalLocation(SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER), optionalLocation(null), List.of(), tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS), itemStack(SpectrumItems.RAW_BLOODSTONE.get(), 1)));
		add(output, "liquid_crystal_converting/resonant_lily", new LiquidCrystalConvertingRecipe("", optionalLocation(null), optionalLocation(SpectrumAdvancements.MIDGAME_COLLECT_RESONANT_LILY), List.of(), tagIngredient(ItemTags.FLOWERS), itemStack(SpectrumBlocks.RESONANT_LILY.get(), 1)));
		add(output, "midnight_solution_converting/blackstone", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.STONE), itemStack(Items.BLACKSTONE, 1)));
		add(output, "midnight_solution_converting/copper/exposed_chiseled_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.CHISELED_COPPER), itemStack(Items.EXPOSED_CHISELED_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.COPPER_BLOCK), itemStack(Items.EXPOSED_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_bulb", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.COPPER_BULB), itemStack(Items.EXPOSED_COPPER_BULB, 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_door", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.COPPER_DOOR), itemStack(Items.EXPOSED_COPPER_DOOR, 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_grate", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.COPPER_GRATE), itemStack(Items.EXPOSED_COPPER_GRATE, 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_trapdoor", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.COPPER_TRAPDOOR), itemStack(Items.EXPOSED_COPPER_TRAPDOOR, 1)));
		add(output, "midnight_solution_converting/copper/exposed_cut_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.CUT_COPPER), itemStack(Items.EXPOSED_CUT_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/exposed_cut_copper_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.CUT_COPPER_SLAB), itemStack(Items.EXPOSED_CUT_COPPER_SLAB, 1)));
		add(output, "midnight_solution_converting/copper/exposed_cut_copper_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.CUT_COPPER_STAIRS), itemStack(Items.EXPOSED_CUT_COPPER_STAIRS, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_chiseled_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_CHISELED_COPPER), itemStack(Items.OXIDIZED_CHISELED_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_COPPER), itemStack(Items.OXIDIZED_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_bulb", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_COPPER_BULB), itemStack(Items.OXIDIZED_COPPER_BULB, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_door", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_COPPER_DOOR), itemStack(Items.OXIDIZED_COPPER_DOOR, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_grate", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_COPPER_GRATE), itemStack(Items.OXIDIZED_COPPER_GRATE, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_trapdoor", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_COPPER_TRAPDOOR), itemStack(Items.OXIDIZED_COPPER_TRAPDOOR, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_cut_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_CUT_COPPER), itemStack(Items.OXIDIZED_CUT_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_cut_copper_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_CUT_COPPER_SLAB), itemStack(Items.OXIDIZED_CUT_COPPER_SLAB, 1)));
		add(output, "midnight_solution_converting/copper/oxidized_cut_copper_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WEATHERED_CUT_COPPER_STAIRS), itemStack(Items.OXIDIZED_CUT_COPPER_STAIRS, 1)));
		add(output, "midnight_solution_converting/copper/weathered_chiseled_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_CHISELED_COPPER), itemStack(Items.WEATHERED_CHISELED_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_COPPER), itemStack(Items.WEATHERED_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_bulb", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_COPPER_BULB), itemStack(Items.WEATHERED_COPPER_BULB, 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_door", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_COPPER_DOOR), itemStack(Items.WEATHERED_COPPER_DOOR, 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_grate", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_COPPER_GRATE), itemStack(Items.WEATHERED_COPPER_GRATE, 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_trapdoor", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_COPPER_TRAPDOOR), itemStack(Items.WEATHERED_COPPER_TRAPDOOR, 1)));
		add(output, "midnight_solution_converting/copper/weathered_cut_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_CUT_COPPER), itemStack(Items.WEATHERED_CUT_COPPER, 1)));
		add(output, "midnight_solution_converting/copper/weathered_cut_copper_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_CUT_COPPER_SLAB), itemStack(Items.WEATHERED_CUT_COPPER_SLAB, 1)));
		add(output, "midnight_solution_converting/copper/weathered_cut_copper_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.EXPOSED_CUT_COPPER_STAIRS), itemStack(Items.WEATHERED_CUT_COPPER_STAIRS, 1)));
		add(output, "midnight_solution_converting/crimson_fungus", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.RED_MUSHROOM), itemStack(Items.CRIMSON_FUNGUS, 1)));
		add(output, "midnight_solution_converting/crying_obsidian", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.OBSIDIAN), itemStack(Items.CRYING_OBSIDIAN, 1)));
		add(output, "midnight_solution_converting/flint", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.GRAVEL), itemStack(Items.FLINT, 1)));
		add(output, "midnight_solution_converting/gilded_book_disenchanting", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(SpectrumItems.GILDED_BOOK.get()), itemStack(Items.BOOK, 1)));
		add(output, "midnight_solution_converting/glowstone", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.GLOWSTONE_DUST), itemStack(Items.GUNPOWDER, 1)));
		add(output, "midnight_solution_converting/golden_apple_disenchanting", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.ENCHANTED_GOLDEN_APPLE), itemStack(Items.GOLDEN_APPLE, 1)));
		add(output, "midnight_solution_converting/golden_carrot_disenchanting", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(SpectrumItems.ENCHANTED_GOLDEN_CARROT.get()), itemStack(Items.GOLDEN_CARROT, 1)));
		add(output, "midnight_solution_converting/music_disc_11", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient(Tags.Items.MUSIC_DISCS), itemStack(Items.MUSIC_DISC_11, 1)));
		add(output, "midnight_solution_converting/nether_gold_ore", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.GOLD_ORE), itemStack(Items.NETHER_GOLD_ORE, 1)));
		add(output, "midnight_solution_converting/netherrack", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.COBBLESTONE), itemStack(Items.NETHERRACK, 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_polished_shale_clay", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.POLISHED_SHALE_CLAY.get()), itemStack(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_polished_shale_clay_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.POLISHED_SHALE_CLAY_SLAB.get()), itemStack(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_polished_shale_clay_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.POLISHED_SHALE_CLAY_STAIRS.get()), itemStack(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_brick_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.SHALE_CLAY_BRICK_SLAB.get()), itemStack(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_brick_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.SHALE_CLAY_BRICK_STAIRS.get()), itemStack(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_bricks", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.SHALE_CLAY_BRICKS.get()), itemStack(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICKS.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_tile_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.SHALE_CLAY_TILE_SLAB.get()), itemStack(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_tile_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.SHALE_CLAY_TILE_STAIRS.get()), itemStack(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_tiles", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.SHALE_CLAY_TILES.get()), itemStack(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILES.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_polished_shale_clay", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY.get()), itemStack(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_polished_shale_clay_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.get()), itemStack(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_SLAB.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_polished_shale_clay_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.get()), itemStack(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_STAIRS.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_brick_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.get()), itemStack(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_SLAB.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_brick_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.get()), itemStack(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_STAIRS.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_bricks", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.get()), itemStack(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_SLAB.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_tile_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.get()), itemStack(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_SLAB.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_tile_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.get()), itemStack(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_STAIRS.get(), 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_tiles", new MidnightSolutionConvertingRecipe("", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY), optionalLocation(null), List.of(), itemIngredient(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILES.get()), itemStack(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILES.get(), 1)));
		add(output, "midnight_solution_converting/slimeball", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.CLAY_BALL), itemStack(Items.SLIME_BALL, 1)));
		add(output, "midnight_solution_converting/slimeball2", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.DRIED_KELP_BLOCK), itemStack(Items.SLIME_BALL, 1)));
		add(output, "midnight_solution_converting/soul_campfire", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.CAMPFIRE), itemStack(Items.SOUL_CAMPFIRE, 1)));
		add(output, "midnight_solution_converting/soul_sand", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient(ItemTags.SAND), itemStack(Items.SOUL_SAND, 1)));
		add(output, "midnight_solution_converting/soul_soil", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient(ItemTags.DIRT), itemStack(Items.SOUL_SOIL, 1)));
		add(output, "midnight_solution_converting/string", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.WHEAT), itemStack(Items.STRING, 2)));
		add(output, "midnight_solution_converting/warped_fungus", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient(Items.BROWN_MUSHROOM), itemStack(Items.WARPED_FUNGUS, 1)));
		add(output, "midnight_solution_converting/wither_rose", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient(ItemTags.FLOWERS), itemStack(Items.WITHER_ROSE, 1)));
	}

	private static void add(RecipeOutput output, String id, FluidConvertingRecipe recipe) {
		output.accept(ResourceLocation.parse("spectrum:" + id), recipe, null);
	}

	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}

	private static Ingredient itemIngredient(ItemLike... items) {
		return Ingredient.of(items);
	}

	private static Ingredient tagIngredient(TagKey<Item> tag) {
		return Ingredient.of(tag);
	}

	private static ItemStack itemStack(ItemLike item, int count) {
		return new ItemStack(item, count);
	}
}
