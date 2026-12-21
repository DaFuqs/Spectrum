package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.*;
import de.dafuqs.revelationary.advancement_criteria.AdvancementCountCriterion;
import de.dafuqs.revelationary.api.advancements.AdvancementCriteria;
import net.minecraft.world.item.*;
import net.minecraft.advancements.critereon.*;
import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorUnlocks {

	public static void generate(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		generateRoot(consumer, helper);
		generateAmpoules(consumer, helper);
		generateBlocks(consumer, helper);
		generateColoredLamps(consumer, helper);
		generateColoredSaplings(consumer, helper);
		generateColoredSymbolics(consumer, helper);
		generateEnchantments(consumer, helper);
		generateEquipment(consumer, helper);
		generateFood(consumer, helper);
		generateGemstoneChimes(consumer, helper);
		generateGemstoneLights(consumer, helper);
		generateGlowblocks(consumer, helper);
		generateHeadFusion(consumer, helper);
		generateItems(consumer, helper);
		generateMalachite(consumer, helper);
		generatePastelNetwork(consumer, helper);
		generatePotions(consumer, helper);
		generatePylons(consumer, helper);
		generateReagents(consumer, helper);
		generateRedstone(consumer, helper);
		generateResources(consumer, helper);
		generateTrinkets(consumer, helper);
		generateUpgrades(consumer, helper);
		generateWeather(consumer, helper);
	}

	private static void generateRoot(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ADVANCEMENT_SYNCING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_BUILD_FUSION_SHRINE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FILTERING,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE,
			SpectrumAdvancements.UNLOCKS_BLOCKS_BLACK_HOLE_CHEST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MEMORY_TO_HEAD,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER,
			SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENDGAME));
		builder.save(consumer, SpectrumAdvancements.MYSTERIOUS_LOCKET_SOCKETING, helper);
	}

	private static void generateAmpoules(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_AMPOULES_PURE_AZURITE_AMPOULE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_AZURITE_AMPOULE,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.MIDGAME_GROW_AZURITE_IN_CRYSTALLARIEUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_AMPOULES_PURE_BLOODSTONE_AMPOULE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_BLOODSTONE_AMPOULE,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.ROOT_GROW_BLOODSTONE_IN_CRYSTALLARIEUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_AMPOULES_PURE_MALACHITE_AMPOULE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_MALACHITE_AMPOULE,
			SpectrumAdvancements.COLLECT_MALACHITE,
			SpectrumAdvancements.LATEGAME_GROW_MALACHITE_IN_CRYSTALLARIEUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_AZURITE_AMPOULE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_AZURITE,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA,
			SpectrumAdvancements.STRIKE_UP_HUMMINGSTONE_HYMN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_BLOODSTONE_AMPOULE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_RAW_BLOODSTONE,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA,
			SpectrumAdvancements.STRIKE_UP_HUMMINGSTONE_HYMN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_MALACHITE_AMPOULE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_MALACHITE,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA,
			SpectrumAdvancements.STRIKE_UP_HUMMINGSTONE_HYMN
		);
	}

	private static void generateBlocks(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_ARCANE_CHARGES,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_COLLECT_STRATINE,
			SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_BLACK_HOLE_CHEST,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_BLACKSLAG_SHIMMERSTONE_LIGHT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS,
			SpectrumAdvancements.HIDDEN_COLLECT_BLACKSLAG
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_BLOCK_FLOODER,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_CYAN,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GREEN,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_BLOOD_ORCHID,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_COLLECT_RESONANT_LILY,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL,
			SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_BUDDING_ONYX,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE,
			SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_CINDERHEARTH,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_CINDERHEARTH_BLAZING,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.HIDDEN_COLLECT_BLAZING_CRYSTAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_CMY_PEDESTAL,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_ALL_BASIC_SHARDS,
			SpectrumAdvancements.ROOT_CRAFT_USING_PEDESTAL
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_INK_USE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_COLOR_PICKER, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("colored_spore_blossom", SpectrumAdvancementCriteria.BLOCK_COLORED.createCriterion(new BlockColoredCriterion.Conditions(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlockTags.COLORED_SPORE_BLOSSOMS))).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_SPECTRUM));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_COLORED_SPORE_BLOSSOMS, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_COMPACTING_CHEST,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_TOPAZ
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTAL_APOTHECARY, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH_CRYSTAL,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_DAYDREAMER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE,
			SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_DRAGONROT_BUCKET,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_EGG_LAYING_WOOLY_PIG_HEAD,
			consumer,
			helper,
			SpectrumAdvancements.CREATE_MIDNIGHT_ABERRATION,
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_ENCHANTER,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ENTER_LIQUID_CRYSTAL,
			SpectrumAdvancements.MIDGAME_COLLECT_STRATINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_ENDER_BLOCKS,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_ENDER_GLASS,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_ETHEREAL_PLATFORM,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STRATINE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_FABRICATION_CHEST, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_FUSION_SHRINE,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_ALL_BASIC_PIGMENTS_BESIDES_BROWN,
			SpectrumAdvancements.ROOT_CRAFT_CMY_PEDESTAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_HEARTBOUND_CHEST,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_IDOLS,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_enchanter", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_ENCHANTER));
		builder.addCriterion("unlocked_spirit_instiller", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_SPIRIT_INSTILLER));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_enchanter", "unlocked_spirit_instiller")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_ITEM_BOWL, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_ITEM_ROUNDEL,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.ROOT_ENTER_COLOR_MIXING_CONSERVATORY_REMNANT
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_KINDLING_MEMORY,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_TOPAZ));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_CITRINE));
		builder.addCriterion("collected_blaze_rod", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("nether/obtain_blaze_rod")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_LAVA_SPONGE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_via_staff_of_remembrance", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_ITEMS_STAFF_OF_REMEMBRANCE));
		builder.addCriterion("unlocked_via_mob_head", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES_VIA_MOB_HEAD));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_via_staff_of_remembrance", "unlocked_via_mob_head")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_MEMORIES_VIA_MOB_HEAD,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER,
			SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_MIDNIGHT_ABERRATION,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_MIDNIGHT_SOLUTION,
			consumer,
			helper,
			SpectrumAdvancements.CREATE_MIDNIGHT_ABERRATION,
			SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_treasure_hunter", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENCHANTMENTS_TREASURE_HUNTER));
		builder.addCriterion("unlocked_memory_to_head_recipe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_MEMORY_TO_HEAD));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_treasure_hunter", "unlocked_memory_to_head_recipe")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_MOB_HEADS, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_MOONSTONE_SEMI_PERMEABLE_GLASS,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_OMINOUS_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_PARTICLE_SPAWNER,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT,
			SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT,
			SpectrumAdvancements.ROOT_COLLECT_ALL_BASIC_PIGMENTS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_PRESENT,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_PRIMORDIAL_BRAZIER,
			consumer,
			helper,
			SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("interacted_with_doombloom", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.INTERACT_WITH_DOOMBLOOM));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_PRIMORDIAL_CAMPFIRE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("created_pure_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_GROW_AZURITE_IN_CRYSTALLARIEUM));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_PURE_PASTEL_NETWORK, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_RADIANT_GLASS,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_SPIRIT_INSTILLER,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_AZURITE,
			SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_INK_USE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_BLOCKS_TINTING_STATION, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_TWILL,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER,
			SpectrumAdvancements.MIDGAME_FILL_INK_CONTAINER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_UNIVERSE_SPYHOLE,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER,
			SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_BLOCKS_VANTACLAST,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TWILL,
			SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP
		);
	}

	private static void generateColoredLamps(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_ANY_COLORED_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.ROOT_COLLECT_PIGMENT
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_BLACK_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLACK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_BLUE_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLUE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_BROWN_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_CYAN_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_CYAN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_GRAY_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_GREEN_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GREEN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_LIGHT_BLUE_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_LIGHT_GRAY_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_LIME_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIME
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_MAGENTA_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_MAGENTA
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_ORANGE_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_PINK_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PINK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_PURPLE_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PURPLE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_RED_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_RED
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_WHITE_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_LAMPS_YELLOW_LAMP,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_YELLOW
		);
	}

	private static void generateColoredSaplings(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_BLACK_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.CREATE_ONYX
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_BLUE_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_BROWN_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE,
			SpectrumAdvancements.CREATE_ONYX
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_CYAN_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_TOPAZ
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_GRAY_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.CREATE_ONYX,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_GREEN_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_LIGHT_BLUE_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_LIGHT_GRAY_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.CREATE_ONYX,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_LIME_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_MAGENTA_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_ORANGE_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_PINK_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_PURPLE_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_RED_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_WHITE_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_COLORED_SAPLINGS_YELLOW_SAPLING,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.COLLECT_CITRINE
		);
	}

	private static void generateColoredSymbolics(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_any_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_PIGMENT));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_ANY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_black_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLACK));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BLACK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLUE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BLUE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_BROWN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_CYAN));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_CYAN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_GRAY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_green_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GREEN));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_GREEN, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_light_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIGHT_BLUE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIGHT_GRAY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIME));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_LIME, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_magenta_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_MAGENTA));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_MAGENTA, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_ORANGE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pink_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PINK));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_PINK, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PURPLE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_PURPLE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_red_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_RED));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_RED, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_WHITE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_yellow_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_YELLOW));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_COLORED_SYMBOLICS_YELLOW, helper);
	}

	private static void generateEnchantments(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM));
		builder.addCriterion("collected_heart_of_the_sea", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.HEART_OF_THE_SEA).build()));
		builder.save(consumer, SpectrumAdvancements.ENCHANTMENTS_BIG_CATCH, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_CLOVERS_FAVOR,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_DISARMING,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE,
			SpectrumAdvancements.MIDGAME_COLLECT_STRATINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_EXUBERANCE,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_FIRST_STRIKE,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_GHAST_TEAR
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_FOUNDRY,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_IMPROVED_CRITICAL,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLACK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_INDESTRUCTIBLE,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE,
			SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_INERTIA,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_INEXORABLE,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE,
			SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM,
			SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.ENCHANTMENTS_INVENTORY_INSERTION, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_PEST_CONTROL,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_RAZING_CRAFTING,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY,
			SpectrumAdvancements.MIDGAME_CRAFT_BOTTLE_OF_RUIN,
			SpectrumAdvancements.HIDDEN_COLLECT_DRAGONBONE_CHUNK
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_razing_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_RAZING_CRAFTING));
		builder.addCriterion("unlocked_dragonrending_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRAGONRENDING_PICKAXE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_razing_crafting", "unlocked_dragonrending_pickaxe")));
		builder.save(consumer, SpectrumAdvancements.ENCHANTMENTS_RAZING, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_RESONANCE_CRAFTING,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.STRIKE_UP_HUMMINGSTONE_HYMN
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_resonance_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_RESONANCE_CRAFTING));
		builder.addCriterion("unlocked_resonant_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_RESONANT_PICKAXE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_resonance_crafting", "unlocked_resonant_pickaxe")));
		builder.save(consumer, SpectrumAdvancements.ENCHANTMENTS_RESONANCE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_SERENDIPITY_REEL,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH_CRYSTAL
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.ENCHANTMENTS_SNIPING, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_STEADFAST,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_TIGHT_GRIP,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_TREASURE_HUNTER,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_VANILLA_CURSES,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_DAMAGE,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_LUCK,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_PROJECTILE,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_VANILLA_PROJECTILE_INFINITY,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_PROTECTION,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.BREAK_DECAYED_BEDROCK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_QUITOXIC,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_VANILLA_SILK_TOUCH,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_SWIFT_SNEAK,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_TREASURE,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		builder.addCriterion("entered_trial_chamber", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("minecraft:adventure/minecraft_trials_edition")));
		builder.save(consumer, SpectrumAdvancements.ENCHANTMENTS_VANILLA_TRIAL, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_BREACHING,
			consumer,
			helper,
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_TRIAL,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_TRIAL_TREASURE,
			consumer,
			helper,
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_TRIAL,
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_TREASURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_TRIDENT,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_VANILLA_TRIDENT_CHANNELING,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_UNBREAKING,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.BREAK_DECAYED_BEDROCK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_WATER,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.ENCHANTMENTS_VANILLA_WATER_LUCK,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BUILD_ENCHANTING_STRUCTURE));
		builder.addCriterion("has_chorus_flower", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.CHORUS_FLOWER).build()));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_VOIDING_CRAFTING, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_voiding_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_VOIDING_CRAFTING));
		builder.addCriterion("unlocked_oblivion_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_OBLIVION_PICKAXE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_voiding_crafting", "unlocked_oblivion_pickaxe")));
		builder.save(consumer, SpectrumAdvancements.ENCHANTMENTS_VOIDING, helper);
	}

	private static void generateEquipment(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_tender_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_TENDER_PICKAXE));
		builder.addCriterion("unlocked_lucky_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_LUCKY_PICKAXE));
		builder.addCriterion("unlocked_razor_falchion", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_RAZOR_FALCHION));
		builder.addCriterion("unlocked_oblivion_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_OBLIVION_PICKAXE));
		builder.addCriterion("unlocked_resonant_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_RESONANT_PICKAXE));
		builder.addCriterion("unlocked_dragonrending_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRAGONRENDING_PICKAXE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_tender_pickaxe", "unlocked_lucky_pickaxe", "unlocked_razor_falchion", "unlocked_oblivion_pickaxe", "unlocked_resonant_pickaxe", "unlocked_dragonrending_pickaxe")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_EQUIPMENT_ANY_PREENCHANTED_TOOL, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_BEDROCK_TOOLS,
			consumer,
			helper,
			SpectrumAdvancements.BREAK_DECAYED_BEDROCK,
			SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRACONIC_TWINSWORD,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_RAW_BLOODSTONE,
			SpectrumAdvancements.REVEAL_BLOOD_ORCHID_PETALS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRAGONRENDING_PICKAXE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE,
			SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_DREAMFLAYER,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH_CRYSTAL,
			SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_EARLY_ELYTRA,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_CRAFT_CMY_PEDESTAL,
			SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT,
			SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_basic_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_BASIC_PEDESTAL_STRUCTURE));
		builder.addCriterion("collected_ender_eye", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_ENDER_EYE));
		builder.addCriterion("collected_nautilus_shell", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_VANILLA_NAUTILUS_SHELL));
		builder.addCriterion("collected_phantom_membrane", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE));
		builder.addCriterion("collected_ghast_tear", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_GHAST_TEAR));
		builder.requirements(new AdvancementRequirements(List.of(List.of("built_basic_structure"), List.of("collected_nautilus_shell", "collected_phantom_membrane", "collected_ender_eye", "collected_ghast_tear"))));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_EQUIPMENT_GEMSTONE_ARMOR_CATEGORY, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_KNOTTED_SWORD,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.ROOT_COLLECT_ALL_BASIC_PIGMENTS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_LAGOON_ROD,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_LUCKY_PICKAXE,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_CITRINE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE));
		builder.addCriterion("collected_blaze_rod", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("nether/obtain_blaze_rod")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_EQUIPMENT_MOLTEN_ROD, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_NECTAR_LANCE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_KNOTTED_SWORD,
			SpectrumAdvancements.LATEGAME_CREATE_EVERNECTAR,
			SpectrumAdvancements.LATEGAME_COLLECT_AETHER_VESTIGES
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_NIGHTFALLS_BLADE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_PYRITE,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS,
			SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_RESOURCE,
			SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_OBLIVION_PICKAXE,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_OMNI_ACCELERATOR,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE,
			SpectrumAdvancements.LATEGAME_GROW_MALACHITE_IN_CRYSTALLARIEUM,
			SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_RAZOR_FALCHION,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_RESONANT_PICKAXE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.STRIKE_UP_HUMMINGSTONE_HYMN
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.addCriterion("collected_nectardew", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_NECTARDEW));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE));
		builder.addCriterion("apply_eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_ETERNAL_SLUMBER));
		builder.addCriterion("has_night_salts", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NIGHT_SALTS.get()).build()));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_EQUIPMENT_SOOTHING_BOUQUET, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_EQUIPMENT_TENDER_PICKAXE,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);
	}

	private static void generateFood(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_AZALEA_TEA,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_BODACIOUS_BERRY_BAR,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_CAMOMILLESQUE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_FOOD_CHEONG, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_DEMON_TEA,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_JADE_VINE_PETALS,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_DEMON_TRIFLE,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL,
			SpectrumAdvancements.MIDGAME_COLLECT_JADE_JELLY,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_DRAGONBONE_BROTH,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_PRICKLY_BAYLEAF,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_FISSURE_PLUM_TITRATION,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.HIDDEN_COLLECT_FISSURE_PLUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_FREIGEIST,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_GATORWINE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.HIDDEN_COLLECT_FISSURE_PLUM,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_GIN,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_GLASS_PEACH_TITRATION,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.HIDDEN_COLLECT_GLASS_PEACH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_GLISTERING_JELLY_TEA,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP,
			SpectrumAdvancements.MIDGAME_COLLECT_JADE_JELLY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_HONEY,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_ALOE,
			SpectrumAdvancements.HIDDEN_COLLECT_SAWBLADE_HOLLY_BERRY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_JADE_WINE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.COLLECT_JADE_VINE_PETALS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_JARAMEL,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_CINDERHEARTH,
			SpectrumAdvancements.MIDGAME_COLLECT_JADE_JELLY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_KARAK_CHAI,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW,
			SpectrumAdvancements.HIDDEN_COLLECT_MILKY_RESIN,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_LUCKY_ROLL,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_MERMAIDS_POPCORN,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_CINDERHEARTH,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_MINT_BEVERAGES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_MOONSHINE,
			consumer,
			helper,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.COLLECT_MOONSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_MYCEYLON_LIQUOR,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.COLLECT_MYCEYLON,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_MYCEYLON_PASTRIES,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_MYCEYLON,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_NECTARDEW_TITRATION,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_RABBIT_POISON,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL,
			SpectrumAdvancements.MIDGAME_CRAFT_BOTTLE_OF_RUIN
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE));
		builder.addCriterion("collected_chorus_fruit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.CHORUS_FRUIT).build()));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_FOOD_REPRISE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_RESTORATION_TEA,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_POTION_WORKSHOP,
			SpectrumAdvancements.COLLECT_JADE_VINE_PETALS
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entered_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ENTER_LIQUID_CRYSTAL));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_FOOD_ROCK_CANDY, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_SAWBLADE_HOLLY_TITRATION,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.HIDDEN_COLLECT_SAWBLADE_HOLLY_BERRY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_SPIKED_MULLET_WINE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.COLLECT_MYCEYLON,
			SpectrumAdvancements.LATEGAME_COLLECT_PRICKLY_BAYLEAF,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_STAR_CANDY,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_SUSPICIOUS_BREW,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_TARTS,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL,
			SpectrumAdvancements.MIDGAME_COLLECT_JADE_JELLY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_TRIFLES,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL,
			SpectrumAdvancements.MIDGAME_COLLECT_JADE_JELLY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_TRIPLE_MEAT_POT_PIE,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_AMARANTH_BUSHEL,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_TRIPLE_MEAT_POT_STEW,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_PRICKLY_BAYLEAF,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_FOOD_VERDIGRIS_WINE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.TRIGGERS_CONFIRMED_DRINKING_AGE,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS,
			SpectrumAdvancements.CREATE_ONYX
		);
	}

	private static void generateGemstoneChimes(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_AMETHYST_CHIME,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_ANY_CHIME,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.ROOT_COLLECT_ANY_BASIC_SHARD
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_CITRINE_CHIME,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_MOONSTONE_CHIME,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_ONYX_CHIME,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.CREATE_ONYX
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_CHIMES_TOPAZ_CHIME,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.COLLECT_TOPAZ
		);
	}

	private static void generateGemstoneLights(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_AMETHYST,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_ANY,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_ANY_BASIC_SHARD,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_CITRINE,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_CITRINE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_MOONSTONE,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_MOONSTONE,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_ONYX,
			consumer,
			helper,
			SpectrumAdvancements.CREATE_ONYX,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GEMSTONE_LIGHTS_TOPAZ,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_TOPAZ,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);
	}

	private static void generateGlowblocks(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_BLACK_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLACK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_BLUE_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BLUE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_BROWN_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_CYAN_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_CYAN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_GRAY_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GRAY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_GREEN_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_GREEN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_LIGHT_BLUE_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_LIGHT_GRAY_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_LIME_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIME
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_MAGENTA_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_MAGENTA
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ORANGE_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_PINK_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PINK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_PURPLE_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PURPLE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_RED_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_RED
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_WHITE_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_YELLOW_GLOWBLOCK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_YELLOW
		);
	}

	private static void generateHeadFusion(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER,
			SpectrumAdvancements.BUILD_SPIRIT_INSTILLER_STRUCTURE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_FROSTBITE_RECIPES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES,
			SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_RESOURCE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_INCANDESCENT_RECIPES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES,
			SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_NIGHTDEW_RECIPES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_STORM_STONE_RECIPES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_HEAD_FUSION_BASIC_RECIPES,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);
	}

	private static void generateItems(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_ARCHITECTS_STAFF,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_ITEMS_CONSTRUCTORS_STAFF,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_CYAN
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_ARTISANS_ATLAS,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.PLACED_PEDESTAL));
		builder.addCriterion("obtain_center_ingredient", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.UNLOCKS_BAG_OF_HOLDING).build()));
		builder.addCriterion("gotten_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_BAG_OF_HOLDING, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_INK_USE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_BASIC_INK_STORAGE_ITEMS, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_BOTTLE_OF_DECAY_AWAY,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_SHIMMERSTONE));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_BOTTLE_OF_FADING, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_incandescent_essence", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_BOTTLE_OF_FADING_ESSENCE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_BOTTLE_OF_FAILING,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_STRATINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_BOTTLE_OF_FAILING_ESSENCE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_ASH,
			SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_RESOURCE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("todo", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_BOTTLE_OF_FORFEITURE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_BOTTLE_OF_RUIN,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_BOTTOMLESS_BUNDLE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_CELESTIAL_POCKETWATCH,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_CONSTRUCTORS_STAFF,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_COLLECT_STRATINE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_ORANGE,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_CRAFTING_TABLET,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_CRESCENT_CLOCK, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_DRAGON_BREATH,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_RAW_BLOODSTONE,
			SpectrumAdvancements.UNLOCKS_ITEMS_KNOWLEDGE_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_ENCHANTMENT_CANVAS,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PURPLE,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_ENDER_SPLICE,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_knowledge_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_ITEMS_KNOWLEDGE_GEM));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_EXPERIENCE_BOTTLE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlock_azurite_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_AZURITE_AMPOULE));
		builder.addCriterion("unlock_malachite_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_MALACHITE_AMPOULE));
		builder.addCriterion("unlock_bloodstone_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_AMPOULES_RAW_BLOODSTONE_AMPOULE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlock_azurite_ampoule", "unlock_malachite_ampoule", "unlock_bloodstone_ampoule")));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_GLASS_AMPOULES, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_HEART_OF_THE_SEA,
			consumer,
			helper,
			SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("build_spectrum_complex", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.addCriterion("entered_trial_chamber", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("minecraft:adventure/minecraft_trials_edition")));
		builder.addCriterion("collected_beezmuths", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH_CRYSTAL));
		builder.addCriterion("collected_basal_marble", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_BASAL_MARBLE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_HEAVY_CORE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_INCANDESCENT_AMALGAM,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS,
			SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE,
			SpectrumAdvancements.UNLOCKS_BLOCKS_MIDNIGHT_SOLUTION
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_INCANDESCENT_AMALGAM_DOOM,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS,
			SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE,
			SpectrumAdvancements.UNLOCKS_BLOCKS_MIDNIGHT_SOLUTION,
			SpectrumAdvancements.LATEGAME_COLLECT_DOOMBLOOM_SEED
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_INK_ASSORTMENT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_ITEMS_BASIC_INK_STORAGE_ITEMS,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_KNOWLEDGE_GEM, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_LIME));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_NATURES_STAFF, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_NIGHT_SALTS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_TITRATION_BARREL,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW,
			SpectrumAdvancements.CREATE_ONYX
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_PERTURBED_EYE,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA,
			SpectrumAdvancements.ROOT_COLLECT_RADIATING_ENDER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_PHANTOM_FRAMES,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE));
		builder.addCriterion("collected_doombloom_seed", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_DOOMBLOOM_SEED));
		builder.addCriterion("opened_seed_vault_treasure2", CriteriaTriggers.GENERATE_LOOT.createCriterion(new LootTableTrigger.TriggerInstance(Optional.empty(), ResourceKey.create(Registries.LOOT_TABLE, SpectrumCommon.locate("chests/city_below/seed_vault_treasure2")))));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_ITEMS_PIPE_BOMB, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_RADIANCE_STAFF,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_YELLOW
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_ITEMS_STAFF_OF_REMEMBRANCE,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_JADEITE,
			SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE
		);
	}

	private static void generateMalachite(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_FEROCIOUS_GLASS_CREST_BIDENT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_TOOLS,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_FRACTAL_GLASS_CREST_BIDENT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_TOOLS,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM,
			SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_ARROWS,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_MALACHITE,
			SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_CROSSBOW,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_TOOLS,
			SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_TOOLS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_MALACHITE_MALACHITE_TOOLS,
			SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_ULTRA_GREATSWORD,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_TOOLS,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_NETHER_STAR,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH_CRYSTAL
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_WORKSTAFF,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_TOOLS,
			SpectrumAdvancements.UNLOCKS_ENCHANTMENTS_RESONANCE_CRAFTING
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_MALACHITE_MALACHITE_TOOLS,
			consumer,
			helper,
			SpectrumAdvancements.COLLECT_MALACHITE,
			SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA
		);
	}

	private static void generatePastelNetwork(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE_REFINED,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE,
			SpectrumAdvancements.MIDGAME_GROW_AZURITE_IN_CRYSTALLARIEUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID_REFINED,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE_REFINED,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_INK,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_INK_REFINED,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE_REFINED,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_refined_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE_REFINED));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM_REFINED, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_INK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_OMNI_REFINED,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_ITEM_REFINED,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_FLUID_REFINED,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_INK_REFINED
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE));
		builder.addCriterion("has_any_advanced_pastel_network_advancement", AdvancementCriteria.ADVANCEMENT_COUNT.get().createCriterion(new AdvancementCountCriterion.Conditions(Optional.empty(), List.of(SpectrumAdvancements.MIDGAME_CREATE_BIG_PASTEL_NETWORK, SpectrumAdvancements.MIDGAME_CREATE_PASTEL_NETWORK_USING_EVERY_NODE_TYPE, SpectrumAdvancements.MIDGAME_UPGRADE_PASTEL_NODE_THROUGHPUT), MinMaxBounds.Ints.atLeast(1))));
		builder.save(consumer, SpectrumAdvancements.PASTEL_NODE_COLORING, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.PASTEL_NODE_UPGRADING,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_PASTEL_NETWORK_BASE,
			SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE
		);
	}

	private static void generatePotions(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_POTIONS_BAD_OMEN,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS));
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR));
		builder.addCriterion("collected_frostbite_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_FROSTBITE_RESOURCE));
		builder.addCriterion("eat_sprout", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.NIGHTDEW_SPROUT.get()));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_POTIONS_CALMING, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_POTIONS_ETERNAL_SLUMBER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK,
			SpectrumAdvancements.HIDDEN_COLLECT_JADEITE,
			SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER,
			SpectrumAdvancements.COLLECT_NECTARDEW
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_POTIONS_FATAL_SLUMBER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK,
			SpectrumAdvancements.COLLECT_MOONSTONE,
			SpectrumAdvancements.COLLECT_NECTARDEW
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		builder.addCriterion("created_onyx_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.CREATE_ONYX));
		builder.addCriterion("eat_sprout", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.NIGHTDEW_SPROUT.get()));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_POTIONS_SOMNOLENCE, helper);
	}

	private static void generatePylons(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PYLONS_AMETHYST_PYLON,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PYLONS_ANY_PYLON,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.ROOT_COLLECT_ANY_BASIC_SHARD
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PYLONS_CITRINE_PYLON,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PYLONS_MOONSTONE_PYLON,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PYLONS_ONYX_PYLON,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.CREATE_ONYX
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_PYLONS_TOPAZ_PYLON,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_TOPAZ
		);
	}

	private static void generateReagents(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_AETHER_VESTIGES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.LATEGAME_COLLECT_AETHER_VESTIGES
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_AMETHYST_POWDER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_ASH_FLAKES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.HIDDEN_COLLECT_ASH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_BEDROCK_DUST,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.BREAK_DECAYED_BEDROCK
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_BISMUTH_FLAKE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_BONE_ASH,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_CITRINE_POWDER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_ECHO_SHARD,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_VANILLA_ECHO_SHARD
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_REAGENTS_FERMENTED_SPIDER_EYE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_FISSURE_PLUM,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.HIDDEN_COLLECT_FISSURE_PLUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_FOUR_LEAF_CLOVER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_JADEITE_PETALS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.HIDDEN_COLLECT_JADEITE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_REAGENTS_LAPIS_LAZULI, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_MIDNIGHT_CHIP,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.MIDGAME_COLLECT_MIDNIGHT_CHIP
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_MOONSTONE_POWDER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS));
		builder.addCriterion("", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_REAGENTS_MOONSTRUCK_NECTAR, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS));
		builder.addCriterion("", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_NECTARDEW));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_REAGENTS_NECTARDEW_BURGEON, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_NEOLITH,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_NIGHTDEW_SPROUT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_ONYX_POWDER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.CREATE_ONYX
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_PALTAERIA_FRAGMENTS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_PRICKLY_BAYLEAF,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.LATEGAME_COLLECT_PRICKLY_BAYLEAF
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_PURE_RESOURCES,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_QUITOXIC_POWDER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.ROOT_COLLECT_QUITOXIC_REEDS
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_RAW_AZURITE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_RAW_BLOODSTONE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.HIDDEN_COLLECT_RAW_BLOODSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_RAW_MALACHITE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_MALACHITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_SHIMMERSTONE_GEM,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_SHIMMERSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_STAR_FRAGMENT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_STARDUST,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_STORM_STONE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_STRATINE_FRAGMENTS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.MIDGAME_COLLECT_STRATINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_TOPAZ_POWDER,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.COLLECT_TOPAZ
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REAGENTS_VEGETAL,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_COMPLEX_REAGENTS,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL
		);
	}

	private static void generateRedstone(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_BLOCK_BREAKER,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_PYRITE,
			SpectrumAdvancements.BREAK_CRACKED_DRAGONBONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_BLOCK_DETECTOR,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_BLOCK_PLACER,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_TOPAZ
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_CREATURE_DETECTOR,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_QUARTZ,
			SpectrumAdvancements.COLLECT_MOONSTONE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_ITEM_DETECTOR,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_QUARTZ,
			SpectrumAdvancements.COLLECT_TOPAZ
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_LIGHT_LEVEL_DETECTOR,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_QUARTZ,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_PLAYER_DETECTOR,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_QUARTZ,
			SpectrumAdvancements.CREATE_ONYX
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_REDSTONE_CALCULATOR,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_REDSTONE_SAND,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_REDSTONE_TIMER,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_AMETHYST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_REDSTONE_WEATHER_DETECTOR,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_QUARTZ,
			SpectrumAdvancements.COLLECT_CITRINE
		);
	}

	private static void generateResources(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_BLOODSTONE,
			consumer,
			helper,
			SpectrumAdvancements.PLUCK_RESPLENDENT_FEATHER,
			SpectrumAdvancements.UNLOCKS_BLOCKS_CRYSTALLARIEUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_RESOURCES_FERTILIZER,
			consumer,
			helper,
			SpectrumAdvancements.HIDDEN_COLLECT_MILKY_RESIN,
			SpectrumAdvancements.HIDDEN_COLLECT_ASH,
			SpectrumAdvancements.HIDDEN_COLLECT_FISSURE_PLUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_RESOURCES_NETHERITE_INGOT,
			consumer,
			helper,
			SpectrumAdvancements.CREATE_MIDNIGHT_ABERRATION,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_NETHERITE_SCRAP
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_RESOURCES_PURE_AZURITE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_RESOURCES_RABBIT_HIDE,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_COLLECT_VEGETAL,
			SpectrumAdvancements.HIDDEN_COLLECT_CLOVER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_RESOURCES_SPECTRAL_SHARD,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE,
			SpectrumCommon.locate("__wip")
		);
	}

	private static void generateTrinkets(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_azure_dike_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_AZURE_DIKE_BELT));
		builder.addCriterion("unlocked_azure_dike_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_AZURE_DIKE_RING));
		builder.addCriterion("unlocked_shieldgrasp_amulet", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_SHIELDGRASP_AMULET));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_azure_dike_belt", "unlocked_azure_dike_ring", "unlocked_shieldgrasp_amulet")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_ANY_AZURE_DIKE_EQUIPMENT, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_fanciful_tuff_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_TUFF_RING));
		builder.addCriterion("unlocked_fanciful_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_CIRCLET));
		builder.addCriterion("unlocked_fanciful_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_BELT));
		builder.addCriterion("unlocked_fanciful_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_PENDANT));
		builder.addCriterion("unlocked_fanciful_gloves", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_GLOVES));
		builder.addCriterion("unlocked_fanciful_bismuth_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_BISMUTH_RING));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_fanciful_tuff_ring", "unlocked_fanciful_circlet", "unlocked_fanciful_belt", "unlocked_fanciful_pendant", "unlocked_fanciful_gloves", "unlocked_fanciful_bismuth_ring")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_ANY_BASE_TRINKET, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_ARTISTS_PALETTE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_TRINKETS_PIGMENT_PALETTE,
			SpectrumCommon.locate("__wip")
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_ASHEN_CIRCLET,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_AZURE_DIKE_BELT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_AZURE_DIKE_RING,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_AZURESQUE_DIKE_CORE,
			consumer,
			helper,
			SpectrumAdvancements.LATEGAME_COLLECT_AETHER_VESTIGES,
			SpectrumAdvancements.LATEGAME_COLLECT_MOONSTONE_CORE,
			SpectrumAdvancements.LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS,
			SpectrumAdvancements.MIDGAME_GROW_AZURITE_IN_CRYSTALLARIEUM,
			SpectrumAdvancements.HIDDEN_GET_SUBSTANTIAL_AZURE_DIKE_CHARGE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_CIRCLET_OF_ARROGANCE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.MIDGAME_COLLECT_BLOOD_ORCHID_PETAL,
			SpectrumAdvancements.MIDGAME_HAVE_HALF_A_HEART_WITH_DIVINITY,
			SpectrumAdvancements.COLLECT_MOONSTONE,
			SpectrumAdvancements.LATEGAME_GROW_MALACHITE_IN_CRYSTALLARIEUM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_COTTON_CLOUD_BOOTS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_BROWN
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_azure_dike_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_AZURE_DIKE_BELT));
		builder.addCriterion("unlocked_take_off_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_TAKE_OFF_BELT));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_azure_dike_belt", "unlocked_take_off_belt")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_BELT, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ring_of_pursuit", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_PURSUIT));
		builder.addCriterion("unlocked_neat_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_NEAT_RING));
		builder.addCriterion("unlocked_ring_of_aerial_grace", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_AERIAL_GRACE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_ring_of_pursuit", "unlocked_neat_ring", "unlocked_ring_of_aerial_grace")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_BISMUTH_RING, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ashen_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_ASHEN_CIRCLET));
		builder.addCriterion("unlocked_weeping_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_WEEPING_CIRCLET));
		builder.addCriterion("unlocked_puff_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_PUFF_CIRCLET));
		builder.addCriterion("unlocked_whispy_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_WHISPY_CIRCLET));
		builder.addCriterion("unlocked_circlet_of_arrogance", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_CIRCLET_OF_ARROGANCE));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_ashen_circlet", "unlocked_weeping_circlet", "unlocked_puff_circlet", "unlocked_whispy_circlet", "unlocked_circlet_of_arrogance")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_CIRCLET, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_gloves_of_dawns_grasp", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_GLOVES_OF_DAWNS_GRASP));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_GLOVES, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_totem_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_TOTEM_PENDANT));
		builder.addCriterion("unlocked_lesser_potion_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_LESSER_POTION_PENDANT));
		builder.addCriterion("unlocked_greater_potion_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_GREATER_POTION_PENDANT));
		builder.addCriterion("unlocked_shieldgrasp_amulet", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_SHIELDGRASP_AMULET));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_totem_pendant", "unlocked_lesser_potion_pendant", "unlocked_greater_potion_pendant", "unlocked_shieldgrasp_amulet")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_PENDANT, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_jeopardant", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_JEOPARDANT));
		builder.addCriterion("unlocked_azure_dike_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_AZURE_DIKE_RING));
		builder.addCriterion("unlocked_heartsingers_reward", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_HEARTSINGERS_REWARD));
		builder.addCriterion("unlocked_ring_of_denser_steps", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_DENSER_STEPS));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_jeopardant", "unlocked_azure_dike_ring", "unlocked_heartsingers_reward", "unlocked_ring_of_denser_steps")));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_FANCIFUL_TUFF_RING, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_GLEAMING_PIN,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT,
			SpectrumAdvancements.HIDDEN_COLLECT_STARDUST
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_GLOVES_OF_DAWNS_GRASP,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_GLOW_VISION_GOGGLES,
			consumer,
			helper,
			SpectrumAdvancements.PLACED_PEDESTAL,
			SpectrumAdvancements.COLLECT_AMETHYST,
			SpectrumAdvancements.COLLECT_CITRINE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_GREATER_POTION_PENDANT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCK_LESSER_POTION_PENDANT,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.COLLECT_MOONSTONE,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_HEARTSINGERS_REWARD,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_JEOPARDANT,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_LAURELS_OF_SERENITY,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_PURPLE,
			SpectrumAdvancements.LATEGAME_COLLECT_NECTARDEW,
			SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE,
			SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT,
			SpectrumAdvancements.HIDDEN_STATUS_EFFECTS_CALMING,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("brewed_potion_with_four_effects_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_WITH_FOUR_EFFECTS_IN_POTION_WORKSHOP));
		builder.addCriterion("brewed_powerful_potion_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POWERFUL_POTION_IN_POTION_WORKSHOP));
		builder.addCriterion("brew_lasting_potion_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_LASTING_POTION_IN_POTION_WORKSHOP));
		builder.addCriterion("brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_BREW_POTION_WITH_BENEFICIAL_AND_HARMFUL_REAGENTS_IN_POTION_WORKSHOP));
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCK_INK_USE));
		builder.requirements(new AdvancementRequirements(List.of(List.of("brewed_potion_with_four_effects_in_potion_workshop", "brewed_powerful_potion_in_potion_workshop", "brew_lasting_potion_in_potion_workshop", "brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop"), List.of("unlocked_liquid_crystal"), List.of("collected_stratine_gem"), List.of("unlocked_ink"))));
		builder.save(consumer, SpectrumAdvancements.UNLOCK_LESSER_POTION_PENDANT, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_NEAT_RING,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.MIDGAME_COLLECT_RESONANT_LILY,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH,
			SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.addCriterion("unlocked_basic_ink_storage_items", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_ITEMS_BASIC_INK_STORAGE_ITEMS));
		builder.addCriterion("equipped_three_trinkets", SpectrumAdvancementCriteria.TRINKET_CHANGE.createCriterion(new TrinketChangeCriterion.Conditions(Optional.empty(), List.of(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(3))));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_PIGMENT_PALETTE, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_PUFF_CIRCLET,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_WHITE,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_RADIANCE_PIN,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_STAR_FRAGMENT
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_AERIAL_GRACE,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.HIDDEN_COLLECT_PALTAERIA_GEM,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_DENSER_STEPS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.HIDDEN_COLLECT_STRATINE_GEM
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_PURSUIT,
			consumer,
			helper,
			SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.HIDDEN_COLLECT_PIGMENT_MAGENTA,
			SpectrumAdvancements.LATEGAME_COLLECT_BISMUTH,
			SpectrumAdvancements.HIDDEN_COLLECT_PYRITE,
			SpectrumAdvancements.HIDDEN_COLLECT_INCANDESCENT_RESOURCE,
			SpectrumAdvancements.UNLOCK_INK_USE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_SEVEN_LEAGUE_BOOTS,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.ROOT_COLLECT_FOUR_LEAF_CLOVER,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE
		);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCK_SHIELDGRASP_AMULET,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.UNLOCK_INK_USE,
			SpectrumAdvancements.COLLECT_AZURITE
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.addCriterion("collected_rabbits_foot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.RABBIT_FOOT));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_TAKE_OFF_BELT, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_NEOLITH));
		builder.addCriterion("harvested_moonstruck_nectar.json", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_HARVEST_MOONSTRUCK_NECTAR));
		builder.addCriterion("collected_totem_of_undying", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.TOTEM_OF_UNDYING).build()));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_TOTEM_PENDANT, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM));
		builder.addCriterion("has_heart_of_the_sea", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.HEART_OF_THE_SEA).build()));
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_TRINKETS_WEEPING_CIRCLET, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_TRINKETS_WHISPY_CIRCLET,
			consumer,
			helper,
			SpectrumAdvancements.UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			SpectrumAdvancements.HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE,
			SpectrumAdvancements.ROOT_COLLECT_NIGHTDEW,
			SpectrumAdvancements.ROOT_COLLECT_ALL_BASIC_PIGMENTS
		);
	}

	private static void generateUpgrades(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_AZURITE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_EFFICIENCY.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY2, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_EXPERIENCE.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_moonstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.COLLECT_MOONSTONE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE2, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.BUILD_ADVANCED_PEDESTAL_STRUCTURE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_SPEED, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_SPEED.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_SPEED2, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_SPEED2.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_SPEED3, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PALTAERIA));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_YIELD, helper);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_YIELD.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_UPGRADES_UPGRADE_YIELD2, helper);
	}

	private static void generateWeather(Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder;

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_fusion_shrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_BUILD_FUSION_SHRINE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_WEATHER_CLEAR, helper);

		SpectrumAdvancementGenerator.multiAdvancementGottenAdvancement(
			SpectrumAdvancements.UNLOCKS_WEATHER_RAIN,
			consumer,
			helper,
			SpectrumAdvancements.ROOT_BUILD_FUSION_SHRINE,
			SpectrumAdvancements.ROOT_COLLECT_MERMAIDS_GEM
		);

		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_fusion_shrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.ROOT_BUILD_FUSION_SHRINE));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumAdvancements.MIDGAME_COLLECT_STORM_STONE));
		builder.save(consumer, SpectrumAdvancements.UNLOCKS_WEATHER_THUNDER, helper);
	}
}
