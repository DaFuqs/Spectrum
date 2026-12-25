package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import de.dafuqs.spectrum.registries.SpectrumMobEffects;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.recipe.potion_workshop.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class SpectrumPotionWorkshopReactingRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumPotionWorkshopReactingRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generatePotionWorkshopReactingRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generatePotionWorkshopReactingRecipes(output);
	}

	private static void generatePotionWorkshopReactingRecipes(RecipeOutput output) {
		addSpectrum(output, SpectrumItems.AETHER_VESTIGES.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_AETHER_VESTIGES, modifier(builder -> builder.splashing().lingering().potentDecreasingEffect()));
		addSpectrum(output, SpectrumItems.AMETHYST_POWDER.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_AMETHYST_POWDER, modifier(builder -> builder.flatDurationBonusTicks(1200)));
		addSpectrum(output, SpectrumItems.ASH_FLAKES.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_ASH_FLAKES, modifier(builder -> builder.flatDurationBonusNegativeEffects(-2400)));
		addSpectrum(output, SpectrumItems.BEDROCK_DUST.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_BEDROCK_DUST, modifier(builder -> {
			builder.durationMultiplier(0.25F);
			builder.potencyMultiplier(1.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, SpectrumItems.BISMUTH_FLAKE.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_BISMUTH_FLAKE, modifier(builder -> {
			builder.flatPotencyBonusPositiveEffects(1.0F);
			builder.randomColor();
		}));
		addSpectrum(output, SpectrumItems.BONE_ASH.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_BONE_ASH, modifier(builder -> {
			builder.lastEffectDurationMultiplier(2.0F);
			builder.lastEffectPotencyMultiplier(2.0F);
		}));
		addSpectrum(output, SpectrumItems.CITRINE_POWDER.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_CITRINE_POWDER, modifier(builder -> builder.potencyMultiplier(1.25F)));
		add(output, Items.DRAGON_BREATH, null, modifier(PotionMod.Builder::lingering));
		add(output, Items.ECHO_SHARD, SpectrumAdvancements.UNLOCKS_REAGENTS_ECHO_SHARD, modifier(builder -> builder.chanceToAddLastEffect(0.5F)));
		add(output, Items.FERMENTED_SPIDER_EYE, SpectrumAdvancements.UNLOCKS_REAGENTS_FERMENTED_SPIDER_EYE, modifier(builder -> {
			builder.durationMultiplier(0.75F);
			builder.makeEffectsHarmful();
		}));
		addSpectrum(output, SpectrumItems.FISSURE_PLUM.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_FISSURE_PLUM, modifier(builder -> {
			builder.flatPotencyBonusPositiveEffects(0.5F);
			builder.flatDurationBonusPositiveEffects(600);
			builder.flatPotencyBonusNegativeEffects(-0.5F);
			builder.flatDurationBonusNegativeEffects(-600);
			builder.yield(0.5F);
		}));
		addSpectrum(output, SpectrumBlocks.FOUR_LEAF_CLOVER.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_FOUR_LEAF_CLOVER,
				modifier(builder -> builder.flatDurationBonusTicks(1200)),
				modifier(builder -> builder.flatPotencyBonus(1.0F)),
				modifier(builder -> builder.durationMultiplier(3.0F)),
				modifier(builder -> builder.potencyMultiplier(2.0F)),
				modifier(builder -> builder.yield(3.0F)));
		add(output, Items.GLOWSTONE_DUST, null, modifier(builder -> builder.flatPotencyBonus(1.0F)));
		add(output, Items.GUNPOWDER, null, modifier(PotionMod.Builder::splashing));
		addSpectrum(output, SpectrumItems.JADEITE_PETALS.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_JADEITE_PETALS, modifier(builder -> builder.flatDurationBonusPositiveEffects(2400)));
		add(output, Items.LAPIS_LAZULI, SpectrumAdvancements.UNLOCKS_REAGENTS_LAPIS_LAZULI, modifier(builder -> builder.yield(0.5F)));
		addSpectrum(output, SpectrumItems.MIDNIGHT_CHIP.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_MIDNIGHT_CHIP, modifier(builder -> {
			builder.flatDurationBonusTicks(600);
			builder.flatPotencyBonus(1.0F);
			builder.yield(-2.0F);
		}));
		addSpectrum(output, SpectrumItems.MOONSTONE_POWDER.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_MOONSTONE_POWDER, modifier(builder -> {
			builder.potencyMultiplier(0.75F);
			builder.makeEffectsBeneficial();
		}));
		addSpectrum(output, SpectrumItems.MOONSTRUCK_NECTAR.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_MOONSTRUCK_NECTAR, modifier(builder -> builder.additionalDrinkDurationTicks(-24)));
		addSpectrum(output, SpectrumItems.NECTARDEW_BURGEON.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_NECTARDEW_BURGEON, modifier(builder -> {
			builder.potencyMultiplier(2.0F);
			builder.durationMultiplier(2.0F);
			builder.yield(-3.0F);
			builder.additionalEffect(additionalEffect(SpectrumMobEffects.SOMNOLENCE, 800, 8, 0.334F));
			builder.additionalEffect(additionalEffect(SpectrumMobEffects.ETERNAL_SLUMBER, 1600, 32, 0.125F));
			builder.additionalEffect(additionalEffect(SpectrumMobEffects.FATAL_SLUMBER, 100, 256, 0.01F));
		}));
		addSpectrum(output, SpectrumItems.NEOLITH.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_NEOLITH, modifier(builder -> builder.unidentifiable().color(-13083194)));
		addSpectrum(output, SpectrumItems.NIGHTDEW_SPROUT.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_NIGHTDEW_SPROUT, modifier(builder -> {
			builder.flatPotencyBonus(1.0F);
			builder.durationMultiplier(1.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, SpectrumItems.ONYX_POWDER.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_ONYX_POWDER, modifier(builder -> builder.yield(2.0F)));
		addSpectrum(output, SpectrumItems.PALTAERIA_FRAGMENTS.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_PALTAERIA_FRAGMENTS, modifier(builder -> builder.additionalRandomPositiveEffectCount(1.0F)));
		addSpectrum(output, SpectrumItems.PRICKLY_BAYLEAF.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_PRICKLY_BAYLEAF, modifier(builder -> builder.flatPotencyBonusNegativeEffects(-2.0F)));
		addSpectrum(output, SpectrumItems.PURE_ECHO.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_PURE_RESOURCES, modifier(builder -> builder.chanceToAddLastEffect(1.0F)));
		addSpectrum(output, SpectrumItems.PURE_GLOWSTONE.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_PURE_RESOURCES, modifier(builder -> {
			builder.flatPotencyBonus(2.0F);
			builder.durationMultiplier(0.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, SpectrumItems.PURE_LAPIS.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_PURE_RESOURCES, modifier(builder -> builder.yield(1.0F)));
		addSpectrum(output, SpectrumItems.PURE_REDSTONE.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_PURE_RESOURCES, modifier(builder -> {
			builder.durationMultiplier(3.0F);
			builder.potencyMultiplier(0.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, SpectrumItems.QUITOXIC_POWDER.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_QUITOXIC_POWDER, modifier(builder -> builder.flatPotencyBonusNegativeEffects(1.0F)));
		addSpectrum(output, SpectrumItems.RAW_AZURITE.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_RAW_AZURITE, modifier(PotionMod.Builder::negateDecreasingDuration));
		addSpectrum(output, SpectrumItems.RAW_BLOODSTONE.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_RAW_BLOODSTONE, modifier(builder -> {
			builder.potencyMultiplier(2.0F);
			builder.additionalDrinkDurationTicks(54);
			builder.yield(-2.0F);
		}));
		addSpectrum(output, SpectrumItems.RAW_MALACHITE.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_RAW_MALACHITE, modifier(builder -> {
			builder.durationMultiplier(2.0F);
			builder.additionalDrinkDurationTicks(54);
			builder.yield(-1.0F);
		}));
		add(output, Items.REDSTONE, null, modifier(builder -> builder.durationMultiplier(2.0F)));
		addSpectrum(output, SpectrumItems.SHIMMERSTONE_GEM.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_SHIMMERSTONE_GEM, modifier(builder -> {
			builder.durationMultiplier(1.2F);
			builder.potencyMultiplier(1.2F);
		}));
		addSpectrum(output, SpectrumItems.STAR_FRAGMENT.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_STAR_FRAGMENT, modifier(builder -> {
			builder.chanceToAddLastEffect(0.5F);
			builder.lastEffectDurationMultiplier(0.667F);
			builder.lastEffectPotencyMultiplier(2.0F);
		}));
		addSpectrum(output, SpectrumItems.STARDUST.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_STARDUST, modifier(builder -> {
			builder.lastEffectDurationMultiplier(1.5F);
			builder.lastEffectPotencyMultiplier(1.5F);
		}));
		addSpectrum(output, SpectrumItems.STORM_STONE.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_STORM_STONE, modifier(PotionMod.Builder::potentDecreasingEffect));
		addSpectrum(output, SpectrumItems.STRATINE_FRAGMENTS.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_STRATINE_FRAGMENTS, modifier(builder -> {
			builder.flatPotencyBonus(1.0F);
			builder.additionalRandomNegativeEffectCount(1.0F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, SpectrumItems.TOPAZ_POWDER.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_TOPAZ_POWDER, modifier(PotionMod.Builder::noParticles));
		addSpectrum(output, SpectrumItems.VEGETAL.get(), SpectrumAdvancements.UNLOCKS_REAGENTS_VEGETAL, modifier(builder -> {
			builder.durationMultiplier(3.0F);
			builder.potencyMultiplier(0.75F);
		}));
	}

	private static void addSpectrum(RecipeOutput output, ItemLike item, ResourceLocation requiredAdvancement, PotionMod... modifiers) {
		add(output, item, requiredAdvancement, modifiers);
	}

	private static void add(RecipeOutput output, ItemLike item, ResourceLocation requiredAdvancement, PotionMod... modifiers) {
		PotionWorkshopReactingRecipe recipe = new PotionWorkshopReactingRecipe("", optionalLocation(requiredAdvancement), Optional.empty(), List.of(), item.asItem(), List.of(modifiers)
		);
		ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item.asItem());
		ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath("spectrum", "potion_workshop_reacting/" + itemId.getPath());
		output.accept(recipeId, recipe, null);
	}

	private static PotionMod modifier(Consumer<PotionMod.Builder> configure) {
		PotionMod.Builder builder = new PotionMod.Builder();
		configure.accept(builder);
		return builder.build();
	}

	private static Tuple<PotionRecipeEffect, Float> additionalEffect(Holder<MobEffect> statusEffect, int durationTicks, int inkCost, float chance) {
		PotionRecipeEffect effect = new PotionRecipeEffect(
				true, true, true, true, durationTicks, PotionWorkshopBrewingRecipe.BASE_YIELD, -1, 0.0F,
				statusEffect, InkColors.PURPLE, inkCost
		);
		return new Tuple<>(effect, chance);
	}

	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}

}