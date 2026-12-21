package de.dafuqs.spectrum.data;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.effect.MobEffects;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.api.predicate.item.*;
import de.dafuqs.spectrum.blocks.decay.DecayBlock;
import de.dafuqs.spectrum.components.WithMilkComponent;
import de.dafuqs.spectrum.recipe.potion_workshop.PotionMod;

import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.progression.advancement.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.advancements.*;
import net.minecraft.nbt.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.core.component.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import de.dafuqs.spectrum.blocks.jade_vines.JadeVinePlantBlock;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorMidgame {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("backwards_compat_proxy", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MOONSTONE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_MOONSTONE_SHARD, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.display(
			new ItemStack(SpectrumBlocks.PEDESTAL_ONYX.get()),
			Component.translatable("advancements.spectrum.spectrum_midgame.title"),
			Component.translatable("advancements.spectrum.spectrum_midgame.description"),
			ResourceLocation.parse("spectrum:textures/gui/advancement_background_midgame.png"),
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("get_pedestal_all_basic", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_ONYX_PEDESTAL));
		AdvancementHolder spectrumMidgame = builder.save(consumer, SpectrumAdvancements.MIDGAME, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumMidgame);
		builder.display(
			new ItemStack(SpectrumBlocks.POTION_WORKSHOP.get()),
			Component.translatable("advancements.spectrum.brew_potion_in_potion_workshop_using_complex_reagent.title"),
			Component.translatable("advancements.spectrum.brew_potion_in_potion_workshop_using_complex_reagent.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("brewed_potion", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION).build(), ItemPredicate.Builder.item().of(SpectrumItemTags.REAGENT_COMPLEX).build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, PotionMod.PotionFlags.Conditions.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME));
		AdvancementHolder brewPotionInPotionWorkshopUsingComplexReagent = builder.save(consumer, SpectrumAdvancements.MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(brewPotionInPotionWorkshopUsingComplexReagent);
		builder.display(
			SpectrumAdvancementGenerator.potionStack(Items.POTION, 65535),
			Component.translatable("advancements.spectrum.brew_lasting_potion_in_potion_workshop.title"),
			Component.translatable("advancements.spectrum.brew_lasting_potion_in_potion_workshop.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("brewed_lasting_potion_in_potion_workshop", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION).build(), ItemPredicate.Builder.item().build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(24000), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, PotionMod.PotionFlags.Conditions.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_BREW_LASTING_POTION_IN_POTION_WORKSHOP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(brewPotionInPotionWorkshopUsingComplexReagent);
		builder.display(
			new ItemStack(Items.GLASS_BOTTLE),
			Component.translatable("advancements.spectrum.brew_no_potion_in_potion_workshop.title"),
			Component.translatable("advancements.spectrum.brew_no_potion_in_potion_workshop.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("brewed_potion", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build(), ItemPredicate.Builder.item().build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.atMost(0), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, PotionMod.PotionFlags.Conditions.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_BREW_NO_POTION_IN_POTION_WORKSHOP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(brewPotionInPotionWorkshopUsingComplexReagent);
		builder.display(
			SpectrumAdvancementGenerator.potionStack(Items.POTION, 10203312),
			Component.translatable("advancements.spectrum.brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop.title"),
			Component.translatable("advancements.spectrum.brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build(), ItemPredicate.Builder.item().build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, new PotionMod.PotionFlags.Conditions(new PotionMod.PotionFlags(false, false, false, false, true, true, false, false, false, List.of(), Optional.empty())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_BREW_POTION_WITH_BENEFICIAL_AND_HARMFUL_REAGENTS_IN_POTION_WORKSHOP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(brewPotionInPotionWorkshopUsingComplexReagent);
		builder.display(
			SpectrumAdvancementGenerator.potionStack(Items.POTION, 16711935),
			Component.translatable("advancements.spectrum.brew_potion_with_four_effects_in_potion_workshop.title"),
			Component.translatable("advancements.spectrum.brew_potion_with_four_effects_in_potion_workshop.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("brewed_potion_with_four_effects_in_potion_workshop", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION).build(), ItemPredicate.Builder.item().build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(4), PotionMod.PotionFlags.Conditions.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_BREW_POTION_WITH_FOUR_EFFECTS_IN_POTION_WORKSHOP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(brewPotionInPotionWorkshopUsingComplexReagent);
		builder.display(
			SpectrumAdvancementGenerator.potionStack(Items.POTION, 16776960),
			Component.translatable("advancements.spectrum.brew_powerful_potion_in_potion_workshop.title"),
			Component.translatable("advancements.spectrum.brew_powerful_potion_in_potion_workshop.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("brewed_level_four_potion_in_potion_workshop", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION).build(), ItemPredicate.Builder.item().build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(3), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, PotionMod.PotionFlags.Conditions.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT));
		AdvancementHolder brewPowerfulPotionInPotionWorkshop = builder.save(consumer, SpectrumAdvancements.MIDGAME_BREW_POWERFUL_POTION_IN_POTION_WORKSHOP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumMidgame);
		builder.display(
			new ItemStack(SpectrumBlocks.CHISELED_POLISHED_BASALT.get()),
			Component.translatable("advancements.spectrum.build_advanced_pedestal_structure.title"),
			Component.translatable("advancements.spectrum.build_advanced_pedestal_structure.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("built_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_ADVANCED))));
		builder.addCriterion("built_complex_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.PEDESTAL_COMPLEX))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.requirements(new AdvancementRequirements(List.of(List.of("built_structure", "built_complex_structure"), List.of("gotten_previous"))));
		AdvancementHolder buildAdvancedPedestalStructure = builder.save(consumer, SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildAdvancedPedestalStructure);
		builder.display(
			new ItemStack(SpectrumItems.STRATINE_FRAGMENTS.get()),
			Component.translatable("advancements.spectrum.collect_stratine.title"),
			Component.translatable("advancements.spectrum.collect_stratine.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_stratine", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.STRATINE_ORE.get(), SpectrumItems.STRATINE_FRAGMENTS.get(), SpectrumItems.STRATINE_GEM.get(), SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		AdvancementHolder collectStratine = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_STRATINE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStratine);
		builder.display(
			new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAT)),
			Component.translatable("advancements.spectrum.become_enlightened.title"),
			Component.translatable("advancements.spectrum.become_enlightened.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("confirmed", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_BECOME_ENLIGHTENED, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStratine);
		builder.display(
			new ItemStack(SpectrumBlocks.STRATINE_FLOATBLOCK.get()),
			Component.translatable("advancements.spectrum.carry_too_many_heavy_gravity_blocks.title"),
			Component.translatable("advancements.spectrum.carry_too_many_heavy_gravity_blocks.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("gravity", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		builder.rewards(new AdvancementRewards.Builder().addExperience(50));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CARRY_TOO_MANY_HEAVY_GRAVITY_BLOCKS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStratine);
		builder.display(
			new ItemStack(SpectrumItems.BOTTLE_OF_FAILING.get()),
			Component.translatable("advancements.spectrum.craft_bottle_of_failing.title"),
			Component.translatable("advancements.spectrum.craft_bottle_of_failing.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.BOTTLE_OF_FAILING.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		AdvancementHolder craftBottleOfFailing = builder.save(consumer, SpectrumAdvancements.CRAFT_BOTTLE_OF_FAILING, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftBottleOfFailing);
		builder.display(
			new ItemStack(SpectrumItems.NEOLITH.get()),
			Component.translatable("advancements.spectrum.collect_neolith.title"),
			Component.translatable("advancements.spectrum.collect_neolith.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_neolith", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NEOLITH.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.CRAFT_BOTTLE_OF_FAILING));
		AdvancementHolder collectNeolith = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectNeolith);
		builder.display(
			new ItemStack(SpectrumItems.RAW_AZURITE.get()),
			Component.translatable("advancements.spectrum.collect_azurite.title"),
			Component.translatable("advancements.spectrum.collect_azurite.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("collected_azurite", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.RAW_AZURITE.get(), SpectrumBlocks.AZURITE_ORE.get(), SpectrumBlocks.RAW_AZURITE_BLOCK.get(), SpectrumBlocks.PURE_AZURITE_BLOCK.get(), SpectrumBlocks.DEEPSLATE_AZURITE_ORE.get(), SpectrumBlocks.BLACKSLAG_AZURITE_ORE.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		AdvancementHolder collectAzurite = builder.save(consumer, SpectrumAdvancements.COLLECT_AZURITE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAzurite);
		builder.display(
			new ItemStack(SpectrumBlocks.SPIRIT_INSTILLER.get()),
			Component.translatable("advancements.spectrum.build_spirit_instiller_structure.title"),
			Component.translatable("advancements.spectrum.build_spirit_instiller_structure.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("built_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.SPIRIT_INSTILLER))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.rewards(new AdvancementRewards.Builder().addExperience(50));
		AdvancementHolder buildSpiritInstillerStructure = builder.save(consumer, SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectNeolith);
		builder.display(
			new ItemStack(SpectrumItems.STORM_STONE.get()),
			Component.translatable("advancements.spectrum.collect_storm_stone.title"),
			Component.translatable("advancements.spectrum.collect_storm_stone.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_storm_stone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.STORM_STONE.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		AdvancementHolder collectStormStone = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStormStone);
		builder.display(
			new ItemStack(SpectrumBlocks.CRYSTAL_APOTHECARY.get()),
			Component.translatable("advancements.spectrum.collect_gemstone_shard_using_crystal_apothecary.title"),
			Component.translatable("advancements.spectrum.collect_gemstone_shard_using_crystal_apothecary.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_using_crystal_apothecary", SpectrumAdvancementCriteria.CRYSTAL_APOTHECARY_COLLECTING.createCriterion(new CrystalApothecaryCollectingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(SpectrumItemTags.GEMSTONE_SHARDS).build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_GEMSTONE_SHARD_USING_CRYSTAL_APOTHECARY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStormStone);
		builder.display(
			new ItemStack(SpectrumBlocks.UPGRADE_EXPERIENCE.get()),
			Component.translatable("advancements.spectrum.craft_and_get_25_xp.title"),
			Component.translatable("advancements.spectrum.craft_and_get_25_xp.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.empty(), MinMaxBounds.Ints.atLeast(25), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CRAFT_AND_GET_25_XP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAzurite);
		builder.display(
			new ItemStack(SpectrumItems.BOTTLE_OF_DECAY_AWAY.get()),
			Component.translatable("advancements.spectrum.craft_bottle_of_decay_away.title"),
			Component.translatable("advancements.spectrum.craft_bottle_of_decay_away.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.BOTTLE_OF_DECAY_AWAY.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		AdvancementHolder craftBottleOfDecayAway = builder.save(consumer, SpectrumAdvancements.MIDGAME_CRAFT_BOTTLE_OF_DECAY_AWAY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildAdvancedPedestalStructure);
		builder.display(
			new ItemStack(SpectrumBlocks.TOPAZ_SEMI_PERMEABLE_GLASS.get()),
			Component.translatable("advancements.spectrum.get_semi_permeable_glass.title"),
			Component.translatable("advancements.spectrum.get_semi_permeable_glass.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("crafted_semi_permeable_glass", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItemTags.SEMI_PERMEABLE_GLASS).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CRAFT_SEMI_PERMEABLE_GLASS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildAdvancedPedestalStructure);
		builder.display(
			new ItemStack(SpectrumBlocks.BROWN_SAPLING.get()),
			Component.translatable("advancements.spectrum.craft_something_brown.title"),
			Component.translatable("advancements.spectrum.craft_something_brown.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("crafted_something_brown", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.BROWN_SPORE_BLOSSOM.get(), SpectrumBlocks.BROWN_SAPLING.get(), SpectrumBlocks.BROWN_LAMP.get(), SpectrumBlocks.BROWN_GLOWBLOCK.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CRAFT_SOMETHING_BROWN, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectNeolith);
		builder.display(
			new ItemStack(SpectrumItems.MIDNIGHT_ABERRATION.get()),
			Component.translatable("advancements.spectrum.create_midnight_aberration.title"),
			Component.translatable("advancements.spectrum.create_midnight_aberration.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("created_midnight_aberration", SpectrumAdvancementCriteria.FUSION_SHRINE_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.MIDNIGHT_ABERRATION.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		AdvancementHolder createMidnightAberration = builder.save(consumer, SpectrumAdvancements.CREATE_MIDNIGHT_ABERRATION, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createMidnightAberration);
		builder.display(
			new ItemStack(SpectrumItems.MIDNIGHT_CHIP.get()),
			Component.translatable("advancements.spectrum.collect_midnight_chip.title"),
			Component.translatable("advancements.spectrum.collect_midnight_chip.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("has_midnight_chip", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MIDNIGHT_CHIP.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.CREATE_MIDNIGHT_ABERRATION));
		AdvancementHolder collectMidnightChip = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMidnightChip);
		builder.display(
			new ItemStack(SpectrumItems.BOTTLE_OF_RUIN.get()),
			Component.translatable("advancements.spectrum.craft_bottle_of_ruin.title"),
			Component.translatable("advancements.spectrum.craft_bottle_of_ruin.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("craft", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.BOTTLE_OF_RUIN.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP));
		AdvancementHolder craftBottleOfRuin = builder.save(consumer, SpectrumAdvancements.MIDGAME_CRAFT_BOTTLE_OF_RUIN, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftBottleOfRuin);
		builder.display(
			new ItemStack(SpectrumItems.BEDROCK_DUST.get()),
			Component.translatable("advancements.spectrum.break_decayed_bedrock.title"),
			Component.translatable("advancements.spectrum.break_decayed_bedrock.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("broken_decayed_bedrock", SpectrumAdvancementCriteria.BLOCK_BROKEN.createCriterion(new BlockBrokenCriterion.Conditions(
			Optional.empty(),
			Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.RUIN.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DecayBlock.CONVERSION, DecayBlock.Conversion.DEFAULT)))
			).build()))
		)));
		builder.addCriterion("collected_bedrock_dust", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BEDROCK_DUST.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_CRAFT_BOTTLE_OF_RUIN));
		builder.requirements(new AdvancementRequirements(List.of(List.of("broken_decayed_bedrock", "collected_bedrock_dust"), List.of("gotten_previous"))));
		AdvancementHolder breakDecayedBedrock = builder.save(consumer, SpectrumAdvancements.BREAK_DECAYED_BEDROCK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(breakDecayedBedrock);
		builder.display(
			new ItemStack(SpectrumItems.BLOOD_ORCHID_PETAL.get()),
			Component.translatable("advancements.spectrum.collect_blood_orchid_petal.title"),
			Component.translatable("advancements.spectrum.collect_blood_orchid_petal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("collected_blood_orchid_petal", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.BLOOD_ORCHID_PETAL.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		AdvancementHolder collectBloodOrchidPetal = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectBloodOrchidPetal);
		builder.display(
			new ItemStack(SpectrumItems.FREIGEIST.get()),
			Component.translatable("advancements.spectrum.apply_divinity.title"),
			Component.translatable("advancements.spectrum.apply_divinity.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("apply_dinivity", CriteriaTriggers.EFFECTS_CHANGED.createCriterion(new EffectsChangedTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().subPredicate(PlayerPredicate.Builder.player().checkAdvancementDone(SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL, true).build()).build())), MobEffectsPredicate.Builder.effects().and(SpectrumMobEffects.DIVINITY).build(), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL));
		AdvancementHolder applyDivinity = builder.save(consumer, SpectrumAdvancements.MIDGAME_APPLY_DIVINITY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAzurite);
		builder.display(
			new ItemStack(SpectrumBlocks.CONNECTION_NODE.get()),
			Component.translatable("advancements.spectrum.create_pastel_network.title"),
			Component.translatable("advancements.spectrum.create_pastel_network.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("created_2_node_pastel_network", SpectrumAdvancementCriteria.PASTEL_NETWORK_CREATING.createCriterion(new PastelNetworkCreationCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.atLeast(2), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		AdvancementHolder createPastelNetwork = builder.save(consumer, SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createPastelNetwork);
		builder.display(
			new ItemStack(SpectrumBlocks.ITEM_PROVIDER_NODE.get()),
			Component.translatable("advancements.spectrum.create_big_pastel_network.title"),
			Component.translatable("advancements.spectrum.create_big_pastel_network.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("created_16_node_pastel_network", SpectrumAdvancementCriteria.PASTEL_NETWORK_CREATING.createCriterion(new PastelNetworkCreationCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.atLeast(32), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CREATE_BIG_PASTEL_NETWORK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createPastelNetwork);
		builder.display(
			new ItemStack(SpectrumBlocks.ITEM_GATHER_NODE.get()),
			Component.translatable("advancements.spectrum.create_pastel_network_using_every_node_type.title"),
			Component.translatable("advancements.spectrum.create_pastel_network_using_every_node_type.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("created_pastel_network_using_every_node_type", SpectrumAdvancementCriteria.PASTEL_NETWORK_CREATING.createCriterion(new PastelNetworkCreationCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(1), MinMaxBounds.Ints.atLeast(1), MinMaxBounds.Ints.atLeast(1), MinMaxBounds.Ints.atLeast(1), MinMaxBounds.Ints.atLeast(1))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK_USING_EVERY_NODE_TYPE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createMidnightAberration);
		builder.display(
			new ItemStack(SpectrumItems.MIDNIGHT_ABERRATION.get()),
			Component.translatable("advancements.spectrum.crumble_midnight_aberration.title"),
			Component.translatable("advancements.spectrum.crumble_midnight_aberration.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("have_midnight_aberration_crumble", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.CREATE_MIDNIGHT_ABERRATION));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CRUMBLE_MIDNIGHT_ABERRATION, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStratine);
		builder.display(
			new ItemStack(SpectrumItems.RESTORATION_TEA.get()),
			Component.translatable("advancements.spectrum.drink_tea_with_milk.title"),
			Component.translatable("advancements.spectrum.drink_tea_with_milk.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("drank_tea_with_milk", ConsumeItemTrigger.TriggerInstance.usedItem(ItemPredicate.Builder.item().of(SpectrumItems.RESTORATION_TEA.get(), SpectrumItems.GLISTERING_JELLY_TEA.get(), SpectrumItems.DEMON_TEA.get(), SpectrumItems.GOLDEN_BRISTLE_TEA.get()).hasComponents(DataComponentPredicate.builder().expect(SpectrumDataComponentTypes.WITH_MILK.get(), new WithMilkComponent()).build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_DRINK_TEA_WITH_MILK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildAdvancedPedestalStructure);
		builder.display(
			new ItemStack(SpectrumItems.LIQUID_CRYSTAL_BUCKET.get()),
			Component.translatable("advancements.spectrum.enter_liquid_crystal.title"),
			Component.translatable("advancements.spectrum.enter_liquid_crystal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("enter_liquid_crystal", CriteriaTriggers.ENTER_BLOCK.createCriterion(new EnterBlockTrigger.TriggerInstance(Optional.empty(), Optional.of(SpectrumBlocks.LIQUID_CRYSTAL.get().builtInRegistryHolder()), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		AdvancementHolder enterLiquidCrystal = builder.save(consumer, SpectrumAdvancements.ENTER_LIQUID_CRYSTAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterLiquidCrystal);
		builder.display(
			new ItemStack(SpectrumBlocks.ENCHANTER.get()),
			Component.translatable("advancements.spectrum.build_enchanting_structure.title"),
			Component.translatable("advancements.spectrum.build_enchanting_structure.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("built_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.ENCHANTER))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_LIQUID_CRYSTAL));
		builder.rewards(new AdvancementRewards.Builder().addExperience(50));
		AdvancementHolder buildEnchantingStructure = builder.save(consumer, SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterLiquidCrystal);
		builder.display(
			new ItemStack(SpectrumItems.AMETHYST_ROCK_CANDY.get()),
			Component.translatable("advancements.spectrum.collect_gemstone_rock_candy.title"),
			Component.translatable("advancements.spectrum.collect_gemstone_rock_candy.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_gemstone_rock_candy", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.TOPAZ_ROCK_CANDY.get(), SpectrumItems.AMETHYST_ROCK_CANDY.get(), SpectrumItems.CITRINE_ROCK_CANDY.get(), SpectrumItems.ONYX_ROCK_CANDY.get(), SpectrumItems.MOONSTONE_ROCK_CANDY.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_LIQUID_CRYSTAL));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_GEMSTONE_ROCK_CANDY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildEnchantingStructure);
		builder.display(
			new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.COW)),
			Component.translatable("advancements.spectrum.collect_mob_head_using_treasure_hunter.title"),
			Component.translatable("advancements.spectrum.collect_mob_head_using_treasure_hunter.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("dropped_any_head", SpectrumAdvancementCriteria.LOOT_FUNCTION_TRIGGER.createCriterion(new LootFunctionTriggerCriterion.Conditions(Optional.empty(), List.of(SpectrumCommon.locate("mob_head")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		AdvancementHolder collectMobHeadUsingTreasureHunter = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMobHeadUsingTreasureHunter);
		builder.display(
			new ItemStack(Items.DRAGON_HEAD),
			Component.translatable("advancements.spectrum.collect_ender_dragon_head_using_treasure_hunter.title"),
			Component.translatable("advancements.spectrum.collect_ender_dragon_head_using_treasure_hunter.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("dropped_ender_dragon_head", SpectrumAdvancementCriteria.LOOT_FUNCTION_TRIGGER.createCriterion(new LootFunctionTriggerCriterion.Conditions(Optional.empty(), List.of(ResourceLocation.parse("minecraft:dragon_head")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER));
		AdvancementHolder collectEnderDragonHeadUsingTreasureHunter = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_ENDER_DRAGON_HEAD_USING_TREASURE_HUNTER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectEnderDragonHeadUsingTreasureHunter);
		builder.display(
			new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SQUID)),
			Component.translatable("advancements.spectrum.collect_all_mob_heads.title"),
			Component.translatable("advancements.spectrum.collect_all_mob_heads.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			true
		);
		builder.addCriterion("has_skeleton_skull", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.SKELETON_SKULL).build()));
		builder.addCriterion("has_wither_skeleton_skull", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.WITHER_SKELETON_SKULL).build()));
		builder.addCriterion("has_zombie_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.ZOMBIE_HEAD).build()));
		builder.addCriterion("has_creeper_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.CREEPER_HEAD).build()));
		builder.addCriterion("has_piglin_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.PIGLIN_HEAD).build()));
		builder.addCriterion("has_dragon_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.DRAGON_HEAD).build()));
		builder.addCriterion("has_axolotl_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_BLUE).asItem()).build()));
		builder.addCriterion("has_axolotl_wild_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_WILD).asItem()).build()));
		builder.addCriterion("has_axolotl_cyan_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_CYAN).asItem()).build()));
		builder.addCriterion("has_axolotl_gold_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_GOLD).asItem()).build()));
		builder.addCriterion("has_axolotl_leucistic_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.AXOLOTL_LEUCISTIC).asItem()).build()));
		builder.addCriterion("has_bat_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BAT).asItem()).build()));
		builder.addCriterion("has_bee_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BEE).asItem()).build()));
		builder.addCriterion("has_blaze_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BLAZE).asItem()).build()));
		builder.addCriterion("has_cat_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAT).asItem()).build()));
		builder.addCriterion("has_cave_spider_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAVE_SPIDER).asItem()).build()));
		builder.addCriterion("has_chicken_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CHICKEN).asItem()).build()));
		builder.addCriterion("has_tropical_fish_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.TROPICAL_FISH).asItem()).build()));
		builder.addCriterion("has_cod_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.COD).asItem()).build()));
		builder.addCriterion("has_cow_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.COW).asItem()).build()));
		builder.addCriterion("has_donkey_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.DONKEY).asItem()).build()));
		builder.addCriterion("has_drowned_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.DROWNED).asItem()).build()));
		builder.addCriterion("has_elder_guardian_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ELDER_GUARDIAN).asItem()).build()));
		builder.addCriterion("has_enderman_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ENDERMAN).asItem()).build()));
		builder.addCriterion("has_endermite_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ENDERMITE).asItem()).build()));
		builder.addCriterion("has_evoker_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.EVOKER).asItem()).build()));
		builder.addCriterion("has_fox_red_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_RED).asItem()).build()));
		builder.addCriterion("has_fox_arctic_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FOX_ARCTIC).asItem()).build()));
		builder.addCriterion("has_ghast_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GHAST).asItem()).build()));
		builder.addCriterion("has_glow_squid_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GLOW_SQUID).asItem()).build()));
		builder.addCriterion("has_goat_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GOAT).asItem()).build()));
		builder.addCriterion("has_guardian_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.GUARDIAN).asItem()).build()));
		builder.addCriterion("has_hoglin_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HOGLIN).asItem()).build()));
		builder.addCriterion("has_horse_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HORSE).asItem()).build()));
		builder.addCriterion("has_husk_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.HUSK).asItem()).build()));
		builder.addCriterion("has_illusioner_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ILLUSIONER).asItem()).build()));
		builder.addCriterion("has_iron_golem_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.IRON_GOLEM).asItem()).build()));
		builder.addCriterion("has_llama_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LLAMA).asItem()).build()));
		builder.addCriterion("has_magma_cube_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MAGMA_CUBE).asItem()).build()));
		builder.addCriterion("has_mooshroom_brown_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MOOSHROOM_BROWN).asItem()).build()));
		builder.addCriterion("has_mooshroom_red_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MOOSHROOM_RED).asItem()).build()));
		builder.addCriterion("has_mule_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.MULE).asItem()).build()));
		builder.addCriterion("has_ocelot_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.OCELOT).asItem()).build()));
		builder.addCriterion("has_panda_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PANDA).asItem()).build()));
		builder.addCriterion("has_parrot_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_BLUE).asItem()).build()));
		builder.addCriterion("has_parrot_yellow_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_YELLOW_BLUE).asItem()).build()));
		builder.addCriterion("has_parrot_gray_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_GRAY).asItem()).build()));
		builder.addCriterion("has_parrot_green_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_GREEN).asItem()).build()));
		builder.addCriterion("has_parrot_red_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PARROT_RED_BLUE).asItem()).build()));
		builder.addCriterion("has_phantom_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PHANTOM).asItem()).build()));
		builder.addCriterion("has_pig_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PIG).asItem()).build()));
		builder.addCriterion("has_polar_bear_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.POLAR_BEAR).asItem()).build()));
		builder.addCriterion("has_pufferfish_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PUFFERFISH).asItem()).build()));
		builder.addCriterion("has_rabbit_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.RABBIT).asItem()).build()));
		builder.addCriterion("has_ravager_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.RAVAGER).asItem()).build()));
		builder.addCriterion("has_salmon_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SALMON).asItem()).build()));
		builder.addCriterion("has_sheep_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHEEP).asItem()).build()));
		builder.addCriterion("has_shulker_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER).asItem()).build()));
		builder.addCriterion("has_shulker_black_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BLACK).asItem()).build()));
		builder.addCriterion("has_shulker_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BLUE).asItem()).build()));
		builder.addCriterion("has_shulker_brown_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_BROWN).asItem()).build()));
		builder.addCriterion("has_shulker_cyan_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_CYAN).asItem()).build()));
		builder.addCriterion("has_shulker_gray_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_GRAY).asItem()).build()));
		builder.addCriterion("has_shulker_green_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_GREEN).asItem()).build()));
		builder.addCriterion("has_shulker_light_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIGHT_BLUE).asItem()).build()));
		builder.addCriterion("has_shulker_light_gray_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIGHT_GRAY).asItem()).build()));
		builder.addCriterion("has_shulker_lime_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_LIME).asItem()).build()));
		builder.addCriterion("has_shulker_magenta_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_MAGENTA).asItem()).build()));
		builder.addCriterion("has_shulker_orange_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_ORANGE).asItem()).build()));
		builder.addCriterion("has_shulker_pink_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_PINK).asItem()).build()));
		builder.addCriterion("has_shulker_purple_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_PURPLE).asItem()).build()));
		builder.addCriterion("has_shulker_red_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_RED).asItem()).build()));
		builder.addCriterion("has_shulker_white_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_WHITE).asItem()).build()));
		builder.addCriterion("has_shulker_yellow_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SHULKER_YELLOW).asItem()).build()));
		builder.addCriterion("has_silverfish_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SILVERFISH).asItem()).build()));
		builder.addCriterion("has_slime_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SLIME).asItem()).build()));
		builder.addCriterion("has_snow_golem_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SNOW_GOLEM).asItem()).build()));
		builder.addCriterion("has_spider_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SPIDER).asItem()).build()));
		builder.addCriterion("has_squid_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SQUID).asItem()).build()));
		builder.addCriterion("has_stray_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRAY).asItem()).build()));
		builder.addCriterion("has_strider_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.STRIDER).asItem()).build()));
		builder.addCriterion("has_turtle_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.TURTLE).asItem()).build()));
		builder.addCriterion("has_vex_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VEX).asItem()).build()));
		builder.addCriterion("has_villager_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VILLAGER).asItem()).build()));
		builder.addCriterion("has_vindicator_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.VINDICATOR).asItem()).build()));
		builder.addCriterion("has_wandering_trader_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WANDERING_TRADER).asItem()).build()));
		builder.addCriterion("has_witch_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITCH).asItem()).build()));
		builder.addCriterion("has_wither_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITHER).asItem()).build()));
		builder.addCriterion("has_wolf_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WOLF).asItem()).build()));
		builder.addCriterion("has_zoglin_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOGLIN).asItem()).build()));
		builder.addCriterion("has_zombie_villager_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIE_VILLAGER).asItem()).build()));
		builder.addCriterion("has_zombified_piglin_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIFIED_PIGLIN).asItem()).build()));
		builder.addCriterion("has_tadpole_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.TADPOLE).asItem()).build()));
		builder.addCriterion("has_allay_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ALLAY).asItem()).build()));
		builder.addCriterion("has_warden_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WARDEN).asItem()).build()));
		builder.addCriterion("has_frog_temperate_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FROG_TEMPERATE).asItem()).build()));
		builder.addCriterion("has_frog_warm_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FROG_WARM).asItem()).build()));
		builder.addCriterion("has_frog_cold_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.FROG_COLD).asItem()).build()));
		builder.addCriterion("has_kindling_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.KINDLING).asItem()).build()));
		builder.addCriterion("has_egg_laying_wooly_pig_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.EGG_LAYING_WOOLY_PIG).asItem()).build()));
		builder.addCriterion("has_preservation_turret_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PRESERVATION_TURRET).asItem()).build()));
		builder.addCriterion("has_lizard_black_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_BLACK).asItem()).build()));
		builder.addCriterion("has_lizard_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_BLUE).asItem()).build()));
		builder.addCriterion("has_lizard_brown_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_BROWN).asItem()).build()));
		builder.addCriterion("has_lizard_cyan_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_CYAN).asItem()).build()));
		builder.addCriterion("has_lizard_gray_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_GRAY).asItem()).build()));
		builder.addCriterion("has_lizard_green_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_GREEN).asItem()).build()));
		builder.addCriterion("has_lizard_light_blue_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_LIGHT_BLUE).asItem()).build()));
		builder.addCriterion("has_lizard_light_gray_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_LIGHT_GRAY).asItem()).build()));
		builder.addCriterion("has_lizard_lime_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_LIME).asItem()).build()));
		builder.addCriterion("has_lizard_magenta_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_MAGENTA).asItem()).build()));
		builder.addCriterion("has_lizard_orange_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_ORANGE).asItem()).build()));
		builder.addCriterion("has_lizard_pink_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_PINK).asItem()).build()));
		builder.addCriterion("has_lizard_purple_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_PURPLE).asItem()).build()));
		builder.addCriterion("has_lizard_red_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_RED).asItem()).build()));
		builder.addCriterion("has_lizard_white_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_WHITE).asItem()).build()));
		builder.addCriterion("has_lizard_yellow_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.LIZARD_YELLOW).asItem()).build()));
		builder.addCriterion("has_camel_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CAMEL).asItem()).build()));
		builder.addCriterion("has_sniffer_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SNIFFER).asItem()).build()));
		builder.addCriterion("has_skeleton_horse_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SKELETON_HORSE).asItem()).build()));
		builder.addCriterion("has_zombie_horse_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ZOMBIE_HORSE).asItem()).build()));
		builder.addCriterion("has_dolphin_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.DOLPHIN).asItem()).build()));
		builder.addCriterion("has_pillager_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PILLAGER).asItem()).build()));
		builder.addCriterion("has_armadillo_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.ARMADILLO).asItem()).build()));
		builder.addCriterion("has_breeze_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BREEZE).asItem()).build()));
		builder.addCriterion("has_bogged_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.BOGGED).asItem()).build()));
		builder.addCriterion("has_piglin_brute_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.PIGLIN_BRUTE).asItem()).build()));
		builder.addCriterion("has_splinterspawn_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.SPLINTERSPAWN).asItem()).build()));
		builder.addCriterion("has_koi_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.KOI).asItem()).build()));
		builder.addCriterion("has_crawfish_head", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.CRAWFISH).asItem()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_ENDER_DRAGON_HEAD_USING_TREASURE_HUNTER));
		builder.rewards(new AdvancementRewards.Builder().addExperience(2500));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_ALL_MOB_HEADS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMobHeadUsingTreasureHunter);
		builder.display(
			new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WARDEN)),
			Component.translatable("advancements.spectrum.collect_warden_head_using_treasure_hunter.title"),
			Component.translatable("advancements.spectrum.collect_warden_head_using_treasure_hunter.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("dropped_warden_head", SpectrumAdvancementCriteria.LOOT_FUNCTION_TRIGGER.createCriterion(new LootFunctionTriggerCriterion.Conditions(Optional.empty(), List.of(SpectrumCommon.locate("warden_head")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_WARDEN_HEAD_USING_TREASURE_HUNTER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMobHeadUsingTreasureHunter);
		builder.display(
			new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.WITHER)),
			Component.translatable("advancements.spectrum.collect_wither_head_using_treasure_hunter.title"),
			Component.translatable("advancements.spectrum.collect_wither_head_using_treasure_hunter.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("dropped_wither_head", SpectrumAdvancementCriteria.LOOT_FUNCTION_TRIGGER.createCriterion(new LootFunctionTriggerCriterion.Conditions(Optional.empty(), List.of(SpectrumCommon.locate("wither_head")))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER));
		AdvancementHolder collectWitherHeadUsingTreasureHunter = builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_WITHER_HEAD_USING_TREASURE_HUNTER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectWitherHeadUsingTreasureHunter);
		builder.display(
			new ItemStack(Items.NETHER_STAR),
			Component.translatable("advancements.spectrum.build_wither_using_wither_heads.title"),
			Component.translatable("advancements.spectrum.build_wither_using_wither_heads.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("built_wither_using_wither_heads", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_WITHER_HEAD_USING_TREASURE_HUNTER));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_BUILD_WITHER_USING_WITHER_HEADS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectMobHeadUsingTreasureHunter);
		builder.display(
			new ItemStack(Items.SLIME_BLOCK),
			Component.translatable("advancements.spectrum.create_huge_slime.title"),
			Component.translatable("advancements.spectrum.create_huge_slime.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("create_huge_slime", SpectrumAdvancementCriteria.SLIME_SIZING.createCriterion(new SlimeSizingCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.atLeast(8))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CREATE_HUGE_SLIME, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enterLiquidCrystal);
		builder.display(
			new ItemStack(SpectrumItems.LIQUID_CRYSTAL_BUCKET.get()),
			Component.translatable("advancements.spectrum.dip_something_into_liquid_crystal.title"),
			Component.translatable("advancements.spectrum.dip_something_into_liquid_crystal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("dipped_something_into_liquid_crystal", SpectrumAdvancementCriteria.FLUID_DIPPING.createCriterion(new FluidDippingCriterion.Conditions(Optional.empty(), FluidPredicate.Builder.fluid().of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(SpectrumFluidTags.LIQUID_CRYSTAL)).build(), ItemPredicate.Builder.item().build(), ItemPredicate.Builder.item().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_LIQUID_CRYSTAL));
		AdvancementHolder dipSomethingIntoLiquidCrystal = builder.save(consumer, SpectrumAdvancements.MIDGAME_DIP_SOMETHING_INTO_LIQUID_CRYSTAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(dipSomethingIntoLiquidCrystal);
		builder.display(
			new ItemStack(SpectrumBlocks.RESONANT_LILY.get()),
			Component.translatable("advancements.spectrum.collect_resonant_lily.title"),
			Component.translatable("advancements.spectrum.collect_resonant_lily.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("has_resonant_lily", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumBlocks.RESONANT_LILY.get()).build()));
		builder.addCriterion("revived_resonant_lily", SpectrumAdvancementCriteria.NATURES_STAFF_CONVERSION.createCriterion(new NaturesStaffConversionCriterion.Conditions(Optional.empty(), Optional.empty(), new StatePropertiesPredicate(List.of()), Optional.of(SpectrumBlocks.RESONANT_LILY.get()), new StatePropertiesPredicate(List.of()))));
		builder.addCriterion("dipped_resonant_lily", SpectrumAdvancementCriteria.FLUID_DIPPING.createCriterion(new FluidDippingCriterion.Conditions(Optional.empty(), FluidPredicate.Builder.fluid().build(), ItemPredicate.Builder.item().build(), ItemPredicate.Builder.item().of(SpectrumBlocks.RESONANT_LILY.get()).build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_LIQUID_CRYSTAL));
		builder.requirements(new AdvancementRequirements(List.of(List.of("has_resonant_lily", "revived_resonant_lily", "dipped_resonant_lily"), List.of("gotten_previous"))));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_RESONANT_LILY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildEnchantingStructure);
		builder.display(
			new ItemStack(Items.ENCHANTED_BOOK),
			Component.translatable("advancements.spectrum.enchant_book.title"),
			Component.translatable("advancements.spectrum.enchant_book.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("enchanted_book", SpectrumAdvancementCriteria.ENCHANTER_ENCHANTING.createCriterion(new EnchanterCraftingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(Items.ENCHANTED_BOOK).build(), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		AdvancementHolder enchantBook = builder.save(consumer, SpectrumAdvancements.MIDGAME_ENCHANT_BOOK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(enchantBook);
		builder.display(
			new ItemStack(Items.EXPERIENCE_BOTTLE),
			Component.translatable("advancements.spectrum.enchant_item_worth_2500_xp.title"),
			Component.translatable("advancements.spectrum.enchant_item_worth_2500_xp.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("enchanted_using_2500_experience", SpectrumAdvancementCriteria.ENCHANTER_ENCHANTING.createCriterion(new EnchanterCraftingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build(), MinMaxBounds.Ints.atLeast(2500))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_ENCHANT_BOOK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_ENCHANT_ITEM_WORTH_2500_XP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildEnchantingStructure);
		builder.display(
			SpectrumAdvancementGenerator.enchantedStack(registries, SpectrumItems.SEVEN_LEAGUE_BOOTS.get(), Enchantments.POWER, 1),
			Component.translatable("advancements.spectrum.enchant_seven_league_boots.title"),
			Component.translatable("advancements.spectrum.enchant_seven_league_boots.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("enchanted_seven_league_boots_with_power", CriteriaTriggers.ENCHANTED_ITEM.createCriterion(new EnchantedItemTrigger.TriggerInstance(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumItems.SEVEN_LEAGUE_BOOTS.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_ENCHANT_SEVEN_LEAGUE_BOOTS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAzurite);
		builder.display(
			new ItemStack(SpectrumItems.PIGMENT_PALETTE.get()),
			Component.translatable("advancements.spectrum.equip_pigment_palette.title"),
			Component.translatable("advancements.spectrum.equip_pigment_palette.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("equipped_pigment_palette", SpectrumAdvancementCriteria.TRINKET_CHANGE.createCriterion(new TrinketChangeCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.PIGMENT_PALETTE.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		AdvancementHolder equipPigmentPalette = builder.save(consumer, SpectrumAdvancements.MIDGAME_EQUIP_PIGMENT_PALETTE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildSpiritInstillerStructure);
		builder.display(
			new ItemStack(Items.DRAGON_HEAD),
			Component.translatable("advancements.spectrum.failed_creating_empty_or_blacklisted_spawner.title"),
			Component.translatable("advancements.spectrum.failed_creating_empty_or_blacklisted_spawner.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("failed_creating_empty_or_blacklisted_spawner", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.FAILED_CREATING_EMPTY_OR_BLACKLISTED_SPAWNER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildSpiritInstillerStructure);
		builder.display(
			new ItemStack(Items.PLAYER_HEAD),
			Component.translatable("advancements.spectrum.failed_creating_player_spawner.title"),
			Component.translatable("advancements.spectrum.failed_creating_player_spawner.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("failed_creating_player_spawner", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.FAILED_CREATING_PLAYER_SPAWNER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildAdvancedPedestalStructure);
		builder.display(
			SpectrumAdvancementGenerator.storedExperienceStack(SpectrumItems.KNOWLEDGE_GEM.get(), 10000),
			Component.translatable("advancements.spectrum.fill_knowledge_gem.title"),
			Component.translatable("advancements.spectrum.fill_knowledge_gem.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("filled", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.KNOWLEDGE_GEM.get()).withSubPredicate(SpectrumItemSubPredicateTypes.STORED_EXPERIENCE, new StoredExperiencePredicate(MinMaxBounds.Ints.atLeast(10000))).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.rewards(new AdvancementRewards.Builder().addExperience(1));
		AdvancementHolder fillKnowledgeGem = builder.save(consumer, SpectrumAdvancements.MIDGAME_FILL_KNOWLEDGE_GEM, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(fillKnowledgeGem);
		builder.display(
			SpectrumAdvancementGenerator.storedExperienceStack(SpectrumItems.KNOWLEDGE_GEM.get(), 1000000000),
			Component.translatable("advancements.spectrum.fill_knowledge_gem_for_real_this_time.title"),
			Component.translatable("advancements.spectrum.fill_knowledge_gem_for_real_this_time.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("fill", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.KNOWLEDGE_GEM.get()).withSubPredicate(SpectrumItemSubPredicateTypes.STORED_EXPERIENCE, new StoredExperiencePredicate(MinMaxBounds.Ints.atLeast(1000000000))).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_FILL_KNOWLEDGE_GEM));
		builder.rewards(new AdvancementRewards.Builder().addExperience(1));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_FILL_KNOWLEDGE_GEM_FOR_REAL_THIS_TIME, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(equipPigmentPalette);
		builder.display(
			new ItemStack(SpectrumItems.PIGMENT_PALETTE.get()),
			Component.translatable("advancements.spectrum.fill_pigment_palette.title"),
			Component.translatable("advancements.spectrum.fill_pigment_palette.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("filled_pigment_palette", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.PIGMENT_PALETTE.get()).withSubPredicate(SpectrumItemSubPredicateTypes.INK, new InkPredicate(LongRange.ANY, Map.ofEntries(Map.entry(InkColors.BLACK, LongRange.atLeast(1)), Map.entry(InkColors.BLUE, LongRange.atLeast(1)), Map.entry(InkColors.BROWN, LongRange.atLeast(1)), Map.entry(InkColors.CYAN, LongRange.atLeast(1)), Map.entry(InkColors.GRAY, LongRange.atLeast(1)), Map.entry(InkColors.GREEN, LongRange.atLeast(1)), Map.entry(InkColors.LIGHT_BLUE, LongRange.atLeast(1)), Map.entry(InkColors.LIGHT_GRAY, LongRange.atLeast(1)), Map.entry(InkColors.LIME, LongRange.atLeast(1)), Map.entry(InkColors.MAGENTA, LongRange.atLeast(1)), Map.entry(InkColors.ORANGE, LongRange.atLeast(1)), Map.entry(InkColors.PINK, LongRange.atLeast(1)), Map.entry(InkColors.PURPLE, LongRange.atLeast(1)), Map.entry(InkColors.RED, LongRange.atLeast(1)), Map.entry(InkColors.WHITE, LongRange.atLeast(1)), Map.entry(InkColors.YELLOW, LongRange.atLeast(1))))).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_EQUIP_PIGMENT_PALETTE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_FILL_PIGMENT_PALETTE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(brewPotionInPotionWorkshopUsingComplexReagent);
		builder.display(
			SpectrumAdvancementGenerator.potionEffectStack(SpectrumItems.LESSER_POTION_PENDANT.get(), 14981690, MobEffects.ABSORPTION, 0, 3600),
			Component.translatable("advancements.spectrum.fill_potion_pendant.title"),
			Component.translatable("advancements.spectrum.fill_potion_pendant.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("filled_potion_pendant", SpectrumAdvancementCriteria.POTION_WORKSHOP_BREWING.createCriterion(new PotionWorkshopBrewingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(SpectrumItemTags.POTION_PENDANTS).build(), ItemPredicate.Builder.item().build(), new MobEffectsPredicate(Map.of()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(1), MinMaxBounds.Ints.ANY, PotionMod.PotionFlags.Conditions.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_FILL_POTION_PENDANT, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(breakDecayedBedrock);
		builder.display(
			new ItemStack(SpectrumItems.BEDROCK_FISHING_ROD.get()),
			Component.translatable("advancements.spectrum.fish_in_many_liquids.title"),
			Component.translatable("advancements.spectrum.fish_in_many_liquids.description"),
			null,
			AdvancementType.GOAL,
			true,
			true,
			false
		);
		builder.addCriterion("fished_in_water", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(FluidPredicate.Builder.fluid().of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(FluidTags.WATER)).build()))));
		builder.addCriterion("fished_in_lava", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(FluidPredicate.Builder.fluid().of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(FluidTags.LAVA)).build()))));
		builder.addCriterion("fished_in_liquid_crystal", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(FluidPredicate.Builder.fluid().of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(SpectrumFluidTags.LIQUID_CRYSTAL)).build()))));
		builder.addCriterion("fished_in_midnight_solution", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(FluidPredicate.Builder.fluid().of(registries.lookupOrThrow(Registries.FLUID).getOrThrow(SpectrumFluidTags.MIDNIGHT_SOLUTION)).build()))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		AdvancementHolder fishInManyLiquids = builder.save(consumer, SpectrumAdvancements.MIDGAME_FISH_IN_MANY_LIQUIDS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(fishInManyLiquids);
		builder.display(
			new ItemStack(SpectrumItems.BEDROCK_FISHING_ROD.get()),
			Component.translatable("advancements.spectrum.fish_charged_creeper.title"),
			Component.translatable("advancements.spectrum.fish_charged_creeper.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		CompoundTag chargedCreeperNbt = new CompoundTag();
		chargedCreeperNbt.putBoolean("powered", true);
		builder.addCriterion("fished_charged_creeper", SpectrumAdvancementCriteria.FISHING_ROD_HOOKED.createCriterion(new SpectrumFishingRodHookedCriterion.Conditions(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().of(EntityType.CREEPER).nbt(new NbtPredicate(chargedCreeperNbt)).build())), Optional.empty(), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_FISH_CHARGED_CREEPER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAzurite);
		builder.display(
			new ItemStack(SpectrumItems.AZURE_DIKE_RING.get()),
			Component.translatable("advancements.spectrum.get_azure_dike_charge.title"),
			Component.translatable("advancements.spectrum.get_azure_dike_charge.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("max_azure_dike_charge", SpectrumAdvancementCriteria.AZURE_DIKE_CHARGE.createCriterion(new AzureDikeChargeCriterion.Conditions(Optional.empty(), MinMaxBounds.Ints.atLeast(1), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.save(consumer, SpectrumAdvancements.GET_AZURE_DIKE_CHARGE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildEnchantingStructure);
		builder.display(
			SpectrumAdvancementGenerator.enchantedStack(registries, Items.DIAMOND_PICKAXE, SpectrumEnchantmentKeys.INERTIA, 4),
			Component.translatable("advancements.spectrum.get_tool_with_inertia_500_blocks_broken.title"),
			Component.translatable("advancements.spectrum.get_tool_with_inertia_500_blocks_broken.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("500_blocks_mined_with_inertia", SpectrumAdvancementCriteria.INERTIA_USED.createCriterion(new InertiaUsedCriterion.Conditions(Optional.empty(), Optional.empty(), new StatePropertiesPredicate(List.of()), LongRange.atLeast(500))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_GET_TOOL_WITH_INERTIA_500_BLOCKS_BROKEN, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectAzurite);
		builder.display(
			new ItemStack(SpectrumItems.PURE_AZURITE.get()),
			Component.translatable("advancements.spectrum.grow_azurite_in_crystallarieum.title"),
			Component.translatable("advancements.spectrum.grow_azurite_in_crystallarieum.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("grew_azurite_in_crystallarieum", SpectrumAdvancementCriteria.CRYSTALLARIEUM_GROWING.createCriterion(new CrystallarieumGrownCriterion.Conditions(Optional.empty(), BlockPredicate.Builder.block().of(SpectrumBlocks.AZURITE_CLUSTER.get()).build(), ItemPredicate.Builder.item().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_GROW_AZURITE_IN_CRYSTALLARIEUM, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(applyDivinity);
		builder.display(
			new ItemStack(SpectrumItems.DIVINATION_HEART.get()),
			Component.translatable("advancements.spectrum.have_half_a_heart_with_divinity.title"),
			Component.translatable("advancements.spectrum.have_half_a_heart_with_divinity.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			false
		);
		builder.addCriterion("have_half_a_heart_with_divinity_active", SpectrumAdvancementCriteria.DIVINITY_TICK.createCriterion(new DivinityTickCriterion.Conditions(Optional.empty(), Optional.of(true), MinMaxBounds.Doubles.atMost(1.0))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_APPLY_DIVINITY));
		AdvancementRewards.Builder rewards = new AdvancementRewards.Builder();
		rewards.addLootTable(ResourceKey.create(Registries.LOOT_TABLE, SpectrumCommon.locate("advancement_reward/adv_have_half_a_heart_with_divinity")));
		builder.rewards(rewards);
		builder.save(consumer, SpectrumAdvancements.MIDGAME_HAVE_HALF_A_HEART_WITH_DIVINITY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStormStone);
		builder.display(
			new ItemStack(SpectrumItems.TAKE_OFF_BELT.get()),
			Component.translatable("advancements.spectrum.high_jump_with_take_off_belt.title"),
			Component.translatable("advancements.spectrum.high_jump_with_take_off_belt.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("high_jump", SpectrumAdvancementCriteria.TAKE_OFF_BELT_JUMP.createCriterion(new TakeOffBeltJumpCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build(), MinMaxBounds.Ints.exactly(8))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		AdvancementHolder highJumpWithTakeOffBelt = builder.save(consumer, SpectrumAdvancements.MIDGAME_HIGH_JUMP_WITH_TAKE_OFF_BELT, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectBloodOrchidPetal);
		builder.display(
			new ItemStack(SpectrumItems.BLOODBOIL_SYRUP.get()),
			Component.translatable("advancements.spectrum.kill_a_mob_with_frenzy3.title"),
			Component.translatable("advancements.spectrum.kill_a_mob_with_frenzy3.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("killed_entity_with_frenzy3", CriteriaTriggers.PLAYER_KILLED_ENTITY.createCriterion(new KilledTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().effects(MobEffectsPredicate.Builder.effects().and(SpectrumMobEffects.FRENZY, new MobEffectsPredicate.MobEffectInstancePredicate(MinMaxBounds.Ints.atLeast(2), MinMaxBounds.Ints.ANY, Optional.empty(), Optional.empty()))).build())), Optional.empty(), Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_KILL_A_MOB_WITH_FRENZY3, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStratine);
		builder.display(
			new ItemStack(SpectrumItems.JEOPARDANT.get()),
			Component.translatable("advancements.spectrum.kill_entity_with_jeopardant_and_half_a_heart.title"),
			Component.translatable("advancements.spectrum.kill_entity_with_jeopardant_and_half_a_heart.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("killed_entity_with_jeopardant_and_half_a_heart", SpectrumAdvancementCriteria.JEOPARDANT_KILL.createCriterion(new JeopardantKillCriterion.Conditions(Optional.empty(), ContextAwarePredicate.create(), MinMaxBounds.Ints.atMost(1))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_KILL_ENTITY_WITH_JEOPARDANT_AND_HALF_A_HEART, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildSpiritInstillerStructure);
		builder.display(
			SpectrumAdvancementGenerator.entityDataStack(SpectrumBlocks.MEMORY.get(), "minecraft:fox"),
			Component.translatable("advancements.spectrum.manifest_memory.title"),
			Component.translatable("advancements.spectrum.manifest_memory.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("hatch_any", SpectrumAdvancementCriteria.MEMORY_MANIFESTING.createCriterion(new MemoryManifestingCriterion.Conditions(Optional.empty(), ContextAwarePredicate.create())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE));
		AdvancementHolder manifestMemory = builder.save(consumer, SpectrumAdvancements.MIDGAME_MANIFEST_MEMORY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(manifestMemory);
		builder.display(
			SpectrumAdvancementGenerator.entityDataStack(SpectrumBlocks.MEMORY.get(), "minecraft:wither"),
			Component.translatable("advancements.spectrum.craft_blacklisted_memory_fail.title"),
			Component.translatable("advancements.spectrum.craft_blacklisted_memory_fail.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("fail_to_craft_boss_memory", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE));
		AdvancementHolder craftBlacklistedMemoryFail = builder.save(consumer, SpectrumAdvancements.MIDGAME_CRAFT_BLACKLISTED_MEMORY_FAIL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftBlacklistedMemoryFail);
		builder.display(
			SpectrumAdvancementGenerator.entityDataStack(SpectrumBlocks.MEMORY.get(), "minecraft:ender_dragon"),
			Component.translatable("advancements.spectrum.craft_blacklisted_memory_success.title"),
			Component.translatable("advancements.spectrum.craft_blacklisted_memory_success.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("succeed_crafting_boss_memory", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CRAFT_BLACKLISTED_MEMORY_SUCCESS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(breakDecayedBedrock);
		builder.display(
			new ItemStack(Items.BEDROCK),
			Component.translatable("advancements.spectrum.open_deeper_down_portal.title"),
			Component.translatable("advancements.spectrum.open_deeper_down_portal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("opened_deeper_down_portal_in_overworld", SpectrumAdvancementCriteria.DEEPER_DOWN_PORTAL_OPENING.createCriterion(new DeeperDownPortalOpeningCriterion.Conditions(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.location().setDimension(Level.OVERWORLD)).build())))));
		builder.addCriterion("entered_dimension", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_DIMENSION));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		builder.requirements(new AdvancementRequirements(List.of(List.of("opened_deeper_down_portal_in_overworld", "entered_dimension"), List.of("gotten_previous"))));
		AdvancementHolder openDeeperDownPortal = builder.save(consumer, SpectrumAdvancements.MIDGAME_OPEN_DEEPER_DOWN_PORTAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(openDeeperDownPortal);
		builder.display(
			new ItemStack(SpectrumBlocks.BLACK_GLOWBLOCK.get()),
			Component.translatable("advancements.spectrum.enter_dimension.title"),
			Component.translatable("advancements.spectrum.enter_dimension.description"),
			null,
			AdvancementType.CHALLENGE,
			false,
			false,
			false
		);
		builder.addCriterion("enter_dimension", CriteriaTriggers.CHANGED_DIMENSION.createCriterion(new ChangeDimensionTrigger.TriggerInstance(Optional.empty(), Optional.empty(), Optional.of(ResourceKey.create(Registries.DIMENSION, SpectrumCommon.locate("deeper_down"))))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		builder.save(consumer, SpectrumAdvancements.ENTER_DIMENSION, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(breakDecayedBedrock);
		builder.display(
			new ItemStack(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
			Component.translatable("advancements.spectrum.open_deeper_down_portal_in_nether.title"),
			Component.translatable("advancements.spectrum.open_deeper_down_portal_in_nether.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("open_deeper_down_portal_in_nether", SpectrumAdvancementCriteria.DEEPER_DOWN_PORTAL_OPENING.createCriterion(new DeeperDownPortalOpeningCriterion.Conditions(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().located(LocationPredicate.Builder.location().setDimension(Level.NETHER)).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_OPEN_DEEPER_DOWN_PORTAL_IN_NETHER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumMidgame);
		builder.display(
			new ItemStack(SpectrumBlocks.COLOR_PICKER.get()),
			Component.translatable("advancements.spectrum.place_color_picker.title"),
			Component.translatable("advancements.spectrum.place_color_picker.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("placed_color_picker", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.COLOR_PICKER.get(), SpectrumBlocks.VINTAGE_COLOR_PICKER.get()))).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME));
		AdvancementHolder placeColorPicker = builder.save(consumer, SpectrumAdvancements.MIDGAME_PLACE_COLOR_PICKER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(placeColorPicker);
		builder.display(
			SpectrumAdvancementGenerator.inkStorageStack(SpectrumItems.INK_FLASK.get(), 409600L, 409600L, Map.ofEntries(Map.entry(InkColors.PURPLE, 409600L))),
			Component.translatable("advancements.spectrum.fill_ink_container.title"),
			Component.translatable("advancements.spectrum.fill_ink_container.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("filled_ink_container", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.INK_CONTAINERS).withSubPredicate(SpectrumItemSubPredicateTypes.INK, new InkPredicate(LongRange.atLeast(1), Map.of())).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_PLACE_COLOR_PICKER));
		AdvancementHolder fillInkContainer = builder.save(consumer, SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(fillInkContainer);
		builder.display(
			new ItemStack(SpectrumBlocks.CINDERHEARTH.get()),
			Component.translatable("advancements.spectrum.build_cinderhearth_structure.title"),
			Component.translatable("advancements.spectrum.build_cinderhearth_structure.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("built_cinderhearth_structure", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.CINDERHEARTH))));
		builder.addCriterion("built_cinderhearth_structure_without_lava", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.CINDERHEARTH_WITHOUT_LAVA))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER));
		builder.rewards(new AdvancementRewards.Builder().addExperience(50));
		builder.requirements(new AdvancementRequirements(List.of(List.of("built_cinderhearth_structure", "built_cinderhearth_structure_without_lava"), List.of("gotten_previous"))));
		AdvancementHolder buildCinderhearthStructure = builder.save(consumer, SpectrumAdvancements.MIDGAME_BUILD_CINDERHEARTH_STRUCTURE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildCinderhearthStructure);
		builder.display(
			new ItemStack(Items.BUCKET),
			Component.translatable("advancements.spectrum.build_cinderhearth_without_lava_structure.title"),
			Component.translatable("advancements.spectrum.build_cinderhearth_without_lava_structure.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("built_cinderhearth_structure_without_lava", SpectrumAdvancementCriteria.COMPLETED_MULTIBLOCK.createCriterion(new CompletedMultiblockCriterion.Conditions(Optional.empty(), Optional.of(SpectrumMultiblocks.CINDERHEARTH_WITHOUT_LAVA))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER));
		builder.rewards(new AdvancementRewards.Builder().addExperience(50));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_BUILD_CINDERHEARTH_STRUCTURE_WITHOUT_LAVA, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(fillInkContainer);
		builder.display(
			SpectrumAdvancementGenerator.inkColorStack(SpectrumItems.PAINTBRUSH.get(), InkColors.RED),
			Component.translatable("advancements.spectrum.kill_entity_with_ink_projectile.title"),
			Component.translatable("advancements.spectrum.kill_entity_with_ink_projectile.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("killed_entity_with_ink_projectile", SpectrumAdvancementCriteria.KILLED_BY_INK_PROJECTILE.createCriterion(new InkProjectileKillingCriterion.Conditions(Optional.empty(), List.of(), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_KILL_ENTITY_WITH_INK_PROJECTILE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildSpiritInstillerStructure);
		builder.display(
			new ItemStack(SpectrumItems.GERMINATED_JADE_VINE_BULB.get()),
			Component.translatable("advancements.spectrum.plant_jade_vines.title"),
			Component.translatable("advancements.spectrum.plant_jade_vines.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("used_jade_vines_on_fence", CriteriaTriggers.PLACED_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(AllOfCondition.allOf(
			LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.JADE_VINE_ROOTS.get()))),
			MatchTool.toolMatches(ItemPredicate.Builder.item().of(SpectrumItems.GERMINATED_JADE_VINE_BULB.get()))
		).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE));
		AdvancementHolder plantJadeVines = builder.save(consumer, SpectrumAdvancements.MIDGAME_PLANT_JADE_VINES, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(plantJadeVines);
		builder.display(
			new ItemStack(SpectrumItems.JADE_JELLY.get()),
			Component.translatable("advancements.spectrum.collect_jade_jelly.title"),
			Component.translatable("advancements.spectrum.collect_jade_jelly.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_jade_jelly", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.JADE_JELLY.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_PLANT_JADE_VINES));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_COLLECT_JADE_JELLY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(plantJadeVines);
		builder.display(
			new ItemStack(SpectrumItems.JADE_VINE_PETALS.get()),
			Component.translatable("advancements.spectrum.collect_jade_vine_petals.title"),
			Component.translatable("advancements.spectrum.collect_jade_vine_petals.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("collected_jade_vine_petals", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.JADE_VINE_PETALS.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_PLANT_JADE_VINES));
		builder.save(consumer, SpectrumAdvancements.COLLECT_JADE_VINE_PETALS, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(plantJadeVines);
		builder.display(
			new ItemStack(SpectrumItems.JADE_WINE.get()),
			Component.translatable("advancements.spectrum.drink_jade_wine.title"),
			Component.translatable("advancements.spectrum.drink_jade_wine.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("tapped_fermentation_barrel", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.JADE_WINE.get()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_PLANT_JADE_VINES));
		AdvancementHolder drinkJadeWine = builder.save(consumer, SpectrumAdvancements.MIDGAME_DRINK_JADE_WINE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(plantJadeVines);
		builder.display(
			new ItemStack(SpectrumItems.MOONSTRUCK_NECTAR.get()),
			Component.translatable("advancements.spectrum.harvest_moonstruck_nectar.title"),
			Component.translatable("advancements.spectrum.harvest_moonstruck_nectar.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("used_bottle_on_grown_jade_vines", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(AllOfCondition.allOf(
			LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlocks.JADE_VINES.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(JadeVinePlantBlock.AGE, 7)))),
			MatchTool.toolMatches(ItemPredicate.Builder.item().of(Items.GLASS_BOTTLE))
		).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_PLANT_JADE_VINES));
		AdvancementHolder harvestMoonstruckNectar = builder.save(consumer, SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(harvestMoonstruckNectar);
		builder.display(
			new ItemStack(SpectrumBlocks.BUDDING_ONYX.get()),
			Component.translatable("advancements.spectrum.create_budding_onyx.title"),
			Component.translatable("advancements.spectrum.create_budding_onyx.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("instilled_budding_onyx", SpectrumAdvancementCriteria.SPIRIT_INSTILLER_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumBlocks.BUDDING_ONYX.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_CREATE_BUDDING_ONYX, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectBloodOrchidPetal);
		builder.display(
			new ItemStack(SpectrumBlocks.BLOOD_ORCHID.get()),
			Component.translatable("advancements.spectrum.pluck_blood_orchid_petal.title"),
			Component.translatable("advancements.spectrum.pluck_blood_orchid_petal.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("plucked_blood_orchid", SpectrumAdvancementCriteria.BLOOD_ORCHID_PLUCKING.createCriterion(new BloodOrchidPluckingCriterion.Conditions(Optional.empty())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_PLUCK_BLOOD_ORCHID_PETAL, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(brewPowerfulPotionInPotionWorkshop);
		builder.display(
			new ItemStack(SpectrumBlocks.POTION_WORKSHOP.get()),
			Component.translatable("advancements.spectrum.potion_mastery.title"),
			Component.translatable("advancements.spectrum.potion_mastery.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("brewed_lasting_potion_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_LASTING_POTION_IN_POTION_WORKSHOP));
		builder.addCriterion("brewed_potion_with_four_effects_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_WITH_FOUR_EFFECTS_IN_POTION_WORKSHOP));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POWERFUL_POTION_IN_POTION_WORKSHOP));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_POTION_MASTERY, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(manifestMemory);
		builder.display(
			new ItemStack(SpectrumSkullBlock.MOB_HEADS.get(SpectrumSkullType.EGG_LAYING_WOOLY_PIG)),
			Component.translatable("advancements.spectrum.remember_egg_laying_wooly_pig.title"),
			Component.translatable("advancements.spectrum.remember_egg_laying_wooly_pig.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("hatch_egg_laying_wooly_pig", SpectrumAdvancementCriteria.MEMORY_MANIFESTING.createCriterion(new MemoryManifestingCriterion.Conditions(Optional.empty(), EntityPredicate.wrap(EntityPredicate.Builder.entity().of(SpectrumEntityTypes.EGG_LAYING_WOOLY_PIG.get()).build()))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_MANIFEST_MEMORY));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_REMEMBER_EGG_LAYING_WOOLY_PIG, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(collectStratine);
		builder.display(
			new ItemStack(SpectrumItems.CONSTRUCTORS_STAFF.get()),
			Component.translatable("advancements.spectrum.replace_block_with_itself.title"),
			Component.translatable("advancements.spectrum.replace_block_with_itself.description"),
			null,
			AdvancementType.CHALLENGE,
			true,
			true,
			true
		);
		builder.addCriterion("code_triggered", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		builder.save(consumer, SpectrumAdvancements.REPLACE_BLOCK_WITH_ITSELF, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildCinderhearthStructure);
		builder.display(
			new ItemStack(Items.DIAMOND),
			Component.translatable("advancements.spectrum.smelt_in_cinderhearth_with_yield_upgrades.title"),
			Component.translatable("advancements.spectrum.smelt_in_cinderhearth_with_yield_upgrades.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("smelted_in_cinderhearth_with_yield_upgrades", SpectrumAdvancementCriteria.CINDERHEARTH_SMELTING.createCriterion(new CinderhearthSmeltingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build(), ItemPredicate.Builder.item().build(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(1), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_CINDERHEARTH_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_SMELT_IN_CINDERHEARTH_WITH_YIELD_UPGRADES, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildCinderhearthStructure);
		builder.display(
			new ItemStack(SpectrumItems.PURE_IRON.get()),
			Component.translatable("advancements.spectrum.smelt_pure_resource_in_cinderhearth.title"),
			Component.translatable("advancements.spectrum.smelt_pure_resource_in_cinderhearth.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("smelted_pure_resource_in_cinderhearth", SpectrumAdvancementCriteria.CINDERHEARTH_SMELTING.createCriterion(new CinderhearthSmeltingCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(SpectrumItemTags.PURE_RESOURCES).build(), ItemPredicate.Builder.item().build(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_CINDERHEARTH_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_SMELT_PURE_RESOURCE_IN_CINDERHEARTH, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(highJumpWithTakeOffBelt);
		builder.display(
			new ItemStack(SpectrumItems.TAKE_OFF_BELT.get()),
			Component.translatable("advancements.spectrum.take_off_belt_overcharged.title"),
			Component.translatable("advancements.spectrum.take_off_belt_overcharged.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("high_jump", SpectrumAdvancementCriteria.TAKE_OFF_BELT_JUMP.createCriterion(new TakeOffBeltJumpCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build(), MinMaxBounds.Ints.exactly(9))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_TAKE_OFF_BELT_OVERCHARGED, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(drinkJadeWine);
		builder.display(
			new ItemStack(SpectrumItems.CHRYSOCOLLA.get()),
			Component.translatable("advancements.spectrum.tap_chrysocolla.title"),
			Component.translatable("advancements.spectrum.tap_chrysocolla.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("tapped_chrysocolla", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.CHRYSOCOLLA.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_PLANT_JADE_VINES));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_TAP_CHRYSOCOLLA, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(drinkJadeWine);
		builder.display(
			new ItemStack(SpectrumItems.JADE_WINE.get()),
			Component.translatable("advancements.spectrum.tap_sweetened_jade_wine.title"),
			Component.translatable("advancements.spectrum.tap_sweetened_jade_wine.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("tapped_sweetened_jade_wine", SpectrumAdvancementCriteria.TITRATION_BARREL_TAPPING.createCriterion(new TitrationBarrelTappingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.JADE_WINE.get()).withSubPredicate(SpectrumItemSubPredicateTypes.SWEETENED, new SweetenedPredicate(true)).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_PLANT_JADE_VINES));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_TAP_SWEETENED_JADE_WINE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(createPastelNetwork);
		builder.display(
			new ItemStack(SpectrumBlocks.ITEM_STORAGE_NODE.get()),
			Component.translatable("advancements.spectrum.upgrade_pastel_node.title"),
			Component.translatable("advancements.spectrum.upgrade_pastel_node.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("applied_any_upgrade", SpectrumAdvancementCriteria.PASTEL_NODE_UPGRADING.createCriterion(new PastelNodeUpgradeCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK));
		AdvancementHolder upgradePastelNode = builder.save(consumer, SpectrumAdvancements.MIDGAME_UPGRADE_PASTEL_NODE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(upgradePastelNode);
		builder.display(
			new ItemStack(SpectrumBlocks.CONNECTION_NODE.get()),
			Component.translatable("advancements.spectrum.upgrade_pastel_node_lamp.title"),
			Component.translatable("advancements.spectrum.upgrade_pastel_node_lamp.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("applied_resonance_shard", SpectrumAdvancementCriteria.PASTEL_NODE_UPGRADING.createCriterion(new PastelNodeUpgradeCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(SpectrumItems.PURE_GLOWSTONE.get()).build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_UPGRADE_PASTEL_NODE_LAMP, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(upgradePastelNode);
		builder.display(
			new ItemStack(SpectrumBlocks.ITEM_SENDER_NODE.get()),
			Component.translatable("advancements.spectrum.upgrade_pastel_node_throughput.title"),
			Component.translatable("advancements.spectrum.upgrade_pastel_node_throughput.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("applied_resonance_shard", SpectrumAdvancementCriteria.PASTEL_NODE_UPGRADING.createCriterion(new PastelNodeUpgradeCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(SpectrumItems.RESONANCE_SHARD.get()).build())));
		builder.addCriterion("applied_pure_malachite", SpectrumAdvancementCriteria.PASTEL_NODE_UPGRADING.createCriterion(new PastelNodeUpgradeCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(SpectrumItems.PURE_MALACHITE.get()).build())));
		builder.addCriterion("applied_pure_bloodstone", SpectrumAdvancementCriteria.PASTEL_NODE_UPGRADING.createCriterion(new PastelNodeUpgradeCriterion.Conditions(Optional.empty(), ItemPredicate.Builder.item().of(SpectrumItems.PURE_BLOODSTONE.get()).build())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_UPGRADE_PASTEL_NODE_THROUGHPUT, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(buildAdvancedPedestalStructure);
		builder.display(
			new ItemStack(SpectrumBlocks.UPGRADE_SPEED.get()),
			Component.translatable("advancements.spectrum.use_all_pedestal_upgrades.title"),
			Component.translatable("advancements.spectrum.use_all_pedestal_upgrades.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("used_all", SpectrumAdvancementCriteria.UPGRADE_PLACING.createCriterion(new UpgradePlacingCriterion.Conditions(Optional.empty(), Optional.of(BlockPredicate.Builder.block().of(SpectrumBlockTags.PEDESTALS).build()), MinMaxBounds.Ints.exactly(4), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_USE_ALL_PEDESTAL_UPGRADES, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(craftBottleOfDecayAway);
		builder.display(
			new ItemStack(Items.SCULK_SENSOR),
			Component.translatable("advancements.spectrum.use_decay_away_on_sculk.title"),
			Component.translatable("advancements.spectrum.use_decay_away_on_sculk.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("used_decay_away_on_sculk", CriteriaTriggers.ITEM_USED_ON_BLOCK.createCriterion(new ItemUsedOnLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(ContextAwarePredicate.create(AllOfCondition.allOf(
			LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(Blocks.SCULK, Blocks.SCULK_VEIN, Blocks.SCULK_CATALYST, Blocks.SCULK_SHRIEKER, Blocks.SCULK_SENSOR))),
			MatchTool.toolMatches(ItemPredicate.Builder.item().of(SpectrumItems.BOTTLE_OF_DECAY_AWAY.get()))
		).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_CRAFT_BOTTLE_OF_DECAY_AWAY));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_USE_DECAY_AWAY_ON_SCULK, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(breakDecayedBedrock);
		builder.display(
			new ItemStack(SpectrumItems.BEDROCK_CHESTPLATE.get()),
			Component.translatable("advancements.spectrum.wear_complete_set_of_bedrock_armor.title"),
			Component.translatable("advancements.spectrum.wear_complete_set_of_bedrock_armor.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("wears_complete_set_of_bedrock_armor", CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.of(EntityPredicate.wrap(EntityPredicate.Builder.entity().equipment(EntityEquipmentPredicate.Builder.equipment().head(ItemPredicate.Builder.item().of(SpectrumItems.BEDROCK_HELMET.get())).chest(ItemPredicate.Builder.item().of(SpectrumItems.BEDROCK_CHESTPLATE.get())).legs(ItemPredicate.Builder.item().of(SpectrumItems.BEDROCK_LEGGINGS.get())).feet(ItemPredicate.Builder.item().of(SpectrumItems.BEDROCK_BOOTS.get())).build()).build())), InventoryChangeTrigger.TriggerInstance.Slots.ANY, List.of())));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		builder.save(consumer, SpectrumAdvancements.MIDGAME_WEAR_COMPLETE_SET_OF_BEDROCK_ARMOR, helper);
		
	}
	
}
