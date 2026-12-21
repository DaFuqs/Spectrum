package de.dafuqs.spectrum.data;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Rarity;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.CompletedMultiblockCriterion;
import de.dafuqs.spectrum.progression.advancement.FusionShrineCraftingCriterion;

import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.data.advancements.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorLategame {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/craft_resonant_pickaxe"));
		builder.display(
			new ItemStack(Items.BUDDING_AMETHYST),
			Component.translatable("advancements.spectrum.break_budding_block_with_resonance_tool.title"),
			Component.translatable("advancements.spectrum.break_budding_block_with_resonance_tool.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("broken_budding_block_with_resonance", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_broken\",\"conditions\":{\"player\":{\"type_specific\":{\"type\":\"minecraft:player\",\"advancements\":{\"spectrum:unlocks/enchantments/resonance_usage\":true}},\"equipment\":{\"mainhand\":{\"predicates\":{\"minecraft:enchantments\":[{\"enchantments\":\"spectrum:resonance\",\"levels\":{\"min\":1}}]}}}},\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"#spectrum:budding_blocks\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/craft_resonant_pickaxe")));
		builder.save(consumer, SpectrumCommon.locate("lategame/break_budding_block_with_resonance_tool"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/craft_resonant_pickaxe"));
		builder.display(
			new ItemStack(Items.INFESTED_CRACKED_STONE_BRICKS),
			Component.translatable("advancements.spectrum.break_infested_block_with_resonance_tool.title"),
			Component.translatable("advancements.spectrum.break_infested_block_with_resonance_tool.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("broken_infested_block_with_resonance", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_broken\",\"conditions\":{\"player\":{\"type_specific\":{\"type\":\"minecraft:player\",\"advancements\":{\"spectrum:unlocks/enchantments/resonance_usage\":true}},\"equipment\":{\"mainhand\":{\"predicates\":{\"minecraft:enchantments\":[{\"enchantments\":\"spectrum:resonance\",\"levels\":{\"min\":1}}]}}}},\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"#spectrum:infested_blocks\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/craft_resonant_pickaxe")));
		builder.save(consumer, SpectrumCommon.locate("lategame/break_infested_block_with_resonance_tool"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/craft_resonant_pickaxe"));
		builder.display(
			new ItemStack(Items.SPAWNER),
			Component.translatable("advancements.spectrum.break_spawner_with_resonance_tool.title"),
			Component.translatable("advancements.spectrum.break_spawner_with_resonance_tool.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("broken_spawner_with_resonance", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_broken\",\"conditions\":{\"player\":{\"type_specific\":{\"type\":\"minecraft:player\",\"advancements\":{\"spectrum:unlocks/enchantments/resonance_usage\":true}},\"equipment\":{\"mainhand\":{\"predicates\":{\"minecraft:enchantments\":[{\"enchantments\":\"spectrum:resonance\",\"levels\":{\"min\":1}}]}}}},\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"minecraft:spawner\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/craft_resonant_pickaxe")));
		builder.save(consumer, SpectrumCommon.locate("lategame/break_spawner_with_resonance_tool"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/craft_moonstone_pedestal"));
		builder.display(
			new ItemStack(SpectrumBlocks.CHISELED_POLISHED_BASALT.get()),
			Component.translatable("advancements.spectrum.build_complex_pedestal_structure.title"),
			Component.translatable("advancements.spectrum.build_complex_pedestal_structure.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("built_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/craft_moonstone_pedestal")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumCommon.locate("lategame/build_complex_pedestal_structure"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/craft_moonstone_pedestal"));
		builder.display(
			new ItemStack(SpectrumBlocks.MOONSTONE_ENGRAVED_CALCITE.get()),
			Component.translatable("advancements.spectrum.build_complex_pedestal_structure_without_moonstone.title"),
			Component.translatable("advancements.spectrum.build_complex_pedestal_structure_without_moonstone.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("built_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_WITHOUT_ENGRAVINGS))));
		builder.addCriterion("built_complete_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX_STRUCTURE_CHECK))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/craft_moonstone_pedestal")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.requirements(new AdvancementRequirements(List.of(List.of("built_structure", "built_complete_structure"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("lategame/build_complex_pedestal_structure_without_moonstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_paltaeria"));
		builder.display(
			new ItemStack(SpectrumBlocks.PALTAERIA_FLOATBLOCK.get()),
			Component.translatable("advancements.spectrum.carry_too_many_low_gravity_blocks.title"),
			Component.translatable("advancements.spectrum.carry_too_many_low_gravity_blocks.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("gravity", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(200));
		builder.save(consumer, SpectrumCommon.locate("lategame/carry_too_many_low_gravity_blocks"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/find_undergrowth_manor"));
		builder.display(
			new ItemStack(SpectrumItems.AETHER_GRACED_NECTAR_GLOVES.get()),
			Component.translatable("advancements.spectrum.collect_aether_graced_nectar_gloves.title"),
			Component.translatable("advancements.spectrum.collect_aether_graced_nectar_gloves.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("has_aether_graced_nectar_gloves", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.AETHER_GRACED_NECTAR_GLOVES.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/find_undergrowth_manor")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_aether_graced_nectar_gloves"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/build_complex_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumItems.AETHER_VESTIGES.get()),
			Component.translatable("advancements.spectrum.collect_aether_vestiges.title"),
			Component.translatable("advancements.spectrum.collect_aether_vestiges.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			true
		);
		builder.addCriterion("has_aether_vestiges", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.AETHER_VESTIGES.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_aether_vestiges"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_one_cookbook"));
		builder.display(
			new ItemStack(SpectrumItems.IMBRIFER_COOKBOOK.get()),
			Component.translatable("advancements.spectrum.collect_all_cookbooks.title"),
			Component.translatable("advancements.spectrum.collect_all_cookbooks.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("collected_brewers_handbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/brewers_handbook")));
		builder.addCriterion("collected_imbrifer_cookbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/imbrifer_cookbook")));
		builder.addCriterion("collected_imperial_cookbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/imperial_cookbook")));
		builder.addCriterion("collected_melochites_cookbook_vol_1", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_1")));
		builder.addCriterion("collected_melochites_cookbook_vol_2", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_2")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_one_cookbook")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(100));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_all_cookbooks"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_pure_resource"));
		builder.display(
			new ItemStack(SpectrumItems.DRAGON_TALON.get()),
			Component.translatable("advancements.spectrum.collect_all_legendary_weapons.title"),
			Component.translatable("advancements.spectrum.collect_all_legendary_weapons.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("unlocked_draconic_twinsword", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/draconic_twinsword")));
		builder.addCriterion("unlocked_nectar_lance", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/nectar_lance")));
		builder.addCriterion("unlocked_nightfalls_blade", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/nightfalls_blade")));
		builder.addCriterion("unlocked_dreamflayer", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/dreamflayer")));
		builder.addCriterion("collected_draconic_twinsword", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRACONIC_TWINSWORD.get()).build()));
		builder.addCriterion("collected_nectar_lance", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NECTAR_LANCE.get()).build()));
		builder.addCriterion("collected_nightfalls_blade", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NIGHTFALLS_BLADE.get()).build()));
		builder.addCriterion("collected_dreamflayer", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DREAMFLAYER.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(1000));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_all_legendary_weapons"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_dd_resources"));
		builder.display(
			new ItemStack(SpectrumBlocks.SMALL_BISMUTH_BUD.get()),
			Component.translatable("advancements.spectrum.collect_bismuth.title"),
			Component.translatable("advancements.spectrum.collect_bismuth.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("collected_small_bismuth_bud", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BISMUTH_FLAKE.get(), SpectrumBlocks.SMALL_BISMUTH_BUD.get(), SpectrumBlocks.LARGE_BISMUTH_BUD.get(), SpectrumBlocks.BISMUTH_CLUSTER.get(), SpectrumItems.BISMUTH_CRYSTAL.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_bismuth"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_bismuth"));
		builder.display(
			new ItemStack(SpectrumItems.BISMUTH_CRYSTAL.get()),
			Component.translatable("advancements.spectrum.collect_bismuth_crystal.title"),
			Component.translatable("advancements.spectrum.collect_bismuth_crystal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_bismuth_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BISMUTH_CRYSTAL.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_bismuth_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(SpectrumBlocks.IVORY_NOXCAP_STEM.get()),
			Component.translatable("advancements.spectrum.collect_dd_resources.title"),
			Component.translatable("advancements.spectrum.collect_dd_resources.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("collected_bismuth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth")));
		builder.addCriterion("collect_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.addCriterion("collect_hummingstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_hummingstone")));
		builder.addCriterion("collect_myceylon", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_myceylon")));
		builder.addCriterion("collect_noxwood", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_noxwood")));
		builder.addCriterion("collect_prickly_bayleaf", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_prickly_bayleaf")));
		builder.addCriterion("collect_doombloom_seed", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_doombloom_seed")));
		builder.addCriterion("collect_downstone_fragments", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.requirements(AdvancementRequirements.allOf(List.of("collected_bismuth", "collect_dragonbone", "collect_hummingstone", "collect_myceylon", "collect_noxwood", "collect_prickly_bayleaf", "collect_doombloom_seed", "collect_downstone_fragments", "gotten_previous")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_dd_resources"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_dd_resources"));
		builder.display(
			new ItemStack(SpectrumItems.DOOMBLOOM_SEED.get()),
			Component.translatable("advancements.spectrum.collect_doombloom_seed.title"),
			Component.translatable("advancements.spectrum.collect_doombloom_seed.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_doombloom_seed", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DOOMBLOOM_SEED.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_doombloom_seed"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/find_excavation_site"));
		builder.display(
			new ItemStack(SpectrumItems.DOWNSTONE_FRAGMENTS.get()),
			Component.translatable("advancements.spectrum.collect_downstone_fragments.title"),
			Component.translatable("advancements.spectrum.collect_downstone_fragments.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_downstone_fragments", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DOWNSTONE_FRAGMENTS.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/find_excavation_site")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_downstone_fragments"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/find_forgotten_city"));
		builder.display(
			new ItemStack(Items.WRITABLE_BOOK),
			Component.translatable("advancements.spectrum.collect_enough_hints.title"),
			Component.translatable("advancements.spectrum.collect_enough_hints.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("has_collected_enough_hints", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"revelationary:advancement_count\",\"conditions\":{\"count\":{\"min\":5},\"advancement_identifiers\":[\"spectrum:break_cracked_dragonbone\",\"spectrum:lategame/visit_all_deeper_down_biomes\",\"spectrum:lategame/revive_black_sludge_plant\",\"spectrum:lategame/find_excavation_site\",\"spectrum:lategame/find_forgotten_city\",\"spectrum:lategame/reached_dd_floor\",\"spectrum:lategame/strike_up_hummingstone_hymn\",\"spectrum:lategame/collect_moonstone\"]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/find_forgotten_city")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_enough_hints"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/build_complex_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumItems.LIGHT_GRAY_PIGMENT.get()),
			Component.translatable("advancements.spectrum.collect_grayscale_pigments.title"),
			Component.translatable("advancements.spectrum.collect_grayscale_pigments.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("has_black", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLACK_PIGMENT.get()).build()));
		builder.addCriterion("has_gray", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.GRAY_PIGMENT.get()).build()));
		builder.addCriterion("has_light_gray", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.LIGHT_GRAY_PIGMENT.get()).build()));
		builder.addCriterion("has_white", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.WHITE_PIGMENT.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_grayscale_pigments"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_paltaeria"));
		builder.display(
			new ItemStack(SpectrumBlocks.HOVER_BLOCK.get()),
			Component.translatable("advancements.spectrum.collect_hover_block.title"),
			Component.translatable("advancements.spectrum.collect_hover_block.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_hover_block", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.HOVER_BLOCK.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_hover_block"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_dd_resources"));
		builder.display(
			new ItemStack(SpectrumBlocks.HUMMINGSTONE.get()),
			Component.translatable("advancements.spectrum.collect_hummingstone.title"),
			Component.translatable("advancements.spectrum.collect_hummingstone.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_hummingstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.HUMMINGSTONES).build()));
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:hummingstone_hymn\",\"conditions\":{}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("has_hummingstone", "struck_up_hummingstone_hymn"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_hummingstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/build_complex_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumBlocks.DEEPSLATE_MALACHITE_ORE.get()),
			Component.translatable("advancements.spectrum.collect_malachite.title"),
			Component.translatable("advancements.spectrum.collect_malachite.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("collected_malachite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RAW_MALACHITE.get(), SpectrumBlocks.MALACHITE_ORE.get(), SpectrumBlocks.PURE_MALACHITE_BLOCK.get(), SpectrumBlocks.RAW_MALACHITE_BLOCK.get(), SpectrumBlocks.DEEPSLATE_MALACHITE_ORE.get(), SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_malachite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(SpectrumItems.MOONSTONE_SHARD.get()),
			Component.translatable("advancements.spectrum.collect_moonstone_shard.title"),
			Component.translatable("advancements.spectrum.collect_moonstone_shard.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("collected_moonstone_shard", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.MOONSTONE_CRYSTALS).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_moonstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/find_forgotten_city"));
		builder.display(
			new ItemStack(SpectrumItems.MOONSTONE_CORE.get()),
			Component.translatable("advancements.spectrum.collect_moonstone_core.title"),
			Component.translatable("advancements.spectrum.collect_moonstone_core.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_moonstone_core", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MOONSTONE_CORE.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/find_forgotten_city")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_moonstone_core"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_noxwood"));
		builder.display(
			new ItemStack(SpectrumItems.MYCEYLON.get()),
			Component.translatable("advancements.spectrum.collect_myceylon.title"),
			Component.translatable("advancements.spectrum.collect_myceylon.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_myceylon", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MYCEYLON.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_myceylon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/build_complex_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumBlocks.GRAY_SPORE_BLOSSOM.get()),
			Component.translatable("advancements.spectrum.collect_mysterious_locket.title"),
			Component.translatable("advancements.spectrum.collect_mysterious_locket.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_mysterious_locket", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MYSTERIOUS_LOCKET.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_mysterious_locket"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_dd_resources"));
		builder.display(
			new ItemStack(SpectrumItems.NECTARDEW_BURGEON.get()),
			Component.translatable("advancements.spectrum.collect_nectardew.title"),
			Component.translatable("advancements.spectrum.collect_nectardew.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_nectardew_burgeon", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_nectardew_burgeon")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_nectardew"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_dd_resources"));
		builder.display(
			new ItemStack(SpectrumBlocks.SLATE_NOXCAP_STEM.get()),
			Component.translatable("advancements.spectrum.collect_noxwood.title"),
			Component.translatable("advancements.spectrum.collect_noxwood.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_noxwood", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.NOXWOOD).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_noxwood"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/find_forgotten_city"));
		builder.display(
			new ItemStack(SpectrumItems.BREWERS_HANDBOOK.get()),
			Component.translatable("advancements.spectrum.collect_one_cookbook.title"),
			Component.translatable("advancements.spectrum.collect_one_cookbook.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("collect_one_cookbook", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.COOKBOOKS).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_one_cookbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/build_complex_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumItems.PALTAERIA_FRAGMENTS.get()),
			Component.translatable("advancements.spectrum.collect_paltaeria.title"),
			Component.translatable("advancements.spectrum.collect_paltaeria.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_paltaeria", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.PALTAERIA_ORE.get(), SpectrumItems.PALTAERIA_GEM.get(), SpectrumItems.PALTAERIA_FRAGMENTS.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_paltaeria"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/enter_dream_gate"));
		builder.display(
			new ItemStack(SpectrumItems.POISONERS_HANDBOOK.get()),
			Component.translatable("advancements.spectrum.collect_poisoners_handbook.title"),
			Component.translatable("advancements.spectrum.collect_poisoners_handbook.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("found_poisoners_handbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/poisoners_handbook")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/enter_dream_gate")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_poisoners_handbook"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_dd_resources"));
		builder.display(
			new ItemStack(SpectrumItems.PRICKLY_BAYLEAF.get()),
			Component.translatable("advancements.spectrum.collect_prickly_bayleaf.title"),
			Component.translatable("advancements.spectrum.collect_prickly_bayleaf.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_prickly_bayleaf", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PRICKLY_BAYLEAF.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_prickly_bayleaf"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(SpectrumItems.PURE_IRON.get()),
			Component.translatable("advancements.spectrum.collect_pure_resource.title"),
			Component.translatable("advancements.spectrum.collect_pure_resource.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_pure_resource", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.PURE_RESOURCES).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/collect_pure_resource"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_moonstone"));
		builder.display(
			new ItemStack(SpectrumBlocks.PEDESTAL_MOONSTONE.get()),
			Component.translatable("advancements.spectrum.craft_moonstone_pedestal.title"),
			Component.translatable("advancements.spectrum.craft_moonstone_pedestal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("interact_with_existing_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_used_on_block\",\"conditions\":{\"player\":{},\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:pedestal_moonstone\"}]}}"));
		builder.addCriterion("crafted_moonstone_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":\"spectrum:pedestal_moonstone\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("crafted_moonstone_pedestal", "interact_with_existing_pedestal"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("lategame/craft_moonstone_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_paltaeria"));
		builder.display(
			SpectrumAdvancementGenerator.enchantedStack(registries, SpectrumItems.RESONANT_PICKAXE.get(), SpectrumEnchantmentKeys.RESONANCE, 1),
			Component.translatable("advancements.spectrum.craft_resonant_pickaxe.title"),
			Component.translatable("advancements.spectrum.craft_resonant_pickaxe.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":\"spectrum:resonant_pickaxe\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("lategame/craft_resonant_pickaxe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_nectardew"));
		builder.display(
			new ItemStack(SpectrumItems.EVERNECTAR.get()),
			Component.translatable("advancements.spectrum.create_evernectar.title"),
			Component.translatable("advancements.spectrum.create_evernectar.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_evernectar", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.EVERNECTAR.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_nectardew")));
		builder.save(consumer, SpectrumCommon.locate("lategame/create_evernectar"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/create_malachite_tool"));
		builder.display(
			SpectrumAdvancementGenerator.enchantedStack(registries, SpectrumItems.GLASS_CREST_WORKSTAFF.get(), Enchantments.SILK_TOUCH, 1),
			Component.translatable("advancements.spectrum.create_glass_crest_tool.title"),
			Component.translatable("advancements.spectrum.create_glass_crest_tool.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("created_glass_crest_tool", SpectrumAdvancementCriteria.FUSION_SHRINE_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItemTags.GLASS_CREST_EQUIPMENT).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/create_malachite_tool")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.save(consumer, SpectrumCommon.locate("lategame/create_glass_crest_tool"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(SpectrumItems.GERMINATED_JADE_VINE_BULB.get()),
			Component.translatable("advancements.spectrum.create_jade_vine.title"),
			Component.translatable("advancements.spectrum.create_jade_vine.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("crossbred_jade_vine_bulb", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/create_jade_vine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/grow_malachite_in_crystallarieum"));
		builder.display(
			SpectrumAdvancementGenerator.enchantedStack(registries, SpectrumItems.MALACHITE_ULTRA_GREATSWORD.get(), Enchantments.SWEEPING_EDGE, 4),
			Component.translatable("advancements.spectrum.create_malachite_tool.title"),
			Component.translatable("advancements.spectrum.create_malachite_tool.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("created_malachite_tool", SpectrumAdvancementCriteria.FUSION_SHRINE_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItemTags.MALACHITE_EQUIPMENT).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/grow_malachite_in_crystallarieum")));
		builder.save(consumer, SpectrumCommon.locate("lategame/create_malachite_tool"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/craft_resonant_pickaxe"));
		builder.display(
			new ItemStack(Items.ENCHANTED_BOOK),
			Component.translatable("advancements.spectrum.create_resonance_enchanted_book.title"),
			Component.translatable("advancements.spectrum.create_resonance_enchanted_book.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("crafted_resonance_book", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:enchanter_crafting\",\"conditions\":{\"item\":{\"items\":\"minecraft:enchanted_book\",\"predicates\":{\"minecraft:stored_enchantments\":[{\"enchantments\":\"spectrum:resonance\",\"levels\":{\"min\":1}}]}}}}"));
		builder.addCriterion("enchanted_resonance_book", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:enchanted_item\",\"conditions\":{\"item\":{\"items\":\"minecraft:enchanted_book\",\"predicates\":{\"minecraft:stored_enchantments\":[{\"enchantments\":\"spectrum:resonance\",\"levels\":{\"min\":1}}]}}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/craft_resonant_pickaxe")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("crafted_resonance_book", "enchanted_resonance_book"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("lategame/create_resonance_enchanted_book"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_all_cookbooks"));
		builder.display(
			new ItemStack(SpectrumItems.BERLINER.get()),
			Component.translatable("advancements.spectrum.eat_each_cookbook_heavy_meal.title"),
			Component.translatable("advancements.spectrum.eat_each_cookbook_heavy_meal.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("aqua_regia", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:aqua_regia\"}}}"));
		builder.addCriterion("bagnun", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:bagnun\"}}}"));
		builder.addCriterion("banyash", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:banyash\"}}}"));
		builder.addCriterion("berliner", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:berliner\"}}}"));
		builder.addCriterion("bristle_mead", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:bristle_mead\"}}}"));
		builder.addCriterion("chauve_souris_au_vin", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:chauve_souris_au_vin\"}}}"));
		builder.addCriterion("crawfish_cocktail", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:crawfish_cocktail\"}}}"));
		builder.addCriterion("cream_pastry", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:cream_pastry\"}}}"));
		builder.addCriterion("faded_koi", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:faded_koi\"}}}"));
		builder.addCriterion("fishcake", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:fishcake\"}}}"));
		builder.addCriterion("golden_bristle_tea", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:golden_bristle_tea\"}}}"));
		builder.addCriterion("hare_roast", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:hare_roast\"}}}"));
		builder.addCriterion("junket", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:junket\"}}}"));
		builder.addCriterion("meatloaf", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:meatloaf\"}}}"));
		builder.addCriterion("meatloaf_sandwich", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:meatloaf_sandwich\"}}}"));
		builder.addCriterion("mellow_shallot_soup", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:mellow_shallot_soup\"}}}"));
		builder.addCriterion("morchella", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:morchella\"}}}"));
		builder.addCriterion("nectered_viognier", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:nectered_viognier\"}}}"));
		builder.addCriterion("peaches_flambe", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:peaches_flambe\"}}}"));
		builder.addCriterion("peach_cream", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:peach_cream\"}}}"));
		builder.addCriterion("peach_jam", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:peach_jam\"}}}"));
		builder.addCriterion("rabbit_cream_pie", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:rabbit_cream_pie\"}}}"));
		builder.addCriterion("sedatives", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:sedatives\"}}}"));
		builder.addCriterion("slushslide", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:slushslide\"}}}"));
		builder.addCriterion("surstromming", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:surstromming\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_all_cookbooks")));
		builder.save(consumer, SpectrumCommon.locate("lategame/eat_each_cookbook_heavy_meal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_paltaeria"));
		builder.display(
			SpectrumAdvancementGenerator.enchantedStack(registries, SpectrumItems.ARCHITECTS_STAFF.get(), Enchantments.SILK_TOUCH, 1),
			Component.translatable("advancements.spectrum.enchant_architects_staff.title"),
			Component.translatable("advancements.spectrum.enchant_architects_staff.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("enchanted_staff", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:enchanted_item\",\"conditions\":{\"item\":{\"items\":\"spectrum:architects_staff\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.save(consumer, SpectrumCommon.locate("lategame/enchant_architects_staff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/find_undergrowth_manor"));
		builder.display(
			new ItemStack(Items.PURPLE_BANNER),
			Component.translatable("advancements.spectrum.enter_dream_gate.title"),
			Component.translatable("advancements.spectrum.enter_dream_gate.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("enter_dream_gate", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/find_undergrowth_manor")));
		builder.save(consumer, SpectrumCommon.locate("lategame/enter_dream_gate"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/build_complex_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumItems.NEAT_RING.get()),
			Component.translatable("advancements.spectrum.equip_neat_ring.title"),
			Component.translatable("advancements.spectrum.equip_neat_ring.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("equipped_neat_ring", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:trinket_change\",\"conditions\":{\"items\":[{\"items\":\"spectrum:neat_ring\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("lategame/equip_neat_ring"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(Items.BEDROCK),
			Component.translatable("advancements.spectrum.get_killed_while_out_of_deeper_down_bounds.title"),
			Component.translatable("advancements.spectrum.get_killed_while_out_of_deeper_down_bounds.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("get_rekt", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/get_killed_while_out_of_deeper_down_bounds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_bismuth_crystal"));
		builder.display(
			new ItemStack(SpectrumBlocks.CRYSTALLARIEUM.get()),
			Component.translatable("advancements.spectrum.grow_bismuth_in_crystallarieum.title"),
			Component.translatable("advancements.spectrum.grow_bismuth_in_crystallarieum.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("fully_grown_bismuth", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crystallarieum_growing\",\"conditions\":{\"grown_block\":{\"blocks\":\"spectrum:bismuth_cluster\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth_crystal")));
		builder.save(consumer, SpectrumCommon.locate("lategame/grow_bismuth_in_crystallarieum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_malachite"));
		builder.display(
			new ItemStack(SpectrumItems.PURE_MALACHITE.get()),
			Component.translatable("advancements.spectrum.grow_malachite_in_crystallarieum.title"),
			Component.translatable("advancements.spectrum.grow_malachite_in_crystallarieum.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("fully_grown_malachite", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crystallarieum_growing\",\"conditions\":{\"grown_block\":{\"blocks\":\"spectrum:malachite_cluster\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.save(consumer, SpectrumCommon.locate("lategame/grow_malachite_in_crystallarieum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/build_complex_pedestal_structure"));
		builder.display(
			SpectrumAdvancementGenerator.customizedStack(Items.RAW_COPPER, true, Rarity.EPIC),
			Component.translatable("advancements.spectrum.no_rgb.title"),
			Component.translatable("advancements.spectrum.no_rgb.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("created_a_dud", SpectrumAdvancementCriteria.FUSION_SHRINE_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(Items.RAW_COPPER).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.save(consumer, SpectrumCommon.locate("lategame/no_rgb"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_paltaeria"));
		builder.display(
			new ItemStack(SpectrumItems.PALTAERIA_GEM.get()),
			Component.translatable("advancements.spectrum.put_too_many_low_gravity_blocks_into_animal.title"),
			Component.translatable("advancements.spectrum.put_too_many_low_gravity_blocks_into_animal.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("gravity", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.save(consumer, SpectrumCommon.locate("lategame/put_too_many_low_gravity_blocks_into_animal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(SpectrumBlocks.DOWNSTONE.get()),
			Component.translatable("advancements.spectrum.reached_dd_floor.title"),
			Component.translatable("advancements.spectrum.reached_dd_floor.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("reached_dd_floor", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:location\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"location\":{\"position\":{\"y\":{\"max\":-310}},\"dimension\":\"spectrum:deeper_down\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/reached_dd_floor"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(SpectrumBlocks.RESONANT_LILY.get()),
			Component.translatable("advancements.spectrum.revive_black_sludge_plant.title"),
			Component.translatable("advancements.spectrum.revive_black_sludge_plant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("revived_sag_leaf", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:natures_staff_conversion\",\"conditions\":{\"source_block\":\"spectrum:sag_leaf\"}}"));
		builder.addCriterion("revived_sag_bubble", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:natures_staff_conversion\",\"conditions\":{\"source_block\":\"spectrum:sag_bubble\"}}"));
		builder.addCriterion("revived_small_sag_bubble", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:natures_staff_conversion\",\"conditions\":{\"source_block\":\"spectrum:small_sag_bubble\"}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("revived_sag_leaf", "revived_sag_bubble", "revived_small_sag_bubble"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("lategame/revive_black_sludge_plant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/create_glass_crest_tool"));
		builder.display(
			new ItemStack(SpectrumItems.GLASS_CREST_CROSSBOW.get()),
			Component.translatable("advancements.spectrum.shoot_fully_overcharged_crossbow.title"),
			Component.translatable("advancements.spectrum.shoot_fully_overcharged_crossbow.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("shot_fully_overcharged_crossbow", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/create_glass_crest_tool")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumCommon.locate("lategame/shoot_fully_overcharged_crossbow"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.display(
			new ItemStack(SpectrumBlocks.PEDESTAL_MOONSTONE.get()),
			Component.translatable("advancements.spectrum.spectrum_lategame.title"),
			Component.translatable("advancements.spectrum.spectrum_lategame.description"),
			ResourceLocation.parse("spectrum:textures/gui/advancement_background_lategame.png"),
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("finished_midgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/enter_dimension")));
		builder.save(consumer, SpectrumCommon.locate("lategame/spectrum_lategame"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_hummingstone"));
		builder.display(
			new ItemStack(SpectrumBlocks.HUMMINGSTONE.get()),
			Component.translatable("advancements.spectrum.strike_up_hummingstone_hymn.title"),
			Component.translatable("advancements.spectrum.strike_up_hummingstone_hymn.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:hummingstone_hymn\",\"conditions\":{}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/strike_up_hummingstone_hymn"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_nectardew"));
		builder.display(
			new ItemStack(SpectrumItems.EVERNECTAR.get()),
			Component.translatable("advancements.spectrum.survive_fatal_slumber.title"),
			Component.translatable("advancements.spectrum.survive_fatal_slumber.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("survived_fatal_slumber", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_nectardew")));
		builder.save(consumer, SpectrumCommon.locate("lategame/survive_fatal_slumber"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(Items.LEAD),
			Component.translatable("advancements.spectrum.tame_lizard.title"),
			Component.translatable("advancements.spectrum.tame_lizard.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("tamed_lizard", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:tame_animal\",\"conditions\":{\"entity\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type\":\"spectrum:lizard\"}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.save(consumer, SpectrumCommon.locate("lategame/tame_lizard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/create_malachite_tool"));
		builder.display(
			new ItemStack(SpectrumItems.MALACHITE_WORKSTAFF.get()),
			Component.translatable("advancements.spectrum.trigger_unenchanted_workstaff.title"),
			Component.translatable("advancements.spectrum.trigger_unenchanted_workstaff.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("code_triggered", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/create_malachite_tool")));
		builder.save(consumer, SpectrumCommon.locate("lategame/trigger_unenchanted_workstaff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_paltaeria"));
		builder.display(
			new ItemStack(SpectrumItems.PERTURBED_EYE.get()),
			Component.translatable("advancements.spectrum.use_perturbed_eye.title"),
			Component.translatable("advancements.spectrum.use_perturbed_eye.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("used", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_used_on_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":[\"minecraft:end_portal_frame\",\"spectrum:cracked_end_portal_frame\"]}}},{\"condition\":\"minecraft:match_tool\",\"predicate\":{\"items\":\"spectrum:perturbed_eye\"}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.save(consumer, SpectrumCommon.locate("lategame/use_perturbed_eye"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/spectrum_lategame"));
		builder.display(
			new ItemStack(SpectrumBlocks.POLISHED_BLACKSLAG.get()),
			Component.translatable("advancements.spectrum.visit_all_deeper_down_biomes.title"),
			Component.translatable("advancements.spectrum.visit_all_deeper_down_biomes.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("crystal_gardens", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/crystal_gardens")));
		builder.addCriterion("deep_barrens", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/deep_barrens")));
		builder.addCriterion("deep_dripstone_caves", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/deep_dripstone_caves")));
		builder.addCriterion("dragonrot_swamp", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/dragonrot_swamp")));
		builder.addCriterion("black_langast", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/black_langast")));
		builder.addCriterion("noxshroom_forest", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/noxshroom_forest")));
		builder.addCriterion("razor_edge", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/razor_edge")));
		builder.addCriterion("howling_spires", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/visit_dd_biomes/howling_spires")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/spectrum_lategame")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumCommon.locate("lategame/visit_all_deeper_down_biomes"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:lategame/collect_paltaeria"));
		builder.display(
			new ItemStack(SpectrumItems.RING_OF_AERIAL_GRACE.get()),
			Component.translatable("advancements.spectrum.wear_both_gravity_trinkets.title"),
			Component.translatable("advancements.spectrum.wear_both_gravity_trinkets.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("wearing_both_gravity_trinkets", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:trinket_change\",\"conditions\":{\"items\":[{\"items\":[\"spectrum:ring_of_aerial_grace\"]},{\"items\":[\"spectrum:ring_of_denser_steps\"]}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.save(consumer, SpectrumCommon.locate("lategame/wear_both_gravity_trinkets"), helper);
		
	}
	
}
