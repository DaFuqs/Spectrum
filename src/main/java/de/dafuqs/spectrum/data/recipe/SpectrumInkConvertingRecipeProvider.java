package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.blocks.decoration.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.items.*;
import de.dafuqs.spectrum.recipe.color_picker.*;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumInkConvertingRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumInkConvertingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateInkConvertingRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generateInkConvertingRecipes(output);
	}

	private static void generateInkConvertingRecipes(RecipeOutput output) {
		for (InkColor color : orderedColors()) {
			String colorName = color.getID().getPath();
			ResourceLocation requiredAdvancement = SpectrumAdvancements.hiddenCollectPigment(colorName);
			
			add(output, "dye/" + colorName, DyeItem.byColor(color.getDyeColor().get()), color, 5, requiredAdvancement);
			add(output, "pigment/" + colorName, PigmentItem.byColor(color), color, 100, requiredAdvancement);
			add(output, "pigment_blocks/" + colorName, PigmentBlock.byColor(color).asItem(), color, 900, requiredAdvancement);
		}
	}

	static List<InkColor> orderedColors() {
		List<InkColor> colors = new ArrayList<>();
		InkColors.ordered().forEach(colors::add);
		if (colors.isEmpty()) {
			return List.of(
					InkColors.CYAN, InkColors.LIGHT_BLUE, InkColors.BLUE, InkColors.PURPLE,
					InkColors.MAGENTA, InkColors.PINK, InkColors.RED, InkColors.ORANGE,
					InkColors.YELLOW, InkColors.LIME, InkColors.GREEN, InkColors.BROWN,
					InkColors.BLACK, InkColors.GRAY, InkColors.LIGHT_GRAY, InkColors.WHITE
			);
		}
		return List.copyOf(colors);
	}

	private static void add(RecipeOutput output, String path, Item item, InkColor color, long amount, ResourceLocation requiredAdvancement) {
		InkConvertingRecipe recipe = new InkConvertingRecipe(
				"", Optional.of(requiredAdvancement), Optional.empty(), List.of(),
				Ingredient.of(item), color, amount
		);
		output.accept(ResourceLocation.parse("spectrum:ink_converting/" + path), recipe, null);
	}

	private static Item item(String id) {
		return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
	}
}