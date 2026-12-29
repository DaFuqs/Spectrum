package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.recipe.crystallarieum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.material.*;
import net.neoforged.neoforge.fluids.crafting.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumCrystallarieumRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumCrystallarieumRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateCrystallarieumRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generateCrystallarieumRecipes(output);
	}

	private static void generateCrystallarieumRecipes(RecipeOutput output) {
		grow(output, "minecraft/coal", Items.COAL, SpectrumItems.PURE_COAL.get(), SpectrumBlocks.SMALL_COAL_BUD.get(), SpectrumBlocks.LARGE_COAL_BUD.get(), SpectrumBlocks.COAL_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.MAGENTA, 1, 60, null,
				additive(Items.CHARCOAL, 2.0F, 0.4F, 0.2F),
				additive(SpectrumItems.INCANDESCENT_ESSENCE.get(), 16.0F, 2.0F, 0.05F),
				additive(SpectrumItems.VEGETAL.get(), 0.75F, 0.05F, 0.4F));
		grow(output, "minecraft/copper", Items.RAW_COPPER, SpectrumItems.PURE_COPPER.get(), SpectrumBlocks.SMALL_COPPER_BUD.get(), SpectrumBlocks.LARGE_COPPER_BUD.get(), SpectrumBlocks.COPPER_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.BROWN, 2, 60, null,
				additive(SpectrumItems.RAW_MALACHITE.get(), 4.0F, 0.5F, 0.2F),
				additive(Items.HONEYCOMB, 8.0F, 2.0F, 0.05F),
				additive(SpectrumItems.NEOLITH.get(), 1.5F, 0.25F, 0.02F));
		grow(output, "minecraft/diamond", Items.DIAMOND, SpectrumItems.PURE_DIAMOND.get(), SpectrumBlocks.SMALL_DIAMOND_BUD.get(), SpectrumBlocks.LARGE_DIAMOND_BUD.get(), SpectrumBlocks.DIAMOND_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.CYAN, 3, 480, null,
				additive(Items.COAL, 8.0F, 0.25F, 0.2F),
				additive(Items.COAL_BLOCK, 10.0F, 0.25F, 0.02F),
				additive(Items.CHARCOAL, 16.0F, 0.25F, 1.0F));
		grow(output, "minecraft/echo", Items.ECHO_SHARD, SpectrumItems.PURE_ECHO.get(), SpectrumBlocks.SMALL_ECHO_BUD.get(), SpectrumBlocks.LARGE_ECHO_BUD.get(), SpectrumBlocks.ECHO_CLUSTER.get(), SpectrumFluids.MIDNIGHT_SOLUTION.get(), InkColors.BLACK, 3, 960, null,
				additive(SpectrumItems.FROSTBITE_ESSENCE.get(), 1.5F, 2.0F, 0.02F),
				additive(Items.ENDER_PEARL, 1.0F, 0.25F, 0.02F),
				additive(Items.EXPERIENCE_BOTTLE, 8.0F, 2.0F, 0.02F),
				additive(Items.SCULK, 2.0F, 0.125F, 0.02F));
		grow(output, "minecraft/emerald", Items.EMERALD, SpectrumItems.PURE_EMERALD.get(), SpectrumBlocks.SMALL_EMERALD_BUD.get(), SpectrumBlocks.LARGE_EMERALD_BUD.get(), SpectrumBlocks.EMERALD_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.GREEN, 3, 60, null,
				additive(Items.GUNPOWDER, 4.0F, 3.0F, 0.04F),
				additive(SpectrumItems.FROSTBITE_ESSENCE.get(), 1.0F, 0.125F, 0.02F),
				additive(SpectrumItems.MIDNIGHT_CHIP.get(), 16.0F, 4.0F, 0.2F));
		grow(output, "minecraft/glowstone", Items.GLOWSTONE, SpectrumItems.PURE_GLOWSTONE.get(), SpectrumBlocks.SMALL_GLOWSTONE_BUD.get(), SpectrumBlocks.LARGE_GLOWSTONE_BUD.get(), SpectrumBlocks.GLOWSTONE_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.YELLOW, 2, 120, null,
				additive(SpectrumItems.SHIMMERSTONE_GEM.get(), 16.0F, 1.0F, 0.1F),
				additive(SpectrumItems.FROSTBITE_ESSENCE.get(), 4.0F, 0.25F, 0.02F),
				additive(SpectrumItems.MOONSTONE_SHARD.get(), 1.0F, 0.01F, 0.05F));
		grow(output, "minecraft/gold", Items.RAW_GOLD, SpectrumItems.PURE_GOLD.get(), SpectrumBlocks.SMALL_GOLD_BUD.get(), SpectrumBlocks.LARGE_GOLD_BUD.get(), SpectrumBlocks.GOLD_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.LIGHT_BLUE, 2, 60, null,
				additive(Items.GOLD_NUGGET, 4.0F, 0.5F, 0.2F),
				additive(SpectrumItems.SHIMMERSTONE_GEM.get(), 8.0F, 2.0F, 0.05F),
				additive(SpectrumItems.NEOLITH.get(), 1.5F, 0.25F, 0.02F));
		grow(output, "minecraft/iron", Items.RAW_IRON, SpectrumItems.PURE_IRON.get(), SpectrumBlocks.SMALL_IRON_BUD.get(), SpectrumBlocks.LARGE_IRON_BUD.get(), SpectrumBlocks.IRON_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.BROWN, 2, 60, null,
				additive(Items.IRON_NUGGET, 4.0F, 0.5F, 0.2F),
				additive(SpectrumItems.BEDROCK_DUST.get(), 8.0F, 2.0F, 0.05F),
				additive(SpectrumItems.NEOLITH.get(), 1.5F, 0.25F, 0.02F));
		grow(output, "minecraft/lapis", Items.LAPIS_LAZULI, SpectrumItems.PURE_LAPIS.get(), SpectrumBlocks.SMALL_LAPIS_BUD.get(), SpectrumBlocks.LARGE_LAPIS_BUD.get(), SpectrumBlocks.LAPIS_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.PURPLE, 2, 60, null,
				additive(Items.EXPERIENCE_BOTTLE, 8.0F, 4.0F, 0.05F),
				additive(SpectrumItems.RAW_AZURITE.get(), 0.5F, 0.1F, 0.004F),
				additive(SpectrumItems.MIDNIGHT_CHIP.get(), 1.2F, 1.5F, 0.2F));
		grow(output, "minecraft/netherite_scrap", Items.NETHERITE_SCRAP, SpectrumItems.PURE_NETHERITE_SCRAP.get(), SpectrumBlocks.SMALL_NETHERITE_SCRAP_BUD.get(), SpectrumBlocks.LARGE_NETHERITE_SCRAP_BUD.get(), SpectrumBlocks.NETHERITE_SCRAP_CLUSTER.get(), Fluids.LAVA, InkColors.GRAY, 3, 960, null,
				additive(SpectrumItems.INCANDESCENT_ESSENCE.get(), 1.5F, 2.0F, 0.02F),
				additive(Items.FIRE_CHARGE, 1.0F, 0.25F, 0.02F),
				additive(Items.GOLD_INGOT, 16.0F, 2.5F, 0.02F),
				additive(SpectrumItems.STRATINE_FRAGMENTS.get(), 2.0F, 0.125F, 0.02F));
		grow(output, "minecraft/prismarine_crystal", Items.PRISMARINE_CRYSTALS, SpectrumItems.PURE_PRISMARINE.get(), SpectrumBlocks.SMALL_PRISMARINE_BUD.get(), SpectrumBlocks.LARGE_PRISMARINE_BUD.get(), SpectrumBlocks.PRISMARINE_CLUSTER.get(), Fluids.WATER, InkColors.CYAN, 2, 60, null,
				additive(Items.PRISMARINE_SHARD, 2.0F, 0.5F, 0.04F),
				additive(Items.WET_SPONGE, 1.0F, 0.7F, 0.001F),
				additive(SpectrumItems.MERMAIDS_GEM.get(), 32.0F, 2.0F, 0.1F));
		grow(output, "minecraft/quartz", Items.QUARTZ, SpectrumItems.PURE_QUARTZ.get(), SpectrumBlocks.SMALL_QUARTZ_BUD.get(), SpectrumBlocks.LARGE_QUARTZ_BUD.get(), SpectrumBlocks.QUARTZ_CLUSTER.get(), Fluids.WATER, InkColors.CYAN, 2, 180, null,
				additive(Items.SAND, 3.0F, 2.0F, 0.25F),
				additive(SpectrumItems.MIDNIGHT_CHIP.get(), 1.0F, 0.25F, 0.01F),
				additive(SpectrumBlocks.ROCK_CRYSTAL.get().asItem(), 12.0F, 0.5F, 0.1F));
		grow(output, "minecraft/redstone", Items.REDSTONE, SpectrumItems.PURE_REDSTONE.get(), SpectrumBlocks.SMALL_REDSTONE_BUD.get(), SpectrumBlocks.LARGE_REDSTONE_BUD.get(), SpectrumBlocks.REDSTONE_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.YELLOW, 2, 60, null,
				additive(SpectrumItems.STORM_STONE.get(), 8.0F, 2.0F, 0.01F),
				additive(SpectrumItems.SHIMMERSTONE_GEM.get(), 1.0F, 0.25F, 0.02F),
				additive(SpectrumItems.STARDUST.get(), 1.5F, 0.5F, 0.005F));
		grow(output, "spectrum/azurite", SpectrumItems.RAW_AZURITE.get(), SpectrumItems.PURE_AZURITE.get(), SpectrumBlocks.SMALL_AZURITE_BUD.get(), SpectrumBlocks.LARGE_AZURITE_BUD.get(), SpectrumBlocks.AZURITE_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.BLUE, 4, 300, SpectrumAdvancements.COLLECT_AZURITE,
				additive(Items.RAW_COPPER, 1.0F, 1.0F, 0.1F),
				additive(Items.COPPER_INGOT, 0.75F, 0.75F, 0.05F),
				additive(SpectrumItems.PURE_COPPER.get(), 0.5F, 0.5F, 0.01F));
		grow(output, "spectrum/bismuth", SpectrumItems.BISMUTH_FLAKE.get(), SpectrumItems.BISMUTH_CRYSTAL.get(), SpectrumBlocks.SMALL_BISMUTH_BUD.get(), SpectrumBlocks.LARGE_BISMUTH_BUD.get(), SpectrumBlocks.BISMUTH_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.CYAN, 4, 120, null,
				additive(SpectrumItems.BISMUTH_FLAKE.get(), 8.0F, 1.0F, 0.2F),
				additive(SpectrumItems.STARDUST.get(), 2.0F, 0.25F, 0.02F),
				additive(SpectrumItems.STAR_FRAGMENT.get(), 1.25F, 1.0F, 0.001F));
		grow(output, "spectrum/bloodstone", SpectrumItems.RAW_BLOODSTONE.get(), SpectrumItems.PURE_BLOODSTONE.get(), SpectrumBlocks.SMALL_BLOODSTONE_BUD.get(), SpectrumBlocks.LARGE_BLOODSTONE_BUD.get(), SpectrumBlocks.BLOODSTONE_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.RED, 4, 300, SpectrumAdvancements.UNLOCK_BLOODSTONE,
				additive(Items.SPIDER_EYE, 1.0F, 1.0F, 0.1F),
				additive(Items.FERMENTED_SPIDER_EYE, 0.75F, 0.75F, 0.05F),
				additive(Items.ARMADILLO_SCUTE, 0.5F, 0.5F, 0.01F));
		grow(output, "spectrum/malachite", SpectrumItems.RAW_MALACHITE.get(), SpectrumItems.PURE_MALACHITE.get(), SpectrumBlocks.SMALL_MALACHITE_BUD.get(), SpectrumBlocks.LARGE_MALACHITE_BUD.get(), SpectrumBlocks.MALACHITE_CLUSTER.get(), SpectrumFluids.LIQUID_CRYSTAL.get(), InkColors.WHITE, 4, 300, SpectrumAdvancements.COLLECT_MALACHITE,
				additive(SpectrumItems.MOONSTONE_POWDER.get(), 1.0F, 1.0F, 0.04F));
	}

	private static void grow(RecipeOutput output, String path, Item ingredient, Item byproduct, Block smallBud, Block largeBud, Block cluster, Fluid fluid, InkColor inkColor, int inkCostTier, int secondsPerGrowthStage, ResourceLocation requiredAdvancement, CrystallarieumAdditive... additives) {
		CrystallarieumRecipe recipe = new CrystallarieumRecipe(
				"", optionalLocation(requiredAdvancement), Optional.empty(), List.of(new ItemStack(byproduct)),
				Ingredient.of(ingredient), List.of(smallBud.defaultBlockState(), largeBud.defaultBlockState(), cluster.defaultBlockState()),
				secondsPerGrowthStage, inkColor, inkCostTier, false, List.of(additives), FluidIngredient.of(fluid)
		);
		output.accept(SpectrumCommon.locate("crystallarieum/" + path), recipe, null);
	}

	private static CrystallarieumAdditive additive(Item ingredient, float growthAccelerationMod, float inkConsumptionMod, float consumeChancePerSecond) {
		return new CrystallarieumAdditive(Ingredient.of(ingredient), growthAccelerationMod, inkConsumptionMod, consumeChancePerSecond);
	}

	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}
}