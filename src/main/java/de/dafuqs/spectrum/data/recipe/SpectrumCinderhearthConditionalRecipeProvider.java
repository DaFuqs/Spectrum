package de.dafuqs.spectrum.data.recipe;

import com.google.gson.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumCinderhearthConditionalRecipeProvider implements DataProvider {
	private final PackOutput.PathProvider pathProvider;

	public SpectrumCinderhearthConditionalRecipeProvider(PackOutput output) {
		pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
	}

	// TODO: cleanup
	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		JsonObject recipe = new JsonObject();
		recipe.addProperty("type", "spectrum:cinderhearth");
		recipe.addProperty("ingredient", "minecraft:resin_clump");
		JsonObject result = new JsonObject();
		result.addProperty("id", "minecraft:resin_brick");
		result.addProperty("count", 3);
		recipe.add("results", new JsonArray());
		recipe.getAsJsonArray("results").add(result);
		recipe.addProperty("experience", 1.0F);
		recipe.addProperty("time", 20);

		JsonObject itemExists = new JsonObject();
		itemExists.addProperty("type", "neoforge:item_exists");
		itemExists.addProperty("item", "minecraft:resin_clump");
		JsonArray conditions = new JsonArray();
		conditions.add(itemExists);
		recipe.add("neoforge:conditions", conditions);

		return DataProvider.saveStable(output, recipe, pathProvider.json(ResourceLocation.parse("spectrum:cinderhearth/resin_brick")));
	}

	@Override
	public String getName() {
		return "Spectrum Conditional Cinderhearth Recipes";
	}
}