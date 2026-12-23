package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.api.ink.color.InkColor;
import de.dafuqs.spectrum.api.ink.color.InkColors;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SpectrumBlockStateProvider extends BlockStateProvider {

	private final ExistingFileHelper existingFileHelper;
	private final SpectrumBlockModelProvider blockModelProvider;
	private final SpectrumItemModelProvider itemModelProvider;

	public SpectrumBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, "spectrum", existingFileHelper);
		this.existingFileHelper = existingFileHelper;
		blockModelProvider = new SpectrumBlockModelProvider(output, existingFileHelper);
		itemModelProvider = new SpectrumItemModelProvider(output, existingFileHelper);
	}

	@Override
	public CompletableFuture<?> run(CachedOutput cachedOutput) {
		return blockModelProvider.run(cachedOutput)
				.thenCompose(ignored -> super.run(cachedOutput))
				.thenRun(this::trackGeneratedColoredModels)
				.thenCompose(ignored -> itemModelProvider.run(cachedOutput));
	}

	@Override
	protected void registerStatesAndModels() {
		registerColoredWoodStates();
		registerNoxwoodWoodStates();
		registerStoneStairAndSlabStates();
		registerAdditionalRedstoneStates();
		registerGemstonePaneStates();
		registerWallStates();
		registerSignStates();
		itemModels().basicItem(SpectrumItems.GUIDEBOOK.get());
		var pedestalModel = models().withExistingParent("pedestal_basic_topaz", modLoc("templates/pedestal"))
				.texture("particle", modLoc("block/pedestal_basic_topaz_breaking"))
				.texture("pedestal", modLoc("block/pedestal_basic_topaz"));
		simpleBlockWithItem(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.get(), pedestalModel);
	}

	private void registerColoredWoodStates() {
		for (InkColor color : orderedColors()) {
			String name = color.getID().getPath();
			ResourceLocation planks = modLoc("block/" + name + "_planks");
			Block planksBlock = registeredBlock(name + "_planks");

			simpleBlock(planksBlock);
			stairsBlock(registeredBlock(name + "_stairs", StairBlock.class), name, planks);
			slabBlock(registeredBlock(name + "_slab", SlabBlock.class), planks, planks);
			buttonBlock(registeredBlock(name + "_button", ButtonBlock.class), planks);
			fenceBlock(registeredBlock(name + "_fence", FenceBlock.class), planks);
			fenceGateBlock(registeredBlock(name + "_fence_gate", FenceGateBlock.class), name, planks);
			pressurePlateBlock(registeredBlock(name + "_pressure_plate", PressurePlateBlock.class), planks);

			logBlock(registeredBlock(name + "_log", RotatedPillarBlock.class));
			logBlock(registeredBlock("stripped_" + name + "_log", RotatedPillarBlock.class));

			Block woodBlock = registeredBlock(name + "_wood", RotatedPillarBlock.class);
			ModelFile woodModel = models().cubeColumn(name + "_wood", modLoc("block/" + name + "_log"), modLoc("block/" + name + "_log"));
			axisBlock((RotatedPillarBlock) woodBlock, woodModel, woodModel);

			Block strippedWoodBlock = registeredBlock("stripped_" + name + "_wood", RotatedPillarBlock.class);
			ModelFile strippedWoodModel = models().cubeColumn("stripped_" + name + "_wood", modLoc("block/stripped_" + name + "_log"), modLoc("block/stripped_" + name + "_log"));
			axisBlock((RotatedPillarBlock) strippedWoodBlock, strippedWoodModel, strippedWoodModel);

			Block leavesBlock = registeredBlock(name + "_leaves");
			simpleBlock(leavesBlock, models().leaves(name + "_leaves", blockTexture(leavesBlock)));

			Block saplingBlock = registeredBlock(name + "_sapling");
			simpleBlock(saplingBlock, models().cross(name + "_sapling", blockTexture(saplingBlock)));

			Block pottedSaplingBlock = registeredBlock("potted_" + name + "_sapling");
			simpleBlock(pottedSaplingBlock, models().flowerPotCross("potted_" + name + "_sapling", blockTexture(saplingBlock)));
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

	private void registerGemstonePaneStates() {
		for (String gemstone : List.of("amethyst", "citrine", "topaz", "onyx", "moonstone")) {
			registerPane(gemstone + "_glass", modLoc("block/" + gemstone + "_glass"), modLoc("block/" + gemstone + "_glass_pane_top"));
			registerPane("chiseled_" + gemstone + "_glass", modLoc("block/chiseled_" + gemstone + "_glass"), modLoc("block/chiseled_" + gemstone + "_glass_pane_top"));
		}
		registerPane("radiant_glass", modLoc("block/radiant_glass"), modLoc("block/radiant_glass_pane_top"));
		registerPane("hummingstone_glass", modLoc("block/hummingstone_glass"), modLoc("block/hummingstone_glass_pane_top"));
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
		if ("spectrum".equals(fullBlock.getNamespace())) {
			existingFileHelper.trackGenerated(fullBlock, PackType.CLIENT_RESOURCES, ".json", "models");
		}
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
		buttonBlock(registeredBlock("weeping_gala_button", ButtonBlock.class), galaPlanks);
		fenceBlock(registeredBlock("weeping_gala_fence", FenceBlock.class), galaPlanks);
		fenceGateBlock(registeredBlock("weeping_gala_fence_gate", FenceGateBlock.class), "weeping_gala", galaPlanks);
		pressurePlateBlock(registeredBlock("weeping_gala_pressure_plate", PressurePlateBlock.class), galaPlanks);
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
		for (InkColor color : orderedColors()) {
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
		signBlock(
			registeredBlock(name + "_sign", StandingSignBlock.class),
			registeredBlock(name + "_wall_sign", WallSignBlock.class),
			texture
		);
		hangingSignBlock(
			registeredBlock(name + "_hanging_sign", CeilingHangingSignBlock.class),
			registeredBlock(name + "_wall_hanging_sign", WallHangingSignBlock.class),
			texture
		);
	}

	private Block registeredBlock(String name) {
		return BuiltInRegistries.BLOCK.getOptional(modLoc(name))
				.orElseThrow(() -> new IllegalStateException("Missing registered block: " + name));
	}

	private <T extends Block> T registeredBlock(String name, Class<T> type) {
		return type.cast(registeredBlock(name));
	}

	private void trackGeneratedColoredModels() {
		for (InkColor color : orderedColors()) {
			String name = color.getID().getPath();
			for (String modelName : List.of(
				name + "_fence_gate", name + "_leaves", name + "_log", name + "_planks", name + "_pressure_plate",
				name + "_slab", name + "_stairs", name + "_wood", "stripped_" + name + "_log", "stripped_" + name + "_wood"
			)) {
				existingFileHelper.trackGenerated(modLoc("block/" + modelName), PackType.CLIENT_RESOURCES, ".json", "models");
			}
		}
		for (String name : List.of(
			"basal_marble_brick", "basal_marble", "basal_marble_tile", "basalt_brick", "basalt_tile", "blackslag_brick", "blackslag", "blackslag_tile",
			"bone_ash_brick", "bone_ash_tile", "calcite_brick", "calcite", "calcite_tile", "cobbled_blackslag", "exposed_polished_shale_clay",
			"exposed_shale_clay_brick", "exposed_shale_clay_tile", "polished_basal_marble", "polished_basalt", "polished_blackslag", "polished_bone_ash",
			"polished_calcite", "polished_shale_clay", "preservation", "pyrite", "pyrite_tile", "shale_clay_brick", "shale_clay_tile", "smooth_basalt",
			"weathered_polished_shale_clay", "weathered_shale_clay_brick", "weathered_shale_clay_tile", "weeping_gala"
		)) {
			for (String suffix : List.of("_stairs", "_stairs_inner", "_stairs_outer", "_slab", "_slab_top")) {
				trackGeneratedModel(name + suffix);
			}
		}
		for (String modelName : List.of(
			"polished_basalt_button", "polished_blackslag_button", "polished_calcite_button", "weeping_gala_button", "weeping_gala_fence_gate",
			"polished_basalt_pressure_plate", "polished_blackslag_pressure_plate", "polished_calcite_pressure_plate", "weeping_gala_pressure_plate"
		)) {
			trackGeneratedModel(modelName);
		}
		for (String wood : List.of("chestnut", "slate", "ebony", "ivory")) {
			String name = wood + "_noxwood";
			for (String suffix : List.of("_planks", "_stairs", "_stairs_inner", "_stairs_outer", "_slab", "_slab_top", "_fence_gate", "_pressure_plate")) {
				trackGeneratedModel(name + suffix);
			}
		}
	}

	private void trackGeneratedModel(String name) {
		existingFileHelper.trackGenerated(modLoc("block/" + name), PackType.CLIENT_RESOURCES, ".json", "models");
	}

	private Iterable<InkColor> orderedColors() {
		Iterable<InkColor> colors = InkColors.ordered();
		if (colors.iterator().hasNext()) {
			return colors;
		}
		return List.of(
			InkColors.CYAN, InkColors.LIGHT_BLUE, InkColors.BLUE, InkColors.PURPLE, InkColors.MAGENTA, InkColors.PINK, InkColors.RED, InkColors.ORANGE,
			InkColors.YELLOW, InkColors.LIME, InkColors.GREEN, InkColors.BROWN, InkColors.BLACK, InkColors.GRAY, InkColors.LIGHT_GRAY, InkColors.WHITE
		);
	}

}