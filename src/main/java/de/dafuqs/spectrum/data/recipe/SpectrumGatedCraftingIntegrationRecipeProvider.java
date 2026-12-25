package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.registries.SpectrumAdvancements;

import com.google.gson.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumGatedCraftingIntegrationRecipeProvider implements DataProvider {
	private static final ResourceLocation REQUIRED_ADVANCEMENT = SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE;
	private final PackOutput.PathProvider pathProvider;

	public SpectrumGatedCraftingIntegrationRecipeProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<CompletableFuture<?>> writes = new ArrayList<>();
		generatePureResourceBlock(output, writes, "pure_certus_quartz", "ae2");
		generatePureResourceBlock(output, writes, "pure_fluix", "ae2");
		generatePureResourceBlock(output, writes, "pure_globette", "gobber2");
		generatePureResourceBlock(output, writes, "pure_globette_end", "gobber2");
		generatePureResourceBlock(output, writes, "pure_globette_nether", "gobber2");
		generatePureResourceBlock(output, writes, "pure_zinc", "create");
		return CompletableFuture.allOf(writes.toArray(CompletableFuture[]::new));
	}

	// TODO: refactor
	private void generatePureResourceBlock(CachedOutput output, List<CompletableFuture<?>> writes, String itemPath, String integrationPack) {
		String itemId = "spectrum:" + itemPath;
		String blockPath = itemPath + "_block";
		String blockId = "spectrum:" + blockPath;

		JsonObject shaped = recipe("spectrum:gated_crafting_shaped", integrationPack);
		shaped.addProperty("group", "compacting");
		shaped.addProperty("required_advancement", REQUIRED_ADVANCEMENT.toString());
		JsonArray pattern = new JsonArray();
		pattern.add("GGG");
		pattern.add("GGG");
		pattern.add("GGG");
		shaped.add("pattern", pattern);
		JsonObject key = new JsonObject();
		key.add("G", itemIngredient(itemId));
		shaped.add("key", key);
		shaped.add("result", result(blockId, 1));
		write(output, writes, "crafting_table/compacting/" + blockPath, shaped);

		JsonObject shapeless = recipe("spectrum:gated_crafting_shapeless", integrationPack);
		shapeless.addProperty("group", "compacting");
		shapeless.addProperty("required_advancement", REQUIRED_ADVANCEMENT.toString());
		JsonArray ingredients = new JsonArray();
		ingredients.add(itemIngredient(blockId));
		shapeless.add("ingredients", ingredients);
		shapeless.add("result", result(itemId, 9));
		write(output, writes, "crafting_table/compacting/" + itemPath + "_from_" + blockPath, shapeless);
	}

	private void write(CachedOutput output, List<CompletableFuture<?>> writes, String path, JsonObject recipe) {
		writes.add(DataProvider.saveStable(output, recipe, pathProvider.json(ResourceLocation.parse("spectrum:" + path))));
	}

	private static JsonObject recipe(String type, String integrationPack) {
		JsonObject recipe = new JsonObject();
		recipe.addProperty("type", type);
		JsonObject condition = new JsonObject();
		condition.addProperty("type", "spectrum:integration_pack_active");
		condition.addProperty("integration_pack", integrationPack);
		JsonArray conditions = new JsonArray();
		conditions.add(condition);
		recipe.add("neoforge:conditions", conditions);
		return recipe;
	}

	private static JsonObject itemIngredient(String itemId) {
		JsonObject ingredient = new JsonObject();
		ingredient.addProperty("item", itemId);
		return ingredient;
	}

	private static JsonObject result(String itemId, int count) {
		JsonObject result = new JsonObject();
		result.addProperty("id", itemId);
		result.addProperty("count", count);
		return result;
	}

	@Override
	public String getName() {
		return "Spectrum Gated Crafting Integration Recipes";
	}
}