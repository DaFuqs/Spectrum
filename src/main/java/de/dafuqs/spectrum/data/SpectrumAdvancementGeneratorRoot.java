package de.dafuqs.spectrum.data;

import net.minecraft.network.chat.Component;

import de.dafuqs.revelationary.advancement_criteria.*;
import de.dafuqs.revelationary.api.advancements.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.predicate.item.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Blocks;
import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.progression.*;
import de.dafuqs.spectrum.progression.advancement.*;
import de.dafuqs.spectrum.recipe.potion_workshop.PotionMod;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.advancements.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import de.dafuqs.spectrum.blocks.decoration.PersistentLightBlock;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorRoot {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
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
		AdvancementHolder spectrum = builder.save(consumer, SpectrumCommon.locate("spectrum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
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
		builder.addCriterion("broken_cracked_dragonbone", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.empty(),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.CRACKED_DRAGONBONE.get()))
			).build()))
		)));
		builder.addCriterion("has_dragonbone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.DRAGONBONE.get(), SpectrumBlocks.CRACKED_DRAGONBONE.get(), SpectrumItems.DRAGONBONE_CHUNK.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("broken_cracked_dragonbone", "has_dragonbone"), List.of("gotten_previous"))));
		AdvancementHolder breakCrackedDragonbone = builder.save(consumer, SpectrumCommon.locate("break_cracked_dragonbone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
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
		AdvancementHolder collectAnyBasicShard = builder.save(consumer, SpectrumCommon.locate("collect_any_basic_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAnyBasicShard);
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
		builder.addCriterion("broken_gemstone_ore", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumCommon.locate("collect_any_basic_shard"), true).build())
				.build())),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlockTags.GEMSTONE_ORES))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		AdvancementHolder breakGemstoneOre = builder.save(consumer, SpectrumCommon.locate("break_gemstone_ore"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAnyBasicShard);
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
		AdvancementHolder collectAllBasicShards = builder.save(consumer, SpectrumCommon.locate("collect_all_basic_shards"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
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
		AdvancementHolder collectMermaidsGem = builder.save(consumer, SpectrumCommon.locate("collect_mermaids_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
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
		AdvancementHolder collectNightdew = builder.save(consumer, SpectrumCommon.locate("collect_nightdew"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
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
		AdvancementHolder collectRadiatingEnder = builder.save(consumer, SpectrumCommon.locate("collect_radiating_ender"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectRadiatingEnder);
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
		builder.addCriterion("enter_ender_glass", CriteriaTriggers.ENTER_BLOCK.createCriterion(new EnterBlockTrigger.TriggerInstance(Optional.empty(), Optional.of(SpectrumBlocks.ENDER_GLASS.get().builtInRegistryHolder()), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		AdvancementHolder enterEnderGlass = builder.save(consumer, SpectrumCommon.locate("enter_ender_glass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMermaidsGem);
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
		builder.addCriterion("fished_an_entity", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().build())), Optional.empty(), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder fishAnEntity = builder.save(consumer, SpectrumCommon.locate("fish_an_entity"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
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
		AdvancementHolder getKilledWhileOutOfConservatoryBounds = builder.save(consumer, SpectrumCommon.locate("get_killed_while_out_of_conservatory_bounds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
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
		AdvancementHolder placeForgottenMemory = builder.save(consumer, SpectrumCommon.locate("place_forgotten_memory"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAnyBasicShard);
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
		builder.addCriterion("interacted_with_existing_pedestal", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumCommon.locate("create_onyx_shard"), true).build()).build())),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlockTags.PEDESTALS))).build()))
		)));
		builder.addCriterion("used_pedestal1", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.get()))).build())))));
		builder.addCriterion("used_pedestal2", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_BASIC_AMETHYST.get()))).build())))));
		builder.addCriterion("used_pedestal3", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_BASIC_CITRINE.get()))).build())))));
		builder.addCriterion("used_pedestal4", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_ALL_BASIC.get()))).build())))));
		builder.addCriterion("used_pedestal5", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_ONYX.get()))).build())))));
		builder.addCriterion("used_pedestal6", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_MOONSTONE.get()))).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("interacted_with_existing_pedestal", "used_pedestal1", "used_pedestal2", "used_pedestal3", "used_pedestal4", "used_pedestal5", "used_pedestal6"), List.of("gotten_previous"))));
		AdvancementHolder placePedestal = builder.save(consumer, SpectrumCommon.locate("place_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(placePedestal);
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
		AdvancementHolder collectGemstonePowder = builder.save(consumer, SpectrumCommon.locate("collect_gemstone_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(placePedestal);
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
		builder.addCriterion("craft", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.empty(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		AdvancementHolder craftUsingPedestal = builder.save(consumer, SpectrumCommon.locate("craft_using_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftUsingPedestal);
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
		AdvancementHolder collectShimmerstone = builder.save(consumer, SpectrumCommon.locate("collect_shimmerstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectShimmerstone);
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
		builder.addCriterion("craft", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.BOTTLE_OF_FADING.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder craftBottleOfFading = builder.save(consumer, SpectrumCommon.locate("craft_bottle_of_fading"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftBottleOfFading);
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
		AdvancementHolder collectVegetal = builder.save(consumer, SpectrumCommon.locate("collect_vegetal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectVegetal);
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
		AdvancementHolder collectAmaranth = builder.save(consumer, SpectrumCommon.locate("collect_amaranth"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAmaranth);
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
		AdvancementHolder collectAmaranthBushel = builder.save(consumer, SpectrumCommon.locate("collect_amaranth_bushel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftUsingPedestal);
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
		builder.addCriterion("interact_with_existing_pedestal", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumCommon.locate("craft_using_pedestal"), true).build()).build())),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_ALL_BASIC.get(), SpectrumBlocks.PEDESTAL_ONYX.get(), SpectrumBlocks.PEDESTAL_MOONSTONE.get()))).build()))
		)));
		builder.addCriterion("craft_pedestal", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.PEDESTAL_ALL_BASIC.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_using_pedestal")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("craft_pedestal", "interact_with_existing_pedestal"), List.of("gotten_previous"))));
		AdvancementHolder craftCmyPedestal = builder.save(consumer, SpectrumCommon.locate("craft_cmy_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftCmyPedestal);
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
		AdvancementHolder buildBasicPedestalStructure = builder.save(consumer, SpectrumCommon.locate("build_basic_pedestal_structure"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftCmyPedestal);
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
		AdvancementHolder collectQuitoxicReeds = builder.save(consumer, SpectrumCommon.locate("collect_quitoxic_reeds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectQuitoxicReeds);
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
		builder.addCriterion("brewed_potion", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION).build(), ItemPredicate.Builder.item().build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, PotionMod.PotionFlags.Conditions.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder brewPotionInPotionWorkshop = builder.save(consumer, SpectrumCommon.locate("brew_potion_in_potion_workshop"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectVegetal);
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
		builder.addCriterion("craft", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItemTags.COLORED_SAPLINGS).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		AdvancementHolder craftColoredSapling = builder.save(consumer, SpectrumCommon.locate("craft_colored_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftColoredSapling);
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
		AdvancementHolder collectPigment = builder.save(consumer, SpectrumCommon.locate("collect_pigment"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPigment);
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
		AdvancementHolder collectAllBasicPigments = builder.save(consumer, SpectrumCommon.locate("collect_all_basic_pigments"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPigment);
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
		AdvancementHolder collectAllBasicPigmentsBesidesBrown = builder.save(consumer, SpectrumCommon.locate("collect_all_basic_pigments_besides_brown"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAllBasicPigmentsBesidesBrown);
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
		AdvancementHolder buildFusionShrine = builder.save(consumer, SpectrumCommon.locate("build_fusion_shrine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPigment);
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
		AdvancementHolder collectFourLeafClover = builder.save(consumer, SpectrumCommon.locate("collect_four_leaf_clover"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAllBasicPigments);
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
		AdvancementHolder collectStarFragment = builder.save(consumer, SpectrumCommon.locate("collect_star_fragment"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStarFragment);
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
		AdvancementHolder catchShootingStar = builder.save(consumer, SpectrumCommon.locate("catch_shooting_star"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStarFragment);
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
		AdvancementHolder collectAllShootingStarVariants = builder.save(consumer, SpectrumCommon.locate("collect_all_shooting_star_variants"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPigment);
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
		builder.addCriterion("colored_grass", SpectrumAdvancementCriteria.BLOCK_COLORED.createCriterion(new BlockColoredCriterion.Conditions(
			Optional.empty(),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlockTags.COLORED_GRASS_BLOCKS))
			).build()))
		)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder colorGrass = builder.save(consumer, SpectrumCommon.locate("color_grass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAmaranthBushel);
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
		builder.addCriterion("crafted_salty_pastry", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.SALTED_JARAMEL_TRIFLE.get(), SpectrumItems.SALTED_JARAMEL_TART.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		AdvancementHolder craftSaltedJaramelTrifleOrTart = builder.save(consumer, SpectrumCommon.locate("craft_salted_jaramel_trifle_or_tart"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAmaranthBushel);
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
		builder.addCriterion("crafted_star_candy_variant", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.SUGARY_STAR_CANDY.get(), SpectrumItems.GLEAMING_STAR_CANDY.get(), SpectrumItems.ENCHANTED_STAR_CANDY.get(), SpectrumItems.MAGNIFICENT_STAR_CANDY.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		AdvancementHolder craftStarCandyVariant = builder.save(consumer, SpectrumCommon.locate("craft_star_candy_variant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftStarCandyVariant);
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
		builder.addCriterion("crafted_magnificent_star_candy", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.MAGNIFICENT_STAR_CANDY.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_star_candy_variant")));
		AdvancementHolder craftMagnificentStarCandy = builder.save(consumer, SpectrumCommon.locate("craft_magnificent_star_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftMagnificentStarCandy);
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
		AdvancementHolder consumeAllStarCandyVariants = builder.save(consumer, SpectrumCommon.locate("consume_all_star_candy_variants"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftStarCandyVariant);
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
		builder.addCriterion("crafted_sugary_star_candy", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.SUGARY_STAR_CANDY.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_star_candy_variant")));
		AdvancementHolder craftSugaryStarCandy = builder.save(consumer, SpectrumCommon.locate("craft_sugary_star_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildFusionShrine);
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
		AdvancementHolder createOnyxShard = builder.save(consumer, SpectrumCommon.locate("create_onyx_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createOnyxShard);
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
		builder.addCriterion("interact_with_existing_pedestal", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumCommon.locate("create_onyx_shard"), true).build()).build())),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PEDESTAL_ONYX.get(), SpectrumBlocks.PEDESTAL_MOONSTONE.get()))).build()))
		)));
		builder.addCriterion("craft_pedestal", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.PEDESTAL_ONYX.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("craft_pedestal", "interact_with_existing_pedestal"), List.of("gotten_previous"))));
		AdvancementHolder craftOnyxPedestal = builder.save(consumer, SpectrumCommon.locate("craft_onyx_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildBasicPedestalStructure);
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
		builder.addCriterion("toggled_light", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(AllOfCondition.allOf(
			LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.PERSISTENT_LIGHT.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(PersistentLightBlock.LEVEL, 1)))),
			MatchTool.toolMatches(ItemPredicate.Builder.item().of(SpectrumItems.RADIANCE_STAFF.get()))
		).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_basic_pedestal_structure")));
		AdvancementHolder darkRadianceStaff = builder.save(consumer, SpectrumCommon.locate("dark_radiance_staff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAmaranthBushel);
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
		builder.addCriterion("drank_any_tea_with_scone", SpectrumAdvancementCriteria.COMSUMED_PAIRED_FOOD.createCriterion(new ConsumedPairedFoodCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build(), ItemPredicate.Builder.item().of(SpectrumItems.SCONE.get()).build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		AdvancementHolder drinkTeaWithScone = builder.save(consumer, SpectrumCommon.locate("drink_tea_with_scone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftSaltedJaramelTrifleOrTart);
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
		builder.addCriterion("jaramel_tart", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.JARAMEL_TART.get()));
		builder.addCriterion("salted_jaramel_tart", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.SALTED_JARAMEL_TART.get()));
		builder.addCriterion("ashen_tart", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.ASHEN_TART.get()));
		builder.addCriterion("weeping_tart", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.WEEPING_TART.get()));
		builder.addCriterion("whispy_tart", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.WHISPY_TART.get()));
		builder.addCriterion("puff_tart", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.PUFF_TART.get()));
		builder.addCriterion("jaramel_trifle", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.JARAMEL_TRIFLE.get()));
		builder.addCriterion("salted_jaramel_trifle", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.SALTED_JARAMEL_TRIFLE.get()));
		builder.addCriterion("monster_trifle", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MONSTER_TRIFLE.get()));
		builder.addCriterion("demon_trifle", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.DEMON_TRIFLE.get()));
		builder.addCriterion("honey_pastry", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.HONEY_PASTRY.get()));
		builder.addCriterion("cream_pastry", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.CREAM_PASTRY.get()));
		builder.addCriterion("lucky_roll", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.LUCKY_ROLL.get()));
		builder.addCriterion("scone", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.SCONE.get()));
		builder.addCriterion("myceylon_apple_pie", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MYCEYLON_APPLE_PIE.get()));
		builder.addCriterion("myceylon_pumpkin_pie", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.MYCEYLON_PUMPKIN_PIE.get()));
		builder.addCriterion("rabbit_cream_pie", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.RABBIT_CREAM_PIE.get()));
		builder.addCriterion("star_candy", ConsumeItemTrigger.TriggerInstance.usedItem(ItemPredicate.Builder.item().of(SpectrumItemTags.STAR_CANDIES)));
		builder.addCriterion("enchanted_star_candy", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.ENCHANTED_STAR_CANDY.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_salted_jaramel_trifle_or_tart")));
		AdvancementHolder eatEachPastry = builder.save(consumer, SpectrumCommon.locate("eat_each_pastry"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(placePedestal);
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
		AdvancementHolder failToTakeItemOutOfPedestal = builder.save(consumer, SpectrumCommon.locate("fail_to_take_item_out_of_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectQuitoxicReeds);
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
		AdvancementHolder fillBottomlessBundle = builder.save(consumer, SpectrumCommon.locate("fill_bottomless_bundle"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(fillBottomlessBundle);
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
		AdvancementHolder fillBottomlessBundleForRealThisTime = builder.save(consumer, SpectrumCommon.locate("fill_bottomless_bundle_for_real_this_time"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPigment);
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
		builder.addCriterion("fished_in_lava", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(FluidPredicate.Builder.fluid().of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(FluidTags.LAVA)).build()))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder fishInLava = builder.save(consumer, SpectrumCommon.locate("fish_in_lava"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildBasicPedestalStructure);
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
		builder.addCriterion("got_hit_while_wearing_full_suit_of_gemstone_armor", CriteriaTriggers.ENTITY_HURT_PLAYER.createCriterion(new EntityHurtPlayerTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().equipment(EntityEquipmentPredicate.Builder.equipment()
			.head(ItemPredicate.Builder.item().of(SpectrumItems.FETCHLING_HELMET.get()))
			.chest(ItemPredicate.Builder.item().of(SpectrumItems.FEROCIOUS_CHESTPLATE.get()))
			.legs(ItemPredicate.Builder.item().of(SpectrumItems.SYLPH_LEGGINGS.get()))
			.feet(ItemPredicate.Builder.item().of(SpectrumItems.OREAD_BOOTS.get()))
			.build()).build())), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_basic_pedestal_structure")));
		AdvancementHolder getHitWhileWearingFullSuitOfGemstoneArmor = builder.save(consumer, SpectrumCommon.locate("get_hit_while_wearing_full_suit_of_gemstone_armor"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectShimmerstone);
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
		AdvancementHolder giftOrOpenPresent = builder.save(consumer, SpectrumCommon.locate("gift_or_open_present"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(fishInLava);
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
		builder.addCriterion("hooked_entity_with_molten_rod", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.MOLTEN_ROD.get()).build()), Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().build())), Optional.empty(), Optional.empty(), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder hookEntityWithMoltenRod = builder.save(consumer, SpectrumCommon.locate("hook_entity_with_molten_rod"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(breakCrackedDragonbone);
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
		builder.addCriterion("remembered_kindling", SpectrumAdvancementCriteria.MEMORY_MANIFESTING.createCriterion(new MemoryManifestingCriterion.Conditions(Optional.empty(), EntityPredicate.wrap(EntityPredicate.Builder.entity().of(SpectrumEntityTypes.KINDLING.get()).build()))));
		builder.addCriterion("interacted_with_kindling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/entity_interact/kindling")));
		builder.addCriterion("unlocked_kindling_memories", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/kindling_memory")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("unlocked_kindling_memories"), List.of("remembered_kindling", "interacted_with_kindling"), List.of("gotten_previous"))));
		AdvancementHolder rememberKindling = builder.save(consumer, SpectrumCommon.locate("remember_kindling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(rememberKindling);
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
		AdvancementHolder ascendKindling = builder.save(consumer, SpectrumCommon.locate("ascend_kindling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(rememberKindling);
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
		AdvancementHolder pluckResplendentFeather = builder.save(consumer, SpectrumCommon.locate("pluck_resplendent_feather"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(pluckResplendentFeather);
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
		builder.addCriterion("fully_grown_bloodstone", SpectrumAdvancementCriteria.CRYSTALLARIEUM_GROWING.createCriterion(new CrystallarieumGrownCriterion.Conditions(Optional.empty(), BlockPredicate.Builder.block().of(SpectrumBlocks.BLOODSTONE_CLUSTER.get()).build(), ItemPredicate.Builder.item().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		AdvancementHolder growBloodstoneInCrystallarieum = builder.save(consumer, SpectrumCommon.locate("grow_bloodstone_in_crystallarieum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAllBasicPigments);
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
		builder.addCriterion("revived_dead_bush", SpectrumAdvancementCriteria.NATURES_STAFF_CONVERSION.createCriterion(new NaturesStaffConversionCriterion.Conditions(Optional.empty(), Optional.of(Blocks.DEAD_BUSH), new StatePropertiesPredicate(List.of()), Optional.empty(), new StatePropertiesPredicate(List.of()))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		AdvancementHolder reviveDeadBush = builder.save(consumer, SpectrumCommon.locate("revive_dead_bush"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrum);
		builder.display(
			new ItemStack(SpectrumBlocks.PRESERVATION_STONE.get()),
			Component.translatable("advancements.spectrum.enter_conservatory_remnant.title"),
			Component.translatable("advancements.spectrum.enter_conservatory_remnant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("in_conservatory", CriteriaTriggers.LOCATION.createCriterion(new PlayerTrigger.TriggerInstance(
			Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity()
				.located(LocationPredicate.Builder.location().setStructures(registries.lookupOrThrow(Registries.STRUCTURE).getOrThrow(SpectrumStructureTags.CONSERVATORY_REMNANTS)))
				.build()))
		)));
		AdvancementHolder enterConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("enter_conservatory_remnant"), helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterConservatoryRemnant);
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
		builder.addCriterion("color_mixing_vibe_check_passed", SpectrumAdvancementCriteria.PRESERVATION_CHECK.createCriterion(new PreservationCheckCriterion.Conditions(Optional.empty(), Optional.of("enter_color_mixing_puzzle_structure"), Optional.of(true))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		AdvancementHolder enterColorMixingConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("enter_color_mixing_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterConservatoryRemnant);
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
		builder.addCriterion("dike_gate_vibe_check_passed", SpectrumAdvancementCriteria.PRESERVATION_CHECK.createCriterion(new PreservationCheckCriterion.Conditions(Optional.empty(), Optional.of("enter_dike_gate_puzzle_structure"), Optional.of(true))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		AdvancementHolder enterDikeGateConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("enter_dike_gate_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterConservatoryRemnant);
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
		builder.addCriterion("wireless_redstone_vibe_check_passed", SpectrumAdvancementCriteria.PRESERVATION_CHECK.createCriterion(new PreservationCheckCriterion.Conditions(Optional.empty(), Optional.of("enter_wireless_redstone_puzzle_structure"), Optional.of(true))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		AdvancementHolder enterWirelessRedstoneConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("enter_wireless_redstone_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterConservatoryRemnant);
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
		builder.addCriterion("yeet", SpectrumAdvancementCriteria.PRESERVATION_CHECK.createCriterion(new PreservationCheckCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.of(false))));
		AdvancementHolder failToGlitchIntoConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("fail_to_glitch_into_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterColorMixingConservatoryRemnant);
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
		builder.addCriterion("opened_color_mixing_preservation_chest", CriteriaTriggers.GENERATE_LOOT.createCriterion(new LootTableTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.location().setStructures(registries.lookupOrThrow(Registries.STRUCTURE).getOrThrow(SpectrumStructureTags.CONSERVATORY_REMNANTS))).build())), ResourceKey.create(Registries.LOOT_TABLE, SpectrumCommon.locate("chests/color_combinations_cmy")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_color_mixing_conservatory_remnant")));
		AdvancementHolder solveColorMixingConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("solve_color_mixing_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterDikeGateConservatoryRemnant);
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
		builder.addCriterion("opened_dike_gate_main_preservation_chest", CriteriaTriggers.GENERATE_LOOT.createCriterion(new LootTableTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.location().setStructures(registries.lookupOrThrow(Registries.STRUCTURE).getOrThrow(SpectrumStructureTags.CONSERVATORY_REMNANTS))).build())), ResourceKey.create(Registries.LOOT_TABLE, SpectrumCommon.locate("chests/ancient_ruins_main")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_dike_gate_conservatory_remnant")));
		AdvancementHolder solveDikeGateConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("solve_dike_gate_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(solveDikeGateConservatoryRemnant);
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
		AdvancementHolder placeMoonstoneInConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("place_moonstone_in_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterWirelessRedstoneConservatoryRemnant);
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
		builder.addCriterion("opened_wireless_redstone_main_preservation_chest", CriteriaTriggers.GENERATE_LOOT.createCriterion(new LootTableTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.location().setStructures(registries.lookupOrThrow(Registries.STRUCTURE).getOrThrow(SpectrumStructureTags.CONSERVATORY_REMNANTS))).build())), ResourceKey.create(Registries.LOOT_TABLE, SpectrumCommon.locate("chests/wireless_redstone_main")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_wireless_redstone_conservatory_remnant")));
		AdvancementHolder solveWirelessRedstoneConservatoryRemnant = builder.save(consumer, SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftUsingPedestal);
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
		builder.addCriterion("trying_to_craft_consuming_pedestal_recipe", SpectrumAdvancementCriteria.PEDESTAL_RECIPE_CALCULATED.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumCommon.locate("unlocks/upgrades/upgrade_speed"), true).build()).build())), Optional.empty(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(1201))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_using_pedestal")));
		AdvancementHolder startCraftingTimeConsumingPedestalRecipe = builder.save(consumer, SpectrumCommon.locate("start_crafting_time_consuming_pedestal_recipe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectPigment);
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
		builder.addCriterion("tapped_titration_barrel", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(1))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder tapTitrationBarrel = builder.save(consumer, SpectrumCommon.locate("tap_titration_barrel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(tapTitrationBarrel);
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
		builder.addCriterion("placed_incandescent_amalgam", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.INCANDESCENT_AMALGAM.get()))).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		AdvancementHolder placeIncandescentAmalgam = builder.save(consumer, SpectrumCommon.locate("place_incandescent_amalgam"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(placeIncandescentAmalgam);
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
		AdvancementHolder surviveDrinkingIncandescentAmalgam = builder.save(consumer, SpectrumCommon.locate("survive_drinking_incandescent_amalgam"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(tapTitrationBarrel);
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
		builder.addCriterion("tapped_titration_barrel", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(), MinMaxBounds.Ints.atLeast(64), MinMaxBounds.Ints.atMost(0))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder tapAgedAir = builder.save(consumer, SpectrumCommon.locate("tap_aged_air"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(tapTitrationBarrel);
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
		builder.addCriterion("tapped_mermaids_jam", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.MERMAIDS_JAM.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		AdvancementHolder tapMermaidsJam = builder.save(consumer, SpectrumCommon.locate("tap_mermaids_jam"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(tapTitrationBarrel);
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
		builder.addCriterion("tapped_poisonous_vodka", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.INFUSED_BEVERAGE.get()).withSubPredicate(SpectrumItemSubPredicateTypes.INFUSED_BEVERAGE, new InfusedBeveragePredicate(Optional.of("poisonous_vodka"))).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		AdvancementHolder tapPoisonousVodka = builder.save(consumer, SpectrumCommon.locate("tap_poisonous_vodka"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(tapTitrationBarrel);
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
		builder.addCriterion("tapped_fermentation_barrel", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.PURE_ALCOHOL.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		AdvancementHolder tapPureAlcohol = builder.save(consumer, SpectrumCommon.locate("tap_pure_alcohol"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(tapTitrationBarrel);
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
		builder.addCriterion("tapped_suspicious_brew", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.SUSPICIOUS_BREW.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("tap_titration_barrel")));
		AdvancementHolder tapSuspiciousBrew = builder.save(consumer, SpectrumCommon.locate("tap_suspicious_brew"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectVegetal);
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
		builder.addCriterion("planted_glistering_melon_seeds", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.GLISTERING_MELON_STEM.get()))).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		AdvancementHolder useGlisteringMelonSeeds = builder.save(consumer, SpectrumCommon.locate("use_glistering_melon_seeds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectQuitoxicReeds);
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
		builder.addCriterion("used_oblivion_pickaxe_with_efficiency", CriteriaTriggers.ITEM_DURABILITY_CHANGED.createCriterion(new ItemDurabilityTrigger.TriggerInstance(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.OBLIVION_PICKAXE.get()).withSubPredicate(ItemSubPredicates.ENCHANTMENTS, ItemEnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY), MinMaxBounds.Ints.atLeast(1))))).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder useOblivionPickaxeWithEfficiency = builder.save(consumer, SpectrumCommon.locate("use_oblivion_pickaxe_with_efficiency"), helper);
		
	}
	
}
