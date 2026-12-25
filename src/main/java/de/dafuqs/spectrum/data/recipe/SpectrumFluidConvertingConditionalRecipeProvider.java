package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.registries.SpectrumAdvancements;

import com.google.gson.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumFluidConvertingConditionalRecipeProvider implements DataProvider {
	private final PackOutput.PathProvider pathProvider;

	public SpectrumFluidConvertingConditionalRecipeProvider(PackOutput output) {
		pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<CompletableFuture<?>> writes = new ArrayList<>();
		writeItemExists(output, writes, "liquid_crystal_converting/resin_clump_from_heart", "minecraft:creaking_heart", 6);
		writeItemExists(output, writes, "liquid_crystal_converting/resin_clump_from_log", "minecraft:pale_oak_log", 1);

		writeModLoaded(output, writes, "mod_integration/create/liquid_crystal_converting/purify_crushed_copper", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "create:crushed_raw_copper", "minecraft:clay_ball", 1, "create");
		writeModLoaded(output, writes, "mod_integration/create/liquid_crystal_converting/purify_crushed_gold", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "create:crushed_raw_gold", "minecraft:quartz", 1, "create");
		writeModLoaded(output, writes, "mod_integration/create/liquid_crystal_converting/purify_crushed_iron", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "create:crushed_raw_iron", "minecraft:redstone", 1, "create");
		writeModLoaded(output, writes, "mod_integration/create/liquid_crystal_converting/purify_crushed_zinc", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "create:crushed_raw_zinc", "minecraft:gunpowder", 1, "create");
		writeModLoaded(output, writes, "mod_integration/create/liquid_crystal_converting/purify_rose_quartz", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "create:rose_quartz", "create:polished_rose_quartz", 1, "create");

		writeModLoaded(output, writes, "mod_integration/spelunkery/liquid_crystal_converting/crystallize_salt", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "spelunkery:salt", "spelunkery:rock_salt", 1, "spelunkery");
		writeModLoaded(output, writes, "mod_integration/spelunkery/liquid_crystal_converting/purify_cinnabar", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "spelunkery:rough_cinnabar", "spelunkery:cinnabar", 1, "spelunkery");
		writeModLoaded(output, writes, "mod_integration/spelunkery/liquid_crystal_converting/purify_diamond", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "spelunkery:rough_diamond", "minecraft:diamond", 1, "spelunkery");
		writeModLoaded(output, writes, "mod_integration/spelunkery/liquid_crystal_converting/purify_emerald", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "spelunkery:rough_emerald", "minecraft:emerald", 1, "spelunkery");
		writeModLoaded(output, writes, "mod_integration/spelunkery/liquid_crystal_converting/purify_lazurite", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "spelunkery:rough_lazurite", "minecraft:lapis_lazuli", 1, "spelunkery");

		writeModLoaded(output, writes, "mod_integration/the_grande_spectacular_mod_compat_double_feature/malum_create/liquid_crystal_converting/purify_crushed_brilliance", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "malum:crushed_brilliance", "create:experience_nugget", 2, "malum", "create");
		writeModLoaded(output, writes, "mod_integration/the_grande_spectacular_mod_compat_double_feature/malum_create/liquid_crystal_converting/purify_crushed_soulstone", "spectrum:liquid_crystal_converting", SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL, "malum:crushed_soulstone", "malum:hex_ash", 1, "malum", "create");

		writeModLoaded(output, writes, "mod_integration/neepmeat/midnight_solution_converting/rusted_bars", "spectrum:midnight_solution_converting", null, "minecraft:iron_bars", "neepmeat:rusted_bars", 1, "neepmeat");
		writeModLoaded(output, writes, "mod_integration/neepmeat/midnight_solution_converting/rusty_metal", "spectrum:midnight_solution_converting", null, "neepmeat:polished_metal", "neepmeat:rusty_metal", 1, "neepmeat");
		return CompletableFuture.allOf(writes.toArray(CompletableFuture[]::new));
	}

	private void writeItemExists(CachedOutput output, List<CompletableFuture<?>> writes, String path, String ingredientItem, int resultCount) {
		JsonObject recipe = recipe("spectrum:liquid_crystal_converting", null, ingredientItem, "minecraft:resin_clump", resultCount);
		JsonObject itemExists = new JsonObject();
		itemExists.addProperty("type", "neoforge:item_exists");
		itemExists.addProperty("item", "minecraft:resin_clump");
		JsonArray conditions = new JsonArray();
		conditions.add(itemExists);
		recipe.add("neoforge:conditions", conditions);
		write(output, writes, path, recipe);
	}

	private void writeModLoaded(CachedOutput output, List<CompletableFuture<?>> writes, String path, String recipeType, ResourceLocation requiredAdvancement, String ingredientItem, String resultItem, int resultCount, String... modIds) {
		JsonObject recipe = recipe(recipeType, requiredAdvancement, ingredientItem, resultItem, resultCount);
		JsonArray conditions = new JsonArray();
		for (String modId : modIds) {
			JsonObject modLoaded = new JsonObject();
			modLoaded.addProperty("type", "neoforge:mod_loaded");
			modLoaded.addProperty("modid", modId);
			conditions.add(modLoaded);
		}
		recipe.add("neoforge:conditions", conditions);
		write(output, writes, path, recipe);
	}

	private void write(CachedOutput output, List<CompletableFuture<?>> writes, String path, JsonObject recipe) {
		ResourceLocation id = ResourceLocation.parse("spectrum:" + path);
		writes.add(DataProvider.saveStable(output, recipe, pathProvider.json(id)));
	}

	private static JsonObject recipe(String type, ResourceLocation requiredAdvancement, String ingredientItem, String resultItem, int resultCount) {
		JsonObject recipe = new JsonObject();
		recipe.addProperty("type", type);
		if (requiredAdvancement != null) {
			recipe.addProperty("required_advancement", requiredAdvancement.toString());
		}
		JsonObject ingredient = new JsonObject();
		ingredient.addProperty("item", ingredientItem);
		JsonArray ingredients = new JsonArray();
		ingredients.add(ingredient);
		recipe.add("ingredient", ingredients);

		JsonObject result = new JsonObject();
		result.addProperty("id", resultItem);
		result.addProperty("count", resultCount);
		recipe.add("result", result);
		return recipe;
	}

	@Override
	public String getName() {
		return "Spectrum Conditional Fluid Converting Recipes";
	}
}