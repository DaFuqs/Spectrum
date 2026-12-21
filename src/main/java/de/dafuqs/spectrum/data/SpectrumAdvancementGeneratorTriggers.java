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
		AdvancementHolder confirmedDrinkingAge = builder.save(consumer, SpectrumCommon.locate("triggers/confirmed_drinking_age"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsamethystPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/amethyst_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsazuritePage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/azurite_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsazuritePage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/azurite_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintscitrinePage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/citrine_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintscloverPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/clover_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintscloverPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/clover_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsconservatoryRemnantsPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_dike_gate_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsconservatoryRemnantsPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_color_mixing_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsconservatoryRemnantsPage2 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsconservatoryRemnantsPage3 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/conservatory_remnants_page3"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsdownstoneFragmentsPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/downstone_fragments_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsdownstoneFragmentsPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/downstone_fragments_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsdragonbonePage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/dragonbone_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsdragonbonePage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/dragonbone_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsfadingPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/fading_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsfadingPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/fading_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsfailingPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/failing_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsfailingPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/failing_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmalachitePage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/malachite_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmalachitePage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/malachite_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmermaidsGemsPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/mermaids_gems_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmermaidsGemsPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/mermaids_gems_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmidnightChipPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/midnight_chip_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmidnightChipPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/midnight_chip_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmoonstoneCoresPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/moonstone_cores_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsmoonstoneCoresPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/moonstone_cores_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsnightdewSproutPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/nightdew_sprout_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsnightdewSproutPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/nightdew_sprout_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintspaltaeriaPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/paltaeria_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintspaltaeriaPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/paltaeria_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsquitoxicReedsPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/quitoxic_reeds_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsquitoxicReedsPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/quitoxic_reeds_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsradiatingEnderPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/radiating_ender_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsradiatingEnderPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/radiating_ender_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsresonanceShardsPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonance_shards_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsresonanceShardsPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonance_shards_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_resonant_lily")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsresonantLilyPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonant_lily_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_resonant_lily")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsresonantLilyPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/resonant_lily_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsruinPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/ruin_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsruinPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/ruin_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsshimmerstonePage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/shimmerstone_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsshimmerstonePage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/shimmerstone_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsstargazingPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/stargazing_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsstargazingPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/stargazing_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsstormStonesPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/storm_stones_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsstormStonesPage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/storm_stones_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsstratinePage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/stratine_page0"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintsstratinePage1 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/stratine_page1"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("hint_purchased", CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()));
		builder.addCriterion("advancement_gotten", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("hint_purchased", "advancement_gotten")));
		AdvancementHolder hintstopazPage0 = builder.save(consumer, SpectrumCommon.locate("triggers/hints/topaz_page0"), helper);
		
	}
	
}
