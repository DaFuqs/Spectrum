package de.dafuqs.spectrum.data.recipe;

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
		addSpectrum(output, "aether_vestiges", modifier(builder -> builder.splashing().lingering().potentDecreasingEffect()));
		addSpectrum(output, "amethyst_powder", modifier(builder -> builder.flatDurationBonusTicks(1200)));
		addSpectrum(output, "ash_flakes", modifier(builder -> builder.flatDurationBonusNegativeEffects(-2400)));
		addSpectrum(output, "bedrock_dust", modifier(builder -> {
			builder.durationMultiplier(0.25F);
			builder.potencyMultiplier(1.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, "bismuth_flake", modifier(builder -> {
			builder.flatPotencyBonusPositiveEffects(1.0F);
			builder.randomColor();
		}));
		addSpectrum(output, "bone_ash", modifier(builder -> {
			builder.lastEffectDurationMultiplier(2.0F);
			builder.lastEffectPotencyMultiplier(2.0F);
		}));
		addSpectrum(output, "citrine_powder", modifier(builder -> builder.potencyMultiplier(1.25F)));
		add(output, "dragon_breath", "minecraft:dragon_breath", null, modifier(PotionMod.Builder::lingering));
		add(output, "echo_shard", "minecraft:echo_shard", "spectrum:unlocks/reagents/echo_shard", modifier(builder -> builder.chanceToAddLastEffect(0.5F)));
		add(output, "fermented_spider_eye", "minecraft:fermented_spider_eye", "spectrum:unlocks/reagents/fermented_spider_eye", modifier(builder -> {
			builder.durationMultiplier(0.75F);
			builder.makeEffectsHarmful();
		}));
		addSpectrum(output, "fissure_plum", modifier(builder -> {
			builder.flatPotencyBonusPositiveEffects(0.5F);
			builder.flatDurationBonusPositiveEffects(600);
			builder.flatPotencyBonusNegativeEffects(-0.5F);
			builder.flatDurationBonusNegativeEffects(-600);
			builder.yield(0.5F);
		}));
		addSpectrum(output, "four_leaf_clover",
				modifier(builder -> builder.flatDurationBonusTicks(1200)),
				modifier(builder -> builder.flatPotencyBonus(1.0F)),
				modifier(builder -> builder.durationMultiplier(3.0F)),
				modifier(builder -> builder.potencyMultiplier(2.0F)),
				modifier(builder -> builder.yield(3.0F)));
		add(output, "glowstone_dust", "minecraft:glowstone_dust", null, modifier(builder -> builder.flatPotencyBonus(1.0F)));
		add(output, "gunpowder", "minecraft:gunpowder", null, modifier(PotionMod.Builder::splashing));
		addSpectrum(output, "jadeite_petals", modifier(builder -> builder.flatDurationBonusPositiveEffects(2400)));
		add(output, "lapis_lazuli", "minecraft:lapis_lazuli", "spectrum:unlocks/reagents/lapis_lazuli", modifier(builder -> builder.yield(0.5F)));
		addSpectrum(output, "midnight_chip", modifier(builder -> {
			builder.flatDurationBonusTicks(600);
			builder.flatPotencyBonus(1.0F);
			builder.yield(-2.0F);
		}));
		addSpectrum(output, "moonstone_powder", modifier(builder -> {
			builder.potencyMultiplier(0.75F);
			builder.makeEffectsBeneficial();
		}));
		addSpectrum(output, "moonstruck_nectar", modifier(builder -> builder.additionalDrinkDurationTicks(-24)));
		addSpectrum(output, "nectardew_burgeon", modifier(builder -> {
			builder.potencyMultiplier(2.0F);
			builder.durationMultiplier(2.0F);
			builder.yield(-3.0F);
			builder.additionalEffect(additionalEffect("spectrum:somnolence", 800, 8, 0.334F));
			builder.additionalEffect(additionalEffect("spectrum:eternal_slumber", 1600, 32, 0.125F));
			builder.additionalEffect(additionalEffect("spectrum:fatal_slumber", 100, 256, 0.01F));
		}));
		addSpectrum(output, "neolith", modifier(builder -> builder.unidentifiable().color(-13083194)));
		addSpectrum(output, "nightdew_sprout", modifier(builder -> {
			builder.flatPotencyBonus(1.0F);
			builder.durationMultiplier(1.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, "onyx_powder", modifier(builder -> builder.yield(2.0F)));
		addSpectrum(output, "paltaeria_fragments", modifier(builder -> builder.additionalRandomPositiveEffectCount(1.0F)));
		addSpectrum(output, "prickly_bayleaf", modifier(builder -> builder.flatPotencyBonusNegativeEffects(-2.0F)));
		addSpectrum(output, "pure_echo", "spectrum:unlocks/reagents/pure_resources", modifier(builder -> builder.chanceToAddLastEffect(1.0F)));
		addSpectrum(output, "pure_glowstone", "spectrum:unlocks/reagents/pure_resources", modifier(builder -> {
			builder.flatPotencyBonus(2.0F);
			builder.durationMultiplier(0.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, "pure_lapis", "spectrum:unlocks/reagents/pure_resources", modifier(builder -> builder.yield(1.0F)));
		addSpectrum(output, "pure_redstone", "spectrum:unlocks/reagents/pure_resources", modifier(builder -> {
			builder.durationMultiplier(3.0F);
			builder.potencyMultiplier(0.5F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, "quitoxic_powder", modifier(builder -> builder.flatPotencyBonusNegativeEffects(1.0F)));
		addSpectrum(output, "raw_azurite", modifier(PotionMod.Builder::negateDecreasingDuration));
		addSpectrum(output, "raw_bloodstone", modifier(builder -> {
			builder.potencyMultiplier(2.0F);
			builder.additionalDrinkDurationTicks(54);
			builder.yield(-2.0F);
		}));
		addSpectrum(output, "raw_malachite", modifier(builder -> {
			builder.durationMultiplier(2.0F);
			builder.additionalDrinkDurationTicks(54);
			builder.yield(-1.0F);
		}));
		add(output, "redstone", "minecraft:redstone", null, modifier(builder -> builder.durationMultiplier(2.0F)));
		addSpectrum(output, "shimmerstone_gem", modifier(builder -> {
			builder.durationMultiplier(1.2F);
			builder.potencyMultiplier(1.2F);
		}));
		addSpectrum(output, "star_fragment", modifier(builder -> {
			builder.chanceToAddLastEffect(0.5F);
			builder.lastEffectDurationMultiplier(0.667F);
			builder.lastEffectPotencyMultiplier(2.0F);
		}));
		addSpectrum(output, "stardust", modifier(builder -> {
			builder.lastEffectDurationMultiplier(1.5F);
			builder.lastEffectPotencyMultiplier(1.5F);
		}));
		addSpectrum(output, "storm_stone", modifier(PotionMod.Builder::potentDecreasingEffect));
		addSpectrum(output, "stratine_fragments", modifier(builder -> {
			builder.flatPotencyBonus(1.0F);
			builder.additionalRandomNegativeEffectCount(1.0F);
			builder.yield(-1.0F);
		}));
		addSpectrum(output, "topaz_powder", modifier(PotionMod.Builder::noParticles));
		addSpectrum(output, "vegetal", modifier(builder -> {
			builder.durationMultiplier(3.0F);
			builder.potencyMultiplier(0.75F);
		}));
	}

	private static void addSpectrum(RecipeOutput output, String path, PotionMod... modifiers) {
		addSpectrum(output, path, "spectrum:unlocks/reagents/" + path, modifiers);
	}

	private static void addSpectrum(RecipeOutput output, String path, String requiredAdvancement, PotionMod... modifiers) {
		add(output, path, "spectrum:" + path, requiredAdvancement, modifiers);
	}

	private static void add(RecipeOutput output, String path, String itemId, String requiredAdvancement, PotionMod... modifiers) {
		PotionWorkshopReactingRecipe recipe = new PotionWorkshopReactingRecipe(
				"", optionalLocation(requiredAdvancement), Optional.empty(), List.of(), item(itemId), List.of(modifiers)
		);
		output.accept(ResourceLocation.parse("spectrum:potion_workshop_reacting/" + path), recipe, null);
	}

	private static PotionMod modifier(Consumer<PotionMod.Builder> configure) {
		PotionMod.Builder builder = new PotionMod.Builder();
		configure.accept(builder);
		return builder.build();
	}

	private static Tuple<PotionRecipeEffect, Float> additionalEffect(String effectId, int durationTicks, int inkCost, float chance) {
		PotionRecipeEffect effect = new PotionRecipeEffect(
				true, true, true, true, durationTicks, PotionWorkshopBrewingRecipe.BASE_YIELD, -1, 0.0F,
				BuiltInRegistries.MOB_EFFECT.getHolder(ResourceLocation.parse(effectId)).orElseThrow(), InkColors.PURPLE, inkCost
		);
		return new Tuple<>(effect, chance);
	}

	private static Optional<ResourceLocation> optionalLocation(String id) {
		return id == null ? Optional.empty() : Optional.of(ResourceLocation.parse(id));
	}

	private static Item item(String id) {
		return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
	}
}