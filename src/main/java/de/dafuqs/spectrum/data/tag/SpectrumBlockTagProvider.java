package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumBlockTagProvider extends SpectrumTagsProvider<Block> {

	public SpectrumBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:block")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addCommonTags();
		addNeoForgeTags();
		addAdventureZTags();
		addAE2Tags();
		addAnimusTags();
		addAntsTags();
		addCoxinhaUtilitiesTags();
		addCreateTags();
		addCreateDragonsPlusTags();
		addEasyAnvilsTags();
		addMalumTags();
		addMoonlightTags();
		addOriginsTags();
		addSableTags();
		addSpelunkeryTags();
		addSupplementariesTags();
		addTheBumblezoneTags();
	}

	private void addMinecraftTags() {
		addTag(BlockTags.ALL_HANGING_SIGNS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_CEILING_HANGING_SIGNS);
			appender.addTag(SpectrumBlockTags.COLORED_WALL_HANGING_SIGNS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_CEILING_HANGING_SIGNS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_WALL_HANGING_SIGNS);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:weeping_gala_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:weeping_gala_wall_hanging_sign")));
		});
		addTag(BlockTags.ANIMALS_SPAWNABLE_ON, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
		});
		addTag(BlockTags.ANVIL, false, appender -> {
			appender.add(SpectrumBlocks.BEDROCK_ANVIL.getKey());
		});
		addTag(BlockTags.BASE_STONE_OVERWORLD, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
		});
		addTag(BlockTags.BEACON_BASE_BLOCKS, false, appender -> {
			appender.addTag(SpectrumBlockTags.PURE_RESOURCE_BLOCKS);
			appender.addTag(SpectrumBlockTags.POLISHED_GEMSTONE_BLOCKS);
			appender.addTag(SpectrumBlockTags.CHISELED_GEMSTONE_BLOCKS);
			appender.add(SpectrumBlocks.SHIMMERSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.BISMUTH_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_MALACHITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_AZURITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_BLOODSTONE_BLOCK.getKey());
		});
		addTag(BlockTags.BEDS, false, appender -> {
			appender.add(SpectrumBlocks.RESPLENDENT_BED.getKey());
		});
		addTag(BlockTags.BEE_GROWABLES, false, appender -> {
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.getKey());
			appender.add(SpectrumBlocks.ABYSSAL_VINES.getKey());
		});
		addTag(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS, false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS);
			appender.add(SpectrumBlocks.DOWNSTONE.getKey());
		});
		addTag(BlockTags.CAMPFIRES, false, appender -> {
			appender.add(SpectrumBlocks.PRIMORDIAL_CAMPFIRE.getKey());
		});
		addTag(BlockTags.CAULDRONS, false, appender -> {
			appender.add(SpectrumBlocks.MIDNIGHT_SOLUTION_CAULDRON.getKey());
			appender.add(SpectrumBlocks.DRAGONROT_CAULDRON.getKey());
			appender.add(SpectrumBlocks.LIQUID_CRYSTAL_CAULDRON.getKey());
		});
		addTag(BlockTags.CLIMBABLE, false, appender -> {
			appender.add(SpectrumBlocks.JADE_VINE_ROOTS.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_FLOWER.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_STEM.getKey());
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.getKey());
			appender.add(SpectrumBlocks.ABYSSAL_VINES.getKey());
			appender.add(SpectrumBlocks.NIGHTDEW.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_FRONDS.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_FRONDS_PLANT.getKey());
			appender.add(SpectrumBlocks.CYAN_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.CYAN_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.YELLOW_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.YELLOW_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.BLACK_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.BLACK_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.WHITE_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.WHITE_SPIRIT_SALLOW_VINES_PLANT.getKey());
		});
		addTag(BlockTags.COAL_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_COAL_ORE.getKey());
		});
		addTag(BlockTags.COMBINATION_STEP_SOUND_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.JADE_VINE_PETAL_CARPET.getKey());
			appender.add(SpectrumBlocks.JADEITE_PETAL_CARPET.getKey());
			appender.add(SpectrumBlocks.RESPLENDENT_CARPET.getKey());
		});
		addTag(BlockTags.CONVERTABLE_TO_MUD, false, appender -> {
			appender.add(SpectrumBlocks.SLUSH.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
		});
		addTag(BlockTags.COPPER_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_COPPER_ORE.getKey());
		});
		addTag(BlockTags.CROPS, false, appender -> {
			appender.addTag(SpectrumBlockTags.CROPS);
		});
		addTag(BlockTags.CRYSTAL_SOUND_BLOCKS, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_BLOCKS);
			appender.addTag(SpectrumBlockTags.BUDDING_BLOCKS);
			appender.add(SpectrumBlocks.ETHEREAL_PLATFORM.getKey());
		});
		addTag(BlockTags.DEAD_BUSH_MAY_PLACE_ON, false, appender -> {
			appender.addTag(SpectrumBlockTags.GROUNDCOVER);
		});
		addTag(BlockTags.DIAMOND_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_DIAMOND_ORE.getKey());
		});
		addTag(BlockTags.DIRT, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
			appender.addTag(SpectrumBlockTags.GROUNDCOVER);
			appender.add(SpectrumBlocks.ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SLUSH.getKey());
		});
		addTag(BlockTags.DRAGON_IMMUNE, false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS);
			appender.addTag(SpectrumBlockTags.DRAGONBONE_BLOCKS);
			appender.add(SpectrumBlocks.BEDROCK_DUST_BLOCK.getKey());
			appender.add(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.getKey());
			appender.add(SpectrumBlocks.DEEPER_DOWN_PORTAL.getKey());
			appender.add(SpectrumBlocks.DOWNSTONE.getKey());
		});
		addTag(BlockTags.EMERALD_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_EMERALD_ORE.getKey());
		});
		addTag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_TALL_GRASS);
			appender.addTag(SpectrumBlockTags.COLORED_SHORT_GRASS);
		});
		addTag(BlockTags.ENDERMAN_HOLDABLE, false, appender -> {
			appender.add(SpectrumBlocks.RADIATING_ENDER.getKey());
		});
		addTag(BlockTags.FALL_DAMAGE_RESETTING, false, appender -> {
			appender.add(SpectrumBlocks.CAT_IDOL.getKey());
		});
		addTag(BlockTags.FEATURES_CANNOT_REPLACE, false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS);
			appender.add(SpectrumBlocks.DOWNSTONE.getKey());
		});
		addTag(BlockTags.FENCE_GATES, false, appender -> {
			appender.addTag(SpectrumBlockTags.FENCE_GATES);
		});
		addTag(BlockTags.FIRE, false, appender -> {
			appender.add(SpectrumBlocks.PRIMORDIAL_FIRE.getKey());
		});
		addTag(BlockTags.FLOWER_POTS, false, appender -> {
			appender.addTag(SpectrumBlockTags.POTTED_PLANTS);
		});
		addTag(BlockTags.FLOWERS, false, appender -> {
			appender.addTag(SpectrumBlockTags.FLOWERS);
		});
		addTag(BlockTags.FOXES_SPAWNABLE_ON, false, appender -> {
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
		});
		addTag(BlockTags.FROGS_SPAWNABLE_ON, false, appender -> {
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
		});
		addTag(BlockTags.GEODE_INVALID_BLOCKS, false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS);
			appender.add(SpectrumBlocks.DOWNSTONE.getKey());
			appender.add(SpectrumBlocks.DRAGONROT.getKey());
			appender.add(SpectrumBlocks.LIQUID_CRYSTAL.getKey());
			appender.add(SpectrumBlocks.MIDNIGHT_SOLUTION.getKey());
			appender.add(SpectrumBlocks.DRAGONBONE.getKey());
		});
		addTag(BlockTags.GOLD_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_GOLD_ORE.getKey());
		});
		addTag(tag("minecraft:grass_blocks"), false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
		});
		addTag(BlockTags.GUARDED_BY_PIGLINS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_gold_head")));
			appender.add(SpectrumBlocks.SMALL_GOLD_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_GOLD_BUD.getKey());
			appender.add(SpectrumBlocks.GOLD_CLUSTER.getKey());
			appender.add(SpectrumBlocks.PURE_GOLD_BLOCK.getKey());
			appender.add(SpectrumBlocks.GLISTERING_MELON.getKey());
			appender.add(SpectrumBlocks.GLISTERING_SHOOTING_STAR.getKey());
		});
		addTag(BlockTags.IMPERMEABLE, false, appender -> {
			appender.addTag(SpectrumBlockTags.HUMMINGSTONES);
			appender.add(SpectrumBlocks.ENDER_GLASS.getKey());
			appender.add(SpectrumBlocks.TOPAZ_GLASS.getKey());
			appender.add(SpectrumBlocks.AMETHYST_GLASS.getKey());
			appender.add(SpectrumBlocks.CITRINE_GLASS.getKey());
			appender.add(SpectrumBlocks.ONYX_GLASS.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_GLASS.getKey());
			appender.add(SpectrumBlocks.RADIANT_GLASS.getKey());
			appender.add(SpectrumBlocks.SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.TINTED_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.RADIANT_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.TOPAZ_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.AMETHYST_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.CITRINE_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.ONYX_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_GLASS.getKey());
			appender.add(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getKey());
			appender.add(SpectrumBlocks.INVISIBLE_WALL.getKey());
		});
		addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, false, appender -> {
			appender.addTag(tag("c:needs_netherite_tool"));
		});
		addTag(BlockTags.INCORRECT_FOR_GOLD_TOOL, false, appender -> {
			appender.addTag(tag("c:needs_netherite_tool"));
		});
		addTag(BlockTags.INCORRECT_FOR_IRON_TOOL, false, appender -> {
			appender.addTag(tag("c:needs_netherite_tool"));
		});
		addTag(BlockTags.INCORRECT_FOR_STONE_TOOL, false, appender -> {
			appender.addTag(tag("c:needs_netherite_tool"));
		});
		addTag(BlockTags.INCORRECT_FOR_WOODEN_TOOL, false, appender -> {
			appender.addTag(tag("c:needs_netherite_tool"));
		});
		addTag(BlockTags.INSIDE_STEP_SOUND_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_TOPAZ_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_CITRINE_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_ONYX_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_MOONSTONE_BUD.getKey());
		});
		addTag(BlockTags.INVALID_SPAWN_INSIDE, false, appender -> {
			appender.add(SpectrumBlocks.DEEPER_DOWN_PORTAL.getKey());
		});
		addTag(BlockTags.IRON_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_IRON_ORE.getKey());
		});
		addTag(BlockTags.LAPIS_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_LAPIS_ORE.getKey());
		});
		addTag(BlockTags.LEAVES, false, appender -> {
			appender.addTag(SpectrumBlockTags.LEAVES);
		});
		addTag(BlockTags.LOGS_THAT_BURN, false, appender -> {
			appender.addTag(SpectrumBlockTags.FUEL_LOGS);
		});
		addTag(BlockTags.LUSH_GROUND_REPLACEABLE, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
		});
		addTag(BlockTags.MAINTAINS_FARMLAND, false, appender -> {
			appender.add(SpectrumBlocks.GLISTERING_MELON_STEM.getKey());
			appender.add(SpectrumBlocks.ATTACHED_GLISTERING_MELON_STEM.getKey());
			appender.add(SpectrumBlocks.AMARANTH.getKey());
		});
		addTag(BlockTags.MINEABLE_WITH_AXE, false, appender -> {
			appender.addTag(SpectrumBlockTags.SPIRIT_SALLOW_WOOD);
			appender.addTag(SpectrumBlockTags.COLORED_SPORE_BLOSSOMS);
			appender.addTag(SpectrumBlockTags.DETECTORS);
			appender.addTag(SpectrumBlockTags.NOXWOOD);
			appender.addTag(SpectrumBlockTags.JADEITE);
			appender.addTag(SpectrumBlockTags.NEPHRITE);
			appender.addTag(SpectrumBlockTags.WOODY_PLANTS);
			appender.add(SpectrumBlocks.FADING.getKey());
			appender.add(SpectrumBlocks.HEARTBOUND_CHEST.getKey());
			appender.add(SpectrumBlocks.GLISTERING_MELON.getKey());
			appender.add(SpectrumBlocks.FOUR_LEAF_CLOVER.getKey());
			appender.add(SpectrumBlocks.QUITOXIC_REEDS.getKey());
			appender.add(SpectrumBlocks.MERMAIDS_BRUSH.getKey());
			appender.add(SpectrumBlocks.RESONANT_LILY.getKey());
			appender.add(SpectrumBlocks.CLOVER.getKey());
			appender.add(SpectrumBlocks.GLISTERING_MELON_STEM.getKey());
			appender.add(SpectrumBlocks.ATTACHED_GLISTERING_MELON_STEM.getKey());
			appender.add(SpectrumBlocks.BOTTOMLESS_BUNDLE.getKey());
			appender.add(SpectrumBlocks.AMARANTH.getKey());
			appender.add(SpectrumBlocks.AMARANTH_BUSHEL.getKey());
			appender.add(SpectrumBlocks.TITRATION_BARREL.getKey());
			appender.add(SpectrumBlocks.PRIMORDIAL_CAMPFIRE.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_LANTERN.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_LAMP.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_AMPHORA.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_BARREL.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_PILLAR.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_LIGHT.getKey());
		});
		addTag(BlockTags.MINEABLE_WITH_HOE, false, appender -> {
			appender.addTag(SpectrumBlockTags.JADE_VINE);
			appender.addTag(SpectrumBlockTags.COLORED_LEAVES);
			appender.addTag(SpectrumBlockTags.SPIRIT_SALLOW_VINES);
			appender.addTag(SpectrumBlockTags.DRAGONJAGS);
			appender.addTag(SpectrumBlockTags.JADEITE);
			appender.add(SpectrumBlocks.FADING.getKey());
			appender.add(SpectrumBlocks.LAVA_SPONGE.getKey());
			appender.add(SpectrumBlocks.WET_LAVA_SPONGE.getKey());
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.getKey());
			appender.add(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.getKey());
			appender.add(SpectrumBlocks.JADE_VINE_PETAL_CARPET.getKey());
			appender.add(SpectrumBlocks.ALOE.getKey());
			appender.add(SpectrumBlocks.SNAPPING_IVY.getKey());
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.getKey());
			appender.add(SpectrumBlocks.JADEITE_PETAL_BLOCK.getKey());
			appender.add(SpectrumBlocks.JADEITE_PETAL_CARPET.getKey());
			appender.add(SpectrumBlocks.VEGETAL_BLOCK.getKey());
			appender.add(SpectrumBlocks.RESPLENDENT_CUSHION.getKey());
			appender.add(SpectrumBlocks.RESPLENDENT_CARPET.getKey());
			appender.add(SpectrumBlocks.RESPLENDENT_BLOCK.getKey());
		});
		addTag(BlockTags.MINEABLE_WITH_PICKAXE, false, appender -> {
			appender.addTag(SpectrumBlockTags.ORES);
			appender.addTag(SpectrumBlockTags.POLISHED_GEMSTONE_BLOCKS);
			appender.addTag(SpectrumBlockTags.CHISELED_GEMSTONE_BLOCKS);
			appender.addTag(SpectrumBlockTags.GEMSTONE_PILLARS);
			appender.addTag(SpectrumBlockTags.UPGRADES);
			appender.addTag(SpectrumBlockTags.SHIMMERSTONE_LIGHTS);
			appender.addTag(SpectrumBlockTags.COLORED_BLOCKS);
			appender.addTag(SpectrumBlockTags.COLORED_LAMPS);
			appender.addTag(SpectrumBlockTags.PYLONS);
			appender.addTag(SpectrumBlockTags.GEMSTONE_CHIMES);
			appender.addTag(SpectrumBlockTags.PEDESTALS);
			appender.addTag(SpectrumBlockTags.FUSION_SHRINES);
			appender.addTag(SpectrumBlockTags.ITEM_BOWLS);
			appender.addTag(SpectrumBlockTags.SHOOTING_STARS);
			appender.addTag(SpectrumBlockTags.IDOLS);
			appender.addTag(SpectrumBlockTags.GLOWBLOCKS);
			appender.addTag(SpectrumBlockTags.GEMSTONE_LIGHTS);
			appender.addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_CLUSTERS);
			appender.addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_BUDS);
			appender.addTag(SpectrumBlockTags.SEMI_PERMEABLE_GLASS);
			appender.addTag(SpectrumBlockTags.GEMSTONE_GLASS);
			appender.addTag(SpectrumBlockTags.GEMSTONE_GLASS_PANES);
			appender.addTag(SpectrumBlockTags.PURE_RESOURCE_BLOCKS);
			appender.addTag(SpectrumBlockTags.BLACKSLAGS);
			appender.addTag(SpectrumBlockTags.CALCITES);
			appender.addTag(SpectrumBlockTags.BASALTS);
			appender.addTag(SpectrumBlockTags.DECAY);
			appender.addTag(SpectrumBlockTags.CITRINE_BUDS);
			appender.addTag(SpectrumBlockTags.SHALE_CLAYS);
			appender.addTag(SpectrumBlockTags.DRAGONBONE_BLOCKS);
			appender.addTag(SpectrumBlockTags.PYRITE);
			appender.addTag(SpectrumBlockTags.ALLOY_FORGES);
			appender.addTag(SpectrumBlockTags.BASAL_MARBLES);
			appender.add(SpectrumBlocks.PRIMORDIAL_BRAZIER.getKey());
			appender.add(SpectrumBlocks.THREAT_CONFLUX.getKey());
			appender.add(SpectrumBlocks.PARAMETRIC_MINING_DEVICE.getKey());
			appender.add(SpectrumBlocks.TWILL.getKey());
			appender.add(SpectrumBlocks.BRIGHT_TWILL.getKey());
			appender.add(SpectrumBlocks.JADE_TWILL.getKey());
			appender.add(SpectrumBlocks.VANTACLAST.getKey());
			appender.add(SpectrumBlocks.DAYDREAMER.getKey());
			appender.add(SpectrumBlocks.TINTING_STATION.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CLUSTER.getKey());
			appender.add(SpectrumBlocks.CITRINE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.ONYX_CLUSTER.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
			appender.add(SpectrumBlocks.ASHEN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.SAWBLADE_GRASS.getKey());
			appender.add(SpectrumBlocks.DRAGONBONE.getKey());
			appender.add(SpectrumBlocks.CRACKED_DRAGONBONE.getKey());
			appender.add(SpectrumBlocks.PYRITE_RIPPER.getKey());
			appender.add(SpectrumBlocks.ROCK_CRYSTAL.getKey());
			appender.add(SpectrumBlocks.CITRINE_BLOCK.getKey());
			appender.add(SpectrumBlocks.BUDDING_CITRINE.getKey());
			appender.addTag(SpectrumBlockTags.TOPAZ_BUDS);
			appender.add(SpectrumBlocks.TOPAZ_BLOCK.getKey());
			appender.add(SpectrumBlocks.BUDDING_TOPAZ.getKey());
			appender.addTag(SpectrumBlockTags.ONYX_BUDS);
			appender.add(SpectrumBlocks.ONYX_BLOCK.getKey());
			appender.add(SpectrumBlocks.BUDDING_ONYX.getKey());
			appender.addTag(SpectrumBlockTags.HUMMINGSTONES);
			appender.addTag(SpectrumBlockTags.MOONSTONE_BUDS);
			appender.add(SpectrumBlocks.MOONSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.BUDDING_MOONSTONE.getKey());
			appender.add(SpectrumBlocks.CINDERHEARTH.getKey());
			appender.add(SpectrumBlocks.CRYSTALLARIEUM.getKey());
			appender.add(SpectrumBlocks.COLOR_PICKER.getKey());
			appender.add(SpectrumBlocks.VINTAGE_COLOR_PICKER.getKey());
			appender.add(SpectrumBlocks.CRYSTAL_APOTHECARY.getKey());
			appender.add(SpectrumBlocks.POTION_WORKSHOP.getKey());
			appender.add(SpectrumBlocks.SPIRIT_INSTILLER.getKey());
			appender.add(SpectrumBlocks.MEMORY.getKey());
			appender.add(SpectrumBlocks.ENDER_GLASS.getKey());
			appender.add(SpectrumBlocks.OMINOUS_SAPLING.getKey());
			appender.add(SpectrumBlocks.FROSTBITE_CRYSTAL.getKey());
			appender.add(SpectrumBlocks.BLAZING_CRYSTAL.getKey());
			appender.add(SpectrumBlocks.PARTICLE_SPAWNER.getKey());
			appender.add(SpectrumBlocks.COMPACTING_CHEST.getKey());
			appender.add(SpectrumBlocks.HEARTBOUND_CHEST.getKey());
			appender.add(SpectrumBlocks.FABRICATION_CHEST.getKey());
			appender.add(SpectrumBlocks.ENDER_DROPPER.getKey());
			appender.add(SpectrumBlocks.ENDER_HOPPER.getKey());
			appender.add(SpectrumBlocks.RADIATING_ENDER.getKey());
			appender.add(SpectrumBlocks.SHIMMERSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.RAW_AZURITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_AZURITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.STRATINE_FLOATBLOCK.getKey());
			appender.add(SpectrumBlocks.PALTAERIA_FLOATBLOCK.getKey());
			appender.add(SpectrumBlocks.HOVER_BLOCK.getKey());
			appender.add(SpectrumBlocks.RADIANT_GLASS.getKey());
			appender.add(SpectrumBlocks.RADIANT_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.ITEM_ROUNDEL.getKey());
			appender.add(SpectrumBlocks.PRESENT.getKey());
			appender.add(SpectrumBlocks.BISMUTH_BLOCK.getKey());
			appender.add(SpectrumBlocks.RAW_MALACHITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_MALACHITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.RAW_BLOODSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_BLOODSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.ENCHANTER.getKey());
			appender.add(SpectrumBlocks.BEDROCK_DUST_BLOCK.getKey());
			appender.add(SpectrumBlocks.REDSTONE_TIMER.getKey());
			appender.add(SpectrumBlocks.REDSTONE_CALCULATOR.getKey());
			appender.add(SpectrumBlocks.REDSTONE_TRANSCEIVER.getKey());
			appender.add(SpectrumBlocks.BLOCK_PLACER.getKey());
			appender.add(SpectrumBlocks.BLOCK_DETECTOR.getKey());
			appender.add(SpectrumBlocks.BLOCK_BREAKER.getKey());
			appender.add(SpectrumBlocks.BLACK_HOLE_CHEST.getKey());
			appender.add(SpectrumBlocks.ETHEREAL_PLATFORM.getKey());
			appender.add(SpectrumBlocks.UNIVERSE_SPYHOLE.getKey());
			appender.add(SpectrumBlocks.DECAY_AWAY.getKey());
			appender.add(SpectrumBlocks.STUCK_STORM_STONE.getKey());
			appender.add(SpectrumBlocks.NEOLITH_BLOCK.getKey());
			appender.add(SpectrumBlocks.BISMUTH_BRICKS.getKey());
			appender.add(SpectrumBlocks.TOPAZ_BRICKS.getKey());
			appender.add(SpectrumBlocks.AMETHYST_BRICKS.getKey());
			appender.add(SpectrumBlocks.CITRINE_BRICKS.getKey());
			appender.add(SpectrumBlocks.ONYX_BRICKS.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_BRICKS.getKey());
			appender.add(SpectrumBlocks.MIXED_GEMSTONE_BRICKS.getKey());
			appender.add(SpectrumBlocks.AZURITE_BRICKS.getKey());
			appender.add(SpectrumBlocks.MALACHITE_BRICKS.getKey());
			appender.add(SpectrumBlocks.BLOODSTONE_BRICKS.getKey());
			appender.add(SpectrumBlocks.MIXED_REFINED_CRYSTAL_BRICKS.getKey());
		});
		addTag(BlockTags.MINEABLE_WITH_SHOVEL, false, appender -> {
			appender.addTag(SpectrumBlockTags.DEEP_SOILS);
			appender.addTag(SpectrumBlockTags.GEMSTONE_POWDER_BLOCKS);
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
			appender.add(SpectrumBlocks.REDSTONE_SAND.getKey());
			appender.add(SpectrumBlocks.SACRED_SOIL.getKey());
			appender.add(SpectrumBlocks.ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.STARDUST_BLOCK.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ASH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_BLACK_SLUDGE.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
		});
		addTag(BlockTags.MOOSHROOMS_SPAWNABLE_ON, false, appender -> {
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
		});
		addTag(BlockTags.MOSS_REPLACEABLE, false, appender -> {
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.ROTTEN_GROUND.getKey());
		});
		addTag(BlockTags.MUSHROOM_GROW_BLOCK, false, appender -> {
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
		});
		addTag(BlockTags.NEEDS_DIAMOND_TOOL, false, appender -> {
			appender.add(SpectrumBlocks.STRATINE_ORE.getKey());
			appender.add(SpectrumBlocks.PALTAERIA_ORE.getKey());
			appender.addTag(SpectrumBlockTags.AZURITE_ORES);
			appender.addTag(SpectrumBlockTags.BASAL_MARBLES);
		});
		addTag(BlockTags.NEEDS_IRON_TOOL, false, appender -> {
			appender.add(SpectrumBlocks.NEOLITH_BLOCK.getKey());
		});
		addTag(BlockTags.NEEDS_STONE_TOOL, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_ORES);
			appender.addTag(SpectrumBlockTags.SHIMMERSTONE_ORES);
		});
		addTag(BlockTags.NYLIUM, false, appender -> {
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
		});
		addTag(BlockTags.PLANKS, false, appender -> {
			appender.addTag(SpectrumBlockTags.PLANKS);
		});
		addTag(BlockTags.PORTALS, false, appender -> {
			appender.add(SpectrumBlocks.DEEPER_DOWN_PORTAL.getKey());
		});
		addTag(BlockTags.REDSTONE_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_REDSTONE_ORE.getKey());
		});
		addTag(BlockTags.REPLACEABLE, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_TALL_GRASS);
			appender.addTag(SpectrumBlockTags.COLORED_SHORT_GRASS);
			appender.add(SpectrumBlocks.STUCK_STORM_STONE.getKey());
			appender.add(SpectrumBlocks.QUITOXIC_REEDS.getKey());
			appender.add(SpectrumBlocks.MERMAIDS_BRUSH.getKey());
			appender.add(SpectrumBlocks.BRISTLE_SPROUTS.getKey());
			appender.add(SpectrumBlocks.PERSISTENT_LIGHT.getKey());
			appender.add(SpectrumBlocks.LIQUID_CRYSTAL.getKey());
			appender.add(SpectrumBlocks.DRAGONROT.getKey());
			appender.add(SpectrumBlocks.MIDNIGHT_SOLUTION.getKey());
		});
		addTag(BlockTags.REPLACEABLE_BY_TREES, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_TALL_GRASS);
			appender.addTag(SpectrumBlockTags.COLORED_SHORT_GRASS);
			appender.add(SpectrumBlocks.BRISTLE_SPROUTS.getKey());
			appender.add(SpectrumBlocks.PERSISTENT_LIGHT.getKey());
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.getKey());
			appender.add(SpectrumBlocks.LIQUID_CRYSTAL.getKey());
		});
		addTag(BlockTags.SAPLINGS, false, appender -> {
			appender.addTag(SpectrumBlockTags.SAPLINGS);
		});
		addTag(BlockTags.SIGNS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_STANDING_SIGNS);
			appender.addTag(SpectrumBlockTags.COLORED_WALL_SIGNS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_STANDING_SIGNS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_WALL_SIGNS);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:weeping_gala_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:weeping_gala_wall_sign")));
		});
		addTag(BlockTags.SLABS, false, appender -> {
			appender.addTag(SpectrumBlockTags.SLABS);
		});
		addTag(BlockTags.SMALL_FLOWERS, false, appender -> {
			appender.add(SpectrumBlocks.RESONANT_LILY.getKey());
			appender.add(SpectrumBlocks.AMARANTH_BUSHEL.getKey());
			appender.add(SpectrumBlocks.BLOOD_ORCHID.getKey());
			appender.add(SpectrumBlocks.DOOMBLOOM.getKey());
			appender.add(SpectrumBlocks.SWEET_PEA.getKey());
			appender.add(SpectrumBlocks.APRICOTTI.getKey());
			appender.add(SpectrumBlocks.HUMMING_BELL.getKey());
		});
		addTag(BlockTags.SNIFFER_DIGGABLE_BLOCK, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
		});
		addTag(BlockTags.SNIFFER_EGG_HATCH_BOOST, false, appender -> {
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
		});
		addTag(BlockTags.SNOW, false, appender -> {
			appender.addTag(SpectrumBlockTags.ASH);
		});
		addTag(BlockTags.SNOW_LAYER_CANNOT_SURVIVE_ON, false, appender -> {
			appender.addTag(SpectrumBlockTags.DECAY);
		});
		addTag(BlockTags.STAIRS, false, appender -> {
			appender.addTag(SpectrumBlockTags.STAIRS);
		});
		addTag(BlockTags.STONE_BUTTONS, false, appender -> {
			appender.addTag(SpectrumBlockTags.STONE_BUTTONS);
		});
		addTag(BlockTags.STRIDER_WARM_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.BLAZING_CRYSTAL.getKey());
		});
		addTag(tag("minecraft:substrate_overworld"), false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
		});
		addTag(tag("minecraft:supports_big_dripleaf"), false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
		});
		addTag(BlockTags.SWORD_EFFICIENT, false, appender -> {
			appender.addTag(SpectrumBlockTags.NOXSHROOMS);
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_STEM.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_FLOWER.getKey());
			appender.add(SpectrumBlocks.ABYSSAL_VINES.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_FRONDS.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_FRONDS_PLANT.getKey());
		});
		addTag(BlockTags.VALID_SPAWN, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
		});
		addTag(BlockTags.WALL_POST_OVERRIDE, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_PRESSURE_PLATES);
			appender.add(SpectrumBlocks.PRIMORDIAL_TORCH.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_LANTERN.getKey());
		});
		addTag(BlockTags.WALLS, false, appender -> {
			appender.addTag(SpectrumBlockTags.WALLS);
		});
		addTag(BlockTags.WITHER_IMMUNE, false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS);
			appender.addTag(SpectrumBlockTags.DRAGONBONE_BLOCKS);
			appender.add(SpectrumBlocks.BEDROCK_DUST_BLOCK.getKey());
			appender.add(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.getKey());
			appender.add(SpectrumBlocks.DEEPER_DOWN_PORTAL.getKey());
			appender.add(SpectrumBlocks.DOWNSTONE.getKey());
		});
		addTag(BlockTags.WOLVES_SPAWNABLE_ON, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS);
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
		});
		addTag(BlockTags.WOODEN_BUTTONS, false, appender -> {
			appender.addTag(SpectrumBlockTags.WOODEN_BUTTONS);
		});
		addTag(BlockTags.WOODEN_DOORS, false, appender -> {
			appender.addTag(SpectrumBlockTags.WOODEN_DOORS);
		});
		addTag(BlockTags.WOODEN_FENCES, false, appender -> {
			appender.addTag(SpectrumBlockTags.WOODEN_FENCES);
		});
		addTag(BlockTags.WOODEN_PRESSURE_PLATES, false, appender -> {
			appender.addTag(SpectrumBlockTags.WOODEN_PRESSURE_PLATES);
		});
		addTag(BlockTags.WOODEN_SLABS, false, appender -> {
			appender.addTag(SpectrumBlockTags.WOODEN_SLABS);
		});
		addTag(BlockTags.WOODEN_STAIRS, false, appender -> {
			appender.addTag(SpectrumBlockTags.WOODEN_STAIRS);
		});
		addTag(BlockTags.WOODEN_TRAPDOORS, false, appender -> {
			appender.addTag(SpectrumBlockTags.WOODEN_TRAPDOORS);
		});
	}




	private void addSpectrumTags() {
		addTag(SpectrumBlockTags.ALLOY_FORGES, false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("alloy_forgery:polished_basalt_forge_controller")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("alloy_forgery:polished_calcite_forge_controller")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("alloy_forgery:polished_blackslag_forge_controller")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("alloy_forgery:polished_shale_clay_forge_controller")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("alloy_forgery:pyrite_forge_controller")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("alloy_forgery:polished_bone_ash_forge_controller")));
		});
		addTag(SpectrumBlockTags.ALOE_CONVERTED, false, appender -> {
			appender.add(SpectrumBlocks.BLACK_MATERIA.getKey());
		});
		addTag(SpectrumBlockTags.ALOE_PLANTABLE, false, appender -> {
			appender.addTag(BlockTags.SAND);
			appender.addTag(BlockTags.BASE_STONE_OVERWORLD);
			appender.addTag(SpectrumBlockTags.ALOE_CONVERTED);
			appender.addTag(SpectrumBlockTags.BASE_STONE_DEEPER_DOWN);
			appender.add(SpectrumBlocks.ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.SAWBLADE_GRASS.getKey());
			appender.add(SpectrumBlocks.ASHEN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.ROCK_CRYSTAL.getKey());
		});
		addTag(SpectrumBlockTags.AMETHYST_BUDS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SMALL_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MEDIUM_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.LARGE_AMETHYST_BUD).orElseThrow());
		});
		addTag(SpectrumBlockTags.AMETHYST_ORES, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_AMETHYST_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_AMETHYST_ORE.getKey());
		});
		addTag(SpectrumBlockTags.ANIMALS_SPAWNABLE_ON_ADDITIONS, false, appender -> {
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
		});
		addTag(SpectrumBlockTags.ASH, false, appender -> {
			appender.add(SpectrumBlocks.ASH.getKey());
			appender.add(SpectrumBlocks.ASH_PILE.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ASH.getKey());
		});
		addTag(SpectrumBlockTags.AZURITE_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_AZURITE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_AZURITE_BUD.getKey());
			appender.add(SpectrumBlocks.AZURITE_CLUSTER.getKey());
		});
		addTag(SpectrumBlockTags.AZURITE_ORES, false, appender -> {
			appender.add(SpectrumBlocks.AZURITE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_AZURITE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_AZURITE_ORE.getKey());
		});
		addTag(SpectrumBlockTags.BASAL_MARBLES, false, appender -> {
			appender.add(SpectrumBlocks.BASAL_MARBLE.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_SLAB.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASAL_MARBLE.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASAL_MARBLE_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASAL_MARBLE_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASAL_MARBLE_WALL.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_PILLAR.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_TILES.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_BRICKS.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.LONGING_CHIMERA.getKey());
		});
		addTag(SpectrumBlockTags.BASALTS, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_BASALT_BUTTON.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_PRESSURE_PLATE.getKey());
			appender.add(SpectrumBlocks.BASALT_TILES.getKey());
			appender.add(SpectrumBlocks.BASALT_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASALT_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.BASALT_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.CRACKED_BASALT_BRICKS.getKey());
			appender.add(SpectrumBlocks.CRACKED_BASALT_TILES.getKey());
			appender.add(SpectrumBlocks.SMOOTH_BASALT_SLAB.getKey());
			appender.add(SpectrumBlocks.SMOOTH_BASALT_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_PILLAR.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_CREST.getKey());
			appender.add(SpectrumBlocks.CHISELED_POLISHED_BASALT.getKey());
			appender.add(SpectrumBlocks.NOTCHED_POLISHED_BASALT.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICKS.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.AMETHYST_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.CITRINE_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.ONYX_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.ONYX_ENGRAVED_BASALT.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_ENGRAVED_BASALT.getKey());
			appender.add(SpectrumBlocks.WHITE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.GRAY_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BLACK_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BROWN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.RED_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.ORANGE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.YELLOW_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIME_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.GREEN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.CYAN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BLUE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.PURPLE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.PINK_SYMBOLIC_BASALT.getKey());
		});
		addTag(SpectrumBlockTags.BASE_STONE_DEEPER_DOWN, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.STONE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.DEEPSLATE).orElseThrow());
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
		});
		addTag(SpectrumBlockTags.BASIC_PEDESTALS, false, appender -> {
			appender.add(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.getKey());
			appender.add(SpectrumBlocks.PEDESTAL_BASIC_AMETHYST.getKey());
			appender.add(SpectrumBlocks.PEDESTAL_BASIC_CITRINE.getKey());
		});
		addTag(SpectrumBlockTags.BISMUTH_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_BISMUTH_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_BISMUTH_BUD.getKey());
			appender.add(SpectrumBlocks.BISMUTH_CLUSTER.getKey());
		});
		addTag(SpectrumBlockTags.BISMUTH_CONSUMABLE, false, appender -> {
			appender.addTag(BlockTags.BEACON_BASE_BLOCKS);
			appender.remove(SpectrumBlocks.BISMUTH_BLOCK.getKey());
		});
		addTag(SpectrumBlockTags.BLACK_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_black_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_black_wood")));
		});
		addTag(SpectrumBlockTags.BLACK_SLUDGE_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.BLACK_MATERIA.getKey());
		});
		addTag(SpectrumBlockTags.BLACKSLAG_ORE_REPLACEABLES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
		});
		addTag(SpectrumBlockTags.BLACKSLAG_ORES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG_COAL_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_COPPER_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_IRON_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_GOLD_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_DIAMOND_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_REDSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_LAPIS_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_EMERALD_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_AMETHYST_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_CITRINE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TOPAZ_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_ONYX_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_MOONSTONE_ORE.getKey());
		});
		addTag(SpectrumBlockTags.BLACKSLAGS, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_STAIRS.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_SLAB.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_WALL.getKey());
			appender.add(SpectrumBlocks.COBBLED_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.COBBLED_BLACKSLAG_STAIRS.getKey());
			appender.add(SpectrumBlocks.COBBLED_BLACKSLAG_SLAB.getKey());
			appender.add(SpectrumBlocks.COBBLED_BLACKSLAG_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_WALL.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TILES.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.CRACKED_BLACKSLAG_TILES.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_BRICKS.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.CRACKED_BLACKSLAG_BRICKS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_PILLAR.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_PRESSURE_PLATE.getKey());
			appender.add(SpectrumBlocks.CHISELED_POLISHED_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.ANCIENT_CHISELED_POLISHED_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.INFESTED_BLACKSLAG.getKey());
		});
		addTag(SpectrumBlockTags.BLUE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_blue_wood")));
		});
		addTag(SpectrumBlockTags.BROWN_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_brown_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_brown_wood")));
		});
		addTag(SpectrumBlockTags.BUDDING_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BUDDING_AMETHYST).orElseThrow());
			appender.add(SpectrumBlocks.BUDDING_CITRINE.getKey());
			appender.add(SpectrumBlocks.BUDDING_ONYX.getKey());
			appender.add(SpectrumBlocks.BUDDING_MOONSTONE.getKey());
			appender.add(SpectrumBlocks.BUDDING_TOPAZ.getKey());
		});
		addTag(SpectrumBlockTags.BUILDING_STAFFS_BLACKLISTED, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.COMPOSTER).orElseThrow());
			appender.addTag(BlockTags.CAULDRONS);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CAKE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BEEHIVE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BREWING_STAND).orElseThrow());
			appender.addTag(SpectrumBlockTags.DECAY);
			appender.add(SpectrumBlocks.DECAY_AWAY.getKey());
			appender.addTag(BlockTags.SLABS);
		});
		addTag(SpectrumBlockTags.CALCITES, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_CALCITE_BUTTON.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_PRESSURE_PLATE.getKey());
			appender.add(SpectrumBlocks.CALCITE_TILES.getKey());
			appender.add(SpectrumBlocks.CALCITE_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.CALCITE_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.CALCITE_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.CRACKED_CALCITE_BRICKS.getKey());
			appender.add(SpectrumBlocks.CRACKED_CALCITE_TILES.getKey());
			appender.add(SpectrumBlocks.CALCITE_SLAB.getKey());
			appender.add(SpectrumBlocks.CALCITE_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_PILLAR.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_CREST.getKey());
			appender.add(SpectrumBlocks.CHISELED_POLISHED_CALCITE.getKey());
			appender.add(SpectrumBlocks.NOTCHED_POLISHED_CALCITE.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_STAIRS.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICKS.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.AMETHYST_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.CITRINE_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.ONYX_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_ENGRAVED_CALCITE.getKey());
			appender.add(SpectrumBlocks.WHITE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.GRAY_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BLACK_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BROWN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.RED_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.ORANGE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.YELLOW_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIME_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.GREEN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.CYAN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BLUE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.PURPLE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.PINK_SYMBOLIC_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.CHESTNUT_NOXCAP_STEMS, false, appender -> {
			appender.add(SpectrumBlocks.CHESTNUT_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXCAP_HYPHAE.getKey());
			appender.add(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_HYPHAE.getKey());
		});
		addTag(SpectrumBlockTags.CHISELED_GEMSTONE_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.CHISELED_AMETHYST.getKey());
			appender.add(SpectrumBlocks.CHISELED_CITRINE.getKey());
			appender.add(SpectrumBlocks.CHISELED_ONYX.getKey());
			appender.add(SpectrumBlocks.CHISELED_MOONSTONE.getKey());
			appender.add(SpectrumBlocks.CHISELED_TOPAZ.getKey());
		});
		addTag(SpectrumBlockTags.CITRINE_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_CITRINE_BUD.getKey());
			appender.add(SpectrumBlocks.MEDIUM_CITRINE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_CITRINE_BUD.getKey());
		});
		addTag(SpectrumBlockTags.CITRINE_ORES, false, appender -> {
			appender.add(SpectrumBlocks.CITRINE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_CITRINE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_CITRINE_ORE.getKey());
		});
		addTag(SpectrumBlockTags.COLOR_PICKERS, false, appender -> {
			appender.add(SpectrumBlocks.COLOR_PICKER.getKey());
			appender.add(SpectrumBlocks.VINTAGE_COLOR_PICKER.getKey());
		});
		addTag(SpectrumBlockTags.COLORED_BLOCKS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_block")));
		});
		addTag(SpectrumBlockTags.COLORED_BUTTONS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_button")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_button")));
		});
		addTag(SpectrumBlockTags.COLORED_CEILING_HANGING_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_hanging_sign")));
		});
		addTag(SpectrumBlockTags.COLORED_DOORS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_door")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_door")));
		});
		addTag(SpectrumBlockTags.COLORED_FENCE_GATES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_fence_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_fence_gate")));
		});
		addTag(SpectrumBlockTags.COLORED_FENCES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_fence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_fence")));
		});
		addTag(SpectrumBlockTags.COLORED_GRASS_BLOCKS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_grass_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_grass_block")));
		});
		addTag(SpectrumBlockTags.COLORED_LAMPS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_lamp")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_lamp")));
		});
		addTag(SpectrumBlockTags.COLORED_LEAVES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_leaves")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_leaves")));
		});
		addTag(SpectrumBlockTags.COLORED_LOGS, false, appender -> {
			appender.addTag(SpectrumBlockTags.BLACK_LOGS);
			appender.addTag(SpectrumBlockTags.BLUE_LOGS);
			appender.addTag(SpectrumBlockTags.BROWN_LOGS);
			appender.addTag(SpectrumBlockTags.CYAN_LOGS);
			appender.addTag(SpectrumBlockTags.GRAY_LOGS);
			appender.addTag(SpectrumBlockTags.GREEN_LOGS);
			appender.addTag(SpectrumBlockTags.LIGHT_BLUE_LOGS);
			appender.addTag(SpectrumBlockTags.LIGHT_GRAY_LOGS);
			appender.addTag(SpectrumBlockTags.LIME_LOGS);
			appender.addTag(SpectrumBlockTags.MAGENTA_LOGS);
			appender.addTag(SpectrumBlockTags.ORANGE_LOGS);
			appender.addTag(SpectrumBlockTags.PINK_LOGS);
			appender.addTag(SpectrumBlockTags.PURPLE_LOGS);
			appender.addTag(SpectrumBlockTags.RED_LOGS);
			appender.addTag(SpectrumBlockTags.WHITE_LOGS);
			appender.addTag(SpectrumBlockTags.YELLOW_LOGS);
		});
		addTag(SpectrumBlockTags.COLORED_PLANKS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_planks")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_planks")));
		});
		addTag(SpectrumBlockTags.COLORED_PRESERVATION_STONE, false, appender -> {
			appender.add(SpectrumBlocks.BLACK_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.BLUE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.BROWN_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.CYAN_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.GRAY_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.GREEN_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.LIME_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.MAGENTA_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.ORANGE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.PINK_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.PURPLE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.RED_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.WHITE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.YELLOW_CHISELED_PRESERVATION_STONE.getKey());
		});
		addTag(SpectrumBlockTags.COLORED_PRESSURE_PLATES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_pressure_plate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_pressure_plate")));
		});
		addTag(SpectrumBlockTags.COLORED_SAPLINGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_sapling")));
		});
		addTag(SpectrumBlockTags.COLORED_SHORT_GRASS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_short_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_short_grass")));
		});
		addTag(SpectrumBlockTags.COLORED_SLABS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_slab")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_slab")));
		});
		addTag(SpectrumBlockTags.COLORED_SPORE_BLOSSOMS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_spore_blossom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_spore_blossom")));
		});
		addTag(SpectrumBlockTags.COLORED_STAIRS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_stairs")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_stairs")));
		});
		addTag(SpectrumBlockTags.COLORED_STANDING_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_sign")));
		});
		addTag(SpectrumBlockTags.COLORED_TALL_GRASS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_tall_grass")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_tall_grass")));
		});
		addTag(SpectrumBlockTags.COLORED_TRAPDOORS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_trapdoor")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_trapdoor")));
		});
		addTag(SpectrumBlockTags.COLORED_WALL_HANGING_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_wall_hanging_sign")));
		});
		addTag(SpectrumBlockTags.COLORED_WALL_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_wall_sign")));
		});
		addTag(SpectrumBlockTags.COLORED_WOOD, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_wood")));
		});
		addTag(SpectrumBlockTags.COLORING_BLACKLISTED, false, appender -> {
		});
		addTag(SpectrumBlockTags.CROPS, false, appender -> {
			appender.add(SpectrumBlocks.AMARANTH.getKey());
		});
		addTag(SpectrumBlockTags.CRYSTAL_APOTHECARY_HARVESTABLE, false, appender -> {
			appender.addTag(Tags.Blocks.CLUSTERS);
			appender.addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_CLUSTERS);
		});
		addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_MALACHITE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_MALACHITE_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_BISMUTH_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_BISMUTH_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_AZURITE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_AZURITE_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_BLOODSTONE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_BLOODSTONE_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_COAL_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_COAL_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_COPPER_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_COPPER_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_DIAMOND_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_DIAMOND_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_EMERALD_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_EMERALD_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_GLOWSTONE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_GLOWSTONE_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_GOLD_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_GOLD_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_IRON_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_IRON_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_LAPIS_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_LAPIS_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_NETHERITE_SCRAP_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_NETHERITE_SCRAP_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_ECHO_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_ECHO_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_PRISMARINE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_PRISMARINE_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_QUARTZ_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_QUARTZ_BUD.getKey());
			appender.add(SpectrumBlocks.SMALL_REDSTONE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_REDSTONE_BUD.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:small_zinc_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:large_zinc_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:small_certus_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:large_certus_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:small_fluix_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:large_fluix_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:small_globette_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:large_globette_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:small_globette_end_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:large_globette_end_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:small_globette_nether_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:large_globette_nether_bud")));
		});
		addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_CLUSTERS, false, appender -> {
			appender.add(SpectrumBlocks.MALACHITE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.BISMUTH_CLUSTER.getKey());
			appender.add(SpectrumBlocks.AZURITE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.BLOODSTONE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.COAL_CLUSTER.getKey());
			appender.add(SpectrumBlocks.COPPER_CLUSTER.getKey());
			appender.add(SpectrumBlocks.DIAMOND_CLUSTER.getKey());
			appender.add(SpectrumBlocks.EMERALD_CLUSTER.getKey());
			appender.add(SpectrumBlocks.GLOWSTONE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.GOLD_CLUSTER.getKey());
			appender.add(SpectrumBlocks.IRON_CLUSTER.getKey());
			appender.add(SpectrumBlocks.LAPIS_CLUSTER.getKey());
			appender.add(SpectrumBlocks.NETHERITE_SCRAP_CLUSTER.getKey());
			appender.add(SpectrumBlocks.ECHO_CLUSTER.getKey());
			appender.add(SpectrumBlocks.PRISMARINE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.QUARTZ_CLUSTER.getKey());
			appender.add(SpectrumBlocks.REDSTONE_CLUSTER.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:zinc_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:certus_quartz_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:fluix_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:globette_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:globette_end_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:globette_nether_cluster")));
		});
		addTag(SpectrumBlockTags.CYAN_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_cyan_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_cyan_wood")));
		});
		addTag(SpectrumBlockTags.BLACK_MATERIA_CONVERSIONS, false, appender -> {
			appender.addTag(BlockTags.MINEABLE_WITH_SHOVEL);
			appender.remove(SpectrumBlocks.ROTTEN_GROUND.getKey());
		});
		addTag(SpectrumBlockTags.DECAY, false, appender -> {
			appender.add(SpectrumBlocks.FADING.getKey());
			appender.add(SpectrumBlocks.FAILING.getKey());
			appender.add(SpectrumBlocks.RUIN.getKey());
			appender.add(SpectrumBlocks.FORFEITURE.getKey());
		});
		addTag(SpectrumBlockTags.DECAY_AWAY_CURABLES, false, appender -> {
			appender.addTag(SpectrumBlockTags.DECAY);
			appender.add(SpectrumBlocks.BLACK_MATERIA.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("kibe:cursed_dirt")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:blighted_earth")));
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SCULK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SCULK_CATALYST).orElseThrow());
		});
		addTag(SpectrumBlockTags.DECAY_AWAY_REMOVABLES, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SCULK_VEIN).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SCULK_SHRIEKER).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SCULK_SENSOR).orElseThrow());
			appender.addOptionalTag(ResourceLocation.parse("malum:blighted_plants"));
		});
		addTag(SpectrumBlockTags.FADING_CONVERSIONS, false, appender -> {
			appender.addTag(BlockTags.LEAVES);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.HAY_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MOSS_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.DRIED_KELP_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MELON).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.PUMPKIN).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MUSHROOM_STEM).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BROWN_MUSHROOM_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.RED_MUSHROOM_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.HONEY_BLOCK).orElseThrow());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tropicraft:green_plantain_bunch")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tropicraft:yellow_plantain_bunch")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tropicraft:eel_grass_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tropicraft:fern_seagrass_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tropicraft:sickle_seagrass_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tropicraft:noodle_seagrass_block")));
		});
		addTag(SpectrumBlockTags.FADING_SPECIAL_CONVERSIONS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_LEAVES);
			appender.add(SpectrumBlocks.GLISTERING_MELON.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_LEAVES.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:red_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:black_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:blue_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:brown_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:cyan_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:gray_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:green_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:light_blue_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:light_gray_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:lime_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:magenta_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:orange_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:pink_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:purple_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:red_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:white_petal_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:yellow_petal_block")));
		});
		addTag(SpectrumBlockTags.FAILING_CONVERSIONS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.OBSIDIAN).orElseThrow());
		});
		addTag(SpectrumBlockTags.FAILING_SAFE, false, appender -> {
			appender.addTag(SpectrumBlockTags.RUIN_SAFE);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BEDROCK).orElseThrow());
			appender.add(SpectrumBlocks.BEDROCK_DUST_BLOCK.getKey());
		});
		addTag(SpectrumBlockTags.FAILING_SPECIAL_CONVERSIONS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CRYING_OBSIDIAN).orElseThrow());
		});
		addTag(SpectrumBlockTags.FORFEITURE_CONVERSIONS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BEDROCK).orElseThrow());
		});
		addTag(SpectrumBlockTags.FORFEITURE_SAFE, false, appender -> {
			appender.addTag(BlockTags.PORTALS);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BARRIER).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.END_PORTAL_FRAME).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.COMMAND_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.REPEATING_COMMAND_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CHAIN_COMMAND_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.STRUCTURE_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.JIGSAW).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MOVING_PISTON).orElseThrow());
			appender.add(SpectrumBlocks.DECAY_AWAY.getKey());
		});
		addTag(SpectrumBlockTags.FORFEITURE_SPECIAL_CONVERSIONS, false, appender -> {
		});
		addTag(SpectrumBlockTags.RUIN_CONVERSIONS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BEDROCK).orElseThrow());
			appender.add(SpectrumBlocks.BEDROCK_DUST_BLOCK.getKey());
		});
		addTag(SpectrumBlockTags.RUIN_SAFE, false, appender -> {
			appender.addTag(SpectrumBlockTags.FORFEITURE_SAFE);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SNOW).orElseThrow());
		});
		addTag(SpectrumBlockTags.RUIN_SPECIAL_CONVERSIONS, false, appender -> {
		});
		addTag(SpectrumBlockTags.DEEP_SOILS, false, appender -> {
			appender.addTag(SpectrumBlockTags.SLUSHES);
			appender.addTag(SpectrumBlockTags.ASH);
			appender.add(SpectrumBlocks.BLACK_MATERIA.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.BLACK_SLUDGE.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_BLACK_SLUDGE.getKey());
		});
		addTag(SpectrumBlockTags.DEEPER_DOWN_CARVER_REPLACEABLES, false, appender -> {
			appender.addTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES);
			appender.addTag(SpectrumBlockTags.BLACKSLAG_ORES);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.RAW_GOLD_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.LAPIS_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.COAL_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.REDSTONE_BLOCK).orElseThrow());
		});
		addTag(SpectrumBlockTags.DEEPER_DOWN_FEATURE_REPLACEABLES, false, appender -> {
			appender.add(SpectrumBlocks.ALOE.getKey());
			appender.add(SpectrumBlocks.BRISTLE_SPROUTS.getKey());
			appender.add(SpectrumBlocks.SAWBLADE_HOLLY_BUSH.getKey());
			appender.add(SpectrumBlocks.PYRITE_RIPPER.getKey());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.FERN).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.LARGE_FERN).orElseThrow());
			appender.addTag(SpectrumBlockTags.DRAGONJAGS);
			appender.add(SpectrumBlocks.SAG_BUBBLE.getKey());
			appender.add(SpectrumBlocks.SAG_LEAF.getKey());
			appender.addTag(SpectrumBlockTags.NOXSHROOMS);
			appender.add(SpectrumBlocks.VARIA_SPROUT.getKey());
			appender.addTag(SpectrumBlockTags.BISMUTH_BUDS);
			appender.addTag(BlockTags.SMALL_FLOWERS);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SHORT_GRASS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.TALL_GRASS).orElseThrow());
		});
		addTag(SpectrumBlockTags.DETECTORS, false, appender -> {
			appender.add(SpectrumBlocks.LIGHT_LEVEL_DETECTOR.getKey());
			appender.add(SpectrumBlocks.WEATHER_DETECTOR.getKey());
			appender.add(SpectrumBlocks.ITEM_DETECTOR.getKey());
			appender.add(SpectrumBlocks.PLAYER_DETECTOR.getKey());
			appender.add(SpectrumBlocks.CREATURE_DETECTOR.getKey());
		});
		addTag(SpectrumBlockTags.DOOMBLOOM_PLANTABLE, false, appender -> {
			appender.addTag(BlockTags.DIRT);
		});
		addTag(SpectrumBlockTags.DOWNSTONE_PATCH_REPLACEABLES, false, appender -> {
			appender.addTag(SpectrumBlockTags.BASE_STONE_DEEPER_DOWN);
			appender.addTag(BlockTags.BASE_STONE_OVERWORLD);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.AIR).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CAVE_AIR).orElseThrow());
		});
		addTag(SpectrumBlockTags.DRAGONBONE_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.DRAGONBONE.getKey());
			appender.add(SpectrumBlocks.CRACKED_DRAGONBONE.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH_WALL.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_BRICKS.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_TILES.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH_PILLAR.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_SHINGLES.getKey());
		});
		addTag(SpectrumBlockTags.DRAGONJAGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_red_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_yellow_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_pink_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_purple_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_black_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tall_red_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tall_yellow_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tall_pink_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tall_purple_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tall_black_dragonjag")));
		});
		addTag(SpectrumBlockTags.EBONY_NOXCAP_STEMS, false, appender -> {
			appender.add(SpectrumBlocks.EBONY_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXCAP_HYPHAE.getKey());
			appender.add(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_HYPHAE.getKey());
		});
		addTag(SpectrumBlockTags.EXEMPT_FROM_LOOT_TABLE_DEBUG_CHECK, false, appender -> {
			appender.addTag(SpectrumBlockTags.SHOOTING_STARS);
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
			appender.addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_BUDS);
			appender.add(SpectrumBlocks.FADING.getKey());
			appender.add(SpectrumBlocks.FAILING.getKey());
			appender.add(SpectrumBlocks.RUIN.getKey());
			appender.add(SpectrumBlocks.DECAY_AWAY.getKey());
			appender.add(SpectrumBlocks.DRAGONROT.getKey());
			appender.add(SpectrumBlocks.MIDNIGHT_SOLUTION.getKey());
			appender.add(SpectrumBlocks.LIQUID_CRYSTAL.getKey());
			appender.add(SpectrumBlocks.MEMORY.getKey());
			appender.add(SpectrumBlocks.DEEPER_DOWN_PORTAL.getKey());
			appender.add(SpectrumBlocks.PERSISTENT_LIGHT.getKey());
			appender.add(SpectrumBlocks.BLOCK_FLOODER.getKey());
			appender.add(SpectrumBlocks.BOTTOMLESS_BUNDLE.getKey());
			appender.add(SpectrumBlocks.CREATIVE_PARTICLE_SPAWNER.getKey());
			appender.add(SpectrumBlocks.TRANSIENT_LIGHT.getKey());
			appender.add(SpectrumBlocks.BLACK_MATERIA.getKey());
			appender.add(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getKey());
			appender.add(SpectrumBlocks.JADE_VINE_ROOTS.getKey());
			appender.add(SpectrumBlocks.PRESENT.getKey());
			appender.add(SpectrumBlocks.PRIMORDIAL_FIRE.getKey());
			appender.add(SpectrumBlocks.SAG_LEAF.getKey());
			appender.add(SpectrumBlocks.SAG_BUBBLE.getKey());
			appender.add(SpectrumBlocks.SMALL_SAG_BUBBLE.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_BLACK_SLUDGE.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ASH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getKey());
		});
		addTag(SpectrumBlockTags.EXEMPT_FROM_MINEABLE_DEBUG_CHECK, false, appender -> {
			appender.addTag(SpectrumBlockTags.MOB_HEADS);
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
			appender.addTag(SpectrumBlockTags.PASTEL_NODES);
			appender.add(SpectrumBlocks.DRAGONROT.getKey());
			appender.add(SpectrumBlocks.LIQUID_CRYSTAL.getKey());
			appender.add(SpectrumBlocks.MIDNIGHT_SOLUTION.getKey());
			appender.add(SpectrumBlocks.TRANSIENT_LIGHT.getKey());
			appender.add(SpectrumBlocks.DEEPER_DOWN_PORTAL.getKey());
			appender.add(SpectrumBlocks.PERSISTENT_LIGHT.getKey());
			appender.add(SpectrumBlocks.BLOCK_FLOODER.getKey());
			appender.add(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.getKey());
			appender.add(SpectrumBlocks.CREATIVE_PARTICLE_SPAWNER.getKey());
			appender.add(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getKey());
			appender.add(SpectrumBlocks.JADE_VINE_ROOTS.getKey());
			appender.add(SpectrumBlocks.PRIMORDIAL_FIRE.getKey());
			appender.add(SpectrumBlocks.RESPLENDENT_BED.getKey());
		});
		addTag(SpectrumBlockTags.FENCE_GATES, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_FENCE_GATES);
			appender.addTag(SpectrumBlockTags.NOXWOOD_FENCE_GATES);
			appender.add(SpectrumBlocks.WEEPING_GALA_FENCE_GATE.getKey());
		});
		addTag(SpectrumBlockTags.FLOWERS, false, appender -> {
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_FLOWER.getKey());
		});
		addTag(SpectrumBlockTags.FUEL_LOGS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_LOGS);
			appender.addTag(SpectrumBlockTags.NOXCAP_STEMS);
			appender.addTag(SpectrumBlockTags.WEEPING_GALA_LOGS);
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.getKey());
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_LOG.getKey());
		});
		addTag(SpectrumBlockTags.FUSION_SHRINES, false, appender -> {
			appender.add(SpectrumBlocks.FUSION_SHRINE_BASALT.getKey());
			appender.add(SpectrumBlocks.FUSION_SHRINE_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.GEMSTONE_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.AMETHYST_BLOCK).orElseThrow());
			appender.add(SpectrumBlocks.CITRINE_BLOCK.getKey());
			appender.add(SpectrumBlocks.ONYX_BLOCK.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.TOPAZ_BLOCK.getKey());
		});
		addTag(SpectrumBlockTags.GEMSTONE_BUDS, false, appender -> {
			appender.addTag(SpectrumBlockTags.AMETHYST_BUDS);
			appender.addTag(SpectrumBlockTags.TOPAZ_BUDS);
			appender.addTag(SpectrumBlockTags.CITRINE_BUDS);
			appender.addTag(SpectrumBlockTags.ONYX_BUDS);
			appender.addTag(SpectrumBlockTags.MOONSTONE_BUDS);
		});
		addTag(SpectrumBlockTags.GEMSTONE_CHIMES, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_CHIME.getKey());
			appender.add(SpectrumBlocks.CITRINE_CHIME.getKey());
			appender.add(SpectrumBlocks.ONYX_CHIME.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CHIME.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CHIME.getKey());
		});
		addTag(SpectrumBlockTags.GEMSTONE_CLUSTERS, false, appender -> {
			appender.add(SpectrumBlocks.TOPAZ_CLUSTER.getKey());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.AMETHYST_CLUSTER).orElseThrow());
			appender.add(SpectrumBlocks.CITRINE_CLUSTER.getKey());
			appender.add(SpectrumBlocks.ONYX_CLUSTER.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CLUSTER.getKey());
		});
		addTag(SpectrumBlockTags.GEMSTONE_GLASS, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_GLASS.getKey());
			appender.add(SpectrumBlocks.CITRINE_GLASS.getKey());
			appender.add(SpectrumBlocks.TOPAZ_GLASS.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_GLASS.getKey());
			appender.add(SpectrumBlocks.ONYX_GLASS.getKey());
			appender.add(SpectrumBlocks.CHISELED_AMETHYST_GLASS.getKey());
			appender.add(SpectrumBlocks.CHISELED_CITRINE_GLASS.getKey());
			appender.add(SpectrumBlocks.CHISELED_TOPAZ_GLASS.getKey());
			appender.add(SpectrumBlocks.CHISELED_MOONSTONE_GLASS.getKey());
			appender.add(SpectrumBlocks.CHISELED_ONYX_GLASS.getKey());
		});
		addTag(SpectrumBlockTags.GEMSTONE_GLASS_PANES, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.CITRINE_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.TOPAZ_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.ONYX_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.CHISELED_AMETHYST_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.CHISELED_CITRINE_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.CHISELED_TOPAZ_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.CHISELED_MOONSTONE_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.CHISELED_ONYX_GLASS_PANE.getKey());
		});
		addTag(SpectrumBlockTags.GEMSTONE_LIGHTS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:amethyst_basalt_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:citrine_basalt_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:topaz_basalt_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:moonstone_basalt_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:onyx_basalt_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:amethyst_calcite_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:citrine_calcite_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:topaz_calcite_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:moonstone_calcite_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:onyx_calcite_light")));
		});
		addTag(SpectrumBlockTags.GEMSTONE_ORES, false, appender -> {
			appender.addTag(SpectrumBlockTags.AMETHYST_ORES);
			appender.addTag(SpectrumBlockTags.CITRINE_ORES);
			appender.addTag(SpectrumBlockTags.TOPAZ_ORES);
			appender.addTag(SpectrumBlockTags.ONYX_ORES);
			appender.addTag(SpectrumBlockTags.MOONSTONE_ORES);
		});
		addTag(SpectrumBlockTags.GEMSTONE_PILLARS, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_PILLAR.getKey());
			appender.add(SpectrumBlocks.CITRINE_PILLAR.getKey());
			appender.add(SpectrumBlocks.ONYX_PILLAR.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_PILLAR.getKey());
			appender.add(SpectrumBlocks.TOPAZ_PILLAR.getKey());
		});
		addTag(SpectrumBlockTags.GEMSTONE_POWDER_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.TOPAZ_POWDER_BLOCK.getKey());
			appender.add(SpectrumBlocks.AMETHYST_POWDER_BLOCK.getKey());
			appender.add(SpectrumBlocks.CITRINE_POWDER_BLOCK.getKey());
			appender.add(SpectrumBlocks.ONYX_POWDER_BLOCK.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_POWDER_BLOCK.getKey());
		});
		addTag(SpectrumBlockTags.GLOWBLOCKS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_glowblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_glowblock")));
		});
		addTag(SpectrumBlockTags.GRAY_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_gray_wood")));
		});
		addTag(SpectrumBlockTags.GREEN_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_green_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_green_wood")));
		});
		addTag(SpectrumBlockTags.GROUNDCOVER, false, appender -> {
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
			appender.add(SpectrumBlocks.SAWBLADE_GRASS.getKey());
			appender.add(SpectrumBlocks.ASHEN_BLACKSLAG.getKey());
		});
		addTag(SpectrumBlockTags.GROWTH_ACCELERATORS, false, appender -> {
			appender.addTag(SpectrumBlockTags.SLUSHES);
		});
		addTag(SpectrumBlockTags.HUMMINGSTONES, false, appender -> {
			appender.add(SpectrumBlocks.HUMMINGSTONE.getKey());
			appender.add(SpectrumBlocks.WAXED_HUMMINGSTONE.getKey());
			appender.add(SpectrumBlocks.HUMMINGSTONE_GLASS.getKey());
		});
		addTag(SpectrumBlockTags.IDOLS, false, appender -> {
			appender.add(SpectrumBlocks.AXOLOTL_IDOL.getKey());
			appender.add(SpectrumBlocks.BAT_IDOL.getKey());
			appender.add(SpectrumBlocks.BEE_IDOL.getKey());
			appender.add(SpectrumBlocks.BLAZE_IDOL.getKey());
			appender.add(SpectrumBlocks.CAT_IDOL.getKey());
			appender.add(SpectrumBlocks.CHICKEN_IDOL.getKey());
			appender.add(SpectrumBlocks.COW_IDOL.getKey());
			appender.add(SpectrumBlocks.CREEPER_IDOL.getKey());
			appender.add(SpectrumBlocks.ENDER_DRAGON_IDOL.getKey());
			appender.add(SpectrumBlocks.ENDERMAN_IDOL.getKey());
			appender.add(SpectrumBlocks.ENDERMITE_IDOL.getKey());
			appender.add(SpectrumBlocks.EVOKER_IDOL.getKey());
			appender.add(SpectrumBlocks.FISH_IDOL.getKey());
			appender.add(SpectrumBlocks.FOX_IDOL.getKey());
			appender.add(SpectrumBlocks.GHAST_IDOL.getKey());
			appender.add(SpectrumBlocks.GLOW_SQUID_IDOL.getKey());
			appender.add(SpectrumBlocks.GOAT_IDOL.getKey());
			appender.add(SpectrumBlocks.GUARDIAN_IDOL.getKey());
			appender.add(SpectrumBlocks.HORSE_IDOL.getKey());
			appender.add(SpectrumBlocks.ILLUSIONER_IDOL.getKey());
			appender.add(SpectrumBlocks.OCELOT_IDOL.getKey());
			appender.add(SpectrumBlocks.PARROT_IDOL.getKey());
			appender.add(SpectrumBlocks.PHANTOM_IDOL.getKey());
			appender.add(SpectrumBlocks.PIG_IDOL.getKey());
			appender.add(SpectrumBlocks.PIGLIN_IDOL.getKey());
			appender.add(SpectrumBlocks.POLAR_BEAR_IDOL.getKey());
			appender.add(SpectrumBlocks.PUFFERFISH_IDOL.getKey());
			appender.add(SpectrumBlocks.RABBIT_IDOL.getKey());
			appender.add(SpectrumBlocks.SHEEP_IDOL.getKey());
			appender.add(SpectrumBlocks.SHULKER_IDOL.getKey());
			appender.add(SpectrumBlocks.SILVERFISH_IDOL.getKey());
			appender.add(SpectrumBlocks.SKELETON_IDOL.getKey());
			appender.add(SpectrumBlocks.SLIME_IDOL.getKey());
			appender.add(SpectrumBlocks.SNOW_GOLEM_IDOL.getKey());
			appender.add(SpectrumBlocks.SPIDER_IDOL.getKey());
			appender.add(SpectrumBlocks.SQUID_IDOL.getKey());
			appender.add(SpectrumBlocks.STRAY_IDOL.getKey());
			appender.add(SpectrumBlocks.STRIDER_IDOL.getKey());
			appender.add(SpectrumBlocks.TURTLE_IDOL.getKey());
			appender.add(SpectrumBlocks.WITCH_IDOL.getKey());
			appender.add(SpectrumBlocks.WITHER_IDOL.getKey());
			appender.add(SpectrumBlocks.WITHER_SKELETON_IDOL.getKey());
			appender.add(SpectrumBlocks.ZOMBIE_IDOL.getKey());
		});
		addTag(SpectrumBlockTags.INFESTED_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_COBBLESTONE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_CHISELED_STONE_BRICKS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_CRACKED_STONE_BRICKS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_DEEPSLATE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_STONE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_MOSSY_STONE_BRICKS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_STONE_BRICKS).orElseThrow());
			appender.add(SpectrumBlocks.INFESTED_BLACKSLAG.getKey());
		});
		addTag(SpectrumBlockTags.INK_STORAGES, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLOR_PICKERS);
			appender.addTag(SpectrumBlockTags.TWILLS);
			appender.add(SpectrumBlocks.CRYSTALLARIEUM.getKey());
			appender.add(SpectrumBlocks.CINDERHEARTH.getKey());
			appender.add(SpectrumBlocks.TINTING_STATION.getKey());
			appender.add(SpectrumBlocks.DAYDREAMER.getKey());
			appender.add(SpectrumBlocks.VANTACLAST.getKey());
		});
		addTag(SpectrumBlockTags.ITEM_BOWLS, false, appender -> {
			appender.add(SpectrumBlocks.ITEM_BOWL_BASALT.getKey());
			appender.add(SpectrumBlocks.ITEM_BOWL_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.IVORY_NOXCAP_STEMS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.IVORY_NOXCAP_HYPHAE.getKey());
			appender.add(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_HYPHAE.getKey());
		});
		addTag(SpectrumBlockTags.JADE_VINE, false, appender -> {
			appender.add(SpectrumBlocks.JADE_VINE_ROOTS.getKey());
			appender.add(SpectrumBlocks.JADE_VINE_BULB.getKey());
			appender.add(SpectrumBlocks.JADE_VINES.getKey());
		});
		addTag(SpectrumBlockTags.JADEITE, false, appender -> {
			appender.add(SpectrumBlocks.JADEITE_LOTUS_BULB.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_FLOWER.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_STEM.getKey());
		});
		addTag(SpectrumBlockTags.LEAVES, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_LEAVES);
			appender.add(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.getKey());
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.getKey());
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_LEAVES.getKey());
		});
		addTag(SpectrumBlockTags.LIGHT_BLUE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_blue_wood")));
		});
		addTag(SpectrumBlockTags.LIGHT_GRAY_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_gray_wood")));
		});
		addTag(SpectrumBlockTags.LIME_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_lime_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_lime_wood")));
		});
		addTag(SpectrumBlockTags.MAGENTA_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_magenta_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_magenta_wood")));
		});
		addTag(SpectrumBlockTags.MALACHITE_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_MALACHITE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_MALACHITE_BUD.getKey());
			appender.add(SpectrumBlocks.MALACHITE_CLUSTER.getKey());
		});
		addTag(SpectrumBlockTags.MALACHITE_ORES, false, appender -> {
			appender.add(SpectrumBlocks.MALACHITE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_MALACHITE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.getKey());
		});
		addTag(SpectrumBlockTags.MEMORY_FAST_MANIFESTERS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MAGMA_BLOCK).orElseThrow());
			appender.add(SpectrumBlocks.WET_LAVA_SPONGE.getKey());
		});
		addTag(SpectrumBlockTags.MEMORY_NEVER_MANIFESTERS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.ICE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.PACKED_ICE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BLUE_ICE).orElseThrow());
			appender.add(SpectrumBlocks.FROSTBITE_CRYSTAL.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("powah:dry_ice")));
		});
		addTag(SpectrumBlockTags.MEMORY_VERY_FAST_MANIFESTERS, false, appender -> {
			appender.add(SpectrumBlocks.BLAZING_CRYSTAL.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:blaze_block")));
		});
		addTag(SpectrumBlockTags.MERMAIDS_BRUSH_PLANTABLE, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.GRASS_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.DIRT).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.GRAVEL).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SAND).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CLAY).orElseThrow());
			appender.add(SpectrumBlocks.SLUSH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
		});
		addTag(SpectrumBlockTags.MOB_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:egg_laying_wooly_pig_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:kindling_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:preservation_turret_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:monstrosity_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_black_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_brown_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_cyan_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_gray_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_green_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_light_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_light_gray_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_lime_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_magenta_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_orange_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_pink_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_purple_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_red_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_white_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_yellow_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:eraser_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:egg_laying_wooly_pig_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:kindling_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:preservation_turret_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:monstrosity_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_black_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_brown_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_cyan_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_gray_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_green_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_light_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_light_gray_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_lime_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_magenta_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_orange_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_pink_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_purple_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_red_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_white_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lizard_yellow_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:eraser_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_wild_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_cyan_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_gold_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_leucistic_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bat_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bee_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blaze_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cat_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cave_spider_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chicken_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tropical_fish_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cod_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cow_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:donkey_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:drowned_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:elder_guardian_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:enderman_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:endermite_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:evoker_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fox_red_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fox_arctic_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ghast_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:glow_squid_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:goat_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:guardian_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:hoglin_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:horse_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:husk_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:illusioner_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:iron_golem_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:llama_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magma_cube_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_red_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_brown_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mule_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ocelot_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:panda_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_yellow_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_gray_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_green_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_red_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:phantom_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pig_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:polar_bear_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pufferfish_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:rabbit_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ravager_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:salmon_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sheep_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_black_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_brown_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_cyan_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_gray_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_green_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_light_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_light_gray_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_lime_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_magenta_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_orange_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_pink_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_purple_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_red_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_white_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_yellow_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:silverfish_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slime_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:snow_golem_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:spider_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:squid_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stray_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:strider_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:turtle_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:vex_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:villager_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:vindicator_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:wandering_trader_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:witch_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:wither_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:wolf_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zoglin_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombie_villager_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombified_piglin_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_temperate_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_cold_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_warm_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:allay_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:warden_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tadpole_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:camel_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sniffer_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:skeleton_horse_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombie_horse_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dolphin_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pillager_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:piglin_brute_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:marrow_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:splinterspawn_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:koi_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crawfish_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_wild_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_cyan_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_gold_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_leucistic_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bat_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bee_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blaze_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cat_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cave_spider_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chicken_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tropical_fish_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cod_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cow_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:donkey_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:drowned_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:elder_guardian_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:enderman_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:endermite_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:evoker_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fox_red_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fox_arctic_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ghast_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:glow_squid_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:goat_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:guardian_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:hoglin_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:horse_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:husk_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:illusioner_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:iron_golem_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:llama_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magma_cube_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_red_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_brown_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mule_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ocelot_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:panda_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_yellow_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_gray_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_green_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_red_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:phantom_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pig_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:polar_bear_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pufferfish_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:rabbit_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ravager_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:salmon_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sheep_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_black_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_brown_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_cyan_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_gray_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_green_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_light_blue_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_light_gray_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_lime_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_magenta_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_orange_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_pink_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_purple_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_red_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_white_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shulker_yellow_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:silverfish_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slime_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:snow_golem_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:spider_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:squid_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stray_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:strider_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:turtle_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:vex_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:villager_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:vindicator_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:wandering_trader_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:witch_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:wither_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:wolf_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zoglin_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombie_villager_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombified_piglin_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_temperate_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_cold_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_warm_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:allay_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:warden_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tadpole_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:camel_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sniffer_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:skeleton_horse_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombie_horse_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dolphin_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pillager_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:armadillo_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:breeze_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bogged_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:armadillo_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:breeze_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bogged_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:piglin_brute_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:marrow_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:splinterspawn_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:koi_wall_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crawfish_wall_head")));
		});
		addTag(SpectrumBlockTags.MOONSTONE_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_MOONSTONE_BUD.getKey());
			appender.add(SpectrumBlocks.MEDIUM_MOONSTONE_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_MOONSTONE_BUD.getKey());
		});
		addTag(SpectrumBlockTags.MOONSTONE_ORES, false, appender -> {
			appender.add(SpectrumBlocks.MOONSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_MOONSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_MOONSTONE_ORE.getKey());
		});
		addTag(SpectrumBlockTags.MULTITOOL_MINEABLE, false, appender -> {
			appender.addTag(BlockTags.MINEABLE_WITH_AXE);
			appender.addTag(BlockTags.MINEABLE_WITH_HOE);
			appender.addTag(BlockTags.MINEABLE_WITH_PICKAXE);
			appender.addTag(BlockTags.MINEABLE_WITH_SHOVEL);
		});
		addTag(SpectrumBlockTags.NATURES_STAFF_SPREADABLE, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SPORE_BLOSSOM).orElseThrow());
			appender.addTag(SpectrumBlockTags.COLORED_SPORE_BLOSSOMS);
		});
		addTag(SpectrumBlockTags.NATURES_STAFF_STACKABLE, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SUGAR_CANE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CACTUS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BAMBOO).orElseThrow());
		});
		addTag(SpectrumBlockTags.NATURES_STAFF_TICKABLE, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MYCELIUM).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.VINE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.NETHER_WART).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CHORUS_FLOWER).orElseThrow());
			appender.add(SpectrumBlocks.MERMAIDS_BRUSH.getKey());
			appender.add(SpectrumBlocks.QUITOXIC_REEDS.getKey());
		});
		addTag(SpectrumBlockTags.NEPHRITE, false, appender -> {
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.getKey());
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.getKey());
		});
		addTag(SpectrumBlockTags.NIGHTDEW_SOILS, false, appender -> {
			appender.addTag(SpectrumBlockTags.DEEP_SOILS);
			appender.addTag(SpectrumBlockTags.BLACKSLAGS);
			appender.addTag(SpectrumBlockTags.GROUNDCOVER);
			appender.addTag(SpectrumBlockTags.PYRITE);
			appender.addTag(SpectrumBlockTags.BASAL_MARBLES);
			appender.add(SpectrumBlocks.DOWNSTONE.getKey());
			appender.add(SpectrumBlocks.ROCK_CRYSTAL.getKey());
		});
		addTag(SpectrumBlockTags.NOXCAP_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXCAP_BLOCK.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXCAP_BLOCK.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXCAP_BLOCK.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXCAP_BLOCK.getKey());
		});
		addTag(SpectrumBlockTags.NOXCAP_GILLS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXCAP_GILLS.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXCAP_GILLS.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXCAP_GILLS.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXCAP_GILLS.getKey());
		});
		addTag(SpectrumBlockTags.NOXCAP_STEMS, false, appender -> {
			appender.addTag(SpectrumBlockTags.IVORY_NOXCAP_STEMS);
			appender.addTag(SpectrumBlockTags.SLATE_NOXCAP_STEMS);
			appender.addTag(SpectrumBlockTags.EBONY_NOXCAP_STEMS);
			appender.addTag(SpectrumBlockTags.CHESTNUT_NOXCAP_STEMS);
		});
		addTag(SpectrumBlockTags.NOXSHROOMS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxshroom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxshroom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxshroom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxshroom")));
		});
		addTag(SpectrumBlockTags.NOXWOOD, false, appender -> {
			appender.addTag(SpectrumBlockTags.NOXWOOD_BUTTONS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_DOORS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_FENCE_GATES);
			appender.addTag(SpectrumBlockTags.NOXWOOD_FENCES);
			appender.addTag(SpectrumBlockTags.NOXWOOD_PLANKS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_PRESSURE_PLATES);
			appender.addTag(SpectrumBlockTags.NOXWOOD_SLABS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_STAIRS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_TRAPDOORS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_AMPHORAS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_LANTERNS);
			appender.addTag(SpectrumBlockTags.NOXCAP_BLOCKS);
			appender.addTag(SpectrumBlockTags.NOXCAP_GILLS);
			appender.addTag(SpectrumBlockTags.NOXCAP_STEMS);
			appender.addTag(SpectrumBlockTags.STRIPPED_NOXCAP_HYPHAE);
			appender.addTag(SpectrumBlockTags.STRIPPED_NOXCAP_STEMS);
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_PILLAR.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_BUTTON.getKey());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_light")));
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_PILLAR.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_BUTTON.getKey());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_light")));
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_PILLAR.getKey());
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_BUTTON.getKey());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_light")));
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_PILLAR.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_BUTTON.getKey());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_light")));
		});
		addTag(SpectrumBlockTags.NOXWOOD_AMPHORAS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_AMPHORA.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_AMPHORA.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_AMPHORA.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_AMPHORA.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_BUTTONS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_BUTTON.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_BUTTON.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_BUTTON.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_BUTTON.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_CEILING_HANGING_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_hanging_sign")));
		});
		addTag(SpectrumBlockTags.NOXWOOD_DOORS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_DOOR.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_DOOR.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_DOOR.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_DOOR.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_FENCE_GATES, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_FENCE_GATE.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_FENCE_GATE.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_FENCE_GATE.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_FENCE_GATE.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_FENCES, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_FENCE.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_FENCE.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_FENCE.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_FENCE.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_LANTERNS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_LAMP.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_LAMP.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_LAMP.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_LAMP.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_PLANKS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_PLANKS.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_PLANKS.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_PLANKS.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_PLANKS.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_PRESSURE_PLATES, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_PRESSURE_PLATE.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_PRESSURE_PLATE.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_PRESSURE_PLATE.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_PRESSURE_PLATE.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_SLABS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_SLAB.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_SLAB.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_SLAB.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_SLAB.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_STAIRS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_STAIRS.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_STAIRS.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_STAIRS.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_STAIRS.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_STANDING_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_sign")));
		});
		addTag(SpectrumBlockTags.NOXWOOD_TRAPDOORS, false, appender -> {
			appender.add(SpectrumBlocks.IVORY_NOXWOOD_TRAPDOOR.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXWOOD_TRAPDOOR.getKey());
			appender.add(SpectrumBlocks.EBONY_NOXWOOD_TRAPDOOR.getKey());
			appender.add(SpectrumBlocks.CHESTNUT_NOXWOOD_TRAPDOOR.getKey());
		});
		addTag(SpectrumBlockTags.NOXWOOD_WALL_HANGING_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_wall_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_wall_hanging_sign")));
		});
		addTag(SpectrumBlockTags.NOXWOOD_WALL_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_wall_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_wall_sign")));
		});
		addTag(SpectrumBlockTags.ONYX_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_ONYX_BUD.getKey());
			appender.add(SpectrumBlocks.MEDIUM_ONYX_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_ONYX_BUD.getKey());
		});
		addTag(SpectrumBlockTags.ONYX_ORES, false, appender -> {
			appender.add(SpectrumBlocks.ONYX_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_ONYX_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_ONYX_ORE.getKey());
		});
		addTag(SpectrumBlockTags.ORANGE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_orange_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_orange_wood")));
		});
		addTag(SpectrumBlockTags.ORES, false, appender -> {
			appender.addTag(SpectrumBlockTags.BLACKSLAG_ORES);
			appender.addTag(SpectrumBlockTags.GEMSTONE_ORES);
			appender.addTag(SpectrumBlockTags.AZURITE_ORES);
			appender.addTag(SpectrumBlockTags.SHIMMERSTONE_ORES);
			appender.addTag(SpectrumBlockTags.MALACHITE_ORES);
			appender.addTag(SpectrumBlockTags.BLACKSLAG_ORES);
			appender.add(SpectrumBlocks.STRATINE_ORE.getKey());
			appender.add(SpectrumBlocks.PALTAERIA_ORE.getKey());
		});
		addTag(SpectrumBlockTags.OVERGROWN, false, appender -> {
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_BLACKSLAG.getKey());
		});
		addTag(SpectrumBlockTags.PASTEL_NODES, false, appender -> {
			appender.add(SpectrumBlocks.CONNECTION_NODE.getKey());
			appender.add(SpectrumBlocks.INK_NODE.getKey());
			appender.add(SpectrumBlocks.ITEM_PROVIDER_NODE.getKey());
			appender.add(SpectrumBlocks.ITEM_STORAGE_NODE.getKey());
			appender.add(SpectrumBlocks.ITEM_SENDER_NODE.getKey());
			appender.add(SpectrumBlocks.ITEM_GATHER_NODE.getKey());
			appender.add(SpectrumBlocks.FLUID_PROVIDER_NODE.getKey());
			appender.add(SpectrumBlocks.FLUID_STORAGE_NODE.getKey());
			appender.add(SpectrumBlocks.FLUID_SENDER_NODE.getKey());
			appender.add(SpectrumBlocks.FLUID_GATHER_NODE.getKey());
			appender.add(SpectrumBlocks.OMNI_PROVIDER_NODE.getKey());
			appender.add(SpectrumBlocks.OMNI_STORAGE_NODE.getKey());
			appender.add(SpectrumBlocks.OMNI_SENDER_NODE.getKey());
			appender.add(SpectrumBlocks.OMNI_GATHER_NODE.getKey());
		});
		addTag(SpectrumBlockTags.PEDESTALS, false, appender -> {
			appender.add(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.getKey());
			appender.add(SpectrumBlocks.PEDESTAL_BASIC_AMETHYST.getKey());
			appender.add(SpectrumBlocks.PEDESTAL_BASIC_CITRINE.getKey());
			appender.add(SpectrumBlocks.PEDESTAL_ALL_BASIC.getKey());
			appender.add(SpectrumBlocks.PEDESTAL_ONYX.getKey());
			appender.add(SpectrumBlocks.PEDESTAL_MOONSTONE.getKey());
		});
		addTag(SpectrumBlockTags.PIGMENT_BLOCKS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_block")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_block")));
		});
		addTag(SpectrumBlockTags.PINK_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_pink_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_pink_wood")));
		});
		addTag(SpectrumBlockTags.PLANKS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_PLANKS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_PLANKS);
			appender.add(SpectrumBlocks.WEEPING_GALA_PLANKS.getKey());
		});
		addTag(SpectrumBlockTags.POLISHED_GEMSTONE_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_AMETHYST.getKey());
			appender.add(SpectrumBlocks.POLISHED_CITRINE.getKey());
			appender.add(SpectrumBlocks.POLISHED_ONYX.getKey());
			appender.add(SpectrumBlocks.POLISHED_MOONSTONE.getKey());
			appender.add(SpectrumBlocks.POLISHED_TOPAZ.getKey());
		});
		addTag(SpectrumBlockTags.POTTED_PLANTS, false, appender -> {
			appender.add(SpectrumBlocks.POTTED_AMARANTH_BUSHEL.getKey());
			appender.add(SpectrumBlocks.POTTED_BLOOD_ORCHID.getKey());
			appender.add(SpectrumBlocks.POTTED_RESONANT_LILY.getKey());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_white_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_orange_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_magenta_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_light_blue_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_yellow_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_lime_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_pink_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_gray_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_light_gray_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_cyan_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_purple_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_blue_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_brown_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_green_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_red_sapling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:potted_black_sapling")));
			appender.add(SpectrumBlocks.POTTED_SLATE_NOXSHROOM.getKey());
			appender.add(SpectrumBlocks.POTTED_EBONY_NOXSHROOM.getKey());
			appender.add(SpectrumBlocks.POTTED_IVORY_NOXSHROOM.getKey());
			appender.add(SpectrumBlocks.POTTED_CHESTNUT_NOXSHROOM.getKey());
		});
		addTag(SpectrumBlockTags.PRECIPITATION_SOURCES, false, appender -> {
			appender.addTag(SpectrumBlockTags.BASE_STONE_DEEPER_DOWN);
			appender.add(SpectrumBlocks.SHALE_CLAY.getKey());
			appender.addTag(Tags.Blocks.ORES);
			appender.addTag(Tags.Blocks.STONES);
			appender.addTag(tag("c:farmlands"));
			appender.addTag(BlockTags.DIRT);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.DIORITE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.GRANITE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.ANDESITE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.TUFF).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CALCITE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BASALT).orElseThrow());
		});
		addTag(SpectrumBlockTags.PRIMORDIAL_FIRE_BASE_BLOCKS, false, appender -> {
		});
		addTag(SpectrumBlockTags.PURE_RESOURCE_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.PURE_AZURITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_MALACHITE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_BLOODSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_COAL_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_IRON_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_GOLD_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_DIAMOND_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_EMERALD_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_REDSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_LAPIS_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_COPPER_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_QUARTZ_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_NETHERITE_SCRAP_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_ECHO_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_GLOWSTONE_BLOCK.getKey());
			appender.add(SpectrumBlocks.PURE_PRISMARINE_BLOCK.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_zinc_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_certus_quartz_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_fluix_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_nether_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_end_block")));
		});
		addTag(SpectrumBlockTags.PURPLE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_purple_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_purple_wood")));
		});
		addTag(SpectrumBlockTags.PYLONS, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_PYLON.getKey());
			appender.add(SpectrumBlocks.CITRINE_PYLON.getKey());
			appender.add(SpectrumBlocks.ONYX_PYLON.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_PYLON.getKey());
			appender.add(SpectrumBlocks.TOPAZ_PYLON.getKey());
		});
		addTag(SpectrumBlockTags.PYRITE, false, appender -> {
			appender.add(SpectrumBlocks.PYRITE.getKey());
			appender.add(SpectrumBlocks.PYRITE_SLAB.getKey());
			appender.add(SpectrumBlocks.PYRITE_STAIRS.getKey());
			appender.add(SpectrumBlocks.PYRITE_WALL.getKey());
			appender.add(SpectrumBlocks.PYRITE_PILE.getKey());
			appender.add(SpectrumBlocks.PYRITE_TILES.getKey());
			appender.add(SpectrumBlocks.PYRITE_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.PYRITE_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.PYRITE_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.PYRITE_PLATING.getKey());
			appender.add(SpectrumBlocks.PYRITE_TUBING.getKey());
			appender.add(SpectrumBlocks.PYRITE_RELIEF.getKey());
			appender.add(SpectrumBlocks.PYRITE_STACK.getKey());
			appender.add(SpectrumBlocks.PYRITE_PANELING.getKey());
			appender.add(SpectrumBlocks.PYRITE_VENT.getKey());
			appender.add(SpectrumBlocks.PYRITE_PROJECTOR.getKey());
			appender.add(SpectrumBlocks.SPLINTERSPAWN_INFESTED_PYRITE.getKey());
		});
		addTag(SpectrumBlockTags.QUITOXIC_REEDS_CONSUMABLE, false, appender -> {
			appender.addTag(tag("c:mud"));
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.CLAY).orElseThrow());
		});
		addTag(SpectrumBlockTags.QUITOXIC_REEDS_PLANTABLE, false, appender -> {
			appender.addTag(SpectrumBlockTags.QUITOXIC_REEDS_CONSUMABLE);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.COARSE_DIRT).orElseThrow());
			appender.add(SpectrumBlocks.SLUSH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
			appender.add(SpectrumBlocks.ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getKey());
		});
		addTag(SpectrumBlockTags.RED_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_red_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_red_wood")));
		});
		addTag(SpectrumBlockTags.SAPLINGS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_SAPLINGS);
			appender.add(SpectrumBlocks.WEEPING_GALA_SPRIG.getKey());
		});
		addTag(SpectrumBlockTags.SAWBLADE_HOLLY_PLANTABLE, false, appender -> {
			appender.add(SpectrumBlocks.SAWBLADE_GRASS.getKey());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.COARSE_DIRT).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.PODZOL).orElseThrow());
		});
		addTag(SpectrumBlockTags.SEMI_PERMEABLE_GLASS, false, appender -> {
			appender.add(SpectrumBlocks.SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.TINTED_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.RADIANT_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.AMETHYST_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.TOPAZ_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.CITRINE_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.ONYX_SEMI_PERMEABLE_GLASS.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_SEMI_PERMEABLE_GLASS.getKey());
		});
		addTag(SpectrumBlockTags.SHALE_CLAYS, false, appender -> {
			appender.add(SpectrumBlocks.SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.TILLED_SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.POLISHED_SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_BRICKS.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_TILES.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_SHALE_CLAY_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_SHALE_CLAY_STAIRS.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.getKey());
			appender.add(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICKS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILES.getKey());
			appender.add(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_SLAB.getKey());
			appender.add(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_STAIRS.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICKS.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILES.getKey());
			appender.add(SpectrumBlocks.SPLINTERSPAWN_INFESTED_SHALE_CLAY.getKey());
		});
		addTag(SpectrumBlockTags.SHIMMERSTONE_LIGHTS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:basalt_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:calcite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stone_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:granite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:diorite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:andesite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deepslate_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blackslag_shimmerstone_light")));
		});
		addTag(SpectrumBlockTags.SHIMMERSTONE_ORES, false, appender -> {
			appender.add(SpectrumBlocks.SHIMMERSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_ORE.getKey());
		});
		addTag(SpectrumBlockTags.SHOOTING_STARS, false, appender -> {
			appender.add(SpectrumBlocks.GLISTERING_SHOOTING_STAR.getKey());
			appender.add(SpectrumBlocks.FIERY_SHOOTING_STAR.getKey());
			appender.add(SpectrumBlocks.COLORFUL_SHOOTING_STAR.getKey());
			appender.add(SpectrumBlocks.PRISTINE_SHOOTING_STAR.getKey());
			appender.add(SpectrumBlocks.GEMSTONE_SHOOTING_STAR.getKey());
		});
		addTag(SpectrumBlockTags.SLABS, false, appender -> {
			appender.add(SpectrumBlocks.SMOOTH_BASALT_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_SLAB.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.CALCITE_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_SLAB.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_SLAB.getKey());
			appender.add(SpectrumBlocks.COBBLED_BLACKSLAG_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_SLAB.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASAL_MARBLE_SLAB.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_SHALE_CLAY_SLAB.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_SLAB.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH_SLAB.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.PYRITE_SLAB.getKey());
			appender.add(SpectrumBlocks.PYRITE_TILE_SLAB.getKey());
		});
		addTag(SpectrumBlockTags.SLATE_NOXCAP_STEMS, false, appender -> {
			appender.add(SpectrumBlocks.SLATE_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.SLATE_NOXCAP_HYPHAE.getKey());
			appender.add(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_HYPHAE.getKey());
		});
		addTag(SpectrumBlockTags.SLUSH, false, appender -> {
			appender.add(SpectrumBlocks.SLUSH.getKey());
			appender.add(SpectrumBlocks.TILLED_SLUSH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
		});
		addTag(SpectrumBlockTags.SLUSHES, false, appender -> {
			appender.add(SpectrumBlocks.SLUSH.getKey());
			appender.add(SpectrumBlocks.TILLED_SLUSH.getKey());
			appender.add(SpectrumBlocks.OVERGROWN_SLUSH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
		});
		addTag(SpectrumBlockTags.SMALL_FLOWERS, false, appender -> {
			appender.add(SpectrumBlocks.RESONANT_LILY.getKey());
			appender.add(SpectrumBlocks.DOOMBLOOM.getKey());
			appender.add(SpectrumBlocks.SWEET_PEA.getKey());
			appender.add(SpectrumBlocks.APRICOTTI.getKey());
			appender.add(SpectrumBlocks.HUMMING_BELL.getKey());
		});
		addTag(SpectrumBlockTags.SNAPPING_IVY_PLANTABLE, false, appender -> {
			appender.addTag(BlockTags.DIRT);
			appender.add(SpectrumBlocks.ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getKey());
		});
		addTag(SpectrumBlockTags.SPIRIT_SALLOW_VINES, false, appender -> {
			appender.add(SpectrumBlocks.CYAN_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.YELLOW_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.BLACK_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.WHITE_SPIRIT_SALLOW_VINES_PLANT.getKey());
			appender.add(SpectrumBlocks.CYAN_SPIRIT_SALLOW_VINES.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SPIRIT_SALLOW_VINES.getKey());
			appender.add(SpectrumBlocks.YELLOW_SPIRIT_SALLOW_VINES.getKey());
			appender.add(SpectrumBlocks.BLACK_SPIRIT_SALLOW_VINES.getKey());
			appender.add(SpectrumBlocks.WHITE_SPIRIT_SALLOW_VINES.getKey());
		});
		addTag(SpectrumBlockTags.SPIRIT_SALLOW_WOOD, false, appender -> {
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_ROOTS.getKey());
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_LOG.getKey());
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_HEART.getKey());
		});
		addTag(SpectrumBlockTags.SPLINTERSPAWN_INFESTED_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.SPLINTERSPAWN_INFESTED_PYRITE.getKey());
			appender.add(SpectrumBlocks.SPLINTERSPAWN_INFESTED_SHALE_CLAY.getKey());
		});
		addTag(SpectrumBlockTags.SPREADS_TO_BLACKSLAG, false, appender -> {
			appender.add(SpectrumBlocks.SAWBLADE_GRASS.getKey());
			appender.add(SpectrumBlocks.SHIMMEL.getKey());
		});
		addTag(SpectrumBlockTags.STAIRS, false, appender -> {
			appender.add(SpectrumBlocks.SMOOTH_BASALT_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.CALCITE_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_STAIRS.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.COBBLED_BLACKSLAG_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_STAIRS.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASAL_MARBLE_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_SHALE_CLAY_STAIRS.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_STAIRS.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_TILE_STAIRS.getKey());
			appender.add(SpectrumBlocks.PYRITE_STAIRS.getKey());
			appender.add(SpectrumBlocks.PYRITE_TILE_STAIRS.getKey());
		});
		addTag(SpectrumBlockTags.STONE_BUTTONS, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_BASALT_BUTTON.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_BUTTON.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.getKey());
		});
		addTag(SpectrumBlockTags.STRIPPED_COLORED_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_black_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_brown_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_cyan_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_green_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_lime_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_magenta_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_orange_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_pink_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_purple_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_red_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_white_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_yellow_log")));
		});
		addTag(SpectrumBlockTags.STRIPPED_COLORED_WOOD, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_black_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_brown_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_cyan_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_green_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_lime_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_magenta_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_orange_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_pink_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_purple_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_red_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_white_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_yellow_wood")));
		});
		addTag(SpectrumBlockTags.STRIPPED_LOGS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_LOGS);
			appender.addTag(SpectrumBlockTags.NOXCAP_STEMS);
			appender.addTag(SpectrumBlockTags.WEEPING_GALA_LOGS);
			appender.add(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.getKey());
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_LOG.getKey());
		});
		addTag(SpectrumBlockTags.STRIPPED_NOXCAP_HYPHAE, false, appender -> {
			appender.add(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_HYPHAE.getKey());
			appender.add(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_HYPHAE.getKey());
			appender.add(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_HYPHAE.getKey());
			appender.add(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_HYPHAE.getKey());
		});
		addTag(SpectrumBlockTags.STRIPPED_NOXCAP_STEMS, false, appender -> {
			appender.add(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_STEM.getKey());
			appender.add(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_STEM.getKey());
		});
		addTag(SpectrumBlockTags.STRIPPED_WOODS, false, appender -> {
			appender.addTag(SpectrumBlockTags.STRIPPED_COLORED_WOOD);
			appender.addTag(SpectrumBlockTags.STRIPPED_NOXCAP_HYPHAE);
			appender.add(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_BASE_SLABS, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_BASALT_SLAB.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_SLAB.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICK_SLAB.getKey());
			appender.add(SpectrumBlocks.BASALT_TILE_SLAB.getKey());
			appender.add(SpectrumBlocks.CALCITE_TILE_SLAB.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_BASES, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_BASALT.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICKS.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICKS.getKey());
			appender.add(SpectrumBlocks.BASALT_TILES.getKey());
			appender.add(SpectrumBlocks.CALCITE_TILES.getKey());
			appender.add(SpectrumBlocks.CRACKED_BASALT_BRICKS.getKey());
			appender.add(SpectrumBlocks.CRACKED_CALCITE_BRICKS.getKey());
			appender.add(SpectrumBlocks.CRACKED_BASALT_TILES.getKey());
			appender.add(SpectrumBlocks.CRACKED_CALCITE_TILES.getKey());
			appender.add(SpectrumBlocks.WHITE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.GRAY_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BLACK_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BROWN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.RED_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.ORANGE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.YELLOW_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIME_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.GREEN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.CYAN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BLUE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.PURPLE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.PINK_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.WHITE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.GRAY_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BLACK_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BROWN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.RED_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.ORANGE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.YELLOW_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIME_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.GREEN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.CYAN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BLUE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.PURPLE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.PINK_SYMBOLIC_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_CHISELED, false, appender -> {
			appender.add(SpectrumBlocks.CHISELED_POLISHED_BASALT.getKey());
			appender.add(SpectrumBlocks.CHISELED_POLISHED_CALCITE.getKey());
			appender.add(SpectrumBlocks.WHITE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.GRAY_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BLACK_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BROWN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.RED_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.ORANGE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.YELLOW_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIME_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.GREEN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.CYAN_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.BLUE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.PURPLE_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.PINK_SYMBOLIC_BASALT.getKey());
			appender.add(SpectrumBlocks.WHITE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.GRAY_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BLACK_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BROWN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.RED_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.ORANGE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.YELLOW_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIME_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.GREEN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.CYAN_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.BLUE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.PURPLE_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.MAGENTA_SYMBOLIC_CALCITE.getKey());
			appender.add(SpectrumBlocks.PINK_SYMBOLIC_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_CRESTS, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_BASALT_CREST.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_CREST.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_DIRT_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SLUSH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
			appender.addTag(SpectrumBlockTags.GROUNDCOVER);
		});
		addTag(SpectrumBlockTags.STRUCTURE_EARLYGAME_RUNES, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.CITRINE_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.AMETHYST_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.CITRINE_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.ONYX_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.ONYX_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CHISELED_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_GEMSTONES, false, appender -> {
			appender.addTag(SpectrumBlockTags.POLISHED_GEMSTONE_BLOCKS);
			appender.addTag(SpectrumBlockTags.CHISELED_GEMSTONE_BLOCKS);
		});
		addTag(SpectrumBlockTags.STRUCTURE_LATEGAME_RUNES, false, appender -> {
			appender.add(SpectrumBlocks.MOONSTONE_ENGRAVED_BASALT.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_ENGRAVED_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_LIGHTS, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_LIGHTS);
		});
		addTag(SpectrumBlockTags.STRUCTURE_MIDGAME_RUNES, false, appender -> {
			appender.add(SpectrumBlocks.ONYX_ENGRAVED_BASALT.getKey());
			appender.add(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_NOTCHED, false, appender -> {
			appender.add(SpectrumBlocks.NOTCHED_POLISHED_BASALT.getKey());
			appender.add(SpectrumBlocks.NOTCHED_POLISHED_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_PILLARS, false, appender -> {
			appender.add(SpectrumBlocks.POLISHED_BASALT_PILLAR.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_PILLAR.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_RUNES, false, appender -> {
			appender.add(SpectrumBlocks.AMETHYST_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.CITRINE_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.ONYX_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CHISELED_BASALT.getKey());
			appender.add(SpectrumBlocks.AMETHYST_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.TOPAZ_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.CITRINE_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.ONYX_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_CHISELED_CALCITE.getKey());
			appender.add(SpectrumBlocks.ONYX_ENGRAVED_BASALT.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_ENGRAVED_BASALT.getKey());
			appender.add(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_ENGRAVED_CALCITE.getKey());
		});
		addTag(SpectrumBlockTags.STRUCTURE_TRANSPARENT, false, appender -> {
			appender.addTag(BlockTags.IMPERMEABLE);
		});
		addTag(SpectrumBlockTags.UNBREAKABLE_MOVABLE, false, appender -> {
			appender.add(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getKey());
		});
		addTag(SpectrumBlockTags.TOPAZ_BUDS, false, appender -> {
			appender.add(SpectrumBlocks.SMALL_TOPAZ_BUD.getKey());
			appender.add(SpectrumBlocks.MEDIUM_TOPAZ_BUD.getKey());
			appender.add(SpectrumBlocks.LARGE_TOPAZ_BUD.getKey());
		});
		addTag(SpectrumBlockTags.TOPAZ_ORES, false, appender -> {
			appender.add(SpectrumBlocks.TOPAZ_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_TOPAZ_ORE.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TOPAZ_ORE.getKey());
		});
		addTag(SpectrumBlockTags.TWILLS, false, appender -> {
			appender.add(SpectrumBlocks.TWILL.getKey());
			appender.add(SpectrumBlocks.BRIGHT_TWILL.getKey());
			appender.add(SpectrumBlocks.JADE_TWILL.getKey());
		});
		addTag(SpectrumBlockTags.UNBREAKABLE, false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS);
			appender.add(SpectrumBlocks.DEEPER_DOWN_PORTAL.getKey());
			appender.add(SpectrumBlocks.DOWNSTONE.getKey());
		});
		addTag(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS, false, appender -> {
			appender.add(SpectrumBlocks.PRESERVATION_CONTROLLER.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_REDSTONE_DETECTOR.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_REDSTONE_EMITTER.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_BRICKS.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_STAIRS.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_WALL.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_SLAB.getKey());
			appender.add(SpectrumBlocks.CONSERVATORY_PORTAL.getKey());
			appender.add(SpectrumBlocks.SHIMMERING_PRESERVATION_BRICKS.getKey());
			appender.add(SpectrumBlocks.POWDER_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.DIKE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.DREAM_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.DEEP_LIGHT_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_GLASS.getKey());
			appender.add(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getKey());
			appender.add(SpectrumBlocks.DIKE_GATE.getKey());
			appender.add(SpectrumBlocks.DREAM_GATE.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_CHEST.getKey());
			appender.add(SpectrumBlocks.DIKE_GATE_FOUNTAIN.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_ROUNDEL.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_BLOCK_DETECTOR.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_REDSTONE_DETECTOR.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_REDSTONE_EMITTER.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_ITEM_BOWL.getKey());
			appender.add(SpectrumBlocks.BLACK_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.BLUE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.BROWN_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.CYAN_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.GRAY_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.GREEN_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.LIGHT_BLUE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.LIGHT_GRAY_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.LIME_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.MAGENTA_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.ORANGE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.PINK_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.PURPLE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.RED_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.WHITE_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.YELLOW_CHISELED_PRESERVATION_STONE.getKey());
			appender.add(SpectrumBlocks.MANXI.getKey());
		});
		addTag(SpectrumBlockTags.UPGRADES, false, appender -> {
			appender.add(SpectrumBlocks.UPGRADE_SPEED.getKey());
			appender.add(SpectrumBlocks.UPGRADE_SPEED2.getKey());
			appender.add(SpectrumBlocks.UPGRADE_SPEED3.getKey());
			appender.add(SpectrumBlocks.UPGRADE_EFFICIENCY.getKey());
			appender.add(SpectrumBlocks.UPGRADE_EFFICIENCY2.getKey());
			appender.add(SpectrumBlocks.UPGRADE_YIELD.getKey());
			appender.add(SpectrumBlocks.UPGRADE_YIELD2.getKey());
			appender.add(SpectrumBlocks.UPGRADE_EXPERIENCE.getKey());
			appender.add(SpectrumBlocks.UPGRADE_EXPERIENCE2.getKey());
		});
		addTag(SpectrumBlockTags.WALLS, false, appender -> {
			appender.add(SpectrumBlocks.SMOOTH_BASALT_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASALT_WALL.getKey());
			appender.add(SpectrumBlocks.BASALT_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.BASALT_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.CALCITE_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_CALCITE_WALL.getKey());
			appender.add(SpectrumBlocks.CALCITE_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.CALCITE_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_WALL.getKey());
			appender.add(SpectrumBlocks.COBBLED_BLACKSLAG_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_BLACKSLAG_WALL.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.BLACKSLAG_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_BASAL_MARBLE_WALL.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.POLISHED_BONE_ASH_WALL.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_BRICK_WALL.getKey());
			appender.add(SpectrumBlocks.BONE_ASH_TILE_WALL.getKey());
			appender.add(SpectrumBlocks.PRESERVATION_WALL.getKey());
			appender.add(SpectrumBlocks.PYRITE_WALL.getKey());
			appender.add(SpectrumBlocks.PYRITE_TILE_WALL.getKey());
		});
		addTag(SpectrumBlockTags.WEEPING_GALA_LOGS, false, appender -> {
			appender.add(SpectrumBlocks.WEEPING_GALA_LOG.getKey());
			appender.add(SpectrumBlocks.WEEPING_GALA_WOOD.getKey());
			appender.add(SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.getKey());
			appender.add(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.getKey());
		});
		addTag(SpectrumBlockTags.WHITE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_white_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_white_wood")));
		});
		addTag(SpectrumBlockTags.WOODEN_BUTTONS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_BUTTONS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_BUTTONS);
			appender.add(SpectrumBlocks.WEEPING_GALA_BUTTON.getKey());
		});
		addTag(SpectrumBlockTags.WOODEN_DOORS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_DOORS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_DOORS);
			appender.add(SpectrumBlocks.WEEPING_GALA_DOOR.getKey());
		});
		addTag(SpectrumBlockTags.WOODEN_FENCES, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_FENCES);
			appender.addTag(SpectrumBlockTags.NOXWOOD_FENCES);
			appender.add(SpectrumBlocks.WEEPING_GALA_FENCE.getKey());
		});
		addTag(SpectrumBlockTags.WOODEN_PRESSURE_PLATES, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_PRESSURE_PLATES);
			appender.addTag(SpectrumBlockTags.NOXWOOD_PRESSURE_PLATES);
			appender.add(SpectrumBlocks.WEEPING_GALA_PRESSURE_PLATE.getKey());
		});
		addTag(SpectrumBlockTags.WOODEN_SLABS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_SLABS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_SLABS);
			appender.add(SpectrumBlocks.WEEPING_GALA_SLAB.getKey());
		});
		addTag(SpectrumBlockTags.WOODEN_STAIRS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_STAIRS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_STAIRS);
			appender.add(SpectrumBlocks.WEEPING_GALA_STAIRS.getKey());
		});
		addTag(SpectrumBlockTags.WOODEN_TRAPDOORS, false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_TRAPDOORS);
			appender.addTag(SpectrumBlockTags.NOXWOOD_TRAPDOORS);
			appender.add(SpectrumBlocks.WEEPING_GALA_TRAPDOOR.getKey());
		});
		addTag(SpectrumBlockTags.WOODY_PLANTS, false, appender -> {
			appender.add(SpectrumBlocks.MOSS_BALL.getKey());
			appender.add(SpectrumBlocks.GIANT_MOSS_BALL.getKey());
		});
		addTag(SpectrumBlockTags.YELLOW_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_yellow_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_yellow_wood")));
		});
	}











	private void addCommonTags() {
		addTag(tag("c:amethyst_blocks"), false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.AMETHYST_BLOCK).orElseThrow());
		});
		addTag(tag("c:amethyst_ores"), false, appender -> {
			appender.addTag(SpectrumBlockTags.AMETHYST_ORES);
		});
		addTag(tag("c:brushable"), false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SUSPICIOUS_SAND).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.SUSPICIOUS_GRAVEL).orElseThrow());
			appender.add(SpectrumBlocks.SUSPICIOUS_ASH.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_BLACK_SLUDGE.getKey());
			appender.add(SpectrumBlocks.SUSPICIOUS_SLUSH.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("the_bumblezone:pile_of_pollen_suspicious")));
		});
		addTag(Tags.Blocks.BUDDING_BLOCKS, false, appender -> {
			appender.addTag(SpectrumBlockTags.BUDDING_BLOCKS);
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("biomemakeover:budding_illunite")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("nomansland:budding_quartzite")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_basalt_ancient_debris")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_basalt_glowstone")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_basalt_gold_nugget")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_basalt_quartz")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_blackstone_ancient_debris")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_blackstone_glowstone")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_blackstone_gold_nugget")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_blackstone_quartz")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_celestite")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_deepslate_diamond")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_deepslate_emerald")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_deepslate_lapis")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_deepslate_redstone")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_diamond")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_echo")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_emerald")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_lapis")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_nether_ancient_debris")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_nether_glowstone")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_nether_gold_nugget")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_nether_quartz")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_pink_topaz")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_prismarine")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_redstone")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_sculk_diamond")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_sculk_emerald")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_sculk_lapis")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_sculk_redstone")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:budding_wrappist")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:budding_subzero_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:budding_therium_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("betterend:budding_smaragdant_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:budding_earth_slime_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:budding_sky_slime_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:budding_ichor_slime_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:budding_ender_slime_crystal")));
		});
		addTag(Tags.Blocks.BUDS, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_BUDS);
			appender.addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_BUDS);
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("nomansland:small_quartzite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("nomansland:medium_quartzite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("nomansland:large_quartzite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("biomemakeover:small_illunite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("biomemakeover:medium_illunite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("biomemakeover:large_illunite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:small_ametrine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:medium_ametrine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:large_ametrine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:small_aquamarine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:medium_aquamarine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:large_aquamarine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:small_jade_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:medium_jade_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:large_jade_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:small_ruby_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:medium_ruby_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:large_ruby_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:small_sapphire_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:medium_sapphire_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:large_sapphire_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:small_topaz_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:medium_topaz_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:large_topaz_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_celestite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_diamond_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_echo_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_emerald_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_lapis_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_nether_ancient_debris_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_nether_glowstone_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_nether_gold_nugget_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_nether_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_pink_topaz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_prismarine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_redstone_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:small_wrappist_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:celestite_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:prismarine_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:lapis_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:emerald_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_gold_nugget_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_glowstone_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_ancient_debris_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:wrappist_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:echo_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:diamond_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:redstone_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_quartz_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_celestite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_diamond_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_echo_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_emerald_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_lapis_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_nether_ancient_debris_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_nether_glowstone_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_nether_gold_nugget_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_nether_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_pink_topaz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_prismarine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_redstone_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:large_wrappist_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_celestite_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_diamond_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_echo_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_emerald_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_lapis_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_nether_ancient_debris_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_nether_glowstone_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_nether_gold_nugget_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_nether_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_pink_topaz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_prismarine_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_redstone_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:medium_wrappist_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:small_emerald_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:small_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:small_echo_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:small_lapis_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:small_gypsum_rose")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:medium_emerald_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:medium_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:medium_echo_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:medium_lapis_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:medium_gypsum_rose")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:large_emerald_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:large_quartz_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:large_echo_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:large_lapis_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:large_gypsum_rose")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:large_subzero_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:medium_subzero_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:small_subzero_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:large_therium_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:medium_therium_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:small_therium_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:small_earth_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:small_sky_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:small_ichor_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:small_ender_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:medium_earth_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:medium_sky_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:medium_ichor_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:medium_ender_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:large_earth_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:large_sky_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:large_ichor_slime_crystal_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:large_ender_slime_crystal_bud")));
		});
		addTag(Tags.Blocks.CHESTS, false, appender -> {
			appender.add(SpectrumBlocks.PRESERVATION_CHEST.getKey());
			appender.add(SpectrumBlocks.HEARTBOUND_CHEST.getKey());
			appender.add(SpectrumBlocks.COMPACTING_CHEST.getKey());
			appender.add(SpectrumBlocks.FABRICATION_CHEST.getKey());
			appender.add(SpectrumBlocks.BLACK_HOLE_CHEST.getKey());
		});
		addTag(tag("c:citrine_blocks"), false, appender -> {
			appender.add(SpectrumBlocks.CITRINE_BLOCK.getKey());
		});
		addTag(tag("c:citrine_ores"), false, appender -> {
			appender.addTag(SpectrumBlockTags.CITRINE_ORES);
		});
		addTag(Tags.Blocks.CLUSTERS, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_CLUSTERS);
			appender.addTag(SpectrumBlockTags.CRYSTALLARIEUM_GROWABLE_CLUSTERS);
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("biomemakeover:illunite_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("nomansland:quartzite_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:ametrine_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:aquamarine_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:jade_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:ruby_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:sapphire_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("mythicupgrades:topaz_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:celestite_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:diamond_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:echo_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:emerald_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:lapis_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_ancient_debris_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_glowstone_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_gold_nugget_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:nether_quartz_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:pink_topaz_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:prismarine_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:redstone_crystal")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geode_plus:wrappist_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:emerald_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:quartz_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:diamond_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:echo_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:lapis_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("geodes:gypsum_rose")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:subzero_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:therium_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("byg:ametrine_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:earth_slime_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:sky_slime_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:ichor_slime_crystal_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("tconstruct:ender_slime_crystal_cluster")));
		});
		addTag(SpectrumBlockTags.C_END_PORTAL_FRAMES, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.END_PORTAL_FRAME).orElseThrow());
			appender.add(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("endrem:ancient_portal_frame")));
		});
		addTag(tag("c:farmland"), false, appender -> {
			appender.add(SpectrumBlocks.SACRED_SOIL.getKey());
			appender.add(SpectrumBlocks.TILLED_SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.TILLED_SLUSH.getKey());
		});
		addTag(tag("c:farmlands"), false, appender -> {
			appender.add(SpectrumBlocks.SACRED_SOIL.getKey());
			appender.add(SpectrumBlocks.TILLED_SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.TILLED_SLUSH.getKey());
		});
		addTag(Tags.Blocks.GLASS_BLOCKS, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_GLASS);
			appender.addTag(SpectrumBlockTags.SEMI_PERMEABLE_GLASS);
			appender.addTag(SpectrumBlockTags.HUMMINGSTONES);
			appender.add(SpectrumBlocks.RADIANT_GLASS.getKey());
		});
		addTag(Tags.Blocks.GLASS_PANES, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_GLASS_PANES);
			appender.add(SpectrumBlocks.HUMMINGSTONE_GLASS_PANE.getKey());
			appender.add(SpectrumBlocks.RADIANT_GLASS_PANE.getKey());
		});
		addTag(Tags.Blocks.HIDDEN_FROM_RECIPE_VIEWERS, false, appender -> {
			appender.add(SpectrumBlocks.MANXI.getKey());
		});
		addTag(SpectrumBlockTags.C_INFESTED_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_COBBLESTONE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_CHISELED_STONE_BRICKS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_CRACKED_STONE_BRICKS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_DEEPSLATE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_STONE).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_MOSSY_STONE_BRICKS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.INFESTED_STONE_BRICKS).orElseThrow());
			appender.add(SpectrumBlocks.INFESTED_BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.SPLINTERSPAWN_INFESTED_PYRITE.getKey());
			appender.add(SpectrumBlocks.SPLINTERSPAWN_INFESTED_SHALE_CLAY.getKey());
		});
		addTag(SpectrumBlockTags.C_LIGHTNING_RODS, false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.LIGHTNING_ROD).orElseThrow());
			appender.addOptionalTag(ResourceLocation.parse("friendsandfoes:lightning_rods"));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:weathered_lightning_rod")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:exposed_lightning_rod")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:oxidized_lightning_rod")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:waxed_lightning_rod")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:waxed_weathered_lightning_rod")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:waxed_exposed_lightning_rod")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("minecraft:waxed_oxidized_lightning_rod")));
		});
		addTag(tag("c:mud"), false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.MUD).orElseThrow());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("regions_unexplored:peat_mud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("regions_unexplored:silt_mud")));
		});
		addTag(tag("c:mushrooms"), false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.RED_MUSHROOM).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.BROWN_MUSHROOM).orElseThrow());
			appender.addTag(SpectrumBlockTags.NOXSHROOMS);
		});
		addTag(tag("c:needs_netherite_tool"), false, appender -> {
			appender.addTag(SpectrumBlockTags.MALACHITE_ORES);
			appender.addTag(SpectrumBlockTags.DRAGONBONE_BLOCKS);
			appender.add(SpectrumBlocks.ROCK_CRYSTAL.getKey());
		});
		addTag(Tags.Blocks.ORE_RATES_DENSE, false, appender -> {
			appender.addTag(SpectrumBlockTags.GEMSTONE_ORES);
			appender.addTag(SpectrumBlockTags.SHIMMERSTONE_ORES);
			appender.addTag(SpectrumBlockTags.AZURITE_ORES);
		});
		addTag(Tags.Blocks.ORE_RATES_SINGULAR, false, appender -> {
			appender.addTag(SpectrumBlockTags.MALACHITE_ORES);
		});
		addTag(Tags.Blocks.ORE_RATES_SPARSE, false, appender -> {
			appender.addTag(SpectrumBlockTags.BLACKSLAG_ORES);
			appender.add(SpectrumBlocks.STRATINE_ORE.getKey());
			appender.add(SpectrumBlocks.PALTAERIA_ORE.getKey());
		});
		addTag(Tags.Blocks.ORES, false, appender -> {
			appender.addTag(BlockTags.COAL_ORES);
			appender.addTag(BlockTags.DIAMOND_ORES);
			appender.addTag(BlockTags.EMERALD_ORES);
			appender.addTag(BlockTags.GOLD_ORES);
			appender.addTag(BlockTags.IRON_ORES);
			appender.addTag(BlockTags.LAPIS_ORES);
			appender.addTag(BlockTags.REDSTONE_ORES);
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.ANCIENT_DEBRIS).orElseThrow());
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.NETHER_QUARTZ_ORE).orElseThrow());
			appender.addTag(SpectrumBlockTags.ORES);
		});
		addTag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE, false, appender -> {
			appender.add(SpectrumBlocks.DEEPSLATE_TOPAZ_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_CITRINE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_AMETHYST_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_ONYX_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_MOONSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_AZURITE_ORE.getKey());
			appender.add(SpectrumBlocks.DEEPSLATE_MALACHITE_ORE.getKey());
		});
		addTag(tag("c:ores_in_ground/end_stone"), false, appender -> {
			appender.add(SpectrumBlocks.PALTAERIA_ORE.getKey());
		});
		addTag(Tags.Blocks.ORES_IN_GROUND_NETHERRACK, false, appender -> {
			appender.add(SpectrumBlocks.STRATINE_ORE.getKey());
		});
		addTag(Tags.Blocks.ORES_IN_GROUND_STONE, false, appender -> {
			appender.add(SpectrumBlocks.TOPAZ_ORE.getKey());
			appender.add(SpectrumBlocks.CITRINE_ORE.getKey());
			appender.add(SpectrumBlocks.AMETHYST_ORE.getKey());
			appender.add(SpectrumBlocks.ONYX_ORE.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.SHIMMERSTONE_ORE.getKey());
			appender.add(SpectrumBlocks.AZURITE_ORE.getKey());
			appender.add(SpectrumBlocks.MALACHITE_ORE.getKey());
		});
		addTag(tag("c:planks_that_burn"), false, appender -> {
			appender.addTag(SpectrumBlockTags.COLORED_PLANKS);
		});
		addTag(Tags.Blocks.RELOCATION_NOT_SUPPORTED, false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
			appender.add(SpectrumBlocks.RUIN.getKey());
			appender.remove(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getKey());
		});
		addTag(Tags.Blocks.SANDS, false, appender -> {
			appender.add(SpectrumBlocks.REDSTONE_SAND.getKey());
			appender.add(SpectrumBlocks.BLACK_MATERIA.getKey());
		});
		addTag(Tags.Blocks.SKULLS, false, appender -> {
			appender.addTag(SpectrumBlockTags.MOB_HEADS);
		});
		addTag(Tags.Blocks.STONES, false, appender -> {
			appender.add(SpectrumBlocks.BLACKSLAG.getKey());
			appender.add(SpectrumBlocks.SHALE_CLAY.getKey());
			appender.add(SpectrumBlocks.BASAL_MARBLE.getKey());
			appender.add(SpectrumBlocks.PYRITE.getKey());
		});
		addTag(Tags.Blocks.STRIPPED_LOGS, false, appender -> {
			appender.addTag(SpectrumBlockTags.STRIPPED_LOGS);
		});
		addTag(Tags.Blocks.STRIPPED_WOODS, false, appender -> {
			appender.addTag(SpectrumBlockTags.STRIPPED_WOODS);
		});
		addTag(tag("c:topaz_blocks"), false, appender -> {
			appender.add(SpectrumBlocks.TOPAZ_BLOCK.getKey());
		});
		addTag(tag("c:topaz_ores"), false, appender -> {
			appender.addTag(SpectrumBlockTags.TOPAZ_ORES);
		});
	}




	private void addNeoForgeTags() {
		addTag(Tags.Blocks.VILLAGER_FARMLANDS, false, appender -> {
			appender.add(SpectrumBlocks.TILLED_SLUSH.getKey());
		});
	}

	private void addAdventureZTags() {
		addTag(tag("adventurez:unbreakable_blocks"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
	}

	private void addAE2Tags() {
		addTag(tag("ae2:blacklisted/annihilation_plane"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
		addTag(tag("ae2:blacklisted/spatial"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
		addTag(tag("ae2:growth_acceleratable"), false, appender -> {
			appender.addTag(SpectrumBlockTags.BUDDING_BLOCKS);
		});
	}

	private void addAnimusTags() {
		addTag(tag("animus:disallow_antilife"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
	}

	private void addAntsTags() {
		addTag(tag("ants:food/colored/oak_black_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_leaves")));
		});
		addTag(tag("ants:food/colored/oak_blue_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_leaves")));
		});
		addTag(tag("ants:food/colored/oak_brown_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_leaves")));
		});
		addTag(tag("ants:food/colored/oak_cyan_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_leaves")));
		});
		addTag(tag("ants:food/colored/oak_gray_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_leaves")));
		});
		addTag(tag("ants:food/colored/oak_green_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_leaves")));
		});
		addTag(tag("ants:food/colored/oak_light_blue_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_leaves")));
		});
		addTag(tag("ants:food/colored/oak_light_gray_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_leaves")));
		});
		addTag(tag("ants:food/colored/oak_lime_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_leaves")));
		});
		addTag(tag("ants:food/colored/oak_magenta_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_leaves")));
		});
		addTag(tag("ants:food/colored/oak_orange_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_leaves")));
		});
		addTag(tag("ants:food/colored/oak_pink_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_leaves")));
			appender.add(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.getKey());
		});
		addTag(tag("ants:food/colored/oak_purple_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_leaves")));
		});
		addTag(tag("ants:food/colored/oak_red_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_leaves")));
		});
		addTag(tag("ants:food/colored/oak_white_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_leaves")));
			appender.add(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.getKey());
		});
		addTag(tag("ants:food/colored/oak_yellow_leaf_food"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_leaves")));
		});
	}

	private void addCoxinhaUtilitiesTags() {
		addTag(tag("coxinhautilities:unboxable"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
	}

	private void addCreateTags() {
		addTag(tag("create:non_movable"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
		addTag(tag("create:solid_crops"), false, appender -> {
			appender.addTag(SpectrumBlockTags.NOXCAP_STEMS);
			appender.addTag(SpectrumBlockTags.NOXCAP_GILLS);
			appender.addTag(SpectrumBlockTags.NOXCAP_BLOCKS);
			appender.add(SpectrumBlocks.GLISTERING_MELON.getKey());
		});
	}

	private void addCreateDragonsPlusTags() {
		addTag(tag("create_dragons_plus:not_applicable_for_polishing"), false, appender -> {
			appender.add(BuiltInRegistries.BLOCK.getResourceKey(Blocks.AMETHYST_BLOCK).orElseThrow());
			appender.add(SpectrumBlocks.CITRINE_BLOCK.getKey());
			appender.add(SpectrumBlocks.TOPAZ_BLOCK.getKey());
			appender.add(SpectrumBlocks.ONYX_BLOCK.getKey());
			appender.add(SpectrumBlocks.MOONSTONE_BLOCK.getKey());
		});
	}

	private void addEasyAnvilsTags() {
		addTag(tag("easyanvils:unaltered_anvils"), false, appender -> {
			appender.add(SpectrumBlocks.BEDROCK_ANVIL.getKey());
		});
	}

	private void addMalumTags() {
		addTag(tag("malum:blighted_blocks"), false, appender -> {
			appender.add(SpectrumBlocks.DECAY_AWAY.getKey());
		});
	}

	private void addMoonlightTags() {
		addTag(tag("moonlight:non_recolorable"), false, appender -> {
			appender.addTag(SpectrumBlockTags.PIGMENT_BLOCKS);
			appender.addTag(SpectrumBlockTags.COLORED_BUTTONS);
			appender.addTag(SpectrumBlockTags.COLORED_FENCE_GATES);
			appender.addTag(SpectrumBlockTags.COLORED_FENCES);
			appender.addTag(SpectrumBlockTags.COLORED_LEAVES);
			appender.addTag(SpectrumBlockTags.COLORED_LOGS);
			appender.addTag(SpectrumBlockTags.COLORED_PLANKS);
			appender.addTag(SpectrumBlockTags.COLORED_PRESSURE_PLATES);
			appender.addTag(SpectrumBlockTags.COLORED_SAPLINGS);
			appender.addTag(SpectrumBlockTags.COLORED_SLABS);
			appender.addTag(SpectrumBlockTags.COLORED_STAIRS);
			appender.addTag(SpectrumBlockTags.COLORED_WOOD);
		});
	}

	private void addOriginsTags() {
		addTag(tag("origins:natural_stone"), false, appender -> {
			appender.addTag(SpectrumBlockTags.BASE_STONE_DEEPER_DOWN);
		});
		addTag(tag("origins:unphasable"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
	}

	private void addSableTags() {
		addTag(tag("sable:super_heavy"), false, appender -> {
			appender.add(SpectrumBlocks.DRAGONBONE.getKey());
			appender.add(SpectrumBlocks.CRACKED_DRAGONBONE.getKey());
		});
		addTag(tag("sable:super_light"), false, appender -> {
			appender.addTag(Tags.Blocks.CLUSTERS);
			appender.addTag(Tags.Blocks.BUDS);
			appender.add(SpectrumBlocks.MOSS_BALL.getKey());
			appender.add(SpectrumBlocks.GIANT_MOSS_BALL.getKey());
			appender.add(SpectrumBlocks.VARIA_SPROUT.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_STEM.getKey());
			appender.add(SpectrumBlocks.JADEITE_LOTUS_FLOWER.getKey());
		});
	}

	private void addSpelunkeryTags() {
		addTag(tag("spelunkery:blast_miner_immune"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
	}

	private void addSupplementariesTags() {
		addTag(tag("supplementaries:non_cleanable"), false, appender -> {
			appender.addTag(SpectrumBlockTags.PIGMENT_BLOCKS);
			appender.addTag(SpectrumBlockTags.COLORED_BUTTONS);
			appender.addTag(SpectrumBlockTags.COLORED_FENCE_GATES);
			appender.addTag(SpectrumBlockTags.COLORED_FENCES);
			appender.addTag(SpectrumBlockTags.COLORED_LEAVES);
			appender.addTag(SpectrumBlockTags.COLORED_LOGS);
			appender.addTag(SpectrumBlockTags.COLORED_PLANKS);
			appender.addTag(SpectrumBlockTags.COLORED_PRESSURE_PLATES);
			appender.addTag(SpectrumBlockTags.COLORED_SAPLINGS);
			appender.addTag(SpectrumBlockTags.COLORED_SLABS);
			appender.addTag(SpectrumBlockTags.COLORED_STAIRS);
			appender.addTag(SpectrumBlockTags.COLORED_WOOD);
		});
		addTag(tag("supplementaries:un_rotatable"), false, appender -> {
			appender.addTag(SpectrumBlockTags.UNBREAKABLE);
		});
	}

	private void addTheBumblezoneTags() {
		addTag(tag("the_bumblezone:essence/life/force_disallowed_dead_bush_revives_to"), false, appender -> {
			appender.add(SpectrumBlocks.OMINOUS_SAPLING.getKey());
		});
		addTag(tag("the_bumblezone:essence/life/is_dead_bush"), false, appender -> {
			appender.add(SpectrumBlocks.SAG_LEAF.getKey());
			appender.add(SpectrumBlocks.SAG_BUBBLE.getKey());
			appender.add(SpectrumBlocks.SMALL_SAG_BUBBLE.getKey());
		});
		addTag(tag("the_bumblezone:hanging_garden/forced_disallowed_flowers"), false, appender -> {
			appender.add(SpectrumBlocks.RESONANT_LILY.getKey());
			appender.add(SpectrumBlocks.AMARANTH_BUSHEL.getKey());
			appender.add(SpectrumBlocks.BLOOD_ORCHID.getKey());
			appender.add(SpectrumBlocks.DOOMBLOOM.getKey());
		});
		addTag(tag("the_bumblezone:sempiternal_sanctum/forced_disallowed_flowers"), false, appender -> {
			appender.add(SpectrumBlocks.RESONANT_LILY.getKey());
			appender.add(SpectrumBlocks.AMARANTH_BUSHEL.getKey());
			appender.add(SpectrumBlocks.BLOOD_ORCHID.getKey());
			appender.add(SpectrumBlocks.DOOMBLOOM.getKey());
		});
	}

}
