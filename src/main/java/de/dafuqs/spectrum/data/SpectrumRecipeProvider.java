package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.data.recipe.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;

import java.util.concurrent.*;

public class SpectrumRecipeProvider extends SpectrumRecipeProviderBase {
	private final PackOutput output;
	private final CompletableFuture<HolderLookup.Provider> registries;
	private final SpectrumCookingRecipeProvider cookingRecipes;
	private final SpectrumShapedRecipeProvider shapedRecipes;
	private final SpectrumShapelessRecipeProvider shapelessRecipes;
	private final SpectrumStonecuttingRecipeProvider stonecuttingRecipes;
	private final SpectrumGatedCraftingRecipeProvider gatedCraftingRecipes;

	public SpectrumRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
		this.output = output;
		this.registries = registries;
		cookingRecipes = new SpectrumCookingRecipeProvider(output, registries);
		shapedRecipes = new SpectrumShapedRecipeProvider(output, registries);
		shapelessRecipes = new SpectrumShapelessRecipeProvider(output, registries);
		stonecuttingRecipes = new SpectrumStonecuttingRecipeProvider(output, registries);
		gatedCraftingRecipes = new SpectrumGatedCraftingRecipeProvider(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		cookingRecipes.generateRecipes(output);
		shapedRecipes.generateRecipes(output);
		shapelessRecipes.generateRecipes(output);
		stonecuttingRecipes.generateRecipes(output);
		gatedCraftingRecipes.generateRecipes(output);
	}
}