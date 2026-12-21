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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/create_midnight_aberration")));
		AdvancementHolder breakBlackMateria = builder.save(consumer, SpectrumCommon.locate("hidden/break_black_materia"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("broken_nightdew", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.empty(),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.NIGHTDEW.get()))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		AdvancementHolder breakNightdewVine = builder.save(consumer, SpectrumCommon.locate("hidden/break_nightdew_vine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("with_moonstone", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_STRUCTURE_CHECK))));
		builder.addCriterion("without_moonstone", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_STRUCTURE_WITHOUT_MOONSTONE_CHECK))));
		builder.requirements(AdvancementRequirements.anyOf(List.of("with_moonstone", "without_moonstone")));
		AdvancementHolder buildAnyComplexStructure = builder.save(consumer, SpectrumCommon.locate("hidden/build_any_complex_structure"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("found_crystal_gardens", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/crystal_gardens")));
		builder.addCriterion("has_apricotti", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.APRICOTTI.get()).build()));
		builder.addCriterion("has_sweet_pea", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.SWEET_PEA.get()).build()));
		builder.addCriterion("has_humming_bell", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.HUMMING_BELL.get()).build()));
		AdvancementHolder collectAllCrystalFlowers = builder.save(consumer, SpectrumCommon.locate("hidden/collect_all_crystal_flowers"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		builder.addCriterion("collected_jade_vine_petals", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_vine_petals")));
		builder.addCriterion("collected_jade_jelly", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_jelly")));
		AdvancementHolder collectAllJadeVineProducts = builder.save(consumer, SpectrumCommon.locate("hidden/collect_all_jade_vine_products"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pure_malachite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_MALACHITE.get()).build()));
		builder.addCriterion("has_pure_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_AZURITE.get()).build()));
		builder.addCriterion("has_pure_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_BLOODSTONE.get()).build()));
		AdvancementHolder collectAllRefinedRgbResources = builder.save(consumer, SpectrumCommon.locate("hidden/collect_all_refined_rgb_resources"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_aloe", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ALOE_LEAF.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		AdvancementHolder collectAloe = builder.save(consumer, SpectrumCommon.locate("hidden/collect_aloe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blazing_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_blazing_crystal")));
		builder.addCriterion("collected_frostbite_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_crystal")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_blazing_crystal", "collected_frostbite_crystal")));
		AdvancementHolder collectAnyCrystallizedBlock = builder.save(consumer, SpectrumCommon.locate("hidden/collect_any_crystallized_block"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_ash_flakes", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ASH_FLAKES.get()).build()));
		AdvancementHolder collectAsh = builder.save(consumer, SpectrumCommon.locate("hidden/collect_ash"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_basal_marble", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.BASAL_MARBLES).build()));
		AdvancementHolder collectBasalMarble = builder.save(consumer, SpectrumCommon.locate("hidden/collect_basal_marble"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blackslag", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.BLACKSLAGS).build()));
		AdvancementHolder collectBlackslag = builder.save(consumer, SpectrumCommon.locate("hidden/collect_blackslag"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_blazing_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.BLAZING_CRYSTAL.get()).build()));
		AdvancementHolder collectBlazingCrystal = builder.save(consumer, SpectrumCommon.locate("hidden/collect_blazing_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_clover", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.CLOVERS).build()));
		AdvancementHolder collectClover = builder.save(consumer, SpectrumCommon.locate("hidden/collect_clover"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_brewers_handbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BREWERS_HANDBOOK.get()).build()));
		AdvancementHolder collectCookbooksbrewersHandbook = builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/brewers_handbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_imbrifer_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.IMBRIFER_COOKBOOK.get()).build()));
		AdvancementHolder collectCookbooksimbriferCookbook = builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/imbrifer_cookbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_imperial_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.IMPERIAL_COOKBOOK.get()).build()));
		AdvancementHolder collectCookbooksimperialCookbook = builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/imperial_cookbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_melochites_cookbook_vol_1", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MELOCHITES_COOKBOOK_VOL_1.get()).build()));
		AdvancementHolder collectCookbooksmelochitesCookbookVol1 = builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_melochites_cookbook_vol_2", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MELOCHITES_COOKBOOK_VOL_2.get()).build()));
		AdvancementHolder collectCookbooksmelochitesCookbookVol2 = builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.POISONERS_HANDBOOK.get()).build()));
		AdvancementHolder collectCookbookspoisonersHandbook = builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/poisoners_handbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_koi", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.CRAWFISH.get()).build()));
		builder.addCriterion("interacted_with_crawfish", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/entity_interact/crawfish")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("interacted_with_crawfish", "has_koi")));
		AdvancementHolder collectCrawfish = builder.save(consumer, SpectrumCommon.locate("hidden/collect_crawfish"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_dragonbone_chunk", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRAGONBONE_CHUNK.get()).build()));
		AdvancementHolder collectDragonboneChunk = builder.save(consumer, SpectrumCommon.locate("hidden/collect_dragonbone_chunk"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_dragonjag", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.DRAGONJAGS).build()));
		AdvancementHolder collectDragonjag = builder.save(consumer, SpectrumCommon.locate("hidden/collect_dragonjag"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_star_candy", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/food/star_candy")));
		builder.addCriterion("collected_enchanted_star_candy", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ENCHANTED_STAR_CANDY.get()).build()));
		AdvancementHolder collectEnchantedStarCandy = builder.save(consumer, SpectrumCommon.locate("hidden/collect_enchanted_star_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pure_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_AZURITE.get()).build()));
		builder.addCriterion("has_pure_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_BLOODSTONE.get()).build()));
		builder.addCriterion("has_pure_malachite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_MALACHITE.get()).build()));
		AdvancementHolder collectEveryPureCmyResource = builder.save(consumer, SpectrumCommon.locate("hidden/collect_every_pure_cmy_resource"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.addCriterion("has_glass_peach", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.FISSURE_PLUM.get()).build()));
		AdvancementHolder collectFissurePlum = builder.save(consumer, SpectrumCommon.locate("hidden/collect_fissure_plum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_frostbite_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.FROSTBITE_CRYSTAL.get()).build()));
		AdvancementHolder collectFrostbiteCrystal = builder.save(consumer, SpectrumCommon.locate("hidden/collect_frostbite_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_frostbite_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_crystal")));
		builder.addCriterion("has_frostbite_essence", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.FROSTBITE_ESSENCE.get()).build()));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_frostbite_crystal", "has_frostbite_essence")));
		AdvancementHolder collectFrostbiteResource = builder.save(consumer, SpectrumCommon.locate("hidden/collect_frostbite_resource"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("gotten_gilded_book", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GILDED_BOOK.get()).build()));
		AdvancementHolder collectGildedBook = builder.save(consumer, SpectrumCommon.locate("hidden/collect_gilded_book"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.addCriterion("has_glass_peach", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GLASS_PEACH.get()).build()));
		AdvancementHolder collectGlassPeach = builder.save(consumer, SpectrumCommon.locate("hidden/collect_glass_peach"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_hibernating_jade_vine_bulb", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.HIBERNATING_JADE_VINE_BULB.get(), SpectrumItems.GERMINATED_JADE_VINE_BULB.get()).build()));
		AdvancementHolder collectHibernatingJadeVineBulb = builder.save(consumer, SpectrumCommon.locate("hidden/collect_hibernating_jade_vine_bulb"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blazing_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_blazing_crystal")));
		builder.addCriterion("has_incandescent_essence", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.INCANDESCENT_ESSENCE.get()).build()));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_blazing_crystal", "has_incandescent_essence")));
		AdvancementHolder collectIncandescentResource = builder.save(consumer, SpectrumCommon.locate("hidden/collect_incandescent_resource"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.addCriterion("has_jadeite_petals", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.JADEITE_LOTUS_FLOWER.get(), SpectrumBlocks.JADEITE_LOTUS_BULB.get(), SpectrumItems.JADEITE_PETALS.get()).build()));
		AdvancementHolder collectJadeite = builder.save(consumer, SpectrumCommon.locate("hidden/collect_jadeite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_koi", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.KOI.get(), SpectrumItems.BUCKET_OF_KOI.get()).build()));
		builder.addCriterion("interacted_with_koi", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/entity_interact/koi")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("interacted_with_koi", "has_koi")));
		AdvancementHolder collectKoi = builder.save(consumer, SpectrumCommon.locate("hidden/collect_koi"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_milky_resin", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MILKY_RESIN.get()).build()));
		AdvancementHolder collectMilkyResin = builder.save(consumer, SpectrumCommon.locate("hidden/collect_milky_resin"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nectardew_burgeon", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NECTARDEW_BURGEON.get()).build()));
		AdvancementHolder collectNectardewBurgeon = builder.save(consumer, SpectrumCommon.locate("hidden/collect_nectardew_burgeon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.addCriterion("has_paltaeria_gem", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PALTAERIA_GEM.get()).build()));
		AdvancementHolder collectPaltaeriaGem = builder.save(consumer, SpectrumCommon.locate("hidden/collect_paltaeria_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLACK_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentblack = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/black"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLUE_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentblue = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/blue"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BROWN_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentbrown = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/brown"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.CYAN_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentcyan = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/cyan"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GRAY_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentgray = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/gray"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GREEN_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentgreen = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/green"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIGHT_BLUE_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentlightBlue = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/light_blue"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIGHT_GRAY_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentlightGray = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/light_gray"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIME_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentlime = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/lime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MAGENTA_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentmagenta = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/magenta"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ORANGE_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentorange = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/orange"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PINK_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentpink = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/pink"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURPLE_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentpurple = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/purple"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RED_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentred = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/red"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.WHITE_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentwhite = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/white"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.YELLOW_PIGMENT.get()).build()));
		AdvancementHolder collectPigmentyellow = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/yellow"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_primordial_torch", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.PRIMORDIAL_TORCH.get()).build()));
		AdvancementHolder collectPrimordialTorch = builder.save(consumer, SpectrumCommon.locate("hidden/collect_primordial_torch"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_prism_scale", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PRISM_SCALE.get()).build()));
		AdvancementHolder collectPrismScale = builder.save(consumer, SpectrumCommon.locate("hidden/collect_prism_scale"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_clover", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.PYRITE).build()));
		AdvancementHolder collectPyrite = builder.save(consumer, SpectrumCommon.locate("hidden/collect_pyrite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_raw_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RAW_BLOODSTONE.get()).build()));
		AdvancementHolder collectRawBloodstone = builder.save(consumer, SpectrumCommon.locate("hidden/collect_raw_bloodstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_rock_candy", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.ROCK_CANDY).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/enter_liquid_crystal")));
		AdvancementHolder collectRockCandy = builder.save(consumer, SpectrumCommon.locate("hidden/collect_rock_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_rock_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.ROCK_CRYSTAL.get()).build()));
		AdvancementHolder collectRockCrystal = builder.save(consumer, SpectrumCommon.locate("hidden/collect_rock_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_sawblade_holly_berry", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.SAWBLADE_HOLLY_BERRY.get()).build()));
		AdvancementHolder collectSawbladeHollyBerry = builder.save(consumer, SpectrumCommon.locate("hidden/collect_sawblade_holly_berry"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shale_clay", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.SHALE_CLAYS).build()));
		AdvancementHolder collectShaleClay = builder.save(consumer, SpectrumCommon.locate("hidden/collect_shale_clay"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_amethyst_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.AMETHYST_CRYSTALS).build()));
		AdvancementHolder collectShardsamethyst = builder.save(consumer, SpectrumCommon.locate("hidden/collect_shards/amethyst"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_citrine_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.CITRINE_CRYSTALS).build()));
		AdvancementHolder collectShardscitrine = builder.save(consumer, SpectrumCommon.locate("hidden/collect_shards/citrine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_topaz_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.TOPAZ_CRYSTALS).build()));
		AdvancementHolder collectShardstopaz = builder.save(consumer, SpectrumCommon.locate("hidden/collect_shards/topaz"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_slush", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.SLUSH.get()).build()));
		AdvancementHolder collectSlush = builder.save(consumer, SpectrumCommon.locate("hidden/collect_slush"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_shooting_stars", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_shooting_stars")));
		builder.addCriterion("has_stardust", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STARDUST.get()).build()));
		AdvancementHolder collectStardust = builder.save(consumer, SpectrumCommon.locate("hidden/collect_stardust"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		builder.addCriterion("has_stratine_gem", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STRATINE_GEM.get()).build()));
		AdvancementHolder collectStratineGem = builder.save(consumer, SpectrumCommon.locate("hidden/collect_stratine_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_dragon_breath", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.DRAGON_BREATH).build()));
		AdvancementHolder collectVanilladragonBreath = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/dragon_breath"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_echo_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.ECHO_SHARD).build()));
		AdvancementHolder collectVanillaechoShard = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/echo_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_ender_eye", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.ENDER_EYE).build()));
		AdvancementHolder collectVanillaenderEye = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/ender_eye"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_ghast_tear", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GHAST_TEAR).build()));
		AdvancementHolder collectVanillaghastTear = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/ghast_tear"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_glow_lichen", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GLOW_LICHEN).build()));
		AdvancementHolder collectVanillaglowLichen = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/glow_lichen"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_glowstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GLOWSTONE_DUST).build()));
		AdvancementHolder collectVanillaglowstoneDust = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/glowstone_dust"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nautilus_shell", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NAUTILUS_SHELL).build()));
		AdvancementHolder collectVanillanautilusShell = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/nautilus_shell"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nether_star", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NETHER_STAR).build()));
		AdvancementHolder collectVanillanetherStar = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/nether_star"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_netherite_scrap", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NETHERITE_SCRAP, Items.ANCIENT_DEBRIS).build()));
		AdvancementHolder collectVanillanetheriteScrap = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/netherite_scrap"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_phantom_membrane", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.PHANTOM_MEMBRANE).build()));
		AdvancementHolder collectVanillaphantomMembrane = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_quartz", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.QUARTZ).build()));
		AdvancementHolder collectVanillaquartz = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/quartz"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_wither_skeleton_skull", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.WITHER_SKELETON_SKULL).build()));
		AdvancementHolder collectVanillawitherSkeletonSkull = builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/wither_skeleton_skull"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_weeping_gala_log", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.WEEPING_GALA_SPRIG.get(), SpectrumBlocks.WEEPING_GALA_LEAVES.get(), SpectrumBlocks.WEEPING_GALA_LOG.get(), SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.get()).build()));
		AdvancementHolder collectWeepingGala = builder.save(consumer, SpectrumCommon.locate("hidden/collect_weeping_gala"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collect_rock_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_rock_crystal")));
		builder.addCriterion("find_razor_edge", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/razor_edge")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collect_rock_crystal", "find_razor_edge")));
		AdvancementHolder discoverRockCrystal = builder.save(consumer, SpectrumCommon.locate("hidden/discover_rock_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("found_weeping_gala", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_weeping_gala")));
		builder.addCriterion("found_howling_spires", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/howling_spires")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		AdvancementHolder discoverWeepingGala = builder.save(consumer, SpectrumCommon.locate("hidden/discover_weeping_gala"), helper);
		
		generateEntityInteractAdvancement(registries, consumer, helper, "crawfish");
		
		generateEntityInteractAdvancement(registries, consumer, helper, "eraser");
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("killed_by_monstrosity", CriteriaTriggers.ENTITY_KILLED_PLAYER.createCriterion(new KilledTrigger.TriggerInstance(Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(SpectrumEntityTypes.MONSTROSITY.get()).build())), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		AdvancementHolder entityInteractkilledByMonstrosity = builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/killed_by_monstrosity"), helper);
		
		generateEntityInteractAdvancement(registries, consumer, helper, "kindling");
		
		generateEntityInteractAdvancement(registries, consumer, helper, "koi");
		
		generateEntityInteractAdvancement(registries, consumer, helper, "lizard");
		
		generateEntityInteractAdvancement(registries, consumer, helper, "marrow");
		
		generateEntityInteractAdvancement(registries, consumer, helper, "preservation_turret");
		
		generateEntityInteractAdvancement(registries, consumer, helper, "splinterspawn");
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("max_azure_dike_charge", SpectrumAdvancementCriteria.AZURE_DIKE_CHARGE.createCriterion(new AzureDikeChargeCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.atLeast(30), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/get_azure_dike_charge")));
		AdvancementHolder getSubstantialAzureDikeCharge = builder.save(consumer, SpectrumCommon.locate("hidden/get_substantial_azure_dike_charge"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("instilled_germinated_jade_vine_bulb", SpectrumAdvancementCriteria.SPIRIT_INSTILLER_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.GERMINATED_JADE_VINE_BULB.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_spirit_instiller_structure")));
		builder.addCriterion("collected_seeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_hibernating_jade_vine_bulb")));
		AdvancementHolder instilledGerminatedJadeVineBulb = builder.save(consumer, SpectrumCommon.locate("hidden/instilled_germinated_jade_vine_bulb"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("interacted_with_doombloom", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.DOOMBLOOM.get()))).build())))));
		builder.addCriterion("has_doombloom", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DOOMBLOOM_SEED.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("interacted_with_doombloom", "has_doombloom"), List.of("gotten_previous"))));
		AdvancementHolder interactWithDoombloom = builder.save(consumer, SpectrumCommon.locate("hidden/interact_with_doombloom"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("enter_dragonrot", CriteriaTriggers.ENTER_BLOCK.createCriterion(new EnterBlockTrigger.TriggerInstance(Optional.empty(), Optional.of(SpectrumBlocks.DRAGONROT.get().builtInRegistryHolder()), Optional.empty())));
		builder.addCriterion("get_dragonrot_bucket", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRAGONROT_BUCKET.get()).build()));
		builder.addCriterion("entered_dragonrot_swamp", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/dragonrot_swamp")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("enter_dragonrot", "get_dragonrot_bucket"), List.of("entered_dragonrot_swamp"))));
		AdvancementHolder interactWithDragonrot = builder.save(consumer, SpectrumCommon.locate("hidden/interact_with_dragonrot"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_color_mixing_conservatory_remnant")));
		builder.addCriterion("solved_dike_gate_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_dike_gate_conservatory_remnant")));
		builder.addCriterion("solved_wireless_redstone_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_color_mixing_conservatory_remnant", "solved_dike_gate_conservatory_remnant", "solved_wireless_redstone_conservatory_remnant")));
		AdvancementHolder solveAnyConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("hidden/solve_any_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_color_mixing_conservatory_remnant")));
		builder.addCriterion("solved_dike_gate_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_dike_gate_conservatory_remnant")));
		builder.addCriterion("solved_wireless_redstone_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant")));
		AdvancementHolder solveEveryConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("hidden/solve_every_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/eternal_slumber")));
		builder.addCriterion("fatal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/fatal_slumber")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("eternal_slumber", "fatal_slumber")));
		AdvancementHolder statusEffectsadvancedSleep = builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/advanced_sleep"), helper);
		
		generateStatusEffectAdvancement(registries, consumer, helper, "another_roll", "another_roll");
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("calming", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/calming")));
		builder.addCriterion("somnolence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/somnolence")));
		builder.addCriterion("eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/eternal_slumber")));
		builder.addCriterion("fatal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/fatal_slumber")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("calming", "somnolence", "eternal_slumber", "fatal_slumber")));
		AdvancementHolder statusEffectsanySleep = builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/any_sleep"), helper);
		
		generateStatusEffectAdvancement(registries, consumer, helper, "ascension", "ascension");
		generateStatusEffectAdvancement(registries, consumer, helper, "calming", "calming");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "deadly_poison", "another_roll");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "density", "density");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "divinity", "divinity");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "effect_prolonging", "another_roll");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "eternal_slumber", "eternal_slumber");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "fatal_slumber", "fatal_slumber");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "frenzy", "frenzy");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "immunity", "immunity");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "lava_gliding", "lava_gliding");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "life_drain", "life_drain");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "lightweight", "lightweight");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "magic_annulation", "magic_annulation");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "projectile_rebound", "projectile_rebound");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "scarred", "scarred");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "somnolence", "somnolence");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "stiffness", "stiffness");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "swiftness", "swiftness");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "toughness", "toughness");
		
		generateStatusEffectAdvancement(registries, consumer, helper, "vulnerability", "vulnerability");
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("remembered_kindling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("remember_kindling")));
		builder.addCriterion("experienced_somnolence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/somnolence")));
		AdvancementHolder unlockExplardHint = builder.save(consumer, SpectrumCommon.locate("hidden/unlock_explard_hint"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("used_tip", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		AdvancementHolder usedTip = builder.save(consumer, SpectrumCommon.locate("hidden/used_tip"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("updated_from_unknown_to_1_13_0", SpectrumAdvancementCriteria.MOD_UPDATED.createCriterion(new ModUpdatedCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.exactly(1), MinMaxBounds.Ints.exactly(2))));
		AdvancementHolder versionUpgradeto1130 = builder.save(consumer, SpectrumCommon.locate("hidden/version_upgrade/to_1_13_0"), helper);
		
	}
	
	private static void generateEntityInteractAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper, String entityType) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		var targetEntityType = registries.lookupOrThrow(Registries.ENTITY_TYPE).getOrThrow(ResourceKey.create(Registries.ENTITY_TYPE, SpectrumCommon.locate(entityType))).value();
		builder.addCriterion("entity_interact", CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY.createCriterion(new PlayerInteractTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(targetEntityType).build())), Optional.empty(), Optional.empty())));
		builder.addCriterion("entity_hurt_player", CriteriaTriggers.ENTITY_HURT_PLAYER.createCriterion(new EntityHurtPlayerTrigger.TriggerInstance(Optional.empty(), Optional.of(DamagePredicate.Builder.damageInstance().sourceEntity(EntityPredicate.Builder.entity().of(targetEntityType).build()).build()))));
		builder.addCriterion("player_hurt_entity", CriteriaTriggers.PLAYER_HURT_ENTITY.createCriterion(new PlayerHurtEntityTrigger.TriggerInstance(Optional.empty(), Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(targetEntityType).build())))));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/" + entityType), helper);
	}

	private static void generateStatusEffectAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper, String effect, String criterion) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion(criterion, CriteriaTriggers.EFFECTS_CHANGED.createCriterion(new EffectsChangedTrigger.TriggerInstance(Optional.empty(), MobEffectsPredicate.Builder.effects().and(registries.lookupOrThrow(Registries.MOB_EFFECT).getOrThrow(ResourceKey.create(Registries.MOB_EFFECT, SpectrumCommon.locate(effect)))).build(), Optional.empty())));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/" + effect), helper);
	}

}
