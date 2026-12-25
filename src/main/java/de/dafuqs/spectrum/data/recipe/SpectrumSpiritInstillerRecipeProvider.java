package de.dafuqs.spectrum.data.recipe;


import de.dafuqs.spectrum.registries.SpectrumItemTags;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.Tags;
import de.dafuqs.spectrum.api.recipe.IngredientStack;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullBlock;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullType;
import de.dafuqs.spectrum.components.MemoryComponent;
import de.dafuqs.spectrum.recipe.spirit_instiller.SpiritInstillerRecipe;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumDataComponentTypes;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.*;
import net.minecraft.data.recipes.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.*;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.ItemLike;

import java.util.*;
import java.util.function.Consumer;

public class SpectrumSpiritInstillerRecipeProvider {
	public static void generateRecipes(RecipeOutput output) {
		generateRootRecipes(output);
		generateSecretRecipes(output);
		generateMemoryRecipes(output);
		generateHeadFusionRecipes(output);
	}
	
	private static void generateRootRecipes(RecipeOutput output) {
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/blood_orchid"), new SpiritInstillerRecipe(
					"",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_BLOOD_ORCHID),
					Optional.empty(),
					List.of(),
					itemIngredient(SpectrumItems.VEGETAL.get(), 8),
					itemIngredient(SpectrumBlocks.RESONANT_LILY.get(), 1),
					itemIngredient(SpectrumItems.BLOOD_ORCHID_PETAL.get(), 1),
					itemStack(SpectrumBlocks.BLOOD_ORCHID.get(), 1),
					400, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/budding_onyx"), new SpiritInstillerRecipe(
					"",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_BUDDING_ONYX),
					Optional.empty(),
					List.of(),
					itemIngredient(SpectrumBlocks.ONYX_BLOCK.get(), 1),
					itemIngredient(SpectrumItems.MIDNIGHT_ABERRATION.get(), 1),
					itemIngredient(SpectrumItems.MOONSTRUCK_NECTAR.get(), 1),
					itemStack(SpectrumBlocks.BUDDING_ONYX.get(), 1),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/germinated_jade_vine_bulb"), new SpiritInstillerRecipe(
					"",
					optionalLocation(SpectrumAdvancements.COLLECT_HIBERNATING_JADE_VINE_BULB),
					Optional.empty(),
					List.of(),
					itemIngredient(SpectrumItems.HIBERNATING_JADE_VINE_BULB.get(), 1),
					itemIngredient(SpectrumItems.LIQUID_CRYSTAL_BUCKET.get(), 1),
					itemIngredient(SpectrumItems.VEGETAL.get(), 16),
					itemStack(SpectrumItems.GERMINATED_JADE_VINE_BULB.get(), 1),
					600, 20.0F, false, false
				), null);
		
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/nectar_lance"), new SpiritInstillerRecipe(
				"",
				optionalLocation(SpectrumAdvancements.UNLOCKS_EQUIPMENT_NECTAR_LANCE),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.KNOTTED_SWORD.get(), 1),
				itemIngredient(SpectrumItems.EVERNECTAR.get(), 1),
				itemIngredient(SpectrumItems.AETHER_VESTIGES.get(), 1),
				itemStack(SpectrumItems.NECTAR_LANCE.get(), 1),
				1200, 16.0F, false, true
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/ominous_sapling"), new SpiritInstillerRecipe(
				"",
				optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_OMINOUS_SAPLING),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(ItemTags.SAPLINGS, 1),
				itemIngredient(SpectrumItems.SPECTRAL_SHARD.get(), 1),
				itemStack(SpectrumBlocks.OMINOUS_SAPLING.get(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/heart_of_the_sea"), new SpiritInstillerRecipe(
				"",
				optionalLocation(SpectrumAdvancements.UNLOCKS_ITEMS_HEART_OF_THE_SEA),
				Optional.empty(),
				List.of(),
				itemIngredient(Items.NAUTILUS_SHELL, 1),
				itemIngredient(SpectrumItems.MOONSTRUCK_NECTAR.get(), 1),
				itemIngredient(SpectrumItems.MERMAIDS_GEM.get(), 1),
				itemStack(Items.HEART_OF_THE_SEA, 1),
				200, 2.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/chorus_flower"), new SpiritInstillerRecipe(
				"",
				Optional.empty(),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 8),
				itemIngredient(Items.ECHO_SHARD, 1),
				itemIngredient(SpectrumBlocks.RESONANT_LILY.get(), 1),
				itemStack(Items.CHORUS_FLOWER, 1),
				1200, 10.0F, false, false
		), null);
	}
	
	private static void generateSecretRecipes(RecipeOutput output) {
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/secret/germinated_jade_vine_crossbreeding"), new SpiritInstillerRecipe(
				"",
				Optional.empty(),
				optionalLocation(SpectrumAdvancements.LATEGAME_CREATE_JADE_VINE),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 8),
				itemIngredient(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.get(), 1),
				itemIngredient(SpectrumBlocks.JADEITE_LOTUS_BULB.get(), 1),
				itemStack(SpectrumItems.GERMINATED_JADE_VINE_BULB.get(), 1),
				200, 2.0F, false, false
		), null);
	}
	
	private static void generateHeadFusionRecipes(RecipeOutput output) {
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/ghast"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_NIGHTDEW_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PHANTOM).asItem(), 1),
				itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 2),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GHAST).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/glow_squid"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SQUID).asItem(), 1),
				itemIngredient(SpectrumItems.SHIMMERSTONE_GEM.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GLOW_SQUID).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/husk"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_INCANDESCENT_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(Items.ZOMBIE_HEAD, 1),
				itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HUSK).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/magma_cube"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_INCANDESCENT_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SLIME).asItem(), 1),
				itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MAGMA_CUBE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/mooshroom_brown"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.COW).asItem(), 1),
				itemIngredient(Items.BROWN_MUSHROOM, 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MOOSHROOM_BROWN).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/mooshroom_red"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.COW).asItem(), 1),
				itemIngredient(Items.RED_MUSHROOM, 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MOOSHROOM_RED).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/mule"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HORSE).asItem(), 1),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.DONKEY).asItem(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MULE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/phantom"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_NIGHTDEW_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BAT).asItem(), 1),
				itemIngredient(SpectrumItems.NIGHTDEW_SPROUT.get(), 2),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PHANTOM).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/piglin"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PIG).asItem(), 1),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PILLAGER).asItem(), 1),
				itemStack(Items.PIGLIN_HEAD, 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/skeleton_horse"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_STORM_STONE_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HORSE).asItem(), 1),
				itemIngredient(SpectrumItems.STORM_STONE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SKELETON_HORSE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/stray"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_FROSTBITE_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(Items.SKELETON_SKULL, 1),
				itemIngredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRAY).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/strider"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_INCANDESCENT_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAMEL).asItem(), 1),
				itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRIDER).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/axolotl_blue"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_AXOLOTL_HEADS, 1),
				itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_BLUE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/axolotl_brown"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_AXOLOTL_HEADS, 1),
				itemIngredient(SpectrumItems.BROWN_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_WILD).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/axolotl_cyan"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_AXOLOTL_HEADS, 1),
				itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_CYAN).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/axolotl_gold"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_AXOLOTL_HEADS, 1),
				itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_GOLD).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/axolotl_leucistic"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_AXOLOTL_HEADS, 1),
				itemIngredient(SpectrumItems.PINK_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_LEUCISTIC).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/fox_arctic"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_FROSTBITE_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_RED).asItem(), 1),
				itemIngredient(SpectrumItems.FROSTBITE_ESSENCE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_ARCTIC).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/fox_red"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_INCANDESCENT_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_ARCTIC).asItem(), 1),
				itemIngredient(SpectrumItems.INCANDESCENT_ESSENCE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_RED).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/parrot_blue"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_PARROT_HEADS, 1),
				itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_BLUE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/parrot_cyan"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_PARROT_HEADS, 1),
				itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_YELLOW_BLUE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/parrot_gray"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_PARROT_HEADS, 1),
				itemIngredient(SpectrumItems.GRAY_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_GRAY).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/parrot_green"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_PARROT_HEADS, 1),
				itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_GREEN).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/parrot_red"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_PARROT_HEADS, 1),
				itemIngredient(SpectrumItems.RED_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_RED_BLUE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_black"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.BLACK_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BLACK).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_blue"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.BLUE_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BLUE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_brown"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.BROWN_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BROWN).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_cyan"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.CYAN_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_CYAN).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_gray"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.GRAY_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_GRAY).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_green"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.GREEN_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_GREEN).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_light_blue"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIGHT_BLUE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_light_gray"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.LIGHT_GRAY_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIGHT_GRAY).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_lime"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.LIME_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIME).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_magenta"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.MAGENTA_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_MAGENTA).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_orange"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.ORANGE_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_ORANGE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_pink"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.PINK_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_PINK).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_purple"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.PURPLE_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_PURPLE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_red"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.RED_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_RED).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_white"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.WHITE_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_WHITE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/variant_changing/shulker_yellow"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 1),
				tagIngredient(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, 1),
				itemIngredient(SpectrumItems.YELLOW_PIGMENT.get(), 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_YELLOW).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/witch"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_STORM_STONE_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VILLAGER).asItem(), 1),
				itemIngredient(SpectrumItems.STORM_STONE.get(), 4),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITCH).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/wither_skeleton"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(Items.SKELETON_SKULL, 1),
				itemIngredient(Items.BLAZE_POWDER, 2),
				itemStack(Items.WITHER_SKELETON_SKULL, 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/zoglin"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HOGLIN).asItem(), 1),
				itemIngredient(Items.ZOMBIE_HEAD, 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOGLIN).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/zombie_horse"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HORSE).asItem(), 1),
				itemIngredient(Items.ZOMBIE_HEAD, 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIE_HORSE).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/zombie_villager"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VILLAGER).asItem(), 1),
				itemIngredient(Items.ZOMBIE_HEAD, 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIE_VILLAGER).asItem(), 1),
				800, 4.0F, false, false
		), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/head_fusion/zombified_piglin"), new SpiritInstillerRecipe(
				"head_fusion",
				optionalLocation(SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES),
				Optional.empty(),
				List.of(),
				itemIngredient(SpectrumItems.VEGETAL.get(), 4),
				itemIngredient(Items.PIGLIN_HEAD, 1),
				itemIngredient(Items.ZOMBIE_HEAD, 1),
				itemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIFIED_PIGLIN).asItem(), 1),
				800, 4.0F, false, false
		), null);
	}
	
	private static void generateMemoryRecipes(RecipeOutput output) {
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/allay"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ALLAY).asItem(), 1),
					itemIngredient(Items.AMETHYST_SHARD, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:allay"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/armadillo"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ARMADILLO).asItem(), 1),
					itemIngredient(Items.SPIDER_EYE, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:armadillo"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/axolotl_blue"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_BLUE).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 4); entityData.putString("id", "minecraft:axolotl"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/axolotl_brown"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_WILD).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 1); entityData.putString("id", "minecraft:axolotl"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/axolotl_cyan"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_CYAN).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 3); entityData.putString("id", "minecraft:axolotl"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/axolotl_gold"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_GOLD).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 2); entityData.putString("id", "minecraft:axolotl"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/axolotl_leucistic"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_LEUCISTIC).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 0); entityData.putString("id", "minecraft:axolotl"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/bat"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BAT).asItem(), 1),
					itemIngredient(Items.GLOW_BERRIES, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:bat"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/bee"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BEE).asItem(), 1),
					itemIngredient(Items.HONEYCOMB, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:bee"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/blaze"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BLAZE).asItem(), 1),
					itemIngredient(Items.FIRE_CHARGE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:blaze"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/bogged"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BOGGED).asItem(), 1),
					tagIngredient(Tags.Items.MUSHROOMS, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:bogged"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/breeze"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BREEZE).asItem(), 1),
					itemIngredient(Items.WIND_CHARGE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:breeze"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/camel"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAMEL).asItem(), 1),
					itemIngredient(Items.CACTUS, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:camel"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/cat"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAT).asItem(), 1),
					itemIngredient(Items.STRING, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:cat"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/cave_spider"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAVE_SPIDER).asItem(), 1),
					itemIngredient(Items.SPIDER_EYE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:cave_spider"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/chicken"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CHICKEN).asItem(), 1),
					itemIngredient(Items.WHEAT_SEEDS, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:chicken"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/cod"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.COD).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:cod"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/cow"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.COW).asItem(), 1),
					itemIngredient(Items.WHEAT, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:cow"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/crawfish"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CRAWFISH).asItem(), 1),
					itemIngredient(Items.MUD, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "spectrum:crawfish"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/creeper"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(Items.CREEPER_HEAD, 1),
					itemIngredient(Items.GUNPOWDER, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:creeper"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/dolphin"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.DOLPHIN).asItem(), 1),
					tagIngredient(ItemTags.FISHES, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:dolphin"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/donkey"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.DONKEY).asItem(), 1),
					itemIngredient(Items.WHEAT, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:donkey"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/drowned"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.DROWNED).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:drowned"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/egg_laying_wooly_pig"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_EGG_LAYING_WOOLY_PIG_HEAD),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.EGG_LAYING_WOOLY_PIG).asItem(), 1),
					itemIngredient(SpectrumBlocks.AMARANTH_BUSHEL.get(), 1),
					memoryStack(8, entityData -> { entityData.putString("id", "spectrum:egg_laying_wooly_pig"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/elder_guardian"), new SpiritInstillerRecipe(
					"boss_memories",
					optionalLocation(SpectrumAdvancements.MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ELDER_GUARDIAN).asItem(), 1),
					itemIngredient(Items.PRISMARINE, 1),
					memoryStack(64, entityData -> { entityData.putString("id", "minecraft:elder_guardian"); }),
					800, 4.0F, false, false
				), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/ender_dragon"), new SpiritInstillerRecipe(
					"boss_memories",
					optionalLocation(SpectrumAdvancements.MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(Items.DRAGON_HEAD, 1),
					itemIngredient(Items.DRAGON_BREATH, 1),
					memoryStack(64, entityData -> { entityData.putString("id", "minecraft:ender_dragon"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/enderman"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ENDERMAN).asItem(), 1),
					itemIngredient(Items.ENDER_PEARL, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:enderman"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/endermite"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ENDERMITE).asItem(), 1),
					itemIngredient(Items.ENDER_PEARL, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:endermite"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/eraser"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ERASER).asItem(), 1),
					itemIngredient(Items.SPIDER_EYE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "spectrum:eraser"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/evoker"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.EVOKER).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:evoker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/fox_arctic"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_ARCTIC).asItem(), 1),
					tagIngredient(ItemTags.FOX_FOOD, 1),
					memoryStack(8, entityData -> { entityData.putString("Type", "snow"); entityData.putString("id", "minecraft:fox"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/fox_red"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_RED).asItem(), 1),
					tagIngredient(ItemTags.FOX_FOOD, 1),
					memoryStack(8, entityData -> { entityData.putString("Type", "red"); entityData.putString("id", "minecraft:fox"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/frog_cold"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FROG_COLD).asItem(), 1),
					itemIngredient(Items.SLIME_BALL, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:frog"); entityData.putString("variant", "minecraft:cold"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/frog_temperate"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FROG_TEMPERATE).asItem(), 1),
					itemIngredient(Items.SLIME_BALL, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:frog"); entityData.putString("variant", "minecraft:temperate"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/frog_warm"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FROG_WARM).asItem(), 1),
					itemIngredient(Items.SLIME_BALL, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:frog"); entityData.putString("variant", "minecraft:warm"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/ghast"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GHAST).asItem(), 1),
					itemIngredient(Items.PHANTOM_MEMBRANE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:ghast"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/glow_squid"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GLOW_SQUID).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:glow_squid"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/goat"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GOAT).asItem(), 1),
					itemIngredient(Items.WHEAT, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:goat"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/guardian"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GUARDIAN).asItem(), 1),
					itemIngredient(Items.PRISMARINE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:guardian"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/hoglin"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HOGLIN).asItem(), 1),
					itemIngredient(Items.CRIMSON_FUNGUS, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:hoglin"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/horse"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HORSE).asItem(), 1),
					itemIngredient(Items.HAY_BLOCK, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:horse"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/husk"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HUSK).asItem(), 1),
					itemIngredient(Items.ROTTEN_FLESH, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:husk"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/illusioner"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ILLUSIONER).asItem(), 1),
					tagIngredient(ItemTags.BANNERS, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:illusioner"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/iron_golem"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.IRON_GOLEM).asItem(), 1),
					itemIngredient(Items.IRON_BLOCK, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:iron_golem"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/kindling"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_KINDLING_MEMORY),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.KINDLING).asItem(), 1),
					tagIngredient(SpectrumItemTags.KINDLING_FOOD, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "spectrum:kindling"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/kindling_from_dragonbone"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_KINDLING_MEMORY),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumItems.DRAGONBONE_CHUNK.get(), 8),
					tagIngredient(SpectrumItemTags.KINDLING_FOOD, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "spectrum:kindling"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/koi"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.KOI).asItem(), 1),
					itemIngredient(Items.BONE_MEAL, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "spectrum:koi"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_black"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_BLACK).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:black"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_blue"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_BLUE).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:blue"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_brown"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_BROWN).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:brown"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_cyan"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_CYAN).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:cyan"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_gray"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_GRAY).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:gray"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_green"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_GREEN).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:green"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_light_blue"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_LIGHT_BLUE).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:light_blue"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_light_gray"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_LIGHT_GRAY).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:light_gray"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_lime"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_LIME).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:lime"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_magenta"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_MAGENTA).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:magenta"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_orange"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_ORANGE).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:orange"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_pink"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_PINK).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:pink"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_purple"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_PURPLE).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:purple"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_red"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_RED).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:red"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_white"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_WHITE).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:white"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/lizard_yellow"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_YELLOW).asItem(), 1),
					tagIngredient(Tags.Items.FOODS_RAW_MEAT, 1),
					memoryStack(16, entityData -> { entityData.putString("color", "spectrum:yellow"); entityData.putString("id", "spectrum:lizard"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/llama"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LLAMA).asItem(), 1),
					itemIngredient(Items.HAY_BLOCK, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:llama"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/magma_cube"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MAGMA_CUBE).asItem(), 1),
					itemIngredient(Items.MAGMA_CREAM, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:magma_cube"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/mooshroom_brown"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MOOSHROOM_BROWN).asItem(), 1),
					itemIngredient(Items.BROWN_MUSHROOM, 1),
					memoryStack(8, entityData -> { entityData.putString("Type", "brown"); entityData.putString("id", "minecraft:mooshroom"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/mooshroom_red"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MOOSHROOM_RED).asItem(), 1),
					itemIngredient(Items.RED_MUSHROOM, 1),
					memoryStack(8, entityData -> { entityData.putString("Type", "red"); entityData.putString("id", "minecraft:mooshroom"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/mule"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MULE).asItem(), 1),
					itemIngredient(Items.WHEAT, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:mule"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/ocelot"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.OCELOT).asItem(), 1),
					itemIngredient(Items.STRING, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:ocelot"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/panda"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PANDA).asItem(), 1),
					itemIngredient(Items.BAMBOO, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:panda"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/parrot_blue"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_BLUE).asItem(), 1),
					itemIngredient(Items.WHEAT_SEEDS, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 1); entityData.putString("id", "minecraft:parrot"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/parrot_cyan"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_YELLOW_BLUE).asItem(), 1),
					itemIngredient(Items.WHEAT_SEEDS, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 3); entityData.putString("id", "minecraft:parrot"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/parrot_gray"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_GRAY).asItem(), 1),
					itemIngredient(Items.WHEAT_SEEDS, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 4); entityData.putString("id", "minecraft:parrot"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/parrot_green"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_GREEN).asItem(), 1),
					itemIngredient(Items.WHEAT_SEEDS, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 2); entityData.putString("id", "minecraft:parrot"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/parrot_red"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_RED_BLUE).asItem(), 1),
					itemIngredient(Items.WHEAT_SEEDS, 1),
					memoryStack(4, entityData -> { entityData.putInt("Variant", 0); entityData.putString("id", "minecraft:parrot"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/phantom"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PHANTOM).asItem(), 1),
					itemIngredient(Items.PHANTOM_MEMBRANE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:phantom"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/pig"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PIG).asItem(), 1),
					itemIngredient(Items.CARROT, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:pig"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/piglin"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(Items.PIGLIN_HEAD, 1),
					itemIngredient(Items.GOLD_INGOT, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:piglin"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/piglin_brute"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PIGLIN_BRUTE).asItem(), 1),
					itemIngredient(Items.GOLD_BLOCK, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:piglin_brute"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/pillager"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PILLAGER).asItem(), 1),
					itemIngredient(Items.EMERALD, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:pillager"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/polar_bear"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.POLAR_BEAR).asItem(), 1),
					tagIngredient(ItemTags.FISHES, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:polar_bear"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/preservation_turret"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PRESERVATION_TURRET).asItem(), 1),
					itemIngredient(SpectrumItems.MOONSTONE_SHARD.get(), 1),
					memoryStack(16, entityData -> { entityData.putString("id", "spectrum:preservation_turret"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/pufferfish"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PUFFERFISH).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:pufferfish"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/rabbit"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.RABBIT).asItem(), 1),
					itemIngredient(Items.CARROT, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:rabbit"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/ravager"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.RAVAGER).asItem(), 1),
					tagIngredient(ItemTags.BANNERS, 1),
					memoryStack(32, entityData -> { entityData.putString("id", "minecraft:ravager"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/salmon"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SALMON).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:salmon"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/sheep"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHEEP).asItem(), 1),
					itemIngredient(Items.WHEAT, 1),
					memoryStack(4, entityData -> { entityData.putInt("Color", 0); entityData.putString("id", "minecraft:sheep"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 16); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_black"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BLACK).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 15); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_blue"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BLUE).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 11); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_brown"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BROWN).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 12); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_cyan"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_CYAN).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 9); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_gray"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_GRAY).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 7); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_green"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_GREEN).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 13); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_light_blue"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIGHT_BLUE).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 3); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_light_gray"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIGHT_GRAY).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 8); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_lime"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIME).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 5); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_magenta"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_MAGENTA).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 2); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_orange"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_ORANGE).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 1); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_pink"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_PINK).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 6); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_purple"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_PURPLE).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 10); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_red"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_RED).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 14); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_white"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_WHITE).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 0); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/shulker_yellow"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_YELLOW).asItem(), 1),
					itemIngredient(Items.POPPED_CHORUS_FRUIT, 1),
					memoryStack(16, entityData -> { entityData.putInt("Color", 4); entityData.putString("id", "minecraft:shulker"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/silverfish"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SILVERFISH).asItem(), 1),
					itemIngredient(Items.STONE_BRICKS, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:silverfish"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/skeleton"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(Items.SKELETON_SKULL, 1),
					itemIngredient(Items.BONE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:skeleton"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/skeleton_horse"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SKELETON_HORSE).asItem(), 1),
					itemIngredient(Items.HAY_BLOCK, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:skeleton_horse"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/slime"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SLIME).asItem(), 1),
					itemIngredient(Items.SLIME_BALL, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:slime"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/sniffer"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SNIFFER).asItem(), 1),
					itemIngredient(Items.TORCHFLOWER_SEEDS, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:sniffer"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/snow_golem"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SNOW_GOLEM).asItem(), 1),
					itemIngredient(Items.SNOWBALL, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:snow_golem"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/spider"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SPIDER).asItem(), 1),
					itemIngredient(Items.SPIDER_EYE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:spider"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/squid"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SQUID).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:squid"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/stray"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRAY).asItem(), 1),
					itemIngredient(Items.ROTTEN_FLESH, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:stray"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/strider"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRIDER).asItem(), 1),
					itemIngredient(Items.WARPED_FUNGUS, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:strider"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/tadpole"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.TADPOLE).asItem(), 1),
					itemIngredient(Items.SLIME_BALL, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:tadpole"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/tropical_fish"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.TROPICAL_FISH).asItem(), 1),
					itemIngredient(Items.WATER_BUCKET, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:tropical_fish"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/turtle"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.TURTLE).asItem(), 1),
					itemIngredient(Items.SEAGRASS, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:turtle"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/vex"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VEX).asItem(), 1),
					tagIngredient(ItemTags.BANNERS, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:vex"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/villager"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VILLAGER).asItem(), 1),
					itemIngredient(Items.EMERALD, 1),
					memoryStack(32, entityData -> { entityData.putString("id", "minecraft:villager"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/vindicator"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VINDICATOR).asItem(), 1),
					tagIngredient(ItemTags.BANNERS, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:vindicator"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/wandering_trader"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WANDERING_TRADER).asItem(), 1),
					itemIngredient(Items.EMERALD, 1),
					memoryStack(4, entityData -> { entityData.putString("id", "minecraft:wandering_trader"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/warden"), new SpiritInstillerRecipe(
					"boss_memories",
					optionalLocation(SpectrumAdvancements.MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WARDEN).asItem(), 1),
					itemIngredient(Items.SCULK_CATALYST, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:warden"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/witch"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITCH).asItem(), 1),
					itemIngredient(Items.REDSTONE, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:witch"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/wither"), new SpiritInstillerRecipe(
					"boss_memories",
					optionalLocation(SpectrumAdvancements.MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITHER).asItem(), 1),
					itemIngredient(Items.WITHER_ROSE, 1),
					memoryStack(64, entityData -> { entityData.putString("id", "minecraft:wither"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/wither_skeleton"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(Items.WITHER_SKELETON_SKULL, 1),
					itemIngredient(Items.COAL, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:wither_skeleton"); }),
					800, 4.0F, false, false
				), null);
		
		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/wolf"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WOLF).asItem(), 1),
					itemIngredient(Items.BONE, 1),
					memoryStack(8, entityData -> { entityData.putString("id", "minecraft:wolf"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/zoglin"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOGLIN).asItem(), 1),
					itemIngredient(Items.ROTTEN_FLESH, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:zoglin"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/zombie"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(Items.ZOMBIE_HEAD, 1),
					itemIngredient(Items.ROTTEN_FLESH, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:zombie"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/zombie_horse"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIE_HORSE).asItem(), 1),
					itemIngredient(Items.HAY_BLOCK, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:zombie_horse"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/zombie_villager"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIE_VILLAGER).asItem(), 1),
					itemIngredient(Items.ROTTEN_FLESH, 1),
					memoryStack(32, entityData -> { entityData.putString("id", "minecraft:zombie_villager"); }),
					800, 4.0F, false, false
				), null);

		output.accept(ResourceLocation.parse("spectrum:spirit_instiller/memories/zombified_piglin"), new SpiritInstillerRecipe(
					"memories",
					optionalLocation(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES),
					Optional.empty(),
					List.of(),
					tagIngredient(SpectrumItemTags.MEMORY_BONDING_AGENTS, 4),
					itemIngredient(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIFIED_PIGLIN).asItem(), 1),
					itemIngredient(Items.ROTTEN_FLESH, 1),
					memoryStack(16, entityData -> { entityData.putString("id", "minecraft:zombified_piglin"); }),
					800, 4.0F, false, false
				), null);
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

	private static ItemStack memoryStack(int ticksToManifest, Consumer<CompoundTag> entityDataBuilder) {
		ItemStack stack = SpectrumBlocks.MEMORY.get().asItem().getDefaultInstance();
		stack.set(SpectrumDataComponentTypes.MEMORY, new MemoryComponent(ticksToManifest, false, false, false));
		CompoundTag entityData = new CompoundTag();
		entityDataBuilder.accept(entityData);
		stack.set(DataComponents.ENTITY_DATA, CustomData.of(entityData));
		return stack;
	}

	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}
} 
