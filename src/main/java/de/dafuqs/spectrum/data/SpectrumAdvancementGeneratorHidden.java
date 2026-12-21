package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.BlockBrokenCriterion;
import de.dafuqs.spectrum.progression.advancement.CompletedMultiblockCriterion;
import de.dafuqs.spectrum.progression.advancement.FusionShrineCraftingCriterion;
import de.dafuqs.spectrum.progression.advancement.AzureDikeChargeCriterion;
import de.dafuqs.spectrum.progression.advancement.ModUpdatedCriterion;
import de.dafuqs.spectrum.progression.advancement.*;

import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorHidden {

	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("broken_black_materia", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.empty(),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.BLACK_MATERIA.get()))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.CREATE_MIDNIGHT_ABERRATION));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_BREAK_BLACK_MATERIA, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("broken_nightdew", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.empty(),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.NIGHTDEW.get()))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_BREAK_NIGHTDEW_VINE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("with_moonstone", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_STRUCTURE_CHECK))));
		builder.addCriterion("without_moonstone", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_STRUCTURE_WITHOUT_MOONSTONE_CHECK))));
		builder.requirements(AdvancementRequirements.anyOf(List.of("with_moonstone", "without_moonstone")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_BUILD_ANY_COMPLEX_STRUCTURE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("found_crystal_gardens", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_CRYSTAL_GARDENS));
		builder.addCriterion("has_apricotti", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.APRICOTTI.get()).build()));
		builder.addCriterion("has_sweet_pea", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.SWEET_PEA.get()).build()));
		builder.addCriterion("has_humming_bell", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.HUMMING_BELL.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ALL_CRYSTAL_FLOWERS, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.HIDDEN_COLLECT_ALL_JADE_VINE_PRODUCTS,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR,
			SpectrumAdvancements.COLLECT_JADE_VINE_PETALS,
			SpectrumAdvancements.MIDGAME_COLLECT_JADE_JELLY
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pure_malachite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_MALACHITE.get()).build()));
		builder.addCriterion("has_pure_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_AZURITE.get()).build()));
		builder.addCriterion("has_pure_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_BLOODSTONE.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ALL_REFINED_RGB_RESOURCES, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_aloe", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ALOE_LEAF.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ALOE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blazing_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_BLAZING_CRYSTAL));
		builder.addCriterion("collected_frostbite_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_CRYSTAL));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_blazing_crystal", "collected_frostbite_crystal")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ANY_CRYSTALLIZED_BLOCK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_ash_flakes", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ASH_FLAKES.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ASH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_basal_marble", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.BASAL_MARBLES).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_BASAL_MARBLE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blackslag", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.BLACKSLAGS).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_BLACKSLAG, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_blazing_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.BLAZING_CRYSTAL.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_BLAZING_CRYSTAL, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_clover", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.CLOVERS).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_CLOVER, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_brewers_handbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BREWERS_HANDBOOK.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_imbrifer_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.IMBRIFER_COOKBOOK.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_imperial_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.IMPERIAL_COOKBOOK.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_melochites_cookbook_vol_1", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MELOCHITES_COOKBOOK_VOL_1.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_melochites_cookbook_vol_2", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MELOCHITES_COOKBOOK_VOL_2.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.POISONERS_HANDBOOK.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_koi", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.CRAWFISH.get()).build()));
		builder.addCriterion("interacted_with_crawfish", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_CRAWFISH));
		builder.requirements(AdvancementRequirements.anyOf(List.of("interacted_with_crawfish", "has_koi")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_CRAWFISH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_dragonbone_chunk", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRAGONBONE_CHUNK.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_DRAGONBONE_CHUNK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_dragonjag", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.DRAGONJAGS).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_DRAGONJAG, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_star_candy", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_FOOD_STAR_CANDY));
		builder.addCriterion("collected_enchanted_star_candy", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ENCHANTED_STAR_CANDY.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ENCHANTED_STAR_CANDY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pure_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_AZURITE.get()).build()));
		builder.addCriterion("has_pure_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_BLOODSTONE.get()).build()));
		builder.addCriterion("has_pure_malachite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_MALACHITE.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_EVERY_PURE_CMY_RESOURCE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.addCriterion("has_glass_peach", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.FISSURE_PLUM.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_FISSURE_PLUM, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_frostbite_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.FROSTBITE_CRYSTAL.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_CRYSTAL, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_frostbite_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_CRYSTAL));
		builder.addCriterion("has_frostbite_essence", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.FROSTBITE_ESSENCE.get()).build()));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_frostbite_crystal", "has_frostbite_essence")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_RESOURCE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("gotten_gilded_book", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GILDED_BOOK.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_GILDED_BOOK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.addCriterion("has_glass_peach", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GLASS_PEACH.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_GLASS_PEACH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_hibernating_jade_vine_bulb", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.HIBERNATING_JADE_VINE_BULB.get(), SpectrumItems.GERMINATED_JADE_VINE_BULB.get()).build()));
		builder.save(consumer, SpectrumAdvancements.COLLECT_HIBERNATING_JADE_VINE_BULB, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blazing_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_BLAZING_CRYSTAL));
		builder.addCriterion("has_incandescent_essence", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.INCANDESCENT_ESSENCE.get()).build()));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_blazing_crystal", "has_incandescent_essence")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.addCriterion("has_jadeite_petals", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.JADEITE_LOTUS_FLOWER.get(), SpectrumBlocks.JADEITE_LOTUS_BULB.get(), SpectrumItems.JADEITE_PETALS.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_JADEITE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_koi", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.KOI.get(), SpectrumItems.BUCKET_OF_KOI.get()).build()));
		builder.addCriterion("interacted_with_koi", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_KOI));
		builder.requirements(AdvancementRequirements.anyOf(List.of("interacted_with_koi", "has_koi")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_KOI, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_milky_resin", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MILKY_RESIN.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_MILKY_RESIN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nectardew_burgeon", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NECTARDEW_BURGEON.get()).build()));
		builder.save(consumer, SpectrumAdvancements.COLLECT_NECTARDEW, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.addCriterion("has_paltaeria_gem", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PALTAERIA_GEM.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.CREATE_ONYX));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLACK_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLACK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLUE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLUE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.CREATE_ONYX));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BROWN_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.CYAN_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_CYAN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MOONSTONE));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GRAY_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GREEN_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GREEN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIGHT_BLUE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MOONSTONE));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIGHT_GRAY_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIME_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIME, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MAGENTA_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_MAGENTA, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ORANGE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PINK_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PINK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURPLE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PURPLE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RED_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_RED, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MOONSTONE));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.WHITE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.YELLOW_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_YELLOW, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_primordial_torch", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.PRIMORDIAL_TORCH.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PRIMORDIAL_TORCH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_prism_scale", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PRISM_SCALE.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PRISM_SCALE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_clover", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.PYRITE).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_PYRITE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_raw_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RAW_BLOODSTONE.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_RAW_BLOODSTONE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_rock_candy", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.ROCK_CANDY).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_LIQUID_CRYSTAL));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ROCK_CANDY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_rock_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.ROCK_CRYSTAL.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_ROCK_CRYSTAL, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_sawblade_holly_berry", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.SAWBLADE_HOLLY_BERRY.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_SAWBLADE_HOLLY_BERRY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shale_clay", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.SHALE_CLAYS).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_SHALE_CLAY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_amethyst_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.AMETHYST_CRYSTALS).build()));
		builder.save(consumer, SpectrumAdvancements.COLLECT_AMETHYST, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_citrine_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.CITRINE_CRYSTALS).build()));
		builder.save(consumer, SpectrumAdvancements.COLLECT_CITRINE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_topaz_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.TOPAZ_CRYSTALS).build()));
		builder.save(consumer, SpectrumAdvancements.COLLECT_TOPAZ, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_slush", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.SLUSH.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_SLUSH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_shooting_stars", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_SHOOTING_STARS));
		builder.addCriterion("has_stardust", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STARDUST.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_STARDUST, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		builder.addCriterion("has_stratine_gem", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STRATINE_GEM.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_dragon_breath", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.DRAGON_BREATH).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_DRAGON_BREATH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_echo_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.ECHO_SHARD).build()));
		builder.save(consumer, SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_ender_eye", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.ENDER_EYE).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_ENDER_EYE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_ghast_tear", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GHAST_TEAR).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_GHAST_TEAR, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_glow_lichen", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GLOW_LICHEN).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_GLOW_LICHEN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_glowstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GLOWSTONE_DUST).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_GLOWSTONE_DUST, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nautilus_shell", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NAUTILUS_SHELL).build()));
		builder.save(consumer, SpectrumAdvancements.COLLECT_VANILLA_NAUTILUS_SHELL, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nether_star", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NETHER_STAR).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_NETHER_STAR, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_netherite_scrap", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NETHERITE_SCRAP, Items.ANCIENT_DEBRIS).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_NETHERITE_SCRAP, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_phantom_membrane", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.PHANTOM_MEMBRANE).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_quartz", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.QUARTZ).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_QUARTZ, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_wither_skeleton_skull", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.WITHER_SKELETON_SKULL).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_WITHER_SKELETON_SKULL, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_weeping_gala_log", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.WEEPING_GALA_SPRIG.get(), SpectrumBlocks.WEEPING_GALA_LEAVES.get(), SpectrumBlocks.WEEPING_GALA_LOG.get(), SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.get()).build()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collect_rock_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_ROCK_CRYSTAL));
		builder.addCriterion("find_razor_edge", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_RAZOR_EDGE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collect_rock_crystal", "find_razor_edge")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_DISCOVER_ROCK_CRYSTAL, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("found_weeping_gala", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_WEEPING_GALA));
		builder.addCriterion("found_howling_spires", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.VISIT_HOWLING_SPIRES));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_DISCOVER_WEEPING_GALA, helper);

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_CRAWFISH, "crawfish");

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_ERASER, "eraser");

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("killed_by_monstrosity", CriteriaTriggers.ENTITY_KILLED_PLAYER.createCriterion(new KilledTrigger.TriggerInstance(Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(SpectrumEntityTypes.MONSTROSITY.get()).build())), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_KILLED_BY_MONSTROSITY, helper);

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_KINDLING, "kindling");

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_KOI, "koi");

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_LIZARD, "lizard");

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_MARROW, "marrow");

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_PRESERVATION_TURRET, "preservation_turret");

		generateEntityInteractAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_ENTITY_INTERACT_SPLINTERSPAWN, "splinterspawn");

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("max_azure_dike_charge", SpectrumAdvancementCriteria.AZURE_DIKE_CHARGE.createCriterion(new AzureDikeChargeCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.atLeast(30), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.GET_AZURE_DIKE_CHARGE));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_GET_SUBSTANTIAL_AZURE_DIKE_CHARGE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("instilled_germinated_jade_vine_bulb", SpectrumAdvancementCriteria.SPIRIT_INSTILLER_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.GERMINATED_JADE_VINE_BULB.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE));
		builder.addCriterion("collected_seeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_HIBERNATING_JADE_VINE_BULB));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_INSTILLED_GERMINATED_JADE_VINE_BULB, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("interacted_with_doombloom", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.DOOMBLOOM.get()))).build())))));
		builder.addCriterion("has_doombloom", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DOOMBLOOM_SEED.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.requirements(new AdvancementRequirements(List.of(List.of("interacted_with_doombloom", "has_doombloom"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("enter_dragonrot", CriteriaTriggers.ENTER_BLOCK.createCriterion(new EnterBlockTrigger.TriggerInstance(Optional.empty(), Optional.of(SpectrumBlocks.DRAGONROT.get().builtInRegistryHolder()), Optional.empty())));
		builder.addCriterion("get_dragonrot_bucket", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRAGONROT_BUCKET.get()).build()));
		builder.addCriterion("entered_dragonrot_swamp", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_DRAGONROT_SWAMP));
		builder.requirements(new AdvancementRequirements(List.of(List.of("enter_dragonrot", "get_dragonrot_bucket"), List.of("entered_dragonrot_swamp"))));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_INTERACT_WITH_DRAGONROT, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_COLOR_MIXING_CONSERVATORY_REMNANT));
		builder.addCriterion("solved_dike_gate_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_DIKE_GATE_CONSERVATORY_REMNANT));
		builder.addCriterion("solved_wireless_redstone_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_color_mixing_conservatory_remnant", "solved_dike_gate_conservatory_remnant", "solved_wireless_redstone_conservatory_remnant")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_SOLVE_ANY_CONSERVATORY_REMNANT, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.HIDDEN_SOLVE_EVERY_CONSERVATORY_REMNANT,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_SOLVE_COLOR_MIXING_CONSERVATORY_REMNANT,
			SpectrumAdvancements.ROOT_SOLVE_DIKE_GATE_CONSERVATORY_REMNANT,
			SpectrumAdvancements.ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ETERNAL_SLUMBER));
		builder.addCriterion("fatal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_FATAL_SLUMBER));
		builder.requirements(AdvancementRequirements.anyOf(List.of("eternal_slumber", "fatal_slumber")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ADVANCED_SLEEP, helper);

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ANOTHER_ROLL, "another_roll", "another_roll");

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("calming", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_CALMING));
		builder.addCriterion("somnolence", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_SOMNOLENCE));
		builder.addCriterion("eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ETERNAL_SLUMBER));
		builder.addCriterion("fatal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_FATAL_SLUMBER));
		builder.requirements(AdvancementRequirements.anyOf(List.of("calming", "somnolence", "eternal_slumber", "fatal_slumber")));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ANY_SLEEP, helper);

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ASCENSION, "ascension", "ascension");
		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_CALMING, "calming", "calming");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_DEADLY_POISON, "deadly_poison", "another_roll");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_DENSITY, "density", "density");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_DIVINITY, "divinity", "divinity");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_EFFECT_PROLONGING, "effect_prolonging", "another_roll");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ETERNAL_SLUMBER, "eternal_slumber", "eternal_slumber");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_FATAL_SLUMBER, "fatal_slumber", "fatal_slumber");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_FRENZY, "frenzy", "frenzy");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_IMMUNITY, "immunity", "immunity");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_LAVA_GLIDING, "lava_gliding", "lava_gliding");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_LIFE_DRAIN, "life_drain", "life_drain");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_LIGHTWEIGHT, "lightweight", "lightweight");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_MAGIC_ANNULATION, "magic_annulation", "magic_annulation");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_PROJECTILE_REBOUND, "projectile_rebound", "projectile_rebound");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_SCARRED, "scarred", "scarred");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_SOMNOLENCE, "somnolence", "somnolence");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_STIFFNESS, "stiffness", "stiffness");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_SWIFTNESS, "swiftness", "swiftness");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_TOUGHNESS, "toughness", "toughness");

		generateStatusEffectAdvancement(registries, consumer, helper, SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_VULNERABILITY, "vulnerability", "vulnerability");

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.HIDDEN_UNLOCK_EXPLARD_HINT,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_REMEMBER_KINDLING,
			SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_SOMNOLENCE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("used_tip", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_USED_TIP, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("updated_from_unknown_to_1_13_0", SpectrumAdvancementCriteria.MOD_UPDATED.createCriterion(new ModUpdatedCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.exactly(1), MinMaxBounds.Ints.exactly(2))));
		builder.save(consumer, SpectrumAdvancements.HIDDEN_VERSION_UPGRADE_TO_1_13_0, helper);

	}

	private static void generateEntityInteractAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper, ResourceLocation advancementId, String entityType) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		var targetEntityType = registries.lookupOrThrow(Registries.ENTITY_TYPE).getOrThrow(ResourceKey.create(Registries.ENTITY_TYPE, SpectrumCommon.locate(entityType))).value();
		builder.addCriterion("entity_interact", CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY.createCriterion(new PlayerInteractTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(targetEntityType).build())), Optional.empty(), Optional.empty())));
		builder.addCriterion("entity_hurt_player", CriteriaTriggers.ENTITY_HURT_PLAYER.createCriterion(new EntityHurtPlayerTrigger.TriggerInstance(Optional.empty(), Optional.of(DamagePredicate.Builder.damageInstance().sourceEntity(EntityPredicate.Builder.entity().of(targetEntityType).build()).build()))));
		builder.addCriterion("player_hurt_entity", CriteriaTriggers.PLAYER_HURT_ENTITY.createCriterion(new PlayerHurtEntityTrigger.TriggerInstance(Optional.empty(), Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(targetEntityType).build())))));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, advancementId, helper);
	}

	private static void generateStatusEffectAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper, ResourceLocation advancementId, String effect, String criterion) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion(criterion, CriteriaTriggers.EFFECTS_CHANGED.createCriterion(new EffectsChangedTrigger.TriggerInstance(Optional.empty(), MobEffectsPredicate.Builder.effects().and(registries.lookupOrThrow(Registries.MOB_EFFECT).getOrThrow(ResourceKey.create(Registries.MOB_EFFECT, SpectrumCommon.locate(effect)))).build(), Optional.empty())));
		builder.save(consumer, advancementId, helper);
	}

}
