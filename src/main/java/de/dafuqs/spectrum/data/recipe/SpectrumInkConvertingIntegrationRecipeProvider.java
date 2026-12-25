package de.dafuqs.spectrum.data.recipe;

import com.google.gson.*;
import de.dafuqs.spectrum.api.ink.color.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumInkConvertingIntegrationRecipeProvider implements DataProvider {
	private static final List<InkColor> COLORFUL_AZALEA_COLORS = List.of(
			InkColors.BLUE, InkColors.ORANGE, InkColors.PINK, InkColors.PURPLE,
			InkColors.RED, InkColors.WHITE, InkColors.YELLOW
	);
	private static final List<AzaleaVariant> AZALEA_VARIANTS = List.of(
			new AzaleaVariant("azalea_leaves", 50),
			new AzaleaVariant("blooming_azalea_leaves", 25),
			new AzaleaVariant("drooping_azalea_leaves", 10),
			new AzaleaVariant("flowering_azalea_leaves", 10)
	);
	private static final List<BumblezoneEssence> BUMBLEZONE_ESSENCES = List.of(
			new BumblezoneEssence(InkColors.LIGHT_BLUE, "calming"),
			new BumblezoneEssence(InkColors.LIME, "life"),
			new BumblezoneEssence(InkColors.PURPLE, "knowing"),
			new BumblezoneEssence(InkColors.RED, "raging"),
			new BumblezoneEssence(InkColors.WHITE, "continuity"),
			new BumblezoneEssence(InkColors.YELLOW, "radiance")
	);

	private final PackOutput.PathProvider pathProvider;

	public SpectrumInkConvertingIntegrationRecipeProvider(PackOutput output) {
		pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "recipe");
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<CompletableFuture<?>> writes = new ArrayList<>();
		generateBotaniaRecipes(output, writes);
		generateColorfulAzaleaRecipes(output, writes);
		generateBumblezoneRecipes(output, writes);
		return CompletableFuture.allOf(writes.toArray(CompletableFuture[]::new));
	}

	private void generateBotaniaRecipes(CachedOutput output, List<CompletableFuture<?>> writes) {
		for (InkColor color : SpectrumInkConvertingRecipeProvider.orderedColors()) {
			String colorName = color.getID().getPath();
			String advancement = "spectrum:hidden/collect_pigment/" + colorName;
			writeRecipe(output, writes, "mod_integration/botania/ink_converting/from_" + colorName + "_petal", null,
					"botania:" + colorName + "_mystical_petal", color, 25, advancement, "botania");
			writeRecipe(output, writes, "mod_integration/botania/ink_converting/from_" + colorName + "_petal_block", null,
					"botania:" + colorName + "_petal_block", color, 225, advancement, "botania");
		}
	}

	private void generateColorfulAzaleaRecipes(CachedOutput output, List<CompletableFuture<?>> writes) {
		for (InkColor color : COLORFUL_AZALEA_COLORS) {
			String colorName = color.getID().getPath();
			for (AzaleaVariant variant : AZALEA_VARIANTS) {
				String name = colorName + "_" + variant.name();
				writeRecipe(output, writes, "mod_integration/colorfulazaleas/ink_converting/" + name, "colorful_azaleas_ink",
						"colorfulazaleas:" + name, color, variant.amount(), "spectrum:midgame/spectrum_midgame", "colorfulazaleas");
			}
		}
	}

	private void generateBumblezoneRecipes(CachedOutput output, List<CompletableFuture<?>> writes) {
		for (BumblezoneEssence essence : BUMBLEZONE_ESSENCES) {
			String colorName = essence.color().getID().getPath();
			writeRecipe(output, writes, "mod_integration/the_bumblezone/ink_converting/from_" + colorName + "_essence", null,
					"the_bumblezone:essence_" + essence.essence(), essence.color(), 25000,
					"spectrum:mod_integration/the_bumblezone/" + colorName + "_" + essence.essence(), "the_bumblezone");
		}
	}

	private void writeRecipe(CachedOutput output, List<CompletableFuture<?>> writes, String path, String group, String ingredient,
							 InkColor color, long amount, String requiredAdvancement, String modId) {
		JsonObject recipe = new JsonObject();
		recipe.addProperty("type", "spectrum:ink_converting");
		if (group != null) {
			recipe.addProperty("group", group);
		}
		JsonObject ingredientJson = new JsonObject();
		ingredientJson.addProperty("item", ingredient);
		recipe.add("ingredient", ingredientJson);
		recipe.addProperty("ink_color", color.getID().toString());
		recipe.addProperty("amount", amount);
		recipe.addProperty("required_advancement", requiredAdvancement);

		JsonObject modLoaded = new JsonObject();
		modLoaded.addProperty("type", "neoforge:mod_loaded");
		modLoaded.addProperty("modid", modId);
		JsonArray conditions = new JsonArray();
		conditions.add(modLoaded);
		recipe.add("neoforge:conditions", conditions);

		writes.add(DataProvider.saveStable(output, recipe, pathProvider.json(ResourceLocation.parse("spectrum:" + path))));
	}

	@Override
	public String getName() {
		return "Spectrum Ink Converting Integration Recipes";
	}

	private record AzaleaVariant(String name, int amount) {}

	private record BumblezoneEssence(InkColor color, String essence) {}
}