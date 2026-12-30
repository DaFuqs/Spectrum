package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import de.dafuqs.spectrum.registries.SpectrumItemTags;
import de.dafuqs.spectrum.registries.SpectrumMobEffects;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.api.recipe.*;
import de.dafuqs.spectrum.recipe.potion_workshop.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumPotionWorkshopBrewingRecipeProvider extends SpectrumPotionWorkshopRecipeProviderBase {
	public SpectrumPotionWorkshopBrewingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generatePotionWorkshopBrewingRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generatePotionWorkshopBrewingRecipes(output);
	}

	private static void generatePotionWorkshopBrewingRecipes(RecipeOutput output) {
		brewing("absorption", MobEffects.ABSORPTION, InkColors.BLUE, 4)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.ONYX_SHARD.get()))
				.duration(1800).appliesToPotionFillables(false).requiredAdvancement(SpectrumAdvancements.CREATE_ONYX).save(output);
		brewing("bad_omen", MobEffects.BAD_OMEN, InkColors.BLACK, 64)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.BLOODBOIL_SYRUP.get()), ingredient(SpectrumItems.MIDNIGHT_ABERRATION.get()))
				.duration(36000).potency(0.5F).appliesToTippedArrows(false).baseYield(1.0F)
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_POTIONS_BAD_OMEN).save(output);
		brewing("calming", SpectrumMobEffects.CALMING, InkColors.PURPLE, 4)
				.group("sleep_potions").ingredients(ingredient(SpectrumItems.NIGHTDEW_SPROUT.get()), ingredient(SpectrumItems.MOONSTRUCK_NECTAR.get()), ingredient(SpectrumItems.FROSTBITE_ESSENCE.get()))
				.duration(3600).potency(1.5F).requiredAdvancement(SpectrumAdvancements.UNLOCKS_POTIONS_CALMING).save(output);
		brewing("darkness", MobEffects.DARKNESS, InkColors.BLACK, 8)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(Items.ECHO_SHARD), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(600).potency(0.0F).requiredAdvancement(SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD).save(output);
		brewing("deadly_poison", SpectrumMobEffects.DEADLY_POISON, InkColors.GREEN, 4)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.BITTER_OILS.get()), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(1200).requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK).save(output);
		brewing("eternal_slumber", SpectrumMobEffects.ETERNAL_SLUMBER, InkColors.PURPLE, 32)
				.group("sleep_potions").ingredients(ingredient(SpectrumItems.NECTARDEW_BURGEON.get()), ingredient(SpectrumItems.JADEITE_PETALS.get()), ingredient(SpectrumItems.RESPLENDENT_FEATHER.get()))
				.duration(1200).potency(0.1F).appliesToTippedArrows(false).potencyHardCap(1).baseYield(1.0F)
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_POTIONS_ETERNAL_SLUMBER).save(output);
		brewing("fatal_slumber", SpectrumMobEffects.FATAL_SLUMBER, InkColors.PURPLE, 64)
				.group("sleep_potions").ingredients(ingredient(SpectrumItems.NECTARDEW_BURGEON.get()), ingredient(SpectrumItems.EVERNECTAR.get()), ingredient(SpectrumItems.MOONSTONE_POWDER.get()))
				.duration(600).potency(0.1F).appliesToPotions(false).appliesToTippedArrows(false).potencyHardCap(0).baseYield(1.0F)
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_POTIONS_FATAL_SLUMBER).save(output);
		brewing("fire_resistance", MobEffects.FIRE_RESISTANCE, InkColors.ORANGE, 4)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.MAGMA_CREAM))
				.duration(3600).potency(0.0F).save(output);
		brewing("glowing", MobEffects.GLOWING, InkColors.GREEN, 1)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.SHIMMERSTONE_GEM.get())).duration(1800).potency(0.0F)
				.requiredAdvancement(SpectrumAdvancements.COLLECT_SHIMMERSTONE).save(output);
		brewing("haste", MobEffects.DIG_SPEED, InkColors.MAGENTA, 4)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(Items.AMETHYST_SHARD)).duration(3600).save(output);
		brewing("hunger", MobEffects.HUNGER, InkColors.LIME, 2)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItemTags.GEMS_CITRINE), ingredient(Items.FERMENTED_SPIDER_EYE)).duration(900).save(output);
		brewing("immunity", SpectrumMobEffects.IMMUNITY, InkColors.PINK, 64)
				.group("sleep_potions").ingredients(ingredient(SpectrumItems.NECTARDEW_BURGEON.get()), ingredient(SpectrumItems.MOONSTRUCK_NECTAR.get()), ingredient(SpectrumItems.JADE_JELLY.get()))
				.duration(300).potency(0.1F).potencyHardCap(1).baseYield(1.0F)
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK).save(output);
		brewing("infested", MobEffects.INFESTED, InkColors.LIME, 16)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.STONE)).duration(1800).potency(0.0F).save(output);
		brewing("instant_damage", MobEffects.HARM, InkColors.BLACK, 16)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.SPIDER_EYE), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(0).potency(0.5F).appliesToPotionFillables(false).potencyHardCap(4).save(output);
		brewing("instant_damage2", MobEffects.HARM, InkColors.BLACK, 16)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.GLISTERING_MELON_SLICE), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(0).potency(0.5F).appliesToPotionFillables(false).potencyHardCap(4).save(output);
		brewing("instant_health", MobEffects.HEAL, InkColors.LIME, 16)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.GLISTERING_MELON_SLICE))
				.duration(0).appliesToPotionFillables(false).save(output);
		brewing("invisibility", MobEffects.INVISIBILITY, InkColors.GREEN, 8)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.GOLDEN_CARROT), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(3600).potency(0.0F).save(output);
		brewing("jump_boost", MobEffects.JUMP, InkColors.YELLOW, 2)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.RABBIT_FOOT)).duration(3600).save(output);
		brewing("levitation", MobEffects.LEVITATION, InkColors.BROWN, 8)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.PALTAERIA_FRAGMENTS.get())).duration(200)
				.requiredAdvancement(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA).save(output);
		brewing("life_drain", SpectrumMobEffects.LIFE_DRAIN, InkColors.GRAY, 16)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.DOWNSTONE_FRAGMENTS.get()), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(300).requiredAdvancement(SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS).save(output);
		brewing("luck", MobEffects.LUCK, InkColors.LIGHT_BLUE, 2)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get())).duration(6000)
				.requiredAdvancement(SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER).save(output);
		brewing("mining_fatigue", MobEffects.DIG_SLOWDOWN, InkColors.MAGENTA, 4)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(Items.AMETHYST_SHARD), ingredient(Items.FERMENTED_SPIDER_EYE)).duration(3600).save(output);
		brewing("night_vision", MobEffects.NIGHT_VISION, InkColors.YELLOW, 4)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.GOLDEN_CARROT)).duration(3600).potency(0.0F).save(output);
		brewing("oozing", MobEffects.OOZING, InkColors.BLUE, 16)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.SLIME_BLOCK)).duration(1800).potency(0.0F).save(output);
		brewing("poison", MobEffects.POISON, InkColors.PINK, 2)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.SPIDER_EYE)).duration(900).save(output);
		brewing("regeneration", MobEffects.REGENERATION, InkColors.PINK, 8)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.GHAST_TEAR)).duration(900).save(output);
		brewing("regeneration_strong", MobEffects.REGENERATION, InkColors.PINK, 16)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.MILKY_RESIN.get())).duration(300).potency(2.0F).baseYield(2.0F)
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_MILKY_RESIN).save(output);
		brewing("resistance", MobEffects.DAMAGE_RESISTANCE, InkColors.BLUE, 8)
				.group("resistance_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.MOONSTONE_SHARD.get()))
				.duration(1800).potency(0.25F).potencyHardCap(3).baseYield(1.0F)
				.requiredAdvancement(SpectrumAdvancements.COLLECT_MOONSTONE).save(output);
		brewing("saturation", SpectrumMobEffects.NOURISHING, InkColors.LIME, 8)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItemTags.GEMS_CITRINE)).duration(900).save(output);
		brewing("scarred", SpectrumMobEffects.SCARRED, InkColors.GRAY, 4)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.BONE_ASH.get())).duration(6000).potency(0.0F)
				.requiredAdvancement(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE).save(output);
		brewing("slow_falling", MobEffects.SLOW_FALLING, InkColors.BROWN, 2)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.PHANTOM_MEMBRANE)).duration(1800).potency(0.0F).save(output);
		brewing("slowness", MobEffects.MOVEMENT_SLOWDOWN, InkColors.MAGENTA, 2)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.SUGAR), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(1800).potency(1.5F).save(output);
		brewing("slowness2", MobEffects.MOVEMENT_SLOWDOWN, InkColors.MAGENTA, 2)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.RABBIT_FOOT), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(1800).potency(2.0F).save(output);
		brewing("somnolence", SpectrumMobEffects.SOMNOLENCE, InkColors.PURPLE, 8)
				.group("sleep_potions").ingredients(ingredient(SpectrumItems.NIGHTDEW_SPROUT.get()), ingredient(SpectrumItems.NEOLITH.get()), ingredient(SpectrumItems.ONYX_SHARD.get()))
				.duration(1200).potency(0.75F).requiredAdvancement(SpectrumAdvancements.UNLOCKS_POTIONS_SOMNOLENCE).save(output);
		brewing("speed", MobEffects.MOVEMENT_SPEED, InkColors.MAGENTA, 2)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.SUGAR)).duration(3600).save(output);
		brewing("stiffness", SpectrumMobEffects.STIFFNESS, InkColors.GRAY, 4)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(Items.POISONOUS_POTATO), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(600).potencyHardCap(4).save(output);
		brewing("strength", MobEffects.DAMAGE_BOOST, InkColors.RED, 4)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.BLAZE_POWDER)).duration(3600).save(output);
		brewing("toughness", SpectrumMobEffects.TOUGHNESS, InkColors.PINK, 8)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.GLASS_PEACH.get())).duration(1200).potency(0.5F)
				.requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_GLASS_PEACH).save(output);
		brewing("unluck", MobEffects.UNLUCK, InkColors.LIGHT_BLUE, 2)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(6000).potency(1.5F).requiredAdvancement(SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER).save(output);
		brewing("water_breathing", MobEffects.WATER_BREATHING, InkColors.PINK, 2)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.PUFFERFISH)).duration(3600).potency(0.0F).save(output);
		brewing("weakness", MobEffects.WEAKNESS, InkColors.RED, 4)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.FERMENTED_SPIDER_EYE)).duration(1800).save(output);
		brewing("weaving", MobEffects.WEAVING, InkColors.BLUE, 8)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.COBWEB)).duration(1800).potency(0.0F).save(output);
		brewing("wind_charged", MobEffects.WIND_CHARGED, InkColors.YELLOW, 8)
				.group("vanilla_potions").ingredients(ingredient(Items.NETHER_WART), ingredient(Items.BREEZE_ROD)).duration(1800).potency(0.0F).save(output);
		brewing("wither", MobEffects.WITHER, InkColors.BLACK, 16)
				.ingredients(ingredient(Items.NETHER_WART), ingredient(SpectrumItems.MIDNIGHT_CHIP.get()), ingredient(Items.FERMENTED_SPIDER_EYE))
				.duration(600).potency(0.5F).requiredAdvancement(SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP).save(output);
	}

	private static BrewingRecipeBuilder brewing(String path, Holder<MobEffect> statusEffect, InkColor inkColor, int inkCost) {
		return new BrewingRecipeBuilder(path, statusEffect, inkColor, inkCost);
	}

	private static class BrewingRecipeBuilder {
		private final String path;
		private final Holder<MobEffect> statusEffect;
		private final InkColor inkColor;
		private final int inkCost;
		private String group = "";
		private ResourceLocation requiredAdvancement;
		private IngredientStack ingredient1 = ingredient(Items.NETHER_WART);
		private IngredientStack ingredient2 = IngredientStack.EMPTY;
		private IngredientStack ingredient3 = IngredientStack.EMPTY;
		private int duration = 1600;
		private float potency = 1.0F;
		private float baseYield = PotionWorkshopBrewingRecipe.BASE_YIELD;
		private int potencyHardCap = -1;
		private boolean appliesToPotions = true;
		private boolean appliesToTippedArrows = true;
		private boolean appliesToPotionFillables = true;

		private BrewingRecipeBuilder(String path, Holder<MobEffect> statusEffect, InkColor inkColor, int inkCost) {
			this.path = path;
			this.statusEffect = statusEffect;
			this.inkColor = inkColor;
			this.inkCost = inkCost;
		}

		private BrewingRecipeBuilder group(String group) {
			this.group = group;
			return this;
		}

		private BrewingRecipeBuilder ingredients(IngredientStack... ingredients) {
			this.ingredient1 = ingredients.length > 0 ? ingredients[0] : IngredientStack.EMPTY;
			this.ingredient2 = ingredients.length > 1 ? ingredients[1] : IngredientStack.EMPTY;
			this.ingredient3 = ingredients.length > 2 ? ingredients[2] : IngredientStack.EMPTY;
			return this;
		}

		private BrewingRecipeBuilder duration(int duration) {
			this.duration = duration;
			return this;
		}

		private BrewingRecipeBuilder potency(float potency) {
			this.potency = potency;
			return this;
		}

		private BrewingRecipeBuilder baseYield(float baseYield) {
			this.baseYield = baseYield;
			return this;
		}

		private BrewingRecipeBuilder potencyHardCap(int potencyHardCap) {
			this.potencyHardCap = potencyHardCap;
			return this;
		}

		private BrewingRecipeBuilder appliesToPotions(boolean applies) {
			this.appliesToPotions = applies;
			return this;
		}

		private BrewingRecipeBuilder appliesToTippedArrows(boolean applies) {
			this.appliesToTippedArrows = applies;
			return this;
		}

		private BrewingRecipeBuilder appliesToPotionFillables(boolean applies) {
			this.appliesToPotionFillables = applies;
			return this;
		}

		private BrewingRecipeBuilder requiredAdvancement(ResourceLocation advancement) {
			this.requiredAdvancement = advancement;
			return this;
		}

		private void save(RecipeOutput output) {
			PotionRecipeEffect effect = new PotionRecipeEffect(
					appliesToPotions, appliesToTippedArrows, appliesToPotionFillables, true,
					duration, baseYield, potencyHardCap, potency,
					statusEffect, inkColor, inkCost
			);
			PotionWorkshopBrewingRecipe recipe = new PotionWorkshopBrewingRecipe(
					group, optionalLocation(requiredAdvancement), Optional.empty(), List.of(), 200,
					ingredient1, ingredient2, ingredient3, effect
			);
			SpectrumPotionWorkshopRecipeProviderBase.save(output, "brewing", path, recipe);
		}
	}
}