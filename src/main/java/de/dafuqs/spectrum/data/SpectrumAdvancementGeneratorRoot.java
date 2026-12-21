package de.dafuqs.spectrum.data;

import net.minecraft.network.chat.Component;

import de.dafuqs.revelationary.advancement_criteria.*;
import de.dafuqs.revelationary.api.advancements.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.predicate.item.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantments;
import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.progression.*;
import de.dafuqs.spectrum.progression.advancement.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.advancements.*;
import net.minecraft.resources.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorRoot {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:remember_kindling"));
		builder.display(
			new ItemStack(SpectrumItems.RAW_BLOODSTONE.get()),
			Component.translatable("advancements.spectrum.ascend_kindling.title"),
			Component.translatable("advancements.spectrum.ascend_kindling.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("he_explarded", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("remember_kindling")));
		builder.save(consumer, SpectrumCommon.locate("ascend_kindling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:spectrum"));
		builder.display(
			new ItemStack(SpectrumItems.DRAGONBONE_CHUNK.get()),
			Component.translatable("advancements.spectrum.break_cracked_dragonbone.title"),
			Component.translatable("advancements.spectrum.break_cracked_dragonbone.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("broken_cracked_dragonbone", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_broken\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"spectrum:cracked_dragonbone\"}}}]}}"));
		builder.addCriterion("has_dragonbone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.DRAGONBONE.get(), SpectrumBlocks.CRACKED_DRAGONBONE.get(), SpectrumItems.DRAGONBONE_CHUNK.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("broken_cracked_dragonbone", "has_dragonbone"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("break_cracked_dragonbone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_any_basic_shard"));
		builder.display(
			new ItemStack(SpectrumBlocks.AMETHYST_ORE.get()),
			Component.translatable("advancements.spectrum.break_gemstone_ore.title"),
			Component.translatable("advancements.spectrum.break_gemstone_ore.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("broken_gemstone_ore", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_broken\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"#spectrum:gemstone_ores\"}}}],\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type_specific\":{\"type\":\"player\",\"advancements\":{\"spectrum:collect_any_basic_shard\":true}}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		builder.save(consumer, SpectrumCommon.locate("break_gemstone_ore"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_quitoxic_reeds"));
		builder.display(
			new ItemStack(SpectrumBlocks.POTION_WORKSHOP.get()),
			Component.translatable("advancements.spectrum.brew_potion_in_potion_workshop.title"),
			Component.translatable("advancements.spectrum.brew_potion_in_potion_workshop.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("brewed_potion", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:potion_workshop_brewing\",\"conditions\":{\"item\":{\"items\":[\"minecraft:potion\",\"minecraft:splash_potion\",\"minecraft:lingering_potion\"]}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.save(consumer, SpectrumCommon.locate("brew_potion_in_potion_workshop"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_cmy_pedestal"));
		builder.display(
			new ItemStack(SpectrumBlocks.CHISELED_POLISHED_BASALT.get()),
			Component.translatable("advancements.spectrum.build_basic_pedestal_structure.title"),
			Component.translatable("advancements.spectrum.build_basic_pedestal_structure.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("built_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_SIMPLE))));
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_ADVANCED))));
		builder.addCriterion("built_complex_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_cmy_pedestal")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(100));
		builder.requirements(new AdvancementRequirements(List.of(List.of("built_structure", "built_advanced_structure", "built_complex_structure"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("build_basic_pedestal_structure"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_all_basic_pigments_besides_brown"));
		builder.display(
			new ItemStack(SpectrumBlocks.FUSION_SHRINE_BASALT.get()),
			Component.translatable("advancements.spectrum.build_fusion_shrine.title"),
			Component.translatable("advancements.spectrum.build_fusion_shrine.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("built_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumCommon.locate("fusion_shrine")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments_besides_brown")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(50));
		builder.save(consumer, SpectrumCommon.locate("build_fusion_shrine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_star_fragment"));
		builder.display(
			new ItemStack(SpectrumBlocks.GLISTERING_SHOOTING_STAR.get()),
			Component.translatable("advancements.spectrum.catch_shooting_star.title"),
			Component.translatable("advancements.spectrum.catch_shooting_star.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("catch", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(50));
		builder.save(consumer, SpectrumCommon.locate("catch_shooting_star"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_pigment"));
		builder.display(
			new ItemStack(SpectrumItems.MAGENTA_PIGMENT.get()),
			Component.translatable("advancements.spectrum.collect_all_basic_pigments.title"),
			Component.translatable("advancements.spectrum.collect_all_basic_pigments.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("collected_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/blue")));
		builder.addCriterion("collected_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/cyan")));
		builder.addCriterion("collected_green_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/green")));
		builder.addCriterion("collected_light_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_blue")));
		builder.addCriterion("collected_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/lime")));
		builder.addCriterion("collected_magenta_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/magenta")));
		builder.addCriterion("collected_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/orange")));
		builder.addCriterion("collected_pink_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/pink")));
		builder.addCriterion("collected_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/purple")));
		builder.addCriterion("collected_red_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/red")));
		builder.addCriterion("collected_yellow_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/yellow")));
		builder.addCriterion("collected_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/brown")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("collect_all_basic_pigments"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_pigment"));
		builder.display(
			new ItemStack(SpectrumItems.BROWN_PIGMENT.get()),
			Component.translatable("advancements.spectrum.collect_all_basic_pigments_besides_brown.title"),
			Component.translatable("advancements.spectrum.collect_all_basic_pigments_besides_brown.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			true
		);
		builder.addCriterion("collected_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/blue")));
		builder.addCriterion("collected_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/cyan")));
		builder.addCriterion("collected_green_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/green")));
		builder.addCriterion("collected_light_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_blue")));
		builder.addCriterion("collected_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/lime")));
		builder.addCriterion("collected_magenta_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/magenta")));
		builder.addCriterion("collected_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/orange")));
		builder.addCriterion("collected_pink_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/pink")));
		builder.addCriterion("collected_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/purple")));
		builder.addCriterion("collected_red_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/red")));
		builder.addCriterion("collected_yellow_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/yellow")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("collect_all_basic_pigments_besides_brown"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_any_basic_shard"));
		builder.display(
			new ItemStack(Items.AMETHYST_SHARD),
			Component.translatable("advancements.spectrum.collect_all_basic_shards.title"),
			Component.translatable("advancements.spectrum.collect_all_basic_shards.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("has_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("has_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.addCriterion("has_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		builder.save(consumer, SpectrumCommon.locate("collect_all_basic_shards"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_star_fragment"));
		builder.display(
			new ItemStack(SpectrumBlocks.GEMSTONE_SHOOTING_STAR.get()),
			Component.translatable("advancements.spectrum.collect_all_shooting_star_variants.title"),
			Component.translatable("advancements.spectrum.collect_all_shooting_star_variants.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("has_glistering_shooting_star", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumBlocks.GLISTERING_SHOOTING_STAR.get()));
		builder.addCriterion("has_fiery_shooting_star", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumBlocks.FIERY_SHOOTING_STAR.get()));
		builder.addCriterion("has_colorful_shooting_star", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumBlocks.COLORFUL_SHOOTING_STAR.get()));
		builder.addCriterion("has_pristine_shooting_star", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumBlocks.PRISTINE_SHOOTING_STAR.get()));
		builder.addCriterion("has_gemstone_shooting_star", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumBlocks.GEMSTONE_SHOOTING_STAR.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.save(consumer, SpectrumCommon.locate("collect_all_shooting_star_variants"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_vegetal"));
		builder.display(
			new ItemStack(SpectrumItems.AMARANTH_GRAINS.get()),
			Component.translatable("advancements.spectrum.collect_amaranth.title"),
			Component.translatable("advancements.spectrum.collect_amaranth.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_amaranth_grains", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumItems.AMARANTH_GRAINS.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.save(consumer, SpectrumCommon.locate("collect_amaranth"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_amaranth"));
		builder.display(
			new ItemStack(SpectrumBlocks.AMARANTH_BUSHEL.get()),
			Component.translatable("advancements.spectrum.collect_amaranth_bushel.title"),
			Component.translatable("advancements.spectrum.collect_amaranth_bushel.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_amaranth_bushel", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumBlocks.AMARANTH_BUSHEL.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth")));
		builder.save(consumer, SpectrumCommon.locate("collect_amaranth_bushel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:spectrum"));
		builder.display(
			new ItemStack(Items.AMETHYST_SHARD),
			Component.translatable("advancements.spectrum.collect_any_basic_shard.title"),
			Component.translatable("advancements.spectrum.collect_any_basic_shard.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("has_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.addCriterion("has_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("has_amethyst_shard", "has_citrine_shard", "has_topaz_shard"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("collect_any_basic_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_pigment"));
		builder.display(
			new ItemStack(SpectrumBlocks.FOUR_LEAF_CLOVER.get()),
			Component.translatable("advancements.spectrum.collect_four_leaf_clover.title"),
			Component.translatable("advancements.spectrum.collect_four_leaf_clover.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_four_leaf_clover", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumBlocks.FOUR_LEAF_CLOVER.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("collect_four_leaf_clover"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:place_pedestal"));
		builder.display(
			new ItemStack(SpectrumItems.AMETHYST_POWDER.get()),
			Component.translatable("advancements.spectrum.collect_gemstone_powder.title"),
			Component.translatable("advancements.spectrum.collect_gemstone_powder.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_gemstone_powder", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.GEMSTONE_POWDERS).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.save(consumer, SpectrumCommon.locate("collect_gemstone_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:spectrum"));
		builder.display(
			new ItemStack(SpectrumItems.MERMAIDS_GEM.get()),
			Component.translatable("advancements.spectrum.collect_mermaids_gem.title"),
			Component.translatable("advancements.spectrum.collect_mermaids_gem.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_mermaids_gem", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumItems.MERMAIDS_GEM.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.save(consumer, SpectrumCommon.locate("collect_mermaids_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:spectrum"));
		builder.display(
			new ItemStack(SpectrumItems.NIGHTDEW_SPROUT.get()),
			Component.translatable("advancements.spectrum.collect_nightdew.title"),
			Component.translatable("advancements.spectrum.collect_nightdew.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_nightdew_sprout", InventoryChangeTrigger.TriggerInstance.hasItems(SpectrumItems.NIGHTDEW_SPROUT.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.save(consumer, SpectrumCommon.locate("collect_nightdew"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_colored_sapling"));
		builder.display(
			new ItemStack(SpectrumItems.ORANGE_PIGMENT.get()),
			Component.translatable("advancements.spectrum.collect_pigment.title"),
			Component.translatable("advancements.spectrum.collect_pigment.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_any_pigment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.PIGMENTS).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.save(consumer, SpectrumCommon.locate("collect_pigment"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_cmy_pedestal"));
		builder.display(
			new ItemStack(SpectrumBlocks.QUITOXIC_REEDS.get()),
			Component.translatable("advancements.spectrum.collect_quitoxic_reeds.title"),
			Component.translatable("advancements.spectrum.collect_quitoxic_reeds.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("collected_quitoxic_reeds", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.QUITOXIC_REEDS.get(), SpectrumItems.QUITOXIC_POWDER.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_cmy_pedestal")));
		builder.save(consumer, SpectrumCommon.locate("collect_quitoxic_reeds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:spectrum"));
		builder.display(
			new ItemStack(SpectrumBlocks.RADIATING_ENDER.get()),
			Component.translatable("advancements.spectrum.collect_radiating_ender.title"),
			Component.translatable("advancements.spectrum.collect_radiating_ender.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("gotten_radiating_ender", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.RADIATING_ENDER.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.save(consumer, SpectrumCommon.locate("collect_radiating_ender"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_using_pedestal"));
		builder.display(
			new ItemStack(SpectrumItems.SHIMMERSTONE_GEM.get()),
			Component.translatable("advancements.spectrum.collect_shimmerstone.title"),
			Component.translatable("advancements.spectrum.collect_shimmerstone.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_shimmerstone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.SHIMMERSTONE_GEM.get(), SpectrumBlocks.SHIMMERSTONE_ORE.get(), SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_ORE.get(), SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_ORE.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_using_pedestal")));
		builder.save(consumer, SpectrumCommon.locate("collect_shimmerstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_all_basic_pigments"));
		builder.display(
			new ItemStack(SpectrumItems.STAR_FRAGMENT.get()),
			Component.translatable("advancements.spectrum.collect_star_fragment.title"),
			Component.translatable("advancements.spectrum.collect_star_fragment.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_star_fragment", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STAR_FRAGMENT.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		builder.save(consumer, SpectrumCommon.locate("collect_star_fragment"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_bottle_of_fading"));
		builder.display(
			new ItemStack(SpectrumItems.VEGETAL.get()),
			Component.translatable("advancements.spectrum.collect_vegetal.title"),
			Component.translatable("advancements.spectrum.collect_vegetal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_vegetal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.VEGETAL.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_bottle_of_fading")));
		builder.save(consumer, SpectrumCommon.locate("collect_vegetal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_pigment"));
		builder.display(
			new ItemStack(SpectrumBlocks.GREEN_GRASS_BLOCK.get()),
			Component.translatable("advancements.spectrum.color_grass.title"),
			Component.translatable("advancements.spectrum.color_grass.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("colored_grass", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:block_colored\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"#spectrum:colored_grass_blocks\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("color_grass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_magnificent_star_candy"));
		builder.display(
			new ItemStack(SpectrumItems.ENCHANTED_STAR_CANDY.get()),
			Component.translatable("advancements.spectrum.consume_all_star_candy_variants.title"),
			Component.translatable("advancements.spectrum.consume_all_star_candy_variants.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("sugary_star_candy", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.SUGARY_STAR_CANDY.get()));
		builder.addCriterion("mellow_star_candy", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MELLOW_STAR_CANDY.get()));
		builder.addCriterion("gleaming_star_candy", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.GLEAMING_STAR_CANDY.get()));
		builder.addCriterion("enchanted_star_candy", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.ENCHANTED_STAR_CANDY.get()));
		builder.addCriterion("magnificent_star_candy", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MAGNIFICENT_STAR_CANDY.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_star_candy_variant")));
		builder.save(consumer, SpectrumCommon.locate("consume_all_star_candy_variants"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_shimmerstone"));
		builder.display(
			new ItemStack(SpectrumItems.BOTTLE_OF_FADING.get()),
			Component.translatable("advancements.spectrum.craft_bottle_of_fading.title"),
			Component.translatable("advancements.spectrum.craft_bottle_of_fading.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":\"spectrum:bottle_of_fading\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.save(consumer, SpectrumCommon.locate("craft_bottle_of_fading"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_using_pedestal"));
		builder.display(
			new ItemStack(SpectrumBlocks.PEDESTAL_ALL_BASIC.get()),
			Component.translatable("advancements.spectrum.craft_cmy_pedestal.title"),
			Component.translatable("advancements.spectrum.craft_cmy_pedestal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("interact_with_existing_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_used_on_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type_specific\":{\"type\":\"player\",\"advancements\":{\"spectrum:craft_using_pedestal\":true}}}},{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":[\"spectrum:pedestal_all_basic\",\"spectrum:pedestal_onyx\",\"spectrum:pedestal_moonstone\"]}}}]}}"));
		builder.addCriterion("craft_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":\"spectrum:pedestal_all_basic\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_using_pedestal")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("craft_pedestal", "interact_with_existing_pedestal"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("craft_cmy_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_vegetal"));
		builder.display(
			new ItemStack(SpectrumBlocks.ORANGE_SAPLING.get()),
			Component.translatable("advancements.spectrum.craft_colored_sapling.title"),
			Component.translatable("advancements.spectrum.craft_colored_sapling.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":\"#spectrum:colored_saplings\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.save(consumer, SpectrumCommon.locate("craft_colored_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_star_candy_variant"));
		builder.display(
			new ItemStack(SpectrumItems.MAGNIFICENT_STAR_CANDY.get()),
			Component.translatable("advancements.spectrum.craft_magnificent_star_candy.title"),
			Component.translatable("advancements.spectrum.craft_magnificent_star_candy.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("crafted_magnificent_star_candy", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":[\"spectrum:magnificent_star_candy\"]}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_star_candy_variant")));
		builder.save(consumer, SpectrumCommon.locate("craft_magnificent_star_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:create_onyx_shard"));
		builder.display(
			new ItemStack(SpectrumBlocks.PEDESTAL_ONYX.get()),
			Component.translatable("advancements.spectrum.craft_onyx_pedestal.title"),
			Component.translatable("advancements.spectrum.craft_onyx_pedestal.description"),
			null,
			AdvancementType.TASK,
			false,
			false,
			false
		);
		builder.addCriterion("interact_with_existing_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_used_on_block\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type_specific\":{\"type\":\"player\",\"advancements\":{\"spectrum:create_onyx_shard\":true}}}}],\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":[\"spectrum:pedestal_onyx\",\"spectrum:pedestal_moonstone\"]}}}]}}"));
		builder.addCriterion("craft_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":\"spectrum:pedestal_onyx\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("craft_pedestal", "interact_with_existing_pedestal"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("craft_onyx_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_amaranth_bushel"));
		builder.display(
			new ItemStack(SpectrumItems.SALTED_JARAMEL_TRIFLE.get()),
			Component.translatable("advancements.spectrum.craft_salted_jaramel_trifle_or_tart.title"),
			Component.translatable("advancements.spectrum.craft_salted_jaramel_trifle_or_tart.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("crafted_salty_pastry", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":[\"spectrum:salted_jaramel_trifle\",\"spectrum:salted_jaramel_tart\"]}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.save(consumer, SpectrumCommon.locate("craft_salted_jaramel_trifle_or_tart"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_amaranth_bushel"));
		builder.display(
			new ItemStack(SpectrumItems.GLEAMING_STAR_CANDY.get()),
			Component.translatable("advancements.spectrum.craft_star_candy_variant.title"),
			Component.translatable("advancements.spectrum.craft_star_candy_variant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("crafted_star_candy_variant", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":[\"spectrum:sugary_star_candy\",\"spectrum:gleaming_star_candy\",\"spectrum:enchanted_star_candy\",\"spectrum:magnificent_star_candy\"]}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.save(consumer, SpectrumCommon.locate("craft_star_candy_variant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_star_candy_variant"));
		builder.display(
			new ItemStack(SpectrumItems.SUGARY_STAR_CANDY.get()),
			Component.translatable("advancements.spectrum.craft_sugary_star_candy.title"),
			Component.translatable("advancements.spectrum.craft_sugary_star_candy.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("crafted_sugary_star_candy", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{\"item\":{\"items\":[\"spectrum:sugary_star_candy\"]}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_star_candy_variant")));
		builder.save(consumer, SpectrumCommon.locate("craft_sugary_star_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:place_pedestal"));
		builder.display(
			new ItemStack(SpectrumItems.PAINTBRUSH.get()),
			Component.translatable("advancements.spectrum.craft_using_pedestal.title"),
			Component.translatable("advancements.spectrum.craft_using_pedestal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crafted_with_pedestal\",\"conditions\":{}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.save(consumer, SpectrumCommon.locate("craft_using_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:build_fusion_shrine"));
		builder.display(
			new ItemStack(SpectrumItems.ONYX_SHARD.get()),
			Component.translatable("advancements.spectrum.create_onyx_shard.title"),
			Component.translatable("advancements.spectrum.create_onyx_shard.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("created_onyx", SpectrumAdvancementCriteria.FUSION_SHRINE_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.ONYX_SHARD.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_fusion_shrine")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.save(consumer, SpectrumCommon.locate("create_onyx_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:build_basic_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumItems.RADIANCE_STAFF.get()),
			Component.translatable("advancements.spectrum.dark_radiance_staff.title"),
			Component.translatable("advancements.spectrum.dark_radiance_staff.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("toggled_light", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_used_on_block\",\"conditions\":{\"item\":{\"items\":[\"spectrum:radiance_staff\"]},\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":[\"spectrum:persistent_light\"],\"state\":{\"level\":\"1\"}}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_basic_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("dark_radiance_staff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_amaranth_bushel"));
		builder.display(
			new ItemStack(SpectrumItems.SCONE.get()),
			Component.translatable("advancements.spectrum.drink_tea_with_scone.title"),
			Component.translatable("advancements.spectrum.drink_tea_with_scone.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("drank_any_tea_with_scone", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:consumed_paired_food\",\"conditions\":{\"paired_item\":{\"item\":\"spectrum:scone\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.save(consumer, SpectrumCommon.locate("drink_tea_with_scone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_salted_jaramel_trifle_or_tart"));
		builder.display(
			new ItemStack(SpectrumItems.TRIPLE_MEAT_POT_PIE.get()),
			Component.translatable("advancements.spectrum.eat_each_pastry.title"),
			Component.translatable("advancements.spectrum.eat_each_pastry.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("jaramel_tart", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:jaramel_tart\"]}}}"));
		builder.addCriterion("salted_jaramel_tart", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:salted_jaramel_tart\"]}}}"));
		builder.addCriterion("ashen_tart", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:ashen_tart\"]}}}"));
		builder.addCriterion("weeping_tart", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:weeping_tart\"]}}}"));
		builder.addCriterion("whispy_tart", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:whispy_tart\"]}}}"));
		builder.addCriterion("puff_tart", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:puff_tart\"]}}}"));
		builder.addCriterion("jaramel_trifle", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:jaramel_trifle\"]}}}"));
		builder.addCriterion("salted_jaramel_trifle", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:salted_jaramel_trifle\"]}}}"));
		builder.addCriterion("monster_trifle", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:monster_trifle\"]}}}"));
		builder.addCriterion("demon_trifle", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:demon_trifle\"]}}}"));
		builder.addCriterion("honey_pastry", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:honey_pastry\"]}}}"));
		builder.addCriterion("cream_pastry", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:cream_pastry\"]}}}"));
		builder.addCriterion("lucky_roll", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:lucky_roll\"]}}}"));
		builder.addCriterion("scone", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:scone\"]}}}"));
		builder.addCriterion("myceylon_apple_pie", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:myceylon_apple_pie\"]}}}"));
		builder.addCriterion("myceylon_pumpkin_pie", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:myceylon_pumpkin_pie\"]}}}"));
		builder.addCriterion("rabbit_cream_pie", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:rabbit_cream_pie\"]}}}"));
		builder.addCriterion("star_candy", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":\"#spectrum:star_candies\"}}}"));
		builder.addCriterion("enchanted_star_candy", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:consume_item\",\"conditions\":{\"item\":{\"items\":[\"spectrum:enchanted_star_candy\"]}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_salted_jaramel_trifle_or_tart")));
		builder.save(consumer, SpectrumCommon.locate("eat_each_pastry"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:enter_conservatory_remnant"));
		builder.display(
			new ItemStack(SpectrumBlocks.POWDER_CHISELED_PRESERVATION_STONE.get()),
			Component.translatable("advancements.spectrum.enter_color_mixing_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.enter_color_mixing_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("color_mixing_vibe_check_passed", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:preservation_check\",\"conditions\":{\"check_name\":\"enter_color_mixing_puzzle_structure\",\"check_passed\":true}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("enter_color_mixing_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:enter_conservatory_remnant"));
		builder.display(
			new ItemStack(SpectrumBlocks.DIKE_CHISELED_PRESERVATION_STONE.get()),
			Component.translatable("advancements.spectrum.enter_dike_gate_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.enter_dike_gate_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("dike_gate_vibe_check_passed", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:preservation_check\",\"conditions\":{\"check_name\":\"enter_dike_gate_puzzle_structure\",\"check_passed\":true}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("enter_dike_gate_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_radiating_ender"));
		builder.display(
			new ItemStack(SpectrumBlocks.ENDER_GLASS.get()),
			Component.translatable("advancements.spectrum.enter_ender_glass.title"),
			Component.translatable("advancements.spectrum.enter_ender_glass.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("enter_ender_glass", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:enter_block\",\"conditions\":{\"block\":\"spectrum:ender_glass\"}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.save(consumer, SpectrumCommon.locate("enter_ender_glass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:enter_conservatory_remnant"));
		builder.display(
			new ItemStack(Items.BEDROCK),
			Component.translatable("advancements.spectrum.enter_wireless_redstone_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.enter_wireless_redstone_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("wireless_redstone_vibe_check_passed", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:preservation_check\",\"conditions\":{\"check_name\":\"enter_wireless_redstone_puzzle_structure\",\"check_passed\":true}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("enter_wireless_redstone_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:enter_conservatory_remnant"));
		builder.display(
			new ItemStack(Items.DEAD_BUSH),
			Component.translatable("advancements.spectrum.fail_to_glitch_into_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.fail_to_glitch_into_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("yeet", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:preservation_check\",\"conditions\":{\"check_passed\":false}}"));
		builder.save(consumer, SpectrumCommon.locate("fail_to_glitch_into_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:place_pedestal"));
		builder.display(
			new ItemStack(SpectrumItems.PAINTBRUSH.get()),
			Component.translatable("advancements.spectrum.fail_to_take_item_out_of_pedestal.title"),
			Component.translatable("advancements.spectrum.fail_to_take_item_out_of_pedestal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("try_take_out_item_from_pedestal", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.save(consumer, SpectrumCommon.locate("fail_to_take_item_out_of_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_quitoxic_reeds"));
		builder.display(
			new ItemStack(SpectrumBlocks.BOTTOMLESS_BUNDLE.get()),
			Component.translatable("advancements.spectrum.fill_bottomless_bundle.title"),
			Component.translatable("advancements.spectrum.fill_bottomless_bundle.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("fill", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.BOTTOMLESS_BUNDLE.get()).withSubPredicate(SpectrumItemSubPredicateTypes.BOTTOMLESS_STACK, new BottomlessStackPredicate(ItemPredicate.Builder.item().build(), LongRange.exactly(20000L))).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumCommon.locate("fill_bottomless_bundle"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:fill_bottomless_bundle"));
		builder.display(
			new ItemStack(SpectrumBlocks.BOTTOMLESS_BUNDLE.get()),
			Component.translatable("advancements.spectrum.fill_bottomless_bundle_for_real_this_time.title"),
			Component.translatable("advancements.spectrum.fill_bottomless_bundle_for_real_this_time.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("fill", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.BOTTOMLESS_BUNDLE.get()).withSubPredicate(SpectrumItemSubPredicateTypes.BOTTOMLESS_STACK, new BottomlessStackPredicate(ItemPredicate.Builder.item().build(), LongRange.exactly(2000000000L))).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("fill_bottomless_bundle")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumCommon.locate("fill_bottomless_bundle_for_real_this_time"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_mermaids_gem"));
		builder.display(
			new ItemStack(SpectrumItems.LAGOON_ROD.get()),
			Component.translatable("advancements.spectrum.fish_an_entity.title"),
			Component.translatable("advancements.spectrum.fish_an_entity.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("fished_an_entity", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:fishing_rod_hooked\",\"conditions\":{\"fished_entity\":{}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.save(consumer, SpectrumCommon.locate("fish_an_entity"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_pigment"));
		builder.display(
			new ItemStack(SpectrumItems.MOLTEN_ROD.get()),
			Component.translatable("advancements.spectrum.fish_in_lava.title"),
			Component.translatable("advancements.spectrum.fish_in_lava.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("fished_in_lava", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:fishing_rod_hooked\",\"conditions\":{\"fluid\":{\"fluids\":\"#minecraft:lava\"}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("fish_in_lava"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:build_basic_pedestal_structure"));
		builder.display(
			new ItemStack(SpectrumItems.FEROCIOUS_CHESTPLATE.get()),
			Component.translatable("advancements.spectrum.get_hit_while_wearing_full_suit_of_gemstone_armor.title"),
			Component.translatable("advancements.spectrum.get_hit_while_wearing_full_suit_of_gemstone_armor.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("got_hit_while_wearing_full_suit_of_gemstone_armor", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:entity_hurt_player\",\"conditions\":{\"player\":{\"equipment\":{\"head\":{\"items\":[\"spectrum:fetchling_helmet\"]},\"chest\":{\"items\":[\"spectrum:ferocious_chestplate\"]},\"legs\":{\"items\":[\"spectrum:sylph_leggings\"]},\"feet\":{\"items\":[\"spectrum:oread_boots\"]}}}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_basic_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("get_hit_while_wearing_full_suit_of_gemstone_armor"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:spectrum"));
		builder.display(
			new ItemStack(SpectrumBlocks.PRESERVATION_STONE.get()),
			Component.translatable("advancements.spectrum.get_killed_while_out_of_conservatory_bounds.title"),
			Component.translatable("advancements.spectrum.get_killed_while_out_of_conservatory_bounds.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("get_rekt", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.save(consumer, SpectrumCommon.locate("get_killed_while_out_of_conservatory_bounds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_shimmerstone"));
		builder.display(
			new ItemStack(SpectrumBlocks.PRESENT.get()),
			Component.translatable("advancements.spectrum.gift_or_open_present.title"),
			Component.translatable("advancements.spectrum.gift_or_open_present.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("gifted_or_opened_present", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(500));
		builder.save(consumer, SpectrumCommon.locate("gift_or_open_present"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:pluck_resplendent_feather"));
		builder.display(
			new ItemStack(SpectrumItems.PURE_BLOODSTONE.get()),
			Component.translatable("advancements.spectrum.grow_bloodstone_in_crystallarieum.title"),
			Component.translatable("advancements.spectrum.grow_bloodstone_in_crystallarieum.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("fully_grown_bloodstone", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:crystallarieum_growing\",\"conditions\":{\"grown_block\":{\"blocks\":[\"spectrum:bloodstone_cluster\"]}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		builder.save(consumer, SpectrumCommon.locate("grow_bloodstone_in_crystallarieum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:fish_in_lava"));
		builder.display(
			new ItemStack(SpectrumItems.MOLTEN_ROD.get()),
			Component.translatable("advancements.spectrum.hook_entity_with_molten_rod.title"),
			Component.translatable("advancements.spectrum.hook_entity_with_molten_rod.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("hooked_entity_with_molten_rod", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:fishing_rod_hooked\",\"conditions\":{\"rod\":{\"items\":[\"spectrum:molten_rod\"]},\"hooked_entity\":{}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("hook_entity_with_molten_rod"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:spectrum"));
		builder.display(
			new ItemStack(SpectrumBlocks.MEMORY.get()),
			Component.translatable("advancements.spectrum.place_forgotten_memory.title"),
			Component.translatable("advancements.spectrum.place_forgotten_memory.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("place_forgotten_memory", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.save(consumer, SpectrumCommon.locate("place_forgotten_memory"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:tap_titration_barrel"));
		builder.display(
			new ItemStack(SpectrumBlocks.INCANDESCENT_AMALGAM.get()),
			Component.translatable("advancements.spectrum.place_incandescent_amalgam.title"),
			Component.translatable("advancements.spectrum.place_incandescent_amalgam.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("placed_incandescent_amalgam", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:incandescent_amalgam\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		builder.save(consumer, SpectrumCommon.locate("place_incandescent_amalgam"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:solve_dike_gate_conservatory_remnant"));
		builder.display(
			new ItemStack(SpectrumBlocks.MOONSTONE_BLOCK.get()),
			Component.translatable("advancements.spectrum.place_moonstone_in_conservatory_remnants.title"),
			Component.translatable("advancements.spectrum.place_moonstone_in_conservatory_remnants.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("placed_moonstone_in_conservatory_remnants", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_dike_gate_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("place_moonstone_in_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_any_basic_shard"));
		builder.display(
			new ItemStack(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.get()),
			Component.translatable("advancements.spectrum.place_pedestal.title"),
			Component.translatable("advancements.spectrum.place_pedestal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("interacted_with_existing_pedestal", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_used_on_block\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type_specific\":{\"type\":\"player\",\"advancements\":{\"spectrum:create_onyx_shard\":true}}}}],\"location\":[{\"condition\":\"minecraft:location_check\",\"predicate\":{\"block\":{\"blocks\":\"#spectrum:pedestals\"}}}]}}"));
		builder.addCriterion("used_pedestal1", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:pedestal_basic_topaz\"}]}}"));
		builder.addCriterion("used_pedestal2", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:pedestal_basic_amethyst\"}]}}"));
		builder.addCriterion("used_pedestal3", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:pedestal_basic_citrine\"}]}}"));
		builder.addCriterion("used_pedestal4", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:pedestal_all_basic\"}]}}"));
		builder.addCriterion("used_pedestal5", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:pedestal_onyx\"}]}}"));
		builder.addCriterion("used_pedestal6", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:pedestal_moonstone\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("interacted_with_existing_pedestal", "used_pedestal1", "used_pedestal2", "used_pedestal3", "used_pedestal4", "used_pedestal5", "used_pedestal6"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("place_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:remember_kindling"));
		builder.display(
			new ItemStack(SpectrumItems.RESPLENDENT_FEATHER.get()),
			Component.translatable("advancements.spectrum.pluck_resplendent_feather.title"),
			Component.translatable("advancements.spectrum.pluck_resplendent_feather.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("snipped_resplendent_feather", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.RESPLENDENT_FEATHERS).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("remember_kindling")));
		builder.save(consumer, SpectrumCommon.locate("pluck_resplendent_feather"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:break_cracked_dragonbone"));
		builder.display(
			new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.KINDLING)),
			Component.translatable("advancements.spectrum.remember_kindling.title"),
			Component.translatable("advancements.spectrum.remember_kindling.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("remembered_kindling", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:memory_manifesting\",\"conditions\":{\"manifested_entity\":{\"type\":\"spectrum:kindling\"}}}"));
		builder.addCriterion("interacted_with_kindling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/entity_interact/kindling")));
		builder.addCriterion("unlocked_kindling_memories", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/kindling_memory")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("unlocked_kindling_memories"), List.of("remembered_kindling", "interacted_with_kindling"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumCommon.locate("remember_kindling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_all_basic_pigments"));
		builder.display(
			new ItemStack(SpectrumItems.NATURES_STAFF.get()),
			Component.translatable("advancements.spectrum.revive_dead_bush.title"),
			Component.translatable("advancements.spectrum.revive_dead_bush.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("revived_dead_bush", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:natures_staff_conversion\",\"conditions\":{\"source_block\":\"minecraft:dead_bush\"}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		builder.save(consumer, SpectrumCommon.locate("revive_dead_bush"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:enter_color_mixing_conservatory_remnant"));
		builder.display(
			new ItemStack(SpectrumBlocks.PRESERVATION_CHEST.get()),
			Component.translatable("advancements.spectrum.solve_color_mixing_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.solve_color_mixing_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("opened_color_mixing_preservation_chest", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_generates_container_loot\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"location\":{\"feature\":\"#spectrum:conservatory_remnants\"}}}],\"loot_table\":\"spectrum:chests/color_combinations_cmy\"}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_color_mixing_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("solve_color_mixing_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:enter_dike_gate_conservatory_remnant"));
		builder.display(
			new ItemStack(SpectrumBlocks.PRESERVATION_CHEST.get()),
			Component.translatable("advancements.spectrum.solve_dike_gate_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.solve_dike_gate_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("opened_dike_gate_main_preservation_chest", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_generates_container_loot\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"location\":{\"feature\":\"#spectrum:conservatory_remnants\"}}}],\"loot_table\":\"spectrum:chests/ancient_ruins_main\"}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_dike_gate_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("solve_dike_gate_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:enter_wireless_redstone_conservatory_remnant"));
		builder.display(
			new ItemStack(SpectrumBlocks.PRESERVATION_CHEST.get()),
			Component.translatable("advancements.spectrum.solve_wireless_redstone_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.solve_wireless_redstone_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("opened_wireless_redstone_main_preservation_chest", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:player_generates_container_loot\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"location\":{\"feature\":\"#spectrum:conservatory_remnants\"}}}],\"loot_table\":\"spectrum:chests/wireless_redstone_main\"}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_wireless_redstone_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.display(
			new ItemStack(SpectrumBlocks.PEDESTAL_BASIC_AMETHYST.get()),
			Component.translatable("advancements.spectrum.spectrum.title"),
			Component.translatable("advancements.spectrum.spectrum.description"),
			ResourceLocation.parse("spectrum:textures/gui/advancement_background.png"),
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("has_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.addCriterion("has_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("has_nightdew", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NIGHTDEW_SPROUT.get()).build()));
		builder.addCriterion("has_mermaids_gem", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MERMAIDS_GEM.get()).build()));
		builder.addCriterion("has_radiating_ender", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.RADIATING_ENDER.get()).build()));
		builder.addCriterion("found_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		AdvancementRewards.Builder rewards = new AdvancementRewards.Builder();
		rewards.addLootTable(ResourceKey.create(Registries.LOOT_TABLE, SpectrumCommon.locate("advancement_reward/adv_spectrum")));
		builder.rewards(rewards);
		builder.requirements(AdvancementRequirements.anyOf(List.of("has_amethyst_shard", "has_citrine_shard", "has_topaz_shard", "has_nightdew", "has_mermaids_gem", "has_radiating_ender", "found_conservatory_remnant")));
		builder.save(consumer, SpectrumCommon.locate("spectrum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:craft_using_pedestal"));
		builder.display(
			new ItemStack(SpectrumBlocks.UPGRADE_SPEED.get()),
			Component.translatable("advancements.spectrum.start_crafting_time_consuming_pedestal_recipe.title"),
			Component.translatable("advancements.spectrum.start_crafting_time_consuming_pedestal_recipe.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("trying_to_craft_consuming_pedestal_recipe", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:pedestal_recipe_calculated\",\"conditions\":{\"player\":[{\"condition\":\"minecraft:entity_properties\",\"entity\":\"this\",\"predicate\":{\"type_specific\":{\"type\":\"player\",\"advancements\":{\"spectrum:unlocks/upgrades/upgrade_speed\":true}}}}],\"crafting_duration_ticks\":{\"min\":1201}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_using_pedestal")));
		builder.save(consumer, SpectrumCommon.locate("start_crafting_time_consuming_pedestal_recipe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:place_incandescent_amalgam"));
		builder.display(
			new ItemStack(SpectrumBlocks.INCANDESCENT_AMALGAM.get()),
			Component.translatable("advancements.spectrum.survive_drinking_incandescent_amalgam.title"),
			Component.translatable("advancements.spectrum.survive_drinking_incandescent_amalgam.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("survived_drinking_incandescent_amalgam", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		builder.save(consumer, SpectrumCommon.locate("survive_drinking_incandescent_amalgam"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:tap_titration_barrel"));
		builder.display(
			new ItemStack(SpectrumBlocks.TITRATION_BARREL.get()),
			Component.translatable("advancements.spectrum.tap_aged_air.title"),
			Component.translatable("advancements.spectrum.tap_aged_air.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("tapped_titration_barrel", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:titration_barrel_tapping\",\"conditions\":{\"ingredient_count\":{\"max\":0},\"age_ingame_days\":{\"min\":64}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("tap_aged_air"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:tap_titration_barrel"));
		builder.display(
			new ItemStack(SpectrumItems.MERMAIDS_JAM.get()),
			Component.translatable("advancements.spectrum.tap_mermaids_jam.title"),
			Component.translatable("advancements.spectrum.tap_mermaids_jam.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("tapped_mermaids_jam", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:titration_barrel_tapping\",\"conditions\":{\"items\":[{\"items\":\"spectrum:mermaids_jam\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		builder.save(consumer, SpectrumCommon.locate("tap_mermaids_jam"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:tap_titration_barrel"));
		builder.display(
			SpectrumAdvancementGenerator.infusedBeverageStack(SpectrumItems.INFUSED_BEVERAGE.get(), "poisonous_vodka", 14938088),
			Component.translatable("advancements.spectrum.tap_poisonous_vodka.title"),
			Component.translatable("advancements.spectrum.tap_poisonous_vodka.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("tapped_poisonous_vodka", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:titration_barrel_tapping\",\"conditions\":{\"items\":[{\"items\":\"spectrum:infused_beverage\",\"predicates\":{\"spectrum:infused_beverage\":{\"variant\":\"poisonous_vodka\"}}}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		builder.save(consumer, SpectrumCommon.locate("tap_poisonous_vodka"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:tap_titration_barrel"));
		builder.display(
			new ItemStack(SpectrumItems.PURE_ALCOHOL.get()),
			Component.translatable("advancements.spectrum.tap_pure_alcohol.title"),
			Component.translatable("advancements.spectrum.tap_pure_alcohol.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("tapped_fermentation_barrel", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:titration_barrel_tapping\",\"conditions\":{\"items\":[{\"items\":\"spectrum:pure_alcohol\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		builder.save(consumer, SpectrumCommon.locate("tap_pure_alcohol"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:tap_titration_barrel"));
		builder.display(
			new ItemStack(SpectrumItems.SUSPICIOUS_BREW.get()),
			Component.translatable("advancements.spectrum.tap_suspicious_brew.title"),
			Component.translatable("advancements.spectrum.tap_suspicious_brew.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("tapped_suspicious_brew", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:titration_barrel_tapping\",\"conditions\":{\"items\":[{\"items\":\"spectrum:suspicious_brew\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		builder.save(consumer, SpectrumCommon.locate("tap_suspicious_brew"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_pigment"));
		builder.display(
			new ItemStack(SpectrumBlocks.TITRATION_BARREL.get()),
			Component.translatable("advancements.spectrum.tap_titration_barrel.title"),
			Component.translatable("advancements.spectrum.tap_titration_barrel.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("tapped_titration_barrel", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"spectrum:titration_barrel_tapping\",\"ingredient_count\":{\"min\":1}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("tap_titration_barrel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_vegetal"));
		builder.display(
			new ItemStack(Items.GLISTERING_MELON_SLICE),
			Component.translatable("advancements.spectrum.use_glistering_melon_seeds.title"),
			Component.translatable("advancements.spectrum.use_glistering_melon_seeds.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("planted_glistering_melon_seeds", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:placed_block\",\"conditions\":{\"location\":[{\"condition\":\"minecraft:block_state_property\",\"block\":\"spectrum:glistering_melon_stem\"}]}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.save(consumer, SpectrumCommon.locate("use_glistering_melon_seeds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(AdvancementSubProvider.createPlaceholder("spectrum:collect_quitoxic_reeds"));
		builder.display(
			SpectrumAdvancementGenerator.enchantedStack(registries, SpectrumItems.OBLIVION_PICKAXE.get(), Enchantments.EFFICIENCY, 1),
			Component.translatable("advancements.spectrum.use_oblivion_pickaxe_with_efficiency.title"),
			Component.translatable("advancements.spectrum.use_oblivion_pickaxe_with_efficiency.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("used_oblivion_pickaxe_with_efficiency", SpectrumAdvancementProvider.decode(Criterion.CODEC, registries, "{\"trigger\":\"minecraft:item_durability_changed\",\"conditions\":{\"item\":{\"items\":\"spectrum:oblivion_pickaxe\",\"predicates\":{\"enchantments\":[{\"enchantments\":\"minecraft:efficiency\"}]}}}}"));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.save(consumer, SpectrumCommon.locate("use_oblivion_pickaxe_with_efficiency"), helper);
		
	}
	
}
