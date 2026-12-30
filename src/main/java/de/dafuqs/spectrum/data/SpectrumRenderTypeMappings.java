package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.api.ink.color.InkColor;
import de.dafuqs.spectrum.api.ink.color.InkColors;
import net.minecraft.resources.ResourceLocation;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SpectrumRenderTypeMappings {

	private static final String CUTOUT = "cutout";
	private static final String CUTOUT_MIPPED = "cutout_mipped";
	private static final String TRANSLUCENT = "translucent";

	public static Map<ResourceLocation, String> all() {
		Map<ResourceLocation, String> mappings = new LinkedHashMap<>();

		for (String gemstone : new String[]{"coal", "iron", "gold", "diamond", "emerald", "redstone", "lapis", "copper", "quartz", "netherite_scrap", "echo", "glowstone", "prismarine"}) {
			addBuds(mappings, gemstone, false);
		}
		for (String gemstone : new String[]{"bismuth", "azurite", "malachite", "bloodstone"}) {
			addBuds(mappings, gemstone, false);
		}
		for (String gemstone : new String[]{"topaz", "citrine", "onyx", "moonstone"}) {
			addBuds(mappings, gemstone, true);
		}

		for (InkColor color : orderedInkColors()) {
			String name = color.getID().getPath();
			add(mappings, CUTOUT,
				name + "_door", name + "_trapdoor", name + "_sapling", "potted_" + name + "_sapling",
				name + "_spore_blossom", name + "_short_grass", name + "_tall_grass");
			add(mappings, CUTOUT_MIPPED, name + "_grass_block");
			add(mappings, TRANSLUCENT, name + "_symbolic_basalt", name + "_symbolic_calcite", name + "_lamp_on");
		}

		for (String wood : new String[]{"chestnut", "slate", "ebony", "ivory"}) {
			String name = wood + "_noxwood";
			add(mappings, CUTOUT,
				wood + "_noxshroom", "potted_" + wood + "_noxshroom",
				name + "_lantern", name + "_door", name + "_trapdoor");
		}

		add(mappings, TRANSLUCENT,
			"topaz_glass_pane", "amethyst_glass_pane", "citrine_glass_pane", "onyx_glass_pane", "moonstone_glass_pane",
			"chiseled_topaz_glass_pane", "chiseled_amethyst_glass_pane", "chiseled_citrine_glass_pane", "chiseled_onyx_glass_pane", "chiseled_moonstone_glass_pane",
			"radiant_glass_pane", "hummingstone_glass_pane",
			"potion_workshop",
			"topaz_basalt_light", "amethyst_basalt_light", "citrine_basalt_light", "onyx_basalt_light", "moonstone_basalt_light",
			"topaz_calcite_light", "amethyst_calcite_light", "citrine_calcite_light", "onyx_calcite_light", "moonstone_calcite_light",
			"topaz_glass", "amethyst_glass", "citrine_glass", "onyx_glass", "moonstone_glass",
			"chiseled_topaz_glass", "chiseled_amethyst_glass", "chiseled_citrine_glass", "chiseled_onyx_glass", "chiseled_moonstone_glass",
			"radiant_glass", "ethereal_platform", "universe_spyhole",
			"topaz_chime", "amethyst_chime", "citrine_chime", "onyx_chime", "moonstone_chime",
			"semi_permeable_glass", "tinted_semi_permeable_glass", "radiant_semi_permeable_glass", "topaz_semi_permeable_glass",
			"amethyst_semi_permeable_glass", "citrine_semi_permeable_glass", "onyx_semi_permeable_glass", "moonstone_semi_permeable_glass",
			"weeping_gala_lantern", "weeping_gala_light", "hummingstone_glass", "hummingstone", "waxed_hummingstone",
			"black_hole_chest", "memory", "ender_glass", "dike_gate", "dream_gate", "invisible_wall",
			"preservation_glass", "tinted_preservation_glass", "liquid_crystal_cauldron");

		add(mappings, CUTOUT,
			"pedestal_basic_topaz", "pedestal_basic_amethyst", "pedestal_basic_citrine", "pedestal_all_basic", "pedestal_onyx", "pedestal_moonstone",
			"fusion_shrine_basalt", "fusion_shrine_calcite", "enchanter", "item_bowl_basalt", "item_bowl_calcite",
			"spirit_instiller", "crystallarieum", "color_picker", "vintage_color_picker",
			"sag_leaf", "sag_bubble", "small_sag_bubble", "primordial_fire", "primordial_wall_torch", "primordial_torch",
			"present", "bottomless_bundle", "connection_node", "provider_node", "storage_node", "sender_node", "gather_node",
			"varia_sprout", "weeping_gala_sprig", "potted_weeping_gala_sprig", "weeping_gala_fronds", "weeping_gala_fronds_plant",
			"longing_chimera", "small_red_dragonjag", "small_yellow_dragonjag", "small_pink_dragonjag", "small_purple_dragonjag", "small_black_dragonjag",
			"tall_yellow_dragonjag", "tall_red_dragonjag", "tall_pink_dragonjag", "tall_purple_dragonjag", "tall_black_dragonjag",
			"aloe", "sawblade_holly_bush", "bristle_sprouts", "doombloom", "snapping_ivy", "abyssal_vines", "nightdew",
			"sweet_pea", "apricotti", "humming_bell", "moss_ball", "resplendent_bed",
			"jade_vine_roots", "jade_vine_bulb", "jade_vines", "jade_vine_petal_block", "jade_vine_petal_carpet",
			"nephrite_blossom_stem", "nephrite_blossom_leaves", "nephrite_blossom_bulb",
			"jadeite_lotus_stem", "jadeite_lotus_flower", "jadeite_lotus_bulb", "jadeite_petal_block", "jadeite_petal_carpet",
			"fabrication_chest", "particle_spawner", "creative_particle_spawner", "quitoxic_reeds", "mermaids_brush", "amaranth",
			"redstone_timer", "redstone_calculator", "redstone_transceiver", "ominous_sapling",
			"cyan_spirit_sallow_vines_body", "magenta_spirit_sallow_vines_body", "yellow_spirit_sallow_vines_body", "black_spirit_sallow_vines_body", "white_spirit_sallow_vines_body",
			"cyan_spirit_sallow_vines_head", "magenta_spirit_sallow_vines_head", "yellow_spirit_sallow_vines_head", "black_spirit_sallow_vines_head", "white_spirit_sallow_vines_head",
			"stuck_storm_stone", "clover", "four_leaf_clover", "amaranth_bushel", "potted_amaranth_bushel",
			"resonant_lily", "potted_resonant_lily", "blood_orchid", "potted_blood_orchid", "potted_sweet_pea", "potted_apricotti",
			"potted_varia_sprout", "potted_humming_bell", "preservation_controller", "preservation_item_bowl",
			"glistering_shooting_star", "fiery_shooting_star", "colorful_shooting_star", "pristine_shooting_star", "gemstone_shooting_star",
			"incandescent_amalgam", "twill", "bright_twill", "jade_twill", "primordial_campfire", "primordial_brazier", "vantaclast", "glistering_melon_stem", "attached_glistering_melon_stem");

		add(mappings, CUTOUT_MIPPED,
			"chiseled_polished_calcite", "chiseled_polished_basalt", "ancient_chiseled_polished_blackslag",
			"onyx_engraved_basalt", "onyx_engraved_calcite", "moonstone_engraved_basalt", "moonstone_engraved_calcite", "pyrite_ripper");

		add(mappings, TRANSLUCENT,
			"axolotl_idol", "bat_idol", "bee_idol", "blaze_idol", "cat_idol", "chicken_idol", "cow_idol", "creeper_idol",
			"ender_dragon_idol", "enderman_idol", "endermite_idol", "evoker_idol", "fish_idol", "fox_idol", "ghast_idol", "glow_squid_idol",
			"goat_idol", "guardian_idol", "horse_idol", "illusioner_idol", "ocelot_idol", "parrot_idol", "phantom_idol", "pig_idol", "piglin_idol",
			"polar_bear_idol", "pufferfish_idol", "rabbit_idol", "sheep_idol", "shulker_idol", "silverfish_idol", "skeleton_idol", "slime_idol",
			"snow_golem_idol", "spider_idol", "squid_idol", "stray_idol", "strider_idol", "turtle_idol", "witch_idol", "wither_idol",
			"wither_skeleton_idol", "zombie_idol");

		return Map.copyOf(mappings);
	}

	private static Iterable<InkColor> orderedInkColors() {
		return List.of(
			InkColors.CYAN, InkColors.LIGHT_BLUE, InkColors.BLUE, InkColors.PURPLE, InkColors.MAGENTA, InkColors.PINK, InkColors.RED, InkColors.ORANGE,
			InkColors.YELLOW, InkColors.LIME, InkColors.GREEN, InkColors.BROWN, InkColors.BLACK, InkColors.GRAY, InkColors.LIGHT_GRAY, InkColors.WHITE
		);
	}

	private static void addBuds(Map<ResourceLocation, String> mappings, String gemstone, boolean hasMedium) {
		add(mappings, CUTOUT, "small_" + gemstone + "_bud", "large_" + gemstone + "_bud", gemstone + "_cluster");
		if (hasMedium) {
			add(mappings, CUTOUT, "medium_" + gemstone + "_bud");
		}
	}

	private static void add(Map<ResourceLocation, String> mappings, String renderType, String... blockNames) {
		for (String blockName : blockNames) {
			ResourceLocation blockId = ResourceLocation.fromNamespaceAndPath("spectrum", blockName);
			String previous = mappings.put(blockId, renderType);
			if (previous != null && !previous.equals(renderType)) {
				throw new IllegalStateException("Conflicting render type for " + blockId + ": " + previous + " and " + renderType);
			}
		}
	}

}