package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorMilestones {

	public static void generate(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {

		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_COLOR_MIXING_CONSERVATORY_REMNANT));
		builder.addCriterion("collected_amaranth", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_AMARANTH));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_color_mixing_conservatory_remnant", "collected_amaranth")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_AMARANTH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		builder.save(consumer, SpectrumAdvancements.REVEAL_AZURITE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_wireless_redstone_ruin", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT));
		builder.addCriterion("entered_undergrowth_manor", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_FIND_UNDERGROWTH_MANOR));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_wireless_redstone_ruin", "entered_undergrowth_manor")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_BLOOD_ORCHID_PETALS, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("colored_grass", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLOR_GRASS));
		builder.save(consumer, SpectrumAdvancements.REVEAL_COLORED_GRASS, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_VEGETAL));
		builder.save(consumer, SpectrumAdvancements.REVEAL_COLORED_SAPLINGS_CMY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_colored_sapling", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING));
		builder.save(consumer, SpectrumAdvancements.REVEAL_COLORED_TREES_CMY, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_BLACK,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_WHITE,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("build_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.addCriterion("collected_dragonbone_chunk", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_DRAGONBONE_CHUNK));
		builder.addCriterion("broke_cracked_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE));
		builder.requirements(new AdvancementRequirements(List.of(List.of("build_complex_pedestal_structure"), List.of("collected_dragonbone_chunk", "broke_cracked_dragonbone"))));
		builder.save(consumer, SpectrumAdvancements.REVEAL_DRAGONBONE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_PIGMENT));
		builder.save(consumer, SpectrumAdvancements.REVEAL_FOUR_LEAF_CLOVER, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_frostbite_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_RESOURCE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_liquid_crystal", "collected_frostbite_resource")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_FROSTBITE_RESOURCES, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_incandescent_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_liquid_crystal", "collected_incandescent_resource")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_INCANDESCENT_RESOURCES, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.REVEAL_MALACHITE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM));
		builder.save(consumer, SpectrumAdvancements.REVEAL_MERMAIDS_BRUSH, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.REVEAL_PALTAERIA, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_PRISM_SCALE,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PRISM_SCALE,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_basic_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.REVEAL_QUITOXIC_REEDS, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER));
		builder.save(consumer, SpectrumAdvancements.REVEAL_RADIATING_ENDER, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_using_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_CRAFT_USING_PEDESTAL));
		builder.save(consumer, SpectrumAdvancements.REVEAL_SHIMMERSTONE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		builder.save(consumer, SpectrumAdvancements.REVEAL_STORM_STONES, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.REVEAL_STRATINE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP,
			SpectrumAdvancements.MIDGAME
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumAdvancements.APPLY_CONFLICTING_ENCHANTMENTS, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_potion_mastery", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_POTION_MASTERY));
		builder.save(consumer, SpectrumAdvancements.FOURTH_BREWING_SLOT, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumAdvancements.HOSTILE_MEMORIZING, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_midgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_INK_USE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumAdvancements.OVERENCHANTING, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_PIGMENT));
		builder.save(consumer, SpectrumAdvancements.PAINTBRUSH_COLORING, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("filled_ink_container", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER));
		builder.save(consumer, SpectrumAdvancements.PAINTBRUSH_INK_SLINGING, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES,
			SpectrumCommon.locate("__wip")
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_something_brown", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_ALL_BASIC_PIGMENTS));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_SHOOTING_STARS, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.SPAWNER_CREATURE_CHANGE,
			consumer,
			helper,
			SpectrumAdvancements.SPAWNER_MANIPULATION,
			SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("broken_spawner_with_resonance_tool", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_BREAK_SPAWNER_WITH_RESONANCE_TOOL));
		builder.save(consumer, SpectrumAdvancements.SPAWNER_MANIPULATION, helper);

	}

}
