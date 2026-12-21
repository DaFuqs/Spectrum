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
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_fusion_shrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_fusion_shrine")));
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder advancementSyncing = builder.save(consumer, SpectrumCommon.locate("unlocks/advancement_syncing"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_raw_azurite_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/ampoules/raw_azurite_ampoule")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("created_pure_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/grow_azurite_in_crystallarieum")));
		AdvancementHolder ampoulespureAzuriteAmpoule = builder.save(consumer, SpectrumCommon.locate("unlocks/ampoules/pure_azurite_ampoule"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_raw_bloodstone_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/ampoules/raw_bloodstone_ampoule")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("grew_bloodstone_in_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("grow_bloodstone_in_crystallarieum")));
		AdvancementHolder ampoulespureBloodstoneAmpoule = builder.save(consumer, SpectrumCommon.locate("unlocks/ampoules/pure_bloodstone_ampoule"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_raw_malachite_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/ampoules/raw_malachite_ampoule")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.addCriterion("grew_malachite_in_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/grow_malachite_in_crystallarieum")));
		AdvancementHolder ampoulespureMalachiteAmpoule = builder.save(consumer, SpectrumCommon.locate("unlocks/ampoules/pure_malachite_ampoule"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/strike_up_hummingstone_hymn")));
		AdvancementHolder ampoulesrawAzuriteAmpoule = builder.save(consumer, SpectrumCommon.locate("unlocks/ampoules/raw_azurite_ampoule"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_raw_bloodstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_raw_bloodstone")));
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/strike_up_hummingstone_hymn")));
		AdvancementHolder ampoulesrawBloodstoneAmpoule = builder.save(consumer, SpectrumCommon.locate("unlocks/ampoules/raw_bloodstone_ampoule"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_malachite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/strike_up_hummingstone_hymn")));
		AdvancementHolder ampoulesrawMalachiteAmpoule = builder.save(consumer, SpectrumCommon.locate("unlocks/ampoules/raw_malachite_ampoule"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		builder.addCriterion("collected_midnight_chip", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		AdvancementHolder blocksarcaneCharges = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/arcane_charges"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		builder.addCriterion("reached_midgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		AdvancementHolder blocksblackHoleChest = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/black_hole_chest"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_shimmerstone_lights", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/shimmerstone_lights")));
		builder.addCriterion("collected_blackslag", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_blackslag")));
		AdvancementHolder blocksblackslagShimmerstoneLight = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/blackslag_shimmerstone_light"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/cyan")));
		builder.addCriterion("collected_green_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/green")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder blocksblockFlooder = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/block_flooder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_resonant_lily", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_resonant_lily")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		builder.addCriterion("unlocked_spirit_instiller", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_spirit_instiller_structure")));
		AdvancementHolder blocksbloodOrchid = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/blood_orchid"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_spirit_instiller", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_spirit_instiller_structure")));
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		AdvancementHolder blocksbuddingOnyx = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/budding_onyx"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		AdvancementHolder blockscinderhearth = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/cinderhearth"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_ash", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_blazing_crystal")));
		AdvancementHolder blockscinderhearthBlazing = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/cinderhearth_blazing"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_all_basic_shards", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_shards")));
		builder.addCriterion("crafted_using_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_using_pedestal")));
		AdvancementHolder blockscmyPedestal = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/cmy_pedestal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder blockscolorPicker = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/color_picker"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("colored_spore_blossom", SpectrumAdvancementCriteria.BLOCK_COLORED.createCriterion(new BlockColoredCriterion.Conditions(Optional.empty(), Optional.of(ContextAwarePredicate.create(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(SpectrumBlockTags.COLORED_SPORE_BLOSSOMS))).build())))));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("spectrum")));
		AdvancementHolder blockscoloredSporeBlossoms = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/colored_spore_blossoms"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		AdvancementHolder blockscompactingChest = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/compacting_chest"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder blockscrystalApothecary = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/crystal_apothecary"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_bismuth_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth_crystal")));
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder blockscrystallarieum = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/crystallarieum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		AdvancementHolder blocksdaydreamer = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/daydreamer"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/gray")));
		builder.addCriterion("collected_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_gray")));
		builder.addCriterion("collected_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		AdvancementHolder blocksdragonrotBucket = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/dragonrot_bucket"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("created_midnight_aberration", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/create_midnight_aberration")));
		builder.addCriterion("unlocked_head_fusion", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/head_fusion/basic_recipes")));
		AdvancementHolder blockseggLayingWoolyPigHead = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/egg_laying_wooly_pig_head"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("entered_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/enter_liquid_crystal")));
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		AdvancementHolder blocksenchanter = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/enchanter"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_basic_pedestal_structure")));
		builder.addCriterion("gotten_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder blocksenderBlocks = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/ender_blocks"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("gotten_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.addCriterion("amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder blocksenderGlass = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/ender_glass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		AdvancementHolder blocksetherealPlatform = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/ethereal_platform"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		AdvancementHolder blocksfabricationChest = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/fabrication_chest"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_all_basic_pigments_besides_brown", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments_besides_brown")));
		builder.addCriterion("crafted_cmy_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_cmy_pedestal")));
		AdvancementHolder blocksfusionShrine = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/fusion_shrine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder blocksheartboundChest = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/heartbound_chest"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_mob_head", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_mob_head_using_treasure_hunter")));
		builder.addCriterion("collected_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder blocksidols = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/idols"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_enchanter", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/enchanter")));
		builder.addCriterion("unlocked_spirit_instiller", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/spirit_instiller")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_enchanter", "unlocked_spirit_instiller")));
		AdvancementHolder blocksitemBowl = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/item_bowl"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("entered_color_mixing_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("enter_color_mixing_conservatory_remnant")));
		AdvancementHolder blocksitemRoundel = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/item_roundel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_memories", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/memories")));
		builder.addCriterion("broken_cracked_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		AdvancementHolder blockskindlingMemory = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/kindling_memory"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.addCriterion("collected_blaze_rod", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("nether/obtain_blaze_rod")));
		AdvancementHolder blockslavaSponge = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/lava_sponge"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder blocksliquidCrystal = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/liquid_crystal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_via_staff_of_remembrance", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/items/staff_of_remembrance")));
		builder.addCriterion("unlocked_via_mob_head", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/memories_via_mob_head")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_via_staff_of_remembrance", "unlocked_via_mob_head")));
		AdvancementHolder blocksmemories = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/memories"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_mob_head", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_mob_head_using_treasure_hunter")));
		builder.addCriterion("unlocked_spirit_instiller", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_spirit_instiller_structure")));
		AdvancementHolder blocksmemoriesViaMobHead = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/memories_via_mob_head"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder blocksmidnightAberration = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/midnight_aberration"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_midnight_aberration", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/create_midnight_aberration")));
		builder.addCriterion("collected_midnight_chip", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		AdvancementHolder blocksmidnightSolution = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/midnight_solution"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_treasure_hunter", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/treasure_hunter")));
		builder.addCriterion("unlocked_memory_to_head_recipe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/memory_to_head")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_treasure_hunter", "unlocked_memory_to_head_recipe")));
		AdvancementHolder blocksmobHeads = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/mob_heads"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder blocksmoonstoneSemiPermeableGlass = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/moonstone_semi_permeable_glass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("whoever_reads_this_is_dum_dum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		AdvancementHolder blocksominousSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/ominous_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.addCriterion("collected_star_fragment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.addCriterion("collected_all_basic_pigments", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		AdvancementHolder blocksparticleSpawner = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/particle_spawner"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder blockspotionWorkshop = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/potion_workshop"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.addCriterion("collected_topaz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_citrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder blockspresent = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/present"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("interacted_with_doombloom", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/interact_with_doombloom")));
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		AdvancementHolder blocksprimordialBrazier = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/primordial_brazier"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("interacted_with_doombloom", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/interact_with_doombloom")));
		AdvancementHolder blocksprimordialCampfire = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/primordial_campfire"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("created_pure_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/grow_azurite_in_crystallarieum")));
		AdvancementHolder blockspurePastelNetwork = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/pure_pastel_network"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_citrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder blocksradiantGlass = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/radiant_glass"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder blocksshimmerstoneLights = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/shimmerstone_lights"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		builder.addCriterion("collected_midnight_chip", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		AdvancementHolder blocksspiritInstiller = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/spirit_instiller"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder blockstintingStation = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/tinting_station"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		builder.addCriterion("collected_amethyst", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder blockstitrationBarrel = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/titration_barrel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		builder.addCriterion("filled_ink_container", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/fill_ink_container")));
		AdvancementHolder blockstwill = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/twill"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("gotten_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.addCriterion("collected_midnight_chip", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		AdvancementHolder blocksuniverseSpyhole = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/universe_spyhole"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_twill", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/twill")));
		builder.addCriterion("collected_midnight_chip", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		AdvancementHolder blocksvantaclast = builder.save(consumer, SpectrumCommon.locate("unlocks/blocks/vantaclast"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_any_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder coloredLampsanyColoredLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/any_colored_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_black_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/black")));
		AdvancementHolder coloredLampsblackLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/black_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/blue")));
		AdvancementHolder coloredLampsblueLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/blue_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/brown")));
		AdvancementHolder coloredLampsbrownLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/brown_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/cyan")));
		AdvancementHolder coloredLampscyanLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/cyan_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/gray")));
		AdvancementHolder coloredLampsgrayLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/gray_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_green_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/green")));
		AdvancementHolder coloredLampsgreenLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/green_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_light_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_blue")));
		AdvancementHolder coloredLampslightBlueLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/light_blue_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_gray")));
		AdvancementHolder coloredLampslightGrayLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/light_gray_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/lime")));
		AdvancementHolder coloredLampslimeLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/lime_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_magenta_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/magenta")));
		AdvancementHolder coloredLampsmagentaLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/magenta_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/orange")));
		AdvancementHolder coloredLampsorangeLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/orange_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_pink_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/pink")));
		AdvancementHolder coloredLampspinkLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/pink_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/purple")));
		AdvancementHolder coloredLampspurpleLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/purple_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_red_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/red")));
		AdvancementHolder coloredLampsredLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/red_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/white")));
		AdvancementHolder coloredLampswhiteLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/white_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("has_yellow_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/yellow")));
		AdvancementHolder coloredLampsyellowLamp = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_lamps/yellow_lamp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_onyx_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder coloredSaplingsblackSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/black_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingsblueSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/blue_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.addCriterion("collected_onyx_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder coloredSaplingsbrownSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/brown_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		AdvancementHolder coloredSaplingscyanSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/cyan_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_onyx_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("collected_moonstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder coloredSaplingsgraySapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/gray_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingsgreenSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/green_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder coloredSaplingslightBlueSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/light_blue_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_onyx_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("collected_moonstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder coloredSaplingslightGraySapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/light_gray_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingslimeSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/lime_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder coloredSaplingsmagentaSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/magenta_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingsorangeSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/orange_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingspinkSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/pink_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_topaz_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingspurpleSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/purple_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingsredSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/red_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_moonstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder coloredSaplingswhiteSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/white_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder coloredSaplingsyellowSapling = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_saplings/yellow_sapling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_any_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_pigment")));
		AdvancementHolder coloredSymbolicsany = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/any"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_black_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/black")));
		AdvancementHolder coloredSymbolicsblack = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/black"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/blue")));
		AdvancementHolder coloredSymbolicsblue = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/blue"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/brown")));
		AdvancementHolder coloredSymbolicsbrown = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/brown"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/cyan")));
		AdvancementHolder coloredSymbolicscyan = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/cyan"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/gray")));
		AdvancementHolder coloredSymbolicsgray = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/gray"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_green_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/green")));
		AdvancementHolder coloredSymbolicsgreen = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/green"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_light_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_blue")));
		AdvancementHolder coloredSymbolicslightBlue = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/light_blue"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_gray")));
		AdvancementHolder coloredSymbolicslightGray = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/light_gray"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/lime")));
		AdvancementHolder coloredSymbolicslime = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/lime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_magenta_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/magenta")));
		AdvancementHolder coloredSymbolicsmagenta = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/magenta"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/orange")));
		AdvancementHolder coloredSymbolicsorange = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/orange"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_pink_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/pink")));
		AdvancementHolder coloredSymbolicspink = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/pink"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/purple")));
		AdvancementHolder coloredSymbolicspurple = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/purple"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_red_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/red")));
		AdvancementHolder coloredSymbolicsred = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/red"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/white")));
		AdvancementHolder coloredSymbolicswhite = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/white"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_yellow_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/yellow")));
		AdvancementHolder coloredSymbolicsyellow = builder.save(consumer, SpectrumCommon.locate("unlocks/colored_symbolics/yellow"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("collected_heart_of_the_sea", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.HEART_OF_THE_SEA).build()));
		AdvancementHolder enchantmentsbigCatch = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/big_catch"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder enchantmentscloversFavor = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/clovers_favor"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		AdvancementHolder enchantmentsdisarming = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/disarming"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder enchantmentsexuberance = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/exuberance"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_ghast_tear", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/ghast_tear")));
		AdvancementHolder enchantmentsfirstStrike = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/first_strike"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		AdvancementHolder enchantmentsfoundry = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/foundry"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_black_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/black")));
		AdvancementHolder enchantmentsimprovedCritical = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/improved_critical"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		builder.addCriterion("collected_downstone_fragments", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		AdvancementHolder enchantmentsindestructible = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/indestructible"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder enchantmentsinertia = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/inertia"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/white")));
		builder.addCriterion("unlocked_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/crystallarieum")));
		builder.addCriterion("plucked_resplendent_feather", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		AdvancementHolder enchantmentsinexorable = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/inexorable"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		AdvancementHolder enchantmentsinventoryInsertion = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/inventory_insertion"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_gray")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder enchantmentspestControl = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/pest_control"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/gray")));
		builder.addCriterion("crafted_bottle_of_ruin", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/craft_bottle_of_ruin")));
		builder.addCriterion("collected_dragonbone_chunk", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_dragonbone_chunk")));
		AdvancementHolder enchantmentsrazingCrafting = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/razing_crafting"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_razing_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/razing_crafting")));
		builder.addCriterion("unlocked_dragonrending_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/dragonrending_pickaxe")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_razing_crafting", "unlocked_dragonrending_pickaxe")));
		AdvancementHolder enchantmentsrazingUsage = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/razing_usage"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/strike_up_hummingstone_hymn")));
		AdvancementHolder enchantmentsresonanceCrafting = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/resonance_crafting"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_resonance_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/resonance_crafting")));
		builder.addCriterion("unlocked_resonant_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/resonant_pickaxe")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_resonance_crafting", "unlocked_resonant_pickaxe")));
		AdvancementHolder enchantmentsresonanceUsage = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/resonance_usage"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("collected_bismuth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth_crystal")));
		AdvancementHolder enchantmentsserendipityReel = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/serendipity_reel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		AdvancementHolder enchantmentssniping = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/sniping"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		AdvancementHolder enchantmentssteadfast = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/steadfast"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder enchantmentstightGrip = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/tight_grip"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder enchantmentstreasureHunter = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/treasure_hunter"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/gray")));
		AdvancementHolder enchantmentsvanillaCurses = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_curses"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder enchantmentsvanillaDamage = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_damage"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder enchantmentsvanillaLuck = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_luck"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder enchantmentsvanillaProjectile = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_projectile"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.addCriterion("collected_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		AdvancementHolder enchantmentsvanillaProjectileInfinity = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_projectile_infinity"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_bedrock_dust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		AdvancementHolder enchantmentsvanillaProtection = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_protection"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_quitoxic_powder", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder enchantmentsvanillaQuitoxic = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_quitoxic"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder enchantmentsvanillaSilkTouch = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_silk_touch"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder enchantmentsvanillaSwiftSneak = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_swift_sneak"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_gray")));
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		AdvancementHolder enchantmentsvanillaTreasure = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_treasure"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("entered_trial_chamber", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("minecraft:adventure/minecraft_trials_edition")));
		AdvancementHolder enchantmentsvanillaTrial = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_trial"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/vanilla_trial")));
		builder.addCriterion("collected_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		AdvancementHolder enchantmentsvanillaTrialBreaching = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_trial_breaching"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/vanilla_trial")));
		builder.addCriterion("collected_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/vanilla_treasure")));
		AdvancementHolder enchantmentsvanillaTrialTreasure = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_trial_treasure"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/brown")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder enchantmentsvanillaTrident = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_trident"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/brown")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder enchantmentsvanillaTridentChanneling = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_trident_channeling"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_bedrock_dust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		AdvancementHolder enchantmentsvanillaUnbreaking = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_unbreaking"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder enchantmentsvanillaWater = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_water"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder enchantmentsvanillaWaterLuck = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/vanilla_water_luck"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_enchanting_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_enchanting_structure")));
		builder.addCriterion("has_chorus_flower", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.CHORUS_FLOWER).build()));
		AdvancementHolder enchantmentsvoidingCrafting = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/voiding_crafting"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_voiding_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/voiding_crafting")));
		builder.addCriterion("unlocked_oblivion_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/oblivion_pickaxe")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_voiding_crafting", "unlocked_oblivion_pickaxe")));
		AdvancementHolder enchantmentsvoidingUsage = builder.save(consumer, SpectrumCommon.locate("unlocks/enchantments/voiding_usage"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_tender_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/tender_pickaxe")));
		builder.addCriterion("unlocked_lucky_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/lucky_pickaxe")));
		builder.addCriterion("unlocked_razor_falchion", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/razor_falchion")));
		builder.addCriterion("unlocked_oblivion_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/oblivion_pickaxe")));
		builder.addCriterion("unlocked_resonant_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/resonant_pickaxe")));
		builder.addCriterion("unlocked_dragonrending_pickaxe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/dragonrending_pickaxe")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_tender_pickaxe", "unlocked_lucky_pickaxe", "unlocked_razor_falchion", "unlocked_oblivion_pickaxe", "unlocked_resonant_pickaxe", "unlocked_dragonrending_pickaxe")));
		AdvancementHolder equipmentanyPreenchantedTool = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/any_preenchanted_tool"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_bedrock_dust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		AdvancementHolder equipmentbedrockTools = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/bedrock_tools"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_raw_bloodstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_raw_bloodstone")));
		builder.addCriterion("solved_wireless_redstone_conservatory_remnant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/reveal_blood_orchid_petals")));
		AdvancementHolder equipmentdraconicTwinsword = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/draconic_twinsword"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		builder.addCriterion("plucked_resplendent_feather", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		AdvancementHolder equipmentdragonrendingPickaxe = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/dragonrending_pickaxe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_bismuth_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth_crystal")));
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		builder.addCriterion("collected_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_gray")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder equipmentdreamflayer = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/dreamflayer"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_cmy_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("craft_cmy_pedestal")));
		builder.addCriterion("collected_star_fragment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.addCriterion("plucked_resplendent_feather", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		builder.addCriterion("collected_phantom_membrane", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane")));
		AdvancementHolder equipmentearlyElytra = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/early_elytra"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_basic_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_basic_pedestal_structure")));
		builder.addCriterion("collected_ender_eye", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/ender_eye")));
		builder.addCriterion("collected_nautilus_shell", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/nautilus_shell")));
		builder.addCriterion("collected_phantom_membrane", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane")));
		builder.addCriterion("collected_ghast_tear", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/ghast_tear")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("built_basic_structure"), List.of("collected_nautilus_shell", "collected_phantom_membrane", "collected_ender_eye", "collected_ghast_tear"))));
		AdvancementHolder equipmentgemstoneArmorCategory = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/gemstone_armor_category"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_nightdew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.addCriterion("collected_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		AdvancementHolder equipmentknottedSword = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/knotted_sword"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_topaz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder equipmentlagoonRod = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/lagoon_rod"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder equipmentluckyPickaxe = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/lucky_pickaxe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/orange")));
		builder.addCriterion("collected_blaze_rod", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("nether/obtain_blaze_rod")));
		AdvancementHolder equipmentmoltenRod = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/molten_rod"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_knotted_Sword", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/equipment/knotted_sword")));
		builder.addCriterion("collected_evernectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/create_evernectar")));
		builder.addCriterion("collected_aether_vestiges", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_aether_vestiges")));
		AdvancementHolder equipmentnectarLance = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/nectar_lance"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_pyrite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pyrite")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.addCriterion("collected_frostbite_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_resource")));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder equipmentnightfallsBlade = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/nightfalls_blade"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder equipmentoblivionPickaxe = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/oblivion_pickaxe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("grown_malachite_in_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/grow_malachite_in_crystallarieum")));
		builder.addCriterion("unlocked_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/crystallarieum")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder equipmentomniAccelerator = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/omni_accelerator"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder equipmentrazorFalchion = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/razor_falchion"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("struck_up_hummingstone_hymn", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/strike_up_hummingstone_hymn")));
		AdvancementHolder equipmentresonantPickaxe = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/resonant_pickaxe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_nectardew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_nectardew")));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		builder.addCriterion("apply_eternal_slumber", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/eternal_slumber")));
		builder.addCriterion("has_night_salts", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.NIGHT_SALTS.get()).build()));
		AdvancementHolder equipmentsoothingBouquet = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/soothing_bouquet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder equipmenttenderPickaxe = builder.save(consumer, SpectrumCommon.locate("unlocks/equipment/tender_pickaxe"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base")));
		builder.addCriterion("unlocked_black_hole_chest", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/black_hole_chest")));
		AdvancementHolder filtering = builder.save(consumer, SpectrumCommon.locate("unlocks/filtering"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collect_nightdew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.addCriterion("unlocked_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/potion_workshop")));
		AdvancementHolder foodazaleaTea = builder.save(consumer, SpectrumCommon.locate("unlocks/food/azalea_tea"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		AdvancementHolder foodbodaciousBerryBar = builder.save(consumer, SpectrumCommon.locate("unlocks/food/bodacious_berry_bar"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_nightdew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		AdvancementHolder foodcamomillesque = builder.save(consumer, SpectrumCommon.locate("unlocks/food/camomillesque"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		AdvancementHolder foodcheong = builder.save(consumer, SpectrumCommon.locate("unlocks/food/cheong"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_jade_vine_petals", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_vine_petals")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		builder.addCriterion("unlocked_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/potion_workshop")));
		AdvancementHolder fooddemonTea = builder.save(consumer, SpectrumCommon.locate("unlocks/food/demon_tea"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_amaranth_bushel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.addCriterion("collected_jade_jelly", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_jelly")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		AdvancementHolder fooddemonTrifle = builder.save(consumer, SpectrumCommon.locate("unlocks/food/demon_trifle"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_prickly_bayleaf", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_prickly_bayleaf")));
		builder.addCriterion("collected_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		AdvancementHolder fooddragonboneBroth = builder.save(consumer, SpectrumCommon.locate("unlocks/food/dragonbone_broth"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_fissure_plum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_fissure_plum")));
		AdvancementHolder foodfissurePlumTitration = builder.save(consumer, SpectrumCommon.locate("unlocks/food/fissure_plum_titration"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_amaranth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		AdvancementHolder foodfreigeist = builder.save(consumer, SpectrumCommon.locate("unlocks/food/freigeist"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_fissure_plum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_fissure_plum")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder foodgatorwine = builder.save(consumer, SpectrumCommon.locate("unlocks/food/gatorwine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_amaranth_bushel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		AdvancementHolder foodgin = builder.save(consumer, SpectrumCommon.locate("unlocks/food/gin"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_glass_peach", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_glass_peach")));
		AdvancementHolder foodglassPeachTitration = builder.save(consumer, SpectrumCommon.locate("unlocks/food/glass_peach_titration"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/potion_workshop")));
		builder.addCriterion("collected_jade_jelly", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_jelly")));
		AdvancementHolder foodglisteringJellyTea = builder.save(consumer, SpectrumCommon.locate("unlocks/food/glistering_jelly_tea"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_aloe", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_aloe")));
		builder.addCriterion("collected_sawblade_holly_berry", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_sawblade_holly_berry")));
		AdvancementHolder foodhoney = builder.save(consumer, SpectrumCommon.locate("unlocks/food/honey"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_jade_vine_petals", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_vine_petals")));
		AdvancementHolder foodjadeWine = builder.save(consumer, SpectrumCommon.locate("unlocks/food/jade_wine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_cinderhearth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/cinderhearth")));
		builder.addCriterion("collected_jade_jelly", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_jelly")));
		AdvancementHolder foodjaramel = builder.save(consumer, SpectrumCommon.locate("unlocks/food/jaramel"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collect_nightdew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.addCriterion("collect_milky_resin", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_milky_resin")));
		builder.addCriterion("unlocked_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/potion_workshop")));
		AdvancementHolder foodkarakChai = builder.save(consumer, SpectrumCommon.locate("unlocks/food/karak_chai"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_amaranth_bushel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder foodluckyRoll = builder.save(consumer, SpectrumCommon.locate("unlocks/food/lucky_roll"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_cinderhearth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/cinderhearth")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder foodmermaidsPopcorn = builder.save(consumer, SpectrumCommon.locate("unlocks/food/mermaids_popcorn"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder foodmintBeverages = builder.save(consumer, SpectrumCommon.locate("unlocks/food/mint_beverages"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("collected_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		AdvancementHolder foodmoonshine = builder.save(consumer, SpectrumCommon.locate("unlocks/food/moonshine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("collected_myceylon", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_myceylon")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		AdvancementHolder foodmyceylonLiquor = builder.save(consumer, SpectrumCommon.locate("unlocks/food/myceylon_liquor"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_myceylon", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_myceylon")));
		builder.addCriterion("collected_amaranth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth")));
		AdvancementHolder foodmyceylonPastries = builder.save(consumer, SpectrumCommon.locate("unlocks/food/myceylon_pastries"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("gotten_handbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/poisoners_handbook")));
		AdvancementHolder foodnectardewTitration = builder.save(consumer, SpectrumCommon.locate("unlocks/food/nectardew_titration"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		builder.addCriterion("crafted_bottle_of_ruin", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/craft_bottle_of_ruin")));
		AdvancementHolder foodrabbitPoison = builder.save(consumer, SpectrumCommon.locate("unlocks/food/rabbit_poison"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_chorus_fruit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.CHORUS_FRUIT).build()));
		AdvancementHolder foodreprise = builder.save(consumer, SpectrumCommon.locate("unlocks/food/reprise"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/potion_workshop")));
		builder.addCriterion("collected_jade_vine_petals", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_vine_petals")));
		AdvancementHolder foodrestorationTea = builder.save(consumer, SpectrumCommon.locate("unlocks/food/restoration_tea"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("entered_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/enter_liquid_crystal")));
		AdvancementHolder foodrockCandy = builder.save(consumer, SpectrumCommon.locate("unlocks/food/rock_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_sawblade_holly_berry", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_sawblade_holly_berry")));
		AdvancementHolder foodsawbladeHollyTitration = builder.save(consumer, SpectrumCommon.locate("unlocks/food/sawblade_holly_titration"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("collected_myceylon", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_myceylon")));
		builder.addCriterion("collected_prickly_bayleaf", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_prickly_bayleaf")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		AdvancementHolder foodspikedMulletWine = builder.save(consumer, SpectrumCommon.locate("unlocks/food/spiked_mullet_wine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_amaranth_bushel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.addCriterion("has_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		AdvancementHolder foodstarCandy = builder.save(consumer, SpectrumCommon.locate("unlocks/food/star_candy"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		AdvancementHolder foodsuspiciousBrew = builder.save(consumer, SpectrumCommon.locate("unlocks/food/suspicious_brew"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_amaranth_bushel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.addCriterion("collected_jade_jelly", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_jelly")));
		AdvancementHolder foodtarts = builder.save(consumer, SpectrumCommon.locate("unlocks/food/tarts"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_amaranth_bushel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.addCriterion("collected_jade_jelly", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_jade_jelly")));
		AdvancementHolder foodtrifles = builder.save(consumer, SpectrumCommon.locate("unlocks/food/trifles"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_amaranth_bushel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_amaranth_bushel")));
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		AdvancementHolder foodtripleMeatPotPie = builder.save(consumer, SpectrumCommon.locate("unlocks/food/triple_meat_pot_pie"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_prickly_bayleaf", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_prickly_bayleaf")));
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		AdvancementHolder foodtripleMeatPotStew = builder.save(consumer, SpectrumCommon.locate("unlocks/food/triple_meat_pot_stew"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("confirmed_drinking_age", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("triggers/confirmed_drinking_age")));
		builder.addCriterion("collected_nightdew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.addCriterion("created_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder foodverdigrisWine = builder.save(consumer, SpectrumCommon.locate("unlocks/food/verdigris_wine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder gemstoneChimesamethystChime = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_chimes/amethyst_chime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_any_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		AdvancementHolder gemstoneChimesanyChime = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_chimes/any_chime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder gemstoneChimescitrineChime = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_chimes/citrine_chime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder gemstoneChimesmoonstoneChime = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_chimes/moonstone_chime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder gemstoneChimesonyxChime = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_chimes/onyx_chime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		AdvancementHolder gemstoneChimestopazChime = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_chimes/topaz_chime"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder gemstoneLightsamethyst = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_lights/amethyst"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder gemstoneLightsany = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_lights/any"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder gemstoneLightscitrine = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_lights/citrine"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder gemstoneLightsmoonstone = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_lights/moonstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder gemstoneLightsonyx = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_lights/onyx"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder gemstoneLightstopaz = builder.save(consumer, SpectrumCommon.locate("unlocks/gemstone_lights/topaz"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("has_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder glowblocksanyGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/any_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_black_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/black")));
		AdvancementHolder glowblocksblackGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/black_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/blue")));
		AdvancementHolder glowblocksblueGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/blue_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/brown")));
		AdvancementHolder glowblocksbrownGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/brown_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/cyan")));
		AdvancementHolder glowblockscyanGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/cyan_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/gray")));
		AdvancementHolder glowblocksgrayGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/gray_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_green_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/green")));
		AdvancementHolder glowblocksgreenGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/green_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_light_blue_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_blue")));
		AdvancementHolder glowblockslightBlueGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/light_blue_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_light_gray_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/light_gray")));
		AdvancementHolder glowblockslightGrayGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/light_gray_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/lime")));
		AdvancementHolder glowblockslimeGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/lime_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_magenta_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/magenta")));
		AdvancementHolder glowblocksmagentaGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/magenta_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/orange")));
		AdvancementHolder glowblocksorangeGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/orange_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_pink_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/pink")));
		AdvancementHolder glowblockspinkGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/pink_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/purple")));
		AdvancementHolder glowblockspurpleGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/purple_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_red_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/red")));
		AdvancementHolder glowblocksredGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/red_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/white")));
		AdvancementHolder glowblockswhiteGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/white_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glowblocks", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/glowblocks/any_glowblock")));
		builder.addCriterion("has_yellow_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/yellow")));
		AdvancementHolder glowblocksyellowGlowblock = builder.save(consumer, SpectrumCommon.locate("unlocks/glowblocks/yellow_glowblock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_mob_head_using_treasure_hunter", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_mob_head_using_treasure_hunter")));
		builder.addCriterion("built_spirit_instiller_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_spirit_instiller_structure")));
		AdvancementHolder headFusionbasicRecipes = builder.save(consumer, SpectrumCommon.locate("unlocks/head_fusion/basic_recipes"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_head_fusion", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/head_fusion/basic_recipes")));
		builder.addCriterion("collected_frostbite_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_resource")));
		AdvancementHolder headFusionfrostbiteRecipes = builder.save(consumer, SpectrumCommon.locate("unlocks/head_fusion/frostbite_recipes"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_head_fusion", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/head_fusion/basic_recipes")));
		builder.addCriterion("collected_incandescent_essence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_incandescent_resource")));
		AdvancementHolder headFusionincandescentRecipes = builder.save(consumer, SpectrumCommon.locate("unlocks/head_fusion/incandescent_recipes"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_head_fusion", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/head_fusion/basic_recipes")));
		builder.addCriterion("collected_nightdew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		AdvancementHolder headFusionnightdewRecipes = builder.save(consumer, SpectrumCommon.locate("unlocks/head_fusion/nightdew_recipes"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_head_fusion", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/head_fusion/basic_recipes")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder headFusionstormStoneRecipes = builder.save(consumer, SpectrumCommon.locate("unlocks/head_fusion/storm_stone_recipes"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_constructors_staff", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/items/constructors_staff")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("collected_cyan_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/cyan")));
		AdvancementHolder itemsarchitectsStaff = builder.save(consumer, SpectrumCommon.locate("unlocks/items/architects_staff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder itemsartisansAtlas = builder.save(consumer, SpectrumCommon.locate("unlocks/items/artisans_atlas"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("obtain_center_ingredient", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItemTags.UNLOCKS_BAG_OF_HOLDING).build()));
		builder.addCriterion("gotten_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		AdvancementHolder itemsbagOfHolding = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bag_of_holding"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder itemsbasicInkStorageItems = builder.save(consumer, SpectrumCommon.locate("unlocks/items/basic_ink_storage_items"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder itemsbottleOfDecayAway = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottle_of_decay_away"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder itemsbottleOfFading = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottle_of_fading"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_incandescent_essence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_incandescent_resource")));
		AdvancementHolder itemsbottleOfFadingEssence = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottle_of_fading_essence"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		AdvancementHolder itemsbottleOfFailing = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottle_of_failing"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_ash", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_ash")));
		builder.addCriterion("collected_frostbite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_resource")));
		AdvancementHolder itemsbottleOfFailingEssence = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottle_of_failing_essence"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("todo", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		AdvancementHolder itemsbottleOfForfeiture = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottle_of_forfeiture"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("has_midnight_chip_advancement", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		builder.addCriterion("has_azurite_advancement", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder itemsbottleOfRuin = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottle_of_ruin"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder itemsbottomlessBundle = builder.save(consumer, SpectrumCommon.locate("unlocks/items/bottomless_bundle"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder itemscelestialPocketwatch = builder.save(consumer, SpectrumCommon.locate("unlocks/items/celestial_pocketwatch"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		builder.addCriterion("collected_orange_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/orange")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder itemsconstructorsStaff = builder.save(consumer, SpectrumCommon.locate("unlocks/items/constructors_staff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder itemscraftingTablet = builder.save(consumer, SpectrumCommon.locate("unlocks/items/crafting_tablet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		AdvancementHolder itemscrescentClock = builder.save(consumer, SpectrumCommon.locate("unlocks/items/crescent_clock"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_raw_bloodstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_raw_bloodstone")));
		builder.addCriterion("unlocked_knowledge_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/items/knowledge_gem")));
		AdvancementHolder itemsdragonBreath = builder.save(consumer, SpectrumCommon.locate("unlocks/items/dragon_breath"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/purple")));
		builder.addCriterion("collected_phantom_membrane", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane")));
		AdvancementHolder itemsenchantmentCanvas = builder.save(consumer, SpectrumCommon.locate("unlocks/items/enchantment_canvas"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder itemsenderSplice = builder.save(consumer, SpectrumCommon.locate("unlocks/items/ender_splice"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_knowledge_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/items/knowledge_gem")));
		AdvancementHolder itemsexperienceBottle = builder.save(consumer, SpectrumCommon.locate("unlocks/items/experience_bottle"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlock_azurite_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/ampoules/raw_azurite_ampoule")));
		builder.addCriterion("unlock_malachite_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/ampoules/raw_malachite_ampoule")));
		builder.addCriterion("unlock_bloodstone_ampoule", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/ampoules/raw_bloodstone_ampoule")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlock_azurite_ampoule", "unlock_malachite_ampoule", "unlock_bloodstone_ampoule")));
		AdvancementHolder itemsglassAmpoules = builder.save(consumer, SpectrumCommon.locate("unlocks/items/glass_ampoules"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder itemsheartOfTheSea = builder.save(consumer, SpectrumCommon.locate("unlocks/items/heart_of_the_sea"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("build_spectrum_complex", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("entered_trial_chamber", SpectrumAdvancementGenerator.advancementGotten(ResourceLocation.parse("minecraft:adventure/minecraft_trials_edition")));
		builder.addCriterion("collected_beezmuths", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth_crystal")));
		builder.addCriterion("collected_basal_marble", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_basal_marble")));
		AdvancementHolder itemsheavyCore = builder.save(consumer, SpectrumCommon.locate("unlocks/items/heavy_core"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.addCriterion("collected_incandescent_essence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_incandescent_resource")));
		builder.addCriterion("unlocked_midnight_solution", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/midnight_solution")));
		AdvancementHolder itemsincandescentAmalgam = builder.save(consumer, SpectrumCommon.locate("unlocks/items/incandescent_amalgam"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		builder.addCriterion("collected_incandescent_essence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_incandescent_resource")));
		builder.addCriterion("unlocked_midnight_solution", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/midnight_solution")));
		builder.addCriterion("collected_doombloom_seeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_doombloom_seed")));
		AdvancementHolder itemsincandescentAmalgamDoom = builder.save(consumer, SpectrumCommon.locate("unlocks/items/incandescent_amalgam_doom"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_basic_ink_storage_items", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/items/basic_ink_storage_items")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder itemsinkAssortment = builder.save(consumer, SpectrumCommon.locate("unlocks/items/ink_assortment"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		AdvancementHolder itemsknowledgeGem = builder.save(consumer, SpectrumCommon.locate("unlocks/items/knowledge_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_lime_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/lime")));
		AdvancementHolder itemsnaturesStaff = builder.save(consumer, SpectrumCommon.locate("unlocks/items/natures_staff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_titration_barrel", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/titration_barrel")));
		builder.addCriterion("collected_nightdew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.addCriterion("created_onyx", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder itemsnightSalts = builder.save(consumer, SpectrumCommon.locate("unlocks/items/night_salts"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		builder.addCriterion("collected_radiating_ender", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_radiating_ender")));
		AdvancementHolder itemsperturbedEye = builder.save(consumer, SpectrumCommon.locate("unlocks/items/perturbed_eye"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_citrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder itemsphantomFrames = builder.save(consumer, SpectrumCommon.locate("unlocks/items/phantom_frames"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("collected_doombloom_seed", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_doombloom_seed")));
		builder.addCriterion("opened_seed_vault_treasure2", CriteriaTriggers.GENERATE_LOOT.createCriterion(new LootTableTrigger.TriggerInstance(Optional.empty(), ResourceKey.create(Registries.LOOT_TABLE, SpectrumCommon.locate("chests/city_below/seed_vault_treasure2")))));
		AdvancementHolder itemspipeBomb = builder.save(consumer, SpectrumCommon.locate("unlocks/items/pipe_bomb"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		builder.addCriterion("collected_yellow_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/yellow")));
		AdvancementHolder itemsradianceStaff = builder.save(consumer, SpectrumCommon.locate("unlocks/items/radiance_staff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_jadeite_petals", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_jadeite")));
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("collected_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		AdvancementHolder itemsstaffOfRemembrance = builder.save(consumer, SpectrumCommon.locate("unlocks/items/staff_of_remembrance"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glass_crest_tools", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/malachite/glass_crest_tools")));
		builder.addCriterion("collected_mermaids_gems", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder malachiteferociousGlassCrestBident = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/ferocious_glass_crest_bident"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glass_crest_tools", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/malachite/glass_crest_tools")));
		builder.addCriterion("collected_mermaids_gems", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("collected_echo_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/echo_shard")));
		AdvancementHolder malachitefractalGlassCrestBident = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/fractal_glass_crest_bident"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_malachite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.addCriterion("plucked_resplendent_feather", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		AdvancementHolder malachiteglassArrows = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/glass_arrows"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glass_crest_tools", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/malachite/glass_crest_tools")));
		builder.addCriterion("collected_star_fragment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		AdvancementHolder malachiteglassCrestCrossbow = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/glass_crest_crossbow"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_malachite_tools", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/malachite/malachite_tools")));
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("collected_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/white")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder malachiteglassCrestTools = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/glass_crest_tools"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glass_crest_tools", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/malachite/glass_crest_tools")));
		builder.addCriterion("collected_nether_star", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/nether_star")));
		builder.addCriterion("collected_bismuth_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth_crystal")));
		AdvancementHolder malachiteglassCrestUltraGreatsword = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/glass_crest_ultra_greatsword"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_glass_crest_tools", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/malachite/glass_crest_tools")));
		builder.addCriterion("unlocked_resonance_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/enchantments/resonance_crafting")));
		AdvancementHolder malachiteglassCrestWorkstaff = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/glass_crest_workstaff"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_malachite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		builder.addCriterion("unlocked_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/crystallarieum")));
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		AdvancementHolder malachitemalachiteTools = builder.save(consumer, SpectrumCommon.locate("unlocks/malachite/malachite_tools"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_spirit_instiller_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_spirit_instiller_structure")));
		builder.addCriterion("collected_mob_head_using_treasure_hunter", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_mob_head_using_treasure_hunter")));
		builder.addCriterion("unlocked_memories", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/memories")));
		AdvancementHolder memoryToHead = builder.save(consumer, SpectrumCommon.locate("unlocks/memory_to_head"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("reached_endgame", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("endgame/spectrum_endgame")));
		AdvancementHolder mysteriousLocketSocketing = builder.save(consumer, SpectrumCommon.locate("unlocks/mysterious_locket_socketing"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder pastelNetworkbase = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/base"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base")));
		builder.addCriterion("grown_azurite_in_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/grow_azurite_in_crystallarieum")));
		AdvancementHolder pastelNetworkbaseRefined = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/base_refined"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder pastelNetworkfluid = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/fluid"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_refined_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base_refined")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder pastelNetworkfluidRefined = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/fluid_refined"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base")));
		builder.addCriterion("unlocked_ink_use", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder pastelNetworkink = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/ink"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_refined_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base_refined")));
		builder.addCriterion("unlocked_ink_use", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder pastelNetworkinkRefined = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/ink_refined"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base")));
		AdvancementHolder pastelNetworkitem = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/item"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_refined_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base_refined")));
		AdvancementHolder pastelNetworkitemRefined = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/item_refined"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("unlocked_item_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/item")));
		builder.addCriterion("unlocked_fluid_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/fluid")));
		builder.addCriterion("unlocked_ink_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/ink")));
		AdvancementHolder pastelNetworkomni = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/omni"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("unlocked_refined_item_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/item_refined")));
		builder.addCriterion("unlocked_refined_fluid_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/fluid_refined")));
		builder.addCriterion("unlocked_refined_ink_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/ink_refined")));
		AdvancementHolder pastelNetworkomniRefined = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/omni_refined"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base")));
		builder.addCriterion("has_any_advanced_pastel_network_advancement", AdvancementCriteria.ADVANCEMENT_COUNT.get().createCriterion(new AdvancementCountCriterion.Conditions(Optional.empty(), List.of(SpectrumCommon.locate("midgame/create_big_pastel_network"), SpectrumCommon.locate("midgame/create_pastel_network_using_every_node_type"), SpectrumCommon.locate("midgame/upgrade_pastel_node_throughput")), MinMaxBounds.Ints.atLeast(1))));
		AdvancementHolder pastelNetworkunlockPastelNodeColoring = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/unlock_pastel_node_coloring"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pastel_network", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/pastel_network/base")));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		AdvancementHolder pastelNetworkunlockPastelNodeUpgrading = builder.save(consumer, SpectrumCommon.locate("unlocks/pastel_network/unlock_pastel_node_upgrading"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		AdvancementHolder potionsbadOmen = builder.save(consumer, SpectrumCommon.locate("unlocks/potions/bad_omen"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("harvested_moonstruck_nectar", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		builder.addCriterion("collected_frostbite_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_frostbite_resource")));
		builder.addCriterion("eat_sprout", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.NIGHTDEW_SPROUT.get()));
		AdvancementHolder potionscalming = builder.save(consumer, SpectrumCommon.locate("unlocks/potions/calming"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("found_poisoners_handbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/poisoners_handbook")));
		builder.addCriterion("collected_jadeite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_jadeite")));
		builder.addCriterion("plucked_resplendent_feather", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		builder.addCriterion("collected_nectardew_burgeon", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_nectardew_burgeon")));
		AdvancementHolder potionseternalSlumber = builder.save(consumer, SpectrumCommon.locate("unlocks/potions/eternal_slumber"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("found_poisoners_handbook", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_cookbooks/poisoners_handbook")));
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("collected_nectardew_burgeon", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_nectardew_burgeon")));
		AdvancementHolder potionsfatalSlumber = builder.save(consumer, SpectrumCommon.locate("unlocks/potions/fatal_slumber"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.addCriterion("created_onyx_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		builder.addCriterion("eat_sprout", ConsumeItemTrigger.TriggerInstance.usedItem(SpectrumItems.NIGHTDEW_SPROUT.get()));
		AdvancementHolder potionssomnolence = builder.save(consumer, SpectrumCommon.locate("unlocks/potions/somnolence"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder pylonsamethystPylon = builder.save(consumer, SpectrumCommon.locate("unlocks/pylons/amethyst_pylon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_any_basic_shard")));
		AdvancementHolder pylonsanyPylon = builder.save(consumer, SpectrumCommon.locate("unlocks/pylons/any_pylon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder pylonscitrinePylon = builder.save(consumer, SpectrumCommon.locate("unlocks/pylons/citrine_pylon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder pylonsmoonstonePylon = builder.save(consumer, SpectrumCommon.locate("unlocks/pylons/moonstone_pylon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder pylonsonyxPylon = builder.save(consumer, SpectrumCommon.locate("unlocks/pylons/onyx_pylon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_gemstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		AdvancementHolder pylonstopazPylon = builder.save(consumer, SpectrumCommon.locate("unlocks/pylons/topaz_pylon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_aether_vestiges", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_aether_vestiges")));
		AdvancementHolder reagentsaetherVestiges = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/aether_vestiges"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_amethyst", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder reagentsamethystPowder = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/amethyst_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_ash_flakes", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_ash")));
		AdvancementHolder reagentsashFlakes = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/ash_flakes"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("broke_decayed_bedrock", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/break_decayed_bedrock")));
		AdvancementHolder reagentsbedrockDust = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/bedrock_dust"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_bismuth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth")));
		AdvancementHolder reagentsbismuthFlake = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/bismuth_flake"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("broke_cracked_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		AdvancementHolder reagentsboneAsh = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/bone_ash"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_citrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder reagentscitrinePowder = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/citrine_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("broke_decayed_bedrock", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/echo_shard")));
		AdvancementHolder reagentsechoShard = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/echo_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		AdvancementHolder reagentsfermentedSpiderEye = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/fermented_spider_eye"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_fissure_plum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_fissure_plum")));
		AdvancementHolder reagentsfissurePlum = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/fissure_plum"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder reagentsfourLeafClover = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/four_leaf_clover"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_jadeite_petals", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_jadeite")));
		AdvancementHolder reagentsjadeitePetals = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/jadeite_petals"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		AdvancementHolder reagentslapisLazuli = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/lapis_lazuli"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_midnight_chip", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_midnight_chip")));
		AdvancementHolder reagentsmidnightChip = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/midnight_chip"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder reagentsmoonstonePowder = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/moonstone_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		AdvancementHolder reagentsmoonstruckNectar = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/moonstruck_nectar"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_nectardew")));
		AdvancementHolder reagentsnectardewBurgeon = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/nectardew_burgeon"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder reagentsneolith = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/neolith"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_nightdew_sprout", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		AdvancementHolder reagentsnightdewSprout = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/nightdew_sprout"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("created_onyx_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder reagentsonyxPowder = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/onyx_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		AdvancementHolder reagentspaltaeriaFragments = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/paltaeria_fragments"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_prickly_bayleaf", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_prickly_bayleaf")));
		AdvancementHolder reagentspricklyBayleaf = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/prickly_bayleaf"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		AdvancementHolder reagentspureResources = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/pure_resources"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_quitoxic_reeds", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_quitoxic_reeds")));
		AdvancementHolder reagentsquitoxicPowder = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/quitoxic_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder reagentsrawAzurite = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/raw_azurite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_bloodstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_raw_bloodstone")));
		AdvancementHolder reagentsrawBloodstone = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/raw_bloodstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_malachite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_malachite")));
		AdvancementHolder reagentsrawMalachite = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/raw_malachite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_shimmerstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_shimmerstone")));
		AdvancementHolder reagentsshimmerstoneGem = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/shimmerstone_gem"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_star_fragment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		AdvancementHolder reagentsstarFragment = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/star_fragment"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		AdvancementHolder reagentsstardust = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/stardust"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("obtained_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder reagentsstormStone = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/storm_stone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_stratine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_stratine")));
		AdvancementHolder reagentsstratineFragments = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/stratine_fragments"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_topaz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		AdvancementHolder reagentstopazPowder = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/topaz_powder"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_complex_reagents", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_complex_reagents")));
		builder.addCriterion("collected_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		AdvancementHolder reagentsvegetal = builder.save(consumer, SpectrumCommon.locate("unlocks/reagents/vegetal"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_pyrite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pyrite")));
		builder.addCriterion("collected_dragonbone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("break_cracked_dragonbone")));
		AdvancementHolder redstoneblockBreaker = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/block_breaker"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("has_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder redstoneblockDetector = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/block_detector"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("has_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		AdvancementHolder redstoneblockPlacer = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/block_placer"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("has_quartz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/quartz")));
		builder.addCriterion("collected_corresponding_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder redstonecreatureDetector = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/creature_detector"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("has_quartz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/quartz")));
		builder.addCriterion("collected_corresponding_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/topaz")));
		AdvancementHolder redstoneitemDetector = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/item_detector"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("has_quartz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/quartz")));
		builder.addCriterion("collected_corresponding_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder redstonelightLevelDetector = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/light_level_detector"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_using_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("has_quartz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/quartz")));
		builder.addCriterion("collected_corresponding_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("create_onyx_shard")));
		AdvancementHolder redstoneplayerDetector = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/player_detector"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("has_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder redstoneredstoneCalculator = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/redstone_calculator"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_citrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder redstoneredstoneSand = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/redstone_sand"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("has_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		AdvancementHolder redstoneredstoneTimer = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/redstone_timer"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("has_quartz", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/quartz")));
		builder.addCriterion("collected_corresponding_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder redstoneweatherDetector = builder.save(consumer, SpectrumCommon.locate("unlocks/redstone/weather_detector"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("plucked_resplendent_feather", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("pluck_resplendent_feather")));
		builder.addCriterion("unlocked_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/crystallarieum")));
		AdvancementHolder resourcesbloodstone = builder.save(consumer, SpectrumCommon.locate("unlocks/resources/bloodstone"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_milky_resin", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_milky_resin")));
		builder.addCriterion("collected_ash_flakes", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_ash")));
		builder.addCriterion("collected_fissure_plum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_fissure_plum")));
		AdvancementHolder resourcesfertilizer = builder.save(consumer, SpectrumCommon.locate("unlocks/resources/fertilizer"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("created_midnight_abberation", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/create_midnight_aberration")));
		builder.addCriterion("collected_netherite_scrap", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/netherite_scrap")));
		AdvancementHolder resourcesnetheriteIngot = builder.save(consumer, SpectrumCommon.locate("unlocks/resources/netherite_ingot"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder resourcespureAzurite = builder.save(consumer, SpectrumCommon.locate("unlocks/resources/pure_azurite"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_vegetal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_vegetal")));
		builder.addCriterion("collected_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_clover")));
		AdvancementHolder resourcesrabbitHide = builder.save(consumer, SpectrumCommon.locate("unlocks/resources/rabbit_hide"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("whoever_reads_this_is_dum_dum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		AdvancementHolder resourcesspectralShard = builder.save(consumer, SpectrumCommon.locate("unlocks/resources/spectral_shard"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_azure_dike_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/azure_dike_belt")));
		builder.addCriterion("unlocked_azure_dike_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/azure_dike_ring")));
		builder.addCriterion("unlocked_shieldgrasp_amulet", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/shieldgrasp_amulet")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_azure_dike_belt", "unlocked_azure_dike_ring", "unlocked_shieldgrasp_amulet")));
		AdvancementHolder trinketsanyAzureDikeEquipment = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/any_azure_dike_equipment"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_fanciful_tuff_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/fanciful_tuff_ring")));
		builder.addCriterion("unlocked_fanciful_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/fanciful_circlet")));
		builder.addCriterion("unlocked_fanciful_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/fanciful_belt")));
		builder.addCriterion("unlocked_fanciful_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/fanciful_pendant")));
		builder.addCriterion("unlocked_fanciful_gloves", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/fanciful_gloves")));
		builder.addCriterion("unlocked_fanciful_bismuth_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/fanciful_bismuth_ring")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_fanciful_tuff_ring", "unlocked_fanciful_circlet", "unlocked_fanciful_belt", "unlocked_fanciful_pendant", "unlocked_fanciful_gloves", "unlocked_fanciful_bismuth_ring")));
		AdvancementHolder trinketsanyBaseTrinket = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/any_base_trinket"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_pigment_palette", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/pigment_palette")));
		builder.addCriterion("created_spectral_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("__wip")));
		AdvancementHolder trinketsartistsPalette = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/artists_palette"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder trinketsashenCirclet = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/ashen_circlet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder trinketsazureDikeBelt = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/azure_dike_belt"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder trinketsazureDikeRing = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/azure_dike_ring"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_aether_vestiges", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_aether_vestiges")));
		builder.addCriterion("collected_moonstone_core", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone_core")));
		builder.addCriterion("collected_downstone_fragments", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_downstone_fragments")));
		builder.addCriterion("grown_azurite_in_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/grow_azurite_in_crystallarieum")));
		builder.addCriterion("got_large_amounts_of_dike", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/get_substantial_azure_dike_charge")));
		AdvancementHolder trinketsazuresqueDikeCore = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/azuresque_dike_core"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_blood_orchid_petal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_blood_orchid_petal")));
		builder.addCriterion("had_half_a_heart_with_divinity", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/have_half_a_heart_with_divinity")));
		builder.addCriterion("collected_moonstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("grew_malachite_in_crystallarieum", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/grow_malachite_in_crystallarieum")));
		AdvancementHolder trinketscircletOfArrogance = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/circlet_of_arrogance"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		builder.addCriterion("collected_phantom_membrane", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane")));
		builder.addCriterion("collected_brown_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/brown")));
		AdvancementHolder trinketscottonCloudBoots = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/cotton_cloud_boots"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_azure_dike_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/azure_dike_belt")));
		builder.addCriterion("unlocked_take_off_belt", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/take_off_belt")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_azure_dike_belt", "unlocked_take_off_belt")));
		AdvancementHolder trinketsfancifulBelt = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/fanciful_belt"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ring_of_pursuit", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/ring_of_pursuit")));
		builder.addCriterion("unlocked_neat_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/neat_ring")));
		builder.addCriterion("unlocked_ring_of_aerial_grace", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/ring_of_aerial_grace")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_ring_of_pursuit", "unlocked_neat_ring", "unlocked_ring_of_aerial_grace")));
		AdvancementHolder trinketsfancifulBismuthRing = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/fanciful_bismuth_ring"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_ashen_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/ashen_circlet")));
		builder.addCriterion("unlocked_weeping_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/weeping_circlet")));
		builder.addCriterion("unlocked_puff_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/puff_circlet")));
		builder.addCriterion("unlocked_whispy_circlet", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/whispy_circlet")));
		builder.addCriterion("unlocked_circlet_of_arrogance", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/circlet_of_arrogance")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_ashen_circlet", "unlocked_weeping_circlet", "unlocked_puff_circlet", "unlocked_whispy_circlet", "unlocked_circlet_of_arrogance")));
		AdvancementHolder trinketsfancifulCirclet = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/fanciful_circlet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_gloves_of_dawns_grasp", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/gloves_of_dawns_grasp")));
		AdvancementHolder trinketsfancifulGloves = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/fanciful_gloves"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_totem_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/totem_pendant")));
		builder.addCriterion("unlocked_lesser_potion_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/lesser_potion_pendant")));
		builder.addCriterion("unlocked_greater_potion_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/greater_potion_pendant")));
		builder.addCriterion("unlocked_shieldgrasp_amulet", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/shieldgrasp_amulet")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_totem_pendant", "unlocked_lesser_potion_pendant", "unlocked_greater_potion_pendant", "unlocked_shieldgrasp_amulet")));
		AdvancementHolder trinketsfancifulPendant = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/fanciful_pendant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_jeopardant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/jeopardant")));
		builder.addCriterion("unlocked_azure_dike_ring", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/azure_dike_ring")));
		builder.addCriterion("unlocked_heartsingers_reward", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/heartsingers_reward")));
		builder.addCriterion("unlocked_ring_of_denser_steps", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/ring_of_denser_steps")));
		builder.requirements(AdvancementRequirements.anyOf(List.of("unlocked_jeopardant", "unlocked_azure_dike_ring", "unlocked_heartsingers_reward", "unlocked_ring_of_denser_steps")));
		AdvancementHolder trinketsfancifulTuffRing = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/fanciful_tuff_ring"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_advanced_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_star_fragment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.addCriterion("collected_stardust", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stardust")));
		AdvancementHolder trinketsgleamingPin = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/gleaming_pin"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		AdvancementHolder trinketsglovesOfDawnsGrasp = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/gloves_of_dawns_grasp"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("placed_pedestal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("place_pedestal")));
		builder.addCriterion("collected_amethyst_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/amethyst")));
		builder.addCriterion("collected_citrine_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_shards/citrine")));
		AdvancementHolder trinketsglowVisionGoggles = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/glow_vision_goggles"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_lesser_potion_pendant", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/trinkets/lesser_potion_pendant")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("collected_moonstone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		builder.addCriterion("collected_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/white")));
		AdvancementHolder trinketsgreaterPotionPendant = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/greater_potion_pendant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		AdvancementHolder trinketsheartsingersReward = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/heartsingers_reward"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		AdvancementHolder trinketsjeopardant = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/jeopardant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_purple_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/purple")));
		builder.addCriterion("collected_nectardew", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_nectardew")));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		builder.addCriterion("collected_star_fragment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		builder.addCriterion("apply_calming", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/status_effects/calming")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder trinketslaurelsOfSerenity = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/laurels_of_serenity"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("brewed_potion_with_four_effects_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/brew_potion_with_four_effects_in_potion_workshop")));
		builder.addCriterion("brewed_powerful_potion_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/brew_powerful_potion_in_potion_workshop")));
		builder.addCriterion("brew_lasting_potion_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/brew_lasting_potion_in_potion_workshop")));
		builder.addCriterion("brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop")));
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.requirements(new AdvancementRequirements(List.of(List.of("brewed_potion_with_four_effects_in_potion_workshop", "brewed_powerful_potion_in_potion_workshop", "brew_lasting_potion_in_potion_workshop", "brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop"), List.of("unlocked_liquid_crystal"), List.of("collected_stratine_gem"), List.of("unlocked_ink"))));
		AdvancementHolder trinketslesserPotionPendant = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/lesser_potion_pendant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_resonant_lily", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_resonant_lily")));
		builder.addCriterion("collected_bismuth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth")));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		AdvancementHolder trinketsneatRing = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/neat_ring"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		builder.addCriterion("unlocked_basic_ink_storage_items", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/items/basic_ink_storage_items")));
		builder.addCriterion("equipped_three_trinkets", SpectrumAdvancementCriteria.TRINKET_CHANGE.createCriterion(new TrinketChangeCriterion.Conditions(Optional.empty(), List.of(), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.atLeast(3))));
		AdvancementHolder trinketspigmentPalette = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/pigment_palette"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("collected_white_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/white")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder trinketspuffCirclet = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/puff_circlet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_advanced_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_star_fragment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_star_fragment")));
		AdvancementHolder trinketsradiancePin = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/radiance_pin"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_paltaeria_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_paltaeria_gem")));
		builder.addCriterion("collected_bismuth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth")));
		AdvancementHolder trinketsringOfAerialGrace = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/ring_of_aerial_grace"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_stratine_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_stratine_gem")));
		AdvancementHolder trinketsringOfDenserSteps = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/ring_of_denser_steps"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_magenta_pigment", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pigment/magenta")));
		builder.addCriterion("collected_bismuth", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_bismuth")));
		builder.addCriterion("collected_pyrite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_pyrite")));
		builder.addCriterion("collected_incandescent_essence", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_incandescent_resource")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		AdvancementHolder trinketsringOfPursuit = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/ring_of_pursuit"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_advanced_crafting", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_four_leaf_clover", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_four_leaf_clover")));
		builder.addCriterion("collected_phantom_membrane", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane")));
		AdvancementHolder trinketssevenLeagueBoots = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/seven_league_boots"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("unlocked_ink", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("milestones/unlock_ink_use")));
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder trinketsshieldgraspAmulet = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/shieldgrasp_amulet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		builder.addCriterion("collected_rabbits_foot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.RABBIT_FOOT));
		AdvancementHolder trinketstakeOffBelt = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/take_off_belt"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_neolith", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_neolith")));
		builder.addCriterion("harvested_moonstruck_nectar.json", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/harvest_moonstruck_nectar")));
		builder.addCriterion("collected_totem_of_undying", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.TOTEM_OF_UNDYING).build()));
		AdvancementHolder trinketstotemPendant = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/totem_pendant"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		builder.addCriterion("has_heart_of_the_sea", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(Items.HEART_OF_THE_SEA).build()));
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		AdvancementHolder trinketsweepingCirclet = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/weeping_circlet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("unlocked_liquid_crystal", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("unlocks/blocks/liquid_crystal")));
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		builder.addCriterion("collected_phantom_membrane", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_nightdew")));
		builder.addCriterion("collected_all_basic_pigments", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_all_basic_pigments")));
		AdvancementHolder trinketswhispyCirclet = builder.save(consumer, SpectrumCommon.locate("unlocks/trinkets/whispy_circlet"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_azurite", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_azurite")));
		AdvancementHolder upgradesupgradeEfficiency = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_efficiency"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_EFFICIENCY.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		AdvancementHolder upgradesupgradeEfficiency2 = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_efficiency2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder upgradesupgradeExperience = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_experience"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_EXPERIENCE.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_moonstone_shard", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_moonstone")));
		AdvancementHolder upgradesupgradeExperience2 = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_experience2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_advanced_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/build_advanced_pedestal_structure")));
		AdvancementHolder upgradesupgradeSpeed = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_speed"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_SPEED.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder upgradesupgradeSpeed2 = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_speed2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_SPEED2.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		AdvancementHolder upgradesupgradeSpeed3 = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_speed3"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("collected_paltaeria", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_paltaeria")));
		AdvancementHolder upgradesupgradeYield = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_yield"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("crafted_previous_upgrade", SpectrumAdvancementCriteria.PEDESTAL_CRAFTING.createCriterion(new PedestalCraftingCriterion.Conditions(Optional.empty(), Optional.of(ItemPredicate.Builder.item().of(SpectrumBlocks.UPGRADE_YIELD.get()).build()), MinMaxBounds.Ints.ANY, MinMaxBounds.Ints.ANY)));
		builder.addCriterion("collected_pure_resource", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_pure_resource")));
		AdvancementHolder upgradesupgradeYield2 = builder.save(consumer, SpectrumCommon.locate("unlocks/upgrades/upgrade_yield2"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_fusion_shrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_fusion_shrine")));
		AdvancementHolder weatherclear = builder.save(consumer, SpectrumCommon.locate("unlocks/weather/clear"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_fusion_shrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_fusion_shrine")));
		builder.addCriterion("collected_mermaids_gem", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("collect_mermaids_gem")));
		AdvancementHolder weatherrain = builder.save(consumer, SpectrumCommon.locate("unlocks/weather/rain"), helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.addCriterion("built_fusion_shrine", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("build_fusion_shrine")));
		builder.addCriterion("collected_storm_stone", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("midgame/collect_storm_stone")));
		AdvancementHolder weatherthunder = builder.save(consumer, SpectrumCommon.locate("unlocks/weather/thunder"), helper);
		
	}
	
}
