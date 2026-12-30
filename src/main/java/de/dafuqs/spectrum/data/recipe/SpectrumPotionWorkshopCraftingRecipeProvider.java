package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.api.predicate.item.*;
import de.dafuqs.spectrum.api.recipe.*;
import de.dafuqs.spectrum.components.*;
import de.dafuqs.spectrum.recipe.potion_workshop.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.item.crafting.*;
import net.neoforged.neoforge.common.Tags;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumPotionWorkshopCraftingRecipeProvider extends SpectrumPotionWorkshopRecipeProviderBase {
	private static final ResourceLocation TEA_MILK_ADVANCEMENT = SpectrumAdvancements.MIDGAME_DRINK_TEA_WITH_MILK;

	public SpectrumPotionWorkshopCraftingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generatePotionWorkshopCraftingRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generatePotionWorkshopCraftingRecipes(output);
	}

	private static void generatePotionWorkshopCraftingRecipes(RecipeOutput output) {
		tea(output, "azalea_tea", "azalea_tea", 9997393, ingredient(Items.FLOWERING_AZALEA), ingredient(SpectrumItems.NIGHTDEW_SPROUT.get()), SpectrumItems.AZALEA_TEA.get(), SpectrumAdvancements.UNLOCKS_FOOD_AZALEA_TEA);
		crafting("bloodboil_syrup", SpectrumItems.BLOODBOIL_SYRUP.get(), 9568256)
				.ingredients(ingredient(SpectrumItems.BLOOD_ORCHID_PETAL.get()), ingredient(SpectrumItems.QUITOXIC_POWDER.get()), ingredient(Items.SUGAR))
				.requiredAdvancement(SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL).save(output);
		crafting("bone_meal", Items.BONE_MEAL, 15852761)
				.baseIngredient(SpectrumItems.VEGETAL.get()).consumeBaseIngredient(false)
				.ingredients(ingredient(SpectrumItems.ASH_FLAKES.get(), 2), ingredient(SpectrumItems.FISSURE_PLUM.get()), ingredient(SpectrumItems.MILKY_RESIN.get()))
				.resultCount(24).requiredAdvancement(SpectrumAdvancements.UNLOCKS_RESOURCES_FERTILIZER).save(output);
		tea(output, "demon_tea", "demon_tea", 10027008, ingredient(SpectrumItems.JADE_VINE_PETALS.get()), ingredient(SpectrumItems.BLOODBOIL_SYRUP.get()), SpectrumItems.DEMON_TEA.get(), SpectrumAdvancements.UNLOCKS_FOOD_DEMON_TEA);
		crafting("dragon_breath", Items.DRAGON_BREATH, 13333666)
				.baseIngredient(Items.GLASS_BOTTLE, 3).requiredExperience(300)
				.ingredients(knowledgeGem(300), ingredient(Items.POPPED_CHORUS_FRUIT), ingredient(SpectrumItems.RAW_BLOODSTONE.get()))
				.resultCount(3).requiredAdvancement(SpectrumAdvancements.UNLOCKS_ITEMS_DRAGON_BREATH).save(output);
		crafting("dragonrot_bucket", SpectrumItems.DRAGONROT_BUCKET.get(), 14907183)
				.baseIngredient(Items.BUCKET).ingredients(ingredient(SpectrumItems.LIGHT_GRAY_PIGMENT.get()), ingredient(SpectrumItems.GRAY_PIGMENT.get()), ingredient(SpectrumItems.BONE_ASH.get()))
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_BLOCKS_DRAGONROT_BUCKET).save(output);
		crafting("experience_bottle", Items.EXPERIENCE_BOTTLE, 11665152)
				.baseIngredient(Items.GLASS_BOTTLE).requiredExperience(10)
				.ingredients(knowledgeGem(10), ingredient(SpectrumItems.PURPLE_PIGMENT.get()), ingredient(SpectrumItems.LIME_PIGMENT.get()))
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_ITEMS_EXPERIENCE_BOTTLE).save(output);
		tea(output, "glistering_jelly_tea", "glistering_jelly_tea", 13803816, ingredient(SpectrumItems.JADE_JELLY.get()), ingredient(Items.GLISTERING_MELON_SLICE), SpectrumItems.GLISTERING_JELLY_TEA.get(), SpectrumAdvancements.UNLOCKS_FOOD_GLISTERING_JELLY_TEA);
		tea(output, "golden_bristle_tea", "deserts", 15853164, ingredient(SpectrumItems.SAWBLADE_HOLLY_BERRY.get()), ingredient(Tags.Items.DRINKS_HONEY), SpectrumItems.GOLDEN_BRISTLE_TEA.get(), SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK);
		crafting("honey_bottle", Items.HONEY_BOTTLE, 16697227)
				.ingredients(ingredient(Items.HONEYCOMB), ingredient(SpectrumItems.ORANGE_PIGMENT.get()), ingredient(SpectrumItems.GREEN_PIGMENT.get())).save(output);
		crafting("hot_chocolate", SpectrumItems.HOT_CHOCOLATE.get(), 9128969)
				.ingredients(ingredient(Tags.Items.DRINKS_MILK), ingredient(SpectrumItems.FRESH_CHOCOLATE.get())).save(output);
		crafting("junket", SpectrumItems.JUNKET.get(), 16754073)
				.group("deserts").baseIngredient(SpectrumItems.PEACH_JAM.get())
				.ingredients(ingredient(SpectrumItems.CLOTTED_CREAM.get()), ingredient(SpectrumItems.JADE_VINE_PETALS.get()), ingredient(SpectrumItems.JADEITE_PETALS.get()))
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK).save(output);
		crafting("karak_chai", SpectrumItems.KARAK_CHAI.get(), 16758914)
				.baseIngredient(Items.GLASS_BOTTLE, 2)
				.ingredients(ingredient(SpectrumItems.MILKY_RESIN.get()), ingredient(SpectrumItems.NIGHTDEW_SPROUT.get()), ingredient(Items.BEETROOT_SEEDS))
				.resultCount(2).requiredAdvancement(SpectrumAdvancements.UNLOCKS_FOOD_KARAK_CHAI).save(output);
		crafting("lava_bucket", Items.LAVA_BUCKET, 13387304)
				.baseIngredient(SpectrumBlocks.WET_LAVA_SPONGE.get()).consumeBaseIngredient(false)
				.ingredients(ingredient(Items.BUCKET), ingredient(Items.MAGMA_BLOCK), ingredient(SpectrumItems.ORANGE_PIGMENT.get()))
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE).save(output);
		crafting("liquid_crystal_bucket", SpectrumItems.LIQUID_CRYSTAL_BUCKET.get(), 16288684)
				.baseIngredient(Items.BUCKET).ingredients(ingredient(SpectrumItems.PINK_PIGMENT.get()), ingredient(SpectrumItems.YELLOW_PIGMENT.get()), ingredient(SpectrumItems.SHIMMERSTONE_GEM.get()))
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL).save(output);
		crafting("midnight_solution_bucket", SpectrumItems.MIDNIGHT_SOLUTION_BUCKET.get(), 526373)
				.baseIngredient(Items.BUCKET).ingredients(ingredient(SpectrumItems.MIDNIGHT_CHIP.get()), ingredient(SpectrumItems.QUITOXIC_POWDER.get()), ingredient(SpectrumItems.BLACK_PIGMENT.get()))
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_BLOCKS_MIDNIGHT_SOLUTION).save(output);
		crafting("milk_bucket", Items.MILK_BUCKET, 16774110)
				.baseIngredient(Items.BUCKET).ingredients(ingredient(SpectrumItems.MILKY_RESIN.get()))
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_MILKY_RESIN).save(output);
		tea(output, "restoration_tea", "restoration_tea", 5807774, ingredient(SpectrumItems.JADE_VINE_PETALS.get()), ingredient(Items.COCOA_BEANS), SpectrumItems.RESTORATION_TEA.get(), SpectrumAdvancements.UNLOCKS_FOOD_RESTORATION_TEA);
		crafting("peach_cream", SpectrumItems.PEACH_CREAM.get(), 16754073)
				.group("deserts").ingredients(ingredient(SpectrumItems.CLOTTED_CREAM.get()), ingredient(SpectrumItems.GLASS_PEACH.get()), ingredient(SpectrumItems.MYCEYLON.get()))
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK).save(output);
		crafting("powder_snow_bucket", Items.POWDER_SNOW_BUCKET, 14217456)
				.baseIngredient(Items.BUCKET).ingredients(ingredient(Items.SNOW_BLOCK), ingredient(SpectrumItems.CYAN_PIGMENT.get())).save(output);
		crafting("rabbit_hide", Items.RABBIT_HIDE, 11783485)
				.baseIngredient(Items.ROTTEN_FLESH).ingredients(ingredient(SpectrumItems.VEGETAL.get()), ingredient(SpectrumBlocks.CLOVER.get()), ingredient(ItemTags.FLOWERS))
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_RESOURCES_RABBIT_HIDE).save(output);
		crafting("sedatives", SpectrumItems.SEDATIVES.get(), 9753087)
				.group("deserts").baseIngredient(SpectrumBlocks.JADEITE_LOTUS_FLOWER.get()).consumeBaseIngredient(false)
				.ingredients(ingredient(SpectrumItems.ALOE_LEAF.get()), ingredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 2), ingredient(SpectrumItems.NIGHTDEW_SPROUT.get()))
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK).save(output);
		crafting("water_bucket", Items.WATER_BUCKET, 5025008)
				.baseIngredient(Items.BUCKET).ingredients(ingredient(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 4), IngredientStack.EMPTY, IngredientStack.EMPTY)
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE).save(output);
	}

	private static void tea(RecipeOutput output, String name, String group, int color, IngredientStack ingredient1, IngredientStack ingredient2, ItemLike result, ResourceLocation requiredAdvancement) {
		crafting(name, result, color).group(group).ingredients(ingredient1, ingredient2)
				.requiredAdvancement(requiredAdvancement).save(output);
		crafting(name + "_milk", result, color).group(group).ingredients(ingredient1, ingredient2, ingredient(Tags.Items.DRINKS_MILK))
				.requiredAdvancement(requiredAdvancement).revealSecretAdvancement(TEA_MILK_ADVANCEMENT).withMilk().save(output);
	}

	private static CraftingRecipeBuilder crafting(String path, ItemLike result, int color) {
		return new CraftingRecipeBuilder(path, result, color);
	}

	private static IngredientStack knowledgeGem(int experience) {
		return new IngredientStack(
				Ingredient.of(SpectrumItems.KNOWLEDGE_GEM.get()), DataComponentPredicate.EMPTY,
				Map.<ItemSubPredicate.Type<?>, ItemSubPredicate>of(
						SpectrumItemSubPredicateTypes.STORED_EXPERIENCE, new StoredExperiencePredicate(MinMaxBounds.Ints.atLeast(experience))
				),
				DataComponentPatch.builder().set(SpectrumDataComponentTypes.STORED_EXPERIENCE.get(), experience).build(), 1
		);
	}

	private static class CraftingRecipeBuilder {
		private final String path;
		private final ItemLike result;
		private final int color;
		private String group = "";
		private ResourceLocation requiredAdvancement;
		private ResourceLocation revealSecretAdvancement;
		private IngredientStack baseIngredient = ingredient(Items.GLASS_BOTTLE);
		private boolean consumeBaseIngredient = true;
		private int requiredExperience;
		private int time = 200;
		private IngredientStack ingredient1 = IngredientStack.EMPTY;
		private IngredientStack ingredient2 = IngredientStack.EMPTY;
		private IngredientStack ingredient3 = IngredientStack.EMPTY;
		private int resultCount = 1;
		private boolean withMilk;

		private CraftingRecipeBuilder(String path, ItemLike result, int color) {
			this.path = path;
			this.result = result;
			this.color = color;
		}

		private CraftingRecipeBuilder group(String group) {
			this.group = group;
			return this;
		}

		private CraftingRecipeBuilder baseIngredient(ItemLike item) {
			return baseIngredient(item, 1);
		}

		private CraftingRecipeBuilder baseIngredient(ItemLike item, int count) {
			this.baseIngredient = ingredient(item, count);
			return this;
		}

		private CraftingRecipeBuilder consumeBaseIngredient(boolean consume) {
			this.consumeBaseIngredient = consume;
			return this;
		}

		private CraftingRecipeBuilder requiredExperience(int experience) {
			this.requiredExperience = experience;
			return this;
		}

		private CraftingRecipeBuilder ingredients(IngredientStack... ingredients) {
			this.ingredient1 = ingredients.length > 0 ? ingredients[0] : IngredientStack.EMPTY;
			this.ingredient2 = ingredients.length > 1 ? ingredients[1] : IngredientStack.EMPTY;
			this.ingredient3 = ingredients.length > 2 ? ingredients[2] : IngredientStack.EMPTY;
			return this;
		}

		private CraftingRecipeBuilder resultCount(int count) {
			this.resultCount = count;
			return this;
		}

		private CraftingRecipeBuilder requiredAdvancement(ResourceLocation advancement) {
			this.requiredAdvancement = advancement;
			return this;
		}

		private CraftingRecipeBuilder revealSecretAdvancement(ResourceLocation advancement) {
			this.revealSecretAdvancement = advancement;
			return this;
		}

		private CraftingRecipeBuilder withMilk() {
			this.withMilk = true;
			return this;
		}

		private void save(RecipeOutput output) {
			ItemStack result = new ItemStack(this.result, resultCount);
			if (withMilk) {
				result.set(SpectrumDataComponentTypes.WITH_MILK.get(), new WithMilkComponent());
			}
			PotionWorkshopCraftingRecipe recipe = new PotionWorkshopCraftingRecipe(
					group, optionalLocation(requiredAdvancement), optionalLocation(revealSecretAdvancement), List.of(), time, color,
					ingredient1, ingredient2, ingredient3, baseIngredient, consumeBaseIngredient, requiredExperience, result
			);
			SpectrumPotionWorkshopRecipeProviderBase.save(output, "crafting", path, recipe);
		}
	}
}