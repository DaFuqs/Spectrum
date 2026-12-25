package de.dafuqs.spectrum.data.recipe;


import de.dafuqs.spectrum.registries.SpectrumItemTags;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;

import de.dafuqs.spectrum.api.recipe.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.recipe.*;
import de.dafuqs.spectrum.recipe.cinderhearth.*;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumCinderhearthRecipeProvider extends SpectrumRecipeProviderBase {
	private static final ResourceLocation PURE_RESOURCE_ADVANCEMENT = SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE;

	public SpectrumCinderhearthRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateCinderhearthRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generateCinderhearthRecipes(output);
	}

	private static void generateCinderhearthRecipes(RecipeOutput output) {
		pureResource(output, "coal", SpectrumItems.PURE_COAL.get(), Items.COAL, 2);
		pureResource(output, "copper", SpectrumItems.PURE_COPPER.get(), Items.COPPER_INGOT, 2);
		pureResource(output, "diamond", SpectrumItems.PURE_DIAMOND.get(), Items.DIAMOND, 2);
		pureResource(output, "echo", SpectrumItems.PURE_ECHO.get(), Items.ECHO_SHARD, 2, stack(Items.ECHO_SHARD, 1, 0.25F));
		pureResource(output, "emerald", SpectrumItems.PURE_EMERALD.get(), Items.EMERALD, 2);
		pureResource(output, "glowstone", SpectrumItems.PURE_GLOWSTONE.get(), Items.GLOWSTONE_DUST, 4, stack(Items.GLOWSTONE_DUST, 1, 0.5F));
		pureResource(output, "gold", SpectrumItems.PURE_GOLD.get(), Items.GOLD_INGOT, 2);
		pureResource(output, "iron", SpectrumItems.PURE_IRON.get(), Items.IRON_INGOT, 2);
		pureResource(output, "lapis", SpectrumItems.PURE_LAPIS.get(), Items.LAPIS_LAZULI, 4, stack(Items.LAPIS_LAZULI, 1, 0.5F));
		pureResource(output, "netherite_scrap", SpectrumItems.PURE_NETHERITE_SCRAP.get(), Items.NETHERITE_SCRAP, 2);
		pureResource(output, "prismarine", SpectrumItems.PURE_PRISMARINE.get(), Items.PRISMARINE_CRYSTALS, 4, stack(Items.PRISMARINE_CRYSTALS, 2, 0.5F));
		pureResource(output, "quartz", SpectrumItems.PURE_QUARTZ.get(), Items.QUARTZ, 4, stack(Items.QUARTZ, 2, 0.5F));
		pureResource(output, "redstone", SpectrumItems.PURE_REDSTONE.get(), Items.REDSTONE, 4, stack(Items.REDSTONE, 2, 0.5F));

		cinderhearth(output, "aloe_to_slimeball", ingredientItem(SpectrumItems.ALOE_LEAF.get(), 4), 200, 0.1F, SpectrumAdvancements.HIDDEN_COLLECT_ALOE, stack(Items.SLIME_BALL, 1));
		cinderhearth(output, "ash_flakes", ingredientItem(SpectrumBlocks.SLUSH.get()), 20, 0.1F, SpectrumAdvancements.HIDDEN_COLLECT_SLUSH, stack(SpectrumItems.ASH_FLAKES.get(), 2));
		cinderhearth(output, "bone_ash", ingredientItem(SpectrumItems.DRAGONBONE_CHUNK.get()), 6000, 4.0F, SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE, stack(SpectrumItems.BONE_ASH.get(), 45));
		cinderhearth(output, "bone_ash_unsmelting", tag(SpectrumItemTags.SMELTS_TO_BONE_ASH), 600, 0.0F, SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE, stack(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1));
		cinderhearth(output, "jaramel", ingredientItem(SpectrumItems.JADE_JELLY.get()), 100, 0.2F, SpectrumAdvancements.UNLOCKS_FOOD_JARAMEL, stack(SpectrumItems.JARAMEL.get(), 4));
		cinderhearth(output, "mermaids_popcorn", ingredientItem(SpectrumItems.MERMAIDS_GEM.get(), 16), 200, 0.1F, SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM, stack(SpectrumItems.MERMAIDS_POPCORN.get(), 1));

		cinderhearth(output, "vanilla/bread_from_amaranth", ingredientItem(SpectrumItems.AMARANTH_GRAINS.get(), 2), 200, 0.6F, SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL, stack(Items.BREAD, 1));
		cinderhearth(output, "vanilla/brick", ingredientItem(Items.CLAY_BALL), 100, 0.6F, null, stack(Items.BRICK, 2));
		cinderhearth(output, "vanilla/charcoal", tag(ItemTags.LOGS_THAT_BURN), 100, 0.3F, null, stack(Items.CHARCOAL, 2));
		cinderhearth(output, "vanilla/glass", ingredientItem(Items.SAND), 100, 0.2F, null, stack(Items.GLASS, 2));
		cinderhearth(output, "vanilla/sugar_from_fissure_plum", ingredientItem(SpectrumItems.FISSURE_PLUM.get(), 2), 50, 1.0F, SpectrumAdvancements.HIDDEN_COLLECT_FISSURE_PLUM, stack(Items.SUGAR, 3));
		
		cinderhearth(output, "vanilla_ores/coal", tag(ItemTags.COAL_ORES), 100, 0.2F, null, stack(Items.COAL, 4), stack(Items.DIAMOND, 1, 0.02F));
		cinderhearth(output, "vanilla_ores/netherite_scrap", ingredientItem(Items.ANCIENT_DEBRIS), 100, 0.2F, null, stack(Items.NETHERITE_SCRAP, 1), stack(Items.NETHERITE_SCRAP, 1, 0.5F));
		cinderhearth(output, "vanilla_ores/redstone", tag(ItemTags.REDSTONE_ORES), 100, 0.2F, null, stack(Items.REDSTONE, 4), stack(Items.REDSTONE, 1, 0.5F), stack(Items.GLOWSTONE_DUST, 1, 0.1F));
	}

	private static void pureResource(RecipeOutput output, String path, ItemLike ingredient, ItemLike result, int count, StackWithChance... bonusResults) {
		StackWithChance[] results = new StackWithChance[bonusResults.length + 1];
		results[0] = stack(result, count);
		System.arraycopy(bonusResults, 0, results, 1, bonusResults.length);
		cinderhearth(output, "pure_resources/" + path, ingredientItem(ingredient), 200, 0.5F, PURE_RESOURCE_ADVANCEMENT, results);
	}

	private static void cinderhearth(RecipeOutput output, String path, IngredientStack ingredient, int time, float experience, ResourceLocation requiredAdvancement, StackWithChance... results) {
		CinderhearthRecipe recipe = new CinderhearthRecipe("", optionalLocation(requiredAdvancement), Optional.empty(), List.of(), ingredient, time, experience, List.of(results));
		output.accept(ResourceLocation.parse("spectrum:cinderhearth/" + path), recipe, null);
	}

	private static IngredientStack ingredientItem(ItemLike item) {
		return IngredientStack.ofItems(item.asItem());
	}

	private static IngredientStack ingredientItem(ItemLike item, int count) {
		return IngredientStack.ofItems(item.asItem(), count);
	}

	private static IngredientStack tag(TagKey<Item> tag) {
		return IngredientStack.ofTag(tag);
	}

	private static StackWithChance stack(ItemLike item, int count) {
		return stack(item, count, 1.0F);
	}

	private static StackWithChance stack(ItemLike item, int count, float chance) {
		return new StackWithChance(new ItemStack(item, count), chance);
	}

	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}
}