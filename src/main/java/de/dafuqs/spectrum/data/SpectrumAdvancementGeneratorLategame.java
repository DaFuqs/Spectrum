package de.dafuqs.spectrum.data;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Rarity;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.BlockBrokenCriterion;
import de.dafuqs.spectrum.progression.advancement.CompletedMultiblockCriterion;
import de.dafuqs.spectrum.progression.advancement.FusionShrineCraftingCriterion;
import de.dafuqs.spectrum.progression.advancement.*;
import de.dafuqs.revelationary.advancement_criteria.*;
import de.dafuqs.revelationary.api.advancements.AdvancementCriteria;

import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.*;
import net.minecraft.resources.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorLategame {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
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
		builder.addCriterion("finished_midgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_DIMENSION));
		AdvancementHolder spectrumLategame = builder.save(consumer, SpectrumAdvancements.LATEGAME, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("collected_bismuth", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH));
		builder.addCriterion("collect_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE));
		builder.addCriterion("collect_hummingstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_HUMMINGSTONE));
		builder.addCriterion("collect_myceylon", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MYCEYLON));
		builder.addCriterion("collect_noxwood", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD));
		builder.addCriterion("collect_prickly_bayleaf", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PRICKLY_BAYLEAF));
		builder.addCriterion("collect_doombloom_seed", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_DOOMBLOOM_SEED));
		builder.addCriterion("collect_downstone_fragments", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.requirements(AdvancementRequirements.allOf(List.of("collected_bismuth", "collect_dragonbone", "collect_hummingstone", "collect_myceylon", "collect_noxwood", "collect_prickly_bayleaf", "collect_doombloom_seed", "collect_downstone_fragments", "gotten_previous")));
		AdvancementHolder collectDdResources = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_DD_RESOURCES, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectDdResources);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder collectBismuth = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectBismuth);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH));
		AdvancementHolder collectBismuthCrystal = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH_CRYSTAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectDdResources);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_DOOMBLOOM_SEED, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectDdResources);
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
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementCriteria.HUMMINGSTONE_HYMN.createCriterion(new HummingstoneHymnCriterion.Conditions(Optional.empty(), LocationPredicate.Builder.location().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.requirements(new AdvancementRequirements(List.of(List.of("has_hummingstone", "struck_up_hummingstone_hymn"), List.of("gotten_previous"))));
		AdvancementHolder collectHummingstone = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_HUMMINGSTONE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		AdvancementHolder collectMoonstone = builder.save(consumer, SpectrumAdvancements.COLLECT_MOONSTONE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectDdResources);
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
		builder.addCriterion("has_nectardew_burgeon", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_NECTARDEW));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder collectNectardew = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_NECTARDEW, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectDdResources);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder collectNoxwood = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_NOXWOOD, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectNoxwood);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.COLLECT_MYCEYLON, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectDdResources);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_PRICKLY_BAYLEAF, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder collectPureResource = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPureResource);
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
		builder.addCriterion("unlocked_draconic_twinsword", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRACONIC_TWINSWORD));
		builder.addCriterion("unlocked_nectar_lance", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_NECTAR_LANCE));
		builder.addCriterion("unlocked_nightfalls_blade", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_NIGHTFALLS_BLADE));
		builder.addCriterion("unlocked_dreamflayer", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DREAMFLAYER));
		builder.addCriterion("collected_draconic_twinsword", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DRACONIC_TWINSWORD.get()).build()));
		builder.addCriterion("collected_nectar_lance", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NECTAR_LANCE.get()).build()));
		builder.addCriterion("collected_nightfalls_blade", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NIGHTFALLS_BLADE.get()).build()));
		builder.addCriterion("collected_dreamflayer", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.DREAMFLAYER.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE));
		builder.rewards(new AdvancementRewards.Builder().addExperience(1000));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_ALL_LEGENDARY_WEAPONS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMoonstone);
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
		builder.addCriterion("interact_with_existing_pedestal", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_MOONSTONE.get()))).build())))));
		builder.addCriterion("crafted_moonstone_pedestal", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.PEDESTAL_MOONSTONE.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MOONSTONE));
		builder.requirements(new AdvancementRequirements(List.of(List.of("crafted_moonstone_pedestal", "interact_with_existing_pedestal"), List.of("gotten_previous"))));
		AdvancementHolder craftMoonstonePedestal = builder.save(consumer, SpectrumAdvancements.LATEGAME_CRAFT_MOONSTONE_PEDESTAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftMoonstonePedestal);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CRAFT_MOONSTONE_PEDESTAL));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		AdvancementHolder buildComplexPedestalStructure = builder.save(consumer, SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftMoonstonePedestal);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CRAFT_MOONSTONE_PEDESTAL));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.requirements(new AdvancementRequirements(List.of(List.of("built_structure", "built_complete_structure"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE_WITHOUT_MOONSTONE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildComplexPedestalStructure);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_AETHER_VESTIGES, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildComplexPedestalStructure);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_GRAYSCALE_PIGMENTS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildComplexPedestalStructure);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		AdvancementHolder collectMalachite = builder.save(consumer, SpectrumAdvancements.COLLECT_MALACHITE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildComplexPedestalStructure);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_MYSTERIOUS_LOCKET, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildComplexPedestalStructure);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		AdvancementHolder collectPaltaeria = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPaltaeria);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.rewards(new AdvancementRewards.Builder().addExperience(200));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_CARRY_TOO_MANY_LOW_GRAVITY_BLOCKS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPaltaeria);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_HOVER_BLOCK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPaltaeria);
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
		builder.addCriterion("craft_pedestal", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.RESONANT_PICKAXE.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		AdvancementHolder craftResonantPickaxe = builder.save(consumer, SpectrumAdvancements.LATEGAME_CRAFT_RESONANT_PICKAXE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftResonantPickaxe);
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
		builder.addCriterion("broken_budding_block_with_resonance", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumAdvancements.ENCHANTMENTS_RESONANCE, true).build())
				.equipment(EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().withSubPredicate(ItemSubPredicates.ENCHANTMENTS, ItemEnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(SpectrumEnchantmentKeys.RESONANCE), MinMaxBounds.Ints.atLeast(1)))))).build())
				.build())),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlockTags.BUDDING_BLOCKS))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CRAFT_RESONANT_PICKAXE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_BREAK_BUDDING_BLOCK_WITH_RESONANCE_TOOL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftResonantPickaxe);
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
		builder.addCriterion("broken_infested_block_with_resonance", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumAdvancements.ENCHANTMENTS_RESONANCE, true).build())
				.equipment(EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().withSubPredicate(ItemSubPredicates.ENCHANTMENTS, ItemEnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(SpectrumEnchantmentKeys.RESONANCE), MinMaxBounds.Ints.atLeast(1)))))).build())
				.build())),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlockTags.INFESTED_BLOCKS))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CRAFT_RESONANT_PICKAXE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_BREAK_INFESTED_BLOCK_WITH_RESONANCE_TOOL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftResonantPickaxe);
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
		builder.addCriterion("broken_spawner_with_resonance", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumAdvancements.ENCHANTMENTS_RESONANCE, true).build())
				.equipment(EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().withSubPredicate(ItemSubPredicates.ENCHANTMENTS, ItemEnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(SpectrumEnchantmentKeys.RESONANCE), MinMaxBounds.Ints.atLeast(1)))))).build())
				.build())),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(Blocks.SPAWNER))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CRAFT_RESONANT_PICKAXE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_BREAK_SPAWNER_WITH_RESONANCE_TOOL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectNectardew);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_NECTARDEW));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_CREATE_EVERNECTAR, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_CREATE_JADE_VINE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftResonantPickaxe);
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
		ItemPredicate resonanceBook = ItemPredicate.Builder.item().of(Items.ENCHANTED_BOOK).withSubPredicate(ItemSubPredicates.STORED_ENCHANTMENTS, ItemEnchantmentsPredicate.storedEnchantments(List.of(new EnchantmentPredicate(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(SpectrumEnchantmentKeys.RESONANCE), MinMaxBounds.Ints.atLeast(1))))).build();
		builder.addCriterion("crafted_resonance_book", SpectrumAdvancementCriteria.ENCHANTER_CRAFTING.createCriterion(new EnchanterCraftingCriterion.Conditions(Optional.empty(), resonanceBook, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("enchanted_resonance_book", CriteriaTriggers.ENCHANTED_ITEM.createCriterion(new EnchantedItemTrigger.TriggerInstance(Optional.empty(), Optional.of(resonanceBook), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CRAFT_RESONANT_PICKAXE));
		builder.requirements(new AdvancementRequirements(List.of(List.of("crafted_resonance_book", "enchanted_resonance_book"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_CREATE_RESONANCE_ENCHANTED_BOOK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPaltaeria);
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
		builder.addCriterion("enchanted_staff", CriteriaTriggers.ENCHANTED_ITEM.createCriterion(new EnchantedItemTrigger.TriggerInstance(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.ARCHITECTS_STAFF.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_ENCHANT_ARCHITECTS_STAFF, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildComplexPedestalStructure);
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
		builder.addCriterion("equipped_neat_ring", SpectrumAdvancementCriteria.TRINKET_CHANGE.createCriterion(new TrinketChangeCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.NEAT_RING.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_EQUIP_NEAT_RING, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_GET_KILLED_WHILE_OUT_OF_DEEPER_DOWN_BOUNDS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectBismuthCrystal);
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
		builder.addCriterion("fully_grown_bismuth", SpectrumAdvancementCriteria.CRYSTALLARIEUM_GROWING.createCriterion(new CrystallarieumGrownCriterion.Conditions(Optional.empty(), BlockPredicate.Builder.block().of(SpectrumBlocks.BISMUTH_CLUSTER.get()).build(), ItemPredicate.Builder.item().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH_CRYSTAL));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_GROW_BISMUTH_IN_CRYSTALLARIEUM, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMalachite);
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
		builder.addCriterion("fully_grown_malachite", SpectrumAdvancementCriteria.CRYSTALLARIEUM_GROWING.createCriterion(new CrystallarieumGrownCriterion.Conditions(Optional.empty(), BlockPredicate.Builder.block().of(SpectrumBlocks.MALACHITE_CLUSTER.get()).build(), ItemPredicate.Builder.item().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MALACHITE));
		AdvancementHolder growMalachiteInCrystallarieum = builder.save(consumer, SpectrumAdvancements.LATEGAME_GROW_MALACHITE_IN_CRYSTALLARIEUM, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(growMalachiteInCrystallarieum);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_GROW_MALACHITE_IN_CRYSTALLARIEUM));
		AdvancementHolder createMalachiteTool = builder.save(consumer, SpectrumAdvancements.LATEGAME_CREATE_MALACHITE_TOOL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createMalachiteTool);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CREATE_MALACHITE_TOOL));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		AdvancementHolder createGlassCrestTool = builder.save(consumer, SpectrumAdvancements.LATEGAME_CREATE_GLASS_CREST_TOOL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildComplexPedestalStructure);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_NO_RGB, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPaltaeria);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_PUT_TOO_MANY_LOW_GRAVITY_BLOCKS_INTO_ANIMAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("reached_dd_floor", CriteriaTriggers.LOCATION.createCriterion(new PlayerTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.location().setDimension(ResourceKey.create(Registries.DIMENSION, SpectrumCommon.locate("deeper_down"))).setY(MinMaxBounds.Doubles.atMost(-310))).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder reachedDdFloor = builder.save(consumer, SpectrumAdvancements.LATEGAME_REACHED_DD_FLOOR, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(reachedDdFloor);
		builder.display(
			new ItemStack(SpectrumBlocks.PRESERVATION_STONE.get()),
			Component.translatable("advancements.spectrum.find_excavation_site.title"),
			Component.translatable("advancements.spectrum.find_excavation_site.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("in_excavation_site", CriteriaTriggers.LOCATION.createCriterion(new PlayerTrigger.TriggerInstance(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.located(LocationPredicate.Builder.location().setStructures(registries.lookupOrThrow(Registries.STRUCTURE).getOrThrow(SpectrumStructureTags.EXCAVATION_SITE)))
				.build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_REACHED_DD_FLOOR));
		AdvancementHolder findExcavationSite = builder.save(consumer, SpectrumAdvancements.FIND_EXCAVATION_SITE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(findExcavationSite);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.FIND_EXCAVATION_SITE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
		builder.display(
			new ItemStack(SpectrumBlocks.PRESERVATION_STONE.get()),
			Component.translatable("advancements.spectrum.find_forgotten_city.title"),
			Component.translatable("advancements.spectrum.find_forgotten_city.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("in_forgotten_city", CriteriaTriggers.LOCATION.createCriterion(new PlayerTrigger.TriggerInstance(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.located(LocationPredicate.Builder.location().setStructures(registries.lookupOrThrow(Registries.STRUCTURE).getOrThrow(SpectrumStructureTags.CITY_BELOW)))
				.build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder findForgottenCity = builder.save(consumer, SpectrumAdvancements.FIND_FORGOTTEN_CITY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(findForgottenCity);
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
		builder.addCriterion("has_collected_enough_hints", AdvancementCriteria.ADVANCEMENT_COUNT.get().createCriterion(new AdvancementCountCriterion.Conditions(Optional.empty(), List.of(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE, SpectrumAdvancements.LATEGAME_VISIT_ALL_DEEPER_DOWN_BIOMES, SpectrumAdvancements.LATEGAME_REVIVE_BLACK_SLUDGE_PLANT, SpectrumAdvancements.FIND_EXCAVATION_SITE, SpectrumAdvancements.FIND_FORGOTTEN_CITY, SpectrumAdvancements.LATEGAME_REACHED_DD_FLOOR, SpectrumAdvancements.STRIKE_UP_HUMMINGSTONE_HYMN, SpectrumAdvancements.COLLECT_MOONSTONE), MinMaxBounds.Ints.atLeast(5))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.FIND_FORGOTTEN_CITY));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_ENOUGH_HINTS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(findForgottenCity);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.FIND_FORGOTTEN_CITY));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(findForgottenCity);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder collectOneCookbook = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_ONE_COOKBOOK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectOneCookbook);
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
		builder.addCriterion("collected_brewers_handbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK));
		builder.addCriterion("collected_imbrifer_cookbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK));
		builder.addCriterion("collected_imperial_cookbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK));
		builder.addCriterion("collected_melochites_cookbook_vol_1", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1));
		builder.addCriterion("collected_melochites_cookbook_vol_2", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_ONE_COOKBOOK));
		builder.rewards(new AdvancementRewards.Builder().addExperience(100));
		AdvancementHolder collectAllCookbooks = builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_ALL_COOKBOOKS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAllCookbooks);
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
		builder.addCriterion("aqua_regia", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.AQUA_REGIA.get()));
		builder.addCriterion("bagnun", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.BAGNUN.get()));
		builder.addCriterion("banyash", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.BANYASH.get()));
		builder.addCriterion("berliner", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.BERLINER.get()));
		builder.addCriterion("bristle_mead", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.BRISTLE_MEAD.get()));
		builder.addCriterion("chauve_souris_au_vin", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.CHAUVE_SOURIS_AU_VIN.get()));
		builder.addCriterion("crawfish_cocktail", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.CRAWFISH_COCKTAIL.get()));
		builder.addCriterion("cream_pastry", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.CREAM_PASTRY.get()));
		builder.addCriterion("faded_koi", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.FADED_KOI.get()));
		builder.addCriterion("fishcake", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.FISHCAKE.get()));
		builder.addCriterion("golden_bristle_tea", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.GOLDEN_BRISTLE_TEA.get()));
		builder.addCriterion("hare_roast", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.HARE_ROAST.get()));
		builder.addCriterion("junket", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.JUNKET.get()));
		builder.addCriterion("meatloaf", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MEATLOAF.get()));
		builder.addCriterion("meatloaf_sandwich", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MEATLOAF_SANDWICH.get()));
		builder.addCriterion("mellow_shallot_soup", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MELLOW_SHALLOT_SOUP.get()));
		builder.addCriterion("morchella", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MORCHELLA.get()));
		builder.addCriterion("nectered_viognier", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.NECTERED_VIOGNIER.get()));
		builder.addCriterion("peaches_flambe", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.PEACHES_FLAMBE.get()));
		builder.addCriterion("peach_cream", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.PEACH_CREAM.get()));
		builder.addCriterion("peach_jam", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.PEACH_JAM.get()));
		builder.addCriterion("rabbit_cream_pie", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.RABBIT_CREAM_PIE.get()));
		builder.addCriterion("sedatives", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.SEDATIVES.get()));
		builder.addCriterion("slushslide", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.SLUSHSLIDE.get()));
		builder.addCriterion("surstromming", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.SURSTROMMING.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_ALL_COOKBOOKS));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_EAT_EACH_COOKBOOK_HEAVY_MEAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
		builder.display(
			new ItemStack(SpectrumBlocks.LONGING_CHIMERA.get()),
			Component.translatable("advancements.spectrum.find_undergrowth_manor.title"),
			Component.translatable("advancements.spectrum.find_undergrowth_manor.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("in_manor", CriteriaTriggers.LOCATION.createCriterion(new PlayerTrigger.TriggerInstance(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.located(LocationPredicate.Builder.location().setStructures(registries.lookupOrThrow(Registries.STRUCTURE).getOrThrow(SpectrumStructureTags.UNDERGROWTH_MANOR)))
				.build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		AdvancementHolder findUndergrowthManor = builder.save(consumer, SpectrumAdvancements.LATEGAME_FIND_UNDERGROWTH_MANOR, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(findUndergrowthManor);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_FIND_UNDERGROWTH_MANOR));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_AETHER_GRACED_NECTAR_GLOVES, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(findUndergrowthManor);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_FIND_UNDERGROWTH_MANOR));
		AdvancementHolder enterDreamGate = builder.save(consumer, SpectrumAdvancements.LATEGAME_ENTER_DREAM_GATE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterDreamGate);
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
		builder.addCriterion("found_poisoners_handbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_ENTER_DREAM_GATE));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_COLLECT_POISONERS_HANDBOOK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("revived_sag_leaf", SpectrumAdvancementCriteria.NATURES_STAFF_CONVERSION.createCriterion(new NaturesStaffConversionCriterion.Conditions(Optional.empty(), Optional.of(SpectrumBlocks.SAG_LEAF.get()), new StatePropertiesPredicate(List.of()), Optional.empty(), new StatePropertiesPredicate(List.of()))));
		builder.addCriterion("revived_sag_bubble", SpectrumAdvancementCriteria.NATURES_STAFF_CONVERSION.createCriterion(new NaturesStaffConversionCriterion.Conditions(Optional.empty(), Optional.of(SpectrumBlocks.SAG_BUBBLE.get()), new StatePropertiesPredicate(List.of()), Optional.empty(), new StatePropertiesPredicate(List.of()))));
		builder.addCriterion("revived_small_sag_bubble", SpectrumAdvancementCriteria.NATURES_STAFF_CONVERSION.createCriterion(new NaturesStaffConversionCriterion.Conditions(Optional.empty(), Optional.of(SpectrumBlocks.SMALL_SAG_BUBBLE.get()), new StatePropertiesPredicate(List.of()), Optional.empty(), new StatePropertiesPredicate(List.of()))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.requirements(new AdvancementRequirements(List.of(List.of("revived_sag_leaf", "revived_sag_bubble", "revived_small_sag_bubble"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_REVIVE_BLACK_SLUDGE_PLANT, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createGlassCrestTool);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CREATE_GLASS_CREST_TOOL));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_SHOOT_FULLY_OVERCHARGED_CROSSBOW, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectHummingstone);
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
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementCriteria.HUMMINGSTONE_HYMN.createCriterion(new HummingstoneHymnCriterion.Conditions(Optional.empty(), LocationPredicate.Builder.location().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.STRIKE_UP_HUMMINGSTONE_HYMN, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectNectardew);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_NECTARDEW));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_SURVIVE_FATAL_SLUMBER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("tamed_lizard", CriteriaTriggers.TAME_ANIMAL.createCriterion(new TameAnimalTrigger.TriggerInstance(Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(SpectrumEntityTypes.LIZARD.get()).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_TAME_LIZARD, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createMalachiteTool);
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_CREATE_MALACHITE_TOOL));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_TRIGGER_UNENCHANTED_WORKSTAFF, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPaltaeria);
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
		builder.addCriterion("used", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(AllOfCondition.allOf(
			LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(Blocks.END_PORTAL_FRAME, SpectrumBlocks.CRACKED_END_PORTAL_FRAME.get()))),
			MatchTool.toolMatches(ItemPredicate.Builder.item().of(SpectrumItems.PERTURBED_EYE.get()))
		).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_USE_PERTURBED_EYE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumLategame);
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
		builder.addCriterion("crystal_gardens", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_CRYSTAL_GARDENS));
		builder.addCriterion("deep_barrens", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_DEEP_BARRENS));
		builder.addCriterion("deep_dripstone_caves", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_DEEP_DRIPSTONE_CAVES));
		builder.addCriterion("dragonrot_swamp", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_DRAGONROT_SWAMP));
		builder.addCriterion("black_langast", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_BLACK_LANGAST));
		builder.addCriterion("noxshroom_forest", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_NOXSHROOM_FOREST));
		builder.addCriterion("razor_edge", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_VISIT_DD_BIOMES_RAZOR_EDGE));
		builder.addCriterion("howling_spires", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.VISIT_HOWLING_SPIRES));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_VISIT_ALL_DEEPER_DOWN_BIOMES, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPaltaeria);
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
		builder.addCriterion("wearing_both_gravity_trinkets", SpectrumAdvancementCriteria.TRINKET_CHANGE.createCriterion(new TrinketChangeCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.RING_OF_AERIAL_GRACE.get()).build(), ItemPredicate.Builder.item().of(SpectrumItems.RING_OF_DENSER_STEPS.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.save(consumer, SpectrumAdvancements.LATEGAME_WEAR_BOTH_GRAVITY_TRINKETS, helper);
		
	}
	
}
