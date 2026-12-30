package de.dafuqs.spectrum.data.advancement;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorMilestones implements AdvancementProvider.AdvancementGenerator {

	@Override
	public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {

		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_color_mixing_conservatory_remnant", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_COLOR_MIXING_CONSERVATORY_REMNANT));
		builder.addCriterion("collected_amaranth", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_AMARANTH));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_color_mixing_conservatory_remnant", "collected_amaranth")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_AMARANTH, helper);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_AZURITE, consumer, helper,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("solved_wireless_redstone_ruin", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT));
		builder.addCriterion("entered_undergrowth_manor", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.LATEGAME_FIND_UNDERGROWTH_MANOR));
		builder.requirements(AdvancementRequirements.anyOf(List.of("solved_wireless_redstone_ruin", "entered_undergrowth_manor")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_BLOOD_ORCHID_PETALS, helper);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_GRASS, consumer, helper,
			SpectrumAdvancements.ROOT_COLOR_GRASS
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_SAPLINGS_CMY, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_CMY, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_BLACK, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_COLORED_TREES_WHITE, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_COLORED_SAPLING,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("build_complex_pedestal_structure", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.addCriterion("collected_dragonbone_chunk", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_DRAGONBONE_CHUNK));
		builder.addCriterion("broke_cracked_dragonbone", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE));
		builder.requirements(new AdvancementRequirements(List.of(List.of("build_complex_pedestal_structure"), List.of("collected_dragonbone_chunk", "broke_cracked_dragonbone"))));
		builder.save(consumer, SpectrumAdvancements.REVEAL_DRAGONBONE, helper);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_FOUR_LEAF_CLOVER, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_frostbite_resource", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_RESOURCE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_liquid_crystal", "collected_frostbite_resource")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_FROSTBITE_RESOURCES, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_incandescent_resource", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_liquid_crystal", "collected_incandescent_resource")));
		builder.save(consumer, SpectrumAdvancements.REVEAL_INCANDESCENT_RESOURCES, helper);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_MALACHITE, consumer, helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_MERMAIDS_BRUSH, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_PALTAERIA, consumer, helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_PRISM_SCALE, consumer, helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PRISM_SCALE,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_QUITOXIC_REEDS, consumer, helper,
			SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_RADIATING_ENDER, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_SHIMMERSTONE, consumer, helper,
			SpectrumAdvancements.ROOT_CRAFT_USING_PEDESTAL
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_STORM_STONES, consumer, helper,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.REVEAL_STRATINE, consumer, helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS, consumer, helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP,
			SpectrumAdvancements.MIDGAME
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.APPLY_CONFLICTING_ENCHANTMENTS, consumer, helper,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.FOURTH_BREWING_SLOT, consumer, helper,
			SpectrumAdvancements.MIDGAME_POTION_MASTERY
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.HOSTILE_MEMORIZING, consumer, helper,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_INK_USE, consumer, helper,
			SpectrumAdvancements.MIDGAME
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.OVERENCHANTING, consumer, helper,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.PAINTBRUSH_COLORING, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.PAINTBRUSH_INK_SLINGING, consumer, helper,
			SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES, consumer, helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_SHOOTING_STARS, consumer, helper,
			SpectrumAdvancements.ROOT_COLLECT_ALL_BASIC_PIGMENTS
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.SPAWNER_CREATURE_CHANGE, consumer, helper,
			SpectrumAdvancements.SPAWNER_MANIPULATION,
			SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS
		);

		SpectrumAdvancementProvider.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.SPAWNER_MANIPULATION, consumer, helper,
			SpectrumAdvancements.LATEGAME_BREAK_SPAWNER_WITH_RESONANCE_TOOL
		);

	}

}
