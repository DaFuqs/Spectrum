package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.api.ink.color.*;

import net.minecraft.data.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.neoforge.client.model.generators.*;
import net.neoforged.neoforge.common.data.*;

import java.util.List;

public class SpectrumBlockModelProvider extends BlockModelProvider {

	public SpectrumBlockModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, "spectrum", existingFileHelper);
	}

	@Override
	protected void registerModels() {
		registerColorModels();
		registerGemstoneModels();
		registerNoxwoodModels();
		registerCrossModels();
		registerCubeAllModels();
		registerCubeColumnModels();
		registerCubeColumnHorizontalModels();
		registerCubeBottomTopModels();
		registerWithExistingParentModels();
		registerOrientableModels();
		registerOrientableVerticalModels();
		registerPaneNoSideModels();
		registerPaneNoSideAltModels();
		registerPanePostModels();
		registerPaneSideModels();
		registerPaneSideAltModels();
		registerSlabModels();
		registerStairModels();
		registerWallModels();
		registerButtonModels();
		registerFenceModels();
		registerPressurePlateModels();
		registerPaneModels();
		registerCarpetModels();
		registerLeavesModels();
		registerFlowerPotCrossModels();
		registerSingleTextureModels();
		registerColoredDoorModels();
		registerSignModels();

		var paltaeriaFloatblock = cubeColumn("paltaeria_floatblock", modLoc("block/paltaeria_floatblock"), modLoc("block/paltaeria_floatblock_top"));
		var paltaeriaFloatblockGroundTransform = paltaeriaFloatblock.transforms().transform(ItemDisplayContext.GROUND);
		paltaeriaFloatblockGroundTransform.rotation(0F, 0F, 180F);
		paltaeriaFloatblockGroundTransform.translation(0F, -4.5F, 0F);
		paltaeriaFloatblockGroundTransform.scale(0.25F, 0.25F, 0.25F);
		paltaeriaFloatblockGroundTransform.end();

		var paltaeriaOre = cubeAll("paltaeria_ore", modLoc("block/paltaeria_ore"));
		var paltaeriaOreGroundTransform = paltaeriaOre.transforms().transform(ItemDisplayContext.GROUND);
		paltaeriaOreGroundTransform.rotation(0F, 0F, 180F);
		paltaeriaOreGroundTransform.translation(0F, -4.5F, 0F);
		paltaeriaOreGroundTransform.scale(0.25F, 0.25F, 0.25F);
		paltaeriaOreGroundTransform.end();
	}

	private void withExistingParent(String name, String parent, String... textures) {
		var model = withExistingParent(name, ResourceLocation.parse(parent));
		for (int index = 0; index < textures.length; index += 2) {
			model.texture(textures[index], ResourceLocation.parse(textures[index + 1]));
		}
	}

	private void generateStairModels(String name, ResourceLocation side, ResourceLocation bottom, ResourceLocation top) {
		stairs(name + "_stairs", side, bottom, top);
		stairsInner(name + "_stairs_inner", side, bottom, top);
		stairsOuter(name + "_stairs_outer", side, bottom, top);
	}

	private void generateStairModels(String name, ResourceLocation texture) {
		generateStairModels(name, texture, texture, texture);
	}

	private void generateSlabModels(String name, ResourceLocation side, ResourceLocation bottom, ResourceLocation top) {
		slab(name + "_slab", side, bottom, top);
		slabTop(name + "_slab_top", side, bottom, top);
	}

	private void generateSlabModels(String name, ResourceLocation texture) {
		generateSlabModels(name, texture, texture, texture);
	}

	private void generateWallModels(String name, ResourceLocation texture) {
		wallInventory(name + "_wall_inventory", texture);
		wallPost(name + "_wall_post", texture);
		wallSide(name + "_wall_side", texture);
		wallSideTall(name + "_wall_side_tall", texture);
	}

	private void generateButtonModels(String name, ResourceLocation texture) {
		button(name + "_button", texture);
		buttonInventory(name + "_button_inventory", texture);
		buttonPressed(name + "_button_pressed", texture);
	}

	private void generateFenceModels(String name, ResourceLocation texture) {
		fenceGate(name + "_fence_gate", texture);
		fenceGateOpen(name + "_fence_gate_open", texture);
		fenceGateWall(name + "_fence_gate_wall", texture);
		fenceGateWallOpen(name + "_fence_gate_wall_open", texture);
		fenceInventory(name + "_fence_inventory", texture);
		fencePost(name + "_fence_post", texture);
		fenceSide(name + "_fence_side", texture);
	}

	private void generatePressurePlateModels(String name, ResourceLocation texture) {
		pressurePlate(name + "_pressure_plate", texture);
		pressurePlateDown(name + "_pressure_plate_down", texture);
	}

	private void generatePaneModels(String name, ResourceLocation glass, ResourceLocation top) {
		paneNoSide(name + "_pane_noside", glass);
		paneNoSideAlt(name + "_pane_noside_alt", glass);
		panePost(name + "_pane_post", glass, top);
		paneSide(name + "_pane_side", glass, top);
		paneSideAlt(name + "_pane_side_alt", glass, top);
	}

	private void registerSignModels() {
		for (String color : new String[]{"white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"}) {
			sign(color + "_sign", modLoc("block/" + color + "_planks"));
			sign(color + "_wall_sign", modLoc("block/stripped_" + color + "_log"));
			sign(color + "_hanging_sign", modLoc("block/" + color + "_planks"));
			sign(color + "_hanging_wall_sign", modLoc("block/stripped_" + color + "_log"));
		}

		for (String wood : new String[]{"chestnut", "slate", "ebony", "ivory"}) {
			sign(wood + "_noxwood_sign", modLoc("block/" + wood + "_noxwood_planks"));
			sign(wood + "_noxwood_wall_sign", modLoc("block/stripped_" + wood + "_noxcap_stem"));
			sign(wood + "_noxwood_hanging_sign", modLoc("block/" + wood + "_noxwood_planks"));
			sign(wood + "_noxwood_hanging_wall_sign", modLoc("block/stripped_" + wood + "_noxcap_stem"));
		}

		sign("weeping_gala_sign", modLoc("block/weeping_gala_planks"));
		sign("weeping_gala_wall_sign", modLoc("block/weeping_gala_planks"));
		sign("weeping_gala_hanging_sign", modLoc("block/weeping_gala_planks"));
		sign("weeping_gala_hanging_wall_sign", modLoc("block/weeping_gala_planks"));
	}

	private void registerCrossModels() {
		cross("abyssal_vines", ResourceLocation.parse("spectrum:block/abyssal_vines"));
		cross("abyssal_vines_fruiting", ResourceLocation.parse("spectrum:block/abyssal_vines_fruiting"));
		cross("abyssal_vines_tip", ResourceLocation.parse("spectrum:block/abyssal_vines_tip"));
		cross("abyssal_vines_tip_fruiting", ResourceLocation.parse("spectrum:block/abyssal_vines_tip_fruiting"));
		cross("aloe0", ResourceLocation.parse("spectrum:block/aloe0"));
		cross("aloe1", ResourceLocation.parse("spectrum:block/aloe1"));
		cross("aloe2", ResourceLocation.parse("spectrum:block/aloe2"));
		cross("aloe3", ResourceLocation.parse("spectrum:block/aloe3"));
		cross("aloe4", ResourceLocation.parse("spectrum:block/aloe4"));
		cross("amaranth_bushel", ResourceLocation.parse("spectrum:block/amaranth_bushel"));
		cross("amaranth_stage0_lower", ResourceLocation.parse("spectrum:block/amaranth_stage0_lower"));
		cross("amaranth_stage1_lower", ResourceLocation.parse("spectrum:block/amaranth_stage1_lower"));
		cross("amaranth_stage2_lower", ResourceLocation.parse("spectrum:block/amaranth_stage2_lower"));
		cross("amaranth_stage2_upper", ResourceLocation.parse("spectrum:block/amaranth_stage2_upper"));
		cross("amaranth_stage3_lower", ResourceLocation.parse("spectrum:block/amaranth_stage3_lower"));
		cross("amaranth_stage3_upper", ResourceLocation.parse("spectrum:block/amaranth_stage3_upper"));
		cross("amaranth_stage4_lower", ResourceLocation.parse("spectrum:block/amaranth_stage4_lower"));
		cross("amaranth_stage4_upper", ResourceLocation.parse("spectrum:block/amaranth_stage4_upper"));
		cross("apricotti", ResourceLocation.parse("spectrum:block/apricotti"));
		cross("black_spirit_sallow_vines_body_crystals", ResourceLocation.parse("spectrum:block/black_spirit_sallow_vines_body_crystals"));
		cross("black_spirit_sallow_vines_body_none", ResourceLocation.parse("spectrum:block/black_spirit_sallow_vines_body_none"));
		cross("black_spirit_sallow_vines_head_crystals", ResourceLocation.parse("spectrum:block/black_spirit_sallow_vines_head_crystals"));
		cross("black_spirit_sallow_vines_head_none", ResourceLocation.parse("spectrum:block/black_spirit_sallow_vines_head_none"));
		cross("blood_orchid0", ResourceLocation.parse("spectrum:block/blood_orchid0"));
		cross("blood_orchid1", ResourceLocation.parse("spectrum:block/blood_orchid1"));
		cross("blood_orchid2", ResourceLocation.parse("spectrum:block/blood_orchid2"));
		cross("blood_orchid3", ResourceLocation.parse("spectrum:block/blood_orchid3"));
		cross("blood_orchid4", ResourceLocation.parse("spectrum:block/blood_orchid4"));
		cross("blood_orchid5", ResourceLocation.parse("spectrum:block/blood_orchid5"));
		cross("bristle_sprouts_1", ResourceLocation.parse("spectrum:block/bristle_sprouts_1"));
		cross("bristle_sprouts_2", ResourceLocation.parse("spectrum:block/bristle_sprouts_2"));
		cross("bristle_sprouts_3", ResourceLocation.parse("spectrum:block/bristle_sprouts_3"));
		cross("bristle_sprouts_4", ResourceLocation.parse("spectrum:block/bristle_sprouts_4"));
		cross("cyan_spirit_sallow_vines_body_crystals", ResourceLocation.parse("spectrum:block/cyan_spirit_sallow_vines_body_crystals"));
		cross("cyan_spirit_sallow_vines_body_none", ResourceLocation.parse("spectrum:block/cyan_spirit_sallow_vines_body_none"));
		cross("cyan_spirit_sallow_vines_head_crystals", ResourceLocation.parse("spectrum:block/cyan_spirit_sallow_vines_head_crystals"));
		cross("cyan_spirit_sallow_vines_head_none", ResourceLocation.parse("spectrum:block/cyan_spirit_sallow_vines_head_none"));
		cross("doombloom0", ResourceLocation.parse("spectrum:block/doombloom0"));
		cross("doombloom1", ResourceLocation.parse("spectrum:block/doombloom1"));
		cross("doombloom2", ResourceLocation.parse("spectrum:block/doombloom2"));
		cross("doombloom3", ResourceLocation.parse("spectrum:block/doombloom3"));
		cross("doombloom4", ResourceLocation.parse("spectrum:block/doombloom4"));
		cross("humming_bell", ResourceLocation.parse("spectrum:block/humming_bell"));
		cross("jadeite_lotus_bulb", ResourceLocation.parse("spectrum:block/jadeite_lotus_bulb"));
		cross("jadeite_lotus_stem_bottom", ResourceLocation.parse("spectrum:block/jadeite_lotus_stem_bottom"));
		cross("jadeite_lotus_stem_top", ResourceLocation.parse("spectrum:block/jadeite_lotus_stem_top"));
		cross("magenta_spirit_sallow_vines_body_crystals", ResourceLocation.parse("spectrum:block/magenta_spirit_sallow_vines_body_crystals"));
		cross("magenta_spirit_sallow_vines_body_none", ResourceLocation.parse("spectrum:block/magenta_spirit_sallow_vines_body_none"));
		cross("magenta_spirit_sallow_vines_head_crystals", ResourceLocation.parse("spectrum:block/magenta_spirit_sallow_vines_head_crystals"));
		cross("magenta_spirit_sallow_vines_head_none", ResourceLocation.parse("spectrum:block/magenta_spirit_sallow_vines_head_none"));
		cross("mermaids_brush_full", ResourceLocation.parse("spectrum:block/mermaids_brush_full"));
		cross("mermaids_brush_none", ResourceLocation.parse("spectrum:block/mermaids_brush_none"));
		cross("mermaids_brush_some", ResourceLocation.parse("spectrum:block/mermaids_brush_some"));
		cross("nephrite_blossom_bulb", ResourceLocation.parse("spectrum:block/nephrite_blossom_bulb"));
		cross("nephrite_blossom_stem_bottom", ResourceLocation.parse("spectrum:block/nephrite_blossom_stem_bottom"));
		cross("nephrite_blossom_stem_top", ResourceLocation.parse("spectrum:block/nephrite_blossom_stem_top"));
		cross("nightdew", ResourceLocation.parse("spectrum:block/nightdew"));
		cross("nightdew_tip", ResourceLocation.parse("spectrum:block/nightdew_tip"));
		cross("ominous_sapling", ResourceLocation.parse("spectrum:block/ominous_sapling"));
		cross("quitoxic_reeds", ResourceLocation.parse("spectrum:block/quitoxic_reeds"));
		cross("resonant_lily", ResourceLocation.parse("spectrum:block/resonant_lily"));
		cross("sag_bubble", ResourceLocation.parse("spectrum:block/sag_bubble"));
		cross("sag_leaf", ResourceLocation.parse("spectrum:block/sag_leaf"));
		cross("sawblade_holly_bush_stage0", ResourceLocation.parse("spectrum:block/sawblade_holly_bush0"));
		cross("sawblade_holly_bush_stage1", ResourceLocation.parse("spectrum:block/sawblade_holly_bush1"));
		cross("sawblade_holly_bush_stage2", ResourceLocation.parse("spectrum:block/sawblade_holly_bush2"));
		cross("sawblade_holly_bush_stage3", ResourceLocation.parse("spectrum:block/sawblade_holly_bush3"));
		cross("small_sag_bubble", ResourceLocation.parse("spectrum:block/small_sag_bubble"));
		cross("sweet_pea", ResourceLocation.parse("spectrum:block/sweet_pea"));
		cross("tall_black_dragonjag_top", ResourceLocation.parse("spectrum:block/tall_black_dragonjag_top"));
		cross("tall_black_dragonjag_top_dead", ResourceLocation.parse("spectrum:block/tall_black_dragonjag_top_dead"));
		cross("tall_pink_dragonjag_top", ResourceLocation.parse("spectrum:block/tall_pink_dragonjag_top"));
		cross("tall_pink_dragonjag_top_dead", ResourceLocation.parse("spectrum:block/tall_pink_dragonjag_top_dead"));
		cross("tall_purple_dragonjag_top", ResourceLocation.parse("spectrum:block/tall_purple_dragonjag_top"));
		cross("tall_purple_dragonjag_top_dead", ResourceLocation.parse("spectrum:block/tall_purple_dragonjag_top_dead"));
		cross("tall_red_dragonjag_top", ResourceLocation.parse("spectrum:block/tall_red_dragonjag_top"));
		cross("tall_red_dragonjag_top_dead", ResourceLocation.parse("spectrum:block/tall_red_dragonjag_top_dead"));
		cross("tall_yellow_dragonjag_top", ResourceLocation.parse("spectrum:block/tall_yellow_dragonjag_top"));
		cross("tall_yellow_dragonjag_top_dead", ResourceLocation.parse("spectrum:block/tall_yellow_dragonjag_top_dead"));
		cross("varia_sprout", ResourceLocation.parse("spectrum:block/varia_sprout"));
		cross("varia_sprout_2", ResourceLocation.parse("spectrum:block/varia_sprout_2"));
		cross("varia_sprout_3", ResourceLocation.parse("spectrum:block/varia_sprout_3"));
		cross("varia_sprout_4", ResourceLocation.parse("spectrum:block/varia_sprout_4"));
		cross("varia_sprout_5", ResourceLocation.parse("spectrum:block/varia_sprout_5"));
		cross("varia_sprout_6", ResourceLocation.parse("spectrum:block/varia_sprout_6"));
		cross("weeping_gala_fronds", ResourceLocation.parse("spectrum:block/weeping_gala_fronds"));
		cross("weeping_gala_fronds_plant", ResourceLocation.parse("spectrum:block/weeping_gala_fronds_tip"));
		cross("weeping_gala_fronds_plant_resin", ResourceLocation.parse("spectrum:block/weeping_gala_fronds_sprig_resin"));
		cross("weeping_gala_fronds_plant_sprig", ResourceLocation.parse("spectrum:block/weeping_gala_fronds_sprig"));
		cross("weeping_gala_sprig", ResourceLocation.parse("spectrum:block/weeping_gala_sprig"));
		cross("white_spirit_sallow_vines_body_crystals", ResourceLocation.parse("spectrum:block/white_spirit_sallow_vines_body_crystals"));
		cross("white_spirit_sallow_vines_body_none", ResourceLocation.parse("spectrum:block/white_spirit_sallow_vines_body_none"));
		cross("white_spirit_sallow_vines_head_crystals", ResourceLocation.parse("spectrum:block/white_spirit_sallow_vines_head_crystals"));
		cross("white_spirit_sallow_vines_head_none", ResourceLocation.parse("spectrum:block/white_spirit_sallow_vines_head_none"));
		cross("yellow_spirit_sallow_vines_body_crystals", ResourceLocation.parse("spectrum:block/yellow_spirit_sallow_vines_body_crystals"));
		cross("yellow_spirit_sallow_vines_body_none", ResourceLocation.parse("spectrum:block/yellow_spirit_sallow_vines_body_none"));
		cross("yellow_spirit_sallow_vines_head_crystals", ResourceLocation.parse("spectrum:block/yellow_spirit_sallow_vines_head_crystals"));
		cross("yellow_spirit_sallow_vines_head_none", ResourceLocation.parse("spectrum:block/yellow_spirit_sallow_vines_head_none"));
	}

	private void registerCubeAllModels() {
		cubeAll("ash", ResourceLocation.parse("spectrum:block/ash"));
		cubeAll("ash2", ResourceLocation.parse("spectrum:block/ash2"));
		cubeAll("ash3", ResourceLocation.parse("spectrum:block/ash3"));
		cubeAll("ash4", ResourceLocation.parse("spectrum:block/ash4"));
		cubeAll("azurite_bricks", ResourceLocation.parse("spectrum:block/azurite_bricks"));
		cubeAll("azurite_ore", ResourceLocation.parse("spectrum:block/azurite_ore"));
		cubeAll("basal_marble_bricks", ResourceLocation.parse("spectrum:block/basal_marble_bricks"));
		cubeAll("basal_marble_tiles", ResourceLocation.parse("spectrum:block/basal_marble_tiles"));
		cubeAll("basalt_bricks", ResourceLocation.parse("spectrum:block/basalt_bricks"));
		cubeAll("basalt_tiles", ResourceLocation.parse("spectrum:block/basalt_tiles"));
		cubeAll("bedrock_dust_block", ResourceLocation.parse("spectrum:block/bedrock_dust_block"));
		cubeAll("bismuth_block", ResourceLocation.parse("spectrum:block/bismuth_block"));
		cubeAll("bismuth_bricks", ResourceLocation.parse("spectrum:block/bismuth_bricks"));
		cubeAll("black_materia", ResourceLocation.parse("spectrum:block/black_materia"));
		cubeAll("black_sludge", ResourceLocation.parse("spectrum:block/black_sludge"));
		cubeAll("blackslag_azurite_ore", ResourceLocation.parse("spectrum:block/blackslag_azurite_ore"));
		cubeAll("blackslag_bricks", ResourceLocation.parse("spectrum:block/blackslag_bricks"));
		cubeAll("blackslag_tiles", ResourceLocation.parse("spectrum:block/blackslag_tiles"));
		cubeAll("blazing_crystal", ResourceLocation.parse("spectrum:block/blazing_crystal"));
		cubeAll("block_flooder", ResourceLocation.parse("spectrum:block/block_flooder"));
		cubeAll("bloodstone_bricks", ResourceLocation.parse("spectrum:block/bloodstone_bricks"));
		cubeAll("bone_ash_bricks", ResourceLocation.parse("spectrum:block/bone_ash_bricks"));
		cubeAll("bone_ash_tiles", ResourceLocation.parse("spectrum:block/bone_ash_tiles"));
		cubeAll("bottomless_bundle_locked", ResourceLocation.parse("spectrum:block/bottomless_bundle_particle_locked"));
		cubeAll("bottomless_bundle_unlocked", ResourceLocation.parse("spectrum:block/bottomless_bundle_particle_unlocked"));
		cubeAll("calcite_bricks", ResourceLocation.parse("spectrum:block/calcite_bricks"));
		cubeAll("calcite_tiles", ResourceLocation.parse("spectrum:block/calcite_tiles"));
		cubeAll("chiseled_amethyst", ResourceLocation.parse("spectrum:block/chiseled_amethyst"));
		cubeAll("chiseled_amethyst_glass", ResourceLocation.parse("spectrum:block/chiseled_amethyst_glass"));
		cubeAll("chiseled_citrine", ResourceLocation.parse("spectrum:block/chiseled_citrine"));
		cubeAll("chiseled_citrine_glass", ResourceLocation.parse("spectrum:block/chiseled_citrine_glass"));
		cubeAll("chiseled_moonstone", ResourceLocation.parse("spectrum:block/chiseled_moonstone"));
		cubeAll("chiseled_moonstone_glass", ResourceLocation.parse("spectrum:block/chiseled_moonstone_glass"));
		cubeAll("chiseled_onyx", ResourceLocation.parse("spectrum:block/chiseled_onyx"));
		cubeAll("chiseled_onyx_glass", ResourceLocation.parse("spectrum:block/chiseled_onyx_glass"));
		cubeAll("chiseled_polished_blackslag", ResourceLocation.parse("spectrum:block/chiseled_polished_blackslag"));
		cubeAll("chiseled_topaz", ResourceLocation.parse("spectrum:block/chiseled_topaz"));
		cubeAll("chiseled_topaz_glass", ResourceLocation.parse("spectrum:block/chiseled_topaz_glass"));
		cubeAll("cobbled_blackslag", ResourceLocation.parse("spectrum:block/cobbled_blackslag"));
		cubeAll("cracked_basalt_bricks", ResourceLocation.parse("spectrum:block/cracked_basalt_bricks"));
		cubeAll("cracked_basalt_tiles", ResourceLocation.parse("spectrum:block/cracked_basalt_tiles"));
		cubeAll("cracked_blackslag_bricks", ResourceLocation.parse("spectrum:block/cracked_blackslag_bricks"));
		cubeAll("cracked_blackslag_tiles", ResourceLocation.parse("spectrum:block/cracked_blackslag_tiles"));
		cubeAll("cracked_calcite_bricks", ResourceLocation.parse("spectrum:block/cracked_calcite_bricks"));
		cubeAll("cracked_calcite_tiles", ResourceLocation.parse("spectrum:block/cracked_calcite_tiles"));
		cubeAll("decay_away", ResourceLocation.parse("spectrum:block/decay_away"));
		cubeAll("deepslate_amethyst_ore", ResourceLocation.parse("spectrum:block/deepslate_amethyst_ore"));
		cubeAll("deepslate_azurite_ore", ResourceLocation.parse("spectrum:block/deepslate_azurite_ore"));
		cubeAll("deepslate_citrine_ore", ResourceLocation.parse("spectrum:block/deepslate_citrine_ore"));
		cubeAll("deepslate_malachite_ore", ResourceLocation.parse("spectrum:block/deepslate_malachite_ore"));
		cubeAll("deepslate_moonstone_ore", ResourceLocation.parse("spectrum:block/deepslate_moonstone_ore"));
		cubeAll("deepslate_onyx_ore", ResourceLocation.parse("spectrum:block/deepslate_onyx_ore"));
		cubeAll("deepslate_shimmerstone_ore", ResourceLocation.parse("spectrum:block/deepslate_shimmerstone_ore"));
		cubeAll("deepslate_topaz_ore", ResourceLocation.parse("spectrum:block/deepslate_topaz_ore"));
		cubeAll("dike_gate", ResourceLocation.parse("spectrum:block/dike_gate"));
		cubeAll("downstone", ResourceLocation.parse("spectrum:block/downstone"));
		cubeAll("dream_gate", ResourceLocation.parse("spectrum:block/dream_gate"));
		cubeAll("ender_glass_no_collision", ResourceLocation.parse("spectrum:block/ender_glass_no_collision"));
		cubeAll("ender_glass_solid", ResourceLocation.parse("spectrum:block/ender_glass_solid"));
		cubeAll("ender_glass_translucent", ResourceLocation.parse("spectrum:block/ender_glass_translucent"));
		cubeAll("ethereal_platform", ResourceLocation.parse("spectrum:block/ethereal_platform"));
		cubeAll("exposed_polished_shale_clay", ResourceLocation.parse("spectrum:block/exposed_polished_shale_clay"));
		cubeAll("exposed_shale_clay_bricks", ResourceLocation.parse("spectrum:block/exposed_shale_clay_bricks"));
		cubeAll("exposed_shale_clay_tiles", ResourceLocation.parse("spectrum:block/exposed_shale_clay_tiles"));
		cubeAll("fading_default", ResourceLocation.parse("spectrum:block/fading_default"));
		cubeAll("fading_none", ResourceLocation.parse("spectrum:block/fading_none"));
		cubeAll("failing_default", ResourceLocation.parse("spectrum:block/failing_default"));
		cubeAll("failing_none", ResourceLocation.parse("spectrum:block/failing_none"));
		cubeAll("forfeiture_default", ResourceLocation.parse("spectrum:block/forfeiture_default"));
		cubeAll("forfeiture_none", ResourceLocation.parse("spectrum:block/forfeiture_none"));
		cubeAll("frostbite_crystal", ResourceLocation.parse("spectrum:block/frostbite_crystal"));
		cubeAll("hummingstone", ResourceLocation.parse("spectrum:block/hummingstone"));
		cubeAll("hummingstone_glass", ResourceLocation.parse("spectrum:block/hummingstone_glass"));
		cubeAll("hummingstone_humming", ResourceLocation.parse("spectrum:block/hummingstone_humming"));
		cubeAll("jade_vine_petal_block", ResourceLocation.parse("spectrum:block/jade_vine_petal_block"));
		cubeAll("jadeite_petal_block", ResourceLocation.parse("spectrum:block/jadeite_petal_block"));
		cubeAll("lava_sponge", ResourceLocation.parse("spectrum:block/lava_sponge"));
		cubeAll("malachite_bricks", ResourceLocation.parse("spectrum:block/malachite_bricks"));
		cubeAll("malachite_ore", ResourceLocation.parse("spectrum:block/malachite_ore"));
		cubeAll("mixed_gemstone_bricks", ResourceLocation.parse("spectrum:block/mixed_gemstone_bricks"));
		cubeAll("mixed_refined_crystal_bricks", ResourceLocation.parse("spectrum:block/mixed_refined_crystal_bricks"));
		cubeAll("notched_polished_basalt", ResourceLocation.parse("spectrum:block/notched_polished_basalt"));
		cubeAll("notched_polished_calcite", ResourceLocation.parse("spectrum:block/notched_polished_calcite"));
		cubeAll("polished_basalt", ResourceLocation.parse("spectrum:block/polished_basalt"));
		cubeAll("polished_blackslag", ResourceLocation.parse("spectrum:block/polished_blackslag"));
		cubeAll("polished_bone_ash", ResourceLocation.parse("spectrum:block/polished_bone_ash"));
		cubeAll("polished_calcite", ResourceLocation.parse("spectrum:block/polished_calcite"));
		cubeAll("polished_shale_clay", ResourceLocation.parse("spectrum:block/polished_shale_clay"));
		cubeAll("preservation_bricks", ResourceLocation.parse("spectrum:block/preservation_bricks"));
		cubeAll("preservation_glass", ResourceLocation.parse("spectrum:block/preservation_glass"));
		cubeAll("preservation_redstone_detector", ResourceLocation.parse("spectrum:block/preservation_redstone_detector"));
		cubeAll("preservation_redstone_detector_lit", ResourceLocation.parse("spectrum:block/preservation_redstone_detector_lit"));
		cubeAll("preservation_redstone_emitter", ResourceLocation.parse("spectrum:block/preservation_redstone_emitter"));
		cubeAll("preservation_redstone_emitter_lit", ResourceLocation.parse("spectrum:block/preservation_redstone_emitter_lit"));
		cubeAll("preservation_sensor", ResourceLocation.parse("spectrum:block/preservation_sensor"));
		cubeAll("preservation_sensor_on", ResourceLocation.parse("spectrum:block/preservation_sensor_on"));
		cubeAll("pure_certus_quartz_block", ResourceLocation.parse("spectrum:block/pure_certus_quartz_block"));
		cubeAll("pure_coal_block", ResourceLocation.parse("spectrum:block/pure_coal_block"));
		cubeAll("pure_copper_block", ResourceLocation.parse("spectrum:block/pure_copper_block"));
		cubeAll("pure_diamond_block", ResourceLocation.parse("spectrum:block/pure_diamond_block"));
		cubeAll("pure_echo_block", ResourceLocation.parse("spectrum:block/pure_echo_block"));
		cubeAll("pure_emerald_block", ResourceLocation.parse("spectrum:block/pure_emerald_block"));
		cubeAll("pure_fluix_block", ResourceLocation.parse("spectrum:block/pure_fluix_block"));
		cubeAll("pure_globette_block", ResourceLocation.parse("spectrum:block/pure_globette_block"));
		cubeAll("pure_globette_end_block", ResourceLocation.parse("spectrum:block/pure_globette_end_block"));
		cubeAll("pure_globette_nether_block", ResourceLocation.parse("spectrum:block/pure_globette_nether_block"));
		cubeAll("pure_glowstone_block", ResourceLocation.parse("spectrum:block/pure_glowstone_block"));
		cubeAll("pure_gold_block", ResourceLocation.parse("spectrum:block/pure_gold_block"));
		cubeAll("pure_iron_block", ResourceLocation.parse("spectrum:block/pure_iron_block"));
		cubeAll("pure_lapis_block", ResourceLocation.parse("spectrum:block/pure_lapis_block"));
		cubeAll("pure_netherite_scrap_block", ResourceLocation.parse("spectrum:block/pure_netherite_scrap_block"));
		cubeAll("pure_prismarine_block", ResourceLocation.parse("spectrum:block/pure_prismarine_block"));
		cubeAll("pure_quartz_block", ResourceLocation.parse("spectrum:block/pure_quartz_block"));
		cubeAll("pure_redstone_block", ResourceLocation.parse("spectrum:block/pure_redstone_block"));
		cubeAll("pure_zinc_block", ResourceLocation.parse("spectrum:block/pure_zinc_block"));
		cubeAll("pyrite_plating", ResourceLocation.parse("spectrum:block/pyrite_plating"));
		cubeAll("pyrite_stack", ResourceLocation.parse("spectrum:block/pyrite_stack"));
		cubeAll("pyrite_tiles", ResourceLocation.parse("spectrum:block/pyrite_tiles"));
		cubeAll("radiant_glass", ResourceLocation.parse("spectrum:block/radiant_glass"));
		cubeAll("radiating_ender", ResourceLocation.parse("spectrum:block/radiating_ender"));
		cubeAll("raw_azurite_block", ResourceLocation.parse("spectrum:block/raw_azurite_block"));
		cubeAll("raw_bloodstone_block", ResourceLocation.parse("spectrum:block/raw_bloodstone_block"));
		cubeAll("raw_malachite_block", ResourceLocation.parse("spectrum:block/raw_malachite_block"));
		cubeAll("redstone_sand", ResourceLocation.parse("spectrum:block/redstone_sand"));
		cubeAll("redstone_sand_1", ResourceLocation.parse("spectrum:block/redstone_sand_1"));
		cubeAll("redstone_sand_10", ResourceLocation.parse("spectrum:block/redstone_sand_10"));
		cubeAll("redstone_sand_11", ResourceLocation.parse("spectrum:block/redstone_sand_11"));
		cubeAll("redstone_sand_12", ResourceLocation.parse("spectrum:block/redstone_sand_12"));
		cubeAll("redstone_sand_13", ResourceLocation.parse("spectrum:block/redstone_sand_13"));
		cubeAll("redstone_sand_14", ResourceLocation.parse("spectrum:block/redstone_sand_14"));
		cubeAll("redstone_sand_15", ResourceLocation.parse("spectrum:block/redstone_sand_15"));
		cubeAll("redstone_sand_2", ResourceLocation.parse("spectrum:block/redstone_sand_2"));
		cubeAll("redstone_sand_3", ResourceLocation.parse("spectrum:block/redstone_sand_3"));
		cubeAll("redstone_sand_4", ResourceLocation.parse("spectrum:block/redstone_sand_4"));
		cubeAll("redstone_sand_5", ResourceLocation.parse("spectrum:block/redstone_sand_5"));
		cubeAll("redstone_sand_6", ResourceLocation.parse("spectrum:block/redstone_sand_6"));
		cubeAll("redstone_sand_7", ResourceLocation.parse("spectrum:block/redstone_sand_7"));
		cubeAll("redstone_sand_8", ResourceLocation.parse("spectrum:block/redstone_sand_8"));
		cubeAll("redstone_sand_9", ResourceLocation.parse("spectrum:block/redstone_sand_9"));
		cubeAll("rock_crystal", ResourceLocation.parse("spectrum:block/rock_crystal"));
		cubeAll("rotten_ground", ResourceLocation.parse("spectrum:block/rotten_ground"));
		cubeAll("rotten_ground_boil", ResourceLocation.parse("spectrum:block/rotten_ground_boil"));
		cubeAll("rotten_ground_bony", ResourceLocation.parse("spectrum:block/rotten_ground_bony"));
		cubeAll("ruin_default", ResourceLocation.parse("spectrum:block/ruin_default"));
		cubeAll("ruin_none", ResourceLocation.parse("spectrum:block/ruin_none"));
		cubeAll("shale_clay_bricks", ResourceLocation.parse("spectrum:block/shale_clay_bricks"));
		cubeAll("shale_clay_tiles", ResourceLocation.parse("spectrum:block/shale_clay_tiles"));
		cubeAll("shimmering_preservation_bricks", ResourceLocation.parse("spectrum:block/shimmering_preservation_bricks"));
		cubeAll("shimmering_preservation_bricks_fast", ResourceLocation.parse("spectrum:block/shimmering_preservation_bricks_fast"));
		cubeAll("shimmering_preservation_bricks_slow", ResourceLocation.parse("spectrum:block/shimmering_preservation_bricks_slow"));
		cubeAll("shimmerstone_block", ResourceLocation.parse("spectrum:block/shimmerstone_block"));
		cubeAll("shimmerstone_ore", ResourceLocation.parse("spectrum:block/shimmerstone_ore"));
		cubeAll("slush", ResourceLocation.parse("spectrum:block/slush"));
		cubeAll("stardust_block", ResourceLocation.parse("spectrum:block/stardust_block"));
		cubeAll("stratine_ore", ResourceLocation.parse("spectrum:block/stratine_ore"));
		cubeAll("suspicious_ash_0", ResourceLocation.parse("spectrum:block/suspicious_ash_0"));
		cubeAll("suspicious_ash_1", ResourceLocation.parse("spectrum:block/suspicious_ash_1"));
		cubeAll("suspicious_ash_2", ResourceLocation.parse("spectrum:block/suspicious_ash_2"));
		cubeAll("suspicious_ash_3", ResourceLocation.parse("spectrum:block/suspicious_ash_3"));
		cubeAll("suspicious_black_sludge_0", ResourceLocation.parse("spectrum:block/suspicious_black_sludge_0"));
		cubeAll("suspicious_black_sludge_1", ResourceLocation.parse("spectrum:block/suspicious_black_sludge_1"));
		cubeAll("suspicious_black_sludge_2", ResourceLocation.parse("spectrum:block/suspicious_black_sludge_2"));
		cubeAll("suspicious_black_sludge_3", ResourceLocation.parse("spectrum:block/suspicious_black_sludge_3"));
		cubeAll("suspicious_rotten_ground_0", ResourceLocation.parse("spectrum:block/suspicious_rotten_ground_0"));
		cubeAll("suspicious_rotten_ground_1", ResourceLocation.parse("spectrum:block/suspicious_rotten_ground_1"));
		cubeAll("suspicious_rotten_ground_2", ResourceLocation.parse("spectrum:block/suspicious_rotten_ground_2"));
		cubeAll("suspicious_rotten_ground_3", ResourceLocation.parse("spectrum:block/suspicious_rotten_ground_3"));
		cubeAll("suspicious_slush_0", ResourceLocation.parse("spectrum:block/suspicious_slush_0"));
		cubeAll("suspicious_slush_1", ResourceLocation.parse("spectrum:block/suspicious_slush_1"));
		cubeAll("suspicious_slush_2", ResourceLocation.parse("spectrum:block/suspicious_slush_2"));
		cubeAll("suspicious_slush_3", ResourceLocation.parse("spectrum:block/suspicious_slush_3"));
		cubeAll("tinted_preservation_glass", ResourceLocation.parse("spectrum:block/tinted_preservation_glass"));
		cubeAll("universe_spyhole", ResourceLocation.parse("spectrum:block/universe_spyhole"));
		cubeAll("weathered_polished_shale_clay", ResourceLocation.parse("spectrum:block/weathered_polished_shale_clay"));
		cubeAll("weathered_shale_clay_bricks", ResourceLocation.parse("spectrum:block/weathered_shale_clay_bricks"));
		cubeAll("weathered_shale_clay_tiles", ResourceLocation.parse("spectrum:block/weathered_shale_clay_tiles"));
		cubeAll("weeping_gala_lamp_off", ResourceLocation.parse("spectrum:block/weeping_gala_lamp_off"));
		cubeAll("weeping_gala_lamp_on", ResourceLocation.parse("spectrum:block/weeping_gala_lamp_on"));
		cubeAll("weeping_gala_planks", ResourceLocation.parse("spectrum:block/weeping_gala_planks"));
		cubeAll("wet_lava_sponge", ResourceLocation.parse("spectrum:block/wet_lava_sponge"));
	}

	private void registerCubeColumnModels() {
		cubeColumn("basal_marble", ResourceLocation.parse("spectrum:block/basal_marble"), ResourceLocation.parse("spectrum:block/basal_marble_top"));
		cubeColumn("basal_marble_pillar", ResourceLocation.parse("spectrum:block/basal_marble_pillar_side"), ResourceLocation.parse("spectrum:block/basal_marble_pillar_top"));
		cubeColumn("blackslag", ResourceLocation.parse("spectrum:block/blackslag"), ResourceLocation.parse("spectrum:block/blackslag_top"));
		cubeColumn("blackslag_amethyst_ore", ResourceLocation.parse("spectrum:block/blackslag_amethyst_ore"), ResourceLocation.parse("spectrum:block/blackslag_amethyst_ore_top"));
		cubeColumn("blackslag_citrine_ore", ResourceLocation.parse("spectrum:block/blackslag_citrine_ore"), ResourceLocation.parse("spectrum:block/blackslag_citrine_ore_top"));
		cubeColumn("blackslag_coal_ore", ResourceLocation.parse("spectrum:block/blackslag_coal_ore"), ResourceLocation.parse("spectrum:block/blackslag_coal_ore_top"));
		cubeColumn("blackslag_copper_ore", ResourceLocation.parse("spectrum:block/blackslag_copper_ore"), ResourceLocation.parse("spectrum:block/blackslag_copper_ore_top"));
		cubeColumn("blackslag_diamond_ore", ResourceLocation.parse("spectrum:block/blackslag_diamond_ore"), ResourceLocation.parse("spectrum:block/blackslag_diamond_ore_top"));
		cubeColumn("blackslag_emerald_ore", ResourceLocation.parse("spectrum:block/blackslag_emerald_ore"), ResourceLocation.parse("spectrum:block/blackslag_emerald_ore_top"));
		cubeColumn("blackslag_gold_ore", ResourceLocation.parse("spectrum:block/blackslag_gold_ore"), ResourceLocation.parse("spectrum:block/blackslag_gold_ore_top"));
		cubeColumn("blackslag_iron_ore", ResourceLocation.parse("spectrum:block/blackslag_iron_ore"), ResourceLocation.parse("spectrum:block/blackslag_iron_ore_top"));
		cubeColumn("blackslag_lapis_ore", ResourceLocation.parse("spectrum:block/blackslag_lapis_ore"), ResourceLocation.parse("spectrum:block/blackslag_lapis_ore_top"));
		cubeColumn("blackslag_malachite_ore", ResourceLocation.parse("spectrum:block/blackslag_malachite_ore"), ResourceLocation.parse("spectrum:block/blackslag_malachite_ore_top"));
		cubeColumn("blackslag_moonstone_ore", ResourceLocation.parse("spectrum:block/blackslag_moonstone_ore"), ResourceLocation.parse("spectrum:block/blackslag_moonstone_ore_top"));
		cubeColumn("blackslag_onyx_ore", ResourceLocation.parse("spectrum:block/blackslag_onyx_ore"), ResourceLocation.parse("spectrum:block/blackslag_onyx_ore_top"));
		cubeColumn("blackslag_redstone_ore", ResourceLocation.parse("spectrum:block/blackslag_redstone_ore"), ResourceLocation.parse("spectrum:block/blackslag_redstone_ore_top"));
		cubeColumn("blackslag_shimmerstone_ore", ResourceLocation.parse("spectrum:block/blackslag_shimmerstone_ore"), ResourceLocation.parse("spectrum:block/blackslag_shimmerstone_ore_top"));
		cubeColumn("blackslag_topaz_ore", ResourceLocation.parse("spectrum:block/blackslag_topaz_ore"), ResourceLocation.parse("spectrum:block/blackslag_topaz_ore_top"));
		cubeColumn("cracked_dragonbone", ResourceLocation.parse("spectrum:block/cracked_dragonbone_side"), ResourceLocation.parse("spectrum:block/cracked_dragonbone_top"));
		cubeColumn("deep_light_chiseled_preservation_stone", ResourceLocation.parse("spectrum:block/deep_light_chiseled_preservation_stone"), ResourceLocation.parse("spectrum:block/preservation_stone_top_generic"));
		cubeColumn("dike_chiseled_preservation_stone", ResourceLocation.parse("spectrum:block/dike_chiseled_preservation_stone"), ResourceLocation.parse("spectrum:block/preservation_stone_top_generic"));
		cubeColumn("dragonbone", ResourceLocation.parse("spectrum:block/dragonbone_side"), ResourceLocation.parse("spectrum:block/dragonbone_top"));
		cubeColumn("dream_chiseled_preservation_stone", ResourceLocation.parse("spectrum:block/dream_chiseled_preservation_stone"), ResourceLocation.parse("spectrum:block/preservation_stone_top_generic"));
		cubeColumn("glistering_melon", ResourceLocation.parse("spectrum:block/glistering_melon_side"), ResourceLocation.parse("spectrum:block/glistering_melon_top"));
		cubeColumn("hover_block", ResourceLocation.parse("spectrum:block/hover_block_side"), ResourceLocation.parse("spectrum:block/hover_block_top"));
		cubeColumn("polished_basalt_crest", ResourceLocation.parse("spectrum:block/polished_basalt_crest_side"), ResourceLocation.parse("spectrum:block/polished_basalt_crest_top"));
		cubeColumn("polished_basalt_pillar", ResourceLocation.parse("spectrum:block/polished_basalt_pillar_side"), ResourceLocation.parse("spectrum:block/polished_basalt_pillar_top"));
		cubeColumn("polished_blackslag_pillar", ResourceLocation.parse("spectrum:block/polished_blackslag_pillar"), ResourceLocation.parse("spectrum:block/chiseled_polished_blackslag"));
		cubeColumn("polished_bone_ash_pillar", ResourceLocation.parse("spectrum:block/polished_bone_ash_pillar_side"), ResourceLocation.parse("spectrum:block/polished_bone_ash_pillar_top"));
		cubeColumn("polished_calcite_crest", ResourceLocation.parse("spectrum:block/polished_calcite_crest_side"), ResourceLocation.parse("spectrum:block/polished_calcite_crest_top"));
		cubeColumn("polished_calcite_pillar", ResourceLocation.parse("spectrum:block/polished_calcite_pillar_side"), ResourceLocation.parse("spectrum:block/polished_calcite_pillar_top"));
		cubeColumn("powder_chiseled_preservation_stone", ResourceLocation.parse("spectrum:block/powder_chiseled_preservation_stone"), ResourceLocation.parse("spectrum:block/preservation_stone_top_generic"));
		cubeColumn("pure_bloodstone_block", ResourceLocation.parse("spectrum:block/pure_bloodstone_block_side"), ResourceLocation.parse("spectrum:block/pure_bloodstone_block_top"));
		cubeColumn("pure_malachite_block", ResourceLocation.parse("spectrum:block/pure_malachite_block"), ResourceLocation.parse("spectrum:block/pure_malachite_block_top"));
		cubeColumn("pyrite", ResourceLocation.parse("spectrum:block/pyrite_side"), ResourceLocation.parse("spectrum:block/pyrite_top"));
		cubeColumn("pyrite_paneling", ResourceLocation.parse("spectrum:block/pyrite_paneling"), ResourceLocation.parse("spectrum:block/pyrite_plating"));
		cubeColumn("pyrite_pile", ResourceLocation.parse("spectrum:block/pyrite_pile_side"), ResourceLocation.parse("spectrum:block/pyrite_pile_top"));
		cubeColumn("pyrite_relief", ResourceLocation.parse("spectrum:block/pyrite_relief_side"), ResourceLocation.parse("spectrum:block/pyrite_tubing_top"));
		cubeColumn("pyrite_tubing", ResourceLocation.parse("spectrum:block/pyrite_tubing_side"), ResourceLocation.parse("spectrum:block/pyrite_tubing_top"));
		cubeColumn("pyrite_vent", ResourceLocation.parse("spectrum:block/pyrite_vent"), ResourceLocation.parse("spectrum:block/pyrite_plating"));
		cubeColumn("shale_clay", ResourceLocation.parse("spectrum:block/shale_clay_side"), ResourceLocation.parse("spectrum:block/shale_clay_top"));
		cubeColumn("spirit_sallow_heart", ResourceLocation.parse("spectrum:block/spirit_sallow_heart"), ResourceLocation.parse("spectrum:block/spirit_sallow_log_top"));
		cubeColumn("spirit_sallow_log", ResourceLocation.parse("spectrum:block/spirit_sallow_log"), ResourceLocation.parse("spectrum:block/spirit_sallow_log_top"));
		cubeColumn("spirit_sallow_roots", ResourceLocation.parse("spectrum:block/spirit_sallow_roots"), ResourceLocation.parse("spectrum:block/spirit_sallow_roots"));
		cubeColumn("stratine_floatblock", ResourceLocation.parse("spectrum:block/stratine_floatblock"), ResourceLocation.parse("spectrum:block/stratine_floatblock_top"));
		cubeColumn("stripped_weeping_gala_log", ResourceLocation.parse("spectrum:block/stripped_weeping_gala_log"), ResourceLocation.parse("spectrum:block/stripped_weeping_gala_log_top"));
		cubeColumn("stripped_weeping_gala_wood", ResourceLocation.parse("spectrum:block/stripped_weeping_gala_log"), ResourceLocation.parse("spectrum:block/stripped_weeping_gala_log"));
		cubeColumn("weeping_gala_log", ResourceLocation.parse("spectrum:block/weeping_gala_log"), ResourceLocation.parse("spectrum:block/weeping_gala_log_top"));
		cubeColumn("weeping_gala_pillar", ResourceLocation.parse("spectrum:block/weeping_gala_pillar_side"), ResourceLocation.parse("spectrum:block/weeping_gala_pillar_top"));
		cubeColumn("weeping_gala_wood", ResourceLocation.parse("spectrum:block/weeping_gala_log"), ResourceLocation.parse("spectrum:block/weeping_gala_log"));
	}

	private void registerCubeColumnHorizontalModels() {
		cubeColumnHorizontal("spirit_sallow_log_horizontal", modLoc("block/spirit_sallow_log"), modLoc("block/spirit_sallow_log_top"));
		cubeColumnHorizontal("spirit_sallow_roots_horizontal", modLoc("block/spirit_sallow_roots"), modLoc("block/spirit_sallow_roots"));
		cubeColumnHorizontal("stripped_weeping_gala_log_horizontal", modLoc("block/stripped_weeping_gala_log"), modLoc("block/stripped_weeping_gala_log_top"));
		cubeColumnHorizontal("weeping_gala_log_horizontal", modLoc("block/weeping_gala_log"), modLoc("block/weeping_gala_log_top"));
	}

	private void registerCubeBottomTopModels() {
		cubeBottomTop("ashen_blackslag", modLoc("block/ashen_blackslag_side"), modLoc("block/blackslag_top"), modLoc("block/ashen_blackslag_top")).texture("particle", modLoc("block/ashen_blackslag_top"));
		cubeBottomTop("dike_gate_fountain", modLoc("block/dike_gate_fountain_side"), modLoc("block/preservation_stone"), modLoc("block/dike_gate_fountain_top")).texture("particle", modLoc("block/preservation_stone"));
		cubeBottomTop("neolith_block", modLoc("block/neolith_block_side"), modLoc("block/neolith_block_bottom"), modLoc("block/neolith_block_top"));
		cubeBottomTop("overgrown_slush", modLoc("block/overgrown_slush_side"), modLoc("block/slush"), modLoc("block/overgrown_slush_top")).texture("particle", modLoc("block/overgrown_slush_top"));
		cubeBottomTop("overgrown_slush_snow", modLoc("block/overgrown_slush_snow_side"), modLoc("block/slush"), modLoc("block/overgrown_slush_snow_top")).texture("particle", modLoc("block/overgrown_slush_snow_top"));
		cubeBottomTop("polished_basal_marble", modLoc("block/polished_basal_marble_side"), modLoc("block/polished_basal_marble_bottom"), modLoc("block/polished_basal_marble_top"));
		cubeBottomTop("preservation_stone", modLoc("block/preservation_stone"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_0"));
		cubeBottomTop("preservation_stone_1", modLoc("block/preservation_stone_1"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_3"));
		cubeBottomTop("preservation_stone_10", modLoc("block/preservation_stone_10"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_3"));
		cubeBottomTop("preservation_stone_2", modLoc("block/preservation_stone_2"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_1"));
		cubeBottomTop("preservation_stone_3", modLoc("block/preservation_stone_3"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_1"));
		cubeBottomTop("preservation_stone_4", modLoc("block/preservation_stone_4"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_2"));
		cubeBottomTop("preservation_stone_5", modLoc("block/preservation_stone_5"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_2"));
		cubeBottomTop("preservation_stone_6", modLoc("block/preservation_stone_6"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_0"));
		cubeBottomTop("preservation_stone_7", modLoc("block/preservation_stone_7"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_3"));
		cubeBottomTop("preservation_stone_8", modLoc("block/preservation_stone_8"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_1"));
		cubeBottomTop("preservation_stone_9", modLoc("block/preservation_stone_9"), modLoc("block/preservation_stone_bottom"), modLoc("block/preservation_stone_top_2"));
		cubeBottomTop("pure_azurite_block", modLoc("block/pure_azurite_block_side"), modLoc("block/pure_azurite_block_bottom"), modLoc("block/pure_azurite_block_top"));
		cubeBottomTop("resplendent_block", modLoc("block/resplendent_block_side"), modLoc("block/resplendent_block_bottom"), modLoc("block/resplendent_block_top"));
		cubeBottomTop("sawblade_grass", modLoc("block/sawblade_grass_side"), modLoc("block/blackslag_top"), modLoc("block/sawblade_grass_top")).texture("particle", modLoc("block/sawblade_grass_top"));
		cubeBottomTop("sawblade_grass_snow", modLoc("block/sawblade_grass_snow_side"), modLoc("block/blackslag_top"), modLoc("block/sawblade_grass_snow_top")).texture("particle", modLoc("block/sawblade_grass_snow_top"));
		cubeBottomTop("shimmel", modLoc("block/shimmel_side"), modLoc("block/blackslag_top"), modLoc("block/shimmel_top")).texture("particle", modLoc("block/blackslag_top"));
		cubeBottomTop("shimmel_snow", modLoc("block/shimmel_snow_side"), modLoc("block/blackslag_top"), modLoc("block/shimmel_snow_top")).texture("particle", modLoc("block/blackslag_top"));
		cubeBottomTop("titration_barrel", modLoc("block/titration_barrel_side"), modLoc("block/titration_barrel_bottom"), modLoc("block/titration_barrel_top_empty"));
		cubeBottomTop("titration_barrel_filled", modLoc("block/titration_barrel_side"), modLoc("block/titration_barrel_bottom"), modLoc("block/titration_barrel_top_filled"));
		cubeBottomTop("titration_barrel_sealed", modLoc("block/titration_barrel_side"), modLoc("block/titration_barrel_bottom"), modLoc("block/titration_barrel_top_sealed"));
		cubeBottomTop("titration_barrel_tapped", modLoc("block/titration_barrel_side"), modLoc("block/titration_barrel_bottom"), modLoc("block/titration_barrel_top_tapped"));
		cubeBottomTop("weeping_gala_amphora", modLoc("block/weeping_gala_amphora_side"), modLoc("block/weeping_gala_amphora_bottom"), modLoc("block/weeping_gala_amphora_top"));
		cubeBottomTop("weeping_gala_amphora_open", modLoc("block/weeping_gala_amphora_side"), modLoc("block/weeping_gala_amphora_bottom"), modLoc("block/weeping_gala_amphora_top_open"));
		cubeBottomTop("weeping_gala_barrel", modLoc("block/weeping_gala_barrel_side"), modLoc("block/weeping_gala_barrel_bottom"), modLoc("block/weeping_gala_barrel_top"));
		cubeBottomTop("weeping_gala_barrel_open", modLoc("block/weeping_gala_barrel_side"), modLoc("block/weeping_gala_barrel_bottom"), modLoc("block/weeping_gala_barrel_top_open"));
	}

	private void registerWithExistingParentModels() {
		withExistingParent("ancient_chiseled_polished_blackslag", "spectrum:templates/symbolic_balcite_1", "base", "spectrum:block/chiseled_polished_blackslag", "overlay", "spectrum:block/ancient_chiseled_polished_blackslag_overlay");
		withExistingParent("ancient_chiseled_polished_blackslag_2", "spectrum:templates/symbolic_balcite_2", "base", "spectrum:block/chiseled_polished_blackslag", "overlay", "spectrum:block/ancient_chiseled_polished_blackslag_overlay");
		withExistingParent("ancient_chiseled_polished_blackslag_3", "spectrum:templates/symbolic_balcite_3", "base", "spectrum:block/chiseled_polished_blackslag", "overlay", "spectrum:block/ancient_chiseled_polished_blackslag_overlay");
		withExistingParent("ancient_chiseled_polished_blackslag_4", "spectrum:templates/symbolic_balcite_4", "base", "spectrum:block/chiseled_polished_blackslag", "overlay", "spectrum:block/ancient_chiseled_polished_blackslag_overlay");
		withExistingParent("andesite_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "minecraft:block/polished_andesite", "particle", "minecraft:block/polished_andesite");
		withExistingParent("andesite_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "minecraft:block/polished_andesite", "particle", "minecraft:block/polished_andesite");
		withExistingParent("ash_pile_height10", "minecraft:block/snow_height10", "particle", "spectrum:block/ash", "texture", "spectrum:block/ash");
		withExistingParent("ash_pile_height12", "minecraft:block/snow_height12", "particle", "spectrum:block/ash", "texture", "spectrum:block/ash");
		withExistingParent("ash_pile_height14", "minecraft:block/snow_height14", "particle", "spectrum:block/ash", "texture", "spectrum:block/ash");
		withExistingParent("ash_pile_height2", "minecraft:block/snow_height2", "particle", "spectrum:block/ash", "texture", "spectrum:block/ash");
		withExistingParent("ash_pile_height4", "minecraft:block/snow_height4", "particle", "spectrum:block/ash", "texture", "spectrum:block/ash");
		withExistingParent("ash_pile_height6", "minecraft:block/snow_height6", "particle", "spectrum:block/ash", "texture", "spectrum:block/ash");
		withExistingParent("ash_pile_height8", "minecraft:block/snow_height8", "particle", "spectrum:block/ash", "texture", "spectrum:block/ash");
		withExistingParent("ash2_pile_height10", "minecraft:block/snow_height10", "particle", "spectrum:block/ash2", "texture", "spectrum:block/ash2");
		withExistingParent("ash2_pile_height12", "minecraft:block/snow_height12", "particle", "spectrum:block/ash2", "texture", "spectrum:block/ash2");
		withExistingParent("ash2_pile_height14", "minecraft:block/snow_height14", "particle", "spectrum:block/ash2", "texture", "spectrum:block/ash2");
		withExistingParent("ash2_pile_height2", "minecraft:block/snow_height2", "particle", "spectrum:block/ash2", "texture", "spectrum:block/ash2");
		withExistingParent("ash2_pile_height4", "minecraft:block/snow_height4", "particle", "spectrum:block/ash2", "texture", "spectrum:block/ash2");
		withExistingParent("ash2_pile_height6", "minecraft:block/snow_height6", "particle", "spectrum:block/ash2", "texture", "spectrum:block/ash2");
		withExistingParent("ash2_pile_height8", "minecraft:block/snow_height8", "particle", "spectrum:block/ash2", "texture", "spectrum:block/ash2");
		withExistingParent("ash3_pile_height10", "minecraft:block/snow_height10", "particle", "spectrum:block/ash3", "texture", "spectrum:block/ash3");
		withExistingParent("ash3_pile_height12", "minecraft:block/snow_height12", "particle", "spectrum:block/ash3", "texture", "spectrum:block/ash3");
		withExistingParent("ash3_pile_height14", "minecraft:block/snow_height14", "particle", "spectrum:block/ash3", "texture", "spectrum:block/ash3");
		withExistingParent("ash3_pile_height2", "minecraft:block/snow_height2", "particle", "spectrum:block/ash3", "texture", "spectrum:block/ash3");
		withExistingParent("ash3_pile_height4", "minecraft:block/snow_height4", "particle", "spectrum:block/ash3", "texture", "spectrum:block/ash3");
		withExistingParent("ash3_pile_height6", "minecraft:block/snow_height6", "particle", "spectrum:block/ash3", "texture", "spectrum:block/ash3");
		withExistingParent("ash3_pile_height8", "minecraft:block/snow_height8", "particle", "spectrum:block/ash3", "texture", "spectrum:block/ash3");
		withExistingParent("ash4_pile_height10", "minecraft:block/snow_height10", "particle", "spectrum:block/ash4", "texture", "spectrum:block/ash4");
		withExistingParent("ash4_pile_height12", "minecraft:block/snow_height12", "particle", "spectrum:block/ash4", "texture", "spectrum:block/ash4");
		withExistingParent("ash4_pile_height14", "minecraft:block/snow_height14", "particle", "spectrum:block/ash4", "texture", "spectrum:block/ash4");
		withExistingParent("ash4_pile_height2", "minecraft:block/snow_height2", "particle", "spectrum:block/ash4", "texture", "spectrum:block/ash4");
		withExistingParent("ash4_pile_height4", "minecraft:block/snow_height4", "particle", "spectrum:block/ash4", "texture", "spectrum:block/ash4");
		withExistingParent("ash4_pile_height6", "minecraft:block/snow_height6", "particle", "spectrum:block/ash4", "texture", "spectrum:block/ash4");
		withExistingParent("ash4_pile_height8", "minecraft:block/snow_height8", "particle", "spectrum:block/ash4", "texture", "spectrum:block/ash4");
		withExistingParent("attached_glistering_melon_stem", "minecraft:block/stem_fruit", "stem", "spectrum:block/glistering_melon_stem", "upperstem", "spectrum:block/attached_glistering_melon_stem");
		withExistingParent("azurite_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/azurite_cluster");
		withExistingParent("azurite_ore_mirrored", "minecraft:block/cube_mirrored_all", "all", "spectrum:block/azurite_ore");
		withExistingParent("balcite_pylon_pedestal", "spectrum:templates/base_pylon_pedestal", "top", "spectrum:block/balcite_pylon_stand_top", "side", "spectrum:block/balcite_pylon_stand_side", "anchor", "spectrum:block/balcite_pylon_stand_anchor", "bottom", "spectrum:block/balcite_pylon_stand_bottom");
		withExistingParent("basalt_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/basalt_flat_light", "particle", "spectrum:block/basalt_flat_light");
		withExistingParent("basalt_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/basalt_flat_light", "particle", "spectrum:block/basalt_flat_light");
		withExistingParent("bismuth_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/bismuth_cluster");
		withExistingParent("blackslag_azurite_ore_mirrored", "minecraft:block/cube_mirrored_all", "all", "spectrum:block/blackslag_azurite_ore");
		withExistingParent("blackslag_mirrored", "minecraft:block/cube_column_mirrored", "end", "spectrum:block/blackslag_top", "side", "spectrum:block/blackslag");
		withExistingParent("blackslag_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/blackslag_flat_light", "particle", "spectrum:block/blackslag_flat_light");
		withExistingParent("blackslag_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/blackslag_flat_light", "particle", "spectrum:block/blackslag_flat_light");
		withExistingParent("block_breaker", "spectrum:templates/complex_orientable", "back", "spectrum:block/block_breaker_back", "bottom", "spectrum:block/polished_bone_ash_pillar_top", "front", "spectrum:block/block_breaker_front", "particle", "spectrum:block/block_breaker_side", "side", "spectrum:block/block_breaker_side", "top", "spectrum:block/block_breaker_top");
		withExistingParent("block_detector", "spectrum:templates/complex_orientable", "back", "spectrum:block/block_detector_back", "bottom", "spectrum:block/notched_polished_basalt", "front", "spectrum:block/block_detector_front", "particle", "spectrum:block/block_detector_side", "side", "spectrum:block/block_detector_side", "top", "spectrum:block/block_detector_top");
		withExistingParent("block_detector_active", "spectrum:templates/complex_orientable", "back", "spectrum:block/block_detector_back_active", "bottom", "spectrum:block/notched_polished_basalt", "front", "spectrum:block/block_detector_front", "particle", "spectrum:block/block_detector_side", "side", "spectrum:block/block_detector_side", "top", "spectrum:block/block_detector_top");
		withExistingParent("block_placer", "spectrum:templates/complex_orientable", "back", "spectrum:block/block_placer_back", "bottom", "spectrum:block/notched_polished_calcite", "front", "spectrum:block/block_placer_front", "particle", "spectrum:block/block_placer_side", "side", "spectrum:block/block_placer_side", "top", "spectrum:block/block_placer_top");
		withExistingParent("bloodstone_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/bloodstone_cluster");
		withExistingParent("bright_twill", "spectrum:block/twill", "0", "spectrum:block/bright_twill");
		withExistingParent("calcite_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/calcite_flat_light", "particle", "spectrum:block/calcite_flat_light");
		withExistingParent("calcite_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/calcite_flat_light", "particle", "spectrum:block/calcite_flat_light");
		withExistingParent("certus_quartz_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/certus_quartz_cluster");
		withExistingParent("chiseled_polished_basalt", "spectrum:templates/symbolic_balcite_1", "base", "spectrum:block/polished_basalt", "overlay", "spectrum:block/chiseled_polished_basalt_overlay");
		withExistingParent("chiseled_polished_basalt_2", "spectrum:templates/symbolic_balcite_2", "base", "spectrum:block/polished_basalt", "overlay", "spectrum:block/chiseled_polished_basalt_overlay");
		withExistingParent("chiseled_polished_basalt_3", "spectrum:templates/symbolic_balcite_3", "base", "spectrum:block/polished_basalt", "overlay", "spectrum:block/chiseled_polished_basalt_overlay");
		withExistingParent("chiseled_polished_basalt_4", "spectrum:templates/symbolic_balcite_4", "base", "spectrum:block/polished_basalt", "overlay", "spectrum:block/chiseled_polished_basalt_overlay");
		withExistingParent("chiseled_polished_calcite", "spectrum:templates/symbolic_balcite_1", "base", "spectrum:block/polished_calcite", "overlay", "spectrum:block/chiseled_polished_calcite_overlay");
		withExistingParent("chiseled_polished_calcite_2", "spectrum:templates/symbolic_balcite_2", "base", "spectrum:block/polished_calcite", "overlay", "spectrum:block/chiseled_polished_calcite_overlay");
		withExistingParent("chiseled_polished_calcite_3", "spectrum:templates/symbolic_balcite_3", "base", "spectrum:block/polished_calcite", "overlay", "spectrum:block/chiseled_polished_calcite_overlay");
		withExistingParent("chiseled_polished_calcite_4", "spectrum:templates/symbolic_balcite_4", "base", "spectrum:block/polished_calcite", "overlay", "spectrum:block/chiseled_polished_calcite_overlay");
		withExistingParent("coal_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/coal_cluster");
		withExistingParent("colorful_shooting_star", "spectrum:templates/shooting_star", "core", "spectrum:block/colorful_shooting_star", "side", "spectrum:block/colorful_shooting_star_side");
		withExistingParent("conservatory_portal", "spectrum:templates/bedrock_portal", "portal", "spectrum:block/deeper_down_portal");
		withExistingParent("conservatory_portal_up", "spectrum:templates/bedrock_portal_up", "portal", "spectrum:block/deeper_down_portal");
		withExistingParent("copper_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/copper_cluster");
		withExistingParent("creature_detector", "spectrum:templates/slab_detector", "side", "spectrum:block/creature_detector_side", "top", "spectrum:block/creature_detector_top");
		withExistingParent("creature_detector_inverted", "spectrum:templates/slab_detector", "side", "spectrum:block/creature_detector_side", "top", "spectrum:block/creature_detector_inverted_top");
		withExistingParent("deeper_down_portal", "spectrum:templates/bedrock_portal", "portal", "spectrum:block/deeper_down_portal");
		withExistingParent("deeper_down_portal_up", "spectrum:templates/bedrock_portal_up", "portal", "spectrum:block/deeper_down_portal");
		withExistingParent("deepslate_azurite_ore_mirrored", "minecraft:block/cube_mirrored_all", "all", "spectrum:block/deepslate_azurite_ore");
		withExistingParent("deepslate_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/deepslate_flat_light", "particle", "spectrum:block/deepslate_flat_light");
		withExistingParent("deepslate_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/deepslate_flat_light", "particle", "spectrum:block/deepslate_flat_light");
		withExistingParent("diamond_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/diamond_cluster");
		withExistingParent("diorite_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "minecraft:block/polished_diorite", "particle", "minecraft:block/polished_diorite");
		withExistingParent("diorite_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "minecraft:block/polished_diorite", "particle", "minecraft:block/polished_diorite");
		withExistingParent("dragonrot_cauldron", "minecraft:block/template_cauldron_full", "bottom", "minecraft:block/cauldron_bottom", "content", "spectrum:block/dragonrot_still", "inside", "minecraft:block/cauldron_inner", "particle", "minecraft:block/cauldron_side", "side", "minecraft:block/cauldron_side", "top", "minecraft:block/cauldron_top");
		withExistingParent("echo_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/echo_cluster");
		withExistingParent("emerald_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/emerald_cluster");
		withExistingParent("fiery_shooting_star", "spectrum:templates/shooting_star", "core", "spectrum:block/fiery_shooting_star", "side", "spectrum:block/fiery_shooting_star_side");
		withExistingParent("fluix_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/fluix_cluster");
		withExistingParent("fusion_shrine_basalt", "spectrum:templates/base_fusion_shrine", "particle", "spectrum:block/fusion_shrine_basalt_breaking", "shrine", "spectrum:block/fusion_shrine_basalt");
		withExistingParent("fusion_shrine_calcite", "spectrum:templates/base_fusion_shrine", "particle", "spectrum:block/fusion_shrine_calcite_breaking", "shrine", "spectrum:block/fusion_shrine_calcite");
		withExistingParent("gemstone_shooting_star", "spectrum:templates/shooting_star", "core", "spectrum:block/gemstone_shooting_star", "side", "spectrum:block/gemstone_shooting_star_side");
		withExistingParent("glistering_melon_stem_stage0", "minecraft:block/stem_growth0", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_melon_stem_stage1", "minecraft:block/stem_growth1", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_melon_stem_stage2", "minecraft:block/stem_growth2", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_melon_stem_stage3", "minecraft:block/stem_growth3", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_melon_stem_stage4", "minecraft:block/stem_growth4", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_melon_stem_stage5", "minecraft:block/stem_growth5", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_melon_stem_stage6", "minecraft:block/stem_growth6", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_melon_stem_stage7", "minecraft:block/stem_growth7", "stem", "spectrum:block/glistering_melon_stem");
		withExistingParent("glistering_shooting_star", "spectrum:templates/shooting_star", "core", "spectrum:block/glistering_shooting_star", "side", "spectrum:block/glistering_shooting_star_side");
		withExistingParent("globette_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/globette_cluster");
		withExistingParent("globette_end_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/globette_end_cluster");
		withExistingParent("globette_nether_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/globette_nether_cluster");
		withExistingParent("glowstone_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/glowstone_cluster");
		withExistingParent("gold_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/gold_cluster");
		withExistingParent("granite_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "minecraft:block/polished_granite", "particle", "minecraft:block/polished_granite");
		withExistingParent("granite_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "minecraft:block/polished_granite", "particle", "minecraft:block/polished_granite");
		withExistingParent("iron_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/iron_cluster");
		withExistingParent("item_bowl_basalt", "spectrum:templates/item_bowl", "base", "spectrum:block/polished_basalt", "side", "spectrum:block/polished_basalt_pillar_side", "texture", "spectrum:block/item_bowl_basalt");
		withExistingParent("item_bowl_calcite", "spectrum:templates/item_bowl", "base", "spectrum:block/polished_calcite", "side", "spectrum:block/polished_calcite_pillar_side", "texture", "spectrum:block/item_bowl_calcite");
		withExistingParent("item_detector", "spectrum:templates/slab_detector", "side", "spectrum:block/item_detector_side", "top", "spectrum:block/item_detector_top");
		withExistingParent("item_detector_inverted", "spectrum:templates/slab_detector", "side", "spectrum:block/item_detector_side", "top", "spectrum:block/item_detector_inverted_top");
		withExistingParent("item_roundel", "spectrum:templates/base_roundel", "all", "spectrum:block/item_roundel");
		withExistingParent("jade_twill", "spectrum:block/twill", "0", "spectrum:block/jade_twill");
		withExistingParent("jade_vine_bulb", "spectrum:templates/jade_vine_bulb", "flower", "spectrum:block/jade_vine_plant_bulb", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vine_bulb_dead", "spectrum:templates/jade_vine_bulb", "flower", "spectrum:block/jade_vine_plant_ripe_bulb", "particle", "spectrum:block/jade_vine_plant_ripe_breaking");
		withExistingParent("jade_vine_roots", "spectrum:templates/jade_vine_roots", "flower", "spectrum:block/jade_vine_plant", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vine_roots_dead", "spectrum:templates/jade_vine_roots", "flower", "spectrum:block/jade_vine_plant_ripe", "particle", "spectrum:block/jade_vine_plant_ripe_breaking");
		withExistingParent("jade_vines_base_bloom", "spectrum:templates/jade_vines_base", "flower", "spectrum:block/jade_vine_plant_blooming", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_base_dead", "spectrum:templates/jade_vines_base", "flower", "spectrum:block/jade_vine_plant_ripe", "particle", "spectrum:block/jade_vine_plant_ripe_breaking");
		withExistingParent("jade_vines_base_leaves", "spectrum:templates/jade_vines_base", "flower", "spectrum:block/jade_vine_plant", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_base_petals", "spectrum:templates/jade_vines_base", "flower", "spectrum:block/jade_vine_plant_petals", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_middle_bloom", "spectrum:templates/jade_vines_middle", "flower", "spectrum:block/jade_vine_plant_blooming", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_middle_dead", "spectrum:templates/jade_vines_middle", "flower", "spectrum:block/jade_vine_plant_ripe", "particle", "spectrum:block/jade_vine_plant_ripe_breaking");
		withExistingParent("jade_vines_middle_leaves", "spectrum:templates/jade_vines_middle", "flower", "spectrum:block/jade_vine_plant", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_middle_petals", "spectrum:templates/jade_vines_middle", "flower", "spectrum:block/jade_vine_plant_petals", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_tip_bloom", "spectrum:templates/jade_vines_tip", "flower", "spectrum:block/jade_vine_plant_blooming", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_tip_dead", "spectrum:templates/jade_vines_tip", "flower", "spectrum:block/jade_vine_plant_ripe", "particle", "spectrum:block/jade_vine_plant_ripe_breaking");
		withExistingParent("jade_vines_tip_leaves", "spectrum:templates/jade_vines_tip", "flower", "spectrum:block/jade_vine_plant", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("jade_vines_tip_petals", "spectrum:templates/jade_vines_tip", "flower", "spectrum:block/jade_vine_plant_petals", "particle", "spectrum:block/jade_vine_plant_breaking");
		withExistingParent("lapis_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/lapis_cluster");
		withExistingParent("large_azurite_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_azurite_bud");
		withExistingParent("large_bismuth_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_bismuth_bud");
		withExistingParent("large_bloodstone_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_bloodstone_bud");
		withExistingParent("large_certus_quartz_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_certus_quartz_bud");
		withExistingParent("large_coal_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_coal_bud");
		withExistingParent("large_copper_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_copper_bud");
		withExistingParent("large_diamond_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_diamond_bud");
		withExistingParent("large_echo_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_echo_bud");
		withExistingParent("large_emerald_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_emerald_bud");
		withExistingParent("large_fluix_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_fluix_bud");
		withExistingParent("large_globette_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_globette_bud");
		withExistingParent("large_globette_end_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_globette_end_bud");
		withExistingParent("large_globette_nether_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_globette_nether_bud");
		withExistingParent("large_glowstone_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_glowstone_bud");
		withExistingParent("large_gold_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_gold_bud");
		withExistingParent("large_iron_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_iron_bud");
		withExistingParent("large_lapis_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_lapis_bud");
		withExistingParent("large_malachite_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_malachite_bud");
		withExistingParent("large_netherite_scrap_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_netherite_scrap_bud");
		withExistingParent("large_prismarine_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_prismarine_bud");
		withExistingParent("large_quartz_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_quartz_bud");
		withExistingParent("large_redstone_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_redstone_bud");
		withExistingParent("large_zinc_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/large_zinc_bud");
		withExistingParent("light_level_detector", "spectrum:templates/slab_detector", "side", "spectrum:block/light_level_detector_side", "top", "spectrum:block/light_level_detector_top");
		withExistingParent("light_level_detector_inverted", "spectrum:templates/slab_detector", "side", "spectrum:block/light_level_detector_side", "top", "spectrum:block/light_level_detector_inverted_top");
		withExistingParent("liquid_crystal_cauldron", "minecraft:block/template_cauldron_full", "bottom", "minecraft:block/cauldron_bottom", "content", "spectrum:block/liquid_crystal_still", "inside", "minecraft:block/cauldron_inner", "particle", "minecraft:block/cauldron_side", "side", "minecraft:block/cauldron_side", "top", "minecraft:block/cauldron_top");
		withExistingParent("malachite_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/malachite_cluster");
		withExistingParent("midnight_solution_cauldron", "minecraft:block/template_cauldron_full", "bottom", "minecraft:block/cauldron_bottom", "content", "spectrum:block/midnight_solution_still", "inside", "minecraft:block/cauldron_inner", "particle", "minecraft:block/cauldron_side", "side", "minecraft:block/cauldron_side", "top", "minecraft:block/cauldron_top");
		withExistingParent("netherite_scrap_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/netherite_scrap_cluster");
		withExistingParent("onyx_engraved_basalt_1", "spectrum:templates/symbolic_balcite_1", "base", "spectrum:block/onyx_engraved_basalt", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("onyx_engraved_basalt_2", "spectrum:templates/symbolic_balcite_2", "base", "spectrum:block/onyx_engraved_basalt", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("onyx_engraved_basalt_3", "spectrum:templates/symbolic_balcite_3", "base", "spectrum:block/onyx_engraved_basalt", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("onyx_engraved_basalt_4", "spectrum:templates/symbolic_balcite_4", "base", "spectrum:block/onyx_engraved_basalt", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("onyx_engraved_calcite_1", "spectrum:templates/symbolic_balcite_1", "base", "spectrum:block/onyx_engraved_calcite", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("onyx_engraved_calcite_2", "spectrum:templates/symbolic_balcite_2", "base", "spectrum:block/onyx_engraved_calcite", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("onyx_engraved_calcite_3", "spectrum:templates/symbolic_balcite_3", "base", "spectrum:block/onyx_engraved_calcite", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("onyx_engraved_calcite_4", "spectrum:templates/symbolic_balcite_4", "base", "spectrum:block/onyx_engraved_calcite", "overlay", "spectrum:block/onyx_engraved_overlay");
		withExistingParent("overgrown_blackslag", "spectrum:templates/overgrown", "bottom", "spectrum:block/blackslag_top", "fronds", "spectrum:block/overgrown_blackslag_fronds", "side", "spectrum:block/overgrown_blackslag_side", "top", "spectrum:block/overgrown_blackslag_top");
		withExistingParent("overgrown_blackslag_snow", "spectrum:templates/overgrown", "bottom", "spectrum:block/blackslag_top", "fronds", "spectrum:block/overgrown_blackslag_snow_fronds", "side", "spectrum:block/overgrown_blackslag_snow_side", "top", "spectrum:block/overgrown_blackslag_snow_top");
		withExistingParent("particle_spawner", "spectrum:templates/particle_spawner", "top", "spectrum:block/particle_spawner_top");
		withExistingParent("particle_spawner_off", "spectrum:templates/particle_spawner", "top", "spectrum:block/particle_spawner_top_off");
		withExistingParent("pedestal_all_basic", "spectrum:templates/pedestal", "particle", "spectrum:block/pedestal_all_basic_breaking", "pedestal", "spectrum:block/pedestal_all_basic");
		withExistingParent("pedestal_basic_amethyst", "spectrum:templates/pedestal", "particle", "spectrum:block/pedestal_basic_amethyst_breaking", "pedestal", "spectrum:block/pedestal_basic_amethyst");
		withExistingParent("pedestal_basic_citrine", "spectrum:templates/pedestal", "particle", "spectrum:block/pedestal_basic_citrine_breaking", "pedestal", "spectrum:block/pedestal_basic_citrine");
		withExistingParent("pedestal_basic_topaz", "spectrum:templates/pedestal", "particle", "spectrum:block/pedestal_basic_topaz_breaking", "pedestal", "spectrum:block/pedestal_basic_topaz");
		withExistingParent("pedestal_moonstone", "spectrum:templates/pedestal", "particle", "spectrum:block/pedestal_moonstone_breaking", "pedestal", "spectrum:block/pedestal_moonstone");
		withExistingParent("pedestal_onyx", "spectrum:templates/pedestal", "particle", "spectrum:block/pedestal_onyx_breaking", "pedestal", "spectrum:block/pedestal_onyx");
		withExistingParent("player_detector", "spectrum:templates/slab_detector", "side", "spectrum:block/player_detector_side", "top", "spectrum:block/player_detector_top");
		withExistingParent("player_detector_inverted", "spectrum:templates/slab_detector", "side", "spectrum:block/player_detector_side", "top", "spectrum:block/player_detector_inverted_top");
		withExistingParent("present_blue", "spectrum:templates/present", "particle", "minecraft:block/blue_wool", "texture", "spectrum:block/present_blue");
		withExistingParent("present_cake", "spectrum:templates/present", "particle", "minecraft:block/light_gray_wool", "texture", "spectrum:block/present_cake");
		withExistingParent("present_cyan", "spectrum:templates/present", "particle", "minecraft:block/cyan_wool", "texture", "spectrum:block/present_cyan");
		withExistingParent("present_green", "spectrum:templates/present", "particle", "minecraft:block/green_wool", "texture", "spectrum:block/present_green");
		withExistingParent("present_pride", "spectrum:templates/present", "particle", "minecraft:block/orange_wool", "texture", "spectrum:block/present_pride");
		withExistingParent("present_purple", "spectrum:templates/present", "particle", "minecraft:block/purple_wool", "texture", "spectrum:block/present_purple");
		withExistingParent("present_red", "spectrum:templates/present", "particle", "minecraft:block/red_wool", "texture", "spectrum:block/present_red");
		withExistingParent("present_starry", "spectrum:templates/present", "particle", "minecraft:block/purple_wool", "texture", "spectrum:block/present_starry");
		withExistingParent("present_striped", "spectrum:templates/present", "particle", "minecraft:block/green_wool", "texture", "spectrum:block/present_striped");
		withExistingParent("present_winter", "spectrum:templates/present", "particle", "minecraft:block/light_gray_wool", "texture", "spectrum:block/present_winter");
		withExistingParent("preservation_block_detector", "spectrum:templates/complex_orientable", "back", "spectrum:block/preservation_block_detector_back", "bottom", "spectrum:block/preservation_stone_top_generic", "front", "spectrum:block/preservation_block_detector_front", "particle", "spectrum:block/preservation_block_detector_side", "side", "spectrum:block/preservation_block_detector_side", "top", "spectrum:block/preservation_block_detector_top");
		withExistingParent("preservation_item_bowl", "spectrum:templates/item_bowl", "base", "spectrum:block/preservation_stone_top_0", "side", "spectrum:block/preservation_bricks", "texture", "spectrum:block/preservation_item_bowl");
		withExistingParent("preservation_roundel", "spectrum:templates/base_roundel", "all", "spectrum:block/preservation_roundel");
		withExistingParent("primordial_campfire_off", "minecraft:block/campfire_off", "log", "spectrum:block/primordial_campfire_log");
		withExistingParent("primordial_fire_floor0", "minecraft:block/template_fire_floor", "fire", "spectrum:block/primordial_fire_0");
		withExistingParent("primordial_fire_floor1", "minecraft:block/template_fire_floor", "fire", "spectrum:block/primordial_fire_1");
		withExistingParent("primordial_fire_side_alt0", "minecraft:block/template_fire_side_alt", "fire", "spectrum:block/primordial_fire_0");
		withExistingParent("primordial_fire_side_alt1", "minecraft:block/template_fire_side_alt", "fire", "spectrum:block/primordial_fire_1");
		withExistingParent("primordial_fire_side0", "minecraft:block/template_fire_side", "fire", "spectrum:block/primordial_fire_0");
		withExistingParent("primordial_fire_side1", "minecraft:block/template_fire_side", "fire", "spectrum:block/primordial_fire_1");
		withExistingParent("primordial_fire_up_alt0", "minecraft:block/template_fire_up_alt", "fire", "spectrum:block/primordial_fire_0");
		withExistingParent("primordial_fire_up_alt1", "minecraft:block/template_fire_up_alt", "fire", "spectrum:block/primordial_fire_1");
		withExistingParent("primordial_fire_up0", "minecraft:block/template_fire_up", "fire", "spectrum:block/primordial_fire_0");
		withExistingParent("primordial_fire_up1", "minecraft:block/template_fire_up", "fire", "spectrum:block/primordial_fire_1");
		withExistingParent("prismarine_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/prismarine_cluster");
		withExistingParent("pristine_shooting_star", "spectrum:templates/shooting_star", "core", "spectrum:block/pristine_shooting_star", "side", "spectrum:block/pristine_shooting_star_side");
		withExistingParent("quartz_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/quartz_cluster");
		withExistingParent("redstone_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/redstone_cluster");
		withExistingParent("redstone_timer", "spectrum:templates/redstone_timer_base", "light", "minecraft:block/redstone_torch");
		withExistingParent("redstone_timer_off", "spectrum:templates/redstone_timer_base", "light", "minecraft:block/redstone_torch_off");
		withExistingParent("redstone_transceiver_receiver", "spectrum:templates/redstone_transceiver_receiver_base", "light", "minecraft:block/redstone_torch");
		withExistingParent("redstone_transceiver_receiver_off", "spectrum:templates/redstone_transceiver_receiver_base", "light", "minecraft:block/redstone_torch_off");
		withExistingParent("redstone_transceiver_sender", "spectrum:templates/redstone_transceiver_sender_base", "light", "minecraft:block/redstone_torch");
		withExistingParent("redstone_transceiver_sender_off", "spectrum:templates/redstone_transceiver_sender_base", "light", "minecraft:block/redstone_torch_off");
		withExistingParent("resplendent_cushion", "spectrum:templates/cushion", "bottom", "spectrum:block/resplendent_cushion_bottom", "side", "spectrum:block/resplendent_cushion_side", "top", "spectrum:block/resplendent_cushion_top");
		withExistingParent("small_azurite_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_azurite_bud");
		withExistingParent("small_bismuth_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_bismuth_bud");
		withExistingParent("small_black_dragonjag", "spectrum:templates/double_cross", "cross", "spectrum:block/small_black_dragonjag");
		withExistingParent("small_bloodstone_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_bloodstone_bud");
		withExistingParent("small_certus_quartz_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_certus_quartz_bud");
		withExistingParent("small_coal_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_coal_bud");
		withExistingParent("small_copper_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_copper_bud");
		withExistingParent("small_diamond_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_diamond_bud");
		withExistingParent("small_echo_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_echo_bud");
		withExistingParent("small_emerald_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_emerald_bud");
		withExistingParent("small_fluix_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_fluix_bud");
		withExistingParent("small_globette_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_globette_bud");
		withExistingParent("small_globette_end_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_globette_end_bud");
		withExistingParent("small_globette_nether_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_globette_nether_bud");
		withExistingParent("small_glowstone_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_glowstone_bud");
		withExistingParent("small_gold_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_gold_bud");
		withExistingParent("small_iron_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_iron_bud");
		withExistingParent("small_lapis_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_lapis_bud");
		withExistingParent("small_malachite_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_malachite_bud");
		withExistingParent("small_netherite_scrap_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_netherite_scrap_bud");
		withExistingParent("small_pink_dragonjag", "spectrum:templates/double_cross", "cross", "spectrum:block/small_pink_dragonjag");
		withExistingParent("small_prismarine_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_prismarine_bud");
		withExistingParent("small_purple_dragonjag", "spectrum:templates/double_cross", "cross", "spectrum:block/small_purple_dragonjag");
		withExistingParent("small_quartz_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_quartz_bud");
		withExistingParent("small_red_dragonjag", "spectrum:templates/double_cross", "cross", "spectrum:block/small_red_dragonjag");
		withExistingParent("small_redstone_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_redstone_bud");
		withExistingParent("small_yellow_dragonjag", "spectrum:templates/double_cross", "cross", "spectrum:block/small_yellow_dragonjag");
		withExistingParent("small_zinc_bud", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/small_zinc_bud");
		withExistingParent("splinterspawn_infested_pyrite", "minecraft:block/cube_all", "all", "spectrum:block/pyrite_top", "north", "spectrum:block/splinterspawn_infested_pyrite_north", "east", "spectrum:block/splinterspawn_infested_pyrite_east", "south", "spectrum:block/splinterspawn_infested_pyrite_south", "west", "spectrum:block/splinterspawn_infested_pyrite_west");
		withExistingParent("splinterspawn_infested_shale_clay", "minecraft:block/cube_all", "all", "spectrum:block/shale_clay_top", "north", "spectrum:block/splinterspawn_infested_shale_clay_north", "east", "spectrum:block/splinterspawn_infested_shale_clay_east", "south", "spectrum:block/splinterspawn_infested_shale_clay_south", "west", "spectrum:block/splinterspawn_infested_shale_clay_west");
		withExistingParent("stone_shimmerstone_light", "spectrum:templates/shimmerstone_light", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/stone_flat_light", "particle", "spectrum:block/stone_flat_light");
		withExistingParent("stone_shimmerstone_light_mirrored", "spectrum:templates/shimmerstone_light_mirrored", "inner", "spectrum:block/shimmerstone_light", "outer", "spectrum:block/stone_flat_light", "particle", "spectrum:block/stone_flat_light");
		withExistingParent("tall_black_dragonjag_bottom", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_black_dragonjag_bottom");
		withExistingParent("tall_black_dragonjag_bottom_dead", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_black_dragonjag_bottom_dead");
		withExistingParent("tall_pink_dragonjag_bottom", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_pink_dragonjag_bottom");
		withExistingParent("tall_pink_dragonjag_bottom_dead", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_pink_dragonjag_bottom_dead");
		withExistingParent("tall_purple_dragonjag_bottom", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_purple_dragonjag_bottom");
		withExistingParent("tall_purple_dragonjag_bottom_dead", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_purple_dragonjag_bottom_dead");
		withExistingParent("tall_red_dragonjag_bottom", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_red_dragonjag_bottom");
		withExistingParent("tall_red_dragonjag_bottom_dead", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_red_dragonjag_bottom_dead");
		withExistingParent("tall_yellow_dragonjag_bottom", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_yellow_dragonjag_bottom");
		withExistingParent("tall_yellow_dragonjag_bottom_dead", "spectrum:templates/double_cross", "cross", "spectrum:block/tall_yellow_dragonjag_bottom_dead");
		withExistingParent("tilled_shale_clay", "minecraft:block/template_farmland", "dirt", "spectrum:block/shale_clay_side", "top", "spectrum:block/tilled_shale_clay");
		withExistingParent("tilled_slush", "minecraft:block/template_farmland", "dirt", "spectrum:block/slush", "top", "spectrum:block/tilled_slush");
		withExistingParent("upgrade_speed", "spectrum:templates/upgrade", "inner", "spectrum:block/upgrade_speed_inner", "outer", "spectrum:block/upgrade_speed_outer", "base", "spectrum:block/upgrade_base", "particle", "spectrum:block/upgrade_speed_inner");
		withExistingParent("vintage_color_picker", "spectrum:block/color_picker", "0", "spectrum:block/vintage_color_picker");
		withExistingParent("weather_detector", "spectrum:templates/slab_detector", "side", "spectrum:block/weather_detector_side", "top", "spectrum:block/weather_detector_top");
		withExistingParent("weather_detector_inverted", "spectrum:templates/slab_detector", "side", "spectrum:block/weather_detector_side", "top", "spectrum:block/weather_detector_inverted_top");
		withExistingParent("weeping_gala_door_bottom_left", "spectrum:improved_vanilla/door_bottom_left", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_door_bottom_left_open", "spectrum:improved_vanilla/door_bottom_left_open", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_door_bottom_right", "spectrum:improved_vanilla/door_bottom_right", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_door_bottom_right_open", "spectrum:improved_vanilla/door_bottom_right_open", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_door_top_left", "spectrum:improved_vanilla/door_top_left", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_door_top_left_open", "spectrum:improved_vanilla/door_top_left_open", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_door_top_right", "spectrum:improved_vanilla/door_top_right", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_door_top_right_open", "spectrum:improved_vanilla/door_top_right_open", "bottom", "spectrum:block/weeping_gala_door_bottom", "top", "spectrum:block/weeping_gala_door_top", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_lantern_diagonal_small", "spectrum:templates/base_trans_lantern_diagonal_small", "case", "spectrum:block/weeping_gala_lantern_case_on", "glass", "spectrum:block/weeping_gala_lantern_glass_on");
		withExistingParent("weeping_gala_lantern_diagonal_tall", "spectrum:templates/base_trans_lantern_diagonal_tall", "case", "spectrum:block/weeping_gala_lantern_case_on", "glass", "spectrum:block/weeping_gala_lantern_glass_on");
		withExistingParent("weeping_gala_lantern_small", "spectrum:templates/base_trans_lantern_small", "case", "spectrum:block/weeping_gala_lantern_case_on", "glass", "spectrum:block/weeping_gala_lantern_glass_on");
		withExistingParent("weeping_gala_lantern_tall", "spectrum:templates/base_trans_lantern_tall", "case", "spectrum:block/weeping_gala_lantern_case_on", "glass", "spectrum:block/weeping_gala_lantern_glass_on");
		withExistingParent("weeping_gala_light", "spectrum:templates/base_trans_light_core", "base", "spectrum:block/weeping_gala_light_base", "case", "spectrum:block/weeping_gala_light", "ends", "spectrum:block/weeping_gala_light_ends", "filament", "spectrum:block/weeping_gala_light_filament", "glass", "spectrum:block/weeping_gala_light_glass", "shell", "spectrum:block/weeping_gala_light_shell");
		withExistingParent("weeping_gala_trapdoor_bottom", "spectrum:improved_vanilla/template_orientable_trapdoor_bottom", "texture", "spectrum:block/weeping_gala_trapdoor", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_trapdoor_open", "spectrum:improved_vanilla/template_orientable_trapdoor_open", "texture", "spectrum:block/weeping_gala_trapdoor", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("weeping_gala_trapdoor_top", "spectrum:improved_vanilla/template_orientable_trapdoor_top", "texture", "spectrum:block/weeping_gala_trapdoor", "side", "spectrum:block/weeping_gala_door_side");
		withExistingParent("zinc_cluster", "spectrum:templates/crystallarieum_farmable", "cross", "spectrum:block/zinc_cluster");
	}

	private void registerOrientableModels() {
		orientable("ender_dropper", modLoc("block/ender_dropper_side"), modLoc("block/ender_dropper_front"), modLoc("block/ender_dropper_top"));
	}

	private void registerOrientableVerticalModels() {
		orientableVertical("ender_dropper_vertical", modLoc("block/ender_dropper_top"), modLoc("block/ender_dropper_front_vertical"));
	}

	private void registerPaneNoSideModels() {
		paneNoSide("hummingstone_glass_pane_noside", ResourceLocation.parse("spectrum:block/hummingstone_glass"));
	}

	private void registerPaneNoSideAltModels() {
		paneNoSideAlt("hummingstone_glass_pane_noside_alt", ResourceLocation.parse("spectrum:block/hummingstone_glass"));
	}

	private void registerPanePostModels() {
		panePost("hummingstone_glass_pane_post", ResourceLocation.parse("spectrum:block/hummingstone_glass"), ResourceLocation.parse("spectrum:block/hummingstone_glass_pane_top"));
	}

	private void registerPaneSideModels() {
		paneSide("hummingstone_glass_pane_side", ResourceLocation.parse("spectrum:block/hummingstone_glass"), ResourceLocation.parse("spectrum:block/hummingstone_glass_pane_top"));
	}

	private void registerPaneSideAltModels() {
		paneSideAlt("hummingstone_glass_pane_side_alt", ResourceLocation.parse("spectrum:block/hummingstone_glass"), ResourceLocation.parse("spectrum:block/hummingstone_glass_pane_top"));
	}

	private void registerSlabModels() {
		generateSlabModels("basal_marble_brick", ResourceLocation.parse("spectrum:block/basal_marble_bricks"));
		generateSlabModels("basal_marble", ResourceLocation.parse("spectrum:block/basal_marble"));
		generateSlabModels("basal_marble_tile", ResourceLocation.parse("spectrum:block/basal_marble_tiles"));
		generateSlabModels("basalt_brick", ResourceLocation.parse("spectrum:block/basalt_bricks"));
		generateSlabModels("basalt_tile", ResourceLocation.parse("spectrum:block/basalt_tiles"));
		generateSlabModels("blackslag_brick", ResourceLocation.parse("spectrum:block/blackslag_bricks"));
		generateSlabModels("blackslag", ResourceLocation.parse("spectrum:block/blackslag"), ResourceLocation.parse("spectrum:block/blackslag_top"), ResourceLocation.parse("spectrum:block/blackslag_top"));
		generateSlabModels("blackslag_tile", ResourceLocation.parse("spectrum:block/blackslag_tiles"));
		generateSlabModels("bone_ash_brick", ResourceLocation.parse("spectrum:block/bone_ash_bricks"));
		generateSlabModels("bone_ash_tile", ResourceLocation.parse("spectrum:block/bone_ash_tiles"));
		generateSlabModels("calcite_brick", ResourceLocation.parse("spectrum:block/calcite_bricks"));
		generateSlabModels("calcite", mcLoc("block/calcite"));
		generateSlabModels("calcite_tile", ResourceLocation.parse("spectrum:block/calcite_tiles"));
		generateSlabModels("cobbled_blackslag", ResourceLocation.parse("spectrum:block/cobbled_blackslag"));
		generateSlabModels("exposed_polished_shale_clay", ResourceLocation.parse("spectrum:block/exposed_polished_shale_clay"));
		generateSlabModels("exposed_shale_clay_brick", ResourceLocation.parse("spectrum:block/exposed_shale_clay_bricks"));
		generateSlabModels("exposed_shale_clay_tile", ResourceLocation.parse("spectrum:block/exposed_shale_clay_tiles"));
		generateSlabModels("polished_basal_marble", modLoc("block/polished_basal_marble_side"), modLoc("block/polished_basal_marble_bottom"), modLoc("block/polished_basal_marble_top"));
		generateSlabModels("polished_basalt", modLoc("block/polished_basalt"));
		generateSlabModels("polished_blackslag", modLoc("block/polished_blackslag"));
		generateSlabModels("polished_bone_ash", modLoc("block/polished_bone_ash"));
		generateSlabModels("polished_calcite", modLoc("block/polished_calcite"));
		generateSlabModels("polished_shale_clay", modLoc("block/polished_shale_clay"));
		generateSlabModels("preservation", modLoc("block/preservation_stone"));
		generateSlabModels("pyrite", modLoc("block/pyrite_side"), modLoc("block/pyrite_top"), modLoc("block/pyrite_top"));
		generateSlabModels("pyrite_tile", modLoc("block/pyrite_plating"));
		generateSlabModels("shale_clay_brick", modLoc("block/shale_clay_bricks"));
		generateSlabModels("shale_clay_tile", modLoc("block/shale_clay_tiles"));
		generateSlabModels("smooth_basalt", mcLoc("block/smooth_basalt"));
		generateSlabModels("weathered_polished_shale_clay", modLoc("block/weathered_polished_shale_clay"));
		generateSlabModels("weathered_shale_clay_brick", modLoc("block/weathered_shale_clay_bricks"));
		generateSlabModels("weathered_shale_clay_tile", modLoc("block/weathered_shale_clay_tiles"));
		generateSlabModels("weeping_gala", modLoc("block/weeping_gala_planks"));
	}

	private void registerStairModels() {
		generateStairModels("basal_marble_brick", ResourceLocation.parse("spectrum:block/basal_marble_bricks"));
		generateStairModels("basal_marble", ResourceLocation.parse("spectrum:block/basal_marble"));
		generateStairModels("basal_marble_tile", ResourceLocation.parse("spectrum:block/basal_marble_tiles"));
		generateStairModels("basalt_brick", ResourceLocation.parse("spectrum:block/basalt_bricks"));
		generateStairModels("basalt_tile", ResourceLocation.parse("spectrum:block/basalt_tiles"));
		generateStairModels("blackslag_brick", ResourceLocation.parse("spectrum:block/blackslag_bricks"));
		generateStairModels("blackslag", ResourceLocation.parse("spectrum:block/blackslag"), ResourceLocation.parse("spectrum:block/blackslag_top"), ResourceLocation.parse("spectrum:block/blackslag_top"));
		generateStairModels("blackslag_tile", ResourceLocation.parse("spectrum:block/blackslag_tiles"));
		generateStairModels("bone_ash_brick", ResourceLocation.parse("spectrum:block/bone_ash_bricks"));
		generateStairModels("bone_ash_tile", ResourceLocation.parse("spectrum:block/bone_ash_tiles"));
		generateStairModels("calcite_brick", ResourceLocation.parse("spectrum:block/calcite_bricks"));
		generateStairModels("calcite", mcLoc("block/calcite"));
		generateStairModels("calcite_tile", ResourceLocation.parse("spectrum:block/calcite_tiles"));
		generateStairModels("cobbled_blackslag", ResourceLocation.parse("spectrum:block/cobbled_blackslag"));
		generateStairModels("exposed_polished_shale_clay", ResourceLocation.parse("spectrum:block/exposed_polished_shale_clay"));
		generateStairModels("exposed_shale_clay_brick", ResourceLocation.parse("spectrum:block/exposed_shale_clay_bricks"));
		generateStairModels("exposed_shale_clay_tile", ResourceLocation.parse("spectrum:block/exposed_shale_clay_tiles"));
		generateStairModels("polished_basal_marble", modLoc("block/polished_basal_marble_side"), modLoc("block/polished_basal_marble_bottom"), modLoc("block/polished_basal_marble_top"));
		generateStairModels("polished_basalt", modLoc("block/polished_basalt"));
		generateStairModels("polished_blackslag", modLoc("block/polished_blackslag"));
		generateStairModels("polished_bone_ash", modLoc("block/polished_bone_ash"));
		generateStairModels("polished_calcite", modLoc("block/polished_calcite"));
		generateStairModels("polished_shale_clay", modLoc("block/polished_shale_clay"));
		generateStairModels("preservation", modLoc("block/preservation_stone"));
		generateStairModels("pyrite", modLoc("block/pyrite_side"), modLoc("block/pyrite_top"), modLoc("block/pyrite_top"));
		generateStairModels("pyrite_tile", modLoc("block/pyrite_plating"));
		generateStairModels("shale_clay_brick", modLoc("block/shale_clay_bricks"));
		generateStairModels("shale_clay_tile", modLoc("block/shale_clay_tiles"));
		generateStairModels("smooth_basalt", mcLoc("block/smooth_basalt"));
		generateStairModels("weathered_polished_shale_clay", modLoc("block/weathered_polished_shale_clay"));
		generateStairModels("weathered_shale_clay_brick", modLoc("block/weathered_shale_clay_bricks"));
		generateStairModels("weathered_shale_clay_tile", modLoc("block/weathered_shale_clay_tiles"));
		generateStairModels("weeping_gala", modLoc("block/weeping_gala_planks"));
	}

	private void registerWallModels() {
		generateWallModels("basal_marble_brick", ResourceLocation.parse("spectrum:block/basal_marble_bricks"));
		generateWallModels("basal_marble_tile", ResourceLocation.parse("spectrum:block/basal_marble_tiles"));
		generateWallModels("basal_marble", ResourceLocation.parse("spectrum:block/basal_marble"));
		generateWallModels("basalt_brick", ResourceLocation.parse("spectrum:block/basalt_bricks"));
		generateWallModels("basalt_tile", ResourceLocation.parse("spectrum:block/basalt_tiles"));
		generateWallModels("blackslag_brick", ResourceLocation.parse("spectrum:block/blackslag_bricks"));
		generateWallModels("blackslag_tile", ResourceLocation.parse("spectrum:block/blackslag_tiles"));
		generateWallModels("blackslag", ResourceLocation.parse("spectrum:block/blackslag"));
		generateWallModels("bone_ash_brick", ResourceLocation.parse("spectrum:block/bone_ash_bricks"));
		generateWallModels("bone_ash_tile", ResourceLocation.parse("spectrum:block/bone_ash_tiles"));
		generateWallModels("calcite_brick", ResourceLocation.parse("spectrum:block/calcite_bricks"));
		generateWallModels("calcite_tile", ResourceLocation.parse("spectrum:block/calcite_tiles"));
		generateWallModels("calcite", mcLoc("block/calcite"));
		generateWallModels("cobbled_blackslag", ResourceLocation.parse("spectrum:block/cobbled_blackslag"));
		generateWallModels("polished_basal_marble", modLoc("block/polished_basal_marble_side"));
		generateWallModels("polished_basalt", modLoc("block/polished_basalt"));
		generateWallModels("polished_blackslag", modLoc("block/polished_blackslag"));
		generateWallModels("polished_bone_ash", modLoc("block/polished_bone_ash"));
		generateWallModels("polished_calcite", modLoc("block/polished_calcite"));
		generateWallModels("preservation", modLoc("block/preservation_stone"));
		generateWallModels("pyrite_tile", modLoc("block/pyrite_plating"));
		generateWallModels("pyrite", modLoc("block/pyrite_side"));
		generateWallModels("smooth_basalt", mcLoc("block/smooth_basalt"));
	}

	private void registerButtonModels() {
		generateButtonModels("polished_basalt", modLoc("block/polished_basalt"));
		generateButtonModels("polished_blackslag", modLoc("block/polished_blackslag"));
		generateButtonModels("polished_calcite", modLoc("block/polished_calcite"));
		generateButtonModels("weeping_gala", modLoc("block/weeping_gala_planks"));
	}

	private void registerFenceModels() {
		generateFenceModels("weeping_gala", modLoc("block/weeping_gala_planks"));
	}

	private void registerPressurePlateModels() {
		generatePressurePlateModels("polished_basalt", modLoc("block/polished_basalt"));
		generatePressurePlateModels("polished_blackslag", modLoc("block/polished_blackslag"));
		generatePressurePlateModels("polished_calcite", modLoc("block/polished_calcite"));
		generatePressurePlateModels("weeping_gala", modLoc("block/weeping_gala_planks"));
	}

	private void registerPaneModels() {
		generatePaneModels("chiseled_amethyst_glass", modLoc("block/chiseled_amethyst_glass"), modLoc("block/chiseled_amethyst_glass_pane_top"));
		generatePaneModels("chiseled_citrine_glass", modLoc("block/chiseled_citrine_glass"), modLoc("block/chiseled_citrine_glass_pane_top"));
		generatePaneModels("chiseled_moonstone_glass", modLoc("block/chiseled_moonstone_glass"), modLoc("block/chiseled_moonstone_glass_pane_top"));
		generatePaneModels("chiseled_onyx_glass", modLoc("block/chiseled_onyx_glass"), modLoc("block/chiseled_onyx_glass_pane_top"));
		generatePaneModels("chiseled_topaz_glass", modLoc("block/chiseled_topaz_glass"), modLoc("block/chiseled_topaz_glass_pane_top"));
		generatePaneModels("radiant_glass", modLoc("block/radiant_glass"), modLoc("block/radiant_glass_pane_top"));
	}

	private void registerCarpetModels() {
		carpet("jade_vine_petal_carpet", ResourceLocation.parse("spectrum:block/jade_vine_petal_block"));
		carpet("jadeite_petal_carpet", ResourceLocation.parse("spectrum:block/jadeite_petal_block"));
		carpet("resplendent_carpet", ResourceLocation.parse("spectrum:block/resplendent_carpet"));
	}

	private void registerLeavesModels() {
		leaves("nephrite_blossom_leaves", modLoc("block/nephrite_blossom_leaves"));
		leaves("nephrite_blossom_leaves_flowering", modLoc("block/nephrite_blossom_leaves_flowering"));
		leaves("nephrite_blossom_leaves_fruiting", modLoc("block/nephrite_blossom_leaves_fruiting"));
		leaves("spirit_sallow_leaves", modLoc("block/spirit_sallow_leaves"));
		leaves("weeping_gala_leaves", modLoc("block/weeping_gala_leaves"));
	}

	private void registerFlowerPotCrossModels() {
		flowerPotCross("potted_amaranth_bushel", ResourceLocation.parse("spectrum:block/amaranth_bushel"));
		flowerPotCross("potted_apricotti", ResourceLocation.parse("spectrum:block/apricotti_potted"));
		flowerPotCross("potted_black_sapling", ResourceLocation.parse("spectrum:block/black_sapling"));
		flowerPotCross("potted_blood_orchid", ResourceLocation.parse("spectrum:block/blood_orchid5"));
		flowerPotCross("potted_blue_sapling", ResourceLocation.parse("spectrum:block/blue_sapling"));
		flowerPotCross("potted_brown_sapling", ResourceLocation.parse("spectrum:block/brown_sapling"));
		flowerPotCross("potted_chestnut_noxshroom", ResourceLocation.parse("spectrum:block/chestnut_noxshroom_type_1"));
		flowerPotCross("potted_cyan_sapling", ResourceLocation.parse("spectrum:block/cyan_sapling"));
		flowerPotCross("potted_ebony_noxshroom", ResourceLocation.parse("spectrum:block/ebony_noxshroom_type_1"));
		flowerPotCross("potted_gray_sapling", ResourceLocation.parse("spectrum:block/gray_sapling"));
		flowerPotCross("potted_green_sapling", ResourceLocation.parse("spectrum:block/green_sapling"));
		flowerPotCross("potted_humming_bell", ResourceLocation.parse("spectrum:block/humming_bell_potted"));
		flowerPotCross("potted_ivory_noxshroom", ResourceLocation.parse("spectrum:block/ivory_noxshroom_type_1"));
		flowerPotCross("potted_light_blue_sapling", ResourceLocation.parse("spectrum:block/light_blue_sapling"));
		flowerPotCross("potted_light_gray_sapling", ResourceLocation.parse("spectrum:block/light_gray_sapling"));
		flowerPotCross("potted_lime_sapling", ResourceLocation.parse("spectrum:block/lime_sapling"));
		flowerPotCross("potted_magenta_sapling", ResourceLocation.parse("spectrum:block/magenta_sapling"));
		flowerPotCross("potted_orange_sapling", ResourceLocation.parse("spectrum:block/orange_sapling"));
		flowerPotCross("potted_pink_sapling", ResourceLocation.parse("spectrum:block/pink_sapling"));
		flowerPotCross("potted_purple_sapling", ResourceLocation.parse("spectrum:block/purple_sapling"));
		flowerPotCross("potted_red_sapling", ResourceLocation.parse("spectrum:block/red_sapling"));
		flowerPotCross("potted_resonant_lily", ResourceLocation.parse("spectrum:block/resonant_lily"));
		flowerPotCross("potted_slate_noxshroom", ResourceLocation.parse("spectrum:block/slate_noxshroom_type_1"));
		flowerPotCross("potted_sweet_pea", ResourceLocation.parse("spectrum:block/sweet_pea_potted"));
		flowerPotCross("potted_varia_sprout", ResourceLocation.parse("spectrum:block/varia_sprout"));
		flowerPotCross("potted_varia_sprout_2", ResourceLocation.parse("spectrum:block/varia_sprout_2"));
		flowerPotCross("potted_varia_sprout_3", ResourceLocation.parse("spectrum:block/varia_sprout_3"));
		flowerPotCross("potted_varia_sprout_4", ResourceLocation.parse("spectrum:block/varia_sprout_4"));
		flowerPotCross("potted_varia_sprout_5", ResourceLocation.parse("spectrum:block/varia_sprout_5"));
		flowerPotCross("potted_varia_sprout_6", ResourceLocation.parse("spectrum:block/varia_sprout_6"));
		flowerPotCross("potted_weeping_gala_sprig", ResourceLocation.parse("spectrum:block/weeping_gala_sprig"));
		flowerPotCross("potted_white_sapling", ResourceLocation.parse("spectrum:block/white_sapling"));
		flowerPotCross("potted_yellow_sapling", ResourceLocation.parse("spectrum:block/yellow_sapling"));
	}

	private void registerSingleTextureModels() {
		singleTexture("vegetal_block", modLoc("templates/translucent_outer1"), "texture", modLoc("block/vegetal_block"));
	}

	private void registerColorModels() {
		Iterable<InkColor> colors = InkColors.ordered();
		if (!colors.iterator().hasNext()) {
			colors = List.of(
				InkColors.CYAN, InkColors.LIGHT_BLUE, InkColors.BLUE, InkColors.PURPLE, InkColors.MAGENTA, InkColors.PINK, InkColors.RED, InkColors.ORANGE,
				InkColors.YELLOW, InkColors.LIME, InkColors.GREEN, InkColors.BROWN, InkColors.BLACK, InkColors.GRAY, InkColors.LIGHT_GRAY, InkColors.WHITE
			);
		}

		for (InkColor color : colors) {
			String name = color.getID().getPath();
			ResourceLocation planks = modLoc("block/" + name + "_planks");
			ResourceLocation log = modLoc("block/" + name + "_log");
			ResourceLocation logTop = modLoc("block/" + name + "_log_top");

			cubeAll(name + "_block", modLoc("block/" + name + "_block"));
			generateButtonModels(name, planks);
			cubeColumn(name + "_chiseled_preservation_stone", modLoc("block/" + name + "_chiseled_preservation_stone"), modLoc("block/" + name + "_chiseled_preservation_stone_top"));
			generateFenceModels(name, planks);
			withExistingParent(name + "_glowblock", "spectrum:templates/glowblock", "all", "spectrum:block/" + name + "_glowblock");
			withExistingParent(name + "_grass_block", "spectrum:templates/overgrown_grass", "bottom", "minecraft:block/dirt", "side", "minecraft:block/dirt", "fronds", "spectrum:block/" + name + "_grass_block_fronds", "top", "spectrum:block/" + name + "_grass_block_top", "overlay", "spectrum:block/" + name + "_grass_block_side_overlay");
			withExistingParent(name + "_grass_block_flowers", "spectrum:templates/overgrown_grass", "bottom", "minecraft:block/dirt", "side", "minecraft:block/dirt", "fronds", "spectrum:block/" + name + "_grass_block_fronds", "top", "spectrum:block/" + name + "_grass_block_flowers_top", "overlay", "spectrum:block/" + name + "_grass_block_side_overlay");
			cubeAll(name + "_lamp", modLoc("block/" + name + "_lamp"));
			withExistingParent(name + "_lamp_on", "spectrum:templates/colored_lamp_on", "inner", "spectrum:block/" + name + "_lamp_on", "outer", "spectrum:block/" + name + "_lamp_outer");
			leaves(name + "_leaves", modLoc("block/" + name + "_leaves"));
			cubeColumn(name + "_log", log, logTop);
			cubeColumnHorizontal(name + "_log_horizontal", log, logTop);
			cubeAll(name + "_planks", planks);
			ResourceLocation strippedLog = modLoc("block/stripped_" + name + "_log");
			cubeColumn("stripped_" + name + "_log", strippedLog, modLoc("block/stripped_" + name + "_log_top"));
			cubeColumnHorizontal("stripped_" + name + "_log_horizontal", strippedLog, modLoc("block/stripped_" + name + "_log_top"));
			cubeColumn("stripped_" + name + "_wood", strippedLog, strippedLog);
			generatePressurePlateModels(name, planks);
			cross(name + "_sapling", modLoc("block/" + name + "_sapling"));
			cross(name + "_short_grass", modLoc("block/" + name + "_short_grass")).texture("particle", modLoc("block/" + name + "_short_grass"));
			generateSlabModels(name, planks, planks, planks);
			withExistingParent(name + "_spore_blossom", "minecraft:block/spore_blossom", "flower", "spectrum:block/" + name + "_spore_blossom", "particle", "spectrum:block/" + name + "_spore_blossom");
			generateStairModels(name, planks, planks, planks);
			for (int index = 1; index <= 4; index++) {
				withExistingParent(name + "_symbolic_basalt_" + index, "spectrum:templates/symbolic_balcite_" + index, "base", "spectrum:block/unpainted_symbolic_basalt", "overlay", "spectrum:block/" + name + "_symbolic_basalt");
				withExistingParent(name + "_symbolic_calcite_" + index, "spectrum:templates/symbolic_balcite_" + index, "base", "spectrum:block/unpainted_symbolic_calcite", "overlay", "spectrum:block/" + name + "_symbolic_calcite");
			}
			cross(name + "_tall_grass_bottom", modLoc("block/" + name + "_tall_grass_bottom"));
			cross(name + "_tall_grass_top", modLoc("block/" + name + "_tall_grass_top"));
			withExistingParent(name + "_trapdoor_bottom", "spectrum:improved_vanilla/colored_trapdoor_bottom", "texture", "spectrum:block/" + name + "_trapdoor");
			withExistingParent(name + "_trapdoor_open", "spectrum:improved_vanilla/colored_trapdoor_open", "texture", "spectrum:block/" + name + "_trapdoor");
			withExistingParent(name + "_trapdoor_top", "spectrum:improved_vanilla/colored_trapdoor_top", "texture", "spectrum:block/" + name + "_trapdoor");
			cubeColumn(name + "_wood", log, log);
			withExistingParent("redstone_transceiver_channel_" + name, "spectrum:templates/redstone_transceiver_channel_base", "all", "spectrum:block/" + name + "_block");
		}
	}

	private void registerNoxwoodModels() {
		for (String wood : List.of("chestnut", "slate", "ebony", "ivory")) {
			cubeColumn(wood + "_noxcap_block", modLoc("block/" + wood + "_noxcap_block"), modLoc("block/" + wood + "_noxcap_block_top"));
			cubeColumn(wood + "_noxcap_gills", modLoc("block/" + wood + "_noxcap_gills"), modLoc("block/" + wood + "_noxcap_gills_top"));
			cubeColumn(wood + "_noxcap_hyphae", modLoc("block/" + wood + "_noxcap_stem"), modLoc("block/" + wood + "_noxcap_stem"));
			cubeColumn(wood + "_noxcap_stem", modLoc("block/" + wood + "_noxcap_stem"), modLoc("block/" + wood + "_noxcap_stem_top"));
			cubeColumn("stripped_" + wood + "_noxcap_hyphae", modLoc("block/stripped_" + wood + "_noxcap_stem"), modLoc("block/stripped_" + wood + "_noxcap_stem"));
			cubeColumn("stripped_" + wood + "_noxcap_stem", modLoc("block/stripped_" + wood + "_noxcap_stem"), modLoc("block/stripped_" + wood + "_noxcap_stem_top"));
			for (int type = 1; type <= 3; type++) {
				cross(wood + "_noxshroom_type_" + type, modLoc("block/" + wood + "_noxshroom_type_" + type));
			}

			String noxwood = wood + "_noxwood";
			cubeBottomTop(noxwood + "_amphora", modLoc("block/" + noxwood + "_amphora_side"), modLoc("block/" + noxwood + "_light_top"), modLoc("block/" + noxwood + "_amphora_top"));
			cubeBottomTop(noxwood + "_amphora_open", modLoc("block/" + noxwood + "_amphora_side"), modLoc("block/" + noxwood + "_light_top"), modLoc("block/" + noxwood + "_amphora_top_open"));
			ResourceLocation planks = modLoc("block/" + noxwood + "_planks");
			generateButtonModels(noxwood, planks);

			for (String doorVariant : List.of("bottom_left", "bottom_left_open", "bottom_right", "bottom_right_open", "top_left", "top_left_open", "top_right", "top_right_open")) {
				String[] doorTextures;
				if (wood.equals("chestnut")) {
					String half = doorVariant.startsWith("bottom") ? "bottom" : "top";
					doorTextures = new String[]{half, "spectrum:block/" + noxwood + "_door_" + half, "side", "spectrum:block/" + noxwood + "_door_side"};
				} else {
					doorTextures = new String[]{"bottom", "spectrum:block/" + noxwood + "_door_bottom", "top", "spectrum:block/" + noxwood + "_door_top", "side", "spectrum:block/" + noxwood + "_door_side"};
				}
				withExistingParent(noxwood + "_door_" + doorVariant, "spectrum:improved_vanilla/door_" + doorVariant, doorTextures);
			}

			generateFenceModels(noxwood, planks);
			cubeAll(noxwood + "_lamp_off", modLoc("block/" + noxwood + "_lamp_off"));
			cubeAll(noxwood + "_lamp_on", modLoc("block/" + noxwood + "_lamp_on"));
			for (String lanternVariant : List.of("diagonal_small", "diagonal_tall", "hanging_diagonal_small", "hanging_diagonal_tall", "hanging_small", "hanging_tall", "small", "tall")) {
				withExistingParent(noxwood + "_lantern_" + lanternVariant, "spectrum:templates/noxwood_lamp_" + lanternVariant, "all", "spectrum:block/" + noxwood + "_lantern");
			}
			withExistingParent(noxwood + "_light", "spectrum:templates/multilayer_light", "inside", "spectrum:block/" + wood + "_noxcap_gills", "side", "spectrum:block/" + noxwood + "_light", "top", "spectrum:block/" + noxwood + "_light_top");
			cubeColumn(noxwood + "_pillar", modLoc("block/" + noxwood + "_pillar"), modLoc("block/" + noxwood + "_pillar_top"));
			cubeAll(noxwood + "_planks", planks);
			generatePressurePlateModels(noxwood, planks);
			generateSlabModels(noxwood, planks, planks, planks);
			generateStairModels(noxwood, planks, planks, planks);
			for (String trapdoorVariant : List.of("bottom", "open", "top")) {
				withExistingParent(noxwood + "_trapdoor_" + trapdoorVariant, "spectrum:improved_vanilla/template_orientable_trapdoor_" + trapdoorVariant, "texture", "spectrum:block/" + noxwood + "_trapdoor", "side", "spectrum:block/" + noxwood + "_door_side");
			}
		}
	}

	private void registerGemstoneModels() {
		for (String gemstone : List.of("amethyst", "citrine", "topaz", "onyx", "moonstone")) {
			ResourceLocation block = gemstone.equals("amethyst") ? mcLoc("block/amethyst_block") : modLoc("block/" + gemstone + "_block");
			withExistingParent(gemstone + "_basalt_light", "spectrum:templates/multilayer_light", "inside", block.toString(), "side", "spectrum:block/" + gemstone + "_basalt_light", "top", "spectrum:block/basalt_cap");
			cubeAll(gemstone + "_bricks", modLoc("block/" + gemstone + "_bricks"));
			withExistingParent(gemstone + "_calcite_light", "spectrum:templates/multilayer_light", "inside", block.toString(), "side", "spectrum:block/" + gemstone + "_calcite_light", "top", "spectrum:block/calcite_cap");
			withExistingParent(gemstone + "_chime", "spectrum:templates/chime", "base", "spectrum:block/balcite_chime_base", "gemstone", "spectrum:block/" + gemstone + "_chime");
			withExistingParent(gemstone + "_chime_muted", "spectrum:templates/chime", "base", "spectrum:block/balcite_chime_base", "gemstone", "spectrum:block/" + gemstone + "_chime_muted");
			cubeAll(gemstone + "_chiseled_basalt", modLoc("block/" + gemstone + "_chiseled_basalt"));
			cubeAll(gemstone + "_chiseled_calcite", modLoc("block/" + gemstone + "_chiseled_calcite"));
			ResourceLocation glass = modLoc("block/" + gemstone + "_glass");
			cubeAll(gemstone + "_glass", glass);
			generatePaneModels(gemstone + "_glass", glass, modLoc("block/" + gemstone + "_glass_pane_top"));
			cubeAll(gemstone + "_ore", modLoc("block/" + gemstone + "_ore"));
			cubeBottomTop(gemstone + "_pillar", modLoc("block/" + gemstone + "_pillar"), modLoc("block/" + gemstone + "_pillar_bottom"), modLoc("block/" + gemstone + "_pillar_top"));
			cubeAll(gemstone + "_powder_block", modLoc("block/" + gemstone + "_powder_block"));
			for (String pylonPart : List.of("body", "foot", "head", "waist")) {
				withExistingParent(gemstone + "_pylon_" + pylonPart, "spectrum:templates/base_pylon_body", "end", "spectrum:block/" + gemstone + "_pylon_end", "side", "spectrum:block/" + gemstone + "_pylon_" + pylonPart);
			}
			cubeAll("polished_" + gemstone, modLoc("block/polished_" + gemstone));
		}

		for (String gemstone : List.of("citrine", "topaz", "onyx", "moonstone")) {
			cubeAll("budding_" + gemstone, modLoc("block/budding_" + gemstone));
			cubeAll(gemstone + "_block", modLoc("block/" + gemstone + "_block"));
			cross(gemstone + "_cluster", modLoc("block/" + gemstone + "_cluster"));
			cross("small_" + gemstone + "_bud", modLoc("block/small_" + gemstone + "_bud"));
			cross("large_" + gemstone + "_bud", modLoc("block/large_" + gemstone + "_bud"));
			cross("medium_" + gemstone + "_bud", modLoc("block/medium_" + gemstone + "_bud"));
		}
	}

	private void registerColoredDoorModels() {
		for (String color : new String[]{"white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"}) {
			var bottom = modLoc("block/" + color + "_door_bottom");
			var top = modLoc("block/" + color + "_door_top");
			doorBottomLeft(color + "_door_bottom_left", bottom, top);
			doorBottomLeftOpen(color + "_door_bottom_left_open", bottom, top);
			doorBottomRight(color + "_door_bottom_right", bottom, top);
			doorBottomRightOpen(color + "_door_bottom_right_open", bottom, top);
			doorTopLeft(color + "_door_top_left", bottom, top);
			doorTopLeftOpen(color + "_door_top_left_open", bottom, top);
			doorTopRight(color + "_door_top_right", bottom, top);
			doorTopRightOpen(color + "_door_top_right_open", bottom, top);
		}
	}




































}
