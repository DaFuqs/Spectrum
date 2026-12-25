package de.dafuqs.spectrum.data;
import de.dafuqs.spectrum.api.ink.color.InkColor;
import de.dafuqs.spectrum.api.ink.color.InkColors;
import de.dafuqs.spectrum.blocks.amphora.AmphoraBlock;
import de.dafuqs.spectrum.blocks.boom.ThreatConfluxBlock;
import de.dafuqs.spectrum.blocks.bottomless_bundle.BottomlessBundleBlock;
import de.dafuqs.spectrum.blocks.conditional.colored_tree.*;
import de.dafuqs.spectrum.blocks.decay.DecayBlock;
import de.dafuqs.spectrum.blocks.decoration.CardinalFacingBlock;
import de.dafuqs.spectrum.blocks.decoration.PylonBlock;
import de.dafuqs.spectrum.blocks.deeper_down.HummingstoneBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.WeepingGalaFrondsTipBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.NightdewBlock;
import de.dafuqs.spectrum.blocks.end_portal.CrackedEndPortalFrameBlock;
import de.dafuqs.spectrum.blocks.ink.sink.TintingStationBlock;
import de.dafuqs.spectrum.blocks.jade_vines.JadeiteLotusStemBlock;
import de.dafuqs.spectrum.blocks.jade_vines.NephriteBlossomStemBlock;
import de.dafuqs.spectrum.blocks.jade_vines.StemComponent;
import de.dafuqs.spectrum.blocks.present.PresentBlock;
import de.dafuqs.spectrum.blocks.primordial_fire.PrimordialFireBlock;
import de.dafuqs.spectrum.blocks.redstone.EnderGlassBlock;
import de.dafuqs.spectrum.blocks.redstone.RedstoneCalculatorBlock;
import de.dafuqs.spectrum.blocks.redstone.RedstoneInteractionBlock;
import de.dafuqs.spectrum.blocks.redstone.RedstoneTimerBlock;
import de.dafuqs.spectrum.blocks.redstone.RedstoneTransceiverBlock;
import de.dafuqs.spectrum.blocks.titration_barrel.TitrationBarrelBlock;
import de.dafuqs.spectrum.blocks.TallCropBlock;
import de.dafuqs.spectrum.blocks.conditional.amaranth.AmaranthCropBlock;
import de.dafuqs.spectrum.blocks.conditional.MermaidsBrushBlock;
import de.dafuqs.spectrum.blocks.conditional.blood_orchid.BloodOrchidBlock;
import de.dafuqs.spectrum.blocks.conditional.ColoredGrassBlock;
import de.dafuqs.spectrum.blocks.conditional.ColoredShortGrassBlock;
import de.dafuqs.spectrum.blocks.conditional.ColoredTallGrassBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.AbyssalVineBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.DoomBloomBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.SawbladeHollyBushBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.SnappingIvyBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.TallDragonjagBlock;
import de.dafuqs.spectrum.blocks.deeper_down.flora.TriStateVineBlock;
import de.dafuqs.spectrum.blocks.deeper_down.PyriteRipperBlock;
import de.dafuqs.spectrum.blocks.decoration.DiagonalBlock;
import de.dafuqs.spectrum.blocks.decoration.FlexLanternBlock;
import de.dafuqs.spectrum.blocks.decoration.GemstoneChimeBlock;
import de.dafuqs.spectrum.blocks.decoration.GlowBlock;
import de.dafuqs.spectrum.blocks.idols.IdolBlock;
import de.dafuqs.spectrum.blocks.jade_vines.JadeVine;
import de.dafuqs.spectrum.blocks.jade_vines.JadeVinePlantBlock;
import de.dafuqs.spectrum.blocks.jade_vines.NephriteBlossomLeavesBlock;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullType;
import de.dafuqs.spectrum.blocks.portal.BedrockPortalBlock;
import de.dafuqs.spectrum.blocks.decoration.PigmentBlock;
import de.dafuqs.spectrum.blocks.spirit_sallow.SpiritVine;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.FrontAndTop;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.IntFunction;

public class SpectrumBlockStateProvider extends BlockStateProvider {

	private final SpectrumBlockModelProvider blockModelProvider;
	private final SpectrumItemModelProvider itemModelProvider;

	public SpectrumBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, "spectrum", existingFileHelper);
		blockModelProvider = new SpectrumBlockModelProvider(models());
		itemModelProvider = new SpectrumItemModelProvider(output, existingFileHelper);
	}

	@Override
	public CompletableFuture<?> run(CachedOutput cachedOutput) {
		return super.run(cachedOutput)
				.thenCompose(ignored -> itemModelProvider.run(cachedOutput));
	}

	@Override
	protected void registerStatesAndModels() {
		blockModelProvider.registerModels();
		registerColoredWoodStates();
		registerNoxwoodWoodStates();
		registerDoorAndTrapdoorStates();
		registerCubeAllStates();
		registerStoneStairAndSlabStates();
		registerAdditionalRedstoneStates();
		registerGemstonePaneStates();
		registerBlackslagOreStates();
		registerBlackslagAzuriteOreState();
		registerAxisStates();
		registerDirectionalStates();
		registerSimpleColorStates();
		registerColoredGrassStates();
		registerColoredTallGrassStates();
		registerColoredLampStates();
		registerColoredChiseledPreservationStoneStates();
		registerColoredSymbolicStates();
		registerSingleModelSimpleBlockStates();
		registerAliasedSimpleBlockStates();
		registerRandomizedSimpleBlockStates();
		registerMossBallState(SpectrumBlocks.MOSS_BALL.get());
		registerPreservationStoneState(SpectrumBlocks.PRESERVATION_STONE.get());
		registerBasicTopazPedestalState();
		registerRemainingGrowthStates();
		registerRemainingSimpleVariantStates();
		registerRemainingOrientationStates();
		registerRemainingMultipartStates();
		registerEngravedFacingStates();
		registerRemainingPropertyStates();
		registerRedstoneSandState();
		registerAshPileState();
		registerGlisteringMelonStemStates();
		registerAmaranthState();
		registerAbyssalVineState();
		registerSpiritSallowVineStates();
		registerTallDragonjagStates();
		registerIdolStates();
		registerShimmerstoneLightStates();
		registerLitBlockStates();
		registerInvertedDetectorStates();
		registerGemstoneChimeStates();
		registerAmphoraStates();
		registerLanternStates();
		horizontalBlock(SpectrumBlocks.PRESERVATION_BLOCK_DETECTOR.get(), blockModel("preservation_block_detector"));
		registerSemiPermeableGlassStates();
		registerSkullStatesAndModels();
		registerWallStates();
		registerSignStates();
		
		// VERY CURSED RENDER TYPE DATAGEN.
		// In 1.21.1 MC does not add their render types through datagen yet,
		// hence we add the render types after calling the vanilla block model generation methods
		registerRenderTypes();
	}

	private void registerRenderTypes() {
		Map<ResourceLocation, String> blockRenderTypes = SpectrumRenderTypeMappings.all();
		for (Map.Entry<ResourceLocation, BlockModelBuilder> entry : models().generatedModels.entrySet()) {
			ResourceLocation modelId = entry.getKey();
			if (!modelId.getNamespace().equals("spectrum") || !modelId.getPath().startsWith("block/")) {
				continue;
			}

			String modelName = modelId.getPath().substring("block/".length());
			String renderType = renderTypeForModel(modelName, blockRenderTypes);
			if (renderType != null) {
				entry.getValue().renderType(mcLoc(renderType));
			}
		}
	}

	private String renderTypeForModel(String modelName, Map<ResourceLocation, String> blockRenderTypes) {
		String renderType = null;
		int longestBlockName = -1;
		for (Map.Entry<ResourceLocation, String> entry : blockRenderTypes.entrySet()) {
			String blockName = entry.getKey().getPath();
			boolean matches = modelName.equals(blockName) || modelName.startsWith(blockName + "_") || (modelName.startsWith(blockName) && modelName.length() > blockName.length() && Character.isDigit(modelName.charAt(blockName.length())));
			if (!matches) {
				continue;
			}

			if (blockName.length() > longestBlockName) {
				longestBlockName = blockName.length();
				renderType = entry.getValue();
			} else if (blockName.length() == longestBlockName && !entry.getValue().equals(renderType)) {
				throw new IllegalStateException("Conflicting render types for model block/" + modelName + ": " + renderType + " and " + entry.getValue());
			}
		}
		return renderType;
	}

	private void registerColoredWoodStates() {
		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath();
			ResourceLocation planks = modLoc("block/" + name + "_planks");
			ColoredPlankBlock planksBlock = ColoredPlankBlock.byColor(color);

			simpleBlock(planksBlock);
			stairsBlock(ColoredStairBlock.byColor(color), name, planks);
			slabBlock(ColoredSlabBlock.byColor(color), planks, planks);
			buttonBlock(ColoredWoodenButtonBlock.byColor(color), planks);
			fenceBlock(ColoredFenceBlock.byColor(color), planks);
			fenceGateBlock(ColoredFenceGateBlock.byColor(color), name, planks);
			pressurePlateBlock(ColoredPressurePlateBlock.byColor(color), planks);

			logBlock(ColoredLogBlock.byColor(color));
			logBlock(ColoredStrippedLogBlock.byColor(color));

			RotatedPillarBlock woodBlock = ColoredWoodBlock.byColor(color);
			ModelFile woodModel = models().cubeColumn(name + "_wood", modLoc("block/" + name + "_log"), modLoc("block/" + name + "_log"));
			axisBlock(woodBlock, woodModel, woodModel);

			RotatedPillarBlock strippedWoodBlock = ColoredStrippedWoodBlock.byColor(color);
			ModelFile strippedWoodModel = models().cubeColumn("stripped_" + name + "_wood", modLoc("block/stripped_" + name + "_log"), modLoc("block/stripped_" + name + "_log"));
			axisBlock(strippedWoodBlock, strippedWoodModel, strippedWoodModel);

			ColoredLeavesBlock leavesBlock = ColoredLeavesBlock.byColor(color);
			simpleBlock(leavesBlock, models().leaves(name + "_leaves", blockTexture(leavesBlock)));

			ColoredSaplingBlock saplingBlock = ColoredSaplingBlock.byColor(color);
			simpleBlock(saplingBlock, models().cross(name + "_sapling", blockTexture(saplingBlock)));
			
			PottedColoredSaplingBlock pottedSaplingBlock = PottedColoredSaplingBlock.byColor(color);
			simpleBlock(pottedSaplingBlock, models().flowerPotCross("potted_" + name + "_sapling", blockTexture(pottedSaplingBlock.getPotted())));
		}
	}

	private void registerNoxwoodWoodStates() {
		for (String wood : List.of("chestnut", "slate", "ebony", "ivory")) {
			String name = wood + "_noxwood";
			ResourceLocation planks = modLoc("block/" + name + "_planks");
			simpleBlock(registeredBlock(name + "_planks"));
			stairsBlock(registeredBlock(name + "_stairs", StairBlock.class), name, planks);
			slabBlock(registeredBlock(name + "_slab", SlabBlock.class), planks, planks);
			buttonBlock(registeredBlock(name + "_button", ButtonBlock.class), planks);
			fenceBlock(registeredBlock(name + "_fence", FenceBlock.class), planks);
			fenceGateBlock(registeredBlock(name + "_fence_gate", FenceGateBlock.class), name, planks);
			pressurePlateBlock(registeredBlock(name + "_pressure_plate", PressurePlateBlock.class), planks);
		}
	}

	private void registerDoorAndTrapdoorStates() {
		List<String> names = new ArrayList<>();
		for (InkColor color : orderedInkColors()) {
			names.add(color.getID().getPath());
		}
		for (String wood : List.of("chestnut", "slate", "ebony", "ivory")) {
			names.add(wood + "_noxwood");
		}
		names.add("weeping_gala");
		for (String name : names) {
			registerDoorAndTrapdoorStates(name);
		}
	}

	private void registerDoorAndTrapdoorStates(String name) {
		doorBlock(
			registeredBlock(name + "_door", DoorBlock.class),
			blockModel(name + "_door_bottom_left"),
			blockModel(name + "_door_bottom_left_open"),
			blockModel(name + "_door_bottom_right"),
			blockModel(name + "_door_bottom_right_open"),
			blockModel(name + "_door_top_left"),
			blockModel(name + "_door_top_left_open"),
			blockModel(name + "_door_top_right"),
			blockModel(name + "_door_top_right_open")
		);
		trapdoorBlock(
			registeredBlock(name + "_trapdoor", TrapDoorBlock.class),
			blockModel(name + "_trapdoor_bottom"),
			blockModel(name + "_trapdoor_top"),
			blockModel(name + "_trapdoor_open"),
			true
		);
	}

	private void registerGemstonePaneStates() {
		for (String gemstone : List.of("amethyst", "citrine", "topaz", "onyx", "moonstone")) {
			registerPane(gemstone + "_glass", modLoc("block/" + gemstone + "_glass"), modLoc("block/" + gemstone + "_glass_pane_top"));
			registerPane("chiseled_" + gemstone + "_glass", modLoc("block/chiseled_" + gemstone + "_glass"), modLoc("block/chiseled_" + gemstone + "_glass_pane_top"));
		}
		registerPane("radiant_glass", modLoc("block/radiant_glass"), modLoc("block/radiant_glass_pane_top"));
		registerPane("hummingstone_glass", modLoc("block/hummingstone_glass"), modLoc("block/hummingstone_glass_pane_top"));
	}

	private void registerCubeAllStates() {
		List<String> names = new ArrayList<>();
		for (String gemstone : List.of("amethyst", "citrine", "topaz", "onyx", "moonstone")) {
			names.addAll(List.of(
				gemstone + "_bricks", gemstone + "_chiseled_basalt", gemstone + "_chiseled_calcite", gemstone + "_glass",
				gemstone + "_ore", gemstone + "_powder_block", "polished_" + gemstone
			));
		}
		for (String gemstone : List.of("citrine", "topaz", "onyx", "moonstone")) {
			names.add("budding_" + gemstone);
			names.add(gemstone + "_block");
		}
		names.addAll(List.of(
			"azurite_bricks", "basal_marble_bricks", "basal_marble_tiles", "basalt_bricks", "basalt_tiles", "bedrock_dust_block",
			"bismuth_block", "bismuth_bricks", "black_materia", "black_sludge", "blackslag_bricks", "blackslag_tiles",
			"blazing_crystal", "block_flooder", "bloodstone_bricks", "bone_ash_bricks", "bone_ash_tiles",
			"calcite_bricks", "calcite_tiles", "chiseled_amethyst_glass", "chiseled_citrine_glass", "chiseled_moonstone_glass",
			"chiseled_onyx_glass", "chiseled_topaz_glass", "cobbled_blackslag", "cracked_basalt_bricks", "cracked_basalt_tiles",
			"cracked_blackslag_bricks", "cracked_blackslag_tiles", "cracked_calcite_bricks", "cracked_calcite_tiles",
			"decay_away", "downstone", "ethereal_platform", "exposed_polished_shale_clay", "exposed_shale_clay_bricks", "exposed_shale_clay_tiles",
			"frostbite_crystal", "jade_vine_petal_block", "jadeite_petal_block", "lava_sponge", "malachite_bricks",
			"malachite_ore", "mixed_gemstone_bricks", "mixed_refined_crystal_bricks", "notched_polished_basalt", "notched_polished_calcite",
			"polished_basalt", "polished_blackslag", "polished_bone_ash", "polished_calcite", "polished_shale_clay",
			"preservation_bricks", "preservation_glass", "tinted_preservation_glass", "pyrite_plating", "pyrite_tiles",
			"radiant_glass", "raw_azurite_block", "raw_bloodstone_block", "raw_malachite_block", "shale_clay_bricks",
			"shale_clay_tiles", "shimmerstone_block", "shimmerstone_ore", "stardust_block", "stratine_ore",
			"universe_spyhole", "weathered_polished_shale_clay", "weathered_shale_clay_bricks", "weathered_shale_clay_tiles", "weeping_gala_planks", "wet_lava_sponge",
			"pure_coal_block", "pure_copper_block", "pure_diamond_block", "pure_echo_block", "pure_emerald_block",
			"pure_glowstone_block", "pure_gold_block", "pure_iron_block", "pure_lapis_block", "pure_netherite_scrap_block",
			"pure_prismarine_block", "pure_quartz_block", "pure_redstone_block",
			"deepslate_amethyst_ore", "deepslate_citrine_ore", "deepslate_malachite_ore", "deepslate_moonstone_ore",
			"deepslate_onyx_ore", "deepslate_shimmerstone_ore", "deepslate_topaz_ore"
		));
		for (String name : names) {
			Block block = registeredBlock(name);
			simpleBlock(block, models().cubeAll(name, blockTexture(block)));
		}
	}

	private void registerSkullStatesAndModels() {
		ModelFile skullModel = models().getExistingFile(modLoc("block/mob_head"));
		for (SpectrumSkullType type : SpectrumSkullType.values()) {
			String name = type.getSerializedName();
			simpleBlock(registeredBlock(name + "_head"), skullModel);
			simpleBlock(registeredBlock(name + "_wall_head"), skullModel);
			itemModels().withExistingParent(modLoc(name + "_head").toString(), mcLoc("item/template_skull"));
		}
	}

	private void registerAxisStates() {
		for (String name : List.of(
				"amethyst_basalt_light", "amethyst_calcite_light", "basal_marble", "basal_marble_pillar", "chestnut_noxcap_gills",
				"chestnut_noxcap_hyphae", "chestnut_noxcap_stem", "chestnut_noxwood_light", "chestnut_noxwood_pillar", "citrine_basalt_light",
				"citrine_calcite_light", "cracked_dragonbone", "dragonbone", "ebony_noxcap_gills", "ebony_noxcap_hyphae", "ebony_noxcap_stem",
				"ebony_noxwood_light", "ebony_noxwood_pillar", "ivory_noxcap_gills", "ivory_noxcap_hyphae", "ivory_noxcap_stem",
				"ivory_noxwood_light", "ivory_noxwood_pillar", "moonstone_basalt_light", "moonstone_calcite_light", "onyx_basalt_light",
				"onyx_calcite_light", "polished_basalt_pillar", "polished_blackslag_pillar", "polished_bone_ash_pillar", "polished_calcite_pillar",
				"pyrite", "pyrite_pile", "pyrite_relief", "pyrite_tubing", "slate_noxcap_gills", "slate_noxcap_hyphae", "slate_noxcap_stem",
				"slate_noxwood_light", "slate_noxwood_pillar", "spirit_sallow_log", "stripped_chestnut_noxcap_hyphae", "stripped_chestnut_noxcap_stem",
				"stripped_ebony_noxcap_hyphae", "stripped_ebony_noxcap_stem", "stripped_ivory_noxcap_hyphae", "stripped_ivory_noxcap_stem",
				"stripped_slate_noxcap_hyphae", "stripped_slate_noxcap_stem", "stripped_weeping_gala_log", "stripped_weeping_gala_wood",
				"topaz_basalt_light", "topaz_calcite_light", "weeping_gala_light", "weeping_gala_log", "weeping_gala_pillar", "weeping_gala_wood"
		)) {
			if (List.of("spirit_sallow_log", "stripped_weeping_gala_log", "weeping_gala_log").contains(name)) {
				registerAxisBlock(name, name, name + "_horizontal");
			} else {
				registerAxisBlock(name, name, name);
			}
		}
		registerAxisBlock("spirit_sallow_roots", "spirit_sallow_roots", "spirit_sallow_roots_horizontal");
	}
	
	private void registerAxisBlock(String blockName, String verticalModelName, String horizontalModelName) {
		axisBlock(
			registeredBlock(blockName, RotatedPillarBlock.class),
			blockModel(verticalModelName),
			blockModel(horizontalModelName)
		);
	}

	private void registerDirectionalStates() {
		List<String> names = new ArrayList<>();
		for (String gemstone : List.of(
			"azurite", "bismuth", "bloodstone", "citrine", "coal", "copper", "diamond", "echo", "emerald",
			"glowstone", "gold", "iron", "lapis", "malachite", "moonstone", "netherite_scrap",
			"onyx", "prismarine", "quartz", "redstone", "topaz"
		)) {
			names.add(gemstone + "_cluster");
			names.add("small_" + gemstone + "_bud");
			names.add("large_" + gemstone + "_bud");
		}
		for (String gemstone : List.of("citrine", "moonstone", "onyx", "topaz")) {
			names.add("medium_" + gemstone + "_bud");
		}
		for (String gemstone : List.of("amethyst", "citrine", "moonstone", "onyx", "topaz")) {
			names.add(gemstone + "_pillar");
		}
		for (String name : names) {
			registerDirectionalBlock(name);
		}
		for (String name : List.of(
				"dike_gate_fountain", "jadeite_lotus_flower", "neolith_block", "polished_basal_marble", "pure_azurite_block",
				"pure_bloodstone_block", "pure_malachite_block", "resplendent_block"
		)) {
			directionalBlock(registeredBlock(name), blockModel(name));
		}
		
		for (String name : List.of("bright_twill", "jade_twill", "vintage_color_picker")) {
			horizontalBlock(registeredBlock(name), blockModel(name));
		}
		for (String name : List.of(
				"black_hole_chest", "cinderhearth", "color_picker", "compacting_chest", "daydreamer", "fabrication_chest",
				"heartbound_chest", "longing_chimera", "potion_workshop", "twill", "vantaclast"
		)) {
			horizontalBlock(registeredBlock(name), blockModel(name));
		}
		
		registerRotatedHorizontalModelState("bedrock_anvil", 180, 270, 0, 90);
		registerRotatedHorizontalModelState("bone_ash_shingles", 270, 0, 90, 180);
		registerRotatedHorizontalModelState("primordial_wall_torch", 270, 0, 90, 180);
		directionalBlock(SpectrumBlocks.INCANDESCENT_AMALGAM.get(), blockModel("incandescent_amalgam"));
		directionalBlock(SpectrumBlocks.PARAMETRIC_MINING_DEVICE.get(), blockModel("parametric_mining_device"));
		registerRotatedHorizontalModelState("stuck_storm_stone", 90, 180, 270, 0);
		registerPrimordialCampfireState();
		registerPyriteRipperState();
		registerResplendentBedState();
		registerWeepingGalaBarrelState();
		registerPortalStates();
		
		var enderDropperStateBuilder = getVariantBuilder(SpectrumBlocks.ENDER_DROPPER.get());
		enderDropperStateBuilder.partialState().with(BlockStateProperties.FACING, Direction.DOWN)
				.setModels(directionalConfiguredModel("ender_dropper_vertical", 180, 0));
		enderDropperStateBuilder.partialState().with(BlockStateProperties.FACING, Direction.UP)
				.setModels(configuredModel("ender_dropper_vertical"));
		enderDropperStateBuilder.partialState().with(BlockStateProperties.FACING, Direction.NORTH)
				.setModels(configuredModel("ender_dropper"));
		enderDropperStateBuilder.partialState().with(BlockStateProperties.FACING, Direction.EAST)
				.setModels(configuredModel("ender_dropper", 90, 1));
		enderDropperStateBuilder.partialState().with(BlockStateProperties.FACING, Direction.SOUTH)
				.setModels(configuredModel("ender_dropper", 180, 1));
		enderDropperStateBuilder.partialState().with(BlockStateProperties.FACING, Direction.WEST)
				.setModels(configuredModel("ender_dropper", 270, 1));
	}
	
	private void registerDirectionalBlock(String name) {
		directionalBlock(registeredBlock(name), blockModel(name));
	}

	private void registerSimpleColorStates() {
		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath();
			simpleBlock(PigmentBlock.byColor(color), blockModel(name + "_block"));
			simpleBlock(GlowBlock.byColor(color), blockModel(name + "_glowblock"));
			simpleBlock(ColoredShortGrassBlock.byColor(color), blockModel(name + "_short_grass"));
			simpleBlock(ColoredSporeBlossomBlock.byColor(color), blockModel(name + "_spore_blossom"));
		}
		for (String wood : List.of("chestnut", "slate", "ebony", "ivory")) {
			String name = wood + "_noxcap_block";
			simpleBlock(registeredBlock(name), blockModel(name));
		}
	}

	private void registerColoredGrassStates() {
		ModelFile snowModel = models().getExistingFile(mcLoc("block/grass_block_snow"));
		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath() + "_grass_block";
			List<ConfiguredModel> variants = new ArrayList<>();
			for (int rotation : List.of(0, 90, 180, 270)) {
				variants.add(configuredModel(name, rotation, 1));
				variants.add(configuredModel(name, rotation, 1));
				variants.add(configuredModel(name + "_flowers", rotation, 1));
			}

			var stateBuilder = getVariantBuilder(ColoredGrassBlock.byColor(color));
			stateBuilder.partialState().with(SnowyDirtBlock.SNOWY, false).setModels(variants.toArray(ConfiguredModel[]::new));
			stateBuilder.partialState().with(SnowyDirtBlock.SNOWY, true)
					.setModels(ConfiguredModel.builder().modelFile(snowModel).build()[0]);
		}
	}

	private void registerColoredTallGrassStates() {
		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath() + "_tall_grass";
			var stateBuilder = getVariantBuilder(ColoredTallGrassBlock.byColor(color));
			stateBuilder.partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER)
					.setModels(configuredModel(name + "_bottom"));
			stateBuilder.partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER)
					.setModels(configuredModel(name + "_top"));
		}
	}

	private void registerColoredLampStates() {
		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath() + "_lamp";
			var stateBuilder = getVariantBuilder(ColoredLightBlock.byColor(color));
			stateBuilder.partialState().with(BlockStateProperties.LIT, false).setModels(configuredModel(name));
			stateBuilder.partialState().with(BlockStateProperties.LIT, true).setModels(configuredModel(name + "_on"));
		}
	}

	private void registerColoredChiseledPreservationStoneStates() {
		Direction[] facings = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
		int[] rotations = {0, 90, 180, -90};
		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath() + "_chiseled_preservation_stone";
			var stateBuilder = getVariantBuilder(registeredBlock(name));
			for (int index = 0; index < facings.length; index++) {
				stateBuilder.partialState().with(HorizontalDirectionalBlock.FACING, facings[index])
						.modelForState().modelFile(blockModel(name)).rotationY(rotations[index]).addModel();
			}
		}
	}

	private void registerColoredSymbolicStates() {
		Direction[] facings = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
		for (InkColor color : orderedInkColors()) {
			String colorName = color.getID().getPath();
			for (String material : List.of("symbolic_basalt", "symbolic_calcite")) {
				String name = colorName + "_" + material;
				var stateBuilder = getVariantBuilder(registeredBlock(name));
				for (int index = 0; index < facings.length; index++) {
					stateBuilder.partialState().with(HorizontalDirectionalBlock.FACING, facings[index])
							.modelForState().modelFile(blockModel(name + "_" + (index + 1))).addModel();
				}
			}
		}
	}

	private void registerTallDragonjagStates() {
		for (String color : List.of("black", "pink", "purple", "red", "yellow")) {
			String name = "tall_" + color + "_dragonjag";
			var stateBuilder = getVariantBuilder(registeredBlock(name, TallDragonjagBlock.class));
			for (DoubleBlockHalf half : DoubleBlockHalf.values()) {
				String halfName = half == DoubleBlockHalf.UPPER ? "top" : "bottom";
				for (boolean dead : List.of(false, true)) {
					String modelName = name + "_" + halfName + (dead ? "_dead" : "");
					stateBuilder.partialState().with(DoublePlantBlock.HALF, half).with(TallDragonjagBlock.DEAD, dead)
							.setModels(configuredModel(modelName));
				}
			}
		}
	}

	private void registerIdolStates() {
		for (String name : List.of(
			"axolotl_idol", "bat_idol", "bee_idol", "blaze_idol", "cat_idol", "chicken_idol", "cow_idol", "creeper_idol",
			"ender_dragon_idol", "enderman_idol", "endermite_idol", "evoker_idol", "fish_idol", "fox_idol", "ghast_idol",
			"glow_squid_idol", "goat_idol", "guardian_idol", "horse_idol", "illusioner_idol", "ocelot_idol", "parrot_idol",
			"phantom_idol", "pig_idol", "piglin_idol", "polar_bear_idol", "pufferfish_idol", "rabbit_idol", "sheep_idol",
			"shulker_idol", "silverfish_idol", "skeleton_idol", "slime_idol", "snow_golem_idol", "spider_idol", "squid_idol",
			"stray_idol", "strider_idol", "turtle_idol", "witch_idol", "wither_idol", "wither_skeleton_idol", "zombie_idol"
		)) {
			var stateBuilder = getVariantBuilder(registeredBlock(name));
			stateBuilder.partialState().with(IdolBlock.COOLDOWN, false).setModels(configuredModel("mob_block_cooldown"));
			stateBuilder.partialState().with(IdolBlock.COOLDOWN, true).setModels(configuredModel("mob_block"));
		}
	}

	private void registerShimmerstoneLightStates() {
		for (String material : List.of("andesite", "basalt", "blackslag", "calcite", "deepslate", "diorite", "granite", "stone")) {
			String name = material + "_shimmerstone_light";
			var stateBuilder = getVariantBuilder(registeredBlock(name));
			for (Direction facing : Direction.values()) {
				int rotationX = switch (facing) {
					case DOWN -> 90;
					case UP -> 270;
					default -> 0;
				};
				int rotationY = switch (facing) {
					case EAST -> 90;
					case SOUTH -> 180;
					case WEST -> 270;
					default -> 0;
				};
				for (boolean inverted : List.of(false, true)) {
					String modelName = name + (inverted ? "_mirrored" : "");
					stateBuilder.partialState().with(BlockStateProperties.FACING, facing).with(BlockStateProperties.INVERTED, inverted)
							.setModels(directionalConfiguredModel(modelName, rotationX, rotationY));
				}
			}
		}
	}

	private void registerLitBlockStates() {
		for (String name : List.of("chestnut_noxwood_lamp", "ebony_noxwood_lamp", "ivory_noxwood_lamp", "slate_noxwood_lamp", "weeping_gala_lamp")) {
			registerLitBlockState(name, name + "_off", name + "_on");
		}
		registerLitBlockState("preservation_redstone_detector", "preservation_redstone_detector", "preservation_redstone_detector_lit");
		registerLitBlockState("preservation_redstone_emitter", "preservation_redstone_emitter", "preservation_redstone_emitter_lit");
	}

	private void registerLitBlockState(String name, String unlitModel, String litModel) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		stateBuilder.partialState().with(BlockStateProperties.LIT, false).setModels(configuredModel(unlitModel));
		stateBuilder.partialState().with(BlockStateProperties.LIT, true).setModels(configuredModel(litModel));
	}

	private void registerInvertedDetectorStates() {
		for (String name : List.of("creature_detector", "item_detector", "light_level_detector", "player_detector", "weather_detector")) {
			var stateBuilder = getVariantBuilder(registeredBlock(name));
			stateBuilder.partialState().with(BlockStateProperties.INVERTED, false).setModels(configuredModel(name));
			stateBuilder.partialState().with(BlockStateProperties.INVERTED, true).setModels(configuredModel(name + "_inverted"));
		}
	}

	private void registerGemstoneChimeStates() {
		for (String gemstone : List.of("amethyst", "citrine", "moonstone", "onyx", "topaz")) {
			String name = gemstone + "_chime";
			var stateBuilder = getVariantBuilder(registeredBlock(name));
			stateBuilder.partialState().with(GemstoneChimeBlock.IS_MUTED, false).setModels(configuredModel(name));
			stateBuilder.partialState().with(GemstoneChimeBlock.IS_MUTED, true).setModels(configuredModel(name + "_muted"));
		}
	}

	private void registerAmphoraStates() {
		for (String material : List.of("chestnut_noxwood", "ebony_noxwood", "ivory_noxwood", "slate_noxwood", "weeping_gala")) {
			String name = material + "_amphora";
			var stateBuilder = getVariantBuilder(registeredBlock(name));
			for (Direction facing : Direction.values()) {
				int rotationX = switch (facing) {
					case DOWN -> 180;
					case UP -> 0;
					default -> 90;
				};
				int rotationY = switch (facing) {
					case EAST -> 90;
					case SOUTH -> 180;
					case WEST -> 270;
					default -> 0;
				};
				for (boolean open : List.of(false, true)) {
					String modelName = name + (open ? "_open" : "");
					stateBuilder.partialState().with(AmphoraBlock.FACING, facing).with(AmphoraBlock.OPEN, open)
							.setModels(directionalConfiguredModel(modelName, rotationX, rotationY));
				}
			}
		}
	}

	private void registerLanternStates() {
		for (String wood : List.of("chestnut", "ebony", "ivory", "slate")) {
			registerLanternState(wood + "_noxwood_lantern", false);
		}
		registerLanternState("weeping_gala_lantern", true);
	}

	private void registerLanternState(String name, boolean weepingGala) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		for (boolean diagonal : List.of(false, true)) {
			for (boolean hanging : List.of(false, true)) {
				for (boolean tall : List.of(false, true)) {
					String modelName = name;
					if (weepingGala) {
						if (diagonal) {
							modelName += "_diagonal";
						}
					} else if (hanging && diagonal) {
						modelName += "_hanging_diagonal";
					} else if (hanging) {
						modelName += "_hanging";
					} else if (diagonal) {
						modelName += "_diagonal";
					}
					modelName += tall ? "_tall" : "_small";
					int rotationX = weepingGala && hanging ? 180 : 0;
					stateBuilder.partialState().with(DiagonalBlock.DIAGONAL, diagonal).with(FlexLanternBlock.HANGING, hanging)
							.with(FlexLanternBlock.TALL, tall)
							.setModels(directionalConfiguredModel(modelName, rotationX, 0));
				}
			}
		}
	}
	
	private void registerSingleModelSimpleBlockStates() {
		for (String name : List.of(
				"amaranth_bushel", "apricotti", "ashen_blackslag", "chiseled_amethyst", "chiseled_citrine", "chiseled_moonstone", "chiseled_onyx",
				"chiseled_polished_blackslag", "chiseled_topaz", "clover", "colorful_shooting_star", "connection_node", "crystal_apothecary",
				"crystallarieum", "deep_light_chiseled_preservation_stone", "dike_chiseled_preservation_stone", "dike_gate", "dragonrot",
				"dragonrot_cauldron", "dream_chiseled_preservation_stone", "dream_gate", "enchanter", "ender_hopper", "fiery_shooting_star",
				"fluid_gather_node", "fluid_provider_node", "fluid_sender_node", "fluid_storage_node", "four_leaf_clover", "fusion_shrine_basalt",
				"fusion_shrine_calcite", "gather_node", "gemstone_shooting_star", "giant_moss_ball", "glistering_melon", "glistering_shooting_star",
				"hover_block", "humming_bell", "hummingstone_glass", "ink_node", "invisible_wall", "item_bowl_basalt", "item_bowl_calcite",
				"item_roundel", "jade_vine_petal_carpet", "jadeite_lotus_bulb", "jadeite_petal_carpet", "liquid_crystal", "liquid_crystal_cauldron",
				"memory", "midnight_solution", "midnight_solution_cauldron", "nephrite_blossom_bulb", "ominous_sapling", "omni_gather_node",
				"omni_provider_node", "omni_sender_node", "omni_storage_node", "paltaeria_floatblock", "paltaeria_ore", "pedestal_all_basic",
				"pedestal_basic_amethyst", "pedestal_basic_citrine", "pedestal_moonstone", "pedestal_onyx", "persistent_light", "potted_amaranth_bushel",
				"potted_apricotti", "potted_blood_orchid", "potted_chestnut_noxshroom", "potted_ebony_noxshroom", "potted_humming_bell",
				"potted_ivory_noxshroom", "potted_resonant_lily", "potted_slate_noxshroom", "potted_sweet_pea", "potted_varia_sprout",
				"potted_weeping_gala_sprig", "powder_chiseled_preservation_stone", "preservation_chest", "preservation_controller",
				"preservation_item_bowl", "preservation_roundel", "primordial_torch", "pristine_shooting_star", "provider_node", "pyrite_paneling",
				"pyrite_projector", "pyrite_stack", "pyrite_vent", "quitoxic_reeds", "radiating_ender", "resonant_lily", "resplendent_carpet",
				"resplendent_cushion", "rock_crystal", "sag_bubble", "sag_leaf", "sender_node", "shale_clay", "slush", "small_black_dragonjag",
				"small_pink_dragonjag", "small_purple_dragonjag", "small_red_dragonjag", "small_sag_bubble", "small_yellow_dragonjag",
				"spirit_instiller", "spirit_sallow_heart", "spirit_sallow_leaves", "splinterspawn_infested_pyrite", "splinterspawn_infested_shale_clay",
				"storage_node", "stratine_floatblock", "sweet_pea", "tilled_shale_clay", "tilled_slush", "upgrade_efficiency", "upgrade_experience",
				"upgrade_speed", "upgrade_yield", "vegetal_block", "weeping_gala_fronds", "weeping_gala_leaves", "weeping_gala_sprig"
		)) {
			simpleBlock(registeredBlock(name), blockModel(name));
		}
	}

	private void registerAliasedSimpleBlockStates() {
		simpleBlock(SpectrumBlocks.AMETHYST_SEMI_PERMEABLE_GLASS.get(), blockModel("amethyst_glass"));
		simpleBlock(SpectrumBlocks.CITRINE_SEMI_PERMEABLE_GLASS.get(), blockModel("citrine_glass"));
		simpleBlock(SpectrumBlocks.CREATIVE_PARTICLE_SPAWNER.get(), blockModel("particle_spawner"));
		simpleBlock(SpectrumBlocks.INFESTED_BLACKSLAG.get(), blockModel("blackslag"));
		simpleBlock(SpectrumBlocks.MANXI.get(), blockModel("mob_head"));
		simpleBlock(SpectrumBlocks.MOONSTONE_SEMI_PERMEABLE_GLASS.get(), blockModel("moonstone_glass"));
		simpleBlock(SpectrumBlocks.ONYX_SEMI_PERMEABLE_GLASS.get(), blockModel("onyx_glass"));
		simpleBlock(SpectrumBlocks.RADIANT_SEMI_PERMEABLE_GLASS.get(), blockModel("radiant_glass"));
		simpleBlock(SpectrumBlocks.TOPAZ_SEMI_PERMEABLE_GLASS.get(), blockModel("topaz_glass"));
		simpleBlock(SpectrumBlocks.TRANSIENT_LIGHT.get(), blockModel("persistent_light"));
		simpleBlock(SpectrumBlocks.UPGRADE_EFFICIENCY2.get(), blockModel("upgrade_efficiency"));
		simpleBlock(SpectrumBlocks.UPGRADE_EXPERIENCE2.get(), blockModel("upgrade_experience"));
		simpleBlock(SpectrumBlocks.UPGRADE_SPEED2.get(), blockModel("upgrade_speed"));
		simpleBlock(SpectrumBlocks.UPGRADE_SPEED3.get(), blockModel("upgrade_speed"));
		simpleBlock(SpectrumBlocks.UPGRADE_YIELD2.get(), blockModel("upgrade_yield"));
		simpleBlock(SpectrumBlocks.WAXED_HUMMINGSTONE.get(), blockModel("hummingstone"));
	}

	private void registerRandomizedSimpleBlockStates() {
		simpleBlock(SpectrumBlocks.ASH.get(), configuredModel("ash"), configuredModel("ash2"), configuredModel("ash3"), configuredModel("ash4"));
		for (String name : List.of("azurite_ore", "deepslate_azurite_ore")) {
			simpleBlock(registeredBlock(name), configuredModel(name), configuredModel(name + "_mirrored"));
		}
		simpleBlock(SpectrumBlocks.BRISTLE_SPROUTS.get(), configuredModel("bristle_sprouts_1"), configuredModel("bristle_sprouts_2"), configuredModel("bristle_sprouts_3"), configuredModel("bristle_sprouts_4"));
		for (String name : List.of("chestnut_noxshroom", "ebony_noxshroom", "ivory_noxshroom", "slate_noxshroom")) {
			simpleBlock(registeredBlock(name), configuredModel(name + "_type_1"), configuredModel(name + "_type_2"), configuredModel(name + "_type_3"));
		}
		simpleBlock(SpectrumBlocks.ROTTEN_GROUND.get(), configuredModel("rotten_ground", 0, 4), configuredModel("rotten_ground_bony"), configuredModel("rotten_ground_boil"));
		simpleBlock(SpectrumBlocks.SHIMMERING_PRESERVATION_BRICKS.get(), configuredModel("shimmering_preservation_bricks"), configuredModel("shimmering_preservation_bricks_fast"), configuredModel("shimmering_preservation_bricks_slow"));
		simpleBlock(SpectrumBlocks.VARIA_SPROUT.get(), configuredModel("varia_sprout"), configuredModel("varia_sprout_2"), configuredModel("varia_sprout_3"), configuredModel("varia_sprout_4"), configuredModel("varia_sprout_5"), configuredModel("varia_sprout_6"));
	}

	private void registerBasicTopazPedestalState() {
		var pedestalModel = models().withExistingParent("pedestal_basic_topaz", modLoc("templates/pedestal"))
				.texture("particle", modLoc("block/pedestal_basic_topaz_breaking"))
				.texture("pedestal", modLoc("block/pedestal_basic_topaz"));
		simpleBlockWithItem(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.get(), pedestalModel);
	}

	private void registerRemainingSimpleVariantStates() {
		registerBooleanModelState("bottomless_bundle", BottomlessBundleBlock.LOCKED, "bottomless_bundle_unlocked", "bottomless_bundle_locked");
		registerBooleanModelState("hummingstone", HummingstoneBlock.HUMMING, "hummingstone", "hummingstone_humming");
		registerCrestState("polished_basalt_crest");
		registerCrestState("polished_calcite_crest");

		var enderGlassStateBuilder = getVariantBuilder(SpectrumBlocks.ENDER_GLASS.get());
		for (EnderGlassBlock.TransparencyState transparency : EnderGlassBlock.TransparencyState.values()) {
			enderGlassStateBuilder.partialState().with(EnderGlassBlock.TRANSPARENCY_STATE, transparency)
					.setModels(configuredModel("ender_glass_" + transparency.getSerializedName()));
		}

		for (String name : List.of("fading", "failing", "forfeiture", "ruin")) {
			registerDecayState(name);
		}

		var crackedPortalFrameStateBuilder = getVariantBuilder(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.get());
		for (CrackedEndPortalFrameBlock.EndPortalFrameEye eye : CrackedEndPortalFrameBlock.EndPortalFrameEye.values()) {
			for (boolean vertical : List.of(false, true)) {
				String modelName = "cracked_end_portal_frame_" + eye.getSerializedName();
				crackedPortalFrameStateBuilder.partialState()
						.with(CrackedEndPortalFrameBlock.EYE_TYPE, eye)
						.with(CrackedEndPortalFrameBlock.FACING_VERTICAL, vertical)
						.setModels(configuredModel(modelName, 0, vertical ? 90 : 0, 1));
			}
		}

		var presentStateBuilder = getVariantBuilder(SpectrumBlocks.PRESENT.get());
		for (PresentBlock.WrappingPaper wrappingPaper : PresentBlock.WrappingPaper.values()) {
			presentStateBuilder.partialState().with(PresentBlock.VARIANT, wrappingPaper)
					.setModels(configuredModel("present_" + wrappingPaper.getSerializedName()));
		}

		var sacredSoilStateBuilder = getVariantBuilder(SpectrumBlocks.SACRED_SOIL.get());
		for (int moisture = 0; moisture <= 7; moisture++) {
			String modelName = moisture == 7 ? "sacred_soil_moist" : "sacred_soil";
			sacredSoilStateBuilder.partialState().with(BlockStateProperties.MOISTURE, moisture).setModels(configuredModel(modelName));
		}

		for (String name : List.of("suspicious_ash", "suspicious_black_sludge", "suspicious_rotten_ground", "suspicious_slush")) {
			registerDustedState(name);
		}

		var threatConfluxStateBuilder = getVariantBuilder(SpectrumBlocks.THREAT_CONFLUX.get());
		for (ThreatConfluxBlock.ArmedState armed : ThreatConfluxBlock.ArmedState.values()) {
			String modelName = armed == ThreatConfluxBlock.ArmedState.NOT_ARMED ? "threat_conflux" : "threat_conflux_armed";
			threatConfluxStateBuilder.partialState().with(ThreatConfluxBlock.ARMED, armed).setModels(configuredModel(modelName));
		}

		var weepingFrondsStateBuilder = getVariantBuilder(SpectrumBlocks.WEEPING_GALA_FRONDS_PLANT.get());
		for (WeepingGalaFrondsTipBlock.Form form : WeepingGalaFrondsTipBlock.Form.values()) {
			String modelName = form == WeepingGalaFrondsTipBlock.Form.TIP ? "weeping_gala_fronds_plant" : "weeping_gala_fronds_plant_" + form.getSerializedName();
			weepingFrondsStateBuilder.partialState().with(WeepingGalaFrondsTipBlock.FORM, form).setModels(configuredModel(modelName));
		}
	}

	private void registerBooleanModelState(String name, BooleanProperty property, String falseModel, String trueModel) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		stateBuilder.partialState().with(property, false).setModels(configuredModel(falseModel));
		stateBuilder.partialState().with(property, true).setModels(configuredModel(trueModel));
	}

	private void registerCrestState(String name) {
		var stateBuilder = getVariantBuilder(registeredBlock(name, CardinalFacingBlock.class));
		stateBuilder.partialState().with(CardinalFacingBlock.CARDINAL_FACING, false).setModels(configuredModel(name + "_alt", 90, 1));
		stateBuilder.partialState().with(CardinalFacingBlock.CARDINAL_FACING, true).setModels(configuredModel(name));
	}

	private void registerDecayState(String name) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		for (DecayBlock.Conversion conversion : DecayBlock.Conversion.values()) {
			String modelName = name + (conversion == DecayBlock.Conversion.NONE ? "_none" : "_default");
			stateBuilder.partialState().with(DecayBlock.CONVERSION, conversion).setModels(configuredModel(modelName));
		}
	}

	private void registerDustedState(String name) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		for (int dusted = 0; dusted <= 3; dusted++) {
			stateBuilder.partialState().with(BlockStateProperties.DUSTED, dusted).setModels(configuredModel(name + "_" + dusted));
		}
	}

	private void registerRemainingOrientationStates() {
		registerRedstoneInteractionState("block_breaker", false);
		registerRedstoneInteractionState("block_detector", true);
		registerRedstoneInteractionState("block_placer", false);
		registerTintingStationState();
		registerTitrationBarrelState();
		registerRedstoneTransceiverState();
		registerNightdewState();
	}

	private void registerRedstoneInteractionState(String name, boolean hasTriggeredState) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		for (FrontAndTop orientation : BlockStateProperties.ORIENTATION.getPossibleValues()) {
			int[] rotation = redstoneOrientationRotation(orientation);
			if (hasTriggeredState) {
				for (boolean triggered : List.of(false, true)) {
					String modelName = triggered ? name + "_active" : name;
					stateBuilder.partialState().with(RedstoneInteractionBlock.ORIENTATION, orientation).with(RedstoneInteractionBlock.TRIGGERED, triggered)
							.setModels(configuredModel(modelName, rotation[0], rotation[1], 1));
				}
			} else {
				stateBuilder.partialState().with(RedstoneInteractionBlock.ORIENTATION, orientation)
						.setModels(configuredModel(name, rotation[0], rotation[1], 1));
			}
		}
	}

	private int[] redstoneOrientationRotation(FrontAndTop orientation) {
		return switch (orientation.getSerializedName()) {
			case "down_east" -> new int[]{90, 90};
			case "down_north" -> new int[]{90, 0};
			case "down_south" -> new int[]{90, 180};
			case "down_west" -> new int[]{90, 270};
			case "east_up" -> new int[]{0, 90};
			case "north_up" -> new int[]{0, 0};
			case "south_up" -> new int[]{0, 180};
			case "up_east" -> new int[]{270, 270};
			case "up_north" -> new int[]{270, 180};
			case "up_south" -> new int[]{270, 0};
			case "up_west" -> new int[]{270, 90};
			case "west_up" -> new int[]{0, 270};
			default -> throw new IllegalStateException("Unexpected redstone orientation: " + orientation.getSerializedName());
		};
	}

	private void registerTintingStationState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.TINTING_STATION.get());
		for (Direction facing : List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)) {
			for (boolean shortState : List.of(false, true)) {
				String modelName = shortState ? "tinting_station_slab" : "tinting_station";
				stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, facing).with(TintingStationBlock.SHORT, shortState)
						.setModels(configuredModel(modelName, horizontalRotationY(facing), 1));
			}
		}
	}

	private void registerTitrationBarrelState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.TITRATION_BARREL.get());
		for (Direction facing : List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)) {
			for (TitrationBarrelBlock.BarrelState barrelState : TitrationBarrelBlock.BarrelState.values()) {
				String modelName = switch (barrelState) {
					case EMPTY -> "titration_barrel";
					case FILLED -> "titration_barrel_filled";
					case SEALED -> "titration_barrel_sealed";
					case TAPPED -> "titration_barrel_tapped";
				};
				stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, facing).with(TitrationBarrelBlock.BARREL_STATE, barrelState)
						.setModels(configuredModel(modelName, 90, horizontalRotationY(facing), 1));
			}
		}
	}

	private void registerRedstoneTransceiverState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.REDSTONE_TRANSCEIVER.get());
		for (Direction facing : List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)) {
			for (boolean sender : List.of(false, true)) {
				for (boolean powered : List.of(false, true)) {
					String modelName = sender ? "redstone_transceiver_sender" : "redstone_transceiver_receiver";
					if (!powered) {
						modelName += "_off";
					}
					stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, facing)
							.with(RedstoneTransceiverBlock.SENDER, sender).with(BlockStateProperties.POWERED, powered)
							.setModels(configuredModel(modelName, horizontalRotationY(facing), 1));
				}
			}
		}
	}

	private void registerNightdewState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.NIGHTDEW.get());
		for (TriStateVineBlock.LifeStage stage : TriStateVineBlock.LifeStage.values()) {
			String modelName = stage == TriStateVineBlock.LifeStage.STALK ? "nightdew" : "nightdew_tip";
			stateBuilder.partialState().with(TriStateVineBlock.LIFE_STAGE, stage).setModels(configuredModel(modelName));
		}
	}

	private int horizontalRotationY(Direction facing) {
		return switch (facing) {
			case EAST -> 90;
			case SOUTH -> 180;
			case WEST -> 270;
			default -> 0;
		};
	}

	private void registerRemainingMultipartStates() {
		registerPylonStates();
		registerRedstoneCalculatorState();
		registerRedstoneTimerState();
		registerStemMultipartStates();
		registerMoonstoneEngravedStates();
		registerPrimordialFireState();
	}

	private void registerPrimordialFireState() {
		var stateBuilder = getMultipartBuilder(SpectrumBlocks.PRIMORDIAL_FIRE.get());
		List<BooleanProperty> connections = List.of(
			PrimordialFireBlock.NORTH, PrimordialFireBlock.EAST, PrimordialFireBlock.SOUTH, PrimordialFireBlock.WEST, PrimordialFireBlock.UP
		);
		for (String modelName : List.of("primordial_fire_floor0", "primordial_fire_floor1")) {
			var part = stateBuilder.part().modelFile(blockModel(modelName)).addModel();
			for (BooleanProperty connection : connections) {
				part.condition(connection, false);
			}
			part.end();
		}
		for (String modelName : List.of(
			"primordial_fire_up0", "primordial_fire_up1", "primordial_fire_up_alt0", "primordial_fire_up_alt1"
		)) {
			stateBuilder.part().modelFile(blockModel(modelName)).addModel().condition(PrimordialFireBlock.UP, true).end();
		}

		for (Direction facing : List.of(Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST)) {
			BooleanProperty connection = switch (facing) {
				case NORTH -> PrimordialFireBlock.NORTH;
				case SOUTH -> PrimordialFireBlock.SOUTH;
				case WEST -> PrimordialFireBlock.WEST;
				case EAST -> PrimordialFireBlock.EAST;
				default -> throw new IllegalArgumentException("Primordial fire side must be horizontal: " + facing);
			};
			int rotationY = horizontalRotationY(facing);
			for (String modelName : List.of(
				"primordial_fire_side0", "primordial_fire_side1", "primordial_fire_side_alt0", "primordial_fire_side_alt1"
			)) {
				var unconnectedPart = stateBuilder.part().modelFile(blockModel(modelName)).rotationY(rotationY).addModel();
				for (BooleanProperty property : connections) {
					unconnectedPart.condition(property, false);
				}
				unconnectedPart.end();
				stateBuilder.part().modelFile(blockModel(modelName)).rotationY(rotationY).addModel().condition(connection, true).end();
			}
		}
	}

	private void registerPylonStates() {
		for (String name : List.of("amethyst_pylon", "citrine_pylon", "moonstone_pylon", "onyx_pylon", "topaz_pylon")) {
			var stateBuilder = getMultipartBuilder(registeredBlock(name, PylonBlock.class));
			for (Direction facing : Direction.values()) {
				int[] rotation = pylonRotation(facing);
				for (PylonBlock.Section section : PylonBlock.Section.values()) {
					stateBuilder.part().modelFile(blockModel(name + "_" + section.getSerializedName()))
							.rotationX(rotation[0]).rotationY(rotation[1]).addModel()
							.condition(PylonBlock.FACING, facing).condition(PylonBlock.SECTION, section).end();
				}
				stateBuilder.part().modelFile(blockModel("balcite_pylon_pedestal"))
						.rotationX(rotation[0]).rotationY(rotation[1]).addModel()
						.condition(PylonBlock.FACING, facing).condition(PylonBlock.PEDESTAL, true).end();
			}
		}
	}

	private int[] pylonRotation(Direction facing) {
		return switch (facing) {
			case DOWN -> new int[]{180, 0};
			case UP -> new int[]{0, 0};
			case NORTH -> new int[]{90, 0};
			case EAST -> new int[]{90, 90};
			case SOUTH -> new int[]{270, 0};
			case WEST -> new int[]{90, 270};
		};
	}

	private void registerRedstoneCalculatorState() {
		var stateBuilder = getMultipartBuilder(SpectrumBlocks.REDSTONE_CALCULATOR.get());
		for (Direction facing : List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)) {
			int rotationY = diodeRotationY(facing);
			for (boolean powered : List.of(false, true)) {
				String modelName = powered ? "redstone_calculator_base" : "redstone_calculator_base_off";
				stateBuilder.part().modelFile(blockModel(modelName)).rotationY(rotationY).addModel()
						.condition(BlockStateProperties.HORIZONTAL_FACING, facing).condition(BlockStateProperties.POWERED, powered).end();
			}
			for (RedstoneCalculatorBlock.CalculationMode mode : RedstoneCalculatorBlock.CalculationMode.values()) {
				stateBuilder.part().modelFile(blockModel("redstone_calculator_" + mode.getSerializedName()))
						.rotationY(rotationY).uvLock(true).addModel()
						.condition(BlockStateProperties.HORIZONTAL_FACING, facing).condition(RedstoneCalculatorBlock.CALCULATION_MODE, mode).end();
			}
		}
	}

	private void registerRedstoneTimerState() {
		var stateBuilder = getMultipartBuilder(SpectrumBlocks.REDSTONE_TIMER.get());
		for (Direction facing : List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)) {
			int rotationY = diodeRotationY(facing);
			for (boolean powered : List.of(false, true)) {
				String modelName = powered ? "redstone_timer" : "redstone_timer_off";
				stateBuilder.part().modelFile(blockModel(modelName)).rotationY(rotationY).addModel()
						.condition(BlockStateProperties.HORIZONTAL_FACING, facing).condition(BlockStateProperties.POWERED, powered).end();
			}
			for (RedstoneTimerBlock.TimingStep step : RedstoneTimerBlock.TimingStep.values()) {
				stateBuilder.part().modelFile(blockModel("redstone_timer_left_" + step.ordinal()))
						.rotationY(rotationY).uvLock(true).addModel()
						.condition(BlockStateProperties.HORIZONTAL_FACING, facing).condition(RedstoneTimerBlock.ACTIVE_TIME, step).end();
				stateBuilder.part().modelFile(blockModel("redstone_timer_right_" + step.ordinal()))
						.rotationY(rotationY).uvLock(true).addModel()
						.condition(BlockStateProperties.HORIZONTAL_FACING, facing).condition(RedstoneTimerBlock.INACTIVE_TIME, step).end();
			}
		}
	}

	private int diodeRotationY(Direction facing) {
		return switch (facing) {
			case NORTH -> 180;
			case EAST -> 270;
			case SOUTH -> 0;
			case WEST -> 90;
			default -> throw new IllegalArgumentException("Diode facing must be horizontal: " + facing);
		};
	}

	private void registerStemMultipartStates() {
		var jadeiteStemBuilder = getMultipartBuilder(SpectrumBlocks.JADEITE_LOTUS_STEM.get());
		jadeiteStemBuilder.part().modelFile(blockModel("jadeite_lotus_stem_bottom")).addModel()
				.condition(JadeiteLotusStemBlock.STEM_PART, StemComponent.STEM).end();
		jadeiteStemBuilder.part().modelFile(blockModel("jadeite_lotus_stem_top")).addModel()
				.condition(JadeiteLotusStemBlock.STEM_PART, StemComponent.STEMALT).end();
		jadeiteStemBuilder.part().modelFile(blockModel("jadeite_lotus_stem_bottom")).addModel()
				.condition(JadeiteLotusStemBlock.STEM_PART, StemComponent.BASE).end();
		jadeiteStemBuilder.part().modelFile(blockModel("jadeite_lotus_stem_base")).addModel()
				.condition(JadeiteLotusStemBlock.STEM_PART, StemComponent.BASE).condition(JadeiteLotusStemBlock.INVERTED, false).end();
		jadeiteStemBuilder.part().modelFile(blockModel("jadeite_lotus_stem_base")).rotationX(180).addModel()
				.condition(JadeiteLotusStemBlock.STEM_PART, StemComponent.BASE).condition(JadeiteLotusStemBlock.INVERTED, true).end();

		var nephriteStemBuilder = getMultipartBuilder(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.get());
		nephriteStemBuilder.part().modelFile(blockModel("nephrite_blossom_stem_bottom")).addModel()
				.condition(NephriteBlossomStemBlock.STEM_PART, StemComponent.STEM).end();
		nephriteStemBuilder.part().modelFile(blockModel("nephrite_blossom_stem_top")).addModel()
				.condition(NephriteBlossomStemBlock.STEM_PART, StemComponent.STEMALT).end();
		nephriteStemBuilder.part().modelFile(blockModel("nephrite_blossom_stem_base")).addModel()
				.condition(NephriteBlossomStemBlock.STEM_PART, StemComponent.BASE).end();
		nephriteStemBuilder.part().modelFile(blockModel("nephrite_blossom_stem_bottom")).addModel()
				.condition(NephriteBlossomStemBlock.STEM_PART, StemComponent.BASE).end();
	}

	private void registerMoonstoneEngravedStates() {
		registerMoonstoneEngravedState("moonstone_engraved_basalt");
		registerMoonstoneEngravedState("moonstone_engraved_calcite");
	}

	private void registerMoonstoneEngravedState(String name) {
		var stateBuilder = getMultipartBuilder(registeredBlock(name));
		ModelFile baseModel = models().getExistingFile(modLoc("templates/" + name + "_base"));
		ModelFile overlayModel = blockModel("moonstone_engraved_overlay");
		for (Direction facing : Direction.values()) {
			int[] rotation = engravedFacingRotation(facing);
			stateBuilder.part().modelFile(baseModel).rotationX(rotation[0]).rotationY(rotation[1]).uvLock(true).addModel()
					.condition(BlockStateProperties.FACING, facing).end();
			stateBuilder.part().modelFile(overlayModel).rotationX(rotation[0]).rotationY(rotation[1]).addModel()
					.condition(BlockStateProperties.FACING, facing).end();
		}
	}

	private int[] engravedFacingRotation(Direction facing) {
		return switch (facing) {
			case NORTH -> new int[]{90, 0};
			case EAST -> new int[]{90, 90};
			case SOUTH -> new int[]{90, 180};
			case WEST -> new int[]{90, 270};
			case UP -> new int[]{0, 0};
			case DOWN -> new int[]{180, 0};
		};
	}

	private void registerRemainingGrowthStates() {
		registerAgeStates("aloe", BlockStateProperties.AGE_4, 4, age -> "aloe" + age);
		registerAgeStates("blood_orchid", BloodOrchidBlock.AGE, BlockStateProperties.MAX_AGE_5, age -> "blood_orchid" + age);
		registerAgeStates("doombloom", DoomBloomBlock.AGE, DoomBloomBlock.AGE_MAX, age -> "doombloom" + age);
		registerAgeStates("mermaids_brush", MermaidsBrushBlock.AGE, 7,
			age -> age <= 2 ? "mermaids_brush_none" : age <= 5 ? "mermaids_brush_some" : "mermaids_brush_full");
		registerAgeStates("nephrite_blossom_leaves", NephriteBlossomLeavesBlock.AGE, NephriteBlossomLeavesBlock.MAX_AGE,
			age -> switch (age) {
				case 0 -> "nephrite_blossom_leaves";
				case 1 -> "nephrite_blossom_leaves_flowering";
				default -> "nephrite_blossom_leaves_fruiting";
			});
		registerAgeStates("sawblade_holly_bush", SawbladeHollyBushBlock.AGE, SawbladeHollyBushBlock.MAX_AGE,
			age -> age == 0 ? "sawblade_holly_bush_stage0" : age <= 2 ? "sawblade_holly_bush_stage1" : age <= 6 ? "sawblade_holly_bush_stage2" : "sawblade_holly_bush_stage3");

		var jadeVinesStateBuilder = getVariantBuilder(SpectrumBlocks.JADE_VINES.get());
		for (int age = 0; age <= BlockStateProperties.MAX_AGE_7; age++) {
			for (JadeVinePlantBlock.JadeVinesPlantPart part : JadeVinePlantBlock.JadeVinesPlantPart.values()) {
				String growth = age == 0 ? "dead" : age == 1 || age == 2 ? "leaves" : age == 7 ? "bloom" : "petals";
				String modelName = "jade_vines_" + part.getSerializedName() + "_" + growth;
				jadeVinesStateBuilder.partialState().with(JadeVinePlantBlock.AGE, age).with(JadeVinePlantBlock.PART, part)
						.setModels(configuredModel(modelName));
			}
		}
	}

	private void registerAgeStates(String name, IntegerProperty ageProperty, int maxAge, IntFunction<String> modelName) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		for (int age = 0; age <= maxAge; age++) {
			stateBuilder.partialState().with(ageProperty, age).setModels(configuredModel(modelName.apply(age)));
		}
	}

	private void registerEngravedFacingStates() {
		registerFourFacingModelStates("ancient_chiseled_polished_blackslag",
			"ancient_chiseled_polished_blackslag", "ancient_chiseled_polished_blackslag_2", "ancient_chiseled_polished_blackslag_3", "ancient_chiseled_polished_blackslag_4");
		registerFourFacingModelStates("chiseled_polished_basalt",
			"chiseled_polished_basalt", "chiseled_polished_basalt_2", "chiseled_polished_basalt_3", "chiseled_polished_basalt_4");
		registerFourFacingModelStates("chiseled_polished_calcite",
			"chiseled_polished_calcite", "chiseled_polished_calcite_2", "chiseled_polished_calcite_3", "chiseled_polished_calcite_4");
		registerFourFacingModelStates("onyx_engraved_basalt",
			"onyx_engraved_basalt_1", "onyx_engraved_basalt_2", "onyx_engraved_basalt_3", "onyx_engraved_basalt_4");
		registerFourFacingModelStates("onyx_engraved_calcite",
			"onyx_engraved_calcite_1", "onyx_engraved_calcite_2", "onyx_engraved_calcite_3", "onyx_engraved_calcite_4");
	}

	private void registerFourFacingModelStates(String blockName, String... modelNames) {
		Direction[] facings = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
		var stateBuilder = getVariantBuilder(registeredBlock(blockName));
		for (int index = 0; index < facings.length; index++) {
			stateBuilder.partialState().with(HorizontalDirectionalBlock.FACING, facings[index])
					.setModels(configuredModel(modelNames[index]));
		}
	}

	private void registerRotatedHorizontalModelState(String name, int northRotation, int eastRotation, int southRotation, int westRotation) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH)
				.setModels(configuredModel(name, northRotation, 1));
		stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST)
				.setModels(configuredModel(name, eastRotation, 1));
		stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH)
				.setModels(configuredModel(name, southRotation, 1));
		stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST)
				.setModels(configuredModel(name, westRotation, 1));
	}

	private void registerPrimordialCampfireState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.PRIMORDIAL_CAMPFIRE.get());
		Direction[] facings = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
		int[] rotations = {0, 90, 180, 270};
		for (int index = 0; index < facings.length; index++) {
			for (boolean lit : List.of(false, true)) {
				String modelName = lit ? "primordial_campfire" : "primordial_campfire_off";
				stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, facings[index]).with(BlockStateProperties.LIT, lit)
						.setModels(configuredModel(modelName, rotations[index], 1));
			}
		}
	}

	private void registerPyriteRipperState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.PYRITE_RIPPER.get());
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.DOWN).with(PyriteRipperBlock.MIRRORED, false)
				.setModels(directionalConfiguredModel("pyrite_ripper", 180, 0));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.DOWN).with(PyriteRipperBlock.MIRRORED, true)
				.setModels(directionalConfiguredModel("pyrite_ripper", 180, 90));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.EAST).with(PyriteRipperBlock.MIRRORED, false)
				.setModels(directionalConfiguredModel("pyrite_ripper", 90, 90));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.EAST).with(PyriteRipperBlock.MIRRORED, true)
				.setModels(directionalConfiguredModel("pyrite_ripper_mirrored", 0, 180));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.NORTH).with(PyriteRipperBlock.MIRRORED, false)
				.setModels(directionalConfiguredModel("pyrite_ripper", 90, 0));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.NORTH).with(PyriteRipperBlock.MIRRORED, true)
				.setModels(directionalConfiguredModel("pyrite_ripper_mirrored", 0, 90));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.SOUTH).with(PyriteRipperBlock.MIRRORED, false)
				.setModels(directionalConfiguredModel("pyrite_ripper", 270, 0));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.SOUTH).with(PyriteRipperBlock.MIRRORED, true)
				.setModels(directionalConfiguredModel("pyrite_ripper_mirrored", 0, 270));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.UP).with(PyriteRipperBlock.MIRRORED, false)
				.setModels(configuredModel("pyrite_ripper"));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.UP).with(PyriteRipperBlock.MIRRORED, true)
				.setModels(configuredModel("pyrite_ripper", 90, 1));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.WEST).with(PyriteRipperBlock.MIRRORED, false)
				.setModels(directionalConfiguredModel("pyrite_ripper", 90, 270));
		stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.WEST).with(PyriteRipperBlock.MIRRORED, true)
				.setModels(configuredModel("pyrite_ripper_mirrored"));
	}

	private void registerResplendentBedState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.RESPLENDENT_BED.get());
		Direction[] facings = {Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST};
		int[] rotations = {0, 90, 180, 270};
		for (int index = 0; index < facings.length; index++) {
			for (BedPart part : BedPart.values()) {
				String modelName = part == BedPart.HEAD ? "resplendent_bed_head" : "resplendent_bed_foot";
				stateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, facings[index]).with(BedBlock.PART, part)
						.setModels(configuredModel(modelName, rotations[index], 1));
			}
		}
	}

	private void registerWeepingGalaBarrelState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.WEEPING_GALA_BARREL.get());
		for (boolean open : List.of(false, true)) {
			String modelName = open ? "weeping_gala_barrel_open" : "weeping_gala_barrel";
			stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.DOWN).with(BarrelBlock.OPEN, open)
					.setModels(directionalConfiguredModel(modelName, 180, 0));
			stateBuilder.partialState().with(BlockStateProperties.FACING, Direction.UP).with(BarrelBlock.OPEN, open)
					.setModels(configuredModel(modelName));
			for (Direction facing : List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)) {
				int rotationY = switch (facing) {
					case EAST -> 90;
					case SOUTH -> 180;
					case WEST -> 270;
					default -> 0;
				};
				stateBuilder.partialState().with(BlockStateProperties.FACING, facing).with(BarrelBlock.OPEN, open)
						.setModels(directionalConfiguredModel(modelName, 90, rotationY));
			}
		}
	}

	private void registerPortalStates() {
		for (String name : List.of("conservatory_portal", "deeper_down_portal")) {
			var stateBuilder = getVariantBuilder(registeredBlock(name));
			stateBuilder.partialState().with(BedrockPortalBlock.FACING_UP, false).setModels(configuredModel(name));
			stateBuilder.partialState().with(BedrockPortalBlock.FACING_UP, true).setModels(configuredModel(name + "_up"));
		}
	}

	private void registerRemainingPropertyStates() {
		registerBlackslagState();
		registerSnowyVariantState("overgrown_blackslag", "overgrown_blackslag_snow");
		registerSnowyVariantState("overgrown_slush", "overgrown_slush_snow");
		registerSnowyVariantState("sawblade_grass", "sawblade_grass_snow");
		registerSnowyVariantState("shimmel", "shimmel_snow");
		registerPoweredModelState("particle_spawner", "particle_spawner_off", "particle_spawner");
		registerPrimordialBrazierState();
		registerSnappingIvyState();
		registerDeadState("jade_vine_bulb", "jade_vine_bulb_dead");
		registerDeadState("jade_vine_roots", "jade_vine_roots_dead");
	}

	private void registerDeadState(String name, String deadModel) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		stateBuilder.partialState().with(JadeVine.DEAD, false).setModels(configuredModel(name));
		stateBuilder.partialState().with(JadeVine.DEAD, true).setModels(configuredModel(deadModel));
	}

	private void registerBlackslagState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.BLACKSLAG.get());
		stateBuilder.partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.X).setModels(
			configuredModel("blackslag", 90, 90, 1), configuredModel("blackslag_mirrored", 90, 90, 1));
		stateBuilder.partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Y).setModels(
			configuredModel("blackslag", 0, 0, 1), configuredModel("blackslag_mirrored", 0, 0, 1));
		stateBuilder.partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Z).setModels(
			configuredModel("blackslag", 90, 0, 1), configuredModel("blackslag_mirrored", 90, 0, 1));
	}

	private void registerSnowyVariantState(String name, String snowModelName) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		for (boolean snowy : List.of(false, true)) {
			String modelName = snowy ? snowModelName : name;
			List<ConfiguredModel> models = new ArrayList<>();
			for (int rotation : List.of(0, 90, 180, 270)) {
				models.add(configuredModel(modelName, rotation, 1));
			}
			stateBuilder.partialState().with(SnowyDirtBlock.SNOWY, snowy).setModels(models.toArray(ConfiguredModel[]::new));
		}
	}

	private void registerPoweredModelState(String name, String unpoweredModel, String poweredModel) {
		var stateBuilder = getVariantBuilder(registeredBlock(name));
		stateBuilder.partialState().with(BlockStateProperties.POWERED, false).setModels(configuredModel(unpoweredModel));
		stateBuilder.partialState().with(BlockStateProperties.POWERED, true).setModels(configuredModel(poweredModel));
	}

	private void registerPrimordialBrazierState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.PRIMORDIAL_BRAZIER.get());
		for (boolean inverted : List.of(false, true)) {
			for (boolean lit : List.of(false, true)) {
				String modelName = inverted == lit ? "primordial_brazier" : "primordial_brazier_lit";
				stateBuilder.partialState().with(BlockStateProperties.INVERTED, inverted).with(BlockStateProperties.LIT, lit)
						.setModels(configuredModel(modelName));
			}
		}
	}

	private void registerSnappingIvyState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.SNAPPING_IVY.get());
		for (Direction.Axis axis : List.of(Direction.Axis.X, Direction.Axis.Z)) {
			for (boolean snapped : List.of(false, true)) {
				String modelName = "snapping_ivy" + (snapped ? "_snapped" : "");
				stateBuilder.partialState().with(SnappingIvyBlock.AXIS, axis).with(SnappingIvyBlock.SNAPPED, snapped)
						.setModels(configuredModel(modelName, axis == Direction.Axis.Z ? 90 : 0, 1));
			}
		}
	}

	private void registerRedstoneSandState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.REDSTONE_SAND.get());
		for (int power = 0; power <= 15; power++) {
			stateBuilder.partialState().with(BlockStateProperties.POWER, power).setModels(configuredModel("redstone_sand" + (power == 0 ? "" : "_" + power)));
		}
	}

	private void registerAshPileState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.ASH_PILE.get());
		for (int layers = 1; layers <= 8; layers++) {
			List<ConfiguredModel> variants = new ArrayList<>();
			for (int ashVariant = 1; ashVariant <= 4; ashVariant++) {
				String name = ashVariant == 1 ? "ash" : "ash" + ashVariant;
				variants.add(configuredModel(layers == 8 ? name : name + "_pile_height" + layers * 2));
			}
			stateBuilder.partialState().with(SnowLayerBlock.LAYERS, layers).setModels(variants.toArray(ConfiguredModel[]::new));
		}
	}
	
	private void registerGlisteringMelonStemStates() {
		var stemStateBuilder = getVariantBuilder(SpectrumBlocks.GLISTERING_MELON_STEM.get());
		for (int age = 0; age <= 7; age++) {
			stemStateBuilder.partialState().with(BlockStateProperties.AGE_7, age).setModels(configuredModel("glistering_melon_stem_stage" + age));
		}

		var attachedStemStateBuilder = getVariantBuilder(SpectrumBlocks.ATTACHED_GLISTERING_MELON_STEM.get());
		Direction[] facings = {Direction.WEST, Direction.NORTH, Direction.EAST, Direction.SOUTH};
		int[] rotations = {0, 90, 180, 270};
		for (int index = 0; index < facings.length; index++) {
			attachedStemStateBuilder.partialState().with(BlockStateProperties.HORIZONTAL_FACING, facings[index])
					.setModels(configuredModel("attached_glistering_melon_stem", rotations[index], 1));
		}
	}

	private void registerAmaranthState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.AMARANTH.get());
		String[] lowerModels = {
			"amaranth_stage0_lower", "amaranth_stage1_lower", "amaranth_stage1_lower", "amaranth_stage2_lower",
			"amaranth_stage2_lower", "amaranth_stage3_lower", "amaranth_stage3_lower", "amaranth_stage4_lower"
		};
		String[] upperModels = {
			"amaranth_stage2_upper", "amaranth_stage2_upper", "amaranth_stage2_upper", "amaranth_stage2_upper",
			"amaranth_stage2_upper", "amaranth_stage3_upper", "amaranth_stage3_upper", "amaranth_stage4_upper"
		};
		for (int age = 0; age < lowerModels.length; age++) {
			stateBuilder.partialState().with(BlockStateProperties.AGE_7, age).with(TallCropBlock.HALF, DoubleBlockHalf.LOWER)
					.setModels(configuredModel(lowerModels[age]));
			stateBuilder.partialState().with(BlockStateProperties.AGE_7, age).with(TallCropBlock.HALF, DoubleBlockHalf.UPPER)
					.setModels(configuredModel(upperModels[age]));
		}
	}

	private void registerAbyssalVineState() {
		var stateBuilder = getVariantBuilder(SpectrumBlocks.ABYSSAL_VINES.get());
		for (TriStateVineBlock.LifeStage stage : TriStateVineBlock.LifeStage.values()) {
			for (boolean berries : List.of(false, true)) {
				String modelName = "abyssal_vines";
				if (stage != TriStateVineBlock.LifeStage.STALK) {
					modelName += "_tip";
				}
				if (berries) {
					modelName += "_fruiting";
				}
				stateBuilder.partialState().with(TriStateVineBlock.LIFE_STAGE, stage).with(AbyssalVineBlock.BERRIES, berries)
						.setModels(configuredModel(modelName));
			}
		}
	}

	private void registerSpiritSallowVineStates() {
		for (String color : List.of("black", "cyan", "magenta", "white", "yellow")) {
			for (String part : List.of("body", "head")) {
				String name = color + "_spirit_sallow_vines_" + part;
				var stateBuilder = getVariantBuilder(registeredBlock(name));
				for (boolean crystals : List.of(false, true)) {
					String modelName = name + (crystals ? "_crystals" : "_none");
					stateBuilder.partialState().with(SpiritVine.CRYSTALS, crystals).setModels(configuredModel(modelName));
				}
			}
		}
	}

	private void registerMossBallState(Block block) {
		simpleBlock(
			block,
			configuredModel("moss_ball_tuft", 0, 1),
			configuredModel("moss_ball_tuft", 90, 1),
			configuredModel("moss_ball_tuft", 180, 1),
			configuredModel("moss_ball_tuft", 270, 1),
			configuredModel("moss_ball", 0, 4)
		);
	}

	private void registerPreservationStoneState(Block block) {
		List<ConfiguredModel> variants = new ArrayList<>();
		for (int rotation : List.of(0, 90, 180, 270)) {
			variants.add(configuredModel("preservation_stone", rotation, 10));
			for (int variant = 1; variant <= 10; variant++) {
				variants.add(configuredModel("preservation_stone_" + variant, rotation, 1));
			}
		}
		simpleBlock(block, variants.toArray(ConfiguredModel[]::new));
	}

	private ConfiguredModel configuredModel(String name) {
		return configuredModel(name, 0, 1);
	}

	private ConfiguredModel configuredModel(String name, int rotationY, int weight) {
		return ConfiguredModel.builder().modelFile(blockModel(name)).rotationY(rotationY).weight(weight).build()[0];
	}

	private ConfiguredModel configuredModel(String name, int rotationX, int rotationY, int weight) {
		return ConfiguredModel.builder().modelFile(blockModel(name)).rotationX(rotationX).rotationY(rotationY).weight(weight).build()[0];
	}

	private ConfiguredModel directionalConfiguredModel(String name, int rotationX, int rotationY) {
		return ConfiguredModel.builder().modelFile(blockModel(name)).rotationX(rotationX).rotationY(rotationY).build()[0];
	}

	private void registerSemiPermeableGlassStates() {
		simpleBlockWithItem(SpectrumBlocks.SEMI_PERMEABLE_GLASS.get(), models().getExistingFile(mcLoc("block/glass")));
		simpleBlockWithItem(SpectrumBlocks.TINTED_SEMI_PERMEABLE_GLASS.get(), models().getExistingFile(mcLoc("block/tinted_glass")));
	}

	private ModelFile blockModel(String name) {
		return models().getExistingFile(modLoc("block/" + name));
	}

	private void registerBlackslagOreStates() {
		for (String name : List.of(
				"blackslag_amethyst_ore", "blackslag_citrine_ore", "blackslag_coal_ore", "blackslag_copper_ore",
				"blackslag_diamond_ore", "blackslag_emerald_ore", "blackslag_gold_ore", "blackslag_iron_ore", "blackslag_lapis_ore",
				"blackslag_malachite_ore", "blackslag_moonstone_ore", "blackslag_onyx_ore", "blackslag_redstone_ore",
				"blackslag_shimmerstone_ore", "blackslag_topaz_ore"
		)) {
			Block block = registeredBlock(name);
			simpleBlock(block, models().cubeColumn(name, blockTexture(block), modLoc("block/" + name + "_top")));
		}
	}

	private void registerBlackslagAzuriteOreState() {
		Block block = SpectrumBlocks.BLACKSLAG_AZURITE_ORE.get();
		ResourceLocation texture = blockTexture(block);
		ModelFile model = models().cubeAll("blackslag_azurite_ore", texture);
		ModelFile mirroredModel = models().withExistingParent("blackslag_azurite_ore_mirrored", mcLoc("block/cube_mirrored_all")).texture("all", texture);
		ConfiguredModel modelConfig = ConfiguredModel.builder().modelFile(model).build()[0];
		ConfiguredModel mirroredModelConfig = ConfiguredModel.builder().modelFile(mirroredModel).build()[0];
		simpleBlock(block, modelConfig, mirroredModelConfig);
	}
	
	private void registerStoneStairAndSlabStates() {
		registerStairAndSlab("basal_marble_brick", modLoc("block/basal_marble_bricks"), modLoc("block/basal_marble_bricks"), modLoc("block/basal_marble_bricks"), modLoc("block/basal_marble_bricks"));
		registerStairAndSlab("basal_marble", modLoc("block/basal_marble"), modLoc("block/basal_marble"), modLoc("block/basal_marble"), modLoc("block/basal_marble"));
		registerStairAndSlab("basal_marble_tile", modLoc("block/basal_marble_tiles"), modLoc("block/basal_marble_tiles"), modLoc("block/basal_marble_tiles"), modLoc("block/basal_marble_tiles"));
		registerStairAndSlab("basalt_brick", modLoc("block/basalt_bricks"), modLoc("block/basalt_bricks"), modLoc("block/basalt_bricks"), modLoc("block/basalt_bricks"));
		registerStairAndSlab("basalt_tile", modLoc("block/basalt_tiles"), modLoc("block/basalt_tiles"), modLoc("block/basalt_tiles"), modLoc("block/basalt_tiles"));
		registerStairAndSlab("blackslag_brick", modLoc("block/blackslag_bricks"), modLoc("block/blackslag_bricks"), modLoc("block/blackslag_bricks"), modLoc("block/blackslag_bricks"));
		registerStairAndSlab("blackslag", modLoc("block/blackslag"), modLoc("block/blackslag"), modLoc("block/blackslag_top"), modLoc("block/blackslag_top"));
		registerStairAndSlab("blackslag_tile", modLoc("block/blackslag_tiles"), modLoc("block/blackslag_tiles"), modLoc("block/blackslag_tiles"), modLoc("block/blackslag_tiles"));
		registerStairAndSlab("bone_ash_brick", modLoc("block/bone_ash_bricks"), modLoc("block/bone_ash_bricks"), modLoc("block/bone_ash_bricks"), modLoc("block/bone_ash_bricks"));
		registerStairAndSlab("bone_ash_tile", modLoc("block/bone_ash_tiles"), modLoc("block/bone_ash_tiles"), modLoc("block/bone_ash_tiles"), modLoc("block/bone_ash_tiles"));
		registerStairAndSlab("calcite_brick", modLoc("block/calcite_bricks"), modLoc("block/calcite_bricks"), modLoc("block/calcite_bricks"), modLoc("block/calcite_bricks"));
		registerStairAndSlab("calcite", mcLoc("block/calcite"), mcLoc("block/calcite"), mcLoc("block/calcite"), mcLoc("block/calcite"));
		registerStairAndSlab("calcite_tile", modLoc("block/calcite_tiles"), modLoc("block/calcite_tiles"), modLoc("block/calcite_tiles"), modLoc("block/calcite_tiles"));
		registerStairAndSlab("cobbled_blackslag", modLoc("block/cobbled_blackslag"), modLoc("block/cobbled_blackslag"), modLoc("block/cobbled_blackslag"), modLoc("block/cobbled_blackslag"));
		registerStairAndSlab("exposed_polished_shale_clay", modLoc("block/exposed_polished_shale_clay"), modLoc("block/exposed_polished_shale_clay"), modLoc("block/exposed_polished_shale_clay"), modLoc("block/exposed_polished_shale_clay"));
		registerStairAndSlab("exposed_shale_clay_brick", modLoc("block/exposed_shale_clay_bricks"), modLoc("block/exposed_shale_clay_bricks"), modLoc("block/exposed_shale_clay_bricks"), modLoc("block/exposed_shale_clay_bricks"));
		registerStairAndSlab("exposed_shale_clay_tile", modLoc("block/exposed_shale_clay_tiles"), modLoc("block/exposed_shale_clay_tiles"), modLoc("block/exposed_shale_clay_tiles"), modLoc("block/exposed_shale_clay_tiles"));
		registerStairAndSlab("polished_basal_marble", modLoc("block/polished_basal_marble"), modLoc("block/polished_basal_marble_side"), modLoc("block/polished_basal_marble_bottom"), modLoc("block/polished_basal_marble_top"));
		registerStairAndSlab("polished_basalt", modLoc("block/polished_basalt"), modLoc("block/polished_basalt"), modLoc("block/polished_basalt"), modLoc("block/polished_basalt"));
		registerStairAndSlab("polished_blackslag", modLoc("block/polished_blackslag"), modLoc("block/polished_blackslag"), modLoc("block/polished_blackslag"), modLoc("block/polished_blackslag"));
		registerStairAndSlab("polished_bone_ash", modLoc("block/polished_bone_ash"), modLoc("block/polished_bone_ash"), modLoc("block/polished_bone_ash"), modLoc("block/polished_bone_ash"));
		registerStairAndSlab("polished_calcite", modLoc("block/polished_calcite"), modLoc("block/polished_calcite"), modLoc("block/polished_calcite"), modLoc("block/polished_calcite"));
		registerStairAndSlab("polished_shale_clay", modLoc("block/polished_shale_clay"), modLoc("block/polished_shale_clay"), modLoc("block/polished_shale_clay"), modLoc("block/polished_shale_clay"));
		registerStairAndSlab("preservation", modLoc("block/preservation_stone"), modLoc("block/preservation_stone"), modLoc("block/preservation_stone"), modLoc("block/preservation_stone"));
		registerStairAndSlab("pyrite", modLoc("block/pyrite"), modLoc("block/pyrite_side"), modLoc("block/pyrite_top"), modLoc("block/pyrite_top"));
		registerStairAndSlab("pyrite_tile", modLoc("block/pyrite_plating"), modLoc("block/pyrite_plating"), modLoc("block/pyrite_plating"), modLoc("block/pyrite_plating"));
		registerStairAndSlab("shale_clay_brick", modLoc("block/shale_clay_bricks"), modLoc("block/shale_clay_bricks"), modLoc("block/shale_clay_bricks"), modLoc("block/shale_clay_bricks"));
		registerStairAndSlab("shale_clay_tile", modLoc("block/shale_clay_tiles"), modLoc("block/shale_clay_tiles"), modLoc("block/shale_clay_tiles"), modLoc("block/shale_clay_tiles"));
		registerStairAndSlab("smooth_basalt", mcLoc("block/smooth_basalt"), mcLoc("block/smooth_basalt"), mcLoc("block/smooth_basalt"), mcLoc("block/smooth_basalt"));
		registerStairAndSlab("weathered_polished_shale_clay", modLoc("block/weathered_polished_shale_clay"), modLoc("block/weathered_polished_shale_clay"), modLoc("block/weathered_polished_shale_clay"), modLoc("block/weathered_polished_shale_clay"));
		registerStairAndSlab("weathered_shale_clay_brick", modLoc("block/weathered_shale_clay_bricks"), modLoc("block/weathered_shale_clay_bricks"), modLoc("block/weathered_shale_clay_bricks"), modLoc("block/weathered_shale_clay_bricks"));
		registerStairAndSlab("weathered_shale_clay_tile", modLoc("block/weathered_shale_clay_tiles"), modLoc("block/weathered_shale_clay_tiles"), modLoc("block/weathered_shale_clay_tiles"), modLoc("block/weathered_shale_clay_tiles"));
		registerStairAndSlab("weeping_gala", modLoc("block/weeping_gala_planks"), modLoc("block/weeping_gala_planks"), modLoc("block/weeping_gala_planks"), modLoc("block/weeping_gala_planks"));
	}

	private void registerStairAndSlab(String name, ResourceLocation fullBlock, ResourceLocation side, ResourceLocation bottom, ResourceLocation top) {
		stairsBlock(registeredBlock(name + "_stairs", StairBlock.class), name, side, bottom, top);
		slabBlock(registeredBlock(name + "_slab", SlabBlock.class), fullBlock, side, bottom, top);
	}

	private void registerAdditionalRedstoneStates() {
		for (String block : List.of("polished_basalt", "polished_blackslag", "polished_calcite")) {
			ResourceLocation texture = modLoc("block/" + block);
			buttonBlock(registeredBlock(block + "_button", ButtonBlock.class), texture);
			pressurePlateBlock(registeredBlock(block + "_pressure_plate", PressurePlateBlock.class), texture);
		}
		ResourceLocation galaPlanks = modLoc("block/weeping_gala_planks");
		buttonBlock(ButtonBlock.class.cast(SpectrumBlocks.WEEPING_GALA_BUTTON.get()), galaPlanks);
		fenceBlock(FenceBlock.class.cast(SpectrumBlocks.WEEPING_GALA_FENCE.get()), galaPlanks);
		fenceGateBlock(FenceGateBlock.class.cast(SpectrumBlocks.WEEPING_GALA_FENCE_GATE.get()), "weeping_gala", galaPlanks);
		pressurePlateBlock(PressurePlateBlock.class.cast(SpectrumBlocks.WEEPING_GALA_PRESSURE_PLATE.get()), galaPlanks);
	}

	private void registerPane(String name, ResourceLocation paneTexture, ResourceLocation edgeTexture) {
		paneBlock(registeredBlock(name + "_pane", IronBarsBlock.class), name, paneTexture, edgeTexture);
	}

	private void registerWallStates() {
		registerWall("basal_marble_brick", modLoc("block/basal_marble_bricks"));
		registerWall("basal_marble_tile", modLoc("block/basal_marble_tiles"));
		registerWall("basal_marble", modLoc("block/basal_marble"));
		registerWall("basalt_brick", modLoc("block/basalt_bricks"));
		registerWall("basalt_tile", modLoc("block/basalt_tiles"));
		registerWall("blackslag_brick", modLoc("block/blackslag_bricks"));
		registerWall("blackslag_tile", modLoc("block/blackslag_tiles"));
		registerWall("blackslag", modLoc("block/blackslag"));
		registerWall("bone_ash_brick", modLoc("block/bone_ash_bricks"));
		registerWall("bone_ash_tile", modLoc("block/bone_ash_tiles"));
		registerWall("calcite_brick", modLoc("block/calcite_bricks"));
		registerWall("calcite_tile", modLoc("block/calcite_tiles"));
		registerWall("calcite", mcLoc("block/calcite"));
		registerWall("cobbled_blackslag", modLoc("block/cobbled_blackslag"));
		registerWall("polished_basal_marble", modLoc("block/polished_basal_marble_side"));
		registerWall("polished_basalt", modLoc("block/polished_basalt"));
		registerWall("polished_blackslag", modLoc("block/polished_blackslag"));
		registerWall("polished_bone_ash", modLoc("block/polished_bone_ash"));
		registerWall("polished_calcite", modLoc("block/polished_calcite"));
		registerWall("preservation", modLoc("block/preservation_stone"));
		registerWall("pyrite_tile", modLoc("block/pyrite_plating"));
		registerWall("pyrite", modLoc("block/pyrite_side"));
		registerWall("smooth_basalt", mcLoc("block/smooth_basalt"));
	}

	private void registerWall(String name, ResourceLocation texture) {
		wallBlock(registeredBlock(name + "_wall", WallBlock.class), name, texture);
	}

	private void registerSignStates() {
		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath();
			registerSignBlocks(name, modLoc("block/" + name + "_planks"));
		}
		for (String wood : List.of("chestnut", "slate", "ebony", "ivory")) {
			String name = wood + "_noxwood";
			registerSignBlocks(name, modLoc("block/" + name + "_planks"));
		}
		registerSignBlocks("weeping_gala", modLoc("block/weeping_gala_planks"));
	}

	private void registerSignBlocks(String name, ResourceLocation texture) {
		signBlock(registeredBlock(name + "_sign", StandingSignBlock.class), registeredBlock(name + "_wall_sign", WallSignBlock.class), texture);
		hangingSignBlock(registeredBlock(name + "_hanging_sign", CeilingHangingSignBlock.class), registeredBlock(name + "_wall_hanging_sign", WallHangingSignBlock.class), texture);
	}

	private Block registeredBlock(String name) {
		return BuiltInRegistries.BLOCK.getOptional(modLoc(name))
				.orElseThrow(() -> new IllegalStateException("Missing registered block: " + name));
	}

	private <T extends Block> T registeredBlock(String name, Class<T> type) {
		return type.cast(registeredBlock(name));
	}

	private Iterable<InkColor> orderedInkColors() {
		return List.of(
			InkColors.CYAN, InkColors.LIGHT_BLUE, InkColors.BLUE, InkColors.PURPLE, InkColors.MAGENTA, InkColors.PINK, InkColors.RED, InkColors.ORANGE,
			InkColors.YELLOW, InkColors.LIME, InkColors.GREEN, InkColors.BROWN, InkColors.BLACK, InkColors.GRAY, InkColors.LIGHT_GRAY, InkColors.WHITE
		);
	}

}