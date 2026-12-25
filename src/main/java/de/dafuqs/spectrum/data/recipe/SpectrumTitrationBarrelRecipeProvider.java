package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.api.recipe.IngredientStack;
import de.dafuqs.spectrum.components.InfusedBeverageComponent;
import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.recipe.titration_barrel.FermentationData;
import de.dafuqs.spectrum.recipe.titration_barrel.FermentationStatusEffectEntry;
import de.dafuqs.spectrum.recipe.titration_barrel.TitrationBarrelRecipe;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumDataComponentTypes;
import de.dafuqs.spectrum.registries.SpectrumItems;
import de.dafuqs.spectrum.registries.SpectrumItemTags;
import de.dafuqs.spectrum.registries.SpectrumResourceConditions;
import de.dafuqs.spectrum.registries.SpectrumMobEffects;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.*;
import net.neoforged.neoforge.fluids.crafting.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumTitrationBarrelRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumTitrationBarrelRecipeProvider(PackOutput output, CompletableFuture<net.minecraft.core.HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateTitrationBarrelRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generateTitrationBarrelRecipes(output);
	}

	private static void generateTitrationBarrelRecipes(RecipeOutput output) {
		generateDefaultRecipes(output);
		generateInfusedBeverages(output);
	}

	private static void generateDefaultRecipes(RecipeOutput output) {
			titrationBarrel(output,
				"bitter_oils",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK,
				List.of(
				itemIngredient(SpectrumItems.NECTARDEW_BURGEON.get(), 1),
				itemIngredient(SpectrumItems.BLOODBOIL_SYRUP.get(), 1),
				itemIngredient(SpectrumItems.BEDROCK_DUST.get(), 3),
				itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 3),
				itemIngredient(Items.ECHO_SHARD, 1)
			),
				fluid("spectrum:liquid_crystal"), itemStack(SpectrumItems.BITTER_OILS.get(), 6),
				Items.GLASS_BOTTLE, 4, Optional.empty()
			);
			titrationBarrel(output,
				"bristle_mead",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK,
				List.of(
				tagIngredient(Tags.Items.DRINKS_HONEY, 4),
				itemIngredient(SpectrumItems.SAWBLADE_HOLLY_BERRY.get(), 4),
				itemIngredient(SpectrumBlocks.BRISTLE_SPROUTS.get(), 8),
				itemIngredient(SpectrumItems.JARAMEL.get(), 2)
			),
				fluid("minecraft:water"), itemStack(SpectrumItems.BRISTLE_MEAD.get(), 4),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(25F, 0.0F, 2), potency(30F, 0.0F, 3)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(25F, 1.5F, 0), potency(25F, 2F, 1), potency(25F, 2.5F, 2)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			))),
				fluidTagEmptyCondition(Tags.Fluids.HONEY)
			);
			titrationBarrel(output,
				"bristle_mead_fluid",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK,
				List.of(
				itemIngredient(SpectrumItems.SAWBLADE_HOLLY_BERRY.get(), 4),
				itemIngredient(SpectrumBlocks.BRISTLE_SPROUTS.get(), 8),
				itemIngredient(SpectrumItems.JARAMEL.get(), 2)
			),
				fluidTag(Tags.Fluids.HONEY), itemStack(SpectrumItems.BRISTLE_MEAD.get(), 4),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(25F, 0.0F, 2), potency(30F, 0.0F, 3)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(25F, 1.5F, 0), potency(25F, 2F, 1), potency(25F, 2.5F, 2)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			))),
				fluidTagNotEmptyCondition(Tags.Fluids.HONEY)
			);
			titrationBarrel(output,
				"clotted_cream",
				"", null,
				List.of(
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:milk"), itemStack(SpectrumItems.CLOTTED_CREAM.get(), 4),
				Items.AIR, 1, Optional.empty()
			);
			titrationBarrel(output,
				"clotted_cream_resin",
				"", SpectrumAdvancements.HIDDEN_COLLECT_MILKY_RESIN,
				List.of(
				itemIngredient(SpectrumItems.MILKY_RESIN.get(), 1),
				itemIngredient(Items.SUGAR, 4)
			),
				FluidIngredient.empty(), itemStack(SpectrumItems.CLOTTED_CREAM.get(), 16),
				Items.AIR, 1, Optional.empty()
			);
			titrationBarrel(output,
				"evernectar",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK,
				List.of(
				itemIngredient(SpectrumItems.NECTARDEW_BURGEON.get(), 4),
				itemIngredient(SpectrumItems.PURE_COAL.get(), 8),
				itemIngredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 8),
				itemIngredient(SpectrumItems.STAR_FRAGMENT.get(), 2),
				itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 2)
			),
				fluid("spectrum:liquid_crystal"), itemStack(SpectrumItems.EVERNECTAR.get(), 1),
				Items.GLASS_BOTTLE, 24, Optional.empty()
			);
			titrationBarrel(output,
				"faded_koi",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK,
				List.of(
				itemIngredient(SpectrumItems.KOI.get(), 8),
				itemIngredient(SpectrumItems.BOTTLE_OF_FADING.get(), 1)
			),
				fluid("spectrum:liquid_crystal"), itemStack(SpectrumItems.FADED_KOI.get(), 4),
				SpectrumItems.ALOE_LEAF.get(), 2, Optional.empty()
			);
			titrationBarrel(output,
				"fast_pure_alcohol",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_ITEMS_INCANDESCENT_AMALGAM,
				List.of(
				tagIngredient(SpectrumItemTags.DRINKABLE_SPIRITS, 1),
				itemIngredient(Items.BLAZE_POWDER, 4),
				itemIngredient(SpectrumBlocks.INCANDESCENT_AMALGAM.get(), 1)
			),
				fluid("minecraft:water"), itemStack(SpectrumItems.PURE_ALCOHOL.get(), 1),
				Items.AIR, 48, Optional.empty()
			);
			titrationBarrel(output,
				"fermented_spider_eyes",
				"", null,
				List.of(
				itemIngredient(Items.SPIDER_EYE, 2),
				itemIngredient(Items.BROWN_MUSHROOM, 2),
				itemIngredient(Items.SUGAR, 2)
			),
				fluid("minecraft:water"), itemStack(Items.FERMENTED_SPIDER_EYE, 4),
				Items.AIR, 1, Optional.empty()
			);
			titrationBarrel(output,
				"freigeist",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_FREIGEIST,
				List.of(
				itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 4),
				itemIngredient(SpectrumItems.ONYX_POWDER.get(), 8),
				itemIngredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 8),
				itemIngredient(SpectrumItems.BLOODBOIL_SYRUP.get(), 2),
				itemIngredient(Items.NETHER_WART, 2)
			),
				fluid("spectrum:liquid_crystal"), itemStack(SpectrumItems.FREIGEIST.get(), 2),
				Items.GLASS_BOTTLE, 48, Optional.empty()
			);
			titrationBarrel(output,
				"fresh_chocolate",
				"", null,
				List.of(
				itemIngredient(Items.COCOA_BEANS, 4),
				itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1),
				itemIngredient(Items.SWEET_BERRIES, 2)
			),
				FluidIngredient.empty(), itemStack(SpectrumItems.FRESH_CHOCOLATE.get(), 8),
				Items.AIR, 4, Optional.empty()
			);
			titrationBarrel(output,
				"honey",
				"", SpectrumAdvancements.UNLOCKS_FOOD_HONEY,
				List.of(
				itemIngredient(SpectrumItems.SAWBLADE_HOLLY_BERRY.get(), 16),
				itemIngredient(SpectrumItems.ALOE_LEAF.get(), 1)
			),
				fluid("minecraft:water"), itemStack(Items.HONEY_BOTTLE, 4),
				Items.GLASS_BOTTLE, 1, Optional.empty()
			);
			titrationBarrel(output,
				"incandescent_amalgam_doom",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_ITEMS_INCANDESCENT_AMALGAM_DOOM,
				List.of(
				tagIngredient(SpectrumItemTags.DRINKABLE_SPIRITS, 1),
				itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 32),
				itemIngredient(Items.HONEYCOMB, 2),
				itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 16),
				itemIngredient(SpectrumItems.DOOMBLOOM_SEED.get(), 4)
			),
				fluid("spectrum:midnight_solution"), itemStack(SpectrumBlocks.INCANDESCENT_AMALGAM.get(), 4),
				Items.AIR, 24, Optional.of(new FermentationData(0.8F, -0.02F, List.of()))
			);
			titrationBarrel(output,
				"incandescent_amalgam_pure",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_ITEMS_INCANDESCENT_AMALGAM_DOOM,
				List.of(
				itemIngredient(SpectrumItems.PURE_ALCOHOL.get(), 1),
				itemIngredient(Items.HONEYCOMB, 2),
				itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 8),
				itemIngredient(SpectrumItems.DOOMBLOOM_SEED.get(), 1)
			),
				fluid("spectrum:midnight_solution"), itemStack(SpectrumBlocks.INCANDESCENT_AMALGAM.get(), 4),
				Items.AIR, 24, Optional.of(new FermentationData(0.8F, -0.02F, List.of()))
			);
			titrationBarrel(output,
				"incandescent_amalgam_simple",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_ITEMS_INCANDESCENT_AMALGAM,
				List.of(
				itemIngredient(SpectrumItems.PURE_ALCOHOL.get(), 1),
				itemIngredient(Items.HONEYCOMB, 2),
				itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 8),
				itemIngredient(Items.GUNPOWDER, 8)
			),
				fluid("spectrum:midnight_solution"), itemStack(SpectrumBlocks.INCANDESCENT_AMALGAM.get(), 2),
				Items.AIR, 24, Optional.of(new FermentationData(0.8F, -0.02F, List.of()))
			);
			titrationBarrel(output,
				"kimchi",
				"", null,
				List.of(
				tagIngredient(Tags.Items.FOODS_VEGETABLE, 4),
				tagIngredient(Tags.Items.FOODS_VEGETABLE, 4),
				tagIngredient(Tags.Items.FOODS_VEGETABLE, 4)
			),
				fluid("minecraft:water"), itemStack(SpectrumItems.KIMCHI.get(), 16),
				Items.AIR, 4, Optional.empty()
			);
			titrationBarrel(output,
				"le_fishe_au_chocolat",
				"", null,
				List.of(
				tagIngredient(ItemTags.FISHES, 4),
				itemIngredient(SpectrumItems.FRESH_CHOCOLATE.get(), 2),
				itemIngredient(Items.SUGAR, 4),
				itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1)
			),
				FluidIngredient.empty(), itemStack(SpectrumItems.LE_FISHE_AU_CHOCOLAT.get(), 4),
				Items.AIR, 4, Optional.empty()
			);
			titrationBarrel(output,
				"morchella",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK,
				List.of(
				itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 4),
				itemIngredient(SpectrumItems.MYCEYLON.get(), 8),
				itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 4),
				tagIngredient(Tags.Items.MUSHROOMS, 2),
				itemIngredient(SpectrumItems.JARAMEL.get(), 2)
			),
				fluid("minecraft:water"), itemStack(SpectrumItems.MORCHELLA.get(), 4),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.5F, 0.02F, List.of(
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.NIGHT_VISION.value(), 9600, potency(30F, 0.0F, 0)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(12F, 1.5F, 0), potency(15F, 2F, 1), potency(18F, 2.5F, 2)),
				effect(MobEffects.DIG_SPEED.value(), 9600, potency(13F, 1.5F, 0), potency(16F, 2F, 1), potency(19F, 2.5F, 2)),
				effect(SpectrumMobEffects.VULNERABILITY.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(22F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"night_salts",
				"", SpectrumAdvancements.UNLOCKS_ITEMS_NIGHT_SALTS,
				List.of(
				itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 1),
				tagIngredient(Tags.Items.GEMS_QUARTZ, 6),
				itemIngredient(Items.HONEYCOMB, 2),
				itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1)
			),
				fluid("minecraft:water"), itemStack(SpectrumItems.NIGHT_SALTS.get(), 6),
				Items.AIR, 1, Optional.empty()
			);
			titrationBarrel(output,
				"peach_jam",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2,
				List.of(
				itemIngredient(Items.SUGAR, 16),
				itemIngredient(SpectrumItems.GLASS_PEACH.get(), 8),
				itemIngredient(SpectrumItems.JADE_VINE_PETALS.get(), 8),
				itemIngredient(SpectrumItems.BLOOD_ORCHID_PETAL.get(), 1)
			),
				fluid("spectrum:liquid_crystal"), itemStack(SpectrumItems.PEACH_JAM.get(), 4),
				Items.AIR, 4, Optional.empty()
			);
			titrationBarrel(output,
				"reprise",
				"", SpectrumAdvancements.UNLOCKS_FOOD_REPRISE,
				List.of(
				itemIngredient(Items.CHORUS_FRUIT, 4),
				itemIngredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 4)
			),
				fluid("minecraft:water"), itemStack(SpectrumItems.REPRISE.get(), 4),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(0.5F, 0.02F, List.of()))
			);
			titrationBarrel(output,
				"surstromming",
				"", SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1,
				List.of(
				tagIngredient(Tags.Items.FOODS_RAW_FISH, 8),
				itemIngredient(SpectrumItems.PRICKLY_BAYLEAF.get(), 8),
				itemIngredient(SpectrumItems.MIDNIGHT_CHIP.get(), 1),
				itemIngredient(Items.GHAST_TEAR, 1)
			),
				fluid("spectrum:midnight_solution"), itemStack(SpectrumItems.SURSTROMMING.get(), 4),
				Items.AIR, 24, Optional.empty()
			);
	}

	private static void generateInfusedBeverages(RecipeOutput output) {
			titrationBarrel(output,
				"infused_beverages/advocaat",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.WHEAT, 4),
				itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1),
				tagIngredient(Tags.Items.EGGS, 2)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "advocaat", 15191723),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(25F, 0.0F, 2), potency(30F, 0.0F, 3)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(25F, 1.25F, 0)),
				effect(MobEffects.SATURATION.value(), 8, potency(28F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/ale",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.WHEAT, 4),
				itemIngredient(Items.SWEET_BERRIES, 1),
				itemIngredient(Items.SUGAR_CANE, 1)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "ale", 14847529),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(MobEffects.HEALTH_BOOST.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.SATURATION.value(), 120, potency(7F, 0.0F, 0), potency(9F, 0.0F, 1), potency(11F, 0.0F, 2)),
				effect(SpectrumMobEffects.STIFFNESS.value(), 600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/apple_cider",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.APPLE, 8)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "apple_cider", 15032656),
				Items.GLASS_BOTTLE, 12, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/apple_liquor",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.APPLE, 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "apple_liquor", 16729462),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(16F, 0.0F, 1), potency(20F, 0.0F, 2), potency(24F, 0.0F, 3), potency(28F, 0.0F, 4), potency(32F, 0.0F, 5)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/artemisa",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.SHORT_GRASS, 6),
				itemIngredient(Items.FERN, 2),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "artemisa", 8055418),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.REGENERATION.value(), 800, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(30F, 0.0F, 2)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 1.5F, 0), potency(25F, 2F, 1), potency(25F, 2.5F, 2)),
				effect(MobEffects.LUCK.value(), 9600, potency(28F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/beer",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.WHEAT, 6)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "beer", 16762703),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(MobEffects.DIG_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.SATURATION.value(), 120, potency(7F, 0.0F, 0), potency(9F, 0.0F, 1), potency(11F, 0.0F, 2)),
				effect(SpectrumMobEffects.STIFFNESS.value(), 600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/berry_cider",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.SWEET_BERRIES, 8)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "berry_cider", 14819906),
				Items.GLASS_BOTTLE, 12, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(MobEffects.HEALTH_BOOST.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/berry_liquor",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.SWEET_BERRIES, 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "berry_liquor", 16729462),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.HEALTH_BOOST.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(28F, 0.0F, 2), potency(36F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 0.0F, 0), potency(25F, 0.0F, 1), potency(30F, 0.0F, 2), potency(35F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/camomillesque",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_CAMOMILLESQUE,
				List.of(
				itemIngredient(Items.FLOWERING_AZALEA_LEAVES, 4),
				itemIngredient(Items.HONEYCOMB, 1),
				itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 1)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "camomillesque", 15517767),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.667F, 0.02F, List.of(
				effect(SpectrumMobEffects.CALMING.value(), 12000, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(10F, 0.0F, 2), potency(15F, 0.0F, 3), potency(20F, 0.0F, 4), potency(25F, 0.0F, 5)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 12000, potency(25F, 1.25F, 0)),
				effect(MobEffects.WEAKNESS.value(), 12000, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/damassine",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.BEETROOT, 8),
				itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "damassine", 7558132),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(MobEffects.REGENERATION.value(), 600, potency(0.0F, 0.0F, 0), potency(35F, 0.0F, 1), potency(45F, 0.0F, 2), potency(55F, 0.0F, 3), potency(65F, 0.0F, 4)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(60F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 3F, 0), potency(60F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/enchanted_apple_cider",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.ENCHANTED_GOLDEN_APPLE, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "enchanted_apple_cider", 16745539),
				Items.GLASS_BOTTLE, 72, Optional.of(new FermentationData(0.075F, 0.02F, List.of(
				effect(MobEffects.ABSORPTION.value(), 3600, potency(0.0F, 0.0F, 2), potency(80F, 0.0F, 3), potency(85F, 0.0F, 4), potency(90F, 0.0F, 5), potency(95F, 0.0F, 6)),
				effect(MobEffects.REGENERATION.value(), 400, potency(0.0F, 0.0F, 0), potency(50F, 0.0F, 1), potency(60F, 0.0F, 2), potency(70F, 0.0F, 3), potency(80F, 0.0F, 4), potency(90F, 0.0F, 5)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.DAMAGE_RESISTANCE.value(), 9600, potency(0.0F, 0.0F, 0), potency(75F, 0.0F, 1), potency(85F, 0.0F, 2), potency(95F, 0.0F, 3))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/fruit_shnaps",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_GLASS_PEACH_TITRATION,
				List.of(
				itemIngredient(Items.APPLE, 4),
				itemIngredient(SpectrumItems.GLASS_PEACH.get(), 4),
				itemIngredient(Items.SWEET_BERRIES, 2)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "fruit_shnaps", 14450014),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(35F, 0.0F, 1), potency(45F, 0.0F, 2), potency(55F, 0.0F, 3), potency(65F, 0.0F, 4)),
				effect(MobEffects.HEALTH_BOOST.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(SpectrumMobEffects.TOUGHNESS.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 3F, 0), potency(60F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/gatorwine",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_GATORWINE,
				List.of(
				itemIngredient(SpectrumItems.CITRINE_POWDER.get(), 16),
				itemIngredient(Items.SUGAR, 16),
				itemIngredient(SpectrumItems.STORM_STONE.get(), 1),
				itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1),
				itemIngredient(SpectrumItems.FISSURE_PLUM.get(), 4)
			),
				fluid("spectrum:liquid_crystal"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 1, "gatorwine", 16745538),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(0.1F, 0.02F, List.of(
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(0.0F, 0.0F, 0), potency(10F, 0.0F, 1), potency(20F, 0.0F, 3), potency(30F, 0.0F, 5), potency(40F, 0.0F, 7), potency(50F, 0.0F, 9), potency(60F, 0.0F, 11)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(10F, 0.0F, 1), potency(20F, 0.0F, 3), potency(30F, 0.0F, 5), potency(40F, 0.0F, 7), potency(50F, 0.0F, 9), potency(60F, 0.0F, 11)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 0.0F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 36000, potency(0.0F, 0.0F, 0)),
				effect(SpectrumMobEffects.DEADLY_POISON.value(), 9600, potency(10F, 0.0F, 0), potency(25F, 0.0F, 1), potency(40F, 0.0F, 2), potency(55F, 0.0F, 3))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/gin",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_GIN,
				List.of(
				itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 12)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "gin", 16437201),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(MobEffects.LUCK.value(), 9600, potency(0.0F, 0.0F, 0), potency(35F, 0.0F, 1), potency(45F, 0.0F, 2), potency(55F, 0.0F, 3), potency(65F, 0.0F, 4)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(60F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 3F, 0), potency(60F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/glass_peach_cider",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_GLASS_PEACH_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.GLASS_PEACH.get(), 8)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "glass_peach_cider", 15573110),
				Items.GLASS_BOTTLE, 12, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.PROJECTILE_REBOUND.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/glass_peach_liquor",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_GLASS_PEACH_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.GLASS_PEACH.get(), 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "glass_peach_liquor", 13723654),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.PROJECTILE_REBOUND.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(28F, 0.0F, 2), potency(36F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 0.0F, 0), potency(25F, 0.0F, 1), potency(30F, 0.0F, 2), potency(35F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/glow_berry_cider",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.GLOW_BERRIES, 8)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "glow_berry_cider", 16769123),
				Items.GLASS_BOTTLE, 12, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.GLOWING.value(), 4800, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/glow_berry_liquor",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.GLOW_BERRIES, 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "glow_berry_liquor", 16760721),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(28F, 0.0F, 2), potency(36F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 0.0F, 0), potency(25F, 0.0F, 1), potency(30F, 0.0F, 2), potency(35F, 0.0F, 3)),
				effect(MobEffects.GLOWING.value(), 4800, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/golden_apple_cider",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.GOLDEN_APPLE, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "golden_apple_cider", 15560510),
				Items.GLASS_BOTTLE, 48, Optional.of(new FermentationData(0.1F, 0.02F, List.of(
				effect(MobEffects.ABSORPTION.value(), 3600, potency(0.0F, 0.0F, 0), potency(55F, 0.0F, 1), potency(70F, 0.0F, 2), potency(85F, 0.0F, 2)),
				effect(MobEffects.REGENERATION.value(), 160, potency(0.0F, 0.0F, 0), potency(50F, 0.0F, 1), potency(65F, 0.0F, 2), potency(80F, 0.0F, 3), potency(95F, 0.0F, 4)),
				effect(MobEffects.DAMAGE_RESISTANCE.value(), 9600, potency(60F, 1.5F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/hare_bane_creme",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.CARROT, 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "hare_bane_creme", 16035689),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.JUMP.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(25F, 0.0F, 2), potency(30F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 1.5F, 0), potency(25F, 2F, 1), potency(25F, 2.5F, 2)),
				effect(SpectrumMobEffects.LIGHTWEIGHT.value(), 9600, potency(28F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/lager",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.WHEAT, 6),
				tagIngredient(Tags.Items.DRINKS_HONEY, 1)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "lager", 12080430),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.LAVA_GLIDING.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.SATURATION.value(), 120, potency(7F, 0.0F, 0), potency(9F, 0.0F, 1), potency(11F, 0.0F, 2)),
				effect(SpectrumMobEffects.STIFFNESS.value(), 600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			))),
				fluidTagEmptyCondition(Tags.Fluids.HONEY)
			);
				titrationBarrel(output,
				"infused_beverages/lager_fluid",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.WHEAT, 6)
			),
				fluidTag(Tags.Fluids.HONEY), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "lager", 12080430),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.LAVA_GLIDING.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.SATURATION.value(), 120, potency(7F, 0.0F, 0), potency(9F, 0.0F, 1), potency(11F, 0.0F, 2)),
				effect(SpectrumMobEffects.STIFFNESS.value(), 600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			))),
				fluidTagNotEmptyCondition(Tags.Fluids.HONEY)
			);
			titrationBarrel(output,
				"infused_beverages/malt_beer",
				"infused_beverages", null,
				List.of(
				itemIngredient(Items.WHEAT, 4),
				itemIngredient(Items.SUGAR, 2)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "malt_beer", 8272724),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(0F, 0.02F, List.of(
				effect(MobEffects.DIG_SPEED.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(0.0F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/mead",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				tagIngredient(Tags.Items.DRINKS_HONEY, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "mead", 16757819),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(25F, 0.0F, 2), potency(30F, 0.0F, 3)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(25F, 1.5F, 0), potency(25F, 2F, 1), potency(25F, 2.5F, 2)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			))),
				fluidTagEmptyCondition(Tags.Fluids.HONEY)
			);
				titrationBarrel(output,
				"infused_beverages/mead_fluid",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.HONEYCOMB, 2)
			),
				fluidTag(Tags.Fluids.HONEY), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "mead", 16757819),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(25F, 0.0F, 2), potency(30F, 0.0F, 3)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(25F, 1.5F, 0), potency(25F, 2F, 1), potency(25F, 2.5F, 2)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			))),
				fluidTagNotEmptyCondition(Tags.Fluids.HONEY)
			);
			titrationBarrel(output,
				"infused_beverages/mint_cream",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_MINT_BEVERAGES,
				List.of(
				itemIngredient(Items.SUGAR, 6),
				itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 2),
				itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 1),
				itemIngredient(Items.SNOWBALL, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "mint_cream", 2752440),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.ANOTHER_ROLL.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(25F, 0.0F, 2), potency(30F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 1.5F, 0), potency(25F, 2F, 1), potency(25F, 2.5F, 2)),
				effect(MobEffects.LUCK.value(), 9600, potency(28F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/mint_schnapps",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_MINT_BEVERAGES,
				List.of(
				itemIngredient(Items.POTATO, 6),
				itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 2),
				itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 1),
				itemIngredient(Items.SNOWBALL, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "mint_schnapps", 1231480),
				Items.GLASS_BOTTLE, 48, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(35F, 0.0F, 1), potency(45F, 0.0F, 2), potency(55F, 0.0F, 3), potency(65F, 0.0F, 4)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(60F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 3F, 0), potency(60F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/moonshine",
				"", SpectrumAdvancements.UNLOCKS_FOOD_MOONSHINE,
				List.of(
				itemIngredient(Items.GLOW_BERRIES, 8),
				itemIngredient(SpectrumItems.MOONSTONE_POWDER.get(), 4),
				itemIngredient(SpectrumItems.STARDUST.get(), 4),
				itemIngredient(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 2)
			),
				fluid("spectrum:liquid_crystal"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "moonshine", 14151663),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.INVISIBILITY.value(), 1200, potency(0.0F, 0.0F, 0)),
				effect(SpectrumMobEffects.LIGHTWEIGHT.value(), 1200, potency(0.0F, 0.0F, 0), potency(30F, 0.0F, 1), potency(32F, 0.0F, 2)),
				effect(MobEffects.JUMP.value(), 1200, potency(0.0F, 0.0F, 0), potency(30F, 0.0F, 1), potency(32F, 0.0F, 2)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 1200, potency(0.0F, 0.0F, 2), potency(30F, 0.0F, 1), potency(32F, 0.0F, 0)),
				effect(MobEffects.CONFUSION.value(), 200, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/myceylon_apple_juice",
				"", SpectrumAdvancements.UNLOCKS_FOOD_MYCEYLON_LIQUOR,
				List.of(
				itemIngredient(Items.APPLE, 4),
				itemIngredient(SpectrumItems.MYCEYLON.get(), 8)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "myceylon_apple_juice", 12018987),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(0F, 0.02F, List.of(
				effect(MobEffects.ABSORPTION.value(), 9600, potency(0.0F, 0.0F, 0)),
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(0.0F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/myceylon_liquor",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_MYCEYLON_LIQUOR,
				List.of(
				itemIngredient(SpectrumItems.MYCEYLON.get(), 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "myceylon_liquor", 16040760),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.ABSORPTION.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(28F, 0.0F, 2), potency(36F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 0.0F, 0), potency(25F, 0.0F, 1), potency(30F, 0.0F, 2), potency(35F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/night_cream",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_NECTARDEW_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.MOONSTONE_POWDER.get(), 4),
				itemIngredient(SpectrumItems.NEOLITH.get(), 2),
				itemIngredient(SpectrumItems.JADEITE_PETALS.get(), 4),
				itemIngredient(SpectrumItems.PURE_COAL.get(), 1),
				itemIngredient(SpectrumItems.NECTARDEW_BURGEON.get(), 1)
			),
				fluid("spectrum:liquid_crystal"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "night_cream", 12982783),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.075F, 0.02F, List.of(
				effect(SpectrumMobEffects.ETERNAL_SLUMBER.value(), 6000, potency(0.0F, 0.0F, 0)),
				effect(SpectrumMobEffects.EFFECT_PROLONGING.value(), 1200, potency(10F, 0.0F, 0), potency(20F, 0.0F, 1), potency(30F, 0.0F, 2), potency(40F, 0.0F, 3), potency(50F, 0.0F, 4), potency(60F, 0.0F, 5), potency(70F, 0.0F, 6), potency(80F, 0.0F, 7)),
				effect(SpectrumMobEffects.DEADLY_POISON.value(), 1200, potency(10F, 0.0F, 0), potency(30F, 0.0F, 1), potency(50F, 0.0F, 2), potency(70F, 0.0F, 3)),
				effect(SpectrumMobEffects.IMMUNITY.value(), 1200, potency(80F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/plum_cider",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_FISSURE_PLUM_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.FISSURE_PLUM.get(), 8)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "plum_cider", 13453929),
				Items.GLASS_BOTTLE, 12, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(SpectrumMobEffects.VULNERABILITY.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/plum_liquor",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_FISSURE_PLUM_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.FISSURE_PLUM.get(), 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "plum_liquor", 13255032),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(28F, 0.0F, 2), potency(36F, 0.0F, 3)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(25F, 0.0F, 0), potency(25F, 0.0F, 1), potency(30F, 0.0F, 2), potency(35F, 0.0F, 3)),
				effect(SpectrumMobEffects.VULNERABILITY.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/poisonous_vodka",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.POTATO, 8),
				itemIngredient(Items.POISONOUS_POTATO, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "poisonous_vodka", 14938088),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(0.0F, 0.0F, 0), potency(35F, 0.0F, 1), potency(45F, 0.0F, 2), potency(55F, 0.0F, 3), potency(65F, 0.0F, 4)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(60F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 0.0F, 1), potency(30F, 0.0F, 2), potency(40F, 0.0F, 3), potency(50F, 0.0F, 4), potency(60F, 0.0F, 5))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/porter",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.WHEAT, 3),
				itemIngredient(Items.WHEAT_SEEDS, 2),
				itemIngredient(Items.BEETROOT, 1)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "porter", 4857125),
				Items.GLASS_BOTTLE, 4, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(MobEffects.DAMAGE_RESISTANCE.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(SpectrumMobEffects.NOURISHING.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.SATURATION.value(), 120, potency(7F, 0.0F, 0), potency(9F, 0.0F, 1), potency(11F, 0.0F, 2)),
				effect(SpectrumMobEffects.STIFFNESS.value(), 600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/rabbit_poison",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_RABBIT_POISON,
				List.of(
				itemIngredient(Items.CARROT, 8),
				itemIngredient(SpectrumItems.BLOOD_ORCHID_PETAL.get(), 2),
				itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 2),
				itemIngredient(SpectrumItems.BOTTLE_OF_RUIN.get(), 1)
			),
				fluid("spectrum:midnight_solution"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "rabbit_poison", 9518003),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(1F, 0.02F, List.of(
				effect(SpectrumMobEffects.FRENZY.value(), 3600, potency(0.0F, 0.0F, 0), potency(28F, 0.0F, 1), potency(37F, 0.0F, 2), potency(44F, 0.0F, 3), potency(57F, 0.0F, 4)),
				effect(MobEffects.BLINDNESS.value(), 40, potency(0.0F, 0.0F, 0), potency(28F, 0.0F, 1), potency(44F, 0.0F, 2), potency(50F, 0.0F, 3)),
				effect(MobEffects.POISON.value(), 3600, potency(0.0F, 0.0F, 0), potency(21F, 0.0F, 1), potency(44F, 0.0F, 2)),
				effect(MobEffects.WITHER.value(), 300, potency(21F, 0.0F, 0), potency(44F, 0.0F, 1)),
				effect(MobEffects.REGENERATION.value(), 2400, potency(21F, 0.0F, 0), potency(44F, 0.0F, 1)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 2400, potency(0.0F, 0.0F, 1), potency(44F, 0.0F, 2)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 1200, potency(21F, 0.0F, 0), potency(44F, 0.0F, 1)),
				effect(MobEffects.WEAKNESS.value(), 2400, potency(21F, 0.0F, 0), potency(44F, 0.0F, 1)),
				effect(MobEffects.CONFUSION.value(), 300, potency(30F, 0.0F, 0), potency(0.0F, 1.25F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/rum",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.SUGAR_CANE, 12)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "rum", 10505507),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(MobEffects.ABSORPTION.value(), 9600, potency(0.0F, 0.0F, 0), potency(45F, 0.0F, 1), potency(65F, 0.0F, 2)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(60F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 3F, 0), potency(60F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/sarsaparilla",
				"infused_beverages", null,
				List.of(
				itemIngredient(SpectrumBlocks.CLOVER.get(), 2),
				itemIngredient(Items.BIRCH_LOG, 2),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "sarsaparilla", 45289259),
				Items.GLASS_BOTTLE, 6, Optional.of(new FermentationData(0F, 0.02F, List.of(
				effect(MobEffects.HEAL.value(), 1, potency(0.0F, 0.0F, 0)),
				effect(SpectrumMobEffects.NOURISHING.value(), 4800, potency(0.0F, 0.0F, 1)),
				effect(MobEffects.UNLUCK.value(), 9600, potency(0.0F, 0.0F, 1))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/sawblade_holly_cider",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_SAWBLADE_HOLLY_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.SAWBLADE_HOLLY_BERRY.get(), 8)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "sawblade_holly_cider", 15573110),
				Items.GLASS_BOTTLE, 12, Optional.of(new FermentationData(1.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.TOUGHNESS.value(), 9600, potency(0.0F, 0.0F, 0), potency(5F, 0.0F, 1), potency(8F, 0.0F, 2)),
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(3F, 0.0F, 0), potency(6F, 0.0F, 1)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/sawblade_holly_liquor",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_SAWBLADE_HOLLY_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.SAWBLADE_HOLLY_BERRY.get(), 6),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "sawblade_holly_liquor", 13723654),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.TOUGHNESS.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(28F, 0.0F, 2), potency(36F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(25F, 0.0F, 0), potency(25F, 0.0F, 1), potency(30F, 0.0F, 2), potency(35F, 0.0F, 3)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.CONFUSION.value(), 600, potency(0.0F, 3F, 0), potency(30F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/spiked_mullet_wine",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_SPIKED_MULLET_WINE,
				List.of(
				itemIngredient(Items.SWEET_BERRIES, 6),
				itemIngredient(SpectrumItems.MYCEYLON.get(), 4),
				itemIngredient(SpectrumItems.PRICKLY_BAYLEAF.get(), 4),
				itemIngredient(Items.SUGAR, 4)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "spiked_mullet_wine", 10365209),
				Items.GLASS_BOTTLE, 48, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(MobEffects.MOVEMENT_SPEED.value(), 9600, potency(0.0F, 0.0F, 0), potency(20F, 0.0F, 1), potency(30F, 0.0F, 2)),
				effect(SpectrumMobEffects.IMMUNITY.value(), 2400, potency(22F, 0.0F, 0)),
				effect(MobEffects.DAMAGE_RESISTANCE.value(), 2400, potency(25F, 0.0F, 0)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.BLINDNESS.value(), 600, potency(0.0F, 3F, 0), potency(9F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/tequila",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.CACTUS, 12)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "tequila", 13496958),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(0.0F, 0.0F, 0), potency(35F, 0.0F, 1), potency(45F, 0.0F, 2), potency(55F, 0.0F, 3), potency(65F, 0.0F, 4)),
				effect(MobEffects.DAMAGE_RESISTANCE.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(60F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 3F, 0), potency(60F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/velvet_brandy",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_NECTARDEW_TITRATION,
				List.of(
				itemIngredient(SpectrumItems.FISSURE_PLUM.get(), 4),
				itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 4),
				itemIngredient(Items.SUGAR, 8),
				itemIngredient(SpectrumItems.PURE_COAL.get(), 1),
				itemIngredient(SpectrumItems.NECTARDEW_BURGEON.get(), 1)
			),
				fluid("spectrum:liquid_crystal"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "velvet_brandy", 15383295),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.35F, 0.02F, List.of(
				effect(SpectrumMobEffects.ETERNAL_SLUMBER.value(), 6000, potency(0.0F, 0.0F, 0)),
				effect(SpectrumMobEffects.SOMNOLENCE.value(), 12000, potency(10F, 0.0F, 0), potency(15F, 0.0F, 1), potency(20F, 0.0F, 2), potency(25F, 0.0F, 3), potency(30F, 0.0F, 4), potency(35F, 0.0F, 5), potency(40F, 0.0F, 6), potency(45F, 0.0F, 7)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 12000, potency(10F, 0.0F, 0), potency(20F, 0.0F, 1), potency(30F, 0.0F, 2), potency(40F, 0.0F, 3), potency(50F, 0.0F, 4), potency(60F, 0.0F, 5), potency(70F, 0.0F, 6), potency(80F, 0.0F, 7)),
				effect(SpectrumMobEffects.MAGIC_ANNULATION.value(), 12000, potency(10F, 0.0F, 0), potency(15F, 0.0F, 1), potency(20F, 0.0F, 2), potency(25F, 0.0F, 3), potency(30F, 0.0F, 4), potency(35F, 0.0F, 5), potency(40F, 0.0F, 6), potency(45F, 0.0F, 7)),
				effect(SpectrumMobEffects.LIGHTWEIGHT.value(), 12000, potency(10F, 0.0F, 0), potency(20F, 0.0F, 1), potency(30F, 0.0F, 2), potency(40F, 0.0F, 3), potency(50F, 0.0F, 4), potency(60F, 0.0F, 5), potency(70F, 0.0F, 6), potency(80F, 0.0F, 7)),
				effect(MobEffects.DAMAGE_RESISTANCE.value(), 12000, potency(60F, 0.0F, 0), potency(75F, 0.0F, 1), potency(80F, 0.0F, 2), potency(95F, 0.0F, 3)),
				effect(MobEffects.REGENERATION.value(), 12000, potency(60F, 0.0F, 0), potency(75F, 0.0F, 1), potency(80F, 0.0F, 2), potency(95F, 0.0F, 3)),
				effect(SpectrumMobEffects.FATAL_SLUMBER.value(), 100, potency(90F, 0.0F, 0))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/verdigris_wine",
				"infused_beverages", SpectrumAdvancements.UNLOCKS_FOOD_VERDIGRIS_WINE,
				List.of(
				itemIngredient(SpectrumBlocks.QUITOXIC_REEDS.get(), 2),
				itemIngredient(SpectrumItems.ONYX_POWDER.get(), 4),
				itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 1)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 12, "verdigris_wine", 4237444),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.25F, 0.02F, List.of(
				effect(SpectrumMobEffects.SOMNOLENCE.value(), 12000, potency(0.0F, 0.0F, 0), potency(15F, 0.0F, 1), potency(30F, 0.0F, 2)),
				effect(MobEffects.BLINDNESS.value(), 12000, potency(20F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 12000, potency(10F, 0.0F, 0), potency(30F, 0.0F, 1), potency(50F, 0.0F, 2)),
				effect(MobEffects.MOVEMENT_SLOWDOWN.value(), 12000, potency(10F, 0.0F, 0), potency(30F, 0.0F, 1), potency(50F, 0.0F, 2))
			)))
			);
			titrationBarrel(output,
				"infused_beverages/vodka",
				"infused_beverages", SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
				List.of(
				itemIngredient(Items.POTATO, 12)
			),
				fluid("minecraft:water"), infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), 4, "vodka", 14938088),
				Items.GLASS_BOTTLE, 24, Optional.of(new FermentationData(0.125F, 0.02F, List.of(
				effect(MobEffects.DAMAGE_BOOST.value(), 9600, potency(0.0F, 0.0F, 0), potency(35F, 0.0F, 1), potency(45F, 0.0F, 2), potency(55F, 0.0F, 3), potency(65F, 0.0F, 4)),
				effect(SpectrumMobEffects.SWIFTNESS.value(), 9600, potency(40F, 1.5F, 0), potency(40F, 2F, 1), potency(40F, 2.5F, 2)),
				effect(MobEffects.FIRE_RESISTANCE.value(), 9600, potency(60F, 0.0F, 0)),
				effect(MobEffects.WEAKNESS.value(), 9600, potency(0.0F, 2F, 0), potency(0.0F, 3F, 1), potency(0.0F, 4F, 2)),
				effect(MobEffects.POISON.value(), 600, potency(0.0F, 3F, 0), potency(60F, 0.0F, 0))
			)))
			);
	}
	private static void titrationBarrel(RecipeOutput output, String path, String group, ResourceLocation requiredAdvancement, List<IngredientStack> ingredients, FluidIngredient fluid, ItemStack result, Item tappingItem, int minFermentationTimeHours, Optional<FermentationData> fermentationData, ICondition... conditions) {
		TitrationBarrelRecipe recipe = new TitrationBarrelRecipe(
				group,
				optionalLocation(requiredAdvancement),
				Optional.empty(),
				List.of(),
				ingredients,
				fluid,
				result,
				tappingItem,
				minFermentationTimeHours,
				fermentationData
		);
		RecipeOutput recipeOutput = conditions.length == 0 ? output : output.withConditions(conditions);
		recipeOutput.accept(ResourceLocation.parse("spectrum:titration_barrel/" + path), recipe, null);
	}

	private static IngredientStack itemIngredient(ItemLike item, int count) {
		return IngredientStack.ofItems(item.asItem(), count);
	}

	private static IngredientStack tagIngredient(TagKey<Item> tag, int count) {
		return IngredientStack.ofTag(tag, count);
	}

	private static ItemStack itemStack(ItemLike item, int count) {
		return new ItemStack(item, count);
	}

	private static ItemStack infusedBeverageStack(ItemLike item, int count, String variant, int color) {
		ItemStack result = itemStack(item, count);
		result.set(SpectrumDataComponentTypes.INFUSED_BEVERAGE, new InfusedBeverageComponent(variant, color));
		return result;
	}

	private static FluidIngredient fluid(String id) {
		return FluidIngredient.of(BuiltInRegistries.FLUID.getOptional(ResourceLocation.parse(id))
				.orElseThrow(() -> new IllegalArgumentException("Unknown Titration Barrel fluid: " + id)));
	}

	private static FluidIngredient fluidTag(TagKey<Fluid> tag) {
		return FluidIngredient.tag(tag);
	}

	private static ICondition fluidTagEmptyCondition(TagKey<Fluid> tag) {
		return new SpectrumResourceConditions.FluidTagEmptyCondition(tag);
	}

	private static ICondition fluidTagNotEmptyCondition(TagKey<Fluid> tag) {
		return new NotCondition(fluidTagEmptyCondition(tag));
	}

	private static FermentationData fermentation(float speed, float angelsShare, FermentationStatusEffectEntry... effects) {
		return new FermentationData(speed, angelsShare, List.of(effects));
	}

	private static FermentationStatusEffectEntry effect(MobEffect statusEffect, int baseDuration, FermentationStatusEffectEntry.StatusEffectPotencyEntry... potency) {
		return new FermentationStatusEffectEntry(statusEffect, baseDuration, List.of(potency));
	}

	private static FermentationStatusEffectEntry.StatusEffectPotencyEntry potency(float minAlc, float minThickness, int level) {
		return new FermentationStatusEffectEntry.StatusEffectPotencyEntry(minAlc, minThickness, level);
	}

	// pull up
	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}
}