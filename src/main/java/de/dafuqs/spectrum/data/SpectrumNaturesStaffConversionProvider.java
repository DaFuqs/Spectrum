package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.data_loaders.NaturesStaffConversionDataLoader.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumNaturesStaffConversionProvider implements DataProvider {

	private final PackOutput.PathProvider pathProvider;

	public SpectrumNaturesStaffConversionProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "natures_staff_conversion");
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		List<CompletableFuture<?>> writes = new ArrayList<>();
		for (Conversion conversion : conversions()) {
			writes.add(write(output, conversion));
		}
		return CompletableFuture.allOf(writes.toArray(new CompletableFuture<?>[0]));
	}

	private CompletableFuture<?> write(CachedOutput output, Conversion conversion) {
		ResourceLocation inputId = idOf(conversion.inputBlock());
		ResourceLocation outputId = idOf(conversion.outputState().getBlock());

		ResourceLocation path = ResourceLocation.fromNamespaceAndPath(
				SpectrumCommon.MOD_ID,
				inputId.getPath() + "_to_" + outputId.getPath()
		);
		JsonElement json = Conversion.CODEC.encodeStart(JsonOps.INSTANCE, conversion).getOrThrow();
		return DataProvider.saveStable(output, json, pathProvider.json(path));
	}

	private List<Conversion> conversions() {
		ResourceLocation reviveBlackSludgePlant = SpectrumCommon.locate("lategame/revive_black_sludge_plant");
		
		return List.of(
				new Conversion(Blocks.AZALEA_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState().setValue(BlockStateProperties.PERSISTENT, true)),
				new Conversion(Blocks.COARSE_DIRT, Blocks.DIRT.defaultBlockState()),
				new Conversion(Blocks.COBBLESTONE, Blocks.MOSSY_COBBLESTONE.defaultBlockState()),
				new Conversion(Blocks.DEAD_BRAIN_CORAL_BLOCK, Blocks.BRAIN_CORAL_BLOCK.defaultBlockState()),
				new Conversion(Blocks.DEAD_BRAIN_CORAL_FAN, Blocks.BRAIN_CORAL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_BRAIN_CORAL, Blocks.BRAIN_CORAL.defaultBlockState()),
				new Conversion(Blocks.DEAD_BRAIN_CORAL_WALL_FAN, Blocks.BRAIN_CORAL_WALL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_BUBBLE_CORAL_BLOCK, Blocks.BUBBLE_CORAL_BLOCK.defaultBlockState()),
				new Conversion(Blocks.DEAD_BUBBLE_CORAL_FAN, Blocks.BUBBLE_CORAL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_BUBBLE_CORAL, Blocks.BUBBLE_CORAL.defaultBlockState()),
				new Conversion(Blocks.DEAD_BUBBLE_CORAL_WALL_FAN, Blocks.BUBBLE_CORAL_WALL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_BUSH, Blocks.ACACIA_SAPLING.defaultBlockState()),
				new Conversion(Blocks.DEAD_FIRE_CORAL_BLOCK, Blocks.FIRE_CORAL_BLOCK.defaultBlockState()),
				new Conversion(Blocks.DEAD_FIRE_CORAL_FAN, Blocks.FIRE_CORAL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_FIRE_CORAL, Blocks.FIRE_CORAL.defaultBlockState()),
				new Conversion(Blocks.DEAD_FIRE_CORAL_WALL_FAN, Blocks.FIRE_CORAL_WALL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_HORN_CORAL_BLOCK, Blocks.HORN_CORAL_BLOCK.defaultBlockState()),
				new Conversion(Blocks.DEAD_HORN_CORAL_FAN, Blocks.HORN_CORAL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_HORN_CORAL, Blocks.HORN_CORAL.defaultBlockState()),
				new Conversion(Blocks.DEAD_HORN_CORAL_WALL_FAN, Blocks.HORN_CORAL_WALL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_TUBE_CORAL_BLOCK, Blocks.TUBE_CORAL_BLOCK.defaultBlockState()),
				new Conversion(Blocks.DEAD_TUBE_CORAL_FAN, Blocks.TUBE_CORAL_FAN.defaultBlockState()),
				new Conversion(Blocks.DEAD_TUBE_CORAL, Blocks.TUBE_CORAL.defaultBlockState()),
				new Conversion(Blocks.DEAD_TUBE_CORAL_WALL_FAN, Blocks.TUBE_CORAL_WALL_FAN.defaultBlockState()),
				new Conversion(Blocks.DIRT_PATH, Blocks.DIRT.defaultBlockState()),
				new Conversion(Blocks.DIRT, Blocks.GRASS_BLOCK.defaultBlockState()),
				new Conversion(Blocks.INFESTED_STONE_BRICKS, Blocks.INFESTED_MOSSY_STONE_BRICKS.defaultBlockState()),
				new Conversion(Blocks.POTTED_DEAD_BUSH, Blocks.POTTED_ACACIA_SAPLING.defaultBlockState()),
				new Conversion(Blocks.ROOTED_DIRT, Blocks.DIRT.defaultBlockState()),
				new Conversion(SpectrumBlocks.SAG_BUBBLE.get(), SpectrumBlocks.RESONANT_LILY.get().defaultBlockState(), reviveBlackSludgePlant),
				new Conversion(SpectrumBlocks.SAG_LEAF.get(), SpectrumBlocks.RESONANT_LILY.get().defaultBlockState(), reviveBlackSludgePlant),
				new Conversion(SpectrumBlocks.SMALL_SAG_BUBBLE.get(), SpectrumBlocks.RESONANT_LILY.get().defaultBlockState(), reviveBlackSludgePlant),
				new Conversion(Blocks.STONE_BRICKS, Blocks.MOSSY_STONE_BRICKS.defaultBlockState())
		);
	}

	private ResourceLocation idOf(Block block) {
		return BuiltInRegistries.BLOCK.getResourceKey(block)
				.orElseThrow(() -> new IllegalStateException("Unregistered block in NaturesStaffConversion: " + block))
				.location();
	}

	@Override
	public String getName() {
		return "Spectrum NaturesStaffConversions";
	}

}
