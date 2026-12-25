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
	private final SpectrumAnvilCrushingRecipeProvider anvilCrushingRecipes;
	private final SpectrumFluidConvertingRecipeProvider fluidConvertingRecipes;
	private final SpectrumInkConvertingRecipeProvider inkConvertingRecipes;
	private final SpectrumPrimordialFireBurningRecipeProvider primordialFireBurningRecipes;
	private final SpectrumPotionWorkshopReactingRecipeProvider potionWorkshopReactingRecipes;
	private final SpectrumPotionWorkshopBrewingRecipeProvider potionWorkshopBrewingRecipes;
	private final SpectrumPotionWorkshopCraftingRecipeProvider potionWorkshopCraftingRecipes;
	private final SpectrumFusionShrineRecipeProvider fusionShrineRecipes;
	private final SpectrumCrystallarieumRecipeProvider crystallarieumRecipes;
	private final SpectrumCinderhearthRecipeProvider cinderhearthRecipes;
	private final SpectrumEnchanterRecipeProvider enchanterRecipes;
	private final SpectrumTitrationBarrelRecipeProvider titrationBarrelRecipes;
	private final SpectrumPedestalRecipeProvider pedestalRecipes;

	public SpectrumRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
		this.output = output;
		this.registries = registries;
		cookingRecipes = new SpectrumCookingRecipeProvider(output, registries);
		shapedRecipes = new SpectrumShapedRecipeProvider(output, registries);
		shapelessRecipes = new SpectrumShapelessRecipeProvider(output, registries);
		stonecuttingRecipes = new SpectrumStonecuttingRecipeProvider(output, registries);
		gatedCraftingRecipes = new SpectrumGatedCraftingRecipeProvider(output, registries);
		anvilCrushingRecipes = new SpectrumAnvilCrushingRecipeProvider(output, registries);
		fluidConvertingRecipes = new SpectrumFluidConvertingRecipeProvider(output, registries);
		inkConvertingRecipes = new SpectrumInkConvertingRecipeProvider(output, registries);
		primordialFireBurningRecipes = new SpectrumPrimordialFireBurningRecipeProvider(output, registries);
		potionWorkshopReactingRecipes = new SpectrumPotionWorkshopReactingRecipeProvider(output, registries);
		potionWorkshopBrewingRecipes = new SpectrumPotionWorkshopBrewingRecipeProvider(output, registries);
		potionWorkshopCraftingRecipes = new SpectrumPotionWorkshopCraftingRecipeProvider(output, registries);
		fusionShrineRecipes = new SpectrumFusionShrineRecipeProvider(output, registries);
		crystallarieumRecipes = new SpectrumCrystallarieumRecipeProvider(output, registries);
		cinderhearthRecipes = new SpectrumCinderhearthRecipeProvider(output, registries);
		enchanterRecipes = new SpectrumEnchanterRecipeProvider(output, registries);
		titrationBarrelRecipes = new SpectrumTitrationBarrelRecipeProvider(output, registries);
		pedestalRecipes = new SpectrumPedestalRecipeProvider(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		cookingRecipes.generateRecipes(output);
		shapedRecipes.generateRecipes(output);
		shapelessRecipes.generateRecipes(output);
		stonecuttingRecipes.generateRecipes(output);
		gatedCraftingRecipes.generateRecipes(output);
		anvilCrushingRecipes.generateRecipes(output);
		fluidConvertingRecipes.generateRecipes(output);
		inkConvertingRecipes.generateRecipes(output);
		primordialFireBurningRecipes.generateRecipes(output);
		potionWorkshopReactingRecipes.generateRecipes(output);
		potionWorkshopBrewingRecipes.generateRecipes(output);
		potionWorkshopCraftingRecipes.generateRecipes(output);
		fusionShrineRecipes.generateRecipes(output);
		crystallarieumRecipes.generateRecipes(output);
		cinderhearthRecipes.generateRecipes(output);
		enchanterRecipes.generateRecipes(output);
		titrationBarrelRecipes.generateRecipes(output);
		pedestalRecipes.generateRecipes(output);
		SpectrumSpiritInstillerRecipeProvider.generateRecipes(output);
	}
}