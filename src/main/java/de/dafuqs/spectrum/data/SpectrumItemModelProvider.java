package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullType;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;

public class SpectrumItemModelProvider extends ItemModelProvider {

	public SpectrumItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, "spectrum", existingFileHelper);
	}

	@Override
	protected void registerModels() {
		registerModelGroup00();
		registerModelGroup01();
		registerModelGroup02();
		registerModelGroup03();
		registerModelGroup04();
		registerModelGroup05();
		registerModelGroup06();
		registerModelGroup07();
		registerModelGroup08();
		registerModelGroup09();
		registerModelGroup10();
		registerModelGroup11();
		registerModelGroup12();
		registerModelGroup13();
		registerModelGroup14();
		registerModelGroup15();
		registerModelGroup16();
		registerModelGroup17();
		registerModelGroup18();
		registerModelGroup19();
		registerModelGroup20();
		registerModelGroup21();
		registerModelGroup22();
		registerModelGroup23();
		registerModelGroup24();
		registerModelGroup25();
		registerModelGroup26();
		registerModelGroup27();
		registerModelGroup28();
		registerModelGroup29();
		registerModelGroup30();
		registerModelGroup31();
		registerModelGroup32();
		registerModelGroup33();
		registerModelGroup34();
		registerModelGroup35();
		registerModelGroup36();
		registerModelGroup37();
		registerModelGroup38();
		registerModelGroup39();
		registerSpawnEggModels();
		registerBannerPatternModels();
		registerHandheldModels();
		registerColorModels();
		registerClusterModels();
		registerMediumBudModels();
		registerSkullModels();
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
			String colorName = color.getID().getPath();
			simpleBlockItem(modLoc(colorName + "_block"));
			withExistingParent(modLoc(colorName + "_button").toString(), modLoc("block/" + colorName + "_button_inventory"));
			simpleBlockItem(modLoc(colorName + "_chiseled_preservation_stone"));
			basicItem(BuiltInRegistries.ITEM.get(modLoc(colorName + "_door")));
			withExistingParent(modLoc(colorName + "_fence").toString(), modLoc("block/" + colorName + "_fence_inventory"));
			simpleBlockItem(modLoc(colorName + "_fence_gate"));
			simpleBlockItem(modLoc(colorName + "_glowblock"));
			simpleBlockItem(modLoc(colorName + "_grass_block"));
			withExistingParent(modLoc(colorName + "_hanging_sign").toString(), mcLoc("item/generated")).texture("layer0", "item/" + colorName + "_hanging_sign");
			simpleBlockItem(modLoc(colorName + "_lamp"));
			simpleBlockItem(modLoc(colorName + "_leaves"));
			simpleBlockItem(modLoc(colorName + "_log"));
			basicItem(BuiltInRegistries.ITEM.get(modLoc(colorName + "_pigment")));
			simpleBlockItem(modLoc(colorName + "_planks"));
			simpleBlockItem(modLoc(colorName + "_pressure_plate"));
			withExistingParent(modLoc(colorName + "_sapling").toString(), mcLoc("item/generated")).texture("layer0", "block/" + colorName + "_sapling");
			withExistingParent(modLoc(colorName + "_short_grass").toString(), mcLoc("item/generated")).texture("layer0", "block/" + colorName + "_short_grass");
			withExistingParent(modLoc(colorName + "_sign").toString(), mcLoc("item/generated")).texture("layer0", "item/" + colorName + "_sign");
			simpleBlockItem(modLoc(colorName + "_slab"));
			simpleBlockItem(modLoc(colorName + "_spore_blossom"));
			simpleBlockItem(modLoc(colorName + "_stairs"));
			withExistingParent(modLoc(colorName + "_symbolic_basalt").toString(), modLoc("block/" + colorName + "_symbolic_basalt_1"));
			withExistingParent(modLoc(colorName + "_symbolic_calcite").toString(), modLoc("block/" + colorName + "_symbolic_calcite_1"));
			withExistingParent(modLoc(colorName + "_tall_grass").toString(), mcLoc("item/generated")).texture("layer0", "block/" + colorName + "_tall_grass_top");
			withExistingParent(modLoc(colorName + "_trapdoor").toString(), modLoc("block/" + colorName + "_trapdoor_bottom"));
			simpleBlockItem(modLoc(colorName + "_wood"));
			simpleBlockItem(modLoc("stripped_" + colorName + "_log"));
			simpleBlockItem(modLoc("stripped_" + colorName + "_wood"));
		}
	}

	private void registerSpawnEggModels() {
		for (var item : List.of(
				SpectrumItems.EGG_LAYING_WOOLY_PIG_SPAWN_EGG,
				SpectrumItems.PRESERVATION_TURRET_SPAWN_EGG,
				SpectrumItems.KINDLING_SPAWN_EGG,
				SpectrumItems.LIZARD_SPAWN_EGG,
				SpectrumItems.ERASER_SPAWN_EGG,
				SpectrumItems.MARROW_SPAWN_EGG,
				SpectrumItems.SPLINTERSPAWN_SPAWN_EGG,
				SpectrumItems.KOI_SPAWN_EGG,
				SpectrumItems.CRAWFISH_SPAWN_EGG
		)) {
			spawnEggItem(item.get());
		}
	}

	private void registerBannerPatternModels() {
		for (var item : List.of(
				SpectrumItems.LOGO_BANNER_PATTERN,
				SpectrumItems.AMETHYST_SHARD_BANNER_PATTERN,
				SpectrumItems.AMETHYST_CLUSTER_BANNER_PATTERN,
				SpectrumItems.ASTROLOGER_BANNER_PATTERN,
				SpectrumItems.VELVET_ASTROLOGER_BANNER_PATTERN,
				SpectrumItems.POISONBLOOM_BANNER_PATTERN,
				SpectrumItems.DEEP_LIGHT_BANNER_PATTERN
		)) {
			withExistingParent(item.getId().toString(), mcLoc("item/creeper_banner_pattern"));
		}
	}

	private void registerSkullModels() {
		for (SpectrumSkullType type : SpectrumSkullType.values()) {
			withExistingParent(modLoc(type.getSerializedName() + "_head").toString(), mcLoc("item/template_skull"));
		}
	}

	private void registerHandheldModels() {
		handheldItem(SpectrumItems.ARCHITECTS_STAFF.get());
		handheldItem(SpectrumItems.BEDROCK_AXE.get());
		handheldItem(SpectrumItems.BEDROCK_HOE.get());
		handheldItem(SpectrumItems.BEDROCK_PICKAXE.get());
		handheldItem(SpectrumItems.BEDROCK_SHOVEL.get());
		handheldItem(SpectrumItems.BEDROCK_SWORD.get());
		withExistingParent(modLoc("bedrock_fishing_rod").toString(), mcLoc("item/handheld_rod")).texture("layer0", "item/bedrock_fishing_rod");
		getBuilder("bedrock_fishing_rod").override()
				.predicate(ResourceLocation.parse("minecraft:cast"), 1.0F)
				.model(getExistingFile(modLoc("item/bedrock_fishing_rod_cast"))).end();
		handheldItem(SpectrumItems.CONSTRUCTORS_STAFF.get());
		withExistingParent(modLoc("draconic_twinsword_phantom").toString(), mcLoc("item/handheld")).texture("layer0", "item/draconic_twinsword_phantom");
		withExistingParent(modLoc("dragon_talon_phantom").toString(), mcLoc("item/handheld")).texture("layer0", "item/dragon_talon_phantom");
		handheldItem(SpectrumItems.DRAGONRENDING_PICKAXE.get());
		withExistingParent(modLoc("lagoon_rod").toString(), mcLoc("item/handheld_rod")).texture("layer0", "item/lagoon_rod");
		getBuilder("lagoon_rod").override()
				.predicate(ResourceLocation.parse("minecraft:cast"), 1.0F)
				.model(getExistingFile(modLoc("item/lagoon_rod_cast"))).end();
		handheldItem(SpectrumItems.LUCKY_PICKAXE.get());
		withExistingParent(modLoc("molten_rod").toString(), mcLoc("item/handheld_rod")).texture("layer0", "item/molten_rod");
		getBuilder("molten_rod").override()
				.predicate(ResourceLocation.parse("minecraft:cast"), 1.0F)
				.model(getExistingFile(modLoc("item/molten_rod_cast"))).end();
		handheldItem(SpectrumItems.MULTITOOL.get());
		handheldItem(SpectrumItems.NATURES_STAFF.get());
		withExistingParent(modLoc("natures_staff_use").toString(), mcLoc("item/handheld")).texture("layer0", "item/natures_staff");
		getBuilder("natures_staff").override()
				.predicate(ResourceLocation.parse("minecraft:in_use"), 1.0F)
				.model(getBuilder("natures_staff_use")).end();
		handheldItem(SpectrumItems.NIGHTFALLS_BLADE.get());
		handheldItem(SpectrumItems.OBLIVION_PICKAXE.get());
		handheldItem(SpectrumItems.PAINTBRUSH.get());
		withExistingParent(modLoc("paintbrush_tinted").toString(), mcLoc("item/handheld"))
				.texture("layer0", "item/paintbrush")
				.texture("layer1", "item/paintbrush_tint");
		getBuilder("paintbrush").override()
				.predicate(ResourceLocation.parse("minecraft:has_ink_color"), 1.0F)
				.model(getBuilder("paintbrush_tinted")).end();
		handheldItem(SpectrumItems.PIPE_BOMB.get());
		handheldItem(modLoc("pipe_bomb_armed"));
		getBuilder("pipe_bomb").override()
				.predicate(ResourceLocation.parse("minecraft:armed"), 1.0F)
				.model(getBuilder("pipe_bomb_armed")).end();
		handheldItem(SpectrumItems.RADIANCE_STAFF.get());
		withExistingParent(modLoc("radiance_staff_use").toString(), mcLoc("item/handheld")).texture("layer0", "item/radiance_staff");
		getBuilder("radiance_staff").override()
				.predicate(ResourceLocation.parse("minecraft:in_use"), 1.0F)
				.model(getBuilder("radiance_staff_use")).end();
		handheldItem(SpectrumItems.RAZOR_FALCHION.get());
		handheldItem(SpectrumItems.RESONANT_PICKAXE.get());
		handheldItem(SpectrumItems.STAFF_OF_REMEMBRANCE.get());
		handheldItem(modLoc("staff_of_remembrance_use"));
		getBuilder("staff_of_remembrance").override()
				.predicate(ResourceLocation.parse("minecraft:in_use"), 1.0F)
				.model(getBuilder("staff_of_remembrance_use")).end();
		handheldItem(SpectrumItems.TENDER_PICKAXE.get());
	}

	private void registerClusterModels() {
		for (String gemstone : List.of(
				"azurite", "bismuth", "bloodstone", "certus_quartz", "citrine", "coal", "copper", "diamond", "echo", "emerald", "fluix", "globette",
				"globette_end", "globette_nether", "glowstone", "gold", "iron", "lapis", "malachite", "moonstone", "netherite_scrap", "onyx", "prismarine",
				"quartz", "redstone", "topaz", "zinc"
		)) {
			registerClusterModel("small_" + gemstone + "_bud", "small_bud");
			registerClusterModel("large_" + gemstone + "_bud", "large_bud");
			registerClusterModel(gemstone + "_cluster", "cluster");
		}
	}

	private void registerMediumBudModels() {
		for (String gemstone : List.of("citrine", "moonstone", "onyx", "topaz")) {
			registerClusterModel("medium_" + gemstone + "_bud", "medium_bud");
		}
	}

	private void registerClusterModel(String name, String template) {
		withExistingParent(modLoc(name).toString(), modLoc("templates_item/" + template))
				.texture("layer0", "block/" + name);
	}

	private void registerModelGroup00() {
		basicItem(SpectrumItems.AETHER_GRACED_NECTAR_GLOVES.get());
		basicItem(SpectrumItems.AETHER_VESTIGES.get());
		basicItem(SpectrumItems.ALOE_LEAF.get());
		basicItem(SpectrumBlocks.AMARANTH_BUSHEL.get().asItem());
		basicItem(SpectrumItems.AMARANTH_GRAINS.get());
		simpleBlockItem(SpectrumBlocks.AMETHYST_BASALT_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.AMETHYST_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.AMETHYST_CALCITE_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.AMETHYST_CHIME.getId());
		simpleBlockItem(SpectrumBlocks.AMETHYST_CHISELED_BASALT.getId());
		simpleBlockItem(SpectrumBlocks.AMETHYST_CHISELED_CALCITE.getId());
		simpleBlockItem(SpectrumBlocks.AMETHYST_GLASS.getId());
		basicItem(SpectrumItems.AMETHYST_GLASS_ARROW.get());
		withExistingParent(SpectrumBlocks.AMETHYST_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/amethyst_glass");
		simpleBlockItem(SpectrumBlocks.AMETHYST_ORE.getId());
		simpleBlockItem(SpectrumBlocks.AMETHYST_PILLAR.getId());
		basicItem(SpectrumItems.AMETHYST_POWDER.get());
		simpleBlockItem(SpectrumBlocks.AMETHYST_POWDER_BLOCK.getId());
		withExistingParent(SpectrumBlocks.AMETHYST_PYLON.getId().toString(), modLoc("block/amethyst_pylon_head"));
		basicItem(SpectrumItems.AMETHYST_ROCK_CANDY.get());
		withExistingParent(SpectrumBlocks.AMETHYST_SEMI_PERMEABLE_GLASS.getId().toString(), modLoc("block/amethyst_glass"));
		basicItem(SpectrumItems.AMETHYST_SUGAR_STICK.get());
		simpleBlockItem(SpectrumBlocks.ANCIENT_CHISELED_POLISHED_BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.ANDESITE_SHIMMERSTONE_LIGHT.getId());
		withExistingParent(SpectrumBlocks.APRICOTTI.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/apricotti");
		basicItem(SpectrumItems.AQUA_REGIA.get());
		basicItem(SpectrumItems.ARTISANS_ATLAS.get());
		basicItem(SpectrumItems.ARTISTS_PALETTE.get());
		simpleBlockItem(SpectrumBlocks.ASH.getId());
		basicItem(SpectrumItems.ASH_FLAKES.get());
		withExistingParent(SpectrumBlocks.ASH_PILE.getId().toString(), modLoc("block/ash_pile_height2"));
		simpleBlockItem(SpectrumBlocks.ASHEN_BLACKSLAG.getId());
		basicItem(SpectrumItems.ASHEN_CIRCLET.get());
		withExistingParent("ashen_circlet_cooldown", mcLoc("item/generated")).texture("layer0", "item/ashen_circlet_cooldown");
		getBuilder("ashen_circlet").override()
				.predicate(ResourceLocation.parse("minecraft:cooldown"), 1.0F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:item/ashen_circlet_cooldown"))).end();
		basicItem(SpectrumItems.ASHEN_TART.get());
		withExistingParent(SpectrumBlocks.AXOLOTL_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.AZALEA_TEA.get());
		basicItem(SpectrumItems.AZURE_DIKE_BELT.get());
		basicItem(SpectrumItems.AZURE_DIKE_RING.get());
		basicItem(SpectrumItems.AZURESQUE_DIKE_CORE.get());
		simpleBlockItem(SpectrumBlocks.AZURITE_BRICKS.getId());
		basicItem(SpectrumItems.AZURITE_GLASS_AMPOULE.get());
		simpleBlockItem(SpectrumBlocks.AZURITE_ORE.getId());
		basicItem(SpectrumItems.BAG_OF_HOLDING.get());
		basicItem(SpectrumItems.BAGNUN.get());
		basicItem(SpectrumItems.BANYASH.get());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_BRICK_STAIRS.getId());
		withExistingParent(SpectrumBlocks.BASAL_MARBLE_BRICK_WALL.getId().toString(), modLoc("block/basal_marble_brick_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_TILE_STAIRS.getId());
		withExistingParent(SpectrumBlocks.BASAL_MARBLE_TILE_WALL.getId().toString(), modLoc("block/basal_marble_tile_wall_inventory"));
		withExistingParent(SpectrumBlocks.BASAL_MARBLE_TILES.getId().toString(), modLoc("block/basal_marble_tiles"));
		withExistingParent(SpectrumBlocks.BASAL_MARBLE_WALL.getId().toString(), modLoc("block/basal_marble_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.BASALT_BRICK_SLAB.getId());
	}

	private void registerModelGroup01() {
		simpleBlockItem(SpectrumBlocks.BASALT_BRICK_STAIRS.getId());
		withExistingParent(SpectrumBlocks.BASALT_BRICK_WALL.getId().toString(), modLoc("block/basalt_brick_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.BASALT_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.BASALT_SHIMMERSTONE_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.BASALT_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BASALT_TILE_STAIRS.getId());
		withExistingParent(SpectrumBlocks.BASALT_TILE_WALL.getId().toString(), modLoc("block/basalt_tile_wall_inventory"));
		withExistingParent(SpectrumBlocks.BASALT_TILES.getId().toString(), modLoc("block/basalt_tiles"));
		withExistingParent(SpectrumBlocks.BAT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.BEDROCK_ANVIL.getId().toString(), modLoc("block/bedrock_anvil"));
		basicItem(SpectrumItems.BEDROCK_BOOTS.get());
		basicItem(SpectrumItems.BEDROCK_CHESTPLATE.get());
		basicItem(SpectrumItems.BEDROCK_DUST.get());
		simpleBlockItem(SpectrumBlocks.BEDROCK_DUST_BLOCK.getId());
		basicItem(SpectrumItems.BEDROCK_HELMET.get());
		basicItem(SpectrumItems.BEDROCK_LEGGINGS.get());
		basicItem(SpectrumItems.BEDROCK_SHEARS.get());
		withExistingParent(SpectrumBlocks.BEE_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.BERLINER.get());
		simpleBlockItem(SpectrumBlocks.BISMUTH_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.BISMUTH_BRICKS.getId());
		basicItem(SpectrumItems.BISMUTH_CRYSTAL.get());
		basicItem(SpectrumItems.BISMUTH_FLAKE.get());
		simpleBlockItem(SpectrumBlocks.BLACK_HOLE_CHEST.getId());
		simpleBlockItem(SpectrumBlocks.BLACK_MATERIA.getId());
		simpleBlockItem(SpectrumBlocks.BLACK_SLUDGE.getId());
		withExistingParent("blackest_lotus", mcLoc("item/generated")).texture("layer0", "item/blackest_lotus");
		simpleBlockItem(SpectrumBlocks.BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG_AMETHYST_ORE.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG_AZURITE_ORE.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG_BRICK_STAIRS.getId());
		withExistingParent(SpectrumBlocks.BLACKSLAG_BRICK_WALL.getId().toString(), modLoc("block/blackslag_brick_wall_inventory"));
	}

	private void registerModelGroup02() {
		withExistingParent(SpectrumBlocks.BLACKSLAG_BRICKS.getId().toString(), modLoc("block/blackslag_bricks"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_CITRINE_ORE.getId().toString(), modLoc("block/blackslag_citrine_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_COAL_ORE.getId().toString(), modLoc("block/blackslag_coal_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_COPPER_ORE.getId().toString(), modLoc("block/blackslag_copper_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_DIAMOND_ORE.getId().toString(), modLoc("block/blackslag_diamond_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_EMERALD_ORE.getId().toString(), modLoc("block/blackslag_emerald_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_GOLD_ORE.getId().toString(), modLoc("block/blackslag_gold_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_IRON_ORE.getId().toString(), modLoc("block/blackslag_iron_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_LAPIS_ORE.getId().toString(), modLoc("block/blackslag_lapis_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.getId().toString(), modLoc("block/blackslag_malachite_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_MOONSTONE_ORE.getId().toString(), modLoc("block/blackslag_moonstone_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_ONYX_ORE.getId().toString(), modLoc("block/blackslag_onyx_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_REDSTONE_ORE.getId().toString(), modLoc("block/blackslag_redstone_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/blackslag_shimmerstone_light"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_ORE.getId().toString(), modLoc("block/blackslag_shimmerstone_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_SLAB.getId().toString(), modLoc("block/blackslag_slab"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_STAIRS.getId().toString(), modLoc("block/blackslag_stairs"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TILE_SLAB.getId().toString(), modLoc("block/blackslag_tile_slab"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TILE_STAIRS.getId().toString(), modLoc("block/blackslag_tile_stairs"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TILE_WALL.getId().toString(), modLoc("block/blackslag_tile_wall_inventory"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TILES.getId().toString(), modLoc("block/blackslag_tiles"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TOPAZ_ORE.getId().toString(), modLoc("block/blackslag_topaz_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_WALL.getId().toString(), modLoc("block/blackslag_wall_inventory"));
		withExistingParent(SpectrumBlocks.BLAZE_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.BLAZING_CRYSTAL.getId().toString(), modLoc("block/blazing_crystal"));
		withExistingParent(SpectrumBlocks.BLOCK_BREAKER.getId().toString(), modLoc("block/block_breaker"));
		withExistingParent(SpectrumBlocks.BLOCK_DETECTOR.getId().toString(), modLoc("block/block_detector"));
		basicItem(SpectrumItems.BLOCK_FLOODER.get());
		withExistingParent(SpectrumBlocks.BLOCK_PLACER.getId().toString(), modLoc("block/block_placer"));
		withExistingParent(SpectrumBlocks.BLOOD_ORCHID.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/blood_orchid5");
		basicItem(SpectrumItems.BLOOD_ORCHID_PETAL.get());
		basicItem(SpectrumItems.BLOODBOIL_SYRUP.get());
		withExistingParent(SpectrumBlocks.BLOODSTONE_BRICKS.getId().toString(), modLoc("block/bloodstone_bricks"));
		basicItem(SpectrumItems.BLOODSTONE_GLASS_AMPOULE.get());
	}

	private void registerModelGroup03() {
		basicItem(SpectrumItems.BODACIOUS_BERRY_BAR.get());
		basicItem(SpectrumItems.BONE_ASH.get());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.getId());
		withExistingParent(SpectrumBlocks.BONE_ASH_BRICK_WALL.getId().toString(), modLoc("block/bone_ash_brick_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.BONE_ASH_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_SHINGLES.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_TILE_STAIRS.getId());
		withExistingParent(SpectrumBlocks.BONE_ASH_TILE_WALL.getId().toString(), modLoc("block/bone_ash_tile_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.BONE_ASH_TILES.getId());
		basicItem(SpectrumItems.BOTTLE_OF_DECAY_AWAY.get());
		basicItem(SpectrumItems.BOTTLE_OF_FADING.get());
		basicItem(SpectrumItems.BOTTLE_OF_FAILING.get());
		basicItem(SpectrumItems.BOTTLE_OF_FORFEITURE.get());
		basicItem(SpectrumItems.BOTTLE_OF_RUIN.get());
		withExistingParent(SpectrumBlocks.BOTTOMLESS_BUNDLE.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_empty");
		withExistingParent("bottomless_bundle_empty_locked", mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_empty_locked");
		withExistingParent("bottomless_bundle_filled", mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_filled");
		withExistingParent("bottomless_bundle_filled_locked", mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_filled_locked");
		getBuilder("bottomless_bundle").override()
				.predicate(ResourceLocation.parse("minecraft:filled"), 1.0F)
				.predicate(ResourceLocation.parse("minecraft:locked"), 0.0F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:item/bottomless_bundle_filled"))).end();
		getBuilder("bottomless_bundle").override()
				.predicate(ResourceLocation.parse("minecraft:filled"), 0.0F)
				.predicate(ResourceLocation.parse("minecraft:locked"), 1.0F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:item/bottomless_bundle_empty_locked"))).end();
		getBuilder("bottomless_bundle").override()
				.predicate(ResourceLocation.parse("minecraft:filled"), 1.0F)
				.predicate(ResourceLocation.parse("minecraft:locked"), 1.0F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:item/bottomless_bundle_filled_locked"))).end();
		basicItem(SpectrumItems.BREWERS_HANDBOOK.get());
		basicItem(SpectrumItems.BRISTLE_MEAD.get());
		withExistingParent(SpectrumBlocks.BRISTLE_SPROUTS.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/bristle_sprouts_1");
		basicItem(SpectrumItems.BUCKET_OF_ERASER.get());
		basicItem(SpectrumItems.BUCKET_OF_KOI.get());
		simpleBlockItem(SpectrumBlocks.BUDDING_CITRINE.getId());
		simpleBlockItem(SpectrumBlocks.BUDDING_MOONSTONE.getId());
		simpleBlockItem(SpectrumBlocks.BUDDING_ONYX.getId());
		simpleBlockItem(SpectrumBlocks.BUDDING_TOPAZ.getId());
		simpleBlockItem(SpectrumBlocks.CALCITE_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.CALCITE_BRICK_STAIRS.getId());
		withExistingParent(SpectrumBlocks.CALCITE_BRICK_WALL.getId().toString(), modLoc("block/calcite_brick_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.CALCITE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.CALCITE_SHIMMERSTONE_LIGHT.getId());
	}

	private void registerModelGroup04() {
		simpleBlockItem(SpectrumBlocks.CALCITE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.CALCITE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.CALCITE_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.CALCITE_TILE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.CALCITE_TILES.getId());
		withExistingParent(SpectrumBlocks.CALCITE_WALL.getId().toString(), modLoc("block/calcite_wall_inventory"));
		withExistingParent(SpectrumBlocks.CAT_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.CHAUVE_SOURIS_AU_VIN.get());
		basicItem(SpectrumItems.CHEONG.get());
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXCAP_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXCAP_GILLS.getId());
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXCAP_HYPHAE.getId());
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXCAP_STEM.getId());
		withExistingParent(SpectrumBlocks.CHESTNUT_NOXSHROOM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/chestnut_noxshroom_type_1");
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXWOOD_AMPHORA.getId());
		withExistingParent(SpectrumBlocks.CHESTNUT_NOXWOOD_BUTTON.getId().toString(), modLoc("block/chestnut_noxwood_button_inventory"));
		basicItem(SpectrumBlocks.CHESTNUT_NOXWOOD_DOOR.get().asItem());
		withExistingParent(SpectrumBlocks.CHESTNUT_NOXWOOD_FENCE.getId().toString(), modLoc("block/chestnut_noxwood_fence_inventory"));
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXWOOD_FENCE_GATE.getId());
		withExistingParent("chestnut_noxwood_hanging_sign", mcLoc("item/generated")).texture("layer0", "item/chestnut_noxwood_hanging_sign");
		withExistingParent(SpectrumBlocks.CHESTNUT_NOXWOOD_LAMP.getId().toString(), modLoc("block/chestnut_noxwood_lamp_off"));
		withExistingParent(SpectrumBlocks.CHESTNUT_NOXWOOD_LANTERN.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/chestnut_noxwood_lantern_item");
		withExistingParent(SpectrumBlocks.CHESTNUT_NOXWOOD_LIGHT.getId().toString(), modLoc("block/chestnut_noxwood_light"));
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXWOOD_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXWOOD_PLANKS.getId());
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXWOOD_PRESSURE_PLATE.getId());
		withExistingParent("chestnut_noxwood_sign", mcLoc("item/generated")).texture("layer0", "item/chestnut_noxwood_sign");
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXWOOD_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.CHESTNUT_NOXWOOD_STAIRS.getId());
		withExistingParent(SpectrumBlocks.CHESTNUT_NOXWOOD_TRAPDOOR.getId().toString(), modLoc("block/chestnut_noxwood_trapdoor_bottom"));
		withExistingParent(SpectrumBlocks.CHICKEN_IDOL.getId().toString(), modLoc("block/mob_block"));
		simpleBlockItem(SpectrumBlocks.CHISELED_AMETHYST.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_AMETHYST_GLASS.getId());
		withExistingParent(SpectrumBlocks.CHISELED_AMETHYST_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/chiseled_amethyst_glass");
		simpleBlockItem(SpectrumBlocks.CHISELED_CITRINE.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_CITRINE_GLASS.getId());
		withExistingParent(SpectrumBlocks.CHISELED_CITRINE_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/chiseled_citrine_glass");
		simpleBlockItem(SpectrumBlocks.CHISELED_MOONSTONE.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_MOONSTONE_GLASS.getId());
		withExistingParent(SpectrumBlocks.CHISELED_MOONSTONE_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/chiseled_moonstone_glass");
		simpleBlockItem(SpectrumBlocks.CHISELED_ONYX.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_ONYX_GLASS.getId());
		withExistingParent(SpectrumBlocks.CHISELED_ONYX_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/chiseled_onyx_glass");
		simpleBlockItem(SpectrumBlocks.CHISELED_POLISHED_BASALT.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_POLISHED_BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_POLISHED_CALCITE.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_TOPAZ.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_TOPAZ_GLASS.getId());
		withExistingParent(SpectrumBlocks.CHISELED_TOPAZ_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/chiseled_topaz_glass");
		basicItem(SpectrumItems.CHRYSOCOLLA.get());
		simpleBlockItem(SpectrumBlocks.CINDERHEARTH.getId());
		basicItem(SpectrumItems.CINDERHEARTH_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.CIRCLET_OF_ARROGANCE.get());
		simpleBlockItem(SpectrumBlocks.CITRINE_BASALT_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.CITRINE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.CITRINE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.CITRINE_CALCITE_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.CITRINE_CHIME.getId());
		simpleBlockItem(SpectrumBlocks.CITRINE_CHISELED_BASALT.getId());
	}

	private void registerModelGroup05() {
		withExistingParent(SpectrumBlocks.CITRINE_CHISELED_CALCITE.getId().toString(), modLoc("block/citrine_chiseled_calcite"));
		withExistingParent(SpectrumBlocks.CITRINE_GLASS.getId().toString(), modLoc("block/citrine_glass"));
		basicItem(SpectrumItems.CITRINE_GLASS_ARROW.get());
		withExistingParent(SpectrumBlocks.CITRINE_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/citrine_glass");
		withExistingParent(SpectrumBlocks.CITRINE_ORE.getId().toString(), modLoc("block/citrine_ore"));
		withExistingParent(SpectrumBlocks.CITRINE_PILLAR.getId().toString(), modLoc("block/citrine_pillar"));
		basicItem(SpectrumItems.CITRINE_POWDER.get());
		withExistingParent(SpectrumBlocks.CITRINE_POWDER_BLOCK.getId().toString(), modLoc("block/citrine_powder_block"));
		withExistingParent(SpectrumBlocks.CITRINE_PYLON.getId().toString(), modLoc("block/citrine_pylon_head"));
		basicItem(SpectrumItems.CITRINE_ROCK_CANDY.get());
		withExistingParent(SpectrumBlocks.CITRINE_SEMI_PERMEABLE_GLASS.getId().toString(), modLoc("block/citrine_glass"));
		basicItem(SpectrumItems.CITRINE_SHARD.get());
		basicItem(SpectrumItems.CITRINE_SUGAR_STICK.get());
		basicItem(SpectrumItems.CLOTTED_CREAM.get());
		basicItem(SpectrumBlocks.CLOVER.get().asItem());
		withExistingParent(SpectrumBlocks.COBBLED_BLACKSLAG.getId().toString(), modLoc("block/cobbled_blackslag"));
		withExistingParent(SpectrumBlocks.COBBLED_BLACKSLAG_SLAB.getId().toString(), modLoc("block/cobbled_blackslag_slab"));
		withExistingParent(SpectrumBlocks.COBBLED_BLACKSLAG_STAIRS.getId().toString(), modLoc("block/cobbled_blackslag_stairs"));
		withExistingParent(SpectrumBlocks.COBBLED_BLACKSLAG_WALL.getId().toString(), modLoc("block/cobbled_blackslag_wall_inventory"));
		withExistingParent(SpectrumBlocks.COLOR_PICKER.getId().toString(), modLoc("block/color_picker"));
		withExistingParent(SpectrumBlocks.COLORFUL_SHOOTING_STAR.getId().toString(), modLoc("block/colorful_shooting_star"));
		withExistingParent(SpectrumBlocks.COMPACTING_CHEST.getId().toString(), modLoc("block/compacting_chest"));
		var model243 = withExistingParent("concealing_oils", ResourceLocation.parse("minecraft:item/generated"));
		model243.texture("layer0", ResourceLocation.parse("spectrum:item/concealing_oils"));
		model243.texture("layer1", ResourceLocation.parse("spectrum:item/concealing_oils_tint"));
		model243.texture("layer2", ResourceLocation.parse("spectrum:item/concealing_oils_overlay"));
		basicItem(SpectrumItems.COOKED_LIZARD_MEAT.get());
		basicItem(SpectrumItems.COTTON_CLOUD_BOOTS.get());
		withExistingParent(SpectrumBlocks.COW_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.CRACKED_BASALT_BRICKS.getId().toString(), modLoc("block/cracked_basalt_bricks"));
		withExistingParent(SpectrumBlocks.CRACKED_BASALT_TILES.getId().toString(), modLoc("block/cracked_basalt_tiles"));
		withExistingParent(SpectrumBlocks.CRACKED_BLACKSLAG_BRICKS.getId().toString(), modLoc("block/cracked_blackslag_bricks"));
		withExistingParent(SpectrumBlocks.CRACKED_BLACKSLAG_TILES.getId().toString(), modLoc("block/cracked_blackslag_tiles"));
		withExistingParent(SpectrumBlocks.CRACKED_CALCITE_BRICKS.getId().toString(), modLoc("block/cracked_calcite_bricks"));
		withExistingParent(SpectrumBlocks.CRACKED_CALCITE_TILES.getId().toString(), modLoc("block/cracked_calcite_tiles"));
		withExistingParent(SpectrumBlocks.CRACKED_DRAGONBONE.getId().toString(), modLoc("block/cracked_dragonbone"));
		withExistingParent(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.getId().toString(), modLoc("block/cracked_end_portal_frame_none"));
		basicItem(SpectrumItems.CRAFTING_TABLET.get());
		basicItem(SpectrumItems.CRAWFISH.get());
		basicItem(SpectrumItems.CRAWFISH_COCKTAIL.get());
		basicItem(SpectrumItems.CREAM_PASTRY.get());
		withExistingParent(SpectrumBlocks.CREATIVE_PARTICLE_SPAWNER.getId().toString(), modLoc("block/particle_spawner_off"));
		withExistingParent(SpectrumBlocks.CREATURE_DETECTOR.getId().toString(), modLoc("block/creature_detector"));
		withExistingParent(SpectrumBlocks.CREEPER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent("crescent_clock_1", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_1");
		withExistingParent("crescent_clock_2", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_2");
		withExistingParent("crescent_clock_3", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_3");
		withExistingParent("crescent_clock_4", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_4");
		withExistingParent("crescent_clock_5", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_5");
		withExistingParent("crescent_clock_6", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_6");
		withExistingParent("crescent_clock_7", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_7");
		withExistingParent("crescent_clock_spinning", mcLoc("item/generated")).texture("layer0", "item/crescent_clock_spinning");
	}

	private void registerModelGroup06() {
		withExistingParent(SpectrumBlocks.CRYSTAL_APOTHECARY.getId().toString(), modLoc("block/crystal_apothecary"));
		withExistingParent(SpectrumBlocks.DAYDREAMER.getId().toString(), modLoc("block/daydreamer"));
		withExistingParent(SpectrumBlocks.DEEP_LIGHT_CHISELED_PRESERVATION_STONE.getId().toString(), modLoc("block/deep_light_chiseled_preservation_stone"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_AMETHYST_ORE.getId().toString(), modLoc("block/deepslate_amethyst_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_AZURITE_ORE.getId().toString(), modLoc("block/deepslate_azurite_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_CITRINE_ORE.getId().toString(), modLoc("block/deepslate_citrine_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_MALACHITE_ORE.getId().toString(), modLoc("block/deepslate_malachite_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_MOONSTONE_ORE.getId().toString(), modLoc("block/deepslate_moonstone_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_ONYX_ORE.getId().toString(), modLoc("block/deepslate_onyx_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/deepslate_shimmerstone_light"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_ORE.getId().toString(), modLoc("block/deepslate_shimmerstone_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_TOPAZ_ORE.getId().toString(), modLoc("block/deepslate_topaz_ore"));
		basicItem(SpectrumItems.DEMON_TEA.get());
		basicItem(SpectrumItems.DEMON_TRIFLE.get());
		withExistingParent(SpectrumBlocks.DIKE_CHISELED_PRESERVATION_STONE.getId().toString(), modLoc("block/dike_chiseled_preservation_stone"));
		withExistingParent(SpectrumBlocks.DIKE_GATE.getId().toString(), modLoc("block/dike_gate"));
		withExistingParent(SpectrumBlocks.DIKE_GATE_FOUNTAIN.getId().toString(), modLoc("block/dike_gate_fountain"));
		withExistingParent(SpectrumBlocks.DIORITE_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/diorite_shimmerstone_light"));
		basicItem(SpectrumItems.DIVINATION_HEART.get());
		basicItem(SpectrumItems.DOOMBLOOM_SEED.get());
		withExistingParent(SpectrumBlocks.DOWNSTONE.getId().toString(), modLoc("block/downstone"));
		basicItem(SpectrumItems.DOWNSTONE_FRAGMENTS.get());
		withExistingParent(SpectrumBlocks.DRAGONBONE.getId().toString(), modLoc("block/dragonbone"));
		basicItem(SpectrumItems.DRAGONBONE_BROTH.get());
		basicItem(SpectrumItems.DRAGONBONE_CHUNK.get());
		basicItem(SpectrumItems.DRAGONROT_BUCKET.get());
		simpleBlockItem(SpectrumBlocks.DREAM_CHISELED_PRESERVATION_STONE.getId());
		simpleBlockItem(SpectrumBlocks.DREAM_GATE.getId());
		simpleBlockItem(SpectrumBlocks.EBONY_NOXCAP_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.EBONY_NOXCAP_GILLS.getId());
		simpleBlockItem(SpectrumBlocks.EBONY_NOXCAP_HYPHAE.getId());
		simpleBlockItem(SpectrumBlocks.EBONY_NOXCAP_STEM.getId());
		withExistingParent(SpectrumBlocks.EBONY_NOXSHROOM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/ebony_noxshroom_type_1");
		simpleBlockItem(SpectrumBlocks.EBONY_NOXWOOD_AMPHORA.getId());
	}

	private void registerModelGroup07() {
		withExistingParent(SpectrumBlocks.EBONY_NOXWOOD_BUTTON.getId().toString(), modLoc("block/ebony_noxwood_button_inventory"));
		basicItem(SpectrumBlocks.EBONY_NOXWOOD_DOOR.get().asItem());
		withExistingParent(SpectrumBlocks.EBONY_NOXWOOD_FENCE.getId().toString(), modLoc("block/ebony_noxwood_fence_inventory"));
		simpleBlockItem(SpectrumBlocks.EBONY_NOXWOOD_FENCE_GATE.getId());
		withExistingParent("ebony_noxwood_hanging_sign", mcLoc("item/generated")).texture("layer0", "item/ebony_noxwood_hanging_sign");
		withExistingParent(SpectrumBlocks.EBONY_NOXWOOD_LAMP.getId().toString(), modLoc("block/ebony_noxwood_lamp_off"));
		withExistingParent(SpectrumBlocks.EBONY_NOXWOOD_LANTERN.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/ebony_noxwood_lantern_item");
		withExistingParent(SpectrumBlocks.EBONY_NOXWOOD_LIGHT.getId().toString(), modLoc("block/ebony_noxwood_light"));
		simpleBlockItem(SpectrumBlocks.EBONY_NOXWOOD_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.EBONY_NOXWOOD_PLANKS.getId());
		simpleBlockItem(SpectrumBlocks.EBONY_NOXWOOD_PRESSURE_PLATE.getId());
		withExistingParent("ebony_noxwood_sign", mcLoc("item/generated")).texture("layer0", "item/ebony_noxwood_sign");
		simpleBlockItem(SpectrumBlocks.EBONY_NOXWOOD_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.EBONY_NOXWOOD_STAIRS.getId());
		withExistingParent(SpectrumBlocks.EBONY_NOXWOOD_TRAPDOOR.getId().toString(), modLoc("block/ebony_noxwood_trapdoor_bottom"));
		basicItem(SpectrumItems.ENCHANTED_STAR_CANDY.get());
		withExistingParent(SpectrumBlocks.ENCHANTER.getId().toString(), modLoc("block/enchanter"));
		basicItem(SpectrumItems.ENCHANTER_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.ENCHANTMENT_CANVAS.get());
		withExistingParent("enchantment_canvas_bound", mcLoc("item/generated")).texture("layer0", "item/enchantment_canvas_bound");
		getBuilder("enchantment_canvas").override()
				.predicate(ResourceLocation.parse("minecraft:bound"), 1.0F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:item/enchantment_canvas_bound"))).end();
		withExistingParent(SpectrumBlocks.ENDER_DRAGON_IDOL.getId().toString(), modLoc("block/mob_block"));
		simpleBlockItem(SpectrumBlocks.ENDER_DROPPER.getId());
		withExistingParent(SpectrumBlocks.ENDER_GLASS.getId().toString(), modLoc("block/ender_glass_solid"));
		basicItem(SpectrumBlocks.ENDER_HOPPER.get().asItem());
		withExistingParent(SpectrumBlocks.ENDERMAN_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.ENDERMITE_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.ETHEREAL_PLATFORM.getId().toString(), modLoc("block/ethereal_platform"));
		basicItem(SpectrumItems.EVERNECTAR.get());
		basicItem(SpectrumItems.EVERPROMISE_RIBBON.get());
		withExistingParent(SpectrumBlocks.EVOKER_IDOL.getId().toString(), modLoc("block/mob_block"));
		simpleBlockItem(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILES.getId());
		basicItem(SpectrumItems.FADED_KOI.get());
		basicItem(SpectrumItems.FANCIFUL_BELT.get());
		basicItem(SpectrumItems.FANCIFUL_BISMUTH_RING.get());
		basicItem(SpectrumItems.FANCIFUL_CIRCLET.get());
		basicItem(SpectrumItems.FANCIFUL_GLOVES.get());
		basicItem(SpectrumItems.FANCIFUL_PENDANT.get());
		basicItem(SpectrumItems.FANCIFUL_TUFF_RING.get());
		basicItem(SpectrumItems.FEROCIOUS_CHESTPLATE.get());
		basicItem(SpectrumItems.FETCHLING_HELMET.get());
		simpleBlockItem(SpectrumBlocks.FIERY_SHOOTING_STAR.getId());
		withExistingParent(SpectrumBlocks.FISH_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.FISHCAKE.get());
		basicItem(SpectrumItems.FISSURE_PLUM.get());
	}

	private void registerModelGroup08() {
	}

	private void registerModelGroup09() {
	}

	private void registerModelGroup10() {
	}

	private void registerModelGroup11() {
	}

	private void registerModelGroup12() {
		basicItem(SpectrumBlocks.FOUR_LEAF_CLOVER.get().asItem());
		withExistingParent(SpectrumBlocks.FOX_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.FREIGEIST.get());
		basicItem(SpectrumItems.FRESH_CHOCOLATE.get());
		simpleBlockItem(SpectrumBlocks.FROSTBITE_CRYSTAL.getId());
		basicItem(SpectrumItems.FROSTBITE_ESSENCE.get());
		simpleBlockItem(SpectrumBlocks.FUSION_SHRINE_BASALT.getId());
		simpleBlockItem(SpectrumBlocks.FUSION_SHRINE_CALCITE.getId());
		basicItem(SpectrumItems.FUSION_SHRINE_STRUCTURE_PLACER.get());
		simpleBlockItem(SpectrumBlocks.GEMSTONE_SHOOTING_STAR.getId());
		basicItem(SpectrumItems.GERMINATED_JADE_VINE_BULB.get());
		withExistingParent(SpectrumBlocks.GHAST_IDOL.getId().toString(), modLoc("block/mob_block"));
	}

	private void registerModelGroup13() {
		simpleBlockItem(SpectrumBlocks.GIANT_MOSS_BALL.getId());
		basicItem(SpectrumItems.GILDED_BOOK.get());
		basicItem(SpectrumItems.GLASS_PEACH.get());
		basicItem(SpectrumItems.GLEAMING_PIN.get());
		basicItem(SpectrumItems.GLEAMING_STAR_CANDY.get());
		basicItem(SpectrumItems.GLISTERING_JELLY_TEA.get());
		simpleBlockItem(SpectrumBlocks.GLISTERING_MELON.getId());
		basicItem(SpectrumItems.GLISTERING_MELON_SEEDS.get());
		simpleBlockItem(SpectrumBlocks.GLISTERING_SHOOTING_STAR.getId());
		basicItem(SpectrumItems.GLOVES_OF_DAWNS_GRASP.get());
		basicItem(SpectrumItems.GLOW_PHANTOM_FRAME.get());
		withExistingParent(SpectrumBlocks.GLOW_SQUID_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.GLOW_VISION_GOGGLES.get());
		withExistingParent(SpectrumBlocks.GOAT_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.GOLDEN_BRISTLE_TEA.get());
		withExistingParent(SpectrumBlocks.GRANITE_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/granite_shimmerstone_light"));
		var model376 = withExistingParent("greater_potion_pendant", ResourceLocation.parse("minecraft:item/generated"));
		model376.texture("layer0", ResourceLocation.parse("spectrum:item/greater_potion_pendant_base"));
		model376.texture("layer1", ResourceLocation.parse("spectrum:item/greater_potion_pendant_overlay_1"));
		model376.texture("layer2", ResourceLocation.parse("spectrum:item/greater_potion_pendant_overlay_2"));
		model376.texture("layer3", ResourceLocation.parse("spectrum:item/greater_potion_pendant_overlay_3"));
	}

	private void registerModelGroup14() {
		withExistingParent(SpectrumBlocks.GUARDIAN_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.GUIDEBOOK.get());
		basicItem(SpectrumItems.HARE_ROAST.get());
		withExistingParent(SpectrumBlocks.HEARTBOUND_CHEST.getId().toString(), modLoc("block/heartbound_chest"));
		basicItem(SpectrumItems.HEARTSINGERS_REWARD.get());
		basicItem(SpectrumItems.HIBERNATING_JADE_VINE_BULB.get());
		basicItem(SpectrumItems.HONEY_PASTRY.get());
		withExistingParent(SpectrumBlocks.HORSE_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.HOT_CHOCOLATE.get());
		withExistingParent(SpectrumBlocks.HOVER_BLOCK.getId().toString(), modLoc("block/hover_block"));
		withExistingParent(SpectrumBlocks.HUMMING_BELL.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/humming_bell");
		withExistingParent(SpectrumBlocks.HUMMINGSTONE.getId().toString(), modLoc("block/hummingstone"));
		withExistingParent(SpectrumBlocks.HUMMINGSTONE_GLASS.getId().toString(), modLoc("block/hummingstone_glass"));
		withExistingParent(SpectrumBlocks.HUMMINGSTONE_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/hummingstone_glass");
		withExistingParent(SpectrumBlocks.ILLUSIONER_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.IMBRIFER_COOKBOOK.get());
		basicItem(SpectrumItems.IMPERIAL_COOKBOOK.get());
		withExistingParent(SpectrumBlocks.INCANDESCENT_AMALGAM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/incandescent_amalgam");
		basicItem(SpectrumItems.INCANDESCENT_ESSENCE.get());
		withExistingParent(SpectrumBlocks.INFESTED_BLACKSLAG.getId().toString(), modLoc("block/blackslag"));
		var model410 = withExistingParent("infused_beverage", ResourceLocation.parse("minecraft:item/generated"));
		model410.texture("layer0", ResourceLocation.parse("spectrum:item/infused_beverage"));
		model410.texture("layer1", ResourceLocation.parse("spectrum:item/infused_beverage_highlight"));
		basicItem(SpectrumItems.INK_ASSORTMENT.get());
		withExistingParent(SpectrumItems.INK_FLASK.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/ink_flask_base");
		var model412 = withExistingParent("ink_flask_full", ResourceLocation.parse("minecraft:item/generated"));
		model412.texture("layer0", ResourceLocation.parse("spectrum:item/ink_flask_base"));
		model412.texture("layer1", ResourceLocation.parse("spectrum:item/ink_flask_overlay_full"));
		var model413 = withExistingParent("ink_flask_partial", ResourceLocation.parse("minecraft:item/generated"));
		model413.texture("layer0", ResourceLocation.parse("spectrum:item/ink_flask_base"));
		model413.texture("layer1", ResourceLocation.parse("spectrum:item/ink_flask_overlay_partial"));
		getBuilder("ink_flask").override()
				.predicate(ResourceLocation.parse("minecraft:fill_state"), 0.01F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:item/ink_flask_partial"))).end();
		getBuilder("ink_flask").override()
				.predicate(ResourceLocation.parse("minecraft:fill_state"), 1.0F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:item/ink_flask_full"))).end();
		withExistingParent(SpectrumBlocks.INVISIBLE_WALL.getId().toString(), modLoc("block/ethereal_platform"));
		withExistingParent(SpectrumBlocks.ITEM_BOWL_BASALT.getId().toString(), modLoc("block/item_bowl_basalt"));
		withExistingParent(SpectrumBlocks.ITEM_BOWL_CALCITE.getId().toString(), modLoc("block/item_bowl_calcite"));
		withExistingParent(SpectrumBlocks.ITEM_DETECTOR.getId().toString(), modLoc("block/item_detector"));
		withExistingParent(SpectrumBlocks.ITEM_ROUNDEL.getId().toString(), modLoc("block/item_roundel"));
		withExistingParent(SpectrumBlocks.IVORY_NOXCAP_BLOCK.getId().toString(), modLoc("block/ivory_noxcap_block"));
		withExistingParent(SpectrumBlocks.IVORY_NOXCAP_GILLS.getId().toString(), modLoc("block/ivory_noxcap_gills"));
		withExistingParent(SpectrumBlocks.IVORY_NOXCAP_HYPHAE.getId().toString(), modLoc("block/ivory_noxcap_hyphae"));
		withExistingParent(SpectrumBlocks.IVORY_NOXCAP_STEM.getId().toString(), modLoc("block/ivory_noxcap_stem"));
		withExistingParent(SpectrumBlocks.IVORY_NOXSHROOM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/ivory_noxshroom_type_1");
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_AMPHORA.getId().toString(), modLoc("block/ivory_noxwood_amphora"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_BUTTON.getId().toString(), modLoc("block/ivory_noxwood_button_inventory"));
	}

	private void registerModelGroup15() {
		basicItem(SpectrumBlocks.IVORY_NOXWOOD_DOOR.get().asItem());
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_FENCE.getId().toString(), modLoc("block/ivory_noxwood_fence_inventory"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_FENCE_GATE.getId().toString(), modLoc("block/ivory_noxwood_fence_gate"));
		withExistingParent("ivory_noxwood_hanging_sign", mcLoc("item/generated")).texture("layer0", "item/ivory_noxwood_hanging_sign");
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_LAMP.getId().toString(), modLoc("block/ivory_noxwood_lamp_off"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_LANTERN.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/ivory_noxwood_lantern_item");
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_LIGHT.getId().toString(), modLoc("block/ivory_noxwood_light"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_PILLAR.getId().toString(), modLoc("block/ivory_noxwood_pillar"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_PLANKS.getId().toString(), modLoc("block/ivory_noxwood_planks"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_PRESSURE_PLATE.getId().toString(), modLoc("block/ivory_noxwood_pressure_plate"));
		withExistingParent("ivory_noxwood_sign", mcLoc("item/generated")).texture("layer0", "item/ivory_noxwood_sign");
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_SLAB.getId().toString(), modLoc("block/ivory_noxwood_slab"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_STAIRS.getId().toString(), modLoc("block/ivory_noxwood_stairs"));
		withExistingParent(SpectrumBlocks.IVORY_NOXWOOD_TRAPDOOR.getId().toString(), modLoc("block/ivory_noxwood_trapdoor_bottom"));
		basicItem(SpectrumItems.JADE_JELLY.get());
		withExistingParent(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.getId().toString(), modLoc("block/jade_vine_petal_block"));
		withExistingParent(SpectrumBlocks.JADE_VINE_PETAL_CARPET.getId().toString(), modLoc("block/jade_vine_petal_carpet"));
		basicItem(SpectrumItems.JADE_VINE_PETALS.get());
		basicItem(SpectrumItems.JADE_WINE.get());
		basicItem(SpectrumBlocks.JADEITE_LOTUS_BULB.get().asItem());
		withExistingParent(SpectrumBlocks.JADEITE_LOTUS_FLOWER.getId().toString(), modLoc("block/jadeite_lotus_flower"));
		withExistingParent(SpectrumBlocks.JADEITE_LOTUS_STEM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/jadeite_lotus_stem_top");
		withExistingParent(SpectrumBlocks.JADEITE_PETAL_BLOCK.getId().toString(), modLoc("block/jadeite_petal_block"));
		withExistingParent(SpectrumBlocks.JADEITE_PETAL_CARPET.getId().toString(), modLoc("block/jadeite_petal_carpet"));
		basicItem(SpectrumItems.JADEITE_PETALS.get());
		basicItem(SpectrumItems.JARAMEL.get());
		basicItem(SpectrumItems.JARAMEL_TART.get());
		basicItem(SpectrumItems.JARAMEL_TRIFLE.get());
		basicItem(SpectrumItems.JEOPARDANT.get());
		basicItem(SpectrumItems.JUNKET.get());
		basicItem(SpectrumItems.KARAK_CHAI.get());
		basicItem(SpectrumItems.KIMCHI.get());
		basicItem(SpectrumItems.KOI.get());
		basicItem(SpectrumItems.LAURELS_OF_SERENITY.get());
		simpleBlockItem(SpectrumBlocks.LAVA_SPONGE.getId());
		basicItem(SpectrumItems.LE_FISHE_AU_CHOCOLAT.get());
		withExistingParent("least_black_lotus", mcLoc("item/generated")).texture("layer0", "item/least_black_lotus");
		var model445 = withExistingParent("lesser_potion_pendant", ResourceLocation.parse("minecraft:item/generated"));
		model445.texture("layer0", ResourceLocation.parse("spectrum:item/lesser_potion_pendant_base"));
		model445.texture("layer1", ResourceLocation.parse("spectrum:item/lesser_potion_pendant_overlay"));
	}

	private void registerModelGroup16() {
		simpleBlockItem(SpectrumBlocks.LIGHT_LEVEL_DETECTOR.getId());
		basicItem(SpectrumItems.LIQUID_CRYSTAL_BUCKET.get());
		basicItem(SpectrumItems.LIZARD_MEAT.get());
		simpleBlockItem(SpectrumBlocks.LONGING_CHIMERA.getId());
	}

	private void registerModelGroup17() {
		basicItem(SpectrumItems.LUCKY_ROLL.get());
		basicItem(SpectrumItems.MAGNIFICENT_STAR_CANDY.get());
		simpleBlockItem(SpectrumBlocks.MALACHITE_BRICKS.getId());
		var model537 = withExistingParent("malachite_glass_ampoule", ResourceLocation.parse("minecraft:item/generated"));
		model537.texture("layer0", ResourceLocation.parse("spectrum:item/malachite_glass_ampoule_base"));
		model537.texture("layer1", ResourceLocation.parse("spectrum:item/malachite_glass_ampoule_overlay"));
		basicItem(SpectrumItems.MALACHITE_GLASS_ARROW.get());
		simpleBlockItem(SpectrumBlocks.MALACHITE_ORE.getId());
		basicItem(SpectrumItems.MEATLOAF.get());
		basicItem(SpectrumItems.MEATLOAF_SANDWICH.get());
		basicItem(SpectrumItems.MELLOW_SHALLOT_SOUP.get());
		basicItem(SpectrumItems.MELLOW_STAR_CANDY.get());
		basicItem(SpectrumItems.MELOCHITES_COOKBOOK_VOL_1.get());
		basicItem(SpectrumItems.MELOCHITES_COOKBOOK_VOL_2.get());
		var model539 = withExistingParent("memory", ResourceLocation.parse("minecraft:item/generated"));
		model539.texture("layer0", ResourceLocation.parse("spectrum:item/memory_base"));
		model539.texture("layer1", ResourceLocation.parse("spectrum:item/memory_overlay"));
		model539.texture("layer2", ResourceLocation.parse("spectrum:item/memory_brighten"));
		basicItem(SpectrumItems.MERMAIDS_GEM.get());
		basicItem(SpectrumItems.MERMAIDS_JAM.get());
		basicItem(SpectrumItems.MERMAIDS_POPCORN.get());
		basicItem(SpectrumItems.MIDNIGHT_ABERRATION.get());
		basicItem(SpectrumItems.MIDNIGHT_CHIP.get());
		basicItem(SpectrumItems.MIDNIGHT_SOLUTION_BUCKET.get());
		basicItem(SpectrumItems.MILKY_RESIN.get());
		simpleBlockItem(SpectrumBlocks.MIXED_GEMSTONE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.MIXED_REFINED_CRYSTAL_BRICKS.getId());
		basicItem(SpectrumItems.MONSTER_TRIFLE.get());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_BASALT_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_CALCITE_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_CHIME.getId());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_CHISELED_BASALT.getId());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_CHISELED_CALCITE.getId());
		basicItem(SpectrumItems.MOONSTONE_CORE.get());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_GLASS.getId());
		basicItem(SpectrumItems.MOONSTONE_GLASS_ARROW.get());
		withExistingParent(SpectrumBlocks.MOONSTONE_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/moonstone_glass");
	}

	private void registerModelGroup18() {
		simpleBlockItem(SpectrumBlocks.MOONSTONE_ORE.getId());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_PILLAR.getId());
		basicItem(SpectrumItems.MOONSTONE_POWDER.get());
		simpleBlockItem(SpectrumBlocks.MOONSTONE_POWDER_BLOCK.getId());
		withExistingParent(SpectrumBlocks.MOONSTONE_PYLON.getId().toString(), modLoc("block/moonstone_pylon_head"));
		basicItem(SpectrumItems.MOONSTONE_ROCK_CANDY.get());
		withExistingParent(SpectrumBlocks.MOONSTONE_SEMI_PERMEABLE_GLASS.getId().toString(), modLoc("block/moonstone_glass"));
		basicItem(SpectrumItems.MOONSTONE_SHARD.get());
		basicItem(SpectrumItems.MOONSTONE_SUGAR_STICK.get());
		basicItem(SpectrumItems.MOONSTRUCK_NECTAR.get());
		basicItem(SpectrumItems.MORCHELLA.get());
		simpleBlockItem(SpectrumBlocks.MOSS_BALL.getId());
		basicItem(SpectrumItems.MUSIC_DISC_ALRIGHT.get());
		basicItem(SpectrumItems.MUSIC_DISC_CREDITS.get());
		basicItem(SpectrumItems.MUSIC_DISC_DISCOVERY.get());
		basicItem(SpectrumItems.MUSIC_DISC_DIVINITY.get());
		basicItem(SpectrumItems.MYCEYLON.get());
		basicItem(SpectrumItems.MYCEYLON_APPLE_PIE.get());
		basicItem(SpectrumItems.MYCEYLON_COOKIE.get());
		basicItem(SpectrumItems.MYCEYLON_PUMPKIN_PIE.get());
		withExistingParent("mysterious_compass_00", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_00");
		withExistingParent("mysterious_compass_01", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_01");
		withExistingParent("mysterious_compass_02", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_02");
		withExistingParent("mysterious_compass_03", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_03");
		withExistingParent("mysterious_compass_04", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_04");
		withExistingParent("mysterious_compass_05", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_05");
		withExistingParent("mysterious_compass_06", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_06");
		withExistingParent("mysterious_compass_07", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_07");
		withExistingParent("mysterious_compass_08", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_08");
		withExistingParent("mysterious_compass_09", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_09");
		withExistingParent("mysterious_compass_10", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_10");
		withExistingParent("mysterious_compass_11", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_11");
		withExistingParent("mysterious_compass_12", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_12");
		withExistingParent("mysterious_compass_13", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_13");
		withExistingParent("mysterious_compass_14", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_14");
		withExistingParent("mysterious_compass_15", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_15");
		withExistingParent("mysterious_compass_16", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_16");
		withExistingParent("mysterious_compass_17", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_17");
		withExistingParent("mysterious_compass_18", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_18");
		withExistingParent("mysterious_compass_19", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_19");
		withExistingParent("mysterious_compass_20", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_20");
		withExistingParent("mysterious_compass_21", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_21");
		withExistingParent("mysterious_compass_22", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_22");
		withExistingParent("mysterious_compass_23", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_23");
		withExistingParent("mysterious_compass_24", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_24");
		withExistingParent("mysterious_compass_25", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_25");
		withExistingParent("mysterious_compass_26", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_26");
		withExistingParent("mysterious_compass_27", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_27");
		withExistingParent("mysterious_compass_28", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_28");
		withExistingParent("mysterious_compass_29", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_29");
		withExistingParent("mysterious_compass_30", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_30");
		withExistingParent("mysterious_compass_31", mcLoc("item/generated")).texture("layer0", "item/mysterious_compass_31");
		withExistingParent("mysterious_locket_socketed", mcLoc("item/generated")).texture("layer0", "item/mysterious_locket_socketed");
		basicItem(SpectrumItems.NEAT_RING.get());
		basicItem(SpectrumItems.NECTARDEW_BURGEON.get());
		basicItem(SpectrumItems.NECTERED_VIOGNIER.get());
		basicItem(SpectrumItems.NEOLITH.get());
		withExistingParent(SpectrumBlocks.NEOLITH_BLOCK.getId().toString(), modLoc("block/neolith_block"));
		basicItem(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.get().asItem());
		withExistingParent(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.getId().toString(), modLoc("block/nephrite_blossom_leaves"));
	}

	private void registerModelGroup19() {
		withExistingParent(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/nephrite_blossom_stem_bottom");
		basicItem(SpectrumItems.NIGHT_SALTS.get());
		basicItem(SpectrumItems.NIGHTDEW_SPROUT.get());
		withExistingParent(SpectrumBlocks.NOTCHED_POLISHED_BASALT.getId().toString(), modLoc("block/notched_polished_basalt"));
		withExistingParent(SpectrumBlocks.NOTCHED_POLISHED_CALCITE.getId().toString(), modLoc("block/notched_polished_calcite"));
		withExistingParent(SpectrumBlocks.OCELOT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.OMINOUS_SAPLING.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/ominous_sapling");
	}

	private void registerModelGroup20() {
	}

	private void registerModelGroup21() {
	}

	private void registerModelGroup22() {
	}

	private void registerModelGroup23() {
		withExistingParent(SpectrumBlocks.ONYX_BASALT_LIGHT.getId().toString(), modLoc("block/onyx_basalt_light"));
		withExistingParent(SpectrumBlocks.ONYX_BLOCK.getId().toString(), modLoc("block/onyx_block"));
		withExistingParent(SpectrumBlocks.ONYX_BRICKS.getId().toString(), modLoc("block/onyx_bricks"));
		withExistingParent(SpectrumBlocks.ONYX_CALCITE_LIGHT.getId().toString(), modLoc("block/onyx_calcite_light"));
		withExistingParent(SpectrumBlocks.ONYX_CHIME.getId().toString(), modLoc("block/onyx_chime"));
		withExistingParent(SpectrumBlocks.ONYX_CHISELED_BASALT.getId().toString(), modLoc("block/onyx_chiseled_basalt"));
		withExistingParent(SpectrumBlocks.ONYX_CHISELED_CALCITE.getId().toString(), modLoc("block/onyx_chiseled_calcite"));
		withExistingParent(SpectrumBlocks.ONYX_ENGRAVED_BASALT.getId().toString(), modLoc("block/onyx_engraved_basalt_1"));
		withExistingParent(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.getId().toString(), modLoc("block/onyx_engraved_calcite_1"));
		withExistingParent(SpectrumBlocks.ONYX_GLASS.getId().toString(), modLoc("block/onyx_glass"));
		basicItem(SpectrumItems.ONYX_GLASS_ARROW.get());
		withExistingParent(SpectrumBlocks.ONYX_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/onyx_glass");
		withExistingParent(SpectrumBlocks.ONYX_ORE.getId().toString(), modLoc("block/onyx_ore"));
		withExistingParent(SpectrumBlocks.ONYX_PILLAR.getId().toString(), modLoc("block/onyx_pillar"));
		basicItem(SpectrumItems.ONYX_POWDER.get());
		withExistingParent(SpectrumBlocks.ONYX_POWDER_BLOCK.getId().toString(), modLoc("block/onyx_powder_block"));
		withExistingParent(SpectrumBlocks.ONYX_PYLON.getId().toString(), modLoc("block/onyx_pylon_head"));
		basicItem(SpectrumItems.ONYX_ROCK_CANDY.get());
		withExistingParent(SpectrumBlocks.ONYX_SEMI_PERMEABLE_GLASS.getId().toString(), modLoc("block/onyx_glass"));
		basicItem(SpectrumItems.ONYX_SHARD.get());
		basicItem(SpectrumItems.ONYX_SUGAR_STICK.get());
		basicItem(SpectrumItems.OREAD_BOOTS.get());
		withExistingParent(SpectrumBlocks.OVERGROWN_BLACKSLAG.getId().toString(), modLoc("block/overgrown_blackslag"));
		withExistingParent(SpectrumBlocks.OVERGROWN_SLUSH.getId().toString(), modLoc("block/overgrown_slush"));
		withExistingParent(SpectrumBlocks.PALTAERIA_FLOATBLOCK.getId().toString(), modLoc("block/paltaeria_floatblock"));
		basicItem(SpectrumItems.PALTAERIA_FRAGMENTS.get());
		withExistingParent(SpectrumBlocks.PALTAERIA_ORE.getId().toString(), modLoc("block/paltaeria_ore"));
		basicItem(SpectrumBlocks.PARAMETRIC_MINING_DEVICE.get().asItem());
		withExistingParent(SpectrumBlocks.PARROT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.PARTICLE_SPAWNER.getId().toString(), modLoc("block/particle_spawner_off"));
		basicItem(SpectrumItems.PEACH_CREAM.get());
		basicItem(SpectrumItems.PEACH_JAM.get());
		basicItem(SpectrumItems.PEACHES_FLAMBE.get());
	}

	private void registerModelGroup24() {
		withExistingParent(SpectrumBlocks.PEDESTAL_ALL_BASIC.getId().toString(), modLoc("block/pedestal_all_basic"));
		withExistingParent(SpectrumBlocks.PEDESTAL_BASIC_AMETHYST.getId().toString(), modLoc("block/pedestal_basic_amethyst"));
		withExistingParent(SpectrumBlocks.PEDESTAL_BASIC_CITRINE.getId().toString(), modLoc("block/pedestal_basic_citrine"));
		withExistingParent(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.getId().toString(), modLoc("block/pedestal_basic_topaz"));
		withExistingParent(SpectrumBlocks.PEDESTAL_MOONSTONE.getId().toString(), modLoc("block/pedestal_moonstone"));
		withExistingParent(SpectrumBlocks.PEDESTAL_ONYX.getId().toString(), modLoc("block/pedestal_onyx"));
		basicItem(SpectrumItems.PEDESTAL_TIER_1_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.PEDESTAL_TIER_2_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.PEDESTAL_TIER_3_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.PERTURBED_EYE.get());
		basicItem(SpectrumItems.PHANTOM_FRAME.get());
		withExistingParent(SpectrumBlocks.PHANTOM_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.PIG_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.PIGLIN_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.PIGMENT_PALETTE.get());
		withExistingParent(SpectrumBlocks.PLAYER_DETECTOR.getId().toString(), modLoc("block/player_detector"));
		basicItem(SpectrumItems.POISONERS_HANDBOOK.get());
		withExistingParent(SpectrumBlocks.POLAR_BEAR_IDOL.getId().toString(), modLoc("block/mob_block"));
		simpleBlockItem(SpectrumBlocks.POLISHED_AMETHYST.getId());
		withExistingParent("polished_amethyst_block", modLoc("block/amethyst_pillar"));
		simpleBlockItem(SpectrumBlocks.POLISHED_BASAL_MARBLE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASAL_MARBLE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASAL_MARBLE_STAIRS.getId());
		withExistingParent(SpectrumBlocks.POLISHED_BASAL_MARBLE_WALL.getId().toString(), modLoc("block/polished_basal_marble_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.POLISHED_BASALT.getId());
		withExistingParent(SpectrumBlocks.POLISHED_BASALT_BUTTON.getId().toString(), modLoc("block/polished_basalt_button_inventory"));
		simpleBlockItem(SpectrumBlocks.POLISHED_BASALT_CREST.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASALT_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASALT_PRESSURE_PLATE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASALT_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASALT_STAIRS.getId());
		withExistingParent(SpectrumBlocks.POLISHED_BASALT_WALL.getId().toString(), modLoc("block/polished_basalt_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG.getId());
		withExistingParent(SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.getId().toString(), modLoc("block/polished_blackslag_button_inventory"));
	}

	private void registerModelGroup25() {
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_PRESSURE_PLATE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_STAIRS.getId());
		withExistingParent(SpectrumBlocks.POLISHED_BLACKSLAG_WALL.getId().toString(), modLoc("block/polished_blackslag_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.getId());
		withExistingParent(SpectrumBlocks.POLISHED_BONE_ASH_WALL.getId().toString(), modLoc("block/polished_bone_ash_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.POLISHED_CALCITE.getId());
		withExistingParent(SpectrumBlocks.POLISHED_CALCITE_BUTTON.getId().toString(), modLoc("block/polished_calcite_button_inventory"));
		simpleBlockItem(SpectrumBlocks.POLISHED_CALCITE_CREST.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_CALCITE_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_CALCITE_PRESSURE_PLATE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_CALCITE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_CALCITE_STAIRS.getId());
		withExistingParent(SpectrumBlocks.POLISHED_CALCITE_WALL.getId().toString(), modLoc("block/polished_calcite_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.POLISHED_CITRINE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_MOONSTONE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_ONYX.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_SHALE_CLAY.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_SHALE_CLAY_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_SHALE_CLAY_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_TOPAZ.getId());
		simpleBlockItem(SpectrumBlocks.POTION_WORKSHOP.getId());
		simpleBlockItem(SpectrumBlocks.POWDER_CHISELED_PRESERVATION_STONE.getId());
		withExistingParent(SpectrumBlocks.PRESENT.getId().toString(), modLoc("block/present_red"));
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.1F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_blue"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.2F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_cyan"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.3F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_green"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.4F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_purple"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.5F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_cake"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.6F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_striped"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.7F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_starry"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.8F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_winter"))).end();
		getBuilder("present").override()
				.predicate(ResourceLocation.parse("minecraft:variant"), 0.9F)
				.model(getExistingFile(ResourceLocation.parse("spectrum:block/present_pride"))).end();
		simpleBlockItem(SpectrumBlocks.PRESERVATION_BLOCK_DETECTOR.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_CHEST.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_GLASS.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_ITEM_BOWL.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_REDSTONE_DETECTOR.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_REDSTONE_EMITTER.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_ROUNDEL.getId());
		var model698 = withExistingParent("preservation_sensor", modLoc("block/preservation_sensor"));
		simpleBlockItem(SpectrumBlocks.PRESERVATION_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_STONE.getId());
		withExistingParent(SpectrumBlocks.PRESERVATION_WALL.getId().toString(), modLoc("block/preservation_wall_inventory"));
		basicItem(SpectrumItems.PRICKLY_BAYLEAF.get());
		basicItem(SpectrumBlocks.PRIMORDIAL_BRAZIER.get().asItem());
		basicItem(SpectrumBlocks.PRIMORDIAL_CAMPFIRE.get().asItem());
		basicItem(SpectrumItems.PRIMORDIAL_LIGHTER.get());
		basicItem(SpectrumBlocks.PRIMORDIAL_TORCH.get().asItem());
		basicItem(SpectrumItems.PRISM_SCALE.get());
		simpleBlockItem(SpectrumBlocks.PRISTINE_SHOOTING_STAR.getId());
	}

	private void registerModelGroup26() {
		basicItem(SpectrumItems.PUFF_CIRCLET.get());
		basicItem(SpectrumItems.PUFF_TART.get());
		withExistingParent(SpectrumBlocks.PUFFERFISH_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.PURE_ALCOHOL.get());
		basicItem(SpectrumItems.PURE_AZURITE.get());
		simpleBlockItem(SpectrumBlocks.PURE_AZURITE_BLOCK.getId());
		basicItem(SpectrumItems.PURE_BLOODSTONE.get());
		simpleBlockItem(SpectrumBlocks.PURE_BLOODSTONE_BLOCK.getId());
		withExistingParent("pure_certus_quartz", mcLoc("item/generated")).texture("layer0", "item/pure_certus_quartz");
		var model708 = withExistingParent("pure_certus_quartz_block", modLoc("block/pure_certus_quartz_block"));
		basicItem(SpectrumItems.PURE_COAL.get());
		simpleBlockItem(SpectrumBlocks.PURE_COAL_BLOCK.getId());
		basicItem(SpectrumItems.PURE_COPPER.get());
		simpleBlockItem(SpectrumBlocks.PURE_COPPER_BLOCK.getId());
		basicItem(SpectrumItems.PURE_DIAMOND.get());
		simpleBlockItem(SpectrumBlocks.PURE_DIAMOND_BLOCK.getId());
		basicItem(SpectrumItems.PURE_ECHO.get());
		simpleBlockItem(SpectrumBlocks.PURE_ECHO_BLOCK.getId());
		basicItem(SpectrumItems.PURE_EMERALD.get());
		simpleBlockItem(SpectrumBlocks.PURE_EMERALD_BLOCK.getId());
		withExistingParent("pure_fluix", mcLoc("item/generated")).texture("layer0", "item/pure_fluix");
		var model714 = withExistingParent("pure_fluix_block", modLoc("block/pure_fluix_block"));
		withExistingParent("pure_globette", mcLoc("item/generated")).texture("layer0", "item/pure_globette");
		var model715 = withExistingParent("pure_globette_block", modLoc("block/pure_globette_block"));
		withExistingParent("pure_globette_end", mcLoc("item/generated")).texture("layer0", "item/pure_globette_end");
		var model716 = withExistingParent("pure_globette_end_block", modLoc("block/pure_globette_end_block"));
		withExistingParent("pure_globette_nether", mcLoc("item/generated")).texture("layer0", "item/pure_globette_nether");
		var model717 = withExistingParent("pure_globette_nether_block", modLoc("block/pure_globette_nether_block"));
		basicItem(SpectrumItems.PURE_GLOWSTONE.get());
		simpleBlockItem(SpectrumBlocks.PURE_GLOWSTONE_BLOCK.getId());
		basicItem(SpectrumItems.PURE_GOLD.get());
		simpleBlockItem(SpectrumBlocks.PURE_GOLD_BLOCK.getId());
		basicItem(SpectrumItems.PURE_IRON.get());
		simpleBlockItem(SpectrumBlocks.PURE_IRON_BLOCK.getId());
		basicItem(SpectrumItems.PURE_LAPIS.get());
		simpleBlockItem(SpectrumBlocks.PURE_LAPIS_BLOCK.getId());
		basicItem(SpectrumItems.PURE_MALACHITE.get());
	}

	private void registerModelGroup27() {
		simpleBlockItem(SpectrumBlocks.PURE_MALACHITE_BLOCK.getId());
		basicItem(SpectrumItems.PURE_NETHERITE_SCRAP.get());
		simpleBlockItem(SpectrumBlocks.PURE_NETHERITE_SCRAP_BLOCK.getId());
		basicItem(SpectrumItems.PURE_PRISMARINE.get());
		simpleBlockItem(SpectrumBlocks.PURE_PRISMARINE_BLOCK.getId());
		basicItem(SpectrumItems.PURE_QUARTZ.get());
		simpleBlockItem(SpectrumBlocks.PURE_QUARTZ_BLOCK.getId());
		basicItem(SpectrumItems.PURE_REDSTONE.get());
		simpleBlockItem(SpectrumBlocks.PURE_REDSTONE_BLOCK.getId());
		withExistingParent("pure_zinc", mcLoc("item/generated")).texture("layer0", "item/pure_zinc");
		var model727 = withExistingParent("pure_zinc_block", modLoc("block/pure_zinc_block"));
		simpleBlockItem(SpectrumBlocks.PYRITE.getId());
		basicItem(SpectrumItems.PYRITE_CHUNK.get());
		simpleBlockItem(SpectrumBlocks.PYRITE_PANELING.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_PILE.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_PLATING.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_PROJECTOR.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_RELIEF.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_RIPPER.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_STACK.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_TILE_STAIRS.getId());
		withExistingParent(SpectrumBlocks.PYRITE_TILE_WALL.getId().toString(), modLoc("block/pyrite_tile_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.PYRITE_TILES.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_TUBING.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_VENT.getId());
		withExistingParent(SpectrumBlocks.PYRITE_WALL.getId().toString(), modLoc("block/pyrite_wall_inventory"));
		basicItem(SpectrumItems.QUITOXIC_POWDER.get());
		basicItem(SpectrumBlocks.QUITOXIC_REEDS.get().asItem());
		basicItem(SpectrumItems.RABBIT_CREAM_PIE.get());
		withExistingParent(SpectrumBlocks.RABBIT_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.RADIANCE_PIN.get());
	}

	private void registerModelGroup28() {
		simpleBlockItem(SpectrumBlocks.RADIANT_GLASS.getId());
		withExistingParent(SpectrumBlocks.RADIANT_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/radiant_glass");
		withExistingParent(SpectrumBlocks.RADIANT_SEMI_PERMEABLE_GLASS.getId().toString(), modLoc("block/radiant_glass"));
		simpleBlockItem(SpectrumBlocks.RADIATING_ENDER.getId());
		basicItem(SpectrumItems.RAW_AZURITE.get());
		simpleBlockItem(SpectrumBlocks.RAW_AZURITE_BLOCK.getId());
		basicItem(SpectrumItems.RAW_BLOODSTONE.get());
		simpleBlockItem(SpectrumBlocks.RAW_BLOODSTONE_BLOCK.getId());
		basicItem(SpectrumItems.RAW_MALACHITE.get());
		simpleBlockItem(SpectrumBlocks.RAW_MALACHITE_BLOCK.getId());
	}

	private void registerModelGroup29() {
		simpleBlockItem(SpectrumBlocks.REDSTONE_SAND.getId());
	}

	private void registerModelGroup30() {
	}

	private void registerModelGroup31() {
		basicItem(SpectrumItems.REPRISE.get());
		basicItem(SpectrumItems.RESONANCE_SHARD.get());
		withExistingParent(SpectrumBlocks.RESONANT_LILY.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/resonant_lily");
		simpleBlockItem(SpectrumBlocks.RESPLENDENT_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.RESPLENDENT_CARPET.getId());
		simpleBlockItem(SpectrumBlocks.RESPLENDENT_CUSHION.getId());
		basicItem(SpectrumItems.RESPLENDENT_FEATHER.get());
		basicItem(SpectrumItems.RESTORATION_TEA.get());
		basicItem(SpectrumItems.RING_OF_AERIAL_GRACE.get());
		basicItem(SpectrumItems.RING_OF_DENSER_STEPS.get());
		basicItem(SpectrumItems.RING_OF_PURSUIT.get());
		basicItem(SpectrumItems.ROCK_CANDY.get());
		simpleBlockItem(SpectrumBlocks.ROCK_CRYSTAL.getId());
		simpleBlockItem(SpectrumBlocks.ROTTEN_GROUND.getId());
	}

	private void registerModelGroup32() {
		simpleBlockItem(SpectrumBlocks.SACRED_SOIL.getId());
		basicItem(SpectrumItems.SALTED_JARAMEL_TART.get());
		basicItem(SpectrumItems.SALTED_JARAMEL_TRIFLE.get());
		simpleBlockItem(SpectrumBlocks.SAWBLADE_GRASS.getId());
		basicItem(SpectrumItems.SAWBLADE_HOLLY_BERRY.get());
		basicItem(SpectrumItems.SCONE.get());
		basicItem(SpectrumItems.SEDATIVES.get());
		var model809 = withExistingParent("semi_permeable_glass", ResourceLocation.parse("minecraft:block/glass"));
		basicItem(SpectrumItems.SEVEN_LEAGUE_BOOTS.get());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_BRICK_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_BRICKS.getId());
	}

	private void registerModelGroup33() {
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_TILE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_TILES.getId());
		withExistingParent(SpectrumBlocks.SHEEP_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.SHIELDGRASP_AMULET.get());
		simpleBlockItem(SpectrumBlocks.SHIMMEL.getId());
		simpleBlockItem(SpectrumBlocks.SHIMMERING_PRESERVATION_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.SHIMMERSTONE_BLOCK.getId());
		basicItem(SpectrumItems.SHIMMERSTONE_GEM.get());
		simpleBlockItem(SpectrumBlocks.SHIMMERSTONE_ORE.getId());
		withExistingParent(SpectrumBlocks.SHULKER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SILVERFISH_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SKELETON_IDOL.getId().toString(), modLoc("block/mob_block"));
		simpleBlockItem(SpectrumBlocks.SLATE_NOXCAP_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.SLATE_NOXCAP_GILLS.getId());
		simpleBlockItem(SpectrumBlocks.SLATE_NOXCAP_HYPHAE.getId());
		simpleBlockItem(SpectrumBlocks.SLATE_NOXCAP_STEM.getId());
		withExistingParent(SpectrumBlocks.SLATE_NOXSHROOM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/slate_noxshroom_type_1");
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_AMPHORA.getId());
		withExistingParent(SpectrumBlocks.SLATE_NOXWOOD_BUTTON.getId().toString(), modLoc("block/slate_noxwood_button_inventory"));
		basicItem(SpectrumBlocks.SLATE_NOXWOOD_DOOR.get().asItem());
		withExistingParent(SpectrumBlocks.SLATE_NOXWOOD_FENCE.getId().toString(), modLoc("block/slate_noxwood_fence_inventory"));
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_FENCE_GATE.getId());
		withExistingParent("slate_noxwood_hanging_sign", mcLoc("item/generated")).texture("layer0", "item/slate_noxwood_hanging_sign");
		withExistingParent(SpectrumBlocks.SLATE_NOXWOOD_LAMP.getId().toString(), modLoc("block/slate_noxwood_lamp_off"));
		withExistingParent(SpectrumBlocks.SLATE_NOXWOOD_LANTERN.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/slate_noxwood_lantern_item");
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_PLANKS.getId());
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_PRESSURE_PLATE.getId());
		withExistingParent("slate_noxwood_sign", mcLoc("item/generated")).texture("layer0", "item/slate_noxwood_sign");
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.SLATE_NOXWOOD_STAIRS.getId());
		withExistingParent(SpectrumBlocks.SLATE_NOXWOOD_TRAPDOOR.getId().toString(), modLoc("block/slate_noxwood_trapdoor_bottom"));
		withExistingParent(SpectrumBlocks.SLIME_IDOL.getId().toString(), modLoc("block/mob_block"));
		simpleBlockItem(SpectrumBlocks.SLUSH.getId());
		basicItem(SpectrumItems.SLUSHSLIDE.get());
		withExistingParent(SpectrumBlocks.SMALL_BLACK_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_black_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_PINK_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_pink_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_PURPLE_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_purple_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_RED_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_red_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_YELLOW_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_yellow_dragonjag");
		simpleBlockItem(SpectrumBlocks.SMOOTH_BASALT_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.SMOOTH_BASALT_STAIRS.getId());
		withExistingParent(SpectrumBlocks.SMOOTH_BASALT_WALL.getId().toString(), modLoc("block/smooth_basalt_wall_inventory"));
		simpleBlockItem(SpectrumBlocks.SNAPPING_IVY.getId());
		withExistingParent(SpectrumBlocks.SNOW_GOLEM_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.SOOTHING_BOUQUET.get());
		basicItem(SpectrumItems.SPECTRAL_SHARD.get());
		withExistingParent(SpectrumBlocks.SPIDER_IDOL.getId().toString(), modLoc("block/mob_block"));
	}

	private void registerModelGroup34() {
		basicItem(SpectrumItems.SPIRIT_INSTILLER_STRUCTURE_PLACER.get());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_HEART.getId());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.getId());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_LOG.getId());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_ROOTS.getId());
		withExistingParent(SpectrumBlocks.SPLINTERSPAWN_INFESTED_PYRITE.getId().toString(), modLoc("block/pyrite"));
		withExistingParent(SpectrumBlocks.SPLINTERSPAWN_INFESTED_SHALE_CLAY.getId().toString(), modLoc("block/shale_clay"));
		withExistingParent(SpectrumBlocks.SQUID_IDOL.getId().toString(), modLoc("block/mob_block"));
		basicItem(SpectrumItems.STAR_FRAGMENT.get());
		basicItem(SpectrumItems.STARDUST.get());
		simpleBlockItem(SpectrumBlocks.STARDUST_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.STONE_SHIMMERSTONE_LIGHT.getId());
	}

	private void registerModelGroup35() {
	}

	private void registerModelGroup36() {
		basicItem(SpectrumItems.STORM_STONE.get());
		withExistingParent(SpectrumBlocks.STRATINE_FLOATBLOCK.getId().toString(), modLoc("block/stratine_floatblock"));
		basicItem(SpectrumItems.STRATINE_FRAGMENTS.get());
		basicItem(SpectrumItems.STRATINE_GEM.get());
		withExistingParent(SpectrumBlocks.STRATINE_ORE.getId().toString(), modLoc("block/stratine_ore"));
		withExistingParent(SpectrumBlocks.STRAY_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.STRIDER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_HYPHAE.getId().toString(), modLoc("block/stripped_chestnut_noxcap_hyphae"));
		withExistingParent(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_STEM.getId().toString(), modLoc("block/stripped_chestnut_noxcap_stem"));
		withExistingParent(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_HYPHAE.getId().toString(), modLoc("block/stripped_ebony_noxcap_hyphae"));
		withExistingParent(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_STEM.getId().toString(), modLoc("block/stripped_ebony_noxcap_stem"));
		withExistingParent(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_HYPHAE.getId().toString(), modLoc("block/stripped_ivory_noxcap_hyphae"));
		withExistingParent(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_STEM.getId().toString(), modLoc("block/stripped_ivory_noxcap_stem"));
		withExistingParent(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_HYPHAE.getId().toString(), modLoc("block/stripped_slate_noxcap_hyphae"));
		withExistingParent(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_STEM.getId().toString(), modLoc("block/stripped_slate_noxcap_stem"));
		withExistingParent(SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.getId().toString(), modLoc("block/stripped_weeping_gala_log"));
		withExistingParent(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.getId().toString(), modLoc("block/stripped_weeping_gala_wood"));
		basicItem(SpectrumItems.SUGAR_STICK.get());
		basicItem(SpectrumItems.SUGARY_STAR_CANDY.get());
		basicItem(SpectrumItems.SURSTROMMING.get());
		withExistingParent(SpectrumBlocks.SUSPICIOUS_ASH.getId().toString(), modLoc("block/suspicious_ash_0"));
		withExistingParent(SpectrumBlocks.SUSPICIOUS_BLACK_SLUDGE.getId().toString(), modLoc("block/suspicious_black_sludge_0"));
		basicItem(SpectrumItems.SUSPICIOUS_BREW.get());
		withExistingParent(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getId().toString(), modLoc("block/suspicious_rotten_ground_0"));
		withExistingParent(SpectrumBlocks.SUSPICIOUS_SLUSH.getId().toString(), modLoc("block/suspicious_slush_0"));
		withExistingParent(SpectrumBlocks.SWEET_PEA.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/sweet_pea");
		basicItem(SpectrumItems.SYLPH_LEGGINGS.get());
		basicItem(SpectrumItems.TAKE_OFF_BELT.get());
	}

	private void registerModelGroup37() {
		withExistingParent(SpectrumBlocks.THREAT_CONFLUX.getId().toString(), modLoc("block/threat_conflux"));
		withExistingParent(SpectrumBlocks.TILLED_SHALE_CLAY.getId().toString(), modLoc("block/tilled_shale_clay"));
		withExistingParent(SpectrumBlocks.TILLED_SLUSH.getId().toString(), modLoc("block/tilled_slush"));
		withExistingParent(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getId().toString(), modLoc("block/tinted_preservation_glass"));
		var model923 = withExistingParent("tinted_semi_permeable_glass", ResourceLocation.parse("minecraft:block/tinted_glass"));
		withExistingParent(SpectrumBlocks.TINTING_STATION.getId().toString(), modLoc("block/tinting_station"));
		withExistingParent(SpectrumBlocks.TITRATION_BARREL.getId().toString(), modLoc("block/titration_barrel"));
		withExistingParent(SpectrumBlocks.TOPAZ_BASALT_LIGHT.getId().toString(), modLoc("block/topaz_basalt_light"));
		withExistingParent(SpectrumBlocks.TOPAZ_BLOCK.getId().toString(), modLoc("block/topaz_block"));
		withExistingParent(SpectrumBlocks.TOPAZ_BRICKS.getId().toString(), modLoc("block/topaz_bricks"));
		withExistingParent(SpectrumBlocks.TOPAZ_CALCITE_LIGHT.getId().toString(), modLoc("block/topaz_calcite_light"));
		withExistingParent(SpectrumBlocks.TOPAZ_CHIME.getId().toString(), modLoc("block/topaz_chime"));
		withExistingParent(SpectrumBlocks.TOPAZ_CHISELED_BASALT.getId().toString(), modLoc("block/topaz_chiseled_basalt"));
		withExistingParent(SpectrumBlocks.TOPAZ_CHISELED_CALCITE.getId().toString(), modLoc("block/topaz_chiseled_calcite"));
		withExistingParent(SpectrumBlocks.TOPAZ_GLASS.getId().toString(), modLoc("block/topaz_glass"));
		basicItem(SpectrumItems.TOPAZ_GLASS_ARROW.get());
		withExistingParent(SpectrumBlocks.TOPAZ_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/topaz_glass");
		withExistingParent(SpectrumBlocks.TOPAZ_ORE.getId().toString(), modLoc("block/topaz_ore"));
		withExistingParent(SpectrumBlocks.TOPAZ_PILLAR.getId().toString(), modLoc("block/topaz_pillar"));
		basicItem(SpectrumItems.TOPAZ_POWDER.get());
		withExistingParent(SpectrumBlocks.TOPAZ_POWDER_BLOCK.getId().toString(), modLoc("block/topaz_powder_block"));
		withExistingParent(SpectrumBlocks.TOPAZ_PYLON.getId().toString(), modLoc("block/topaz_pylon_head"));
		basicItem(SpectrumItems.TOPAZ_ROCK_CANDY.get());
		withExistingParent(SpectrumBlocks.TOPAZ_SEMI_PERMEABLE_GLASS.getId().toString(), modLoc("block/topaz_glass"));
		basicItem(SpectrumItems.TOPAZ_SHARD.get());
		basicItem(SpectrumItems.TOPAZ_SUGAR_STICK.get());
		basicItem(SpectrumItems.TOTEM_PENDANT.get());
		basicItem(SpectrumItems.TRIPLE_MEAT_POT_PIE.get());
		basicItem(SpectrumItems.TRIPLE_MEAT_POT_STEW.get());
		withExistingParent(SpectrumBlocks.TURTLE_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.UNIVERSE_SPYHOLE.getId().toString(), modLoc("block/universe_spyhole"));
		withExistingParent(SpectrumBlocks.UPGRADE_EFFICIENCY.getId().toString(), modLoc("block/upgrade_efficiency"));
		withExistingParent(SpectrumBlocks.UPGRADE_EFFICIENCY2.getId().toString(), modLoc("block/upgrade_efficiency"));
		withExistingParent(SpectrumBlocks.UPGRADE_EXPERIENCE.getId().toString(), modLoc("block/upgrade_experience"));
		withExistingParent(SpectrumBlocks.UPGRADE_EXPERIENCE2.getId().toString(), modLoc("block/upgrade_experience"));
		withExistingParent(SpectrumBlocks.UPGRADE_SPEED.getId().toString(), modLoc("block/upgrade_speed"));
		withExistingParent(SpectrumBlocks.UPGRADE_SPEED2.getId().toString(), modLoc("block/upgrade_speed"));
		withExistingParent(SpectrumBlocks.UPGRADE_SPEED3.getId().toString(), modLoc("block/upgrade_speed"));
		withExistingParent(SpectrumBlocks.UPGRADE_YIELD.getId().toString(), modLoc("block/upgrade_yield"));
		withExistingParent(SpectrumBlocks.UPGRADE_YIELD2.getId().toString(), modLoc("block/upgrade_yield"));
		withExistingParent(SpectrumBlocks.VANTACLAST.getId().toString(), modLoc("block/vantaclast"));
		withExistingParent(SpectrumBlocks.VARIA_SPROUT.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/varia_sprout");
		basicItem(SpectrumItems.VEGETAL.get());
		withExistingParent(SpectrumBlocks.VEGETAL_BLOCK.getId().toString(), modLoc("block/vegetal_block"));
		withExistingParent(SpectrumBlocks.VINTAGE_COLOR_PICKER.getId().toString(), modLoc("block/vintage_color_picker"));
		withExistingParent(SpectrumBlocks.WAXED_HUMMINGSTONE.getId().toString(), modLoc("block/hummingstone"));
	}

	private void registerModelGroup38() {
		withExistingParent(SpectrumBlocks.WEATHER_DETECTOR.getId().toString(), modLoc("block/weather_detector"));
		withExistingParent(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY.getId().toString(), modLoc("block/weathered_polished_shale_clay"));
		withExistingParent(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_SLAB.getId().toString(), modLoc("block/weathered_polished_shale_clay_slab"));
		withExistingParent(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_STAIRS.getId().toString(), modLoc("block/weathered_polished_shale_clay_stairs"));
		withExistingParent(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_SLAB.getId().toString(), modLoc("block/weathered_shale_clay_brick_slab"));
		withExistingParent(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_STAIRS.getId().toString(), modLoc("block/weathered_shale_clay_brick_stairs"));
		withExistingParent(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICKS.getId().toString(), modLoc("block/weathered_shale_clay_bricks"));
		withExistingParent(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_SLAB.getId().toString(), modLoc("block/weathered_shale_clay_tile_slab"));
		withExistingParent(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_STAIRS.getId().toString(), modLoc("block/weathered_shale_clay_tile_stairs"));
		withExistingParent(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILES.getId().toString(), modLoc("block/weathered_shale_clay_tiles"));
		basicItem(SpectrumItems.WEEPING_CIRCLET.get());
		withExistingParent(SpectrumBlocks.WEEPING_GALA_AMPHORA.getId().toString(), modLoc("block/weeping_gala_amphora"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_BARREL.getId().toString(), modLoc("block/weeping_gala_barrel"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_BUTTON.getId().toString(), modLoc("block/weeping_gala_button_inventory"));
		basicItem(SpectrumBlocks.WEEPING_GALA_DOOR.get().asItem());
		withExistingParent(SpectrumBlocks.WEEPING_GALA_FENCE.getId().toString(), modLoc("block/weeping_gala_fence_inventory"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_FENCE_GATE.getId().toString(), modLoc("block/weeping_gala_fence_gate"));
		withExistingParent("weeping_gala_hanging_sign", mcLoc("item/generated")).texture("layer0", "item/weeping_gala_hanging_sign");
		withExistingParent(SpectrumBlocks.WEEPING_GALA_LAMP.getId().toString(), modLoc("block/weeping_gala_lamp_off"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_LANTERN.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/weeping_gala_lantern_item");
		withExistingParent(SpectrumBlocks.WEEPING_GALA_LEAVES.getId().toString(), modLoc("block/weeping_gala_leaves"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_LIGHT.getId().toString(), modLoc("block/weeping_gala_light"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_LOG.getId().toString(), modLoc("block/weeping_gala_log"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_PILLAR.getId().toString(), modLoc("block/weeping_gala_pillar"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_PLANKS.getId().toString(), modLoc("block/weeping_gala_planks"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_PRESSURE_PLATE.getId().toString(), modLoc("block/weeping_gala_pressure_plate"));
		withExistingParent("weeping_gala_sign", mcLoc("item/generated")).texture("layer0", "item/weeping_gala_sign");
		withExistingParent(SpectrumBlocks.WEEPING_GALA_SLAB.getId().toString(), modLoc("block/weeping_gala_slab"));
		basicItem(SpectrumBlocks.WEEPING_GALA_SPRIG.get().asItem());
		withExistingParent(SpectrumBlocks.WEEPING_GALA_STAIRS.getId().toString(), modLoc("block/weeping_gala_stairs"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_TRAPDOOR.getId().toString(), modLoc("block/weeping_gala_trapdoor_bottom"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_WOOD.getId().toString(), modLoc("block/weeping_gala_wood"));
		basicItem(SpectrumItems.WEEPING_TART.get());
		withExistingParent(SpectrumBlocks.WET_LAVA_SPONGE.getId().toString(), modLoc("block/wet_lava_sponge"));
		basicItem(SpectrumItems.WHISPY_CIRCLET.get());
		basicItem(SpectrumItems.WHISPY_TART.get());
	}

	private void registerModelGroup39() {
		withExistingParent(SpectrumBlocks.WITCH_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.WITHER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.WITHER_SKELETON_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.ZOMBIE_IDOL.getId().toString(), modLoc("block/mob_block"));
	}
}