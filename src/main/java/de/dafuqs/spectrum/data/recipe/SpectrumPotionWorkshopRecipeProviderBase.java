package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.registries.SpectrumAdvancements;

import de.dafuqs.spectrum.api.recipe.*;
import de.dafuqs.spectrum.data.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.item.crafting.*;

import java.util.*;
import java.util.concurrent.*;

abstract class SpectrumPotionWorkshopRecipeProviderBase extends SpectrumRecipeProviderBase {
	protected SpectrumPotionWorkshopRecipeProviderBase(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	protected static IngredientStack ingredient(TagKey<Item> itemTag) {
		return IngredientStack.ofTag(itemTag);
	}

	protected static IngredientStack ingredient(TagKey<Item> itemTag, int count) {
		return IngredientStack.ofTag(itemTag, count);
	}

	protected static IngredientStack ingredient(ItemLike item) {
		return IngredientStack.ofItems(item.asItem());
	}

	protected static IngredientStack ingredient(ItemLike item, int count) {
		return IngredientStack.ofItems(item.asItem(), count);
	}

	protected static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}

	protected static void save(RecipeOutput output, String recipeType, String path, Recipe<?> recipe) {
		output.accept(ResourceLocation.fromNamespaceAndPath("spectrum", "potion_workshop_" + recipeType + "/" + path), recipe, null);
	}
}