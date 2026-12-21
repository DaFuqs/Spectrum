package de.dafuqs.spectrum.data.advancement;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.registries.SpectrumAdvancements;
import net.minecraft.advancements.*;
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

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_AZURITE, consumer, helper,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_wireless_redstone_ruin", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT));
		builder.addCriterion("entered_undergrowth_manor", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_FIND_UNDERGROWTH_MANOR));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_wireless_redstone_ruin", "entered_undergrowth_manor")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_BLOOD_ORCHID_PETALS, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_GRASS, consumer, helper,
			SpectrumAdvancements.ROOT_COLOR_GRASS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_SAPLINGS_CMY, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_CMY, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_BLACK, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_WHITE, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("build_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.addCriterion("collected_dragonbone_chunk", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_DRAGONBONE_CHUNK));
		builder.addCriterion("broke_cracked_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE));
		builder.requirements(new AdvancementRequirements(List.of(List.of("build_complex_pedestal_structure"), List.of("collected_dragonbone_chunk", "broke_cracked_dragonbone"))));
		builder.save(consumer, SpectrumAdvancements.REVEAL_DRAGONBONE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_FOUR_LEAF_CLOVER, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT
		);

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

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_MALACHITE, consumer, helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_MERMAIDS_BRUSH, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_PALTAERIA, consumer, helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_PRISM_SCALE, consumer, helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PRISM_SCALE,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_QUITOXIC_REEDS, consumer, helper,
			SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_RADIATING_ENDER, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_SHIMMERSTONE, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_USING_PEDESTAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_STORM_STONES, consumer, helper,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_STRATINE, consumer, helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS, consumer, helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP,
			SpectrumAdvancements.MIDGAME
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.APPLY_CONFLICTING_ENCHANTMENTS, consumer, helper,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.FOURTH_BREWING_SLOT, consumer, helper,
			SpectrumAdvancements.MIDGAME_POTION_MASTERY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.HOSTILE_MEMORIZING, consumer, helper,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_INK_USE, consumer, helper,
			SpectrumAdvancements.MIDGAME
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.OVERENCHANTING, consumer, helper,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.PAINTBRUSH_COLORING, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.PAINTBRUSH_INK_SLINGING, consumer, helper,
			SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES, consumer, helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_SHOOTING_STARS, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_ALL_BASIC_PIGMENTS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.SPAWNER_CREATURE_CHANGE, consumer, helper,
			SpectrumAdvancements.SPAWNER_MANIPULATION,
			SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.SPAWNER_MANIPULATION, consumer, helper,
			SpectrumAdvancements.LATEGAME_BREAK_SPAWNER_WITH_RESONANCE_TOOL
		);

	}

}
