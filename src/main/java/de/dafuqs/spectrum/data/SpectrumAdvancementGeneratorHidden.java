package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.CompletedMultiblockCriterion;

import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorHidden {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("broken_black_materia", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_broken\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"spectrum:black_materia\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/create_midnight_aberration")));
		builder.save(consumer, SpectrumCommon.locate("hidden/break_black_materia"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("broken_nightdew", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_broken\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"spectrum:nightdew\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("hidden/break_nightdew_vine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("with_moonstone", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_STRUCTURE_CHECK))));
		builder.addCriterion("without_moonstone", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_STRUCTURE_WITHOUT_MOONSTONE_CHECK))));
		builder.requirements(AdvancementRequirements.anyOf(List.of("with_moonstone", "without_moonstone")));
		builder.save(consumer, SpectrumCommon.locate("hidden/build_any_complex_structure"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("found_crystal_gardens", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/crystal_gardens")));
		builder.addCriterion("has_apricotti", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.APRICOTTI.get()).build()));
		builder.addCriterion("has_sweet_pea", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.SWEET_PEA.get()).build()));
		builder.addCriterion("has_humming_bell", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.HUMMING_BELL.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_all_crystal_flowers"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		builder.addCriterion("collected_jade_vine_petals", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_vine_petals")));
		builder.addCriterion("collected_jade_jelly", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_jelly")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_all_jade_vine_products"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pure_malachite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_MALACHITE.get()).build()));
		builder.addCriterion("has_pure_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_AZURITE.get()).build()));
		builder.addCriterion("has_pure_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_BLOODSTONE.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_all_refined_rgb_resources"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_aloe", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ALOE_LEAF.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_aloe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blazing_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_blazing_crystal")));
		builder.addCriterion("collected_frostbite_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_crystal")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_blazing_crystal", "collected_frostbite_crystal")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_any_crystallized_block"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_ash_flakes", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ASH_FLAKES.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_ash"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_basal_marble", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.BASAL_MARBLES).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_basal_marble"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blackslag", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.BLACKSLAGS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_blackslag"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_blazing_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.BLAZING_CRYSTAL.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_blazing_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_clover", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.CLOVERS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_clover"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_brewers_handbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BREWERS_HANDBOOK.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/brewers_handbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_imbrifer_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.IMBRIFER_COOKBOOK.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/imbrifer_cookbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_imperial_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.IMPERIAL_COOKBOOK.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/imperial_cookbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_melochites_cookbook_vol_1", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MELOCHITES_COOKBOOK_VOL_1.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_melochites_cookbook_vol_2", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MELOCHITES_COOKBOOK_VOL_2.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.POISONERS_HANDBOOK.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_cookbooks/poisoners_handbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_koi", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.CRAWFISH.get()).build()));
		builder.addCriterion("interacted_with_crawfish", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/entity_interact/crawfish")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("interacted_with_crawfish", "has_koi")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_crawfish"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_dragonbone_chunk", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRAGONBONE_CHUNK.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_dragonbone_chunk"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_dragonjag", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.DRAGONJAGS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_dragonjag"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_star_candy", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/food/star_candy")));
		builder.addCriterion("collected_enchanted_star_candy", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ENCHANTED_STAR_CANDY.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_enchanted_star_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pure_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_AZURITE.get()).build()));
		builder.addCriterion("has_pure_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_BLOODSTONE.get()).build()));
		builder.addCriterion("has_pure_malachite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURE_MALACHITE.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_every_pure_cmy_resource"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.addCriterion("has_glass_peach", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.FISSURE_PLUM.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_fissure_plum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_frostbite_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.FROSTBITE_CRYSTAL.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_frostbite_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_frostbite_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_crystal")));
		builder.addCriterion("has_frostbite_essence", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.FROSTBITE_ESSENCE.get()).build()));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_frostbite_crystal", "has_frostbite_essence")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_frostbite_resource"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("gotten_gilded_book", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GILDED_BOOK.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_gilded_book"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.addCriterion("has_glass_peach", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GLASS_PEACH.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_glass_peach"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_hibernating_jade_vine_bulb", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.HIBERNATING_JADE_VINE_BULB.get(), SpectrumItems.GERMINATED_JADE_VINE_BULB.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_hibernating_jade_vine_bulb"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_blazing_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_blazing_crystal")));
		builder.addCriterion("has_incandescent_essence", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.INCANDESCENT_ESSENCE.get()).build()));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collected_blazing_crystal", "has_incandescent_essence")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_incandescent_resource"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_lategame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.addCriterion("has_jadeite_petals", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.JADEITE_LOTUS_FLOWER.get(), SpectrumBlocks.JADEITE_LOTUS_BULB.get(), SpectrumItems.JADEITE_PETALS.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_jadeite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_koi", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.KOI.get(), SpectrumItems.BUCKET_OF_KOI.get()).build()));
		builder.addCriterion("interacted_with_koi", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/entity_interact/koi")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("interacted_with_koi", "has_koi")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_koi"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_milky_resin", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MILKY_RESIN.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_milky_resin"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nectardew_burgeon", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NECTARDEW_BURGEON.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_nectardew_burgeon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.addCriterion("has_paltaeria_gem", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PALTAERIA_GEM.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_paltaeria_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLACK_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/black"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLUE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/blue"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BROWN_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/brown"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.CYAN_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/cyan"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GRAY_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/gray"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GREEN_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/green"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIGHT_BLUE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/light_blue"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIGHT_GRAY_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/light_gray"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIME_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/lime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MAGENTA_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/magenta"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.ORANGE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/orange"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PINK_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/pink"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PURPLE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/purple"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RED_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/red"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.WHITE_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/white"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("has_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.YELLOW_PIGMENT.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pigment/yellow"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_primordial_torch", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.PRIMORDIAL_TORCH.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_primordial_torch"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_prism_scale", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PRISM_SCALE.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_prism_scale"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_clover", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.PYRITE).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_pyrite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_raw_bloodstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RAW_BLOODSTONE.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_raw_bloodstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_rock_candy", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.ROCK_CANDY).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/enter_liquid_crystal")));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_rock_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_rock_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.ROCK_CRYSTAL.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_rock_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_sawblade_holly_berry", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.SAWBLADE_HOLLY_BERRY.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_sawblade_holly_berry"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shale_clay", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.SHALE_CLAYS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_shale_clay"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_amethyst_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.AMETHYST_CRYSTALS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_shards/amethyst"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_citrine_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.CITRINE_CRYSTALS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_shards/citrine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_topaz_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.TOPAZ_CRYSTALS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_shards/topaz"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_slush", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.SLUSH.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_slush"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_shooting_stars", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_shooting_stars")));
		builder.addCriterion("has_stardust", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STARDUST.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_stardust"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		builder.addCriterion("has_stratine_gem", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STRATINE_GEM.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_stratine_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_dragon_breath", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.DRAGON_BREATH).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/dragon_breath"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_echo_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.ECHO_SHARD).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/echo_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_ender_eye", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.ENDER_EYE).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/ender_eye"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_ghast_tear", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GHAST_TEAR).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/ghast_tear"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_glow_lichen", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GLOW_LICHEN).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/glow_lichen"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_glowstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.GLOWSTONE_DUST).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/glowstone_dust"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nautilus_shell", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NAUTILUS_SHELL).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/nautilus_shell"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_nether_star", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NETHER_STAR).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/nether_star"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_netherite_scrap", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.NETHERITE_SCRAP, Items.ANCIENT_DEBRIS).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/netherite_scrap"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_phantom_membrane", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.PHANTOM_MEMBRANE).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_quartz", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.QUARTZ).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/quartz"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_wither_skeleton_skull", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.WITHER_SKELETON_SKULL).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_vanilla/wither_skeleton_skull"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_weeping_gala_log", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.WEEPING_GALA_SPRIG.get(), SpectrumBlocks.WEEPING_GALA_LEAVES.get(), SpectrumBlocks.WEEPING_GALA_LOG.get(), SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.get()).build()));
		builder.save(consumer, SpectrumCommon.locate("hidden/collect_weeping_gala"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collect_rock_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_rock_crystal")));
		builder.addCriterion("find_razor_edge", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/razor_edge")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("collect_rock_crystal", "find_razor_edge")));
		builder.save(consumer, SpectrumCommon.locate("hidden/discover_rock_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("found_weeping_gala", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_weeping_gala")));
		builder.addCriterion("found_howling_spires", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/howling_spires")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("hidden/discover_weeping_gala"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:crawfish\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:crawfish\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:crawfish\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/crawfish"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:eraser\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:eraser\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:eraser\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/eraser"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("killed_by_monstrosity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_killed_player\",\"conditions\":{\"player\":[],\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:monstrosity\"}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/killed_by_monstrosity"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:kindling\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:kindling\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:kindling\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/kindling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:koi\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:koi\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:koi\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/koi"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:lizard\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:lizard\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:lizard\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/lizard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:marrow\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:marrow\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:marrow\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/marrow"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:preservation_turret\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:preservation_turret\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:preservation_turret\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/preservation_turret"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entity_interact", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_interacted_with_entity\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:splinterspawn\"}}]}}"));
		builder.addCriterion("entity_hurt_player", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"damage\":{\"source_entity\":{\"type\":\"spectrum:splinterspawn\"}}}}"));
		builder.addCriterion("player_hurt_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_hurt_entity\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:splinterspawn\"}}]}}"));
		builder.requirements(AdvancementRequirements.anyOf(List.of("entity_interact", "entity_hurt_player", "player_hurt_entity")));
		builder.save(consumer, SpectrumCommon.locate("hidden/entity_interact/splinterspawn"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("max_azure_dike_charge", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:azure_dike_charge_change\",\"new_charges\":{\"min\":30}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/get_azure_dike_charge")));
		builder.save(consumer, SpectrumCommon.locate("hidden/get_substantial_azure_dike_charge"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("instilled_germinated_jade_vine_bulb", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_spirit_instiller\",\"conditions\":{\"items\":[{\"items\":\"spectrum:germinated_jade_vine_bulb\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_spirit_instiller_structure")));
		builder.addCriterion("collected_seeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_hibernating_jade_vine_bulb")));
		builder.save(consumer, SpectrumCommon.locate("hidden/instilled_germinated_jade_vine_bulb"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("interacted_with_doombloom", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_used_on_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"spectrum:doombloom\"}}}]}}"));
		builder.addCriterion("has_doombloom", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DOOMBLOOM_SEED.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("interacted_with_doombloom", "has_doombloom"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("hidden/interact_with_doombloom"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("enter_dragonrot", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:enter_block\",\"conditions\":{\"block\":\"spectrum:dragonrot\"}}"));
		builder.addCriterion("get_dragonrot_bucket", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRAGONROT_BUCKET.get()).build()));
		builder.addCriterion("entered_dragonrot_swamp", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/dragonrot_swamp")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("enter_dragonrot", "get_dragonrot_bucket"), List.of("entered_dragonrot_swamp"))));
		builder.save(consumer, SpectrumCommon.locate("hidden/interact_with_dragonrot"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_color_mixing_conservatory_remnant")));
		builder.addCriterion("solved_dike_gate_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_dike_gate_conservatory_remnant")));
		builder.addCriterion("solved_wireless_redstone_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_color_mixing_conservatory_remnant", "solved_dike_gate_conservatory_remnant", "solved_wireless_redstone_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("hidden/solve_any_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_color_mixing_conservatory_remnant")));
		builder.addCriterion("solved_dike_gate_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_dike_gate_conservatory_remnant")));
		builder.addCriterion("solved_wireless_redstone_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("hidden/solve_every_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/eternal_slumber")));
		builder.addCriterion("fatal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/fatal_slumber")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("eternal_slumber", "fatal_slumber")));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/advanced_sleep"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("another_roll", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:another_roll\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/another_roll"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("calming", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/calming")));
		builder.addCriterion("somnolence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/somnolence")));
		builder.addCriterion("eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/eternal_slumber")));
		builder.addCriterion("fatal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/fatal_slumber")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("calming", "somnolence", "eternal_slumber", "fatal_slumber")));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/any_sleep"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("ascension", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:ascension\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/ascension"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("calming", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:calming\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/calming"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("another_roll", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:deadly_poison\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/deadly_poison"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("density", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:density\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/density"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("divinity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:divinity\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/divinity"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("another_roll", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:effect_prolonging\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/effect_prolonging"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("eternal_slumber", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:eternal_slumber\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/eternal_slumber"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("fatal_slumber", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:fatal_slumber\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/fatal_slumber"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("frenzy", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:frenzy\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/frenzy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("immunity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:immunity\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/immunity"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("lava_gliding", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:lava_gliding\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/lava_gliding"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("life_drain", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:life_drain\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/life_drain"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("lightweight", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:lightweight\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/lightweight"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("magic_annulation", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:magic_annulation\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/magic_annulation"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("projectile_rebound", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:projectile_rebound\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/projectile_rebound"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("scarred", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:scarred\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/scarred"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("somnolence", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:somnolence\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/somnolence"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("stiffness", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:stiffness\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/stiffness"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("swiftness", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:swiftness\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/swiftness"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("toughness", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:toughness\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/toughness"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("vulnerability", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:effects_changed\",\"conditions\":{\"effects\":{\"spectrum:vulnerability\":{}}}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/status_effects/vulnerability"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("remembered_kindling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("remember_kindling")));
		builder.addCriterion("experienced_somnolence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/somnolence")));
		builder.save(consumer, SpectrumCommon.locate("hidden/unlock_explard_hint"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("used_tip", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.save(consumer, SpectrumCommon.locate("hidden/used_tip"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("updated_from_unknown_to_1_13_0", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:mod_updated\",\"conditions\":{\"previous_version\":1,\"current_version\":2}}"));
		builder.save(consumer, SpectrumCommon.locate("hidden/version_upgrade/to_1_13_0"), helper);
		
	}
	
}
