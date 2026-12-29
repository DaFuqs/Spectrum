package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.items.*;
import de.dafuqs.spectrum.recipe.primordial_fire_burning.*;
import de.dafuqs.spectrum.registries.*;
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

public class SpectrumPrimordialFireBurningRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumPrimordialFireBurningRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generatePrimordialFireBurningRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generatePrimordialFireBurningRecipes(output);
	}

	private static void generatePrimordialFireBurningRecipes(RecipeOutput output) {
		for (InkColor color : SpectrumInkConvertingRecipeProvider.orderedColors()) {
			String colorName = color.getID().getPath();
			ResourceLocation requiredAdvancement = SpectrumAdvancements.hiddenCollectPigment(colorName);
			TagKey<Item> logs = coloredLogs(color);
			Item pigment = PigmentItem.byColor(color);
			add(output, "colored_wood/" + colorName, new PrimordialFireBurningRecipe("", Optional.of(requiredAdvancement), Optional.empty(), List.of(), Ingredient.of(logs), new ItemStack(pigment, 3)));
		}

		add(output, "campfire_unsouling", new PrimordialFireBurningRecipe("", Optional.empty(), Optional.empty(), List.of(), Ingredient.of(Items.SOUL_CAMPFIRE), new ItemStack(Items.CAMPFIRE)));
		add(output, "primordial_torch", new PrimordialFireBurningRecipe("", Optional.empty(), Optional.of(SpectrumAdvancements.HIDDEN_COLLECT_PRIMORDIAL_TORCH), List.of(), Ingredient.of(Items.TORCH), new ItemStack(SpectrumBlocks.PRIMORDIAL_TORCH.get())));
		add(output, "soul_lantern_unsouling", new PrimordialFireBurningRecipe("", Optional.empty(), Optional.empty(), List.of(), Ingredient.of(Items.SOUL_LANTERN), new ItemStack(Items.LANTERN)));
		add(output, "soul_sand_unsouling", new PrimordialFireBurningRecipe("", Optional.empty(), Optional.empty(), List.of(), Ingredient.of(Items.SOUL_SAND), new ItemStack(Items.SAND)));
		add(output, "soul_soil_unsouling", new PrimordialFireBurningRecipe("", Optional.empty(), Optional.empty(), List.of(), Ingredient.of(Items.SOUL_SOIL), new ItemStack(Items.DIRT)));
		add(output, "torch_unsouling", new PrimordialFireBurningRecipe("", Optional.empty(), Optional.empty(), List.of(), Ingredient.of(Items.SOUL_TORCH), new ItemStack(Items.TORCH)));
		add(output, "vegetal", new PrimordialFireBurningRecipe("", Optional.of(SpectrumAdvancements.ROOT_COLLECT_VEGETAL), Optional.empty(), List.of(), Ingredient.of(SpectrumBlocks.VEGETAL_BLOCK.get()), new ItemStack(Items.SLIME_BLOCK)));
	}

	private static TagKey<Item> coloredLogs(InkColor color) {
		return switch (color.getID().getPath()) {
			case "black" -> SpectrumItemTags.BLACK_LOGS;
			case "blue" -> SpectrumItemTags.BLUE_LOGS;
			case "brown" -> SpectrumItemTags.BROWN_LOGS;
			case "cyan" -> SpectrumItemTags.CYAN_LOGS;
			case "gray" -> SpectrumItemTags.GRAY_LOGS;
			case "green" -> SpectrumItemTags.GREEN_LOGS;
			case "light_blue" -> SpectrumItemTags.LIGHT_BLUE_LOGS;
			case "light_gray" -> SpectrumItemTags.LIGHT_GRAY_LOGS;
			case "lime" -> SpectrumItemTags.LIME_LOGS;
			case "magenta" -> SpectrumItemTags.MAGENTA_LOGS;
			case "orange" -> SpectrumItemTags.ORANGE_LOGS;
			case "pink" -> SpectrumItemTags.PINK_LOGS;
			case "purple" -> SpectrumItemTags.PURPLE_LOGS;
			case "red" -> SpectrumItemTags.RED_LOGS;
			case "white" -> SpectrumItemTags.WHITE_LOGS;
			case "yellow" -> SpectrumItemTags.YELLOW_LOGS;
			default -> throw new IllegalArgumentException("No colored log tag for " + color);
		};
	}

	private static void add(RecipeOutput output, String path, PrimordialFireBurningRecipe recipe) {
		output.accept(SpectrumCommon.locate("primordial_fire_burning/" + path), recipe, null);
	}

	private static Item item(String id) {
		return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
	}
}