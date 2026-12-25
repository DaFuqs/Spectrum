package de.dafuqs.spectrum.data.recipe;


import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.Tags;
import de.dafuqs.spectrum.api.item.GemstoneColor;
import de.dafuqs.spectrum.api.predicate.item.InfusedBeveragePredicate;
import de.dafuqs.spectrum.api.recipe.IngredientStack;
import de.dafuqs.spectrum.blocks.decoration.GlowBlock;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullBlock;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullType;
import de.dafuqs.spectrum.blocks.pedestal.BuiltinGemstoneColor;
import de.dafuqs.spectrum.components.InfusedBeverageComponent;
import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.recipe.pedestal.*;
import de.dafuqs.spectrum.recipe.pedestal.dynamic.StarCandyRecipe;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.TagKey;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.ItemLike;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumPedestalRecipeProvider extends SpectrumRecipeProviderBase {
	private final CompletableFuture<HolderLookup.Provider> registries;

	public SpectrumPedestalRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
		this.registries = registries;
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		HolderLookup.Provider registryLookup = registries.join();
		generateTier1Recipes(output, registryLookup);
		generateTier2Recipes(output, registryLookup);
		generateTier3Recipes(output, registryLookup);
		generateTier4Recipes(output, registryLookup);
	}

	private static void generateTier1Recipes(RecipeOutput output, HolderLookup.Provider registries) {
		generateTier1ArrowsRecipes(output, registries);
		generateTier1RootRecipes(output, registries);
		generateTier1ColoredLampsRecipes(output, registries);
		generateTier1ColoredSymbolicsRecipes(output, registries);
		generateTier1DetectorsRecipes(output, registries);
		generateTier1DragonboneRecipes(output, registries);
		generateTier1FoodRecipes(output, registries);
		generateTier1GemstoneLightsRecipes(output, registries);
		generateTier1GlassRecipes(output, registries);
		generateTier1JadeVinesRecipes(output, registries);
		generateTier1JadeiteRecipes(output, registries);
		generateTier1NoxwoodRecipes(output, registries);
		generateTier1PylonsRecipes(output, registries);
		generateTier1ResplendentRecipes(output, registries);
		generateTier1SaplingsRecipes(output, registries);
		generateTier1ShimmerstoneLightsRecipes(output, registries);
		generateTier1ToolsRecipes(output, registries);
		generateTier1VanillaRecipes(output, registries);
		generateTier1WeepingGalaRecipes(output, registries);
	}

	private static void generateTier1ArrowsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/arrows/amethyst", new ShapedPedestalRecipe(
					"glass_arrows", optionalLocation(SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_ARROWS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('T', itemIngredient(Items.AMETHYST_SHARD, 1), 'M', itemIngredient(SpectrumItems.RAW_MALACHITE.get(), 1), 'S', itemIngredient(Items.STICK, 1), 'F', tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS, 1)), "TMT", " S ", " F "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.AMETHYST_GLASS_ARROW.get(), 4), 1F, 200, false, false
				));
		add(output, "tier1/arrows/citrine", new ShapedPedestalRecipe(
					"glass_arrows", optionalLocation(SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_ARROWS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('T', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'M', itemIngredient(SpectrumItems.RAW_MALACHITE.get(), 1), 'S', itemIngredient(Items.STICK, 1), 'F', tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS, 1)), "TMT", " S ", " F "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.CITRINE_GLASS_ARROW.get(), 4), 1F, 200, false, false
				));
		add(output, "tier1/arrows/malachite", new ShapedPedestalRecipe(
					"glass_arrows", optionalLocation(SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_ARROWS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.RAW_MALACHITE.get(), 1), 'S', itemIngredient(Items.STICK, 1), 'F', tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS, 1)), "M", "S", "F"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MALACHITE_GLASS_ARROW.get(), 4), 1F, 200, false, false
				));
		add(output, "tier1/arrows/moonstone", new ShapedPedestalRecipe(
					"glass_arrows", optionalLocation(SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_ARROWS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('T', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'M', itemIngredient(SpectrumItems.RAW_MALACHITE.get(), 1), 'S', itemIngredient(Items.STICK, 1), 'F', tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS, 1)), "TMT", " S ", " F "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MOONSTONE_GLASS_ARROW.get(), 4), 1F, 200, false, false
				));
		add(output, "tier1/arrows/onyx", new ShapedPedestalRecipe(
					"glass_arrows", optionalLocation(SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_ARROWS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('T', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'M', itemIngredient(SpectrumItems.RAW_MALACHITE.get(), 1), 'S', itemIngredient(Items.STICK, 1), 'F', tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS, 1)), "TMT", " S ", " F "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.ONYX_GLASS_ARROW.get(), 4), 1F, 200, false, false
				));
		add(output, "tier1/arrows/topaz", new ShapedPedestalRecipe(
					"glass_arrows", optionalLocation(SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_ARROWS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('T', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'M', itemIngredient(SpectrumItems.RAW_MALACHITE.get(), 1), 'S', itemIngredient(Items.STICK, 1), 'F', tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS, 1)), "TMT", " S ", " F "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.TOPAZ_GLASS_ARROW.get(), 4), 1F, 200, false, false
				));
	}

	private static void generateTier1RootRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/bag_of_holding", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_BAG_OF_HOLDING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('O', itemIngredient(Items.OBSIDIAN, 1), 'E', itemIngredient(Items.ENDER_EYE, 1), 'T', itemIngredient(SpectrumBlocks.RADIATING_ENDER.get(), 1)), "OOO", "TET", "OOO"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumItems.BAG_OF_HOLDING.get(), 1), 2F, 240, false, false
				));
		add(output, "tier1/block_detector", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_BLOCK_DETECTOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.STORM_STONE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'C', itemIngredient(Items.COPPER_INGOT, 1)), "CCC", "RSB", "BBB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.BLOCK_DETECTOR.get(), 1), 1F, 200, false, false
				));
		add(output, "tier1/block_placer", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_BLOCK_PLACER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('R', itemIngredient(Items.REDSTONE, 1), 'T', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'C', itemIngredient(Items.COPPER_INGOT, 1)), "CCC", "RTB", "BBB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.BLOCK_PLACER.get(), 1), 1F, 200, false, false
				));
		add(output, "tier1/bottle_of_fading", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCK_BOTTLE_OF_FADING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'F', itemIngredient(Items.FERMENTED_SPIDER_EYE, 1), 'C', itemIngredient(Items.BLAZE_POWDER, 1), 'B', tagIngredient(Tags.Items.DRINKS_HONEY, 1)), "FSF", "CBC", "FSF"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.BOTTLE_OF_FADING.get(), 1), 2F, 400, true, false
				));
		add(output, "tier1/bottle_of_fading_essence", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_BOTTLE_OF_FADING_ESSENCE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'F', itemIngredient(Items.FERMENTED_SPIDER_EYE, 1), 'C', itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 1), 'B', tagIngredient(Tags.Items.DRINKS_HONEY, 1)), "FSF", "CBC", "FSF"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.BOTTLE_OF_FADING.get(), 1), 2F, 400, true, false
				));
		add(output, "tier1/compacting_chest", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_COMPACTING_CHEST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('C', itemIngredient(Items.COPPER_INGOT, 1), 'B', itemIngredient(Items.COPPER_BLOCK, 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'I', itemIngredient(Items.IRON_INGOT, 1)), "CIC", "T T", "TBT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.COMPACTING_CHEST.get(), 1), 2F, 800, false, false
				));
		add(output, "tier1/crafting_tablet", new ShapedPedestalRecipe(
					"crafting_tablet", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_CRAFTING_TABLET), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "BB", "CC"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1), itemStack(SpectrumItems.CRAFTING_TABLET.get(), 1), 0.1F, 40, false, false
				));
		add(output, "tier1/crafting_tablet_mirrored", new ShapedPedestalRecipe(
					"crafting_tablet", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_CRAFTING_TABLET), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "CC", "BB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1), itemStack(SpectrumItems.CRAFTING_TABLET.get(), 1), 0.1F, 40, false, false
				));
		add(output, "tier1/ender_glass", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ENDER_GLASS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('E', itemIngredient(SpectrumBlocks.RADIATING_ENDER.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), " G ", "GEG", " G "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.ENDER_GLASS.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/glistering_melon_seeds", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_VEGETAL), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(Items.GOLD_INGOT, 1), 'M', itemIngredient(Items.MELON_SEEDS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1)), "VGV", "GMG", "VGV"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8), itemStack(SpectrumItems.GLISTERING_MELON_SEEDS.get(), 1), 1F, 200, false, false
				));
		add(output, "tier1/glow_phantom_frame", new ShapedPedestalRecipe(
					"phantom_frames", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_PHANTOM_FRAMES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('L', itemIngredient(Items.LEATHER, 1), 'S', itemIngredient(Items.STICK, 1), 'C', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'F', itemIngredient(Items.PHANTOM_MEMBRANE, 1), 'G', itemIngredient(Items.GLOW_INK_SAC, 1)), "SGS", "CLC", "SFS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumItems.GLOW_PHANTOM_FRAME.get(), 1), 0.5F, 80, false, false
				));
		add(output, "tier1/glow_vision_goggles", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_TRINKETS_GLOW_VISION_GOGGLES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(Items.GLOW_INK_SAC, 1), 'R', itemIngredient(Items.RABBIT_HIDE, 1)), "R R", "GRG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.GLOW_VISION_GOGGLES.get(), 1), 2F, 200, false, false
				));
		add(output, "tier1/heartbound_chest", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_HEARTBOUND_CHEST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(Items.PAPER, 1), 'W', tagIngredient(ItemTags.PLANKS, 1), 'G', itemIngredient(Items.GOLD_INGOT, 1)), "PPP", "WGW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.HEARTBOUND_CHEST.get(), 1), 1F, 120, false, false
				));
		add(output, "tier1/lava_sponge", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_LAVA_SPONGE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.LAVA_BUCKET, 1), 'M', itemIngredient(Items.MAGMA_BLOCK, 1), 'C', itemIngredient(Items.MAGMA_CREAM, 1)), "CMC", "MBM", "CMC"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.LAVA_SPONGE.get(), 1), 2F, 800, false, false
				));
		add(output, "tier1/pedestal_all_basic", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_CMY_PEDESTAL), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), itemIngredient(Items.AMETHYST_SHARD, 1), tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.PEDESTAL_ALL_BASIC.get(), 1), 4F, 200, false, true
				));
		add(output, "tier1/phantom_frame", new ShapedPedestalRecipe(
					"phantom_frames", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_PHANTOM_FRAMES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('L', itemIngredient(Items.LEATHER, 1), 'S', itemIngredient(Items.STICK, 1), 'C', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'F', itemIngredient(Items.PHANTOM_MEMBRANE, 1)), "SSS", "CLC", "SFS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.PHANTOM_FRAME.get(), 1), 0.5F, 80, false, false
				));
		add(output, "tier1/present", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_PRESENT), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(Items.PAPER, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'G', itemIngredient(Items.GUNPOWDER, 1)), "SSS", "PGP", "PPP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.PRESENT.get(), 1), 1F, 200, false, false
				));
		add(output, "tier1/primordial_campfire", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(SpectrumItems.DOOMBLOOM_SEED.get(), 1), 'L', tagIngredient(ItemTags.LOGS, 1), 'S', itemIngredient(Items.STICK, 1)), " S ", "S#S", "LLL"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8), itemStack(SpectrumBlocks.PRIMORDIAL_CAMPFIRE.get(), 1), 2F, 400, false, false
				));
		add(output, "tier1/redstone_calculator", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_REDSTONE_CALCULATOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('C', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'R', itemIngredient(Items.REDSTONE, 1), 'T', itemIngredient(Items.REDSTONE_TORCH, 1), 'S', itemIngredient(Items.STONE, 1)), "TCR", "SSS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.REDSTONE_CALCULATOR.get(), 1), 1F, 200, false, false
				));
		add(output, "tier1/redstone_sand", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_REDSTONE_SAND), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(Items.SAND, 1)), " R ", "RSR", " R "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.REDSTONE_SAND.get(), 1), 0.05F, 20, false, false
				));
		add(output, "tier1/redstone_timer", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_REDSTONE_TIMER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(Items.AMETHYST_SHARD, 1), 'R', itemIngredient(Items.REDSTONE, 1), 'T', itemIngredient(Items.REDSTONE_TORCH, 1), 'I', itemIngredient(Items.COPPER_INGOT, 1)), "TAR", "III"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.REDSTONE_TIMER.get(), 1), 1F, 200, false, false
				));
		add(output, "tier1/titration_barrel", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('C', tagIngredient(SpectrumItemTags.COLORED_PLANKS, 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1), 'I', itemIngredient(Items.IRON_INGOT, 1)), "CCC", "IPI", "CCC"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.TITRATION_BARREL.get(), 1), 0.5F, 160, false, false
				));
	}

	private static void generateTier1ColoredLampsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/colored_lamps/black", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_BLACK_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLACK_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 6), itemStack(SpectrumBlocks.BLACK_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/blue", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_BLUE_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 3, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.BLUE_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/brown", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_BROWN_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BROWN_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 3), itemStack(SpectrumBlocks.BROWN_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/cyan", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_CYAN_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 6), itemStack(SpectrumBlocks.CYAN_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/gray", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_GRAY_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GRAY_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 2, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.GRAY_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/green", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_GREEN_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.GREEN_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/light_blue", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_LIGHT_BLUE_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumBlocks.LIGHT_BLUE_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/light_gray", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_LIGHT_GRAY_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_GRAY_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.LIGHT_GRAY_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/lime", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_LIME_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIME_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.LIME_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/magenta", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_MAGENTA_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 6), itemStack(SpectrumBlocks.MAGENTA_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/orange", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_ORANGE_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.ORANGE_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.ORANGE_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/pink", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_PINK_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PINK_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.PINK_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/purple", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_PURPLE_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.PURPLE_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/red", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_RED_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.RED_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.RED_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/white", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_WHITE_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.WHITE_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 6), itemStack(SpectrumBlocks.WHITE_LAMP.get(), 2), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_lamps/yellow", new ShapedPedestalRecipe(
					"colored_lamps", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_YELLOW_LAMP), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 6), itemStack(SpectrumBlocks.YELLOW_LAMP.get(), 2), 0.5F, 40, false, false
				));
	}

	private static void generateTier1ColoredSymbolicsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/colored_symbolics/black_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BLACK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLACK_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 6), itemStack(SpectrumBlocks.BLACK_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/black_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BLACK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLACK_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 6), itemStack(SpectrumBlocks.BLACK_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/blue_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BLUE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 3, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.BLUE_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/blue_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BLUE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 3, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.BLUE_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/brown_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BROWN), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BROWN_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 3), itemStack(SpectrumBlocks.BROWN_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/brown_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BROWN), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BROWN_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 3), itemStack(SpectrumBlocks.BROWN_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/cyan_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_CYAN), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 6), itemStack(SpectrumBlocks.CYAN_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/cyan_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_CYAN), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 6), itemStack(SpectrumBlocks.CYAN_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/gray_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_GRAY), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GRAY_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 2, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.GRAY_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/gray_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_GRAY), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GRAY_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 2, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.GRAY_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/green_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_GREEN), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.GREEN_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/green_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_GREEN), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.GREEN_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/light_blue_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIGHT_BLUE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/light_blue_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIGHT_BLUE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/light_gray_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIGHT_GRAY), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_GRAY_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/light_gray_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIGHT_GRAY), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_GRAY_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/lime_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIME), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIME_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.LIME_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/lime_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIME), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIME_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.LIME_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/magenta_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_MAGENTA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 6), itemStack(SpectrumBlocks.MAGENTA_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/magenta_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_MAGENTA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 6), itemStack(SpectrumBlocks.MAGENTA_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/orange_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_ORANGE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.ORANGE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.ORANGE_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/orange_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_ORANGE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.ORANGE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.ORANGE_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/pink_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_PINK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PINK_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.PINK_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/pink_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_PINK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PINK_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.PINK_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/purple_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_PURPLE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.PURPLE_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/purple_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_PURPLE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.PURPLE_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/red_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_RED), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.RED_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.RED_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/red_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_RED), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.RED_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.RED_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/white_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_WHITE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.WHITE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 6), itemStack(SpectrumBlocks.WHITE_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/white_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_WHITE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.WHITE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 6), itemStack(SpectrumBlocks.WHITE_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/yellow_symbolic_basalt", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_YELLOW), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 6), itemStack(SpectrumBlocks.YELLOW_SYMBOLIC_BASALT.get(), 4), 0.5F, 40, false, false
				));
		add(output, "tier1/colored_symbolics/yellow_symbolic_calcite", new ShapedPedestalRecipe(
					"symbolics", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_YELLOW), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SPS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 6), itemStack(SpectrumBlocks.YELLOW_SYMBOLIC_CALCITE.get(), 4), 0.5F, 40, false, false
				));
	}

	private static void generateTier1DetectorsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/detectors/creature_detector", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_CREATURE_DETECTOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.GLASS, 1), 'C', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'Q', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'S', tagIngredient(ItemTags.WOODEN_SLABS, 1)), "BBB", "CQC", "SSS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.CREATURE_DETECTOR.get(), 1), 2F, 80, false, false
				));
		add(output, "tier1/detectors/item_detector", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_ITEM_DETECTOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.GLASS, 1), 'C', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'Q', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'S', tagIngredient(ItemTags.WOODEN_SLABS, 1)), "BBB", "CQC", "SSS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.ITEM_DETECTOR.get(), 1), 2F, 80, false, false
				));
		add(output, "tier1/detectors/light_level_detector", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_LIGHT_LEVEL_DETECTOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.GLASS, 1), 'C', itemIngredient(Items.AMETHYST_SHARD, 1), 'Q', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'S', tagIngredient(ItemTags.WOODEN_SLABS, 1)), "BBB", "CQC", "SSS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.LIGHT_LEVEL_DETECTOR.get(), 1), 2F, 80, false, false
				));
		add(output, "tier1/detectors/player_detector", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_PLAYER_DETECTOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.GLASS, 1), 'C', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'Q', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'S', tagIngredient(ItemTags.WOODEN_SLABS, 1)), "BBB", "CQC", "SSS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.PLAYER_DETECTOR.get(), 1), 2F, 80, false, false
				));
		add(output, "tier1/detectors/weather_detector", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_WEATHER_DETECTOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.GLASS, 1), 'C', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'Q', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'S', tagIngredient(ItemTags.WOODEN_SLABS, 1)), "BBB", "CQC", "SSS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.WEATHER_DETECTOR.get(), 1), 2F, 80, false, false
				));
	}

	private static void generateTier1DragonboneRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/dragonbone/bone_ash_brick_slab", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.BONE_ASH_BRICKS.get(), 1)), "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_BRICK_SLAB.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_brick_stairs", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.BONE_ASH_BRICKS.get(), 1)), "W  ", "WW ", "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_brick_wall", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.BONE_ASH_BRICKS.get(), 1)), "WWW", "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_BRICK_WALL.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_bricks", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1)), "WW", "WW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_BRICKS.get(), 4), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_shingles", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1), 'B', itemIngredient(SpectrumItems.DRAGONBONE_CHUNK.get(), 1)), "#  ", "#B ", "##B"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_SHINGLES.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_tile_slab", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.BONE_ASH_TILES.get(), 1)), "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_TILE_SLAB.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_tile_stairs", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.BONE_ASH_TILES.get(), 1)), "W  ", "WW ", "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_TILE_STAIRS.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_tile_wall", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.BONE_ASH_TILES.get(), 1)), "WWW", "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_TILE_WALL.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/bone_ash_tiles", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.BONE_ASH_BRICKS.get(), 1)), "WW", "WW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.BONE_ASH_TILES.get(), 4), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/polished_bone_ash", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(SpectrumItems.BONE_ASH.get(), 1)), "###", "###", "###"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/polished_bone_ash_pillar", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1)), "#", "#"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.POLISHED_BONE_ASH_PILLAR.get(), 2), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/polished_bone_ash_slab", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1)), "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.POLISHED_BONE_ASH_SLAB.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/polished_bone_ash_stairs", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1)), "W  ", "WW ", "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.get(), 6), 0F, 200, false, true
				));
		add(output, "tier1/dragonbone/polished_bone_ash_wall", new ShapedPedestalRecipe(
					"bone_ash_blocks", optionalLocation(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1)), "WWW", "WWW"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.POLISHED_BONE_ASH_WALL.get(), 6), 0F, 200, false, true
				));
	}

	private static void generateTier1FoodRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/food/ashen_tart", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TARTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'B', itemIngredient(Items.SWEET_BERRIES, 1)), "JBJ", "EME", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumItems.ASHEN_TART.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/bagnun", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.CRAWFISH.get(), 1), 'B', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'J', tagIngredient(Tags.Items.MUSHROOMS, 1), 'M', itemIngredient(SpectrumItems.JADE_WINE.get(), 1), 'E', itemIngredient(SpectrumItems.MYCEYLON.get(), 1)), "EBE", "JMJ", "AAA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.BAGNUN.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/banyash", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.CRAWFISH.get(), 1), 'J', itemIngredient(Items.SWEET_BERRIES, 1), 'E', tagIngredient(Tags.Items.MUSHROOMS, 1), 'M', infusedBeverageIngredient("rum", 10505507, 1), 'B', itemIngredient(SpectrumItems.PRICKLY_BAYLEAF.get(), 1)), "JBJ", "EME", "AAA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.BANYASH.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/berliner", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumItems.FRESH_CHOCOLATE.get(), 1), 'E', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'C', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'S', infusedBeverageIngredient("sawblade_holly_liquor", 13723654, 1)), "CCC", "XSX", "EEE"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.BERLINER.get(), 1), 0.2F, 80, false, false
				));
		add(output, "tier1/food/bodacious_berry_bar", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_BODACIOUS_BERRY_BAR), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('L', infusedBeverageIngredient("berry_liquor", 16729462, 1), 'H', tagIngredient(Tags.Items.DRINKS_HONEY, 1), 'B', itemIngredient(Items.SWEET_BERRIES, 1), 'M', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'C', itemIngredient(SpectrumItems.FRESH_CHOCOLATE.get(), 1)), "CHC", "BLB", "CMC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.BODACIOUS_BERRY_BAR.get(), 4), 1F, 300, false, false
				));
		add(output, "tier1/food/chauve_souris_au_vin", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('V', itemIngredient(SpectrumItems.JADE_WINE.get(), 1), 'F', itemIngredient(SpectrumItems.LIZARD_MEAT.get(), 1), 'A', itemIngredient(SpectrumItems.GLASS_PEACH.get(), 1), 'E', itemIngredient(SpectrumItems.JADEITE_PETALS.get(), 1), 'P', itemIngredient(SpectrumItems.FRESH_CHOCOLATE.get(), 1)), "EEE", "APA", "FVF"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.CHAUVE_SOURIS_AU_VIN.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/crawfish_cocktail", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.CRAWFISH.get(), 1), 'J', itemIngredient(SpectrumItems.MYCEYLON.get(), 1), 'E', itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 1), 'B', itemIngredient(SpectrumItems.GLASS_PEACH.get(), 1)), "AAA", "BEJ"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.CRAWFISH_COCKTAIL.get(), 3), 1F, 160, false, false
				));
		add(output, "tier1/food/cream_pastry", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(Tags.Items.DRINKS_HONEY, 1), 'E', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'C', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'X', tagIngredient(Tags.Items.EGGS, 1)), "ESE", "CCC", "EXE"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.CREAM_PASTRY.get(), 5), 0.2F, 80, false, false
				));
		add(output, "tier1/food/demon_trifle", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_DEMON_TRIFLE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'B', itemIngredient(Items.BONE_MEAL, 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'O', itemIngredient(SpectrumItems.BLOODBOIL_SYRUP.get(), 1)), "JOJ", "BEB", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.DEMON_TRIFLE.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/dragonbone_broth", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_DRAGONBONE_BROTH), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('Y', itemIngredient(SpectrumItems.PRICKLY_BAYLEAF.get(), 1), 'D', itemIngredient(SpectrumItems.DRAGONBONE_CHUNK.get(), 1), 'V', tagIngredient(SpectrumItemTags.FRUITS, 1), 'B', itemIngredient(Items.BOWL, 1)), "YYY", "DDD", "VBV"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.DRAGONBONE_BROTH.get(), 1), 2F, 120, false, false
				));
		add(output, "tier1/food/fishcake", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.CRAWFISH.get(), 1), 'K', itemIngredient(SpectrumItems.KOI.get(), 1), 'F', tagIngredient(Tags.Items.FOODS_RAW_FISH, 1), 'E', itemIngredient(SpectrumItems.MYCEYLON.get(), 1)), "KAK", "AEA", "FFF"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.FISHCAKE.get(), 3), 1F, 160, false, false
				));
		add(output, "tier1/food/hare_roast_beer", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('E', tagIngredient(Tags.Items.MUSHROOMS, 1), 'J', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'A', itemIngredient(Items.POTATO, 1), 'M', infusedBeverageIngredient("beer", 16762703, 1), 'H', itemIngredient(Items.COOKED_RABBIT, 1)), "JJJ", "EME", "AHA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.HARE_ROAST.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/hare_roast_malt", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('E', tagIngredient(Tags.Items.MUSHROOMS, 1), 'J', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'A', itemIngredient(Items.POTATO, 1), 'M', infusedBeverageIngredient("malt_beer", 8272724, 1), 'H', itemIngredient(Items.COOKED_RABBIT, 1)), "JJJ", "EME", "AHA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.HARE_ROAST.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/hare_roast_porter", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('E', tagIngredient(Tags.Items.MUSHROOMS, 1), 'J', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'A', itemIngredient(Items.POTATO, 1), 'M', infusedBeverageIngredient("porter", 4857125, 1), 'H', itemIngredient(Items.COOKED_RABBIT, 1)), "JJJ", "EME", "AHA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.HARE_ROAST.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/honey_pastry", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'H', tagIngredient(Tags.Items.DRINKS_HONEY, 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'S', itemIngredient(Items.SUGAR, 1)), " H ", "SES", "AAA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.HONEY_PASTRY.get(), 1), 1F, 80, false, false
				));
		add(output, "tier1/food/jaramel_tart", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TARTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1)), "J J", "EME", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.JARAMEL_TART.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/jaramel_trifle", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TRIFLES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'B', itemIngredient(Items.BONE_MEAL, 1), 'E', tagIngredient(Tags.Items.EGGS, 1)), "J J", "BEB", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.JARAMEL_TRIFLE.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/lucky_roll", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_LUCKY_ROLL), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'C', itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'S', itemIngredient(Items.SUGAR, 1)), "SCS", "AMA", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.LUCKY_ROLL.get(), 2), 0.5F, 200, false, false
				));
		add(output, "tier1/food/meatloaf", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('E', itemIngredient(SpectrumItems.LIZARD_MEAT.get(), 1), 'A', itemIngredient(Items.BEETROOT, 1), 'M', itemIngredient(SpectrumItems.MYCEYLON.get(), 1), 'H', tagIngredient(Tags.Items.DRINKS_HONEY, 1), 'J', infusedBeverageIngredient("malt_beer", 8272724, 1)), "AHA", "EME", "JEJ"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MEATLOAF.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/meatloaf_sandwich", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(SpectrumItems.MEATLOAF.get(), 1), itemIngredient(Items.BREAD, 1), itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MEATLOAF_SANDWICH.get(), 4), 0.2F, 80, false, false
				));
		add(output, "tier1/food/mellow_shallot_soup", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.GERMINATED_JADE_VINE_BULB.get(), 1), 'B', itemIngredient(SpectrumBlocks.JADEITE_LOTUS_BULB.get(), 1), 'C', itemIngredient(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.get(), 1), 'J', itemIngredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 1), 'E', itemIngredient(SpectrumItems.MOONSTRUCK_NECTAR.get(), 1), 'R', itemIngredient(SpectrumItems.AQUA_REGIA.get(), 1)), " R ", "ABC", "JEJ"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MELLOW_SHALLOT_SOUP.get(), 4), 1F, 160, false, false
				));
		add(output, "tier1/food/monster_trifle", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TRIFLES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'B', itemIngredient(Items.BONE_MEAL, 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "JQJ", "BEB", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.MONSTER_TRIFLE.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/myceylon_apple_pie", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_MYCEYLON_PASTRIES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('Y', itemIngredient(SpectrumItems.MYCEYLON.get(), 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'S', itemIngredient(Items.SUGAR, 1), 'P', itemIngredient(Items.PUMPKIN, 1), 'A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1)), "YPY", "SMS", "AAA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MYCEYLON_PUMPKIN_PIE.get(), 1), 2F, 120, false, false
				));
		add(output, "tier1/food/myceylon_cookie", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_MYCEYLON_PASTRIES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('Y', itemIngredient(SpectrumItems.MYCEYLON.get(), 1), 'A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1)), "AYA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MYCEYLON_COOKIE.get(), 8), 1F, 120, false, false
				));
		add(output, "tier1/food/myceylon_pumpkin_pie", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_MYCEYLON_PASTRIES), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('Y', itemIngredient(SpectrumItems.MYCEYLON.get(), 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'S', itemIngredient(Items.SUGAR, 1), 'P', itemIngredient(Items.APPLE, 1), 'A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1)), "YPY", "SMS", "AAA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.MYCEYLON_APPLE_PIE.get(), 1), 2F, 120, false, false
				));
		add(output, "tier1/food/peaches_flambe", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('V', itemIngredient(SpectrumItems.NECTERED_VIOGNIER.get(), 1), 'F', itemIngredient(SpectrumItems.MYCEYLON.get(), 1), 'K', itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 1), 'A', itemIngredient(SpectrumItems.PEACH_JAM.get(), 1), 'E', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'P', itemIngredient(SpectrumItems.GLASS_PEACH.get(), 1)), "KVK", "AEA", "FPF"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.PEACHES_FLAMBE.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/puff_tart", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TARTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'D', itemIngredient(Items.DRAGON_BREATH, 1)), "JDJ", "EME", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.PUFF_TART.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/rabbit_cream_pie", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.MYCEYLON.get(), 1), 'E', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'C', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'X', itemIngredient(SpectrumItems.JADEITE_PETALS.get(), 1), 'M', itemIngredient(SpectrumItems.JADE_WINE.get(), 1)), "SXS", "CMC", "EEE"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.RABBIT_CREAM_PIE.get(), 2), 0.2F, 80, false, false
				));
		add(output, "tier1/food/salted_jaramel_tart", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TARTS), optionalLocation(SpectrumAdvancements.ROOT_CRAFT_SALTED_JARAMEL_TRIFLE_OR_TART), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'G', itemIngredient(Items.GHAST_TEAR, 1)), "JGJ", "EME", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.SALTED_JARAMEL_TART.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/salted_jaramel_trifle", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TRIFLES), optionalLocation(SpectrumAdvancements.ROOT_CRAFT_SALTED_JARAMEL_TRIFLE_OR_TART), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'B', itemIngredient(Items.BONE_MEAL, 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'G', itemIngredient(Items.GHAST_TEAR, 1)), "JGJ", "BEB", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.SALTED_JARAMEL_TRIFLE.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/scone", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), tagIngredient(Tags.Items.EGGS, 1), itemIngredient(Items.SWEET_BERRIES, 1), itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.SCONE.get(), 2), 1F, 50, false, false
				));
		add(output, "tier1/food/slushslide", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(SpectrumItems.FRESH_CHOCOLATE.get(), 1), itemIngredient(SpectrumItems.MYCEYLON.get(), 1), itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), infusedBeverageIngredient("sawblade_holly_liquor", 13723654, 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.SLUSHSLIDE.get(), 2), 0.2F, 80, false, false
				));
		add(output, "tier1/food/star_candy", new StarCandyRecipe());
		add(output, "tier1/food/triple_meat_pot_pie", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TRIPLE_MEAT_POT_PIE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'C', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'M', tagIngredient(SpectrumItemTags.COMMON_MEATS, 1), 'F', tagIngredient(SpectrumItemTags.WATER_MEATS, 1), 'L', tagIngredient(SpectrumItemTags.LEAN_MEATS, 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'W', tagIngredient(SpectrumItemTags.DRINKABLE_SPIRITS, 1)), "ECE", "MFL", "AWA"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.TRIPLE_MEAT_POT_PIE.get(), 1), 4F, 120, false, false
				));
		add(output, "tier1/food/triple_meat_pot_stew", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TRIPLE_MEAT_POT_STEW), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PRICKLY_BAYLEAF.get(), 1), 'C', itemIngredient(SpectrumItems.CLOTTED_CREAM.get(), 1), 'M', tagIngredient(SpectrumItemTags.COMMON_MEATS, 1), 'F', tagIngredient(SpectrumItemTags.WATER_MEATS, 1), 'L', tagIngredient(SpectrumItemTags.LEAN_MEATS, 1), 'W', tagIngredient(SpectrumItemTags.DRINKABLE_SPIRITS, 1), 'B', itemIngredient(Items.BOWL, 1)), "PWP", "MFL", "CBC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.TRIPLE_MEAT_POT_STEW.get(), 1), 4F, 120, false, false
				));
		add(output, "tier1/food/weeping_tart", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TARTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'K', itemIngredient(Items.KELP, 1)), "JKJ", "EME", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.WEEPING_TART.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/food/whispy_tart", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_FOOD_TARTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.AMARANTH_GRAINS.get(), 1), 'J', itemIngredient(SpectrumItems.JARAMEL.get(), 1), 'E', tagIngredient(Tags.Items.EGGS, 1), 'M', tagIngredient(Tags.Items.DRINKS_MILK, 1), 'G', itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 1)), "JGJ", "EME", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.WHISPY_TART.get(), 1), 1F, 160, false, false
				));
	}

	private static void generateTier1GemstoneLightsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/gemstone_lights/amethyst_basalt_light", new ShapedPedestalRecipe(
					"amethyst_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_AMETHYST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.AMETHYST_BLOCK, 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.AMETHYST_BASALT_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/amethyst_calcite_light", new ShapedPedestalRecipe(
					"amethyst_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_AMETHYST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.AMETHYST_BLOCK, 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.AMETHYST_CALCITE_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/citrine_basalt_light", new ShapedPedestalRecipe(
					"citrine_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_CITRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.CITRINE_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.CITRINE_BASALT_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/citrine_calcite_light", new ShapedPedestalRecipe(
					"citrine_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_CITRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.CITRINE_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.CITRINE_CALCITE_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/moonstone_basalt_light", new ShapedPedestalRecipe(
					"moonstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.MOONSTONE_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.MOONSTONE_BASALT_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/moonstone_calcite_light", new ShapedPedestalRecipe(
					"moonstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.MOONSTONE_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.MOONSTONE_CALCITE_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/onyx_basalt_light", new ShapedPedestalRecipe(
					"onyx_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.ONYX_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ONYX_BASALT_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/onyx_calcite_light", new ShapedPedestalRecipe(
					"onyx_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.ONYX_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ONYX_CALCITE_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/topaz_basalt_light", new ShapedPedestalRecipe(
					"topaz_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_TOPAZ), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.TOPAZ_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.TOPAZ_BASALT_LIGHT.get(), 4), 0.3F, 40, false, false
				));
		add(output, "tier1/gemstone_lights/topaz_calcite_light", new ShapedPedestalRecipe(
					"topaz_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_TOPAZ), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.TOPAZ_BLOCK.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "TTT", "BSB", "TTT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.TOPAZ_CALCITE_LIGHT.get(), 4), 0.3F, 40, false, false
				));
	}

	private static void generateTier1GlassRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/glass/amethyst_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_AMETHYST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(Items.AMETHYST_SHARD, 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PPP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.AMETHYST_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/amethyst_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_AMETHYST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.AMETHYST_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.AMETHYST_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_amethyst_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_AMETHYST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(Items.AMETHYST_SHARD, 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PGP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.CHISELED_AMETHYST_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_amethyst_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_AMETHYST), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.CHISELED_AMETHYST_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHISELED_AMETHYST_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_citrine_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_CITRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PGP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.CHISELED_CITRINE_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_citrine_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_CITRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.CHISELED_CITRINE_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHISELED_CITRINE_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_moonstone_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PGP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.CHISELED_MOONSTONE_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_moonstone_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.CHISELED_MOONSTONE_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHISELED_MOONSTONE_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_onyx_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.CREATE_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PGP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.CHISELED_ONYX_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_onyx_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.CREATE_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.CHISELED_ONYX_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHISELED_ONYX_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_topaz_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_TOPAZ), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PGP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.CHISELED_TOPAZ_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/chiseled_topaz_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_TOPAZ), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.CHISELED_TOPAZ_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHISELED_TOPAZ_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/citrine_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_CITRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PPP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.CITRINE_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/citrine_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_CITRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.CITRINE_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CITRINE_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/hummingstone_glass_pane", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_HUMMINGSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.HUMMINGSTONE_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.HUMMINGSTONE_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/moonstone_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PPP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.MOONSTONE_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/moonstone_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.MOONSTONE_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.MOONSTONE_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/onyx_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.CREATE_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PPP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ONYX_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/onyx_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.CREATE_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.ONYX_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.ONYX_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
		add(output, "tier1/glass/radiant_glass", new ShapedPedestalRecipe(
					"radiant_glass", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_RADIANT_GLASS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(Items.GLASS, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " S ", "SGS", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.RADIANT_GLASS.get(), 2), 0.5F, 80, false, false
				));
		add(output, "tier1/glass/radiant_glass_pane", new ShapedPedestalRecipe(
					"radiant_glass", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_RADIANT_GLASS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.RADIANT_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.RADIANT_GLASS_PANE.get(), 16), 0.1F, 80, false, false
				));
		add(output, "tier1/glass/topaz_glass", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_TOPAZ), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PPP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.TOPAZ_GLASS.get(), 8), 1F, 20, false, false
				));
		add(output, "tier1/glass/topaz_glass_pane", new ShapedPedestalRecipe(
					"gemstone_glass", optionalLocation(SpectrumAdvancements.COLLECT_TOPAZ), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumBlocks.TOPAZ_GLASS.get(), 1)), "GGG", "GGG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.TOPAZ_GLASS_PANE.get(), 16), 0.1F, 20, false, false
				));
	}

	private static void generateTier1JadeVinesRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/jade_vines/jade_petals_from_petal_block", new ShapelessPedestalRecipe(
					"jade_decorations", optionalLocation(SpectrumAdvancements.COLLECT_JADE_VINE_PETALS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.JADE_VINE_PETALS.get(), 4), 0F, 40, false, true
				));
		add(output, "tier1/jade_vines/jade_vine_petal_block", new ShapedPedestalRecipe(
					"jade_decorations", optionalLocation(SpectrumAdvancements.COLLECT_JADE_VINE_PETALS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumItems.JADE_VINE_PETALS.get(), 1)), "XX", "XX"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.get(), 1), 0F, 40, false, true
				));
		add(output, "tier1/jade_vines/jade_vine_petal_carpet", new ShapedPedestalRecipe(
					"jade_decorations", optionalLocation(SpectrumAdvancements.COLLECT_JADE_VINE_PETALS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.get(), 1)), "XX"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.JADE_VINE_PETAL_CARPET.get(), 3), 0F, 40, false, false
				));
	}

	private static void generateTier1JadeiteRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/jadeite/jadeite_petal_block", new ShapedPedestalRecipe(
					"jadeite_decorations", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_JADEITE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumItems.JADEITE_PETALS.get(), 1)), "XX", "XX"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.JADEITE_PETAL_BLOCK.get(), 1), 0F, 40, false, true
				));
		add(output, "tier1/jadeite/jadeite_petal_carpet", new ShapedPedestalRecipe(
					"jadeite_decorations", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_JADEITE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumBlocks.JADEITE_PETAL_BLOCK.get(), 1)), "XX"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.JADEITE_PETAL_CARPET.get(), 3), 0F, 40, false, false
				));
		add(output, "tier1/jadeite/jadeite_petals_from_petal_block", new ShapelessPedestalRecipe(
					"jadeite_decorations", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_JADEITE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(SpectrumBlocks.JADEITE_PETAL_BLOCK.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.JADEITE_PETALS.get(), 4), 0F, 40, false, true
				));
	}

	private static void generateTier1NoxwoodRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/noxwood/chestnut_amphora", new ShapedPedestalRecipe(
					"noxwood_amphoras", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.CHESTNUT_NOXWOOD_SLAB.get(), 1), 'P', itemIngredient(SpectrumBlocks.CHESTNUT_NOXWOOD_PLANKS.get(), 1), 'I', itemIngredient(Items.COPPER_INGOT, 1), 'A', itemIngredient(Items.PAPER, 1)), "SAS", "I I", "PSP"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHESTNUT_NOXWOOD_AMPHORA.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/chestnut_lamp", new ShapedPedestalRecipe(
					"noxwood_lamps", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.CHESTNUT_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.CHESTNUT_NOXCAP_GILLS.get(), 1), 'I', itemIngredient(Items.COPPER_INGOT, 1), 'X', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SSS", "GXG", "III"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHESTNUT_NOXWOOD_LAMP.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/chestnut_lantern", new ShapedPedestalRecipe(
					"noxwood_lanterns", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.CHESTNUT_NOXWOOD_SLAB.get(), 1), 'G', itemIngredient(SpectrumBlocks.CHESTNUT_NOXCAP_GILLS.get(), 1), 'C', itemIngredient(SpectrumBlocks.CHESTNUT_NOXCAP_BLOCK.get(), 1), 'I', itemIngredient(Items.COPPER_INGOT, 1), 'H', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " S ", "GHG", "CIC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHESTNUT_NOXWOOD_LANTERN.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/chestnut_light", new ShapedPedestalRecipe(
					"noxwood_lights", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.CHESTNUT_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.CHESTNUT_NOXCAP_GILLS.get(), 1), 'X', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "SSS", "GXG", "SSS"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHESTNUT_NOXWOOD_LIGHT.get(), 4), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/chestnut_pillar", new ShapedPedestalRecipe(
					"noxwood_decorations", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.CHESTNUT_NOXCAP_STEMS, 1), 'C', itemIngredient(SpectrumBlocks.CHESTNUT_NOXCAP_BLOCK.get(), 1)), "CC", "SS", "CC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CHESTNUT_NOXWOOD_PILLAR.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/ebony_amphora", new ShapedPedestalRecipe(
					"noxwood_amphoras", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.EBONY_NOXWOOD_SLAB.get(), 1), 'P', itemIngredient(SpectrumBlocks.EBONY_NOXWOOD_PLANKS.get(), 1), 'I', itemIngredient(Items.IRON_INGOT, 1), 'A', itemIngredient(Items.PAPER, 1)), "SAS", "I I", "PSP"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.EBONY_NOXWOOD_AMPHORA.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/ebony_lamp", new ShapedPedestalRecipe(
					"noxwood_lamps", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.EBONY_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.EBONY_NOXCAP_GILLS.get(), 1), 'I', itemIngredient(Items.IRON_INGOT, 1), 'X', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SSS", "GXG", "III"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.EBONY_NOXWOOD_LAMP.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/ebony_lantern", new ShapedPedestalRecipe(
					"noxwood_lanterns", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.EBONY_NOXWOOD_SLAB.get(), 1), 'G', itemIngredient(SpectrumBlocks.EBONY_NOXCAP_GILLS.get(), 1), 'C', itemIngredient(SpectrumBlocks.EBONY_NOXCAP_BLOCK.get(), 1), 'I', itemIngredient(Items.IRON_INGOT, 1), 'H', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " S ", "GHG", "CIC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.EBONY_NOXWOOD_LANTERN.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/ebony_light", new ShapedPedestalRecipe(
					"noxwood_lights", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.EBONY_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.EBONY_NOXCAP_GILLS.get(), 1), 'X', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "SSS", "GXG", "SSS"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.EBONY_NOXWOOD_LIGHT.get(), 4), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/ebony_pillar", new ShapedPedestalRecipe(
					"noxwood_decorations", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.EBONY_NOXCAP_STEMS, 1), 'C', itemIngredient(SpectrumBlocks.EBONY_NOXCAP_BLOCK.get(), 1)), "CC", "SS", "CC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.EBONY_NOXWOOD_PILLAR.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/ivory_amphora", new ShapedPedestalRecipe(
					"noxwood_amphoras", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.IVORY_NOXWOOD_SLAB.get(), 1), 'P', itemIngredient(SpectrumBlocks.IVORY_NOXWOOD_PLANKS.get(), 1), 'I', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'A', itemIngredient(Items.PAPER, 1)), "SAS", "I I", "PSP"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.IVORY_NOXWOOD_AMPHORA.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/ivory_lamp", new ShapedPedestalRecipe(
					"noxwood_lamps", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.IVORY_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.IVORY_NOXCAP_GILLS.get(), 1), 'I', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'X', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SSS", "GXG", "III"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.IVORY_NOXWOOD_LAMP.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/ivory_lantern", new ShapedPedestalRecipe(
					"noxwood_lanterns", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.IVORY_NOXWOOD_SLAB.get(), 1), 'G', itemIngredient(SpectrumBlocks.IVORY_NOXCAP_GILLS.get(), 1), 'C', itemIngredient(SpectrumBlocks.IVORY_NOXCAP_BLOCK.get(), 1), 'I', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'H', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " S ", "GHG", "CIC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.IVORY_NOXWOOD_LANTERN.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/ivory_light", new ShapedPedestalRecipe(
					"noxwood_lights", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.IVORY_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.IVORY_NOXCAP_GILLS.get(), 1), 'X', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "SSS", "GXG", "SSS"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.IVORY_NOXWOOD_LIGHT.get(), 4), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/ivory_pillar", new ShapedPedestalRecipe(
					"noxwood_decorations", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.IVORY_NOXCAP_STEMS, 1), 'C', itemIngredient(SpectrumBlocks.IVORY_NOXCAP_BLOCK.get(), 1)), "CC", "SS", "CC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.IVORY_NOXWOOD_PILLAR.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/slate_amphora", new ShapedPedestalRecipe(
					"noxwood_amphoras", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.SLATE_NOXWOOD_SLAB.get(), 1), 'P', itemIngredient(SpectrumBlocks.SLATE_NOXWOOD_PLANKS.get(), 1), 'I', itemIngredient(Items.PRISMARINE_CRYSTALS, 1), 'A', itemIngredient(Items.PAPER, 1)), "SAS", "I I", "PSP"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.SLATE_NOXWOOD_AMPHORA.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/slate_lamp", new ShapedPedestalRecipe(
					"noxwood_lamps", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.SLATE_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.SLATE_NOXCAP_GILLS.get(), 1), 'I', itemIngredient(Items.PRISMARINE_CRYSTALS, 1), 'X', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SSS", "GXG", "III"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.SLATE_NOXWOOD_LAMP.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/slate_lantern", new ShapedPedestalRecipe(
					"noxwood_lanterns", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.SLATE_NOXWOOD_SLAB.get(), 1), 'G', itemIngredient(SpectrumBlocks.SLATE_NOXCAP_GILLS.get(), 1), 'C', itemIngredient(SpectrumBlocks.SLATE_NOXCAP_BLOCK.get(), 1), 'I', itemIngredient(Items.PRISMARINE_CRYSTALS, 1), 'H', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " S ", "GHG", "CIC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.SLATE_NOXWOOD_LANTERN.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/noxwood/slate_light", new ShapedPedestalRecipe(
					"noxwood_lights", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.SLATE_NOXCAP_STEM.get(), 1), 'G', itemIngredient(SpectrumBlocks.SLATE_NOXCAP_GILLS.get(), 1), 'X', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "SSS", "GXG", "SSS"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.SLATE_NOXWOOD_LIGHT.get(), 4), 0.1F, 80, false, false
				));
		add(output, "tier1/noxwood/slate_pillar", new ShapedPedestalRecipe(
					"noxwood_decorations", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.SLATE_NOXCAP_STEMS, 1), 'C', itemIngredient(SpectrumBlocks.SLATE_NOXCAP_BLOCK.get(), 1)), "CC", "SS", "CC"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.SLATE_NOXWOOD_PILLAR.get(), 2), 0.1F, 80, false, false
				));
	}

	private static void generateTier1PylonsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/pylons/amethyst", new ShapedPedestalRecipe(
					"pylons", optionalLocation(SpectrumAdvancements.UNLOCKS_PYLONS_AMETHYST_PYLON), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SSS", "XYX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumBlocks.AMETHYST_PYLON.get(), 1), 1F, 40, false, false
				));
		add(output, "tier1/pylons/citrine", new ShapedPedestalRecipe(
					"pylons", optionalLocation(SpectrumAdvancements.UNLOCKS_PYLONS_CITRINE_PYLON), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SSS", "XYX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.CITRINE_PYLON.get(), 1), 1F, 40, false, false
				));
		add(output, "tier1/pylons/moonstone", new ShapedPedestalRecipe(
					"pylons", optionalLocation(SpectrumAdvancements.UNLOCKS_PYLONS_MOONSTONE_PYLON), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SSS", "XYX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 2), itemStack(SpectrumBlocks.MOONSTONE_PYLON.get(), 1), 1F, 40, false, false
				));
		add(output, "tier1/pylons/onyx", new ShapedPedestalRecipe(
					"pylons", optionalLocation(SpectrumAdvancements.UNLOCKS_PYLONS_ONYX_PYLON), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SSS", "XYX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.ONYX_PYLON.get(), 1), 1F, 40, false, false
				));
		add(output, "tier1/pylons/topaz", new ShapedPedestalRecipe(
					"pylons", optionalLocation(SpectrumAdvancements.UNLOCKS_PYLONS_TOPAZ_PYLON), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), " S ", "SSS", "XYX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2), itemStack(SpectrumBlocks.TOPAZ_PYLON.get(), 1), 1F, 40, false, false
				));
	}

	private static void generateTier1ResplendentRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/resplendent/bed", new ShapedPedestalRecipe(
					"resplendent_decorations", optionalLocation(SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('F', itemIngredient(SpectrumBlocks.RESPLENDENT_BLOCK.get(), 1), '#', tagIngredient(ItemTags.PLANKS, 1)), "FFF", "###"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.RESPLENDENT_BED.get(), 1), 0.1F, 40, false, false
				));
		add(output, "tier1/resplendent/block", new ShapedPedestalRecipe(
					"resplendent_decorations", optionalLocation(SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumItems.RESPLENDENT_FEATHER.get(), 1)), "GG", "GG"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.RESPLENDENT_BLOCK.get(), 1), 0F, 40, false, true
				));
		add(output, "tier1/resplendent/carpet_from_blocks", new ShapedPedestalRecipe(
					"resplendent_decorations", optionalLocation(SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.RESPLENDENT_BLOCK.get(), 1)), "BB"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.RESPLENDENT_CARPET.get(), 4), 0F, 40, false, false
				));
		add(output, "tier1/resplendent/carpet_from_feathers", new ShapedPedestalRecipe(
					"resplendent_decorations", optionalLocation(SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('F', itemIngredient(SpectrumItems.RESPLENDENT_FEATHER.get(), 1)), "FF"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.RESPLENDENT_CARPET.get(), 1), 0F, 40, false, false
				));
		add(output, "tier1/resplendent/cushion", new ShapedPedestalRecipe(
					"resplendent_decorations", optionalLocation(SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('F', itemIngredient(SpectrumItems.RESPLENDENT_FEATHER.get(), 1)), "FFF", "FFF"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.RESPLENDENT_CUSHION.get(), 1), 0F, 40, false, false
				));
		add(output, "tier1/resplendent/feathers_from_block", new ShapelessPedestalRecipe(
					"resplendent_decorations", optionalLocation(SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(SpectrumBlocks.RESPLENDENT_BLOCK.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.RESPLENDENT_FEATHER.get(), 4), 0F, 40, false, true
				));
	}

	private static void generateTier1SaplingsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/saplings/black", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_BLACK_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.BLACK_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 6), itemStack(SpectrumBlocks.BLACK_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/blue", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_BLUE_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.BLUE_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 3, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.BLUE_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/brown", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_BROWN_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.BROWN_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 3), itemStack(SpectrumBlocks.BROWN_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/cyan", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_CYAN_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.CYAN_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 6), itemStack(SpectrumBlocks.CYAN_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/gray", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_GRAY_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.GRAY_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 2, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.GRAY_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/green", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_GREEN_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.GREEN_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.GREEN_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/light_blue", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_LIGHT_BLUE_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.LIGHT_BLUE_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumBlocks.LIGHT_BLUE_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/light_gray", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_LIGHT_GRAY_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.LIGHT_GRAY_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.LIGHT_GRAY_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/lime", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_LIME_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.LIME_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.LIME_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/magenta", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_MAGENTA_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.MAGENTA_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 6), itemStack(SpectrumBlocks.MAGENTA_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/orange", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_ORANGE_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.ORANGE_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.ORANGE_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/pink", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_PINK_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.PINK_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.PINK_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/purple", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_PURPLE_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.PURPLE_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.PURPLE_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/red", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_RED_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.RED_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.RED_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/white", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_WHITE_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.WHITE_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 6), itemStack(SpectrumBlocks.WHITE_SAPLING.get(), 1), 1F, 160, false, false
				));
		add(output, "tier1/saplings/yellow", new ShapedPedestalRecipe(
					"colored_saplings", optionalLocation(SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_YELLOW_SAPLING), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(ItemTags.SAPLINGS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'D', itemIngredient(Items.YELLOW_DYE, 1)), "DDD", "VSV", "DDD"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 6), itemStack(SpectrumBlocks.YELLOW_SAPLING.get(), 1), 1F, 160, false, false
				));
	}

	private static void generateTier1ShimmerstoneLightsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/shimmerstone_lights/andesite", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(Items.POLISHED_ANDESITE, 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.ANDESITE_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/shimmerstone_lights/basalt", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.BASALT_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/shimmerstone_lights/blackslag", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_BLACKSLAG_SHIMMERSTONE_LIGHT), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_BLACKSLAG.get(), 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/shimmerstone_lights/calcite", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.CALCITE_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/shimmerstone_lights/deepslate", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(Items.POLISHED_DEEPSLATE, 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/shimmerstone_lights/diorite", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(Items.POLISHED_DIORITE, 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.DIORITE_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/shimmerstone_lights/granite", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(Items.POLISHED_GRANITE, 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.GRANITE_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
		add(output, "tier1/shimmerstone_lights/stone", new ShapedPedestalRecipe(
					"shimmerstone_lights", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'T', itemIngredient(Items.SMOOTH_STONE, 1)), "TST", "SSS", "TST"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.STONE_SHIMMERSTONE_LIGHT.get(), 4), 0.5F, 80, false, false
				));
	}

	private static void generateTier1ToolsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/tools/lagoon_rod", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_LAGOON_ROD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.SMOOTH_BASALT, 1), 'S', itemIngredient(Items.STRING, 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), "  B", " BS", "B M"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1), enchantedItemStack(registries, SpectrumItems.LAGOON_ROD.get(), 1, Map.of(ResourceLocation.parse("minecraft:lure"), 3)), 0.5F, 180, false, false
				));
		add(output, "tier1/tools/lucky_pickaxe", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_LUCKY_PICKAXE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.SMOOTH_BASALT, 1), 'C', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'G', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "CGC", " S ", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8), enchantedItemStack(registries, SpectrumItems.LUCKY_PICKAXE.get(), 1, Map.of(ResourceLocation.parse("minecraft:fortune"), 3)), 2F, 600, false, false
				));
		add(output, "tier1/tools/molten_rod", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_MOLTEN_ROD), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.ORANGE_PIGMENT.get(), 1), 'B', itemIngredient(Items.BLAZE_ROD, 1), 'S', itemIngredient(Items.STRING, 1)), " PB", "PBS", "B S"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 4), enchantedItemStack(registries, SpectrumItems.MOLTEN_ROD.get(), 1, Map.of(ResourceLocation.parse("spectrum:foundry"), 1)), 4F, 800, false, false
				));
		add(output, "tier1/tools/razor_falchion", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_RAZOR_FALCHION), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.CALCITE, 1), 'A', itemIngredient(Items.AMETHYST_SHARD, 1)), " A ", " A ", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 8), enchantedItemStack(registries, SpectrumItems.RAZOR_FALCHION.get(), 1, Map.of(ResourceLocation.parse("minecraft:looting"), 3)), 2F, 600, false, false
				));
		add(output, "tier1/tools/tender_pickaxe", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_TENDER_PICKAXE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.SMOOTH_BASALT, 1), 'T', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), "TMT", " S ", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 8), enchantedItemStack(registries, SpectrumItems.TENDER_PICKAXE.get(), 1, Map.of(ResourceLocation.parse("minecraft:silk_touch"), 1)), 2F, 600, false, false
				));
	}

	private static void generateTier1VanillaRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/vanilla/bundle", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.COLLECT_TOPAZ), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.STRING, 1), 'L', itemIngredient(Items.LEATHER, 1)), "S", "L"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(Items.BUNDLE, 1), 2F, 80, false, false
				));
		add(output, "tier1/vanilla/cobweb", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.STRING, 1), 'A', itemIngredient(Items.SPIDER_EYE, 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), " S ", "QAQ", " S "),
					Map.<GemstoneColor, Integer>of(), itemStack(Items.COBWEB, 2), 0.25F, 40, false, false
				));
		add(output, "tier1/vanilla/packed_mud", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(Items.MUD, 1), itemIngredient(SpectrumBlocks.AMARANTH_BUSHEL.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(Items.PACKED_MUD, 1), 0.1F, 40, false, false
				));
		add(output, "tier1/vanilla/pure_piston", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(Items.COBBLESTONE, 1), 'R', itemIngredient(SpectrumItems.PURE_REDSTONE.get(), 1), 'T', tagIngredient(ItemTags.PLANKS, 1), 'X', itemIngredient(SpectrumItems.PURE_IRON.get(), 1)), "TTT", "#X#", "#R#"),
					Map.<GemstoneColor, Integer>of(), itemStack(Items.PISTON, 8), 0.1F, 40, false, false
				));
		add(output, "tier1/vanilla/pure_redstone_torch", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('R', itemIngredient(SpectrumItems.PURE_REDSTONE.get(), 1), 'S', itemIngredient(Items.STICK, 1)), "R", "S"),
					Map.<GemstoneColor, Integer>of(), itemStack(Items.REDSTONE_TORCH, 8), 0.1F, 40, false, false
				));
		add(output, "tier1/vanilla/pure_repeater", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(Items.REDSTONE_TORCH, 1), 'I', itemIngredient(Items.STONE, 1), 'X', itemIngredient(SpectrumItems.PURE_REDSTONE.get(), 1)), "#X#", "III"),
					Map.<GemstoneColor, Integer>of(), itemStack(Items.REPEATER, 8), 0.1F, 40, false, false
				));
		add(output, "tier1/vanilla/spectral_arrow", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.COLLECT_SHIMMERSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(Items.ARROW, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " S ", "SAS", " S "),
					Map.<GemstoneColor, Integer>of(), itemStack(Items.SPECTRAL_ARROW, 2), 0.25F, 40, false, false
				));
		add(output, "tier1/vanilla/unstable_tnt", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(Items.SAND, 1)), "QSQ", "SQS", "QSQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2), unstableTntStack(), 2F, 80, false, false
				));
		add(output, "tier1/vanilla/writable_book", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_PIGMENT), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, List.of(itemIngredient(Items.BOOK, 1), tagIngredient(SpectrumItemTags.PIGMENTS, 1), itemIngredient(Items.FEATHER, 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(Items.WRITABLE_BOOK, 1), 0.1F, 40, false, false
				));
	}

	private static void generateTier1WeepingGalaRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier1/weeping_gala/amphora", new ShapedPedestalRecipe(
					"weeping_gala_deco", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.WEEPING_GALA_SLAB.get(), 1), 'P', itemIngredient(SpectrumBlocks.WEEPING_GALA_PLANKS.get(), 1), 'I', itemIngredient(Items.IRON_INGOT, 1), 'A', itemIngredient(Items.PAPER, 1)), "SAS", "I I", "PSP"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.WEEPING_GALA_AMPHORA.get(), 1), 1F, 240, false, false
				));
		add(output, "tier1/weeping_gala/barrel", new ShapedPedestalRecipe(
					"weeping_gala_deco", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.WEEPING_GALA_SLAB.get(), 1), 'P', itemIngredient(SpectrumBlocks.WEEPING_GALA_PLANKS.get(), 1)), "PSP", "P P", "PSP"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.WEEPING_GALA_BARREL.get(), 1), 1F, 80, false, false
				));
		add(output, "tier1/weeping_gala/lamp", new ShapedPedestalRecipe(
					"weeping_gala_deco", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumBlocks.WEEPING_GALA_PLANKS.get(), 1), 'G', itemIngredient(Items.REDSTONE, 1), 'X', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "SSS", "GXG", "SSS"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.WEEPING_GALA_LAMP.get(), 2), 0.1F, 80, false, false
				));
		add(output, "tier1/weeping_gala/lantern", new ShapedPedestalRecipe(
					"weeping_gala_deco", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'P', itemIngredient(SpectrumBlocks.WEEPING_GALA_PLANKS.get(), 1)), "S", "P"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.WEEPING_GALA_LANTERN.get(), 1), 0.1F, 240, false, false
				));
		add(output, "tier1/weeping_gala/light", new ShapedPedestalRecipe(
					"weeping_gala_deco", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumBlocks.WEEPING_GALA_PLANKS.get(), 1), 'S', itemIngredient(SpectrumBlocks.SHIMMERSTONE_BLOCK.get(), 1)), "PPP", "SSS", "PPP"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.WEEPING_GALA_LIGHT.get(), 4), 0.1F, 80, false, false
				));
		add(output, "tier1/weeping_gala/pillar", new ShapedPedestalRecipe(
					"weeping_gala_deco", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA), optionalLocation(null), List.of(),
					PedestalRecipeTier.BASIC, RawShapedPedestalRecipe.create(Map.of('#', tagIngredient(SpectrumItemTags.WEEPING_GALA_LOGS, 1)), "#", "#"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.WEEPING_GALA_PILLAR.get(), 2), 0.1F, 80, false, false
				));
	}

	private static void generateTier2Recipes(RecipeOutput output, HolderLookup.Provider registries) {
		generateTier2RootRecipes(output, registries);
		generateTier2GemstoneArmorRecipes(output, registries);
		generateTier2RunesRecipes(output, registries);
		generateTier2VanillaRecipes(output, registries);
	}

	private static void generateTier2RootRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier2/block_flooder", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_BLOCK_FLOODER), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'C', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1), 'G', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1)), "GCG", "CMC", "GCG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 6, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumItems.BLOCK_FLOODER.get(), 4), 2F, 600, false, false
				));
		add(output, "tier2/bottomless_bundle", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_BOTTOMLESS_BUNDLE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'L', itemIngredient(Items.LEATHER, 1), 'R', itemIngredient(Items.RABBIT_HIDE, 1)), "Q Q", "LQL", "RLR"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 8), itemStack(SpectrumBlocks.BOTTOMLESS_BUNDLE.get(), 1), 2F, 240, false, false
				));
		add(output, "tier2/color_picker", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_COLOR_PICKER), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('C', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1), 'M', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1), 'Y', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'P', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), "B B", "CMY", "PPP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.COLOR_PICKER.get(), 1), 6F, 300, false, false
				));
		add(output, "tier2/constructors_staff", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_CONSTRUCTORS_STAFF), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.STICK, 1), 'O', itemIngredient(SpectrumItems.ORANGE_PIGMENT.get(), 1), 'B', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1)), " OB", " SO", "S  "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 6, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.CONSTRUCTORS_STAFF.get(), 1), 2F, 1200, false, false
				));
		add(output, "tier2/enchantment_canvas", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_ENCHANTMENT_CANVAS), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(Items.PHANTOM_MEMBRANE, 1), 'B', itemIngredient(Items.BAMBOO, 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1)), "PBP", "BAB", "PBP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 8, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumItems.ENCHANTMENT_CANVAS.get(), 1), 2F, 40, false, false
				));
		add(output, "tier2/ender_dropper", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ENDER_BLOCKS), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.RADIATING_ENDER.get(), 1), 'B', itemIngredient(Items.POLISHED_BLACKSTONE, 1), 'R', itemIngredient(Items.REDSTONE, 1)), "BSB", "BPB", "BRB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.ENDER_DROPPER.get(), 1), 2F, 1200, false, false
				));
		add(output, "tier2/ender_hopper", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ENDER_BLOCKS), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1), 'S', itemIngredient(SpectrumBlocks.RADIATING_ENDER.get(), 1), 'B', itemIngredient(Items.POLISHED_BLACKSTONE, 1)), "BPB", "BSB", " B "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumBlocks.ENDER_HOPPER.get(), 1), 2F, 1200, false, false
				));
		add(output, "tier2/fusion_shrine_basalt", new ShapedPedestalRecipe(
					"fusion_shrines", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_FUSION_SHRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('T', itemIngredient(SpectrumBlocks.POLISHED_TOPAZ.get(), 1), 'A', itemIngredient(SpectrumBlocks.POLISHED_AMETHYST.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CITRINE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "BCB", "XAX", "BTB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.FUSION_SHRINE_BASALT.get(), 1), 2F, 600, false, true
				));
		add(output, "tier2/fusion_shrine_calcite", new ShapedPedestalRecipe(
					"fusion_shrines", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_FUSION_SHRINE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('T', itemIngredient(SpectrumBlocks.POLISHED_TOPAZ.get(), 1), 'A', itemIngredient(SpectrumBlocks.POLISHED_AMETHYST.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CITRINE.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "XCX", "XAX", "XTX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.FUSION_SHRINE_CALCITE.get(), 1), 2F, 600, false, true
				));
		add(output, "tier2/ink_assortment", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_INK_ASSORTMENT), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('P', tagIngredient(SpectrumItemTags.PIGMENTS, 1), 'G', itemIngredient(Items.GLASS, 1), 'C', itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SCS", "PPP", "GGG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumItems.INK_ASSORTMENT.get(), 1), 4F, 600, false, false
				));
		add(output, "tier2/ink_flask", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_BASIC_INK_STORAGE_ITEMS), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('P', tagIngredient(SpectrumItemTags.PIGMENTS, 1), 'G', itemIngredient(Items.GLASS, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "SGS", "GPG", "SGS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumItems.INK_FLASK.get(), 1), 1F, 300, false, false
				));
		add(output, "tier2/item_roundel", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ITEM_ROUNDEL), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "BCB", "SCS", "BBB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2), itemStack(SpectrumBlocks.ITEM_ROUNDEL.get(), 1), 1F, 120, false, false
				));
		add(output, "tier2/multitool", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.STICK, 1), 'I', itemIngredient(Items.IRON_INGOT, 1)), "III", "IS ", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1), enchantedItemStack(registries, SpectrumItems.MULTITOOL.get(), 1, Map.of(ResourceLocation.parse("minecraft:efficiency"), 1)), 2F, 600, false, false
				));
		add(output, "tier2/natures_staff", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCK_NATURES_STAFF), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.STICK, 1), 'M', itemIngredient(Items.MOSS_BLOCK, 1), 'L', itemIngredient(SpectrumItems.LIME_PIGMENT.get(), 1)), " LM", " SL", "S  "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 6, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumItems.NATURES_STAFF.get(), 1), 2F, 1200, false, false
				));
		add(output, "tier2/oblivion_pickaxe", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_OBLIVION_PICKAXE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.CALCITE, 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'P', itemIngredient(Items.PHANTOM_MEMBRANE, 1)), "PQP", " S ", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 4), enchantedItemStack(registries, SpectrumItems.OBLIVION_PICKAXE.get(), 1, Map.of(ResourceLocation.parse("spectrum:voiding"), 1)), 2F, 1200, false, false
				));
		add(output, "tier2/particle_spawner", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_PARTICLE_SPAWNER), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('P', tagIngredient(SpectrumItemTags.PIGMENTS, 1), 'S', itemIngredient(SpectrumItems.STAR_FRAGMENT.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1)), "PSP", "PXP", "YRY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 6, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.PARTICLE_SPAWNER.get(), 1), 2F, 300, false, false
				));
		add(output, "tier2/pedestal_onyx", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.CREATE_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, List.of(itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.PEDESTAL_ONYX.get(), 1), 8F, 200, false, true
				));
		add(output, "tier2/potion_workshop", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'P', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'C', itemIngredient(Items.COPPER_INGOT, 1), 'G', itemIngredient(Items.GLASS, 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "CQC", "PGP", "BBB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.POTION_WORKSHOP.get(), 1), 4F, 800, false, false
				));
		add(output, "tier2/radiance_staff", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_RADIANCE_STAFF), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.STICK, 1), 'G', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'B', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1)), " BG", " SB", "S  "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8), itemStack(SpectrumItems.RADIANCE_STAFF.get(), 1), 2F, 1200, false, false
				));
		add(output, "tier2/redstone_transceiver", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.CREATE_ONYX), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('O', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'R', itemIngredient(Items.REDSTONE, 1), 'T', itemIngredient(Items.REDSTONE_TORCH, 1), 'S', itemIngredient(Items.STONE, 1)), "TOR", "SSS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.REDSTONE_TRANSCEIVER.get(), 2), 1F, 400, false, false
				));
		add(output, "tier2/tinting_station", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_TINTING_STATION), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('C', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1), 'M', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1), 'Y', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'L', tagIngredient(ItemTags.LOGS, 1), 'D', itemIngredient(Items.GREEN_DYE, 1), 'P', tagIngredient(ItemTags.PLANKS, 1)), "CMY", "PDP", "PLP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.TINTING_STATION.get(), 1), 2F, 300, false, false
				));
		add(output, "tier2/twill", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_TWILL), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.COLORED_SAPLINGS, 1), 'F', itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 1), 'D', itemIngredient(Items.DIRT, 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT_CREST.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "FSF", "BDB", "CCC"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.TWILL.get(), 1), 2F, 300, false, false
				));
	}

	private static void generateTier2GemstoneArmorRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier2/gemstone_armor/ferocious_chestplate", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.COLLECT_VANILLA_NAUTILUS_SHELL), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('T', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'A', itemIngredient(Items.AMETHYST_SHARD, 1), 'C', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'N', itemIngredient(Items.NAUTILUS_SHELL, 1)), "C C", "ANA", "TAT"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumItems.FEROCIOUS_CHESTPLATE.get(), 1), 2F, 1600, false, false
				));
		add(output, "tier2/gemstone_armor/fetchling_helmet", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_ENDER_EYE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('T', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'A', itemIngredient(Items.AMETHYST_SHARD, 1), 'C', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'E', itemIngredient(Items.ENDER_EYE, 1)), "ACA", "TET"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumItems.FETCHLING_HELMET.get(), 1), 2F, 1600, false, false
				));
		add(output, "tier2/gemstone_armor/oread_boots", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('T', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'A', itemIngredient(Items.AMETHYST_SHARD, 1), 'G', itemIngredient(Items.PHANTOM_MEMBRANE, 1)), "AGA", "T T"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumItems.OREAD_BOOTS.get(), 1), 2F, 1600, false, false
				));
		add(output, "tier2/gemstone_armor/sylph_leggings", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_GHAST_TEAR), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('T', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'A', itemIngredient(Items.AMETHYST_SHARD, 1), 'C', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'P', itemIngredient(Items.GHAST_TEAR, 1)), "APA", "T T", "C C"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumItems.SYLPH_LEGGINGS.get(), 1), 2F, 1600, false, false
				));
	}

	private static void generateTier2RunesRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier2/runes/amethyst_chiseled_basalt_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(Items.AMETHYST_CLUSTER, 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.AMETHYST_CHISELED_BASALT.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/amethyst_chiseled_basalt_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(Items.AMETHYST_SHARD, 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1), itemStack(SpectrumBlocks.AMETHYST_CHISELED_BASALT.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/amethyst_chiseled_calcite_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(Items.AMETHYST_CLUSTER, 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.AMETHYST_CHISELED_CALCITE.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/amethyst_chiseled_calcite_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(Items.AMETHYST_SHARD, 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1), itemStack(SpectrumBlocks.AMETHYST_CHISELED_CALCITE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/citrine_chiseled_basalt_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.CITRINE_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.CITRINE_CHISELED_BASALT.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/citrine_chiseled_basalt_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.CITRINE_CHISELED_BASALT.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/citrine_chiseled_calcite_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.CITRINE_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.CITRINE_CHISELED_CALCITE.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/citrine_chiseled_calcite_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.CITRINE_CHISELED_CALCITE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/moonstone_chiseled_basalt_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.MOONSTONE_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.MOONSTONE_CHISELED_BASALT.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/moonstone_chiseled_basalt_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 1), itemStack(SpectrumBlocks.MOONSTONE_CHISELED_BASALT.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/moonstone_chiseled_calcite_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.MOONSTONE_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.MOONSTONE_CHISELED_CALCITE.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/moonstone_chiseled_calcite_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 1), itemStack(SpectrumBlocks.MOONSTONE_CHISELED_CALCITE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/onyx_chiseled_basalt_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.ONYX_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ONYX_CHISELED_BASALT.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/onyx_chiseled_basalt_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ONYX_CHISELED_BASALT.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/onyx_chiseled_calcite_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.ONYX_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ONYX_CHISELED_CALCITE.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/onyx_chiseled_calcite_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ONYX_CHISELED_CALCITE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/topaz_chiseled_basalt_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.TOPAZ_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.TOPAZ_CHISELED_BASALT.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/topaz_chiseled_basalt_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1), itemStack(SpectrumBlocks.TOPAZ_CHISELED_BASALT.get(), 1), 1F, 80, false, false
				));
		add(output, "tier2/runes/topaz_chiseled_calcite_from_cluster", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.TOPAZ_CLUSTER.get(), 1)), "WWW", "WXW", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.TOPAZ_CHISELED_CALCITE.get(), 8), 1F, 80, false, false
				));
		add(output, "tier2/runes/topaz_chiseled_calcite_from_shards", new ShapedPedestalRecipe(
					"gemstone_chiseled_blocks", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1), itemStack(SpectrumBlocks.TOPAZ_CHISELED_CALCITE.get(), 1), 1F, 80, false, false
				));
	}

	private static void generateTier2VanillaRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier2/vanilla/bell", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(Items.GOLD_INGOT, 1), 'S', itemIngredient(Items.STICK, 1)), "SSS", "GGG", "G G"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(Items.BELL, 1), 1F, 120, false, false
				));
		add(output, "tier2/vanilla/elytra", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_EARLY_ELYTRA), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumItems.STAR_FRAGMENT.get(), 1), 'P', itemIngredient(SpectrumItems.STARDUST.get(), 1), 'M', itemIngredient(SpectrumItems.RESPLENDENT_FEATHER.get(), 1), 'C', itemIngredient(Items.PHANTOM_MEMBRANE, 1)), "CGC", "MPM", "MPM"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 8, BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.CYAN, 8), itemStack(Items.ELYTRA, 1), 4F, 600, false, false
				));
		add(output, "tier2/vanilla/name_tag", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER), optionalLocation(null), List.of(),
					PedestalRecipeTier.SIMPLE, List.of(itemIngredient(Items.STRING, 1), itemIngredient(Items.PAPER, 1), itemIngredient(Items.PAPER, 1), itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 1)),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.CYAN, 2), itemStack(Items.NAME_TAG, 1), 1F, 120, false, false
				));
	}

	private static void generateTier3Recipes(RecipeOutput output, HolderLookup.Provider registries) {
		generateTier3RootRecipes(output, registries);
		generateTier3BoomRecipes(output, registries);
		generateTier3GemstoneChimesRecipes(output, registries);
		generateTier3GlowblocksRecipes(output, registries);
		generateTier3IdolsRecipes(output, registries);
		generateTier3PastelNetworkRecipes(output, registries);
		generateTier3RunesRecipes(output, registries);
		generateTier3SemiPermeableGlassRecipes(output, registries);
		generateTier3TrinketsRecipes(output, registries);
	}

	private static void generateTier3RootRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/artisans_atlas", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_ARTISANS_ATLAS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('C', itemIngredient(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 1), 'P', itemIngredient(Items.PAPER, 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "PPP", "SCS", "PPP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 8, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumItems.ARTISANS_ATLAS.get(), 1), 4F, 2400, false, false
				));
		add(output, "tier3/black_hole_chest", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_BLACK_HOLE_CHEST), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumItems.STRATINE_GEM.get(), 1)), "BBB", "XSX", "YYY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 8, BuiltinGemstoneColor.YELLOW, 4, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.BLACK_HOLE_CHEST.get(), 1), 4F, 2400, false, false
				));
		add(output, "tier3/block_breaker", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_REDSTONE_BLOCK_BREAKER), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('R', itemIngredient(Items.REDSTONE, 1), 'S', itemIngredient(SpectrumItems.STORM_STONE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BONE_ASH.get(), 1), 'C', itemIngredient(SpectrumBlocks.PYRITE.get(), 1)), "CCC", "RSB", "BBB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.BLOCK_BREAKER.get(), 1), 1F, 200, false, false
				));
		add(output, "tier3/bottle_of_decay_away", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_BOTTLE_OF_DECAY_AWAY), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(Items.GLASS_BOTTLE, 1), 'N', itemIngredient(SpectrumItems.NEOLITH.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'G', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1)), "GAG", "NBN", "GAG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumItems.BOTTLE_OF_DECAY_AWAY.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/bottle_of_failing", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCK_BOTTLE_OF_FAILING), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1), 'F', itemIngredient(Items.FERMENTED_SPIDER_EYE, 1), 'P', itemIngredient(Items.PRISMARINE_CRYSTALS, 1), 'B', itemIngredient(Items.EXPERIENCE_BOTTLE, 1)), "FSF", "PBP", "FSF"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumItems.BOTTLE_OF_FAILING.get(), 1), 2F, 800, false, false
				));
		add(output, "tier3/bottle_of_failing_essence", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_BOTTLE_OF_FAILING_ESSENCE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ASH_FLAKES.get(), 1), 'F', itemIngredient(Items.FERMENTED_SPIDER_EYE, 1), 'P', itemIngredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 1), 'B', itemIngredient(Items.EXPERIENCE_BOTTLE, 1)), "FSF", "PBP", "FSF"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumItems.BOTTLE_OF_FAILING.get(), 1), 2F, 800, false, false
				));
		add(output, "tier3/bottle_of_ruin", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCK_BOTTLE_OF_RUIN), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'F', itemIngredient(Items.FERMENTED_SPIDER_EYE, 1), 'M', itemIngredient(SpectrumItems.MIDNIGHT_CHIP.get(), 1), 'B', itemIngredient(Items.DRAGON_BREATH, 1)), "FMF", "ABA", "FMF"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumItems.BOTTLE_OF_RUIN.get(), 1), 2F, 1200, true, false
				));
		add(output, "tier3/cinderhearth", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_CINDERHEARTH), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'G', itemIngredient(SpectrumItems.STRATINE_GEM.get(), 1), 'F', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1)), " C ", "CGC", "BFB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.CINDERHEARTH.get(), 1), 8F, 600, false, false
				));
		add(output, "tier3/cinderhearth_blazing", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_CINDERHEARTH_BLAZING), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'G', itemIngredient(Items.DIAMOND, 1), 'F', itemIngredient(SpectrumBlocks.BLAZING_CRYSTAL.get(), 1)), " C ", "CGC", "BFB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.CINDERHEARTH.get(), 1), 8F, 600, false, false
				));
		add(output, "tier3/crescent_clock", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_CRESCENT_CLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('O', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'C', itemIngredient(Items.COPPER_INGOT, 1), 'R', itemIngredient(Items.REDSTONE, 1)), " O ", "ORO", " C "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumItems.CRESCENT_CLOCK.get(), 1), 2F, 400, false, false
				));
		add(output, "tier3/crystal_apothecary", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTAL_APOTHECARY), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('L', itemIngredient(SpectrumItems.STORM_STONE.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1)), " L ", "LBL", "BCB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8), itemStack(SpectrumBlocks.CRYSTAL_APOTHECARY.get(), 1), 4F, 800, false, false
				));
		add(output, "tier3/enchanter", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ENCHANTER), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('L', itemIngredient(Items.LAPIS_BLOCK, 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1)), "SLS", "BLB", "BCB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.ENCHANTER.get(), 1), 2F, 400, false, false
				));
		add(output, "tier3/ender_splice", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_ENDER_SPLICE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('T', itemIngredient(SpectrumBlocks.RADIATING_ENDER.get(), 1), 'C', itemIngredient(Items.CHORUS_FRUIT, 1), 'E', itemIngredient(SpectrumItems.NEOLITH.get(), 1), 'P', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1)), "PCP", "ETE", "PCP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumItems.ENDER_SPLICE.get(), 4), 2F, 240, false, false
				));
		add(output, "tier3/ethereal_platform", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ETHEREAL_PLATFORM), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.STARDUST.get(), 1), 'G', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'Y', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1)), "YGY", "SSS", "PSP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ETHEREAL_PLATFORM.get(), 8), 2F, 600, false, false
				));
		add(output, "tier3/fabrication_chest", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_FABRICATION_CHEST), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'P', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'C', itemIngredient(Items.COPPER_INGOT, 1), 'G', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1), 'T', itemIngredient(SpectrumItems.RED_PIGMENT.get(), 1)), "CTC", "PGP", "BBB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.FABRICATION_CHEST.get(), 1), 2F, 1600, false, false
				));
		add(output, "tier3/item_bowl_basalt", new ShapedPedestalRecipe(
					"item_bowls", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ITEM_BOWL), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "S S", "XSX", "XXX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ITEM_BOWL_BASALT.get(), 1), 1F, 120, false, false
				));
		add(output, "tier3/item_bowl_calcite", new ShapedPedestalRecipe(
					"item_bowls", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ITEM_BOWL), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), "S S", "XSX", "XXX"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ITEM_BOWL_CALCITE.get(), 1), 1F, 120, false, false
				));
		add(output, "tier3/knowledge_gem", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_KNOWLEDGE_GEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('E', itemIngredient(Items.EMERALD, 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1)), "GPG", "PEP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 8, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumItems.KNOWLEDGE_GEM.get(), 1), 2F, 160, false, false
				));
		add(output, "tier3/liquid_crystal_bucket", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PINK_PIGMENT.get(), 1), 'Y', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'B', itemIngredient(Items.BUCKET, 1), 'S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), "PMP", "SBS", "YMY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1, BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumItems.LIQUID_CRYSTAL_BUCKET.get(), 1), 1F, 240, false, false
				));
		add(output, "tier3/omni_accelerator", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_OMNI_ACCELERATOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.PURE_MALACHITE.get(), 1), 'C', itemIngredient(SpectrumItems.MOONSTONE_CORE.get(), 1), 'T', itemIngredient(Items.TRIPWIRE_HOOK, 1), 'S', itemIngredient(Items.STRING, 1), 'G', itemIngredient(SpectrumItems.PURE_GOLD.get(), 1)), "GMG", "STS", "MCM"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.YELLOW, 16, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumItems.OMNI_ACCELERATOR.get(), 1), 4F, 3600, false, false
				));
		add(output, "tier3/pedestal_moonstone", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, List.of(itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1)),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.PEDESTAL_MOONSTONE.get(), 1), 16F, 200, false, true
				));
		add(output, "tier3/primordial_brazier", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_PRIMORDIAL_BRAZIER), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('D', itemIngredient(SpectrumItems.DOOMBLOOM_SEED.get(), 1), 'G', itemIngredient(Items.GOLD_INGOT, 1), 'I', itemIngredient(Items.IRON_INGOT, 1), 'R', itemIngredient(Items.REDSTONE, 1)), "GIG", "IDI", "GRG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.PRIMORDIAL_BRAZIER.get(), 1), 2F, 800, false, false
				));
		add(output, "tier3/spirit_instiller", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_SPIRIT_INSTILLER), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1)), "CCC", " B ", "ACA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SPIRIT_INSTILLER.get(), 1), 2F, 1200, false, false
				));
		add(output, "tier3/stratine_gem", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1), 'X', itemIngredient(Items.EMERALD, 1)), "###", "#X#", "###"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumItems.STRATINE_GEM.get(), 1), 0.5F, 400, false, true
				));
		add(output, "tier3/universe_spyhole", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_UNIVERSE_SPYHOLE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('E', itemIngredient(SpectrumBlocks.RADIATING_ENDER.get(), 1), 'M', itemIngredient(SpectrumItems.MIDNIGHT_CHIP.get(), 1), 'P', itemIngredient(SpectrumItems.BLACK_PIGMENT.get(), 1)), "PMP", "MEM", "PMP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.UNIVERSE_SPYHOLE.get(), 4), 2F, 600, false, false
				));
		add(output, "tier3/upgrade_efficiency", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('Y', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'A', itemIngredient(SpectrumBlocks.POLISHED_AMETHYST.get(), 1), 'T', itemIngredient(SpectrumBlocks.POLISHED_TOPAZ.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CITRINE.get(), 1), 'L', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'G', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1)), "GLG", "TAC", "YYY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 16, BuiltinGemstoneColor.MAGENTA, 16, BuiltinGemstoneColor.YELLOW, 16, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.UPGRADE_EFFICIENCY.get(), 1), 4F, 1200, false, false
				));
		add(output, "tier3/upgrade_experience", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('E', itemIngredient(Items.EMERALD_BLOCK, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'L', itemIngredient(SpectrumItems.STORM_STONE.get(), 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1)), "PLP", "XEX", "YYY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 8, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.UPGRADE_EXPERIENCE.get(), 1), 8F, 1200, false, false
				));
		add(output, "tier3/upgrade_experience2", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE2), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, List.of(itemIngredient(SpectrumBlocks.UPGRADE_EXPERIENCE.get(), 1), itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1)),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 8, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.UPGRADE_EXPERIENCE2.get(), 1), 16F, 3600, false, false
				));
		add(output, "tier3/upgrade_speed", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_SPEED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'A', itemIngredient(Items.AMETHYST_BLOCK, 1), 'T', itemIngredient(SpectrumBlocks.TOPAZ_BLOCK.get(), 1), 'C', itemIngredient(SpectrumBlocks.CITRINE_BLOCK.get(), 1), 'P', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1)), "PAP", "XTX", "YCY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.UPGRADE_SPEED.get(), 1), 4F, 1200, false, false
				));
		add(output, "tier3/upgrade_speed2", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_SPEED2), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, List.of(itemIngredient(SpectrumItems.STORM_STONE.get(), 1), itemIngredient(SpectrumBlocks.UPGRADE_SPEED.get(), 1)),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 8, BuiltinGemstoneColor.YELLOW, 4, BuiltinGemstoneColor.BLACK, 8), itemStack(SpectrumBlocks.UPGRADE_SPEED2.get(), 1), 4F, 3600, false, false
				));
		add(output, "tier3/vantaclast", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_VANTACLAST), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('X', itemIngredient(SpectrumItems.MIDNIGHT_CHIP.get(), 1), 'M', itemIngredient(SpectrumItems.MIDNIGHT_SOLUTION_BUCKET.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'P', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "XXX", "PMP", "PBP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 8, BuiltinGemstoneColor.MAGENTA, 8, BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.VANTACLAST.get(), 1), 2F, 600, false, false
				));
	}

	private static void generateTier3BoomRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/boom/parametric_mining_device", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ARCANE_CHARGES), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.MIDNIGHT_CHIP.get(), 1), 'G', itemIngredient(Items.GUNPOWDER, 1), 'S', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1)), "SGS", "GMG", "SGS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.BLACK, 1), enchantedItemStack(registries, SpectrumBlocks.PARAMETRIC_MINING_DEVICE.get(), 8, Map.of(ResourceLocation.parse("minecraft:power"), 1)), 1F, 400, false, false
				));
		add(output, "tier3/boom/pipe_bomb", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_PIPE_BOMB), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('C', itemIngredient(SpectrumItems.MIDNIGHT_CHIP.get(), 1), 'G', itemIngredient(SpectrumItems.DOOMBLOOM_SEED.get(), 1), 'M', itemIngredient(SpectrumItems.MOONSTONE_CORE.get(), 1)), "CGC", "GMG", "CGC"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumItems.PIPE_BOMB.get(), 1), 1F, 400, false, false
				));
		add(output, "tier3/boom/threat_conflux", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_ARCANE_CHARGES), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.MIDNIGHT_CHIP.get(), 1), 'G', itemIngredient(Items.GUNPOWDER, 1), 'S', itemIngredient(SpectrumItems.STRATINE_FRAGMENTS.get(), 1)), " S ", "SGS", "GMG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4, BuiltinGemstoneColor.BLACK, 1), enchantedItemStack(registries, SpectrumBlocks.THREAT_CONFLUX.get(), 2, Map.of(ResourceLocation.parse("minecraft:sharpness"), 1)), 1F, 400, false, false
				));
	}

	private static void generateTier3GemstoneChimesRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/gemstone_chimes/amethyst", new ShapedPedestalRecipe(
					"gemstone_chimes", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_AMETHYST_CHIME), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'G', itemIngredient(Items.STRING, 1), 'P', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " Y ", "SGS", "PXP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1), itemStack(SpectrumBlocks.AMETHYST_CHIME.get(), 1), 1F, 60, false, false
				));
		add(output, "tier3/gemstone_chimes/citrine", new ShapedPedestalRecipe(
					"gemstone_chimes", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_CITRINE_CHIME), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'G', itemIngredient(Items.STRING, 1), 'P', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " Y ", "SGS", "PXP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.CITRINE_CHIME.get(), 1), 1F, 60, false, false
				));
		add(output, "tier3/gemstone_chimes/moonstone", new ShapedPedestalRecipe(
					"gemstone_chimes", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_MOONSTONE_CHIME), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'G', itemIngredient(Items.STRING, 1), 'P', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " Y ", "SGS", "PXP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 1), itemStack(SpectrumBlocks.MOONSTONE_CHIME.get(), 1), 1F, 60, false, false
				));
		add(output, "tier3/gemstone_chimes/onyx", new ShapedPedestalRecipe(
					"gemstone_chimes", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_ONYX_CHIME), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'G', itemIngredient(Items.STRING, 1), 'P', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " Y ", "SGS", "PXP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ONYX_CHIME.get(), 1), 1F, 60, false, false
				));
		add(output, "tier3/gemstone_chimes/topaz", new ShapedPedestalRecipe(
					"gemstone_chimes", optionalLocation(SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_TOPAZ_CHIME), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'G', itemIngredient(Items.STRING, 1), 'P', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1)), " Y ", "SGS", "PXP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1), itemStack(SpectrumBlocks.TOPAZ_CHIME.get(), 1), 1F, 60, false, false
				));
	}

	private static void generateTier3GlowblocksRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/glowblocks/black", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_BLACK_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLACK_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 6), itemStack(SpectrumBlocks.BLACK_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/blue", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_BLUE_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 3, BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.BLUE_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/brown", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_BROWN_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.BROWN_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 3), itemStack(SpectrumBlocks.BROWN_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/cyan", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_CYAN_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 6), itemStack(SpectrumBlocks.CYAN_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/gray", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_GRAY_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GRAY_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 2, BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.GRAY_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/green", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_GREEN_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.GREEN_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/light_blue", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_LIGHT_BLUE_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 2), itemStack(SpectrumBlocks.LIGHT_BLUE_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/light_gray", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_LIGHT_GRAY_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIGHT_GRAY_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.LIGHT_GRAY_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/lime", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_LIME_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.LIME_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.LIME_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/magenta", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_MAGENTA_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 6), itemStack(SpectrumBlocks.MAGENTA_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/orange", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ORANGE_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.ORANGE_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 2, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.ORANGE_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/pink", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_PINK_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PINK_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.PINK_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/purple", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_PURPLE_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.PURPLE_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/red", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_RED_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.RED_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 3, BuiltinGemstoneColor.YELLOW, 3), itemStack(SpectrumBlocks.RED_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/white", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_WHITE_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.WHITE_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 6), itemStack(SpectrumBlocks.WHITE_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
		add(output, "tier3/glowblocks/yellow", new ShapedPedestalRecipe(
					"glowblocks", optionalLocation(SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_YELLOW_GLOWBLOCK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1)), "PQP", "QPQ", "PQP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 6), itemStack(SpectrumBlocks.YELLOW_GLOWBLOCK.get(), 4), 1F, 200, false, false
				));
	}

	private static void generateTier3IdolsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/idols/axolotl", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_AXOLOTL_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.AXOLOTL_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/bat", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BAT).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.BAT_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/bee", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BEE).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.BEE_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/blaze", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BLAZE).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.BLAZE_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/cat", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAT).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.CAT_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/chicken", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CHICKEN).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.CHICKEN_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/cow", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_BOVINE_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.COW_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/creeper", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(Items.CREEPER_HEAD, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.CREEPER_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/ender_dragon", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(Items.DRAGON_HEAD, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ENDER_DRAGON_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/enderman", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ENDERMAN).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ENDERMAN_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/endermite", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ENDERMITE).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ENDERMITE_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/evoker", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.EVOKER).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.EVOKER_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/fish", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_FISH_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.FISH_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/fox", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_FOX_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.FOX_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/ghast", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GHAST).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.GHAST_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/glow_squid", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GLOW_SQUID).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.GLOW_SQUID_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/goat", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GOAT).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.GOAT_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/guardian", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_GUARDIAN_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.GUARDIAN_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/horse", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_EQUIDAE_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.HORSE_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/illusioner", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ILLUSIONER).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ILLUSIONER_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/ocelot", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.OCELOT).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.OCELOT_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/parrot", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_PARROT_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.PARROT_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/phantom", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PHANTOM).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.PHANTOM_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/pig", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PIG).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.PIG_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/piglin", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(Items.PIGLIN_HEAD, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.PIGLIN_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/polar_bear", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.POLAR_BEAR).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.POLAR_BEAR_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/pufferfish", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PUFFERFISH).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.PUFFERFISH_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/rabbit", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.RABBIT).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.RABBIT_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/sheep", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHEEP).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SHEEP_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/shulker", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SHULKER_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/silverfish", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SILVERFISH).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SILVERFISH_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/skeleton", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(Items.SKELETON_SKULL, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SKELETON_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/slime", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_SLIME_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SLIME_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/snow_golem", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SNOW_GOLEM).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SNOW_GOLEM_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/spider", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_SPIDER_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SPIDER_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/squid", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SQUID).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.SQUID_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/stray", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRAY).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.STRAY_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/strider", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRIDER).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.STRIDER_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/turtle", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.TURTLE).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.TURTLE_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/witch", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITCH).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.WITCH_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/wither", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITHER).asItem(), 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.WITHER_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/wither_skeleton", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', itemIngredient(Items.WITHER_SKELETON_SKULL, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.WITHER_SKELETON_IDOL.get(), 1), 2F, 200, false, false
				));
		add(output, "tier3/idols/zombie", new ShapedPedestalRecipe(
					"idols", optionalLocation(SpectrumAdvancements.UNLOCK_IDOLS), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('H', tagIngredient(SpectrumItemTags.MOB_HEADS_ZOMBIE_HEADS, 1), 'V', itemIngredient(SpectrumItems.VEGETAL.get(), 1), 'Q', itemIngredient(SpectrumItems.QUITOXIC_POWDER.get(), 1), 'S', itemIngredient(SpectrumItems.STARDUST.get(), 1)), "SVS", "VHV", "QVQ"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ZOMBIE_IDOL.get(), 1), 2F, 200, false, false
				));
	}

	private static void generateTier3PastelNetworkRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/pastel_network/connection_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CONNECTION_NODE.get(), 4), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/connection_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(Tags.Items.GEMS_QUARTZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumBlocks.CONNECTION_NODE.get(), 32), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_gather_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.FLUID_GATHER_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_gather_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.FLUID_GATHER_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_provider_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1), itemStack(SpectrumBlocks.FLUID_PROVIDER_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_provider_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.FLUID_PROVIDER_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_sender_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.FLUID_SENDER_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_sender_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.FLUID_SENDER_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_storage_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1), itemStack(SpectrumBlocks.FLUID_STORAGE_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/fluid_storage_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1)), " M ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.FLUID_STORAGE_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/ink_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_INK), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.PIGMENTS, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.INK_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/ink_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_INK_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.PIGMENTS, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.INK_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_gather_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ITEM_GATHER_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_gather_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ITEM_GATHER_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_provider_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1), itemStack(SpectrumBlocks.ITEM_PROVIDER_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_provider_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4), itemStack(SpectrumBlocks.ITEM_PROVIDER_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_sender_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 1), itemStack(SpectrumBlocks.ITEM_SENDER_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_sender_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4), itemStack(SpectrumBlocks.ITEM_SENDER_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_storage_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1), itemStack(SpectrumBlocks.ITEM_STORAGE_NODE.get(), 1), 1F, 80, false, false
				));
		add(output, "tier3/pastel_network/item_storage_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1)), " A ", "ASA", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4), itemStack(SpectrumBlocks.ITEM_STORAGE_NODE.get(), 8), 4F, 80, false, false
				));
		add(output, "tier3/pastel_network/omni_gather_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.OMNI_GATHER_NODE.get(), 1), 1F, 240, false, false
				));
		add(output, "tier3/pastel_network/omni_gather_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 16, BuiltinGemstoneColor.WHITE, 16), itemStack(SpectrumBlocks.OMNI_GATHER_NODE.get(), 8), 4F, 240, false, false
				));
		add(output, "tier3/pastel_network/omni_provider_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.OMNI_PROVIDER_NODE.get(), 1), 1F, 240, false, false
				));
		add(output, "tier3/pastel_network/omni_provider_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 16, BuiltinGemstoneColor.WHITE, 16), itemStack(SpectrumBlocks.OMNI_PROVIDER_NODE.get(), 8), 4F, 240, false, false
				));
		add(output, "tier3/pastel_network/omni_sender_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 4, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.OMNI_SENDER_NODE.get(), 1), 1F, 240, false, false
				));
		add(output, "tier3/pastel_network/omni_sender_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 16, BuiltinGemstoneColor.WHITE, 16), itemStack(SpectrumBlocks.OMNI_SENDER_NODE.get(), 8), 4F, 240, false, false
				));
		add(output, "tier3/pastel_network/omni_storage_node", new ShapedPedestalRecipe(
					"pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.OMNI_STORAGE_NODE.get(), 1), 1F, 240, false, false
				));
		add(output, "tier3/pastel_network/omni_storage_node_refined", new ShapedPedestalRecipe(
					"pure_pastel_network", optionalLocation(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI_REFINED), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'X', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'Y', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'A', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENTS, 1)), " A ", "PSM", "YXY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 16, BuiltinGemstoneColor.WHITE, 16), itemStack(SpectrumBlocks.OMNI_STORAGE_NODE.get(), 8), 4F, 240, false, false
				));
	}

	private static void generateTier3RunesRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/runes/onyx_engraved_basalt_from_blocks", new ShapedPedestalRecipe(
					"onyx_engraved_blocks", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.ONYX_BLOCK.get(), 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ONYX_ENGRAVED_BASALT.get(), 1), 1F, 160, false, false
				));
		add(output, "tier3/runes/onyx_engraved_basalt_from_cluster", new ShapedPedestalRecipe(
					"onyx_engraved_blocks", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.ONYX_BLOCK.get(), 1), 'C', itemIngredient(SpectrumBlocks.ONYX_CLUSTER.get(), 1)), "WXW", "XCX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ONYX_ENGRAVED_BASALT.get(), 8), 1F, 160, false, false
				));
		add(output, "tier3/runes/onyx_engraved_calcite_from_blocks", new ShapedPedestalRecipe(
					"onyx_engraved_blocks", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.ONYX_BLOCK.get(), 1)), "WXW", "XXX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1), itemStack(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.get(), 1), 1F, 160, false, false
				));
		add(output, "tier3/runes/onyx_engraved_calcite_from_cluster", new ShapedPedestalRecipe(
					"onyx_engraved_blocks", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.ONYX_BLOCK.get(), 1), 'C', itemIngredient(SpectrumBlocks.ONYX_CLUSTER.get(), 1)), "WXW", "XCX", "WXW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 4), itemStack(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.get(), 8), 1F, 160, false, false
				));
	}

	private static void generateTier3SemiPermeableGlassRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/semi_permeable_glass/amethyst", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.AMETHYST_SHARD, 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PSP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 8), itemStack(SpectrumBlocks.AMETHYST_SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
		add(output, "tier3/semi_permeable_glass/citrine", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_CITRINE, 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PSP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8), itemStack(SpectrumBlocks.CITRINE_SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
		add(output, "tier3/semi_permeable_glass/glass", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PGP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1, BuiltinGemstoneColor.CYAN, 1), itemStack(SpectrumBlocks.SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
		add(output, "tier3/semi_permeable_glass/moonstone", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MOONSTONE_SEMI_PERMEABLE_GLASS), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PSP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 8), itemStack(SpectrumBlocks.MOONSTONE_SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
		add(output, "tier3/semi_permeable_glass/onyx", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PSP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 8), itemStack(SpectrumBlocks.ONYX_SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
		add(output, "tier3/semi_permeable_glass/radiant", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PSP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 2), itemStack(SpectrumBlocks.RADIANT_SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
		add(output, "tier3/semi_permeable_glass/tinted", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(SpectrumItems.ONYX_SHARD.get(), 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.TINTED_GLASS, 1)), "GPG", "PSP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumBlocks.TINTED_SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
		add(output, "tier3/semi_permeable_glass/topaz", new ShapedPedestalRecipe(
					"semi_permeable_glass", optionalLocation(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('S', tagIngredient(SpectrumItemTags.GEMS_TOPAZ, 1), 'P', itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1), 'G', itemIngredient(Items.GLASS, 1)), "GPG", "PSP", "GPG"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 8), itemStack(SpectrumBlocks.TOPAZ_SEMI_PERMEABLE_GLASS.get(), 6), 1F, 80, false, false
				));
	}

	private static void generateTier3TrinketsRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier3/trinkets/fanciful_belt", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_BELT), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('L', itemIngredient(Items.LEATHER, 1), 'G', itemIngredient(Items.GOLD_INGOT, 1)), " L ", "L L", "GL "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.FANCIFUL_BELT.get(), 1), 0.5F, 200, false, false
				));
		add(output, "tier3/trinkets/fanciful_circlet", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_CIRCLET), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('L', itemIngredient(Items.TUFF, 1), 'Q', tagIngredient(Tags.Items.GEMS_QUARTZ, 1)), " L ", "L L", "QL "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.FANCIFUL_CIRCLET.get(), 1), 0.5F, 200, false, false
				));
		add(output, "tier3/trinkets/fanciful_gloves", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_GLOVES), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('T', itemIngredient(Items.TUFF, 1), 'L', itemIngredient(Items.LEATHER, 1)), " L ", "L L", "T T"),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.FANCIFUL_GLOVES.get(), 1), 0.5F, 200, false, false
				));
		add(output, "tier3/trinkets/fanciful_pendant", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_PENDANT), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(Items.GOLD_INGOT, 1), 'L', itemIngredient(Items.LAPIS_LAZULI, 1)), " G ", "G G", "LG "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.FANCIFUL_PENDANT.get(), 1), 0.5F, 200, false, false
				));
		add(output, "tier3/trinkets/fanciful_tuff_ring", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_TUFF_RING), optionalLocation(null), List.of(),
					PedestalRecipeTier.ADVANCED, RawShapedPedestalRecipe.create(Map.of('L', itemIngredient(Items.TUFF, 1)), " L ", "L L", " L "),
					Map.<GemstoneColor, Integer>of(), itemStack(SpectrumItems.FANCIFUL_TUFF_RING.get(), 1), 0.5F, 200, false, false
				));
	}

	private static void generateTier4Recipes(RecipeOutput output, HolderLookup.Provider registries) {
		generateTier4RootRecipes(output, registries);
		generateTier4GlassAmpoulesRecipes(output, registries);
		generateTier4RunesRecipes(output, registries);
		generateTier4VanillaRecipes(output, registries);
	}

	private static void generateTier4RootRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier4/celestial_pocketwatch", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_CELESTIAL_POCKETWATCH), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('A', itemIngredient(Items.AMETHYST_SHARD, 1), 'C', itemIngredient(SpectrumItems.PALTAERIA_GEM.get(), 1), 'P', itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1)), "PAP", "ACA", "PAP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 16, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.CELESTIAL_POCKETWATCH.get(), 1), 4F, 2400, false, false
				));
		add(output, "tier4/concealing_oils", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumItems.PURE_QUARTZ.get(), 1), 'F', itemIngredient(SpectrumItems.BISMUTH_FLAKE.get(), 1), 'N', itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 1)), " F ", "BNB", " B "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 8, BuiltinGemstoneColor.WHITE, 8), itemStack(SpectrumItems.CONCEALING_OILS.get(), 1), 2F, 800, false, false
				));
		add(output, "tier4/crystallarieum", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('I', itemIngredient(SpectrumItems.BISMUTH_CRYSTAL.get(), 1), 'C', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'B', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'P', tagIngredient(SpectrumItemTags.PIGMENT_BLOCKS, 1)), "I I", "CPC", "BPB"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 8, BuiltinGemstoneColor.MAGENTA, 16, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.CRYSTALLARIEUM.get(), 1), 8F, 1200, false, false
				));
		add(output, "tier4/daydreamer", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_DAYDREAMER), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.MOONSTONE_CORE.get(), 1), 'W', itemIngredient(SpectrumItems.WHITE_PIGMENT.get(), 1), 'C', itemIngredient(SpectrumItems.PURE_COPPER.get(), 1), 'B', itemIngredient(SpectrumItems.BLACK_PIGMENT.get(), 1), 'A', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'P', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1)), "WCB", "PMP", "AAA"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 32, BuiltinGemstoneColor.WHITE, 16), itemStack(SpectrumBlocks.DAYDREAMER.get(), 1), 4F, 3200, false, false
				));
		add(output, "tier4/dragonrending_pickaxe", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRAGONRENDING_PICKAXE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.SMOOTH_BASALT, 1), 'M', itemIngredient(SpectrumItems.DRAGONBONE_CHUNK.get(), 1), 'P', tagIngredient(SpectrumItemTags.RESPLENDENT_FEATHERS, 1)), "MPM", " S ", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.MAGENTA, 4, BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.WHITE, 4), enchantedItemStack(registries, SpectrumItems.DRAGONRENDING_PICKAXE.get(), 1, Map.of(ResourceLocation.parse("spectrum:razing"), 3)), 2F, 600, false, false
				));
		add(output, "tier4/everpromise_ribbon", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_EVERPROMISE_RIBBON_RECIPE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.STRING, 1), 'M', itemIngredient(SpectrumItems.PURE_MALACHITE.get(), 1), 'P', itemIngredient(SpectrumItems.JADEITE_PETALS.get(), 1)), "PS ", "PSS", "MPP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 1, BuiltinGemstoneColor.MAGENTA, 1, BuiltinGemstoneColor.YELLOW, 1, BuiltinGemstoneColor.WHITE, 8), itemStack(SpectrumItems.EVERPROMISE_RIBBON.get(), 1), 2F, 800, false, false
				));
		add(output, "tier4/fanciful_bismuth_ring", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_BISMUTH_RING), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('B', itemIngredient(SpectrumItems.BISMUTH_CRYSTAL.get(), 1)), " B ", "B B", " B "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 8), itemStack(SpectrumItems.FANCIFUL_BISMUTH_RING.get(), 1), 2F, 800, false, false
				));
		add(output, "tier4/paltaeria_gem", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('#', itemIngredient(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 1), 'X', itemIngredient(Items.DIAMOND, 1)), "###", "#X#", "###"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.PALTAERIA_GEM.get(), 1), 0.5F, 400, false, true
				));
		add(output, "tier4/perturbed_eye", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_PERTURBED_EYE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('E', itemIngredient(Items.ENDER_EYE, 1), 'R', itemIngredient(SpectrumBlocks.RADIATING_ENDER.get(), 1), 'P', itemIngredient(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 1)), "EPE", "PRP", "EPE"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.PERTURBED_EYE.get(), 4), 4F, 2400, false, false
				));
		add(output, "tier4/pyrite_projector", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_PYRITE_PROJECTOR), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumBlocks.PYRITE.get(), 1), 'M', itemIngredient(SpectrumItems.MOONSTONE_CORE.get(), 1), 'G', itemIngredient(Items.GLOW_LICHEN, 1)), "GGG", "PMP", "PPP"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 16, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.PYRITE_PROJECTOR.get(), 4), 2F, 800, false, false
				));
		add(output, "tier4/resonant_pickaxe", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_RESONANT_PICKAXE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('S', itemIngredient(Items.SMOOTH_BASALT, 1), 'M', itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1), 'P', itemIngredient(SpectrumItems.RESONANCE_SHARD.get(), 1)), "MPM", " S ", " S "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 8, BuiltinGemstoneColor.WHITE, 4), enchantedItemStack(registries, SpectrumItems.RESONANT_PICKAXE.get(), 1, Map.of(ResourceLocation.parse("spectrum:resonance"), 1)), 2F, 600, false, false
				));
		add(output, "tier4/staff_of_remembrance", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_STAFF_OF_REMEMBRANCE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.MOONSTONE_CORE.get(), 1), 'D', itemIngredient(SpectrumItems.DRAGONBONE_CHUNK.get(), 1), 'J', itemIngredient(SpectrumItems.JADEITE_PETALS.get(), 1)), " JM", " DJ", "D  "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 8, BuiltinGemstoneColor.BLACK, 2), itemStack(SpectrumItems.STAFF_OF_REMEMBRANCE.get(), 1), 4F, 2400, false, false
				));
		add(output, "tier4/upgrade_efficiency2", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY2), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, List.of(itemIngredient(SpectrumBlocks.UPGRADE_EFFICIENCY.get(), 1), itemIngredient(SpectrumItems.PURE_EMERALD.get(), 1)),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 32), itemStack(SpectrumBlocks.UPGRADE_EFFICIENCY2.get(), 1), 4F, 6000, false, false
				));
		add(output, "tier4/upgrade_speed3", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_SPEED3), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, List.of(itemIngredient(SpectrumBlocks.UPGRADE_SPEED2.get(), 1), itemIngredient(SpectrumItems.PURE_IRON.get(), 1)),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.UPGRADE_SPEED3.get(), 1), 4F, 6000, false, false
				));
		add(output, "tier4/upgrade_yield", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_YIELD), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('Y', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'P', itemIngredient(SpectrumItems.PALTAERIA_GEM.get(), 1), 'C', itemIngredient(SpectrumItems.STRATINE_GEM.get(), 1), 'L', itemIngredient(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 1)), "LPL", "CPC", "YYY"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 16), itemStack(SpectrumBlocks.UPGRADE_YIELD.get(), 1), 4F, 3600, false, false
				));
		add(output, "tier4/upgrade_yield2", new ShapelessPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_YIELD2), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, List.of(itemIngredient(SpectrumBlocks.UPGRADE_YIELD.get(), 1), itemIngredient(SpectrumItems.PURE_DIAMOND.get(), 1)),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 32), itemStack(SpectrumBlocks.UPGRADE_YIELD2.get(), 1), 4F, 6000, false, false
				));
	}

	private static void generateTier4GlassAmpoulesRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier4/glass_ampoules/azurite", new ShapedPedestalRecipe(
					"glass_ampoules", optionalLocation(SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_AZURITE_AMPOULE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 1), 'S', itemIngredient(SpectrumItems.RAW_AZURITE.get(), 1), 'R', itemIngredient(SpectrumItems.RESONANCE_SHARD.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.AZURITE_GLASS_AMPOULE.get(), 4), 1F, 1200, false, false
				));
		add(output, "tier4/glass_ampoules/azurite_from_refined", new ShapedPedestalRecipe(
					"glass_ampoules", optionalLocation(SpectrumAdvancements.UNLOCKS_AMPOULES_PURE_AZURITE_AMPOULE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PALTAERIA_GEM.get(), 1), 'S', itemIngredient(SpectrumItems.PURE_AZURITE.get(), 1), 'R', itemIngredient(SpectrumItems.RESONANCE_SHARD.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.AZURITE_GLASS_AMPOULE.get(), 32), 4F, 1200, false, false
				));
		add(output, "tier4/glass_ampoules/bloodstone", new ShapedPedestalRecipe(
					"glass_ampoules", optionalLocation(SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_BLOODSTONE_AMPOULE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 1), 'S', itemIngredient(SpectrumItems.RAW_BLOODSTONE.get(), 1), 'R', itemIngredient(SpectrumItems.RESONANCE_SHARD.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.BLOODSTONE_GLASS_AMPOULE.get(), 4), 1F, 1200, false, false
				));
		add(output, "tier4/glass_ampoules/bloodstone_from_refined", new ShapedPedestalRecipe(
					"glass_ampoules", optionalLocation(SpectrumAdvancements.UNLOCKS_AMPOULES_PURE_BLOODSTONE_AMPOULE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PALTAERIA_GEM.get(), 1), 'S', itemIngredient(SpectrumItems.PURE_BLOODSTONE.get(), 1), 'R', itemIngredient(SpectrumItems.RESONANCE_SHARD.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.BLOODSTONE_GLASS_AMPOULE.get(), 32), 4F, 1200, false, false
				));
		add(output, "tier4/glass_ampoules/malachite", new ShapedPedestalRecipe(
					"glass_ampoules", optionalLocation(SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_MALACHITE_AMPOULE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 1), 'S', itemIngredient(SpectrumItems.RAW_MALACHITE.get(), 1), 'R', itemIngredient(SpectrumItems.RESONANCE_SHARD.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.MALACHITE_GLASS_AMPOULE.get(), 4), 1F, 1200, false, false
				));
		add(output, "tier4/glass_ampoules/malachite_from_refined", new ShapedPedestalRecipe(
					"glass_ampoules", optionalLocation(SpectrumAdvancements.UNLOCKS_AMPOULES_PURE_MALACHITE_AMPOULE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('P', itemIngredient(SpectrumItems.PALTAERIA_GEM.get(), 1), 'S', itemIngredient(SpectrumItems.PURE_MALACHITE.get(), 1), 'R', itemIngredient(SpectrumItems.RESONANCE_SHARD.get(), 1)), "SPS", "PRP", "SPS"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.BLACK, 1, BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumItems.MALACHITE_GLASS_AMPOULE.get(), 32), 1F, 1200, false, false
				));
	}

	private static void generateTier4RunesRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier4/runes/moonstone_engraved_basalt_from_blocks", new ShapedPedestalRecipe(
					"moonstone_engraved_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.MOONSTONE_BLOCK.get(), 1)), "WWW", "XXX", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 1), itemStack(SpectrumBlocks.MOONSTONE_ENGRAVED_BASALT.get(), 1), 1F, 320, false, false
				));
		add(output, "tier4/runes/moonstone_engraved_basalt_from_cluster", new ShapedPedestalRecipe(
					"moonstone_engraved_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_BASALT.get(), 1), 'X', itemIngredient(SpectrumBlocks.MOONSTONE_BLOCK.get(), 1), 'C', itemIngredient(SpectrumBlocks.MOONSTONE_CLUSTER.get(), 1)), "WWW", "XCX", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.MOONSTONE_ENGRAVED_BASALT.get(), 8), 1F, 320, false, false
				));
		add(output, "tier4/runes/moonstone_engraved_calcite_from_blocks", new ShapedPedestalRecipe(
					"moonstone_engraved_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.MOONSTONE_BLOCK.get(), 1)), "WWW", "XXX", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 1), itemStack(SpectrumBlocks.MOONSTONE_ENGRAVED_CALCITE.get(), 1), 1F, 320, false, false
				));
		add(output, "tier4/runes/moonstone_engraved_calcite_from_cluster", new ShapedPedestalRecipe(
					"moonstone_engraved_blocks", optionalLocation(SpectrumAdvancements.COLLECT_MOONSTONE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('W', itemIngredient(SpectrumBlocks.POLISHED_CALCITE.get(), 1), 'X', itemIngredient(SpectrumBlocks.MOONSTONE_BLOCK.get(), 1), 'C', itemIngredient(SpectrumBlocks.MOONSTONE_CLUSTER.get(), 1)), "WWW", "XCX", "WWW"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.WHITE, 4), itemStack(SpectrumBlocks.MOONSTONE_ENGRAVED_CALCITE.get(), 8), 1F, 320, false, false
				));
	}

	private static void generateTier4VanillaRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		add(output, "tier4/vanilla/elytra", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('G', itemIngredient(SpectrumItems.PALTAERIA_GEM.get(), 1), 'P', itemIngredient(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 1), 'M', itemIngredient(Items.PHANTOM_MEMBRANE, 1), 'C', itemIngredient(Items.POPPED_CHORUS_FRUIT, 1)), "CGC", "MPM", "MPM"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 2, BuiltinGemstoneColor.WHITE, 8), itemStack(Items.ELYTRA, 1), 4F, 1200, false, false
				));
		add(output, "tier4/vanilla/heavy_core", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_HEAVY_CORE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumBlocks.BASAL_MARBLE.get(), 1), 'B', itemIngredient(SpectrumItems.BISMUTH_CRYSTAL.get(), 1), 'S', itemIngredient(SpectrumItems.STRATINE_GEM.get(), 1)), "MBM", "MSM", "MBM"),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.CYAN, 12, BuiltinGemstoneColor.WHITE, 4), itemStack(Items.HEAVY_CORE, 1), 3F, 1200, false, false
				));
		add(output, "tier4/vanilla/trident", new ShapedPedestalRecipe(
					"", optionalLocation(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE), optionalLocation(null), List.of(),
					PedestalRecipeTier.COMPLEX, RawShapedPedestalRecipe.create(Map.of('M', itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1), 'P', itemIngredient(Items.PRISMARINE_SHARD, 1), 'S', itemIngredient(Items.STICK, 1)), " PP", " MP", "S  "),
					Map.<GemstoneColor, Integer>of(BuiltinGemstoneColor.YELLOW, 2, BuiltinGemstoneColor.CYAN, 4, BuiltinGemstoneColor.WHITE, 4), itemStack(Items.TRIDENT, 1), 2F, 1200, false, false
				));
	}
	private static void add(RecipeOutput output, String path, PedestalRecipe recipe) {
		output.accept(ResourceLocation.parse("spectrum:pedestal/" + path), recipe, null);
	}

	private static IngredientStack itemIngredient(ItemLike item, int count) {
		return IngredientStack.ofItems(item.asItem(), count);
	}

	private static IngredientStack tagIngredient(TagKey<Item> tag, int count) {
		return IngredientStack.ofTag(tag, count);
	}

	private static IngredientStack infusedBeverageIngredient(String variant, int color, int count) {
		return new IngredientStack(
				Ingredient.of(SpectrumItems.INFUSED_BEVERAGE.get()),
				DataComponentPredicate.EMPTY,
				Map.of(SpectrumItemSubPredicateTypes.INFUSED_BEVERAGE, new InfusedBeveragePredicate(Optional.of(variant))),
				DataComponentPatch.builder().set(SpectrumDataComponentTypes.INFUSED_BEVERAGE.get(), new InfusedBeverageComponent(variant, color)).build(),
				count
		);
	}

	private static ItemStack itemStack(ItemLike item, int count) {
		return new ItemStack(item, count);
	}

	private static ItemStack enchantedItemStack(HolderLookup.Provider registries, ItemLike item, int count, Map<ResourceLocation, Integer> enchantments) {
		ItemEnchantments.Mutable itemEnchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		for (Map.Entry<ResourceLocation, Integer> entry : enchantments.entrySet()) {
			ResourceKey<Enchantment> enchantmentKey = ResourceKey.create(Registries.ENCHANTMENT, entry.getKey());
			Holder<Enchantment> enchantment = registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantmentKey);
			itemEnchantments.set(enchantment, entry.getValue());
		}
		ItemStack result = itemStack(item, count);
		result.set(DataComponents.ENCHANTMENTS, itemEnchantments.toImmutable());
		return result;
	}

	private static ItemStack unstableTntStack() {
		ItemStack result = itemStack(Items.TNT, 2);
		result.set(DataComponents.BLOCK_STATE, new BlockItemStateProperties(Map.of("unstable", "true")));
		result.set(DataComponents.LORE, new ItemLore(List.of(Component.literal("unstable"))));
		return result;
	}

	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}
}