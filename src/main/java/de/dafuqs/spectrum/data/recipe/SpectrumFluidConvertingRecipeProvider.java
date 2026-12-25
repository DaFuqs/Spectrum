package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.recipe.fluid_converting.*;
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
		add(output, "dragonrot_converting/ash_from_bone_ash", new DragonrotConvertingRecipe("", optionalLocation("spectrum:break_cracked_dragonbone"), optionalLocation(null), List.of(), itemIngredient("spectrum:bone_ash"), itemStack("spectrum:ash_flakes", 1)));
		add(output, "dragonrot_converting/blackslag_from_deepslate", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:deepslate"), itemStack("spectrum:blackslag", 1)));
		add(output, "dragonrot_converting/blackstone_from_stone", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:stone"), itemStack("minecraft:blackstone", 1)));
		add(output, "dragonrot_converting/lilypad_from_dripleaf", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:big_dripleaf"), itemStack("minecraft:lily_pad", 1)));
		add(output, "dragonrot_converting/meat_rotting", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient("spectrum:rottable_meat"), itemStack("minecraft:rotten_flesh", 1)));
		add(output, "dragonrot_converting/mud_from_sand", new DragonrotConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient("minecraft:sand"), itemStack("minecraft:mud", 1)));
		add(output, "liquid_crystal_converting/bone", new LiquidCrystalConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:armadillo_scute", "minecraft:turtle_scute"), itemStack("minecraft:bone", 4)));
		add(output, "liquid_crystal_converting/raw_bloodstone", new LiquidCrystalConvertingRecipe("", optionalLocation("spectrum:pluck_resplendent_feather"), optionalLocation(null), List.of(), tagIngredient("spectrum:resplendent_feathers"), itemStack("spectrum:raw_bloodstone", 1)));
		add(output, "liquid_crystal_converting/resonant_lily", new LiquidCrystalConvertingRecipe("", optionalLocation(null), optionalLocation("spectrum:midgame/collect_resonant_lily"), List.of(), tagIngredient("minecraft:flowers"), itemStack("spectrum:resonant_lily", 1)));
		add(output, "midnight_solution_converting/blackstone", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:stone"), itemStack("minecraft:blackstone", 1)));
		add(output, "midnight_solution_converting/copper/exposed_chiseled_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:chiseled_copper"), itemStack("minecraft:exposed_chiseled_copper", 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:copper_block"), itemStack("minecraft:exposed_copper", 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_bulb", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:copper_bulb"), itemStack("minecraft:exposed_copper_bulb", 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_door", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:copper_door"), itemStack("minecraft:exposed_copper_door", 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_grate", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:copper_grate"), itemStack("minecraft:exposed_copper_grate", 1)));
		add(output, "midnight_solution_converting/copper/exposed_copper_trapdoor", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:copper_trapdoor"), itemStack("minecraft:exposed_copper_trapdoor", 1)));
		add(output, "midnight_solution_converting/copper/exposed_cut_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:cut_copper"), itemStack("minecraft:exposed_cut_copper", 1)));
		add(output, "midnight_solution_converting/copper/exposed_cut_copper_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:cut_copper_slab"), itemStack("minecraft:exposed_cut_copper_slab", 1)));
		add(output, "midnight_solution_converting/copper/exposed_cut_copper_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:cut_copper_stairs"), itemStack("minecraft:exposed_cut_copper_stairs", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_chiseled_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_chiseled_copper"), itemStack("minecraft:oxidized_chiseled_copper", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_copper"), itemStack("minecraft:oxidized_copper", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_bulb", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_copper_bulb"), itemStack("minecraft:oxidized_copper_bulb", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_door", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_copper_door"), itemStack("minecraft:oxidized_copper_door", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_grate", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_copper_grate"), itemStack("minecraft:oxidized_copper_grate", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_copper_trapdoor", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_copper_trapdoor"), itemStack("minecraft:oxidized_copper_trapdoor", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_cut_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_cut_copper"), itemStack("minecraft:oxidized_cut_copper", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_cut_copper_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_cut_copper_slab"), itemStack("minecraft:oxidized_cut_copper_slab", 1)));
		add(output, "midnight_solution_converting/copper/oxidized_cut_copper_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:weathered_cut_copper_stairs"), itemStack("minecraft:oxidized_cut_copper_stairs", 1)));
		add(output, "midnight_solution_converting/copper/weathered_chiseled_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_chiseled_copper"), itemStack("minecraft:weathered_chiseled_copper", 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_copper"), itemStack("minecraft:weathered_copper", 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_bulb", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_copper_bulb"), itemStack("minecraft:weathered_copper_bulb", 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_door", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_copper_door"), itemStack("minecraft:weathered_copper_door", 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_grate", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_copper_grate"), itemStack("minecraft:weathered_copper_grate", 1)));
		add(output, "midnight_solution_converting/copper/weathered_copper_trapdoor", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_copper_trapdoor"), itemStack("minecraft:weathered_copper_trapdoor", 1)));
		add(output, "midnight_solution_converting/copper/weathered_cut_copper", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_cut_copper"), itemStack("minecraft:weathered_cut_copper", 1)));
		add(output, "midnight_solution_converting/copper/weathered_cut_copper_slab", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_cut_copper_slab"), itemStack("minecraft:weathered_cut_copper_slab", 1)));
		add(output, "midnight_solution_converting/copper/weathered_cut_copper_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:exposed_cut_copper_stairs"), itemStack("minecraft:weathered_cut_copper_stairs", 1)));
		add(output, "midnight_solution_converting/crimson_fungus", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:red_mushroom"), itemStack("minecraft:crimson_fungus", 1)));
		add(output, "midnight_solution_converting/crying_obsidian", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:obsidian"), itemStack("minecraft:crying_obsidian", 1)));
		add(output, "midnight_solution_converting/flint", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:gravel"), itemStack("minecraft:flint", 1)));
		add(output, "midnight_solution_converting/gilded_book_disenchanting", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("spectrum:gilded_book"), itemStack("minecraft:book", 1)));
		add(output, "midnight_solution_converting/glowstone", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:glowstone_dust"), itemStack("minecraft:gunpowder", 1)));
		add(output, "midnight_solution_converting/golden_apple_disenchanting", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:enchanted_golden_apple"), itemStack("minecraft:golden_apple", 1)));
		add(output, "midnight_solution_converting/golden_carrot_disenchanting", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("spectrum:enchanted_golden_carrot"), itemStack("minecraft:golden_carrot", 1)));
		add(output, "midnight_solution_converting/music_disc_11", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient("c:music_discs"), itemStack("minecraft:music_disc_11", 1)));
		add(output, "midnight_solution_converting/nether_gold_ore", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:gold_ore"), itemStack("minecraft:nether_gold_ore", 1)));
		add(output, "midnight_solution_converting/netherrack", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:cobblestone"), itemStack("minecraft:netherrack", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_polished_shale_clay", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:polished_shale_clay"), itemStack("spectrum:exposed_polished_shale_clay", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_polished_shale_clay_slab", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:polished_shale_clay_slab"), itemStack("spectrum:exposed_polished_shale_clay_slab", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_polished_shale_clay_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:polished_shale_clay_stairs"), itemStack("spectrum:exposed_polished_shale_clay_stairs", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_brick_slab", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:shale_clay_brick_slab"), itemStack("spectrum:exposed_shale_clay_brick_slab", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_brick_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:shale_clay_brick_stairs"), itemStack("spectrum:exposed_shale_clay_brick_stairs", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_bricks", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:shale_clay_bricks"), itemStack("spectrum:exposed_shale_clay_bricks", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_tile_slab", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:shale_clay_tile_slab"), itemStack("spectrum:exposed_shale_clay_tile_slab", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_tile_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:shale_clay_tile_stairs"), itemStack("spectrum:exposed_shale_clay_tile_stairs", 1)));
		add(output, "midnight_solution_converting/shale_clay/exposed_shale_clay_tiles", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:shale_clay_tiles"), itemStack("spectrum:exposed_shale_clay_tiles", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_polished_shale_clay", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_polished_shale_clay"), itemStack("spectrum:weathered_polished_shale_clay", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_polished_shale_clay_slab", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_polished_shale_clay_slab"), itemStack("spectrum:weathered_polished_shale_clay_slab", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_polished_shale_clay_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_polished_shale_clay_stairs"), itemStack("spectrum:weathered_polished_shale_clay_stairs", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_brick_slab", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_shale_clay_brick_slab"), itemStack("spectrum:weathered_shale_clay_brick_slab", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_brick_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_shale_clay_brick_stairs"), itemStack("spectrum:weathered_shale_clay_brick_stairs", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_bricks", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_polished_shale_clay_slab"), itemStack("spectrum:weathered_polished_shale_clay_slab", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_tile_slab", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_shale_clay_tile_slab"), itemStack("spectrum:weathered_shale_clay_tile_slab", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_tile_stairs", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_shale_clay_tile_stairs"), itemStack("spectrum:weathered_shale_clay_tile_stairs", 1)));
		add(output, "midnight_solution_converting/shale_clay/weathered_shale_clay_tiles", new MidnightSolutionConvertingRecipe("", optionalLocation("spectrum:hidden/collect_shale_clay"), optionalLocation(null), List.of(), itemIngredient("spectrum:exposed_shale_clay_tiles"), itemStack("spectrum:weathered_shale_clay_tiles", 1)));
		add(output, "midnight_solution_converting/slimeball", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:clay_ball"), itemStack("minecraft:slime_ball", 1)));
		add(output, "midnight_solution_converting/slimeball2", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:dried_kelp_block"), itemStack("minecraft:slime_ball", 1)));
		add(output, "midnight_solution_converting/soul_campfire", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:campfire"), itemStack("minecraft:soul_campfire", 1)));
		add(output, "midnight_solution_converting/soul_sand", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient("minecraft:sand"), itemStack("minecraft:soul_sand", 1)));
		add(output, "midnight_solution_converting/soul_soil", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient("minecraft:dirt"), itemStack("minecraft:soul_soil", 1)));
		add(output, "midnight_solution_converting/string", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:wheat"), itemStack("minecraft:string", 2)));
		add(output, "midnight_solution_converting/warped_fungus", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), itemIngredient("minecraft:brown_mushroom"), itemStack("minecraft:warped_fungus", 1)));
		add(output, "midnight_solution_converting/wither_rose", new MidnightSolutionConvertingRecipe("", optionalLocation(null), optionalLocation(null), List.of(), tagIngredient("minecraft:flowers"), itemStack("minecraft:wither_rose", 1)));
	}

	private static void add(RecipeOutput output, String id, FluidConvertingRecipe recipe) {
		output.accept(ResourceLocation.parse("spectrum:" + id), recipe, null);
	}

	private static Optional<ResourceLocation> optionalLocation(String id) {
		return id == null ? Optional.empty() : Optional.of(ResourceLocation.parse(id));
	}

	private static Ingredient itemIngredient(String... ids) {
		return Ingredient.of(Arrays.stream(ids).map(SpectrumFluidConvertingRecipeProvider::item).toArray(Item[]::new));
	}

	private static Ingredient tagIngredient(String id) {
		return Ingredient.of(TagKey.create(Registries.ITEM, ResourceLocation.parse(id)));
	}

	private static ItemStack itemStack(String id, int count) {
		return new ItemStack(item(id), count);
	}

	private static Item item(String id) {
		return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
	}
}
