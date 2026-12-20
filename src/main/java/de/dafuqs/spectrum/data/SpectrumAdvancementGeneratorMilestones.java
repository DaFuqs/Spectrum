package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorMilestones {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_color_mixing_conservatory_remnant")));
		builder.addCriterion("collected_amaranth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_color_mixing_conservatory_remnant", "collected_amaranth")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_amaranth"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_azurite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_wireless_redstone_ruin", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant")));
		builder.addCriterion("entered_undergrowth_manor", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/find_undergrowth_manor")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_wireless_redstone_ruin", "entered_undergrowth_manor")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_blood_orchid_petals"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("colored_grass", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("color_grass")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_colored_grass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_colored_saplings_cmy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_colored_trees_cmy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_colored_trees_k"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_colored_sapling")));
		builder.addCriterion("build_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_colored_trees_w"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("build_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_dragonbone_chunk", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_dragonbone_chunk")));
		builder.addCriterion("broke_cracked_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("build_complex_pedestal_structure"), List.of("collected_dragonbone_chunk", "broke_cracked_dragonbone"))));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_dragonbone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_four_leaf_clover"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_frostbite_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_resource")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_liquid_crystal", "collected_frostbite_resource")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_frostbite_resources"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_incandescent_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_incandescent_resource")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_liquid_crystal", "collected_incandescent_resource")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_incandescent_resources"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_malachite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_mermaids_brush"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_paltaeria"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_prism_scale", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_prism_scale")));
		builder.addCriterion("collected_amaranth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_prism_scale"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_basic_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_basic_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_quitoxic_reeds"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_radiating_ender"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_using_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_using_pedestal")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_shimmerstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_storm_stones"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.save(consumer, SpectrumCommon.locate("milestones/reveal_stratine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/potion_workshop")));
		builder.addCriterion("reached_midgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/spectrum_midgame")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_complex_reagents"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_conflicted_enchanting_with_enchanter"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_potion_mastery", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/potion_mastery")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_fourth_potion_workshop_reagent_slot"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_hostile_memorizing"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_midgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/spectrum_midgame")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_ink_use"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_overenchanting_with_enchanter"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_paintbrush_coloring"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("filled_ink_container", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/fill_ink_container")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_paintbrush_ink_slinging"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_memories", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/memories")));
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_remembering_boss_memories"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_something_brown", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_shooting_stars"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_spawner_manipulation", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_spawner_manipulation")));
		builder.addCriterion("collected_downstone_fragments", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_spawner_creature_change"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("broken_spawner_with_resonance_tool", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/break_spawner_with_resonance_tool")));
		builder.save(consumer, SpectrumCommon.locate("milestones/unlock_spawner_manipulation"), helper);
		
	}
	
}
