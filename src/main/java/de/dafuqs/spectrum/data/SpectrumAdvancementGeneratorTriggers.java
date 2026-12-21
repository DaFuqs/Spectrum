package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.ConfirmationButtonPressedCriterion;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorTriggers {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementCriteria.CONFIRMATION_BUTTON_PRESSED.createCriterion(new ConfirmationButtonPressedCriterion.Conditions(Optional.empty(), Optional.of("confirm_drinking_age"))));
		builder.save(consumer, SpectrumCommon.locate("triggers/confirmed_drinking_age"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/amethyst_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/azurite_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/azurite_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/citrine_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/clover_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/clover_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_dike_gate_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_color_mixing_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page3"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/downstone_fragments_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/downstone_fragments_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/dragonbone_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/dragonbone_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/fading_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/fading_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/failing_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/failing_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/malachite_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/malachite_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/mermaids_gems_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/mermaids_gems_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/midnight_chip_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/midnight_chip_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/moonstone_cores_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/moonstone_cores_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/nightdew_sprout_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/nightdew_sprout_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/paltaeria_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/paltaeria_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/quitoxic_reeds_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/quitoxic_reeds_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/radiating_ender_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/radiating_ender_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonance_shards_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonance_shards_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_resonant_lily")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonant_lily_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_resonant_lily")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonant_lily_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/ruin_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/ruin_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/shimmerstone_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/shimmerstone_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/stargazing_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/stargazing_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/storm_stones_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/storm_stones_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/stratine_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/stratine_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		builder.save(consumer, SpectrumCommon.locate("triggers/hints/topaz_page0"), helper);
		
	}
	
}
