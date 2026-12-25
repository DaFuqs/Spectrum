package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.registries.SpectrumAdvancements;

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
			new BumblezoneEssence(InkColors.LIGHT_BLUE, "calming", SpectrumAdvancements.MOD_INTEGRATION_THE_BUMBLEZONE_LIGHT_BLUE_CALMING),
			new BumblezoneEssence(InkColors.LIME, "life", SpectrumAdvancements.MOD_INTEGRATION_THE_BUMBLEZONE_LIME_LIFE),
			new BumblezoneEssence(InkColors.PURPLE, "knowing", SpectrumAdvancements.MOD_INTEGRATION_THE_BUMBLEZONE_PURPLE_KNOWING),
			new BumblezoneEssence(InkColors.RED, "raging", SpectrumAdvancements.MOD_INTEGRATION_THE_BUMBLEZONE_RED_RAGING),
			new BumblezoneEssence(InkColors.WHITE, "continuity", SpectrumAdvancements.MOD_INTEGRATION_THE_BUMBLEZONE_WHITE_CONTINUITY),
			new BumblezoneEssence(InkColors.YELLOW, "radiance", SpectrumAdvancements.MOD_INTEGRATION_THE_BUMBLEZONE_YELLOW_RADIANCE)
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
			ResourceLocation advancement = SpectrumAdvancements.hiddenCollectPigment(colorName);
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
						"colorfulazaleas:" + name, color, variant.amount(), SpectrumAdvancements.MIDGAME, "colorfulazaleas");
			}
		}
	}

	private void generateBumblezoneRecipes(CachedOutput output, List<CompletableFuture<?>> writes) {
		for (BumblezoneEssence essence : BUMBLEZONE_ESSENCES) {
			String colorName = essence.color().getID().getPath();
			writeRecipe(output, writes, "mod_integration/the_bumblezone/ink_converting/from_" + colorName + "_essence", null,
					"the_bumblezone:essence_" + essence.essence(), essence.color(), 25000,
					essence.advancement(), "the_bumblezone");
		}
	}

	// TODO: refactor
	private void writeRecipe(CachedOutput output, List<CompletableFuture<?>> writes, String path, String group, String ingredient,
							 InkColor color, long amount, ResourceLocation requiredAdvancement, String modId) {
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
		recipe.addProperty("required_advancement", requiredAdvancement.toString());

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

	private record BumblezoneEssence(InkColor color, String essence, ResourceLocation advancement) {}
}