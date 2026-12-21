package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.ConfirmationButtonPressedCriterion;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorTriggers {
	
	public static void generate(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementCriteria.CONFIRMATION_BUTTON_PRESSED.createCriterion(new ConfirmationButtonPressedCriterion.Conditions(Optional.empty(), Optional.of("confirm_drinking_age"))));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AMETHYST));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_AMETHYST_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_AZURITE_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_AZURITE_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_CITRINE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_CITRINE_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_CLOVER_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_CLOVER_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_ENTER_CONSERVATORY_REMNANT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_DIKE_GATE_CONSERVATORY_REMNANT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_COLOR_MIXING_CONSERVATORY_REMNANT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE2, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE3, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_DOWNSTONE_FRAGMENTS_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_DOWNSTONE_FRAGMENTS_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_DRAGONBONE_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_DRAGONBONE_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_VEGETAL));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_FADING_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_VEGETAL));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_FADING_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_FAILING_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_FAILING_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MALACHITE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MALACHITE_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MALACHITE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MALACHITE_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MERMAIDS_GEMS_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MERMAIDS_GEMS_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MIDNIGHT_CHIP_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MIDNIGHT_CHIP_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MOONSTONE_CORES_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_MOONSTONE_CORES_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_NIGHTDEW_SPROUT_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_NIGHTDEW_SPROUT_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_PALTAERIA_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_PALTAERIA_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_QUITOXIC_REEDS_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_QUITOXIC_REEDS_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RADIATING_ENDER_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RADIATING_ENDER_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RESONANCE_SHARDS_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RESONANCE_SHARDS_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_RESONANT_LILY));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RESONANT_LILY_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_RESONANT_LILY));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RESONANT_LILY_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RUIN_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_DECAYED_BEDROCK));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_RUIN_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_SHIMMERSTONE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_SHIMMERSTONE_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_SHIMMERSTONE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_SHIMMERSTONE_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_STARGAZING_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_STARGAZING_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_STORM_STONES_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_STORM_STONES_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_STRATINE_PAGE0, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_STRATINE_PAGE1, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_TOPAZ));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumAdvancements.TRIGGERS_HINTS_TOPAZ_PAGE0, helper);
		
	}
	
}
