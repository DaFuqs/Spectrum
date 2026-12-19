package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.data.*;
import net.neoforged.neoforge.registries.datamaps.builtin.*;

import java.util.concurrent.*;

public class SpectrumDataMapProvider extends DataMapProvider {

	public SpectrumDataMapProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider);
	}

	@Override
	protected void gather(HolderLookup.Provider provider) {
		builder(NeoForgeDataMaps.FURNACE_FUELS)
				.add(SpectrumItems.PURE_ALCOHOL.getKey(), new FurnaceFuel(16000), false)
				.add(SpectrumItems.CHRYSOCOLLA.getKey(), new FurnaceFuel(16000), false)
				.add(SpectrumItems.INCANDESCENT_ESSENCE.getKey(), new FurnaceFuel(2400), false)
				.add(SpectrumItems.PURE_COAL.getKey(), new FurnaceFuel(32000), false)
				.add(itemKey(SpectrumBlocks.PURE_COAL_BLOCK.get()), new FurnaceFuel(320000), false)
				.add(itemKey(SpectrumBlocks.WET_LAVA_SPONGE.get()), new FurnaceFuel(12800), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_LOG.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_WOOD.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_PLANKS.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_STAIRS.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_SLAB.get()), new FurnaceFuel(300), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_FENCE.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_FENCE_GATE.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_DOOR.get()), new FurnaceFuel(400), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_TRAPDOOR.get()), new FurnaceFuel(600), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_BUTTON.get()), new FurnaceFuel(200), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_PRESSURE_PLATE.get()), new FurnaceFuel(600), false);

		builder(NeoForgeDataMaps.COMPOSTABLES)
				.add(SpectrumItems.VEGETAL.getKey(), new Compostable(1.0F), false)
				.add(SpectrumItems.BONE_ASH.getKey(), new Compostable(1.0F), false)
				.add(itemKey(SpectrumBlocks.CLOVER.get()), new Compostable(0.5F), false)
				.add(itemKey(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), new Compostable(0.5F), false)
				.add(SpectrumItems.BLOOD_ORCHID_PETAL.getKey(), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.BLOOD_ORCHID.get()), new Compostable(0.3F), false)
				.add(SpectrumItems.HIBERNATING_JADE_VINE_BULB.getKey(), new Compostable(0.65F), false)
				.add(SpectrumItems.GERMINATED_JADE_VINE_BULB.getKey(), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.VARIA_SPROUT.get()), new Compostable(0.5F), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_SPRIG.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.WEEPING_GALA_LEAVES.get()), new Compostable(0.3F), false)
				.add(SpectrumItems.JADE_VINE_PETALS.getKey(), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.get()), new Compostable(1.0F), false)
				.add(itemKey(SpectrumBlocks.JADE_VINE_PETAL_CARPET.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.JADEITE_LOTUS_BULB.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.JADEITE_LOTUS_FLOWER.get()), new Compostable(0.85F), false)
				.add(SpectrumItems.JADEITE_PETALS.getKey(), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.JADEITE_PETAL_BLOCK.get()), new Compostable(1.0F), false)
				.add(itemKey(SpectrumBlocks.JADEITE_PETAL_CARPET.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.SWEET_PEA.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.APRICOTTI.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.HUMMING_BELL.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.RESONANT_LILY.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.MOSS_BALL.get()), new Compostable(0.5F), false)
				.add(itemKey(SpectrumBlocks.GIANT_MOSS_BALL.get()), new Compostable(1.0F), false)
				.add(SpectrumItems.NIGHTDEW_SPROUT.getKey(), new Compostable(0.65F), false)
				.add(SpectrumItems.NECTARDEW_BURGEON.getKey(), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.get()), new Compostable(0.3F), false)
				.add(SpectrumItems.FISSURE_PLUM.getKey(), new Compostable(0.65F), false)
				.add(SpectrumItems.ALOE_LEAF.getKey(), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.BRISTLE_SPROUTS.get()), new Compostable(0.3F), false)
				.add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey(), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.SNAPPING_IVY.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.SMALL_RED_DRAGONJAG.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.SMALL_YELLOW_DRAGONJAG.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.SMALL_PINK_DRAGONJAG.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.SMALL_PURPLE_DRAGONJAG.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.SMALL_BLACK_DRAGONJAG.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.SLATE_NOXSHROOM.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.EBONY_NOXSHROOM.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.IVORY_NOXSHROOM.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.CHESTNUT_NOXSHROOM.get()), new Compostable(0.65F), false)
				.add(itemKey(SpectrumBlocks.SLATE_NOXCAP_BLOCK.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.SLATE_NOXCAP_GILLS.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.EBONY_NOXCAP_BLOCK.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.EBONY_NOXCAP_GILLS.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.IVORY_NOXCAP_BLOCK.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.IVORY_NOXCAP_GILLS.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.CHESTNUT_NOXCAP_BLOCK.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.CHESTNUT_NOXCAP_GILLS.get()), new Compostable(0.85F), false)
				.add(itemKey(SpectrumBlocks.BLACK_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.BLUE_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.BROWN_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.CYAN_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.GRAY_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.GREEN_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.LIGHT_BLUE_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.LIGHT_GRAY_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.LIME_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.MAGENTA_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.ORANGE_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.PINK_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.PURPLE_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.RED_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.WHITE_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.YELLOW_SAPLING.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.BLACK_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.BLUE_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.BROWN_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.CYAN_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.GRAY_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.GREEN_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.LIGHT_BLUE_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.LIGHT_GRAY_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.LIME_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.MAGENTA_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.ORANGE_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.PINK_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.PURPLE_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.RED_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.WHITE_LEAVES.get()), new Compostable(0.3F), false)
				.add(itemKey(SpectrumBlocks.YELLOW_LEAVES.get()), new Compostable(0.3F), false);

		builder(NeoForgeDataMaps.WAXABLES)
				.add(SpectrumBlocks.HUMMINGSTONE.getKey(),
						new Waxable(SpectrumBlocks.WAXED_HUMMINGSTONE.get()), false);
	}

	private static ResourceKey<Item> itemKey(Block block) {
		return BuiltInRegistries.ITEM.getResourceKey(block.asItem()).orElseThrow();
	}

}
