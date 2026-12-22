package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullType;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;

public class SpectrumItemModelProvider extends ItemModelProvider {

	public SpectrumItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, "spectrum", existingFileHelper);
	}

	@Override
	protected void registerModels() {
		registerBasicItems();
		registerSimpleBlockItems();
		registerParentedModels();
		registerBuilderModels();
		registerWallInventoryModels();
		registerButtonInventoryModels();
		registerFenceInventoryModels();
		registerSpawnEggModels();
		registerBannerPatternModels();
		registerHandheldModels();
		registerRemainingModels();
		registerGemstoneModels();
		registerNoxwoodModels();
		registerCalciteAndBasaltModels();
		registerColorModels();
		registerClusterModels();
		registerMediumBudModels();
		registerSkullModels();
	}

	private void registerGemstoneModels() {
		for (String gemstone : List.of("amethyst", "citrine", "topaz", "onyx", "moonstone")) {
			simpleBlockItem(modLoc(gemstone + "_basalt_light"));
			simpleBlockItem(modLoc(gemstone + "_bricks"));
			simpleBlockItem(modLoc(gemstone + "_calcite_light"));
			simpleBlockItem(modLoc(gemstone + "_chime"));
			simpleBlockItem(modLoc(gemstone + "_chiseled_basalt"));
			simpleBlockItem(modLoc(gemstone + "_chiseled_calcite"));
			simpleBlockItem(modLoc(gemstone + "_glass"));
			basicItem(modLoc(gemstone + "_glass_arrow"));
			withExistingParent(modLoc(gemstone + "_glass_pane").toString(), mcLoc("item/generated")).texture("layer0", modLoc("block/" + gemstone + "_glass"));
			simpleBlockItem(modLoc(gemstone + "_ore"));
			simpleBlockItem(modLoc(gemstone + "_pillar"));
			basicItem(modLoc(gemstone + "_powder"));
			simpleBlockItem(modLoc(gemstone + "_powder_block"));
			withExistingParent(modLoc(gemstone + "_pylon").toString(), modLoc("block/" + gemstone + "_pylon_head"));
			basicItem(modLoc(gemstone + "_rock_candy"));
			withExistingParent(modLoc(gemstone + "_semi_permeable_glass").toString(), modLoc("block/" + gemstone + "_glass"));
			basicItem(modLoc(gemstone + "_sugar_stick"));
			simpleBlockItem(modLoc("chiseled_" + gemstone));
			simpleBlockItem(modLoc("chiseled_" + gemstone + "_glass"));
			withExistingParent(modLoc("chiseled_" + gemstone + "_glass_pane").toString(), mcLoc("item/generated")).texture("layer0", modLoc("block/chiseled_" + gemstone + "_glass"));
			simpleBlockItem(modLoc("polished_" + gemstone));
			simpleBlockItem(modLoc("deepslate_" + gemstone + "_ore"));
			simpleBlockItem(modLoc("blackslag_" + gemstone + "_ore"));
		}

		for (String gemstone : List.of("citrine", "topaz", "onyx", "moonstone")) {
			simpleBlockItem(modLoc(gemstone + "_block"));
			simpleBlockItem(modLoc("budding_" + gemstone));
			basicItem(modLoc(gemstone + "_shard"));
		}

		registerGemstoneArrowLoadedCrossbowModels("glass_crest_crossbow");
		registerGemstoneArrowLoadedCrossbowModels("malachite_crossbow");
	}

	private void registerGemstoneArrowLoadedCrossbowModels(String crossbow) {
		List<String> gemstones = List.of("topaz", "amethyst", "citrine", "onyx", "moonstone");
		List<Float> projectileValues = List.of(0.3F, 0.4F, 0.5F, 0.6F, 0.7F);
		for (int index = 0; index < gemstones.size(); index++) {
			String modelName = crossbow + "_" + gemstones.get(index);
			float projectileValue = projectileValues.get(index);
			getBuilder(crossbow).override()
				.predicate(ResourceLocation.parse("charged"), 1F)
				.predicate(ResourceLocation.parse("projectile"), projectileValue)
				.model(getBuilder(modelName)).end();
			getBuilder(crossbow).override()
				.predicate(ResourceLocation.parse("oversized"), 1F)
				.predicate(ResourceLocation.parse("charged"), 1F)
				.predicate(ResourceLocation.parse("projectile"), projectileValue)
				.model(getBuilder(modelName + "_oversized")).end();
			withExistingParent(modLoc(modelName).toString(), modLoc("templates_item/crossbow_oversized")).texture("layer0", modLoc("item/" + modelName));
			String oversizedModelName = modelName + "_oversized";
			withExistingParent(modLoc(oversizedModelName).toString(), modLoc("templates_item/crossbow_oversized"))
				.texture("layer0", modLoc("item/" + oversizedModelName));
		}
	}

	private void registerNoxwoodModels() {
		for (String wood : List.of("chestnut", "slate", "ebony", "ivory")) {
			for (String suffix : List.of("block", "gills", "hyphae", "stem")) {
				simpleBlockItem(modLoc(wood + "_noxcap_" + suffix));
			}
			withExistingParent(modLoc("stripped_" + wood + "_noxcap_hyphae").toString(), modLoc("block/stripped_" + wood + "_noxcap_hyphae"));
			withExistingParent(modLoc("stripped_" + wood + "_noxcap_stem").toString(), modLoc("block/stripped_" + wood + "_noxcap_stem"));
			withExistingParent(modLoc(wood + "_noxshroom").toString(), mcLoc("item/generated")).texture("layer0", modLoc("block/" + wood + "_noxshroom_type_1"));

			String noxwood = wood + "_noxwood";
			simpleBlockItem(modLoc(noxwood + "_amphora"));
			buttonInventory(noxwood + "_button", modLoc("block/" + noxwood + "_planks"));
			basicItem(modLoc(noxwood + "_door"));
			fenceInventory(noxwood + "_fence", modLoc("block/" + noxwood + "_planks"));
			simpleBlockItem(modLoc(noxwood + "_fence_gate"));
			basicItem(modLoc(noxwood + "_hanging_sign"));
			withExistingParent(modLoc(noxwood + "_lamp").toString(), modLoc("block/" + noxwood + "_lamp_off"));
			singleTexture(noxwood + "_lantern", mcLoc("item/generated"), "layer0", modLoc("item/" + noxwood + "_lantern_item"));
			simpleBlockItem(modLoc(noxwood + "_light"));
			simpleBlockItem(modLoc(noxwood + "_pillar"));
			simpleBlockItem(modLoc(noxwood + "_planks"));
			simpleBlockItem(modLoc(noxwood + "_pressure_plate"));
			basicItem(modLoc(noxwood + "_sign"));
			simpleBlockItem(modLoc(noxwood + "_slab"));
			simpleBlockItem(modLoc(noxwood + "_stairs"));
			withExistingParent(modLoc(noxwood + "_trapdoor").toString(), modLoc("block/" + noxwood + "_trapdoor_bottom"));
		}
	}

	private void registerCalciteAndBasaltModels() {
		for (String stone : List.of("calcite", "basalt")) {
			String polishedStone = "polished_" + stone;
			simpleBlockItem(modLoc(polishedStone));
			buttonInventory(polishedStone + "_button", modLoc("block/" + polishedStone));
			simpleBlockItem(modLoc(polishedStone + "_crest"));
			simpleBlockItem(modLoc(polishedStone + "_pillar"));
			simpleBlockItem(modLoc(polishedStone + "_pressure_plate"));
			simpleBlockItem(modLoc(polishedStone + "_slab"));
			simpleBlockItem(modLoc(polishedStone + "_stairs"));
			wallInventory(polishedStone + "_wall", modLoc("block/" + polishedStone));
			simpleBlockItem(modLoc("chiseled_" + polishedStone));
			simpleBlockItem(modLoc("notched_" + polishedStone));

			for (String variant : List.of("brick", "tile")) {
				String blockName = stone + (variant.equals("brick") ? "_bricks" : "_tiles");
				simpleBlockItem(modLoc(blockName));
				simpleBlockItem(modLoc(stone + "_" + variant + "_slab"));
				simpleBlockItem(modLoc(stone + "_" + variant + "_stairs"));
				wallInventory(stone + "_" + variant + "_wall", modLoc("block/" + blockName));
				simpleBlockItem(modLoc("cracked_" + blockName));
			}
			simpleBlockItem(modLoc(stone + "_shimmerstone_light"));
			simpleBlockItem(modLoc("fusion_shrine_" + stone));
			simpleBlockItem(modLoc("item_bowl_" + stone));

			var engraved = withExistingParent(modLoc("moonstone_engraved_" + stone).toString(), modLoc("templates/moonstone_engraved_item"));
			engraved.texture("base", modLoc("block/polished_" + stone));
			engraved.texture("side", modLoc("block/" + stone + "_cap"));
			engraved.texture("overlay", modLoc("block/moonstone_engraved_overlay"));
		}

		for (String stone : List.of("calcite", "smooth_basalt")) {
			simpleBlockItem(modLoc(stone + "_slab"));
			simpleBlockItem(modLoc(stone + "_stairs"));
			wallInventory(stone + "_wall", mcLoc("block/" + stone));
		}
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
			buttonInventory(colorName + "_button", modLoc("block/" + colorName + "_planks"));
			simpleBlockItem(modLoc(colorName + "_chiseled_preservation_stone"));
			basicItem(modLoc(colorName + "_door"));
			fenceInventory(colorName + "_fence", modLoc("block/" + colorName + "_planks"));
			simpleBlockItem(modLoc(colorName + "_fence_gate"));
			simpleBlockItem(modLoc(colorName + "_glowblock"));
			simpleBlockItem(modLoc(colorName + "_grass_block"));
			singleTexture(colorName + "_hanging_sign", mcLoc("item/generated"), "layer0", modLoc("item/" + colorName + "_hanging_sign"));
			simpleBlockItem(modLoc(colorName + "_lamp"));
			simpleBlockItem(modLoc(colorName + "_leaves"));
			simpleBlockItem(modLoc(colorName + "_log"));
			basicItem(modLoc(colorName + "_pigment"));
			simpleBlockItem(modLoc(colorName + "_planks"));
			simpleBlockItem(modLoc(colorName + "_pressure_plate"));
			singleTexture(colorName + "_sapling", mcLoc("item/generated"), "layer0", modLoc("block/" + colorName + "_sapling"));
			singleTexture(colorName + "_short_grass", mcLoc("item/generated"), "layer0", modLoc("block/" + colorName + "_short_grass"));
			singleTexture(colorName + "_sign", mcLoc("item/generated"), "layer0", modLoc("item/" + colorName + "_sign"));
			simpleBlockItem(modLoc(colorName + "_slab"));
			simpleBlockItem(modLoc(colorName + "_spore_blossom"));
			simpleBlockItem(modLoc(colorName + "_stairs"));
			withExistingParent(modLoc(colorName + "_symbolic_basalt").toString(), modLoc("block/" + colorName + "_symbolic_basalt_1"));
			withExistingParent(modLoc(colorName + "_symbolic_calcite").toString(), modLoc("block/" + colorName + "_symbolic_calcite_1"));
			singleTexture(colorName + "_tall_grass", mcLoc("item/generated"), "layer0", modLoc("block/" + colorName + "_tall_grass_top"));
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

	private void registerRemainingModels() {
		var bedrockBow = withExistingParent("bedrock_bow", ResourceLocation.parse("item/bow"));
		bedrockBow.texture("layer0", "spectrum:item/bedrock_bow");
		bedrockBow.override().predicate(ResourceLocation.parse("pulling"), 1F)
			.model(getBuilder("bedrock_bow_pulling_0")).end();
		bedrockBow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 0.65F)
			.model(getBuilder("bedrock_bow_pulling_1")).end();
		bedrockBow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 0.9F)
			.model(getBuilder("bedrock_bow_pulling_2")).end();
		var bedrockBowPulling0 = withExistingParent("bedrock_bow_pulling_0", ResourceLocation.parse("item/bow"));
		bedrockBowPulling0.texture("layer0", "spectrum:item/bedrock_bow_pulling_0");
		var bedrockBowPulling1 = withExistingParent("bedrock_bow_pulling_1", ResourceLocation.parse("item/bow"));
		bedrockBowPulling1.texture("layer0", "spectrum:item/bedrock_bow_pulling_1");
		var bedrockBowPulling2 = withExistingParent("bedrock_bow_pulling_2", ResourceLocation.parse("item/bow"));
		bedrockBowPulling2.texture("layer0", "spectrum:item/bedrock_bow_pulling_2");
		var bedrockCrossbow = withExistingParent("bedrock_crossbow", ResourceLocation.parse("item/crossbow"));
		bedrockCrossbow.texture("layer0", "spectrum:item/bedrock_crossbow_standby");
		bedrockCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F)
			.model(getBuilder("bedrock_crossbow_pulling_0")).end();
		bedrockCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 0.58F)
			.model(getBuilder("bedrock_crossbow_pulling_1")).end();
		bedrockCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 1F)
			.model(getBuilder("bedrock_crossbow_pulling_2")).end();
		bedrockCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F)
			.model(getBuilder("bedrock_crossbow_arrow")).end();
		bedrockCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("firework"), 1F)
			.model(getBuilder("bedrock_crossbow_firework")).end();
		var bedrockCrossbowArrow = withExistingParent("bedrock_crossbow_arrow", ResourceLocation.parse("item/crossbow"));
		bedrockCrossbowArrow.texture("layer0", "spectrum:item/bedrock_crossbow_arrow");
		var bedrockCrossbowFirework = withExistingParent("bedrock_crossbow_firework", ResourceLocation.parse("item/crossbow"));
		bedrockCrossbowFirework.texture("layer0", "spectrum:item/bedrock_crossbow_firework");
		var bedrockCrossbowPulling0 = withExistingParent("bedrock_crossbow_pulling_0", ResourceLocation.parse("item/crossbow"));
		bedrockCrossbowPulling0.texture("layer0", "spectrum:item/bedrock_crossbow_pulling_0");
		var bedrockCrossbowPulling1 = withExistingParent("bedrock_crossbow_pulling_1", ResourceLocation.parse("item/crossbow"));
		bedrockCrossbowPulling1.texture("layer0", "spectrum:item/bedrock_crossbow_pulling_1");
		var bedrockCrossbowPulling2 = withExistingParent("bedrock_crossbow_pulling_2", ResourceLocation.parse("item/crossbow"));
		bedrockCrossbowPulling2.texture("layer0", "spectrum:item/bedrock_crossbow_pulling_2");
		var bedrockFishingRodCast = withExistingParent("bedrock_fishing_rod_cast", ResourceLocation.parse("item/fishing_rod"));
		bedrockFishingRodCast.texture("layer0", "spectrum:item/bedrock_fishing_rod_cast");
		var brightTwill = withExistingParent("bright_twill", ResourceLocation.parse("spectrum:item/twill"));
		brightTwill.texture("0", "spectrum:block/bright_twill");
		var celestialPocketwatch = withExistingParent("celestial_pocketwatch", ResourceLocation.parse("item/generated"));
		celestialPocketwatch.texture("layer0", "spectrum:item/celestial_pocketwatch");
		celestialPocketwatch.override().predicate(ResourceLocation.parse("active"), 1F)
			.model(getBuilder("celestial_pocketwatch_active")).end();
		var celestialPocketwatchActive = withExistingParent("celestial_pocketwatch_active", ResourceLocation.parse("item/generated"));
		celestialPocketwatchActive.texture("layer0", "spectrum:item/celestial_pocketwatch_active");
		var creativeInkAssortment = withExistingParent("creative_ink_assortment", ResourceLocation.parse("spectrum:item/ink_assortment"));
		var crescentClock = withExistingParent("crescent_clock", ResourceLocation.parse("item/generated"));
		crescentClock.texture("layer0", "spectrum:item/crescent_clock_0");
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 0.125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_1"))).end();
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 0.25F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_2"))).end();
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 0.375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_3"))).end();
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 0.5F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_4"))).end();
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 0.625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_5"))).end();
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 0.75F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_6"))).end();
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 0.875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_7"))).end();
		crescentClock.override().predicate(ResourceLocation.parse("phase"), 1F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/crescent_clock_spinning"))).end();
		var draconicTwinsword = withExistingParent("draconic_twinsword", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		draconicTwinsword.texture("layer0", "spectrum:item/draconic_twinsword");
		draconicTwinsword.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("reserved"), 0F)
			.model(getBuilder("draconic_twinsword_oversized")).end();
		draconicTwinsword.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("reserved"), 1F)
			.model(getBuilder("dragon_blank")).end();
		draconicTwinsword.override().predicate(ResourceLocation.parse("oversized"), 0F).predicate(ResourceLocation.parse("reserved"), 1F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/draconic_twinsword_phantom"))).end();
		var draconicTwinswordOversized = withExistingParent("draconic_twinsword_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized_xl"));
		draconicTwinswordOversized.texture("layer0", "spectrum:item/draconic_twinsword_oversized");
		var draconicTwinswordOversizedThirdPersonRightHandTransform = draconicTwinswordOversized.transforms().transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND);
		draconicTwinswordOversizedThirdPersonRightHandTransform.rotation(0F, -90F, 55F);
		draconicTwinswordOversizedThirdPersonRightHandTransform.translation(0F, -2F, 2.5F);
		draconicTwinswordOversizedThirdPersonRightHandTransform.scale(2.625F, 2.625F, 1.5F);
		draconicTwinswordOversizedThirdPersonRightHandTransform.end();
		var draconicTwinswordOversizedThirdPersonLeftHandTransform = draconicTwinswordOversized.transforms().transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND);
		draconicTwinswordOversizedThirdPersonLeftHandTransform.rotation(0F, 90F, -55F);
		draconicTwinswordOversizedThirdPersonLeftHandTransform.translation(0F, -2F, 2.5F);
		draconicTwinswordOversizedThirdPersonLeftHandTransform.scale(2.625F, 2.625F, 1.5F);
		draconicTwinswordOversizedThirdPersonLeftHandTransform.end();
		var draconicTwinswordOversizedFirstPersonRightHandTransform = draconicTwinswordOversized.transforms().transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND);
		draconicTwinswordOversizedFirstPersonRightHandTransform.rotation(0F, -90F, 25F);
		draconicTwinswordOversizedFirstPersonRightHandTransform.translation(2.6F, -2F, 0F);
		draconicTwinswordOversizedFirstPersonRightHandTransform.scale(2F, 2F, 1.25F);
		draconicTwinswordOversizedFirstPersonRightHandTransform.end();
		var draconicTwinswordOversizedFirstPersonLeftHandTransform = draconicTwinswordOversized.transforms().transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND);
		draconicTwinswordOversizedFirstPersonLeftHandTransform.rotation(0F, 90F, -25F);
		draconicTwinswordOversizedFirstPersonLeftHandTransform.translation(2.6F, -2F, 0F);
		draconicTwinswordOversizedFirstPersonLeftHandTransform.scale(2F, 2F, 1.25F);
		draconicTwinswordOversizedFirstPersonLeftHandTransform.end();
		var dragonBlank = withExistingParent("dragon_blank", ResourceLocation.parse("item/generated"));
		dragonBlank.texture("layer0", "spectrum:item/dragon_blank");
		var dragonTalon = withExistingParent("dragon_talon", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		dragonTalon.texture("layer0", "spectrum:item/dragon_talon");
		dragonTalon.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("reserved"), 0F)
			.model(getBuilder("dragon_talon_oversized")).end();
		dragonTalon.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("reserved"), 1F)
			.model(getBuilder("dragon_blank")).end();
		dragonTalon.override().predicate(ResourceLocation.parse("oversized"), 0F).predicate(ResourceLocation.parse("reserved"), 1F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/dragon_talon_phantom"))).end();
		var dragonTalonOversized = withExistingParent("dragon_talon_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		dragonTalonOversized.texture("layer0", "spectrum:item/dragon_talon_oversized");
		var dragonTalonOversizedFirstPersonRightHandTransform = dragonTalonOversized.transforms().transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND);
		dragonTalonOversizedFirstPersonRightHandTransform.rotation(0F, -90F, 25F);
		dragonTalonOversizedFirstPersonRightHandTransform.translation(2.6F, 5F, 1.2F);
		dragonTalonOversizedFirstPersonRightHandTransform.scale(1.25F, 1.25F, 1.25F);
		dragonTalonOversizedFirstPersonRightHandTransform.end();
		var dragonTalonOversizedFirstPersonLeftHandTransform = dragonTalonOversized.transforms().transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND);
		dragonTalonOversizedFirstPersonLeftHandTransform.rotation(0F, 90F, -25F);
		dragonTalonOversizedFirstPersonLeftHandTransform.translation(2.6F, 5F, 1.2F);
		dragonTalonOversizedFirstPersonLeftHandTransform.scale(1.25F, 1.25F, 1.25F);
		dragonTalonOversizedFirstPersonLeftHandTransform.end();
		var dreamflayer = withExistingParent("dreamflayer", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		dreamflayer.texture("layer0", "spectrum:item/dreamflayer");
		dreamflayer.override().predicate(ResourceLocation.parse("activated"), 1F)
			.model(getBuilder("dreamflayer_activated")).end();
		dreamflayer.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("dreamflayer_oversized")).end();
		var dreamflayerActivated = withExistingParent("dreamflayer_activated", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		dreamflayerActivated.texture("layer0", "spectrum:item/dreamflayer_activated");
		dreamflayerActivated.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("activated"), 1F)
			.model(getBuilder("dreamflayer_activated_oversized")).end();
		var dreamflayerActivatedOversized = withExistingParent("dreamflayer_activated_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		dreamflayerActivatedOversized.texture("layer0", "spectrum:item/dreamflayer_activated_oversized");
		var dreamflayerOversized = withExistingParent("dreamflayer_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		dreamflayerOversized.texture("layer0", "spectrum:item/dreamflayer_oversized");
		var enchantedGoldenCarrot = withExistingParent("enchanted_golden_carrot", ResourceLocation.parse("minecraft:item/golden_carrot"));
		var enderSplice = withExistingParent("ender_splice", ResourceLocation.parse("item/generated"));
		enderSplice.texture("layer0", "spectrum:item/ender_splice");
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.1F)
			.model(getBuilder("ender_splice_player")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.2F)
			.model(getBuilder("ender_splice_overworld")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.3F)
			.model(getBuilder("ender_splice_the_nether")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.4F)
			.model(getBuilder("ender_splice_the_end")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.5F)
			.model(getBuilder("ender_splice_deeper_down")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.6F)
			.model(getBuilder("ender_splice_the_conservatory")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.7F)
			.model(getBuilder("ender_splice_the_aether")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 0.8F)
			.model(getBuilder("ender_splice_spatial_storage")).end();
		enderSplice.override().predicate(ResourceLocation.parse("bound"), 1F)
			.model(getBuilder("ender_splice_other")).end();
		var enderSpliceDeeperDown = withExistingParent("ender_splice_deeper_down", ResourceLocation.parse("item/generated"));
		enderSpliceDeeperDown.texture("layer0", "spectrum:item/ender_splice_deeper_down");
		var enderSpliceOther = withExistingParent("ender_splice_other", ResourceLocation.parse("item/generated"));
		enderSpliceOther.texture("layer0", "spectrum:item/ender_splice_other");
		var enderSpliceOverworld = withExistingParent("ender_splice_overworld", ResourceLocation.parse("item/generated"));
		enderSpliceOverworld.texture("layer0", "spectrum:item/ender_splice_overworld");
		var enderSplicePlayer = withExistingParent("ender_splice_player", ResourceLocation.parse("item/generated"));
		enderSplicePlayer.texture("layer0", "spectrum:item/ender_splice_player");
		var enderSpliceSpatialStorage = withExistingParent("ender_splice_spatial_storage", ResourceLocation.parse("item/generated"));
		enderSpliceSpatialStorage.texture("layer0", "spectrum:item/ender_splice_spatial_storage");
		var enderSpliceTheAether = withExistingParent("ender_splice_the_aether", ResourceLocation.parse("item/generated"));
		enderSpliceTheAether.texture("layer0", "spectrum:item/ender_splice_the_aether");
		var enderSpliceTheConservatory = withExistingParent("ender_splice_the_conservatory", ResourceLocation.parse("item/generated"));
		enderSpliceTheConservatory.texture("layer0", "spectrum:item/ender_splice_the_conservatory");
		var enderSpliceTheEnd = withExistingParent("ender_splice_the_end", ResourceLocation.parse("item/generated"));
		enderSpliceTheEnd.texture("layer0", "spectrum:item/ender_splice_the_end");
		var enderSpliceTheNether = withExistingParent("ender_splice_the_nether", ResourceLocation.parse("item/generated"));
		enderSpliceTheNether.texture("layer0", "spectrum:item/ender_splice_the_nether");
		var ferociousGlassCrestBident = withExistingParent("ferocious_glass_crest_bident", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		ferociousGlassCrestBident.texture("layer0", "spectrum:item/ferocious_glass_crest_bident");
		ferociousGlassCrestBident.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("bident_throwing"), 0F)
			.model(getBuilder("ferocious_glass_crest_bident_oversized")).end();
		ferociousGlassCrestBident.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("bident_throwing"), 0.5F)
			.model(getBuilder("ferocious_glass_crest_bident_oversized_throwing")).end();
		var ferociousGlassCrestBidentOversized = withExistingParent("ferocious_glass_crest_bident_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		ferociousGlassCrestBidentOversized.texture("layer0", "spectrum:item/ferocious_glass_crest_bident_oversized");
		var ferociousGlassCrestBidentOversizedThrowing = withExistingParent("ferocious_glass_crest_bident_oversized_throwing", ResourceLocation.parse("spectrum:templates_item/handheld_oversized_throwing"));
		ferociousGlassCrestBidentOversizedThrowing.texture("layer0", "spectrum:item/ferocious_glass_crest_bident_oversized");
		var fractalGlassCrestBident = withExistingParent("fractal_glass_crest_bident", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		fractalGlassCrestBident.texture("layer0", "spectrum:item/fractal_glass_crest_bident");
		fractalGlassCrestBident.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("fractal_glass_crest_bident_oversized")).end();
		fractalGlassCrestBident.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("bident_throwing"), 0.5F)
			.model(getBuilder("fractal_glass_crest_bident_oversized_throwing")).end();
		fractalGlassCrestBident.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("bident_throwing"), 1F)
			.model(getBuilder("fractal_glass_crest_bident_oversized_projectile")).end();
		var fractalGlassCrestBidentOversized = withExistingParent("fractal_glass_crest_bident_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		fractalGlassCrestBidentOversized.texture("layer0", "spectrum:item/fractal_glass_crest_bident_oversized");
		var fractalGlassCrestBidentOversizedProjectile = withExistingParent("fractal_glass_crest_bident_oversized_projectile", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		fractalGlassCrestBidentOversizedProjectile.texture("layer0", "spectrum:item/fractal_glass_crest_bident_oversized_projectile");
		var fractalGlassCrestBidentOversizedThrowing = withExistingParent("fractal_glass_crest_bident_oversized_throwing", ResourceLocation.parse("spectrum:templates_item/handheld_oversized_throwing"));
		fractalGlassCrestBidentOversizedThrowing.texture("layer0", "spectrum:item/fractal_glass_crest_bident_oversized");
		var glassCrestCrossbow = withExistingParent("glass_crest_crossbow", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbow.texture("layer0", "spectrum:item/glass_crest_crossbow_standby");
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("glass_crest_crossbow_standby_oversized")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F)
			.model(getBuilder("glass_crest_crossbow_pulling_0")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("pulling"), 1F)
			.model(getBuilder("glass_crest_crossbow_pulling_0_oversized")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 0.58F)
			.model(getBuilder("glass_crest_crossbow_pulling_1")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 0.58F)
			.model(getBuilder("glass_crest_crossbow_pulling_1_oversized")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 1F)
			.model(getBuilder("glass_crest_crossbow_pulling_2")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 1F)
			.model(getBuilder("glass_crest_crossbow_pulling_2_oversized")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F)
			.model(getBuilder("glass_crest_crossbow_arrow")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("charged"), 1F)
			.model(getBuilder("glass_crest_crossbow_arrow_oversized")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.1F)
			.model(getBuilder("glass_crest_crossbow_firework")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.1F)
			.model(getBuilder("glass_crest_crossbow_firework_oversized")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.2F)
			.model(getBuilder("glass_crest_crossbow_glass")).end();
		glassCrestCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.2F)
			.model(getBuilder("glass_crest_crossbow_glass_oversized")).end();
		var glassCrestCrossbowArrow = withExistingParent("glass_crest_crossbow_arrow", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowArrow.texture("layer0", "spectrum:item/glass_crest_crossbow_arrow");
		var glassCrestCrossbowArrowOversized = withExistingParent("glass_crest_crossbow_arrow_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowArrowOversized.texture("layer0", "spectrum:item/glass_crest_crossbow_arrow_oversized");
		var glassCrestCrossbowFirework = withExistingParent("glass_crest_crossbow_firework", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowFirework.texture("layer0", "spectrum:item/glass_crest_crossbow_firework");
		var glassCrestCrossbowFireworkOversized = withExistingParent("glass_crest_crossbow_firework_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowFireworkOversized.texture("layer0", "spectrum:item/glass_crest_crossbow_firework_oversized");
		var glassCrestCrossbowGlass = withExistingParent("glass_crest_crossbow_glass", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowGlass.texture("layer0", "spectrum:item/glass_crest_crossbow_glass");
		var glassCrestCrossbowGlassOversized = withExistingParent("glass_crest_crossbow_glass_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowGlassOversized.texture("layer0", "spectrum:item/glass_crest_crossbow_glass_oversized");

		var glassCrestCrossbowPulling0 = withExistingParent("glass_crest_crossbow_pulling_0", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowPulling0.texture("layer0", "spectrum:item/glass_crest_crossbow_pulling_0");
		var glassCrestCrossbowPulling0Oversized = withExistingParent("glass_crest_crossbow_pulling_0_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowPulling0Oversized.texture("layer0", "spectrum:item/glass_crest_crossbow_pulling_0_oversized");

		var glassCrestCrossbowPulling1 = withExistingParent("glass_crest_crossbow_pulling_1", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowPulling1.texture("layer0", "spectrum:item/glass_crest_crossbow_pulling_1");
		var glassCrestCrossbowPulling1Oversized = withExistingParent("glass_crest_crossbow_pulling_1_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowPulling1Oversized.texture("layer0", "spectrum:item/glass_crest_crossbow_pulling_1_oversized");
		var glassCrestCrossbowPulling2 = withExistingParent("glass_crest_crossbow_pulling_2", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowPulling2.texture("layer0", "spectrum:item/glass_crest_crossbow_pulling_2");
		var glassCrestCrossbowPulling2Oversized = withExistingParent("glass_crest_crossbow_pulling_2_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowPulling2Oversized.texture("layer0", "spectrum:item/glass_crest_crossbow_pulling_2_oversized");
		var glassCrestCrossbowStandbyOversized = withExistingParent("glass_crest_crossbow_standby_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		glassCrestCrossbowStandbyOversized.texture("layer0", "spectrum:item/glass_crest_crossbow_standby_oversized");

		var glassCrestUltraGreatsword = withExistingParent("glass_crest_ultra_greatsword", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		glassCrestUltraGreatsword.texture("layer0", "spectrum:item/glass_crest_ultra_greatsword");
		glassCrestUltraGreatsword.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("glass_crest_ultra_greatsword_oversized")).end();
		var glassCrestUltraGreatswordOversized = withExistingParent("glass_crest_ultra_greatsword_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		glassCrestUltraGreatswordOversized.texture("layer0", "spectrum:item/glass_crest_ultra_greatsword_oversized");
		var glassCrestWorkstaff = withExistingParent("glass_crest_workstaff", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		glassCrestWorkstaff.texture("layer0", "spectrum:item/glass_crest_workstaff");
		glassCrestWorkstaff.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("glass_crest_workstaff_oversized")).end();

		var glassCrestWorkstaffOversized = withExistingParent("glass_crest_workstaff_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		glassCrestWorkstaffOversized.texture("layer0", "spectrum:item/glass_crest_workstaff_oversized");
		var jadeTwill = withExistingParent("jade_twill", ResourceLocation.parse("spectrum:item/twill"));
		jadeTwill.texture("0", "spectrum:block/jade_twill");
		var knottedSword = withExistingParent("knotted_sword", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		knottedSword.texture("layer0", "spectrum:item/knotted_sword");
		knottedSword.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("knotted_sword_oversized")).end();
		var knottedSwordOversized = withExistingParent("knotted_sword_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		knottedSwordOversized.texture("layer0", "spectrum:item/knotted_sword_oversized");
		var knowledgeGem = withExistingParent("knowledge_gem", ResourceLocation.parse("item/generated"));
		knowledgeGem.texture("layer0", "spectrum:item/knowledge_gem0");
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.0001F)
			.model(getBuilder("knowledge_gem1")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.001F)
			.model(getBuilder("knowledge_gem2")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.0025F)
			.model(getBuilder("knowledge_gem3")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.005F)
			.model(getBuilder("knowledge_gem4")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.01F)
			.model(getBuilder("knowledge_gem5")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.025F)
			.model(getBuilder("knowledge_gem6")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.05F)
			.model(getBuilder("knowledge_gem7")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.1F)
			.model(getBuilder("knowledge_gem8")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.25F)
			.model(getBuilder("knowledge_gem9")).end();
		knowledgeGem.override().predicate(ResourceLocation.parse("stored_experience_10000"), 0.5F)
			.model(getBuilder("knowledge_gem10")).end();

		var knowledgeGem1 = withExistingParent("knowledge_gem1", ResourceLocation.parse("item/generated"));
		knowledgeGem1.texture("layer0", "spectrum:item/knowledge_gem1");
		var knowledgeGem2 = withExistingParent("knowledge_gem2", ResourceLocation.parse("item/generated"));
		knowledgeGem2.texture("layer0", "spectrum:item/knowledge_gem2");
		var knowledgeGem3 = withExistingParent("knowledge_gem3", ResourceLocation.parse("item/generated"));
		knowledgeGem3.texture("layer0", "spectrum:item/knowledge_gem3");
		var knowledgeGem4 = withExistingParent("knowledge_gem4", ResourceLocation.parse("item/generated"));
		knowledgeGem4.texture("layer0", "spectrum:item/knowledge_gem4");
		var knowledgeGem5 = withExistingParent("knowledge_gem5", ResourceLocation.parse("item/generated"));
		knowledgeGem5.texture("layer0", "spectrum:item/knowledge_gem5");

		var knowledgeGem6 = withExistingParent("knowledge_gem6", ResourceLocation.parse("item/generated"));
		knowledgeGem6.texture("layer0", "spectrum:item/knowledge_gem6");
		var knowledgeGem7 = withExistingParent("knowledge_gem7", ResourceLocation.parse("item/generated"));
		knowledgeGem7.texture("layer0", "spectrum:item/knowledge_gem7");
		var knowledgeGem8 = withExistingParent("knowledge_gem8", ResourceLocation.parse("item/generated"));
		knowledgeGem8.texture("layer0", "spectrum:item/knowledge_gem8");
		var knowledgeGem9 = withExistingParent("knowledge_gem9", ResourceLocation.parse("item/generated"));
		knowledgeGem9.texture("layer0", "spectrum:item/knowledge_gem9");
		var knowledgeGem10 = withExistingParent("knowledge_gem10", ResourceLocation.parse("item/generated"));
		knowledgeGem10.texture("layer0", "spectrum:item/knowledge_gem10");

		var lagoonRodCast = withExistingParent("lagoon_rod_cast", ResourceLocation.parse("item/fishing_rod"));
		lagoonRodCast.texture("layer0", "spectrum:item/lagoon_rod_cast");
		var malachiteBident = withExistingParent("malachite_bident", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		malachiteBident.texture("layer0", "spectrum:item/malachite_bident");
		malachiteBident.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("bident_throwing"), 0F)
			.model(getBuilder("malachite_bident_oversized")).end();
		malachiteBident.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("bident_throwing"), 0.5F)
			.model(getBuilder("malachite_bident_oversized_throwing")).end();
		var malachiteBidentOversized = withExistingParent("malachite_bident_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		malachiteBidentOversized.texture("layer0", "spectrum:item/malachite_bident_oversized");
		var malachiteBidentOversizedThrowing = withExistingParent("malachite_bident_oversized_throwing", ResourceLocation.parse("spectrum:templates_item/handheld_oversized_throwing"));
		malachiteBidentOversizedThrowing.texture("layer0", "spectrum:item/malachite_bident_oversized");
		var malachiteCrossbow = withExistingParent("malachite_crossbow", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbow.texture("layer0", "spectrum:item/malachite_crossbow_standby");
		malachiteCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("malachite_crossbow_standby_oversized")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F)
			.model(getBuilder("malachite_crossbow_pulling_0")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("pulling"), 1F)
			.model(getBuilder("malachite_crossbow_pulling_0_oversized")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 0.58F)
			.model(getBuilder("malachite_crossbow_pulling_1")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 0.58F)
			.model(getBuilder("malachite_crossbow_pulling_1_oversized")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 1F)
			.model(getBuilder("malachite_crossbow_pulling_2")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("pulling"), 1F).predicate(ResourceLocation.parse("pull"), 1F)
			.model(getBuilder("malachite_crossbow_pulling_2_oversized")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F)
			.model(getBuilder("malachite_crossbow_arrow")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("charged"), 1F)
			.model(getBuilder("malachite_crossbow_arrow_oversized")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.1F)
			.model(getBuilder("malachite_crossbow_firework")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.1F)
			.model(getBuilder("malachite_crossbow_firework_oversized")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.2F)
			.model(getBuilder("malachite_crossbow_glass")).end();
		malachiteCrossbow.override().predicate(ResourceLocation.parse("oversized"), 1F).predicate(ResourceLocation.parse("charged"), 1F).predicate(ResourceLocation.parse("projectile"), 0.2F)
			.model(getBuilder("malachite_crossbow_glass_oversized")).end();

		var malachiteCrossbowArrow = withExistingParent("malachite_crossbow_arrow", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowArrow.texture("layer0", "spectrum:item/malachite_crossbow_arrow");
		var malachiteCrossbowArrowOversized = withExistingParent("malachite_crossbow_arrow_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowArrowOversized.texture("layer0", "spectrum:item/malachite_crossbow_arrow_oversized");

		var malachiteCrossbowFirework = withExistingParent("malachite_crossbow_firework", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowFirework.texture("layer0", "spectrum:item/malachite_crossbow_firework");
		var malachiteCrossbowFireworkOversized = withExistingParent("malachite_crossbow_firework_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowFireworkOversized.texture("layer0", "spectrum:item/malachite_crossbow_firework_oversized");
		var malachiteCrossbowGlass = withExistingParent("malachite_crossbow_glass", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowGlass.texture("layer0", "spectrum:item/malachite_crossbow_glass");
		var malachiteCrossbowGlassOversized = withExistingParent("malachite_crossbow_glass_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowGlassOversized.texture("layer0", "spectrum:item/malachite_crossbow_glass_oversized");

		var malachiteCrossbowPulling0 = withExistingParent("malachite_crossbow_pulling_0", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowPulling0.texture("layer0", "spectrum:item/malachite_crossbow_pulling_0");

		var malachiteCrossbowPulling0Oversized = withExistingParent("malachite_crossbow_pulling_0_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowPulling0Oversized.texture("layer0", "spectrum:item/malachite_crossbow_pulling_0_oversized");
		var malachiteCrossbowPulling1 = withExistingParent("malachite_crossbow_pulling_1", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowPulling1.texture("layer0", "spectrum:item/malachite_crossbow_pulling_1");
		var malachiteCrossbowPulling1Oversized = withExistingParent("malachite_crossbow_pulling_1_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowPulling1Oversized.texture("layer0", "spectrum:item/malachite_crossbow_pulling_1_oversized");
		var malachiteCrossbowPulling2 = withExistingParent("malachite_crossbow_pulling_2", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowPulling2.texture("layer0", "spectrum:item/malachite_crossbow_pulling_2");
		var malachiteCrossbowPulling2Oversized = withExistingParent("malachite_crossbow_pulling_2_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowPulling2Oversized.texture("layer0", "spectrum:item/malachite_crossbow_pulling_2_oversized");

		var malachiteCrossbowStandbyOversized = withExistingParent("malachite_crossbow_standby_oversized", ResourceLocation.parse("spectrum:templates_item/crossbow_oversized"));
		malachiteCrossbowStandbyOversized.texture("layer0", "spectrum:item/malachite_crossbow_standby_oversized");
		var malachiteUltraGreatsword = withExistingParent("malachite_ultra_greatsword", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		malachiteUltraGreatsword.texture("layer0", "spectrum:item/malachite_ultra_greatsword");
		malachiteUltraGreatsword.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("malachite_ultra_greatsword_oversized")).end();
		var malachiteUltraGreatswordOversized = withExistingParent("malachite_ultra_greatsword_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		malachiteUltraGreatswordOversized.texture("layer0", "spectrum:item/malachite_ultra_greatsword_oversized");

		var malachiteWorkstaff = withExistingParent("malachite_workstaff", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		malachiteWorkstaff.texture("layer0", "spectrum:item/malachite_workstaff");
		malachiteWorkstaff.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("malachite_workstaff_oversized")).end();
		var malachiteWorkstaffOversized = withExistingParent("malachite_workstaff_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		malachiteWorkstaffOversized.texture("layer0", "spectrum:item/malachite_workstaff_oversized");
		var moltenRodCast = withExistingParent("molten_rod_cast", ResourceLocation.parse("item/fishing_rod"));
		moltenRodCast.texture("layer0", "spectrum:item/molten_rod_cast");

		var mysteriousCompass = withExistingParent("mysterious_compass", ResourceLocation.parse("item/generated"));
		mysteriousCompass.texture("layer0", "spectrum:item/mysterious_compass_16");
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0F)
			.model(getBuilder("mysterious_compass")).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.015625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_17"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.046875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_18"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.078125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_19"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.109375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_20"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.140625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_21"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.171875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_22"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.203125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_23"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.234375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_24"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.265625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_25"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.296875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_26"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.328125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_27"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.359375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_28"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.390625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_29"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.421875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_30"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.453125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_31"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.484375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_00"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.515625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_01"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.546875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_02"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.578125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_03"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.609375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_04"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.640625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_05"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.671875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_06"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.703125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_07"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.734375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_08"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.765625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_09"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.796875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_10"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.828125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_11"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.859375F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_12"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.890625F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_13"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.921875F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_14"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.953125F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_compass_15"))).end();
		mysteriousCompass.override().predicate(ResourceLocation.parse("angle"), 0.984375F)
			.model(getBuilder("mysterious_compass")).end();
		var mysteriousLocket = withExistingParent("mysterious_locket", ResourceLocation.parse("item/generated"));
		mysteriousLocket.texture("layer0", "spectrum:item/mysterious_locket");
		mysteriousLocket.override().predicate(ResourceLocation.parse("socketed"), 1F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/mysterious_locket_socketed"))).end();
		var nectarLance = withExistingParent("nectar_lance", ResourceLocation.parse("spectrum:templates_item/handheld_oversized"));
		nectarLance.texture("layer0", "spectrum:item/nectar_lance");
		nectarLance.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getBuilder("nectar_lance_oversized")).end();
		var nectarLanceOversized = withExistingParent("nectar_lance_oversized", ResourceLocation.parse("spectrum:templates_item/handheld_oversized_xl"));
		nectarLanceOversized.texture("layer0", "spectrum:item/nectar_lance_oversized");
		var omniAccelerator = withExistingParent("omni_accelerator", ResourceLocation.parse("item/generated"));
		omniAccelerator.texture("layer0", "spectrum:item/omni_accelerator_item");
		omniAccelerator.override().predicate(ResourceLocation.parse("oversized"), 1F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/omni_accelerator_held"))).end();

		var paltaeriaGem = withExistingParent("paltaeria_gem", ResourceLocation.parse("minecraft:item/generated"));
		paltaeriaGem.texture("layer0", "spectrum:item/paltaeria_gem");
		var paltaeriaGemGroundTransform = paltaeriaGem.transforms().transform(ItemDisplayContext.GROUND);
		paltaeriaGemGroundTransform.rotation(0F, 0F, 180F);
		paltaeriaGemGroundTransform.translation(0F, -4.5F, 0F);
		paltaeriaGemGroundTransform.scale(0.5F, 0.5F, 0.5F);
		paltaeriaGemGroundTransform.end();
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
			.model(getBuilder("bedrock_fishing_rod_cast")).end();
		handheldItem(SpectrumItems.CONSTRUCTORS_STAFF.get());
		withExistingParent(modLoc("draconic_twinsword_phantom").toString(), mcLoc("item/handheld")).texture("layer0", "item/draconic_twinsword_phantom");
		withExistingParent(modLoc("dragon_talon_phantom").toString(), mcLoc("item/handheld")).texture("layer0", "item/dragon_talon_phantom");
		handheldItem(SpectrumItems.DRAGONRENDING_PICKAXE.get());
		withExistingParent(modLoc("lagoon_rod").toString(), mcLoc("item/handheld_rod")).texture("layer0", "item/lagoon_rod");
		getBuilder("lagoon_rod").override()
			.predicate(ResourceLocation.parse("minecraft:cast"), 1.0F)
			.model(getBuilder("lagoon_rod_cast")).end();
		handheldItem(SpectrumItems.LUCKY_PICKAXE.get());
		withExistingParent(modLoc("molten_rod").toString(), mcLoc("item/handheld_rod")).texture("layer0", "item/molten_rod");
		getBuilder("molten_rod").override()
			.predicate(ResourceLocation.parse("minecraft:cast"), 1.0F)
			.model(getBuilder("molten_rod_cast")).end();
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

	private void registerBasicItems() {
		basicItem(SpectrumItems.AETHER_GRACED_NECTAR_GLOVES.get());
		basicItem(SpectrumItems.AETHER_VESTIGES.get());
		basicItem(SpectrumItems.ALOE_LEAF.get());
		basicItem(SpectrumBlocks.AMARANTH_BUSHEL.get().asItem());
		basicItem(SpectrumItems.AMARANTH_GRAINS.get());
		basicItem(SpectrumItems.AQUA_REGIA.get());
		basicItem(SpectrumItems.ARTISANS_ATLAS.get());
		basicItem(SpectrumItems.ARTISTS_PALETTE.get());
		basicItem(SpectrumItems.ASH_FLAKES.get());
		basicItem(SpectrumItems.ASHEN_CIRCLET.get());
		basicItem(SpectrumItems.ASHEN_TART.get());
		basicItem(SpectrumItems.AZALEA_TEA.get());
		basicItem(SpectrumItems.AZURE_DIKE_BELT.get());
		basicItem(SpectrumItems.AZURE_DIKE_RING.get());
		basicItem(SpectrumItems.AZURESQUE_DIKE_CORE.get());
		basicItem(SpectrumItems.AZURITE_GLASS_AMPOULE.get());
		basicItem(SpectrumItems.BAG_OF_HOLDING.get());
		basicItem(SpectrumItems.BAGNUN.get());
		basicItem(SpectrumItems.BANYASH.get());
		basicItem(SpectrumItems.BEDROCK_BOOTS.get());
		basicItem(SpectrumItems.BEDROCK_CHESTPLATE.get());
		basicItem(SpectrumItems.BEDROCK_DUST.get());
		basicItem(SpectrumItems.BEDROCK_HELMET.get());
		basicItem(SpectrumItems.BEDROCK_LEGGINGS.get());
		basicItem(SpectrumItems.BEDROCK_SHEARS.get());
		basicItem(SpectrumItems.BERLINER.get());
		basicItem(SpectrumItems.BISMUTH_CRYSTAL.get());
		basicItem(SpectrumItems.BISMUTH_FLAKE.get());
		basicItem(SpectrumItems.BLOCK_FLOODER.get());
		basicItem(SpectrumItems.BLOOD_ORCHID_PETAL.get());
		basicItem(SpectrumItems.BLOODBOIL_SYRUP.get());
		basicItem(SpectrumItems.BLOODSTONE_GLASS_AMPOULE.get());
		basicItem(SpectrumItems.BODACIOUS_BERRY_BAR.get());
		basicItem(SpectrumItems.BONE_ASH.get());
		basicItem(SpectrumItems.BOTTLE_OF_DECAY_AWAY.get());
		basicItem(SpectrumItems.BOTTLE_OF_FADING.get());
		basicItem(SpectrumItems.BOTTLE_OF_FAILING.get());
		basicItem(SpectrumItems.BOTTLE_OF_FORFEITURE.get());
		basicItem(SpectrumItems.BOTTLE_OF_RUIN.get());
		basicItem(SpectrumItems.BREWERS_HANDBOOK.get());
		basicItem(SpectrumItems.BRISTLE_MEAD.get());
		basicItem(SpectrumItems.BUCKET_OF_ERASER.get());
		basicItem(SpectrumItems.BUCKET_OF_KOI.get());
		basicItem(SpectrumItems.CHAUVE_SOURIS_AU_VIN.get());
		basicItem(SpectrumItems.CHEONG.get());
		basicItem(SpectrumItems.CHRYSOCOLLA.get());
		basicItem(SpectrumItems.CINDERHEARTH_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.CIRCLET_OF_ARROGANCE.get());
		basicItem(SpectrumItems.CLOTTED_CREAM.get());
		basicItem(SpectrumBlocks.CLOVER.get().asItem());
		basicItem(SpectrumItems.COOKED_LIZARD_MEAT.get());
		basicItem(SpectrumItems.COTTON_CLOUD_BOOTS.get());
		basicItem(SpectrumItems.CRAFTING_TABLET.get());
		basicItem(SpectrumItems.CRAWFISH.get());
		basicItem(SpectrumItems.CRAWFISH_COCKTAIL.get());
		basicItem(SpectrumItems.CREAM_PASTRY.get());
		basicItem(SpectrumItems.DEMON_TEA.get());
		basicItem(SpectrumItems.DEMON_TRIFLE.get());
		basicItem(SpectrumItems.DIVINATION_HEART.get());
		basicItem(SpectrumItems.DOOMBLOOM_SEED.get());
		basicItem(SpectrumItems.DOWNSTONE_FRAGMENTS.get());
		basicItem(SpectrumItems.DRAGONBONE_BROTH.get());
		basicItem(SpectrumItems.DRAGONBONE_CHUNK.get());
		basicItem(SpectrumItems.DRAGONROT_BUCKET.get());
		basicItem(SpectrumItems.ENCHANTED_STAR_CANDY.get());
		basicItem(SpectrumItems.ENCHANTER_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.ENCHANTMENT_CANVAS.get());
		basicItem(SpectrumBlocks.ENDER_HOPPER.get().asItem());
		basicItem(SpectrumItems.EVERNECTAR.get());
		basicItem(SpectrumItems.EVERPROMISE_RIBBON.get());
		basicItem(SpectrumItems.FADED_KOI.get());
		basicItem(SpectrumItems.FANCIFUL_BELT.get());
		basicItem(SpectrumItems.FANCIFUL_BISMUTH_RING.get());
		basicItem(SpectrumItems.FANCIFUL_CIRCLET.get());
		basicItem(SpectrumItems.FANCIFUL_GLOVES.get());
		basicItem(SpectrumItems.FANCIFUL_PENDANT.get());
		basicItem(SpectrumItems.FANCIFUL_TUFF_RING.get());
		basicItem(SpectrumItems.FEROCIOUS_CHESTPLATE.get());
		basicItem(SpectrumItems.FETCHLING_HELMET.get());
		basicItem(SpectrumItems.FISHCAKE.get());
		basicItem(SpectrumItems.FISSURE_PLUM.get());
		basicItem(SpectrumBlocks.FOUR_LEAF_CLOVER.get().asItem());
		basicItem(SpectrumItems.FREIGEIST.get());
		basicItem(SpectrumItems.FRESH_CHOCOLATE.get());
		basicItem(SpectrumItems.FROSTBITE_ESSENCE.get());
		basicItem(SpectrumItems.FUSION_SHRINE_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.GERMINATED_JADE_VINE_BULB.get());
		basicItem(SpectrumItems.GILDED_BOOK.get());
		basicItem(SpectrumItems.GLASS_PEACH.get());
		basicItem(SpectrumItems.GLEAMING_PIN.get());
		basicItem(SpectrumItems.GLEAMING_STAR_CANDY.get());
		basicItem(SpectrumItems.GLISTERING_JELLY_TEA.get());
		basicItem(SpectrumItems.GLISTERING_MELON_SEEDS.get());
		basicItem(SpectrumItems.GLOVES_OF_DAWNS_GRASP.get());
		basicItem(SpectrumItems.GLOW_PHANTOM_FRAME.get());
		basicItem(SpectrumItems.GLOW_VISION_GOGGLES.get());
		basicItem(SpectrumItems.GOLDEN_BRISTLE_TEA.get());
		basicItem(SpectrumItems.GUIDEBOOK.get());
		basicItem(SpectrumItems.HARE_ROAST.get());
		basicItem(SpectrumItems.HEARTSINGERS_REWARD.get());
		basicItem(SpectrumItems.HIBERNATING_JADE_VINE_BULB.get());
		basicItem(SpectrumItems.HONEY_PASTRY.get());
		basicItem(SpectrumItems.HOT_CHOCOLATE.get());
		basicItem(SpectrumItems.IMBRIFER_COOKBOOK.get());
		basicItem(SpectrumItems.IMPERIAL_COOKBOOK.get());
		basicItem(SpectrumItems.INCANDESCENT_ESSENCE.get());
		basicItem(SpectrumItems.INK_ASSORTMENT.get());
		basicItem(SpectrumItems.JADE_JELLY.get());
		basicItem(SpectrumItems.JADE_VINE_PETALS.get());
		basicItem(SpectrumItems.JADE_WINE.get());
		basicItem(SpectrumBlocks.JADEITE_LOTUS_BULB.get().asItem());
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
		basicItem(SpectrumItems.LE_FISHE_AU_CHOCOLAT.get());
		basicItem(SpectrumItems.LIQUID_CRYSTAL_BUCKET.get());
		basicItem(SpectrumItems.LIZARD_MEAT.get());
		basicItem(SpectrumItems.LUCKY_ROLL.get());
		basicItem(SpectrumItems.MAGNIFICENT_STAR_CANDY.get());
		basicItem(SpectrumItems.MALACHITE_GLASS_ARROW.get());
		basicItem(SpectrumItems.MEATLOAF.get());
		basicItem(SpectrumItems.MEATLOAF_SANDWICH.get());
		basicItem(SpectrumItems.MELLOW_SHALLOT_SOUP.get());
		basicItem(SpectrumItems.MELLOW_STAR_CANDY.get());
		basicItem(SpectrumItems.MELOCHITES_COOKBOOK_VOL_1.get());
		basicItem(SpectrumItems.MELOCHITES_COOKBOOK_VOL_2.get());
		basicItem(SpectrumItems.MERMAIDS_GEM.get());
		basicItem(SpectrumItems.MERMAIDS_JAM.get());
		basicItem(SpectrumItems.MERMAIDS_POPCORN.get());
		basicItem(SpectrumItems.MIDNIGHT_ABERRATION.get());
		basicItem(SpectrumItems.MIDNIGHT_CHIP.get());
		basicItem(SpectrumItems.MIDNIGHT_SOLUTION_BUCKET.get());
		basicItem(SpectrumItems.MILKY_RESIN.get());
		basicItem(SpectrumItems.MONSTER_TRIFLE.get());
		basicItem(SpectrumItems.MOONSTONE_CORE.get());
		basicItem(SpectrumItems.MOONSTRUCK_NECTAR.get());
		basicItem(SpectrumItems.MORCHELLA.get());
		basicItem(SpectrumItems.MUSIC_DISC_ALRIGHT.get());
		basicItem(SpectrumItems.MUSIC_DISC_CREDITS.get());
		basicItem(SpectrumItems.MUSIC_DISC_DISCOVERY.get());
		basicItem(SpectrumItems.MUSIC_DISC_DIVINITY.get());
		basicItem(SpectrumItems.MYCEYLON.get());
		basicItem(SpectrumItems.MYCEYLON_APPLE_PIE.get());
		basicItem(SpectrumItems.MYCEYLON_COOKIE.get());
		basicItem(SpectrumItems.MYCEYLON_PUMPKIN_PIE.get());
		basicItem(SpectrumItems.NEAT_RING.get());
		basicItem(SpectrumItems.NECTARDEW_BURGEON.get());
		basicItem(SpectrumItems.NECTERED_VIOGNIER.get());
		basicItem(SpectrumItems.NEOLITH.get());
		basicItem(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.get().asItem());
		basicItem(SpectrumItems.NIGHT_SALTS.get());
		basicItem(SpectrumItems.NIGHTDEW_SPROUT.get());
		basicItem(SpectrumItems.OREAD_BOOTS.get());
		basicItem(SpectrumItems.PALTAERIA_FRAGMENTS.get());
		basicItem(SpectrumBlocks.PARAMETRIC_MINING_DEVICE.get().asItem());
		basicItem(SpectrumItems.PEACH_CREAM.get());
		basicItem(SpectrumItems.PEACH_JAM.get());
		basicItem(SpectrumItems.PEACHES_FLAMBE.get());
		basicItem(SpectrumItems.PEDESTAL_TIER_1_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.PEDESTAL_TIER_2_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.PEDESTAL_TIER_3_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.PERTURBED_EYE.get());
		basicItem(SpectrumItems.PHANTOM_FRAME.get());
		basicItem(SpectrumItems.PIGMENT_PALETTE.get());
		basicItem(SpectrumItems.POISONERS_HANDBOOK.get());
		basicItem(SpectrumItems.PRICKLY_BAYLEAF.get());
		basicItem(SpectrumBlocks.PRIMORDIAL_BRAZIER.get().asItem());
		basicItem(SpectrumBlocks.PRIMORDIAL_CAMPFIRE.get().asItem());
		basicItem(SpectrumItems.PRIMORDIAL_LIGHTER.get());
		basicItem(SpectrumBlocks.PRIMORDIAL_TORCH.get().asItem());
		basicItem(SpectrumItems.PRISM_SCALE.get());
		basicItem(SpectrumItems.PUFF_CIRCLET.get());
		basicItem(SpectrumItems.PUFF_TART.get());
		basicItem(SpectrumItems.PURE_ALCOHOL.get());
		basicItem(SpectrumItems.PURE_AZURITE.get());
		basicItem(SpectrumItems.PURE_BLOODSTONE.get());
		basicItem(SpectrumItems.PURE_COAL.get());
		basicItem(SpectrumItems.PURE_COPPER.get());
		basicItem(SpectrumItems.PURE_DIAMOND.get());
		basicItem(SpectrumItems.PURE_ECHO.get());
		basicItem(SpectrumItems.PURE_EMERALD.get());
		basicItem(SpectrumItems.PURE_GLOWSTONE.get());
		basicItem(SpectrumItems.PURE_GOLD.get());
		basicItem(SpectrumItems.PURE_IRON.get());
		basicItem(SpectrumItems.PURE_LAPIS.get());
		basicItem(SpectrumItems.PURE_MALACHITE.get());
		basicItem(SpectrumItems.PURE_NETHERITE_SCRAP.get());
		basicItem(SpectrumItems.PURE_PRISMARINE.get());
		basicItem(SpectrumItems.PURE_QUARTZ.get());
		basicItem(SpectrumItems.PURE_REDSTONE.get());
		basicItem(SpectrumItems.PYRITE_CHUNK.get());
		basicItem(SpectrumItems.QUITOXIC_POWDER.get());
		basicItem(SpectrumBlocks.QUITOXIC_REEDS.get().asItem());
		basicItem(SpectrumItems.RABBIT_CREAM_PIE.get());
		basicItem(SpectrumItems.RADIANCE_PIN.get());
		basicItem(SpectrumItems.RAW_AZURITE.get());
		basicItem(SpectrumItems.RAW_BLOODSTONE.get());
		basicItem(SpectrumItems.RAW_MALACHITE.get());
		basicItem(SpectrumItems.REPRISE.get());
		basicItem(SpectrumItems.RESONANCE_SHARD.get());
		basicItem(SpectrumItems.RESPLENDENT_FEATHER.get());
		basicItem(SpectrumItems.RESTORATION_TEA.get());
		basicItem(SpectrumItems.RING_OF_AERIAL_GRACE.get());
		basicItem(SpectrumItems.RING_OF_DENSER_STEPS.get());
		basicItem(SpectrumItems.RING_OF_PURSUIT.get());
		basicItem(SpectrumItems.ROCK_CANDY.get());
		basicItem(SpectrumItems.SALTED_JARAMEL_TART.get());
		basicItem(SpectrumItems.SALTED_JARAMEL_TRIFLE.get());
		basicItem(SpectrumItems.SAWBLADE_HOLLY_BERRY.get());
		basicItem(SpectrumItems.SCONE.get());
		basicItem(SpectrumItems.SEDATIVES.get());
		basicItem(SpectrumItems.SEVEN_LEAGUE_BOOTS.get());
		basicItem(SpectrumItems.SHIELDGRASP_AMULET.get());
		basicItem(SpectrumItems.SHIMMERSTONE_GEM.get());
		basicItem(SpectrumItems.SLUSHSLIDE.get());
		basicItem(SpectrumItems.SOOTHING_BOUQUET.get());
		basicItem(SpectrumItems.SPECTRAL_SHARD.get());
		basicItem(SpectrumItems.SPIRIT_INSTILLER_STRUCTURE_PLACER.get());
		basicItem(SpectrumItems.STAR_FRAGMENT.get());
		basicItem(SpectrumItems.STARDUST.get());
		basicItem(SpectrumItems.STORM_STONE.get());
		basicItem(SpectrumItems.STRATINE_FRAGMENTS.get());
		basicItem(SpectrumItems.STRATINE_GEM.get());
		basicItem(SpectrumItems.SUGAR_STICK.get());
		basicItem(SpectrumItems.SUGARY_STAR_CANDY.get());
		basicItem(SpectrumItems.SURSTROMMING.get());
		basicItem(SpectrumItems.SUSPICIOUS_BREW.get());
		basicItem(SpectrumItems.SYLPH_LEGGINGS.get());
		basicItem(SpectrumItems.TAKE_OFF_BELT.get());
		basicItem(SpectrumItems.TOTEM_PENDANT.get());
		basicItem(SpectrumItems.TRIPLE_MEAT_POT_PIE.get());
		basicItem(SpectrumItems.TRIPLE_MEAT_POT_STEW.get());
		basicItem(SpectrumItems.VEGETAL.get());
		basicItem(SpectrumItems.WEEPING_CIRCLET.get());
		basicItem(SpectrumBlocks.WEEPING_GALA_DOOR.get().asItem());
		basicItem(SpectrumBlocks.WEEPING_GALA_SPRIG.get().asItem());
		basicItem(SpectrumItems.WEEPING_TART.get());
		basicItem(SpectrumItems.WHISPY_CIRCLET.get());
		basicItem(SpectrumItems.WHISPY_TART.get());
	}

	private void registerSimpleBlockItems() {
		simpleBlockItem(SpectrumBlocks.ANCIENT_CHISELED_POLISHED_BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.ANDESITE_SHIMMERSTONE_LIGHT.getId());
		simpleBlockItem(SpectrumBlocks.ASH.getId());
		simpleBlockItem(SpectrumBlocks.ASHEN_BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.AZURITE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.AZURITE_ORE.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_BRICK_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BASAL_MARBLE_TILE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.BEDROCK_DUST_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.BISMUTH_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.BISMUTH_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.BLACK_HOLE_CHEST.getId());
		simpleBlockItem(SpectrumBlocks.BLACK_MATERIA.getId());
		simpleBlockItem(SpectrumBlocks.BLACK_SLUDGE.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG_AZURITE_ORE.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BLACKSLAG_BRICK_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_SHINGLES.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_TILE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.BONE_ASH_TILES.getId());
		simpleBlockItem(SpectrumBlocks.CHISELED_POLISHED_BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.CINDERHEARTH.getId());
		simpleBlockItem(SpectrumBlocks.DREAM_CHISELED_PRESERVATION_STONE.getId());
		simpleBlockItem(SpectrumBlocks.DREAM_GATE.getId());
		simpleBlockItem(SpectrumBlocks.ENDER_DROPPER.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILES.getId());
		simpleBlockItem(SpectrumBlocks.FIERY_SHOOTING_STAR.getId());
		simpleBlockItem(SpectrumBlocks.FROSTBITE_CRYSTAL.getId());
		simpleBlockItem(SpectrumBlocks.GEMSTONE_SHOOTING_STAR.getId());
		simpleBlockItem(SpectrumBlocks.GIANT_MOSS_BALL.getId());
		simpleBlockItem(SpectrumBlocks.GLISTERING_MELON.getId());
		simpleBlockItem(SpectrumBlocks.GLISTERING_SHOOTING_STAR.getId());
		simpleBlockItem(SpectrumBlocks.LAVA_SPONGE.getId());
		simpleBlockItem(SpectrumBlocks.LIGHT_LEVEL_DETECTOR.getId());
		simpleBlockItem(SpectrumBlocks.LONGING_CHIMERA.getId());
		simpleBlockItem(SpectrumBlocks.MALACHITE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.MALACHITE_ORE.getId());
		simpleBlockItem(SpectrumBlocks.MIXED_GEMSTONE_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.MIXED_REFINED_CRYSTAL_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.MOSS_BALL.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASAL_MARBLE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASAL_MARBLE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BASAL_MARBLE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_PRESSURE_PLATE.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BLACKSLAG_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH_PILLAR.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_SHALE_CLAY.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_SHALE_CLAY_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.POLISHED_SHALE_CLAY_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.POTION_WORKSHOP.getId());
		simpleBlockItem(SpectrumBlocks.POWDER_CHISELED_PRESERVATION_STONE.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_BLOCK_DETECTOR.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_CHEST.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_GLASS.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_ITEM_BOWL.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_REDSTONE_DETECTOR.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_REDSTONE_EMITTER.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_ROUNDEL.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.PRESERVATION_STONE.getId());
		simpleBlockItem(SpectrumBlocks.PRISTINE_SHOOTING_STAR.getId());
		simpleBlockItem(SpectrumBlocks.PURE_AZURITE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_BLOODSTONE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_COAL_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_COPPER_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_DIAMOND_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_ECHO_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_EMERALD_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_GLOWSTONE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_GOLD_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_IRON_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_LAPIS_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_MALACHITE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_NETHERITE_SCRAP_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_PRISMARINE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_QUARTZ_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PURE_REDSTONE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE.getId());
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
		simpleBlockItem(SpectrumBlocks.PYRITE_TILES.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_TUBING.getId());
		simpleBlockItem(SpectrumBlocks.PYRITE_VENT.getId());
		simpleBlockItem(SpectrumBlocks.RADIANT_GLASS.getId());
		simpleBlockItem(SpectrumBlocks.RADIATING_ENDER.getId());
		simpleBlockItem(SpectrumBlocks.RAW_AZURITE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.RAW_BLOODSTONE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.RAW_MALACHITE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.REDSTONE_SAND.getId());
		simpleBlockItem(SpectrumBlocks.RESPLENDENT_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.RESPLENDENT_CARPET.getId());
		simpleBlockItem(SpectrumBlocks.RESPLENDENT_CUSHION.getId());
		simpleBlockItem(SpectrumBlocks.ROCK_CRYSTAL.getId());
		simpleBlockItem(SpectrumBlocks.ROTTEN_GROUND.getId());
		simpleBlockItem(SpectrumBlocks.SACRED_SOIL.getId());
		simpleBlockItem(SpectrumBlocks.SAWBLADE_GRASS.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_BRICK_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_BRICK_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_TILE_SLAB.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_TILE_STAIRS.getId());
		simpleBlockItem(SpectrumBlocks.SHALE_CLAY_TILES.getId());
		simpleBlockItem(SpectrumBlocks.SHIMMEL.getId());
		simpleBlockItem(SpectrumBlocks.SHIMMERING_PRESERVATION_BRICKS.getId());
		simpleBlockItem(SpectrumBlocks.SHIMMERSTONE_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.SHIMMERSTONE_ORE.getId());
		simpleBlockItem(SpectrumBlocks.SLUSH.getId());
		simpleBlockItem(SpectrumBlocks.SNAPPING_IVY.getId());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_HEART.getId());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.getId());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_LOG.getId());
		simpleBlockItem(SpectrumBlocks.SPIRIT_SALLOW_ROOTS.getId());
		simpleBlockItem(SpectrumBlocks.STARDUST_BLOCK.getId());
		simpleBlockItem(SpectrumBlocks.STONE_SHIMMERSTONE_LIGHT.getId());
	}

	private void registerParentedModels() {
		withExistingParent(SpectrumBlocks.APRICOTTI.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/apricotti");
		withExistingParent(SpectrumBlocks.ASH_PILE.getId().toString(), modLoc("block/ash_pile_height2"));
		withExistingParent("ashen_circlet_cooldown", mcLoc("item/generated")).texture("layer0", "item/ashen_circlet_cooldown");
		withExistingParent(SpectrumBlocks.AXOLOTL_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.BASAL_MARBLE_TILES.getId().toString(), modLoc("block/basal_marble_tiles"));
		withExistingParent(SpectrumBlocks.BAT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.BEDROCK_ANVIL.getId().toString(), modLoc("block/bedrock_anvil"));
		withExistingParent(SpectrumBlocks.BEE_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent("blackest_lotus", mcLoc("item/generated")).texture("layer0", "item/blackest_lotus");
		withExistingParent(SpectrumBlocks.BLACKSLAG_BRICKS.getId().toString(), modLoc("block/blackslag_bricks"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_COAL_ORE.getId().toString(), modLoc("block/blackslag_coal_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_COPPER_ORE.getId().toString(), modLoc("block/blackslag_copper_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_DIAMOND_ORE.getId().toString(), modLoc("block/blackslag_diamond_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_EMERALD_ORE.getId().toString(), modLoc("block/blackslag_emerald_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_GOLD_ORE.getId().toString(), modLoc("block/blackslag_gold_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_IRON_ORE.getId().toString(), modLoc("block/blackslag_iron_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_LAPIS_ORE.getId().toString(), modLoc("block/blackslag_lapis_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.getId().toString(), modLoc("block/blackslag_malachite_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_REDSTONE_ORE.getId().toString(), modLoc("block/blackslag_redstone_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/blackslag_shimmerstone_light"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_ORE.getId().toString(), modLoc("block/blackslag_shimmerstone_ore"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_SLAB.getId().toString(), modLoc("block/blackslag_slab"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_STAIRS.getId().toString(), modLoc("block/blackslag_stairs"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TILE_SLAB.getId().toString(), modLoc("block/blackslag_tile_slab"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TILE_STAIRS.getId().toString(), modLoc("block/blackslag_tile_stairs"));
		withExistingParent(SpectrumBlocks.BLACKSLAG_TILES.getId().toString(), modLoc("block/blackslag_tiles"));
		withExistingParent(SpectrumBlocks.BLAZE_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.BLAZING_CRYSTAL.getId().toString(), modLoc("block/blazing_crystal"));
		withExistingParent(SpectrumBlocks.BLOCK_BREAKER.getId().toString(), modLoc("block/block_breaker"));
		withExistingParent(SpectrumBlocks.BLOCK_DETECTOR.getId().toString(), modLoc("block/block_detector"));
		withExistingParent(SpectrumBlocks.BLOCK_PLACER.getId().toString(), modLoc("block/block_placer"));
		withExistingParent(SpectrumBlocks.BLOOD_ORCHID.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/blood_orchid5");
		withExistingParent(SpectrumBlocks.BLOODSTONE_BRICKS.getId().toString(), modLoc("block/bloodstone_bricks"));
		withExistingParent(SpectrumBlocks.BOTTOMLESS_BUNDLE.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_empty");
		withExistingParent("bottomless_bundle_empty_locked", mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_empty_locked");
		withExistingParent("bottomless_bundle_filled", mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_filled");
		withExistingParent("bottomless_bundle_filled_locked", mcLoc("item/generated")).texture("layer0", "item/bottomless_bundle_filled_locked");
		withExistingParent(SpectrumBlocks.BRISTLE_SPROUTS.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/bristle_sprouts_1");
		withExistingParent(SpectrumBlocks.CAT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.CHICKEN_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.COBBLED_BLACKSLAG.getId().toString(), modLoc("block/cobbled_blackslag"));
		withExistingParent(SpectrumBlocks.COBBLED_BLACKSLAG_SLAB.getId().toString(), modLoc("block/cobbled_blackslag_slab"));
		withExistingParent(SpectrumBlocks.COBBLED_BLACKSLAG_STAIRS.getId().toString(), modLoc("block/cobbled_blackslag_stairs"));
		withExistingParent(SpectrumBlocks.COLOR_PICKER.getId().toString(), modLoc("block/color_picker"));
		withExistingParent(SpectrumBlocks.COLORFUL_SHOOTING_STAR.getId().toString(), modLoc("block/colorful_shooting_star"));
		withExistingParent(SpectrumBlocks.COMPACTING_CHEST.getId().toString(), modLoc("block/compacting_chest"));
		var model243 = withExistingParent("concealing_oils", ResourceLocation.parse("minecraft:item/generated"));
		model243.texture("layer0", ResourceLocation.parse("spectrum:item/concealing_oils"));
		model243.texture("layer1", ResourceLocation.parse("spectrum:item/concealing_oils_tint"));
		model243.texture("layer2", ResourceLocation.parse("spectrum:item/concealing_oils_overlay"));
		withExistingParent(SpectrumBlocks.COW_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.CRACKED_BLACKSLAG_BRICKS.getId().toString(), modLoc("block/cracked_blackslag_bricks"));
		withExistingParent(SpectrumBlocks.CRACKED_BLACKSLAG_TILES.getId().toString(), modLoc("block/cracked_blackslag_tiles"));
		withExistingParent(SpectrumBlocks.CRACKED_DRAGONBONE.getId().toString(), modLoc("block/cracked_dragonbone"));
		withExistingParent(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.getId().toString(), modLoc("block/cracked_end_portal_frame_none"));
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
		withExistingParent(SpectrumBlocks.CRYSTAL_APOTHECARY.getId().toString(), modLoc("block/crystal_apothecary"));
		withExistingParent(SpectrumBlocks.DAYDREAMER.getId().toString(), modLoc("block/daydreamer"));
		withExistingParent(SpectrumBlocks.DEEP_LIGHT_CHISELED_PRESERVATION_STONE.getId().toString(), modLoc("block/deep_light_chiseled_preservation_stone"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_AZURITE_ORE.getId().toString(), modLoc("block/deepslate_azurite_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_MALACHITE_ORE.getId().toString(), modLoc("block/deepslate_malachite_ore"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/deepslate_shimmerstone_light"));
		withExistingParent(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_ORE.getId().toString(), modLoc("block/deepslate_shimmerstone_ore"));
		withExistingParent(SpectrumBlocks.DIKE_CHISELED_PRESERVATION_STONE.getId().toString(), modLoc("block/dike_chiseled_preservation_stone"));
		withExistingParent(SpectrumBlocks.DIKE_GATE.getId().toString(), modLoc("block/dike_gate"));
		withExistingParent(SpectrumBlocks.DIKE_GATE_FOUNTAIN.getId().toString(), modLoc("block/dike_gate_fountain"));
		withExistingParent(SpectrumBlocks.DIORITE_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/diorite_shimmerstone_light"));
		withExistingParent(SpectrumBlocks.DOWNSTONE.getId().toString(), modLoc("block/downstone"));
		withExistingParent(SpectrumBlocks.DRAGONBONE.getId().toString(), modLoc("block/dragonbone"));
		withExistingParent(SpectrumBlocks.ENCHANTER.getId().toString(), modLoc("block/enchanter"));
		withExistingParent("enchantment_canvas_bound", mcLoc("item/generated")).texture("layer0", "item/enchantment_canvas_bound");
		withExistingParent(SpectrumBlocks.ENDER_DRAGON_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.ENDER_GLASS.getId().toString(), modLoc("block/ender_glass_solid"));
		withExistingParent(SpectrumBlocks.ENDERMAN_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.ENDERMITE_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.ETHEREAL_PLATFORM.getId().toString(), modLoc("block/ethereal_platform"));
		withExistingParent(SpectrumBlocks.EVOKER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.FISH_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.FOX_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.GHAST_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.GLOW_SQUID_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.GOAT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.GRANITE_SHIMMERSTONE_LIGHT.getId().toString(), modLoc("block/granite_shimmerstone_light"));
		var model376 = withExistingParent("greater_potion_pendant", ResourceLocation.parse("minecraft:item/generated"));
		model376.texture("layer0", ResourceLocation.parse("spectrum:item/greater_potion_pendant_base"));
		model376.texture("layer1", ResourceLocation.parse("spectrum:item/greater_potion_pendant_overlay_1"));
		model376.texture("layer2", ResourceLocation.parse("spectrum:item/greater_potion_pendant_overlay_2"));
		model376.texture("layer3", ResourceLocation.parse("spectrum:item/greater_potion_pendant_overlay_3"));
		withExistingParent(SpectrumBlocks.GUARDIAN_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.HEARTBOUND_CHEST.getId().toString(), modLoc("block/heartbound_chest"));
		withExistingParent(SpectrumBlocks.HORSE_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.HOVER_BLOCK.getId().toString(), modLoc("block/hover_block"));
		withExistingParent(SpectrumBlocks.HUMMING_BELL.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/humming_bell");
		withExistingParent(SpectrumBlocks.HUMMINGSTONE.getId().toString(), modLoc("block/hummingstone"));
		withExistingParent(SpectrumBlocks.HUMMINGSTONE_GLASS.getId().toString(), modLoc("block/hummingstone_glass"));
		withExistingParent(SpectrumBlocks.HUMMINGSTONE_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/hummingstone_glass");
		withExistingParent(SpectrumBlocks.ILLUSIONER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.INCANDESCENT_AMALGAM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/incandescent_amalgam");
		withExistingParent(SpectrumBlocks.INFESTED_BLACKSLAG.getId().toString(), modLoc("block/blackslag"));
		var model410 = withExistingParent("infused_beverage", ResourceLocation.parse("minecraft:item/generated"));
		model410.texture("layer0", ResourceLocation.parse("spectrum:item/infused_beverage"));
		model410.texture("layer1", ResourceLocation.parse("spectrum:item/infused_beverage_highlight"));
		withExistingParent(SpectrumItems.INK_FLASK.getId().toString(), mcLoc("item/generated")).texture("layer0", "item/ink_flask_base");
		var model412 = withExistingParent("ink_flask_full", ResourceLocation.parse("minecraft:item/generated"));
		model412.texture("layer0", ResourceLocation.parse("spectrum:item/ink_flask_base"));
		model412.texture("layer1", ResourceLocation.parse("spectrum:item/ink_flask_overlay_full"));
		var model413 = withExistingParent("ink_flask_partial", ResourceLocation.parse("minecraft:item/generated"));
		model413.texture("layer0", ResourceLocation.parse("spectrum:item/ink_flask_base"));
		model413.texture("layer1", ResourceLocation.parse("spectrum:item/ink_flask_overlay_partial"));
		withExistingParent(SpectrumBlocks.INVISIBLE_WALL.getId().toString(), modLoc("block/ethereal_platform"));
		withExistingParent(SpectrumBlocks.ITEM_DETECTOR.getId().toString(), modLoc("block/item_detector"));
		withExistingParent(SpectrumBlocks.ITEM_ROUNDEL.getId().toString(), modLoc("block/item_roundel"));
		withExistingParent(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.getId().toString(), modLoc("block/jade_vine_petal_block"));
		withExistingParent(SpectrumBlocks.JADE_VINE_PETAL_CARPET.getId().toString(), modLoc("block/jade_vine_petal_carpet"));
		withExistingParent(SpectrumBlocks.JADEITE_LOTUS_FLOWER.getId().toString(), modLoc("block/jadeite_lotus_flower"));
		withExistingParent(SpectrumBlocks.JADEITE_LOTUS_STEM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/jadeite_lotus_stem_top");
		withExistingParent(SpectrumBlocks.JADEITE_PETAL_BLOCK.getId().toString(), modLoc("block/jadeite_petal_block"));
		withExistingParent(SpectrumBlocks.JADEITE_PETAL_CARPET.getId().toString(), modLoc("block/jadeite_petal_carpet"));
		withExistingParent("least_black_lotus", mcLoc("item/generated")).texture("layer0", "item/least_black_lotus");
		var model445 = withExistingParent("lesser_potion_pendant", ResourceLocation.parse("minecraft:item/generated"));
		model445.texture("layer0", ResourceLocation.parse("spectrum:item/lesser_potion_pendant_base"));
		model445.texture("layer1", ResourceLocation.parse("spectrum:item/lesser_potion_pendant_overlay"));
		var model537 = withExistingParent("malachite_glass_ampoule", ResourceLocation.parse("minecraft:item/generated"));
		model537.texture("layer0", ResourceLocation.parse("spectrum:item/malachite_glass_ampoule_base"));
		model537.texture("layer1", ResourceLocation.parse("spectrum:item/malachite_glass_ampoule_overlay"));
		var model539 = withExistingParent("memory", ResourceLocation.parse("minecraft:item/generated"));
		model539.texture("layer0", ResourceLocation.parse("spectrum:item/memory_base"));
		model539.texture("layer1", ResourceLocation.parse("spectrum:item/memory_overlay"));
		model539.texture("layer2", ResourceLocation.parse("spectrum:item/memory_brighten"));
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
		withExistingParent(SpectrumBlocks.NEOLITH_BLOCK.getId().toString(), modLoc("block/neolith_block"));
		withExistingParent(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.getId().toString(), modLoc("block/nephrite_blossom_leaves"));
		withExistingParent(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/nephrite_blossom_stem_bottom");
		withExistingParent(SpectrumBlocks.OCELOT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.OMINOUS_SAPLING.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/ominous_sapling");
		withExistingParent(SpectrumBlocks.ONYX_ENGRAVED_BASALT.getId().toString(), modLoc("block/onyx_engraved_basalt_1"));
		withExistingParent(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.getId().toString(), modLoc("block/onyx_engraved_calcite_1"));
		withExistingParent(SpectrumBlocks.OVERGROWN_BLACKSLAG.getId().toString(), modLoc("block/overgrown_blackslag"));
		withExistingParent(SpectrumBlocks.OVERGROWN_SLUSH.getId().toString(), modLoc("block/overgrown_slush"));
		withExistingParent(SpectrumBlocks.PALTAERIA_FLOATBLOCK.getId().toString(), modLoc("block/paltaeria_floatblock"));
		withExistingParent(SpectrumBlocks.PALTAERIA_ORE.getId().toString(), modLoc("block/paltaeria_ore"));
		withExistingParent(SpectrumBlocks.PARROT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.PARTICLE_SPAWNER.getId().toString(), modLoc("block/particle_spawner_off"));
		withExistingParent(SpectrumBlocks.PEDESTAL_ALL_BASIC.getId().toString(), modLoc("block/pedestal_all_basic"));
		withExistingParent(SpectrumBlocks.PEDESTAL_BASIC_AMETHYST.getId().toString(), modLoc("block/pedestal_basic_amethyst"));
		withExistingParent(SpectrumBlocks.PEDESTAL_BASIC_CITRINE.getId().toString(), modLoc("block/pedestal_basic_citrine"));
		withExistingParent(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.getId().toString(), modLoc("block/pedestal_basic_topaz"));
		withExistingParent(SpectrumBlocks.PEDESTAL_MOONSTONE.getId().toString(), modLoc("block/pedestal_moonstone"));
		withExistingParent(SpectrumBlocks.PEDESTAL_ONYX.getId().toString(), modLoc("block/pedestal_onyx"));
		withExistingParent(SpectrumBlocks.PHANTOM_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.PIG_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.PIGLIN_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.PLAYER_DETECTOR.getId().toString(), modLoc("block/player_detector"));
		withExistingParent(SpectrumBlocks.POLAR_BEAR_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent("polished_amethyst_block", modLoc("block/amethyst_pillar"));
		withExistingParent(SpectrumBlocks.PRESENT.getId().toString(), modLoc("block/present_red"));
		withExistingParent("preservation_sensor", modLoc("block/preservation_sensor"));
		withExistingParent(SpectrumBlocks.PUFFERFISH_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent("pure_certus_quartz", mcLoc("item/generated")).texture("layer0", "item/pure_certus_quartz");
		withExistingParent("pure_certus_quartz_block", modLoc("block/pure_certus_quartz_block"));
		withExistingParent("pure_fluix", mcLoc("item/generated")).texture("layer0", "item/pure_fluix");
		withExistingParent("pure_fluix_block", modLoc("block/pure_fluix_block"));
		withExistingParent("pure_globette", mcLoc("item/generated")).texture("layer0", "item/pure_globette");
		withExistingParent("pure_globette_block", modLoc("block/pure_globette_block"));
		withExistingParent("pure_globette_end", mcLoc("item/generated")).texture("layer0", "item/pure_globette_end");
		withExistingParent("pure_globette_end_block", modLoc("block/pure_globette_end_block"));
		withExistingParent("pure_globette_nether", mcLoc("item/generated")).texture("layer0", "item/pure_globette_nether");
		withExistingParent("pure_globette_nether_block", modLoc("block/pure_globette_nether_block"));
		withExistingParent("pure_zinc", mcLoc("item/generated")).texture("layer0", "item/pure_zinc");
		withExistingParent("pure_zinc_block", modLoc("block/pure_zinc_block"));
		withExistingParent(SpectrumBlocks.RABBIT_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.RADIANT_GLASS_PANE.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/radiant_glass");
		withExistingParent(SpectrumBlocks.RADIANT_SEMI_PERMEABLE_GLASS.getId().toString(), modLoc("block/radiant_glass"));
		withExistingParent(SpectrumBlocks.RESONANT_LILY.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/resonant_lily");
		withExistingParent("semi_permeable_glass", ResourceLocation.parse("minecraft:block/glass"));
		withExistingParent(SpectrumBlocks.SHEEP_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SHULKER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SILVERFISH_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SKELETON_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SLIME_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SMALL_BLACK_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_black_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_PINK_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_pink_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_PURPLE_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_purple_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_RED_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_red_dragonjag");
		withExistingParent(SpectrumBlocks.SMALL_YELLOW_DRAGONJAG.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/small_yellow_dragonjag");
		withExistingParent(SpectrumBlocks.SNOW_GOLEM_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SPIDER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.SPLINTERSPAWN_INFESTED_PYRITE.getId().toString(), modLoc("block/pyrite"));
		withExistingParent(SpectrumBlocks.SPLINTERSPAWN_INFESTED_SHALE_CLAY.getId().toString(), modLoc("block/shale_clay"));
		withExistingParent(SpectrumBlocks.SQUID_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.STRATINE_FLOATBLOCK.getId().toString(), modLoc("block/stratine_floatblock"));
		withExistingParent(SpectrumBlocks.STRATINE_ORE.getId().toString(), modLoc("block/stratine_ore"));
		withExistingParent(SpectrumBlocks.STRAY_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.STRIDER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.getId().toString(), modLoc("block/stripped_weeping_gala_log"));
		withExistingParent(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.getId().toString(), modLoc("block/stripped_weeping_gala_wood"));
		withExistingParent(SpectrumBlocks.SUSPICIOUS_ASH.getId().toString(), modLoc("block/suspicious_ash_0"));
		withExistingParent(SpectrumBlocks.SUSPICIOUS_BLACK_SLUDGE.getId().toString(), modLoc("block/suspicious_black_sludge_0"));
		withExistingParent(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.getId().toString(), modLoc("block/suspicious_rotten_ground_0"));
		withExistingParent(SpectrumBlocks.SUSPICIOUS_SLUSH.getId().toString(), modLoc("block/suspicious_slush_0"));
		withExistingParent(SpectrumBlocks.SWEET_PEA.getId().toString(), mcLoc("item/generated")).texture("layer0", "block/sweet_pea");
		withExistingParent(SpectrumBlocks.THREAT_CONFLUX.getId().toString(), modLoc("block/threat_conflux"));
		withExistingParent(SpectrumBlocks.TILLED_SHALE_CLAY.getId().toString(), modLoc("block/tilled_shale_clay"));
		withExistingParent(SpectrumBlocks.TILLED_SLUSH.getId().toString(), modLoc("block/tilled_slush"));
		withExistingParent(SpectrumBlocks.TINTED_PRESERVATION_GLASS.getId().toString(), modLoc("block/tinted_preservation_glass"));
		withExistingParent("tinted_semi_permeable_glass", ResourceLocation.parse("minecraft:block/tinted_glass"));
		withExistingParent(SpectrumBlocks.TINTING_STATION.getId().toString(), modLoc("block/tinting_station"));
		withExistingParent(SpectrumBlocks.TITRATION_BARREL.getId().toString(), modLoc("block/titration_barrel"));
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
		withExistingParent(SpectrumBlocks.VEGETAL_BLOCK.getId().toString(), modLoc("block/vegetal_block"));
		withExistingParent(SpectrumBlocks.VINTAGE_COLOR_PICKER.getId().toString(), modLoc("block/vintage_color_picker"));
		withExistingParent(SpectrumBlocks.WAXED_HUMMINGSTONE.getId().toString(), modLoc("block/hummingstone"));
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
		withExistingParent(SpectrumBlocks.WEEPING_GALA_AMPHORA.getId().toString(), modLoc("block/weeping_gala_amphora"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_BARREL.getId().toString(), modLoc("block/weeping_gala_barrel"));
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
		withExistingParent(SpectrumBlocks.WEEPING_GALA_STAIRS.getId().toString(), modLoc("block/weeping_gala_stairs"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_TRAPDOOR.getId().toString(), modLoc("block/weeping_gala_trapdoor_bottom"));
		withExistingParent(SpectrumBlocks.WEEPING_GALA_WOOD.getId().toString(), modLoc("block/weeping_gala_wood"));
		withExistingParent(SpectrumBlocks.WET_LAVA_SPONGE.getId().toString(), modLoc("block/wet_lava_sponge"));
		withExistingParent(SpectrumBlocks.WITCH_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.WITHER_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.WITHER_SKELETON_IDOL.getId().toString(), modLoc("block/mob_block"));
		withExistingParent(SpectrumBlocks.ZOMBIE_IDOL.getId().toString(), modLoc("block/mob_block"));
	}

	private void registerBuilderModels() {
		getBuilder("ashen_circlet").override()
			.predicate(ResourceLocation.parse("minecraft:cooldown"), 1.0F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/ashen_circlet_cooldown"))).end();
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
		getBuilder("enchantment_canvas").override()
			.predicate(ResourceLocation.parse("minecraft:bound"), 1.0F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/enchantment_canvas_bound"))).end();
		getBuilder("ink_flask").override()
			.predicate(ResourceLocation.parse("minecraft:fill_state"), 0.01F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/ink_flask_partial"))).end();
		getBuilder("ink_flask").override()
			.predicate(ResourceLocation.parse("minecraft:fill_state"), 1.0F)
			.model(getExistingFile(ResourceLocation.parse("spectrum:item/ink_flask_full"))).end();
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
	}

	private void registerWallInventoryModels() {
		wallInventory(SpectrumBlocks.BASAL_MARBLE_BRICK_WALL.getId().getPath(), modLoc("block/basal_marble_bricks"));
		wallInventory(SpectrumBlocks.BASAL_MARBLE_TILE_WALL.getId().getPath(), modLoc("block/basal_marble_tiles"));
		wallInventory(SpectrumBlocks.BASAL_MARBLE_WALL.getId().getPath(), modLoc("block/basal_marble"));
		wallInventory(SpectrumBlocks.BLACKSLAG_BRICK_WALL.getId().getPath(), modLoc("block/blackslag_bricks"));
		wallInventory(SpectrumBlocks.BLACKSLAG_TILE_WALL.getId().getPath(), modLoc("block/blackslag_tiles"));
		wallInventory(SpectrumBlocks.BLACKSLAG_WALL.getId().getPath(), modLoc("block/blackslag"));
		wallInventory(SpectrumBlocks.BONE_ASH_BRICK_WALL.getId().getPath(), modLoc("block/bone_ash_bricks"));
		wallInventory(SpectrumBlocks.BONE_ASH_TILE_WALL.getId().getPath(), modLoc("block/bone_ash_tiles"));
		wallInventory(SpectrumBlocks.COBBLED_BLACKSLAG_WALL.getId().getPath(), modLoc("block/cobbled_blackslag"));
		wallInventory(SpectrumBlocks.POLISHED_BASAL_MARBLE_WALL.getId().getPath(), modLoc("block/polished_basal_marble_side"));
		wallInventory(SpectrumBlocks.POLISHED_BLACKSLAG_WALL.getId().getPath(), modLoc("block/polished_blackslag"));
		wallInventory(SpectrumBlocks.POLISHED_BONE_ASH_WALL.getId().getPath(), modLoc("block/polished_bone_ash"));
		wallInventory(SpectrumBlocks.PRESERVATION_WALL.getId().getPath(), modLoc("block/preservation_stone"));
		wallInventory(SpectrumBlocks.PYRITE_TILE_WALL.getId().getPath(), modLoc("block/pyrite_plating"));
		wallInventory(SpectrumBlocks.PYRITE_WALL.getId().getPath(), modLoc("block/pyrite_side"));
	}

	private void registerButtonInventoryModels() {
		buttonInventory(SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.getId().getPath(), modLoc("block/polished_blackslag"));
		buttonInventory(SpectrumBlocks.WEEPING_GALA_BUTTON.getId().getPath(), modLoc("block/weeping_gala_planks"));
	}

	private void registerFenceInventoryModels() {
		fenceInventory(SpectrumBlocks.WEEPING_GALA_FENCE.getId().getPath(), modLoc("block/weeping_gala_planks"));
	}

}

