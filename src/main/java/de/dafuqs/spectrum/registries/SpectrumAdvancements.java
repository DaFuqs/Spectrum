package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import net.minecraft.resources.*;

import java.util.*;

@SuppressWarnings("unused")
public class SpectrumAdvancements {

	// Root advancements
	public static final ResourceLocation ASCEND_KINDLING = SpectrumCommon.locate("ascend_kindling");
	public static final ResourceLocation BREAK_CRACKED_DRAGONBONE = SpectrumCommon.locate("break_cracked_dragonbone");
	public static final ResourceLocation BUILD_BASIC_PEDESTAL_STRUCTURE = SpectrumCommon.locate("build_basic_pedestal_structure");
	public static final ResourceLocation COLLECT_ALL_BASIC_PIGMENTS_BESIDES_BROWN = SpectrumCommon.locate("collect_all_basic_pigments_besides_brown");
	public static final ResourceLocation COLLECT_SHIMMERSTONE = SpectrumCommon.locate("collect_shimmerstone");
	public static final ResourceLocation CRAFT_BOTTLE_OF_FADING = SpectrumCommon.locate("craft_bottle_of_fading");
	public static final ResourceLocation CREATE_ONYX = SpectrumCommon.locate("create_onyx_shard");
	public static final ResourceLocation PLACE_FORGOTTEN_MEMORY = SpectrumCommon.locate("place_forgotten_memory");
	public static final ResourceLocation PLACED_PEDESTAL = SpectrumCommon.locate("place_pedestal");
	public static final ResourceLocation PLUCK_RESPLENDENT_FEATHER = SpectrumCommon.locate("pluck_resplendent_feather");
	public static final ResourceLocation ROOT_BREAK_GEMSTONE_ORE = SpectrumCommon.locate("break_gemstone_ore");
	public static final ResourceLocation ROOT_BREW_POTION_IN_POTION_WORKSHOP = SpectrumCommon.locate("brew_potion_in_potion_workshop");
	public static final ResourceLocation ROOT_BUILD_FUSION_SHRINE = SpectrumCommon.locate("build_fusion_shrine");
	public static final ResourceLocation ROOT_CATCH_SHOOTING_STAR = SpectrumCommon.locate("catch_shooting_star");
	public static final ResourceLocation ROOT_COLLECT_ALL_BASIC_PIGMENTS = SpectrumCommon.locate("collect_all_basic_pigments");
	public static final ResourceLocation ROOT_COLLECT_ALL_BASIC_SHARDS = SpectrumCommon.locate("collect_all_basic_shards");
	public static final ResourceLocation ROOT_COLLECT_ALL_SHOOTING_STAR_VARIANTS = SpectrumCommon.locate("collect_all_shooting_star_variants");
	public static final ResourceLocation ROOT_COLLECT_AMARANTH = SpectrumCommon.locate("collect_amaranth");
	public static final ResourceLocation ROOT_COLLECT_AMARANTH_BUSHEL = SpectrumCommon.locate("collect_amaranth_bushel");
	public static final ResourceLocation ROOT_COLLECT_ANY_BASIC_SHARD = SpectrumCommon.locate("collect_any_basic_shard");
	public static final ResourceLocation ROOT_COLLECT_FOUR_LEAF_CLOVER = SpectrumCommon.locate("collect_four_leaf_clover");
	public static final ResourceLocation ROOT_COLLECT_GEMSTONE_POWDER = SpectrumCommon.locate("collect_gemstone_powder");
	public static final ResourceLocation ROOT_COLLECT_MERMAIDS_GEM = SpectrumCommon.locate("collect_mermaids_gem");
	public static final ResourceLocation ROOT_COLLECT_NIGHTDEW = SpectrumCommon.locate("collect_nightdew");
	public static final ResourceLocation ROOT_COLLECT_PIGMENT = SpectrumCommon.locate("collect_pigment");
	public static final ResourceLocation ROOT_COLLECT_QUITOXIC_REEDS = SpectrumCommon.locate("collect_quitoxic_reeds");
	public static final ResourceLocation ROOT_COLLECT_RADIATING_ENDER = SpectrumCommon.locate("collect_radiating_ender");
	public static final ResourceLocation ROOT_COLLECT_STAR_FRAGMENT = SpectrumCommon.locate("collect_star_fragment");
	public static final ResourceLocation ROOT_COLLECT_VEGETAL = SpectrumCommon.locate("collect_vegetal");
	public static final ResourceLocation ROOT_COLOR_GRASS = SpectrumCommon.locate("color_grass");
	public static final ResourceLocation ROOT_CONSUME_ALL_STAR_CANDY_VARIANTS = SpectrumCommon.locate("consume_all_star_candy_variants");
	public static final ResourceLocation ROOT_CRAFT_CMY_PEDESTAL = SpectrumCommon.locate("craft_cmy_pedestal");
	public static final ResourceLocation ROOT_CRAFT_COLORED_SAPLING = SpectrumCommon.locate("craft_colored_sapling");
	public static final ResourceLocation ROOT_CRAFT_MAGNIFICENT_STAR_CANDY = SpectrumCommon.locate("craft_magnificent_star_candy");
	public static final ResourceLocation ROOT_CRAFT_ONYX_PEDESTAL = SpectrumCommon.locate("craft_onyx_pedestal");
	public static final ResourceLocation ROOT_CRAFT_SALTED_JARAMEL_TRIFLE_OR_TART = SpectrumCommon.locate("craft_salted_jaramel_trifle_or_tart");
	public static final ResourceLocation ROOT_CRAFT_STAR_CANDY_VARIANT = SpectrumCommon.locate("craft_star_candy_variant");
	public static final ResourceLocation ROOT_CRAFT_SUGARY_STAR_CANDY = SpectrumCommon.locate("craft_sugary_star_candy");
	public static final ResourceLocation ROOT_CRAFT_USING_PEDESTAL = SpectrumCommon.locate("craft_using_pedestal");
	public static final ResourceLocation ROOT_DARK_RADIANCE_STAFF = SpectrumCommon.locate("dark_radiance_staff");
	public static final ResourceLocation ROOT_DRINK_TEA_WITH_SCONE = SpectrumCommon.locate("drink_tea_with_scone");
	public static final ResourceLocation ROOT_EAT_EACH_PASTRY = SpectrumCommon.locate("eat_each_pastry");
	public static final ResourceLocation ROOT_ENTER_COLOR_MIXING_CONSERVATORY_REMNANT = SpectrumCommon.locate("enter_color_mixing_conservatory_remnant");
	public static final ResourceLocation ROOT_ENTER_CONSERVATORY_REMNANT = SpectrumCommon.locate("enter_conservatory_remnant");
	public static final ResourceLocation ROOT_ENTER_DIKE_GATE_CONSERVATORY_REMNANT = SpectrumCommon.locate("enter_dike_gate_conservatory_remnant");
	public static final ResourceLocation ROOT_ENTER_ENDER_GLASS = SpectrumCommon.locate("enter_ender_glass");
	public static final ResourceLocation ROOT_ENTER_WIRELESS_REDSTONE_CONSERVATORY_REMNANT = SpectrumCommon.locate("enter_wireless_redstone_conservatory_remnant");
	public static final ResourceLocation ROOT_FAIL_TO_GLITCH_INTO_CONSERVATORY_REMNANT = SpectrumCommon.locate("fail_to_glitch_into_conservatory_remnant");
	public static final ResourceLocation ROOT_FAIL_TO_TAKE_ITEM_OUT_OF_PEDESTAL = SpectrumCommon.locate("fail_to_take_item_out_of_pedestal");
	public static final ResourceLocation ROOT_FILL_BOTTOMLESS_BUNDLE = SpectrumCommon.locate("fill_bottomless_bundle");
	public static final ResourceLocation ROOT_FILL_BOTTOMLESS_BUNDLE_FOR_REAL_THIS_TIME = SpectrumCommon.locate("fill_bottomless_bundle_for_real_this_time");
	public static final ResourceLocation ROOT_FISH_AN_ENTITY = SpectrumCommon.locate("fish_an_entity");
	public static final ResourceLocation ROOT_FISH_IN_LAVA = SpectrumCommon.locate("fish_in_lava");
	public static final ResourceLocation ROOT_GET_HIT_WHILE_WEARING_FULL_SUIT_OF_GEMSTONE_ARMOR = SpectrumCommon.locate("get_hit_while_wearing_full_suit_of_gemstone_armor");
	public static final ResourceLocation ROOT_GET_KILLED_WHILE_OUT_OF_CONSERVATORY_BOUNDS = SpectrumCommon.locate("get_killed_while_out_of_conservatory_bounds");
	public static final ResourceLocation ROOT_GIFT_OR_OPEN_PRESENT = SpectrumCommon.locate("gift_or_open_present");
	public static final ResourceLocation ROOT_GROW_BLOODSTONE_IN_CRYSTALLARIEUM = SpectrumCommon.locate("grow_bloodstone_in_crystallarieum");
	public static final ResourceLocation ROOT_HOOK_ENTITY_WITH_MOLTEN_ROD = SpectrumCommon.locate("hook_entity_with_molten_rod");
	public static final ResourceLocation ROOT_PLACE_INCANDESCENT_AMALGAM = SpectrumCommon.locate("place_incandescent_amalgam");
	public static final ResourceLocation ROOT_PLACE_MOONSTONE_IN_CONSERVATORY_REMNANT = SpectrumCommon.locate("place_moonstone_in_conservatory_remnant");
	public static final ResourceLocation ROOT_REMEMBER_KINDLING = SpectrumCommon.locate("remember_kindling");
	public static final ResourceLocation ROOT_REVIVE_DEAD_BUSH = SpectrumCommon.locate("revive_dead_bush");
	public static final ResourceLocation ROOT_SOLVE_COLOR_MIXING_CONSERVATORY_REMNANT = SpectrumCommon.locate("solve_color_mixing_conservatory_remnant");
	public static final ResourceLocation ROOT_SOLVE_DIKE_GATE_CONSERVATORY_REMNANT = SpectrumCommon.locate("solve_dike_gate_conservatory_remnant");
	public static final ResourceLocation ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT = SpectrumCommon.locate("solve_wireless_redstone_conservatory_remnant");
	public static final ResourceLocation ROOT_SPECTRUM = SpectrumCommon.locate("spectrum");
	public static final ResourceLocation ROOT_START_CRAFTING_TIME_CONSUMING_PEDESTAL_RECIPE = SpectrumCommon.locate("start_crafting_time_consuming_pedestal_recipe");
	public static final ResourceLocation ROOT_SURVIVE_DRINKING_INCANDESCENT_AMALGAM = SpectrumCommon.locate("survive_drinking_incandescent_amalgam");
	public static final ResourceLocation ROOT_TAP_AGED_AIR = SpectrumCommon.locate("tap_aged_air");
	public static final ResourceLocation ROOT_TAP_MERMAIDS_JAM = SpectrumCommon.locate("tap_mermaids_jam");
	public static final ResourceLocation ROOT_TAP_POISONOUS_VODKA = SpectrumCommon.locate("tap_poisonous_vodka");
	public static final ResourceLocation ROOT_TAP_PURE_ALCOHOL = SpectrumCommon.locate("tap_pure_alcohol");
	public static final ResourceLocation ROOT_TAP_SUSPICIOUS_BREW = SpectrumCommon.locate("tap_suspicious_brew");
	public static final ResourceLocation ROOT_TAP_TITRATION_BARREL = SpectrumCommon.locate("tap_titration_barrel");
	public static final ResourceLocation ROOT_USE_GLISTERING_MELON_SEEDS = SpectrumCommon.locate("use_glistering_melon_seeds");
	public static final ResourceLocation ROOT_USE_OBLIVION_PICKAXE_WITH_EFFICIENCY = SpectrumCommon.locate("use_oblivion_pickaxe_with_efficiency");

	// Endgame advancements
	public static final ResourceLocation ENDGAME = SpectrumCommon.locate("endgame/spectrum_endgame");
	public static final ResourceLocation ENDGAME_FIND_FORSAKEN_CATHEDRAL = SpectrumCommon.locate("endgame/find_forsaken_cathedral");
	public static final ResourceLocation ENDGAME_FINISH_PROGRESSION = SpectrumCommon.locate("endgame/finish_progression");
	public static final ResourceLocation ENDGAME_OPEN_MYSTERIOUS_COMPASS = SpectrumCommon.locate("endgame/open_mysterious_compass");

	// Hidden advancements
	public static final ResourceLocation COLLECT_AMETHYST = SpectrumCommon.locate("hidden/collect_shards/amethyst");
	public static final ResourceLocation COLLECT_CITRINE = SpectrumCommon.locate("hidden/collect_shards/citrine");
	public static final ResourceLocation COLLECT_HIBERNATING_JADE_VINE_BULB = SpectrumCommon.locate("hidden/collect_hibernating_jade_vine_bulb");
	public static final ResourceLocation COLLECT_NECTARDEW = SpectrumCommon.locate("hidden/collect_nectardew_burgeon");
	public static final ResourceLocation COLLECT_TOPAZ = SpectrumCommon.locate("hidden/collect_shards/topaz");
	public static final ResourceLocation COLLECT_VANILLA_ECHO_SHARD = SpectrumCommon.locate("hidden/collect_vanilla/echo_shard");
	public static final ResourceLocation COLLECT_VANILLA_NAUTILUS_SHELL = SpectrumCommon.locate("hidden/collect_vanilla/nautilus_shell");
	public static final ResourceLocation HIDDEN_BREAK_BLACK_MATERIA = SpectrumCommon.locate("hidden/break_black_materia");
	public static final ResourceLocation HIDDEN_BREAK_NIGHTDEW_VINE = SpectrumCommon.locate("hidden/break_nightdew_vine");
	public static final ResourceLocation HIDDEN_BUILD_ANY_COMPLEX_STRUCTURE = SpectrumCommon.locate("hidden/build_any_complex_structure");
	public static final ResourceLocation HIDDEN_COLLECT_ALL_CRYSTAL_FLOWERS = SpectrumCommon.locate("hidden/collect_all_crystal_flowers");
	public static final ResourceLocation HIDDEN_COLLECT_ALL_JADE_VINE_PRODUCTS = SpectrumCommon.locate("hidden/collect_all_jade_vine_products");
	public static final ResourceLocation HIDDEN_COLLECT_ALL_REFINED_RGB_RESOURCES = SpectrumCommon.locate("hidden/collect_all_refined_rgb_resources");
	public static final ResourceLocation HIDDEN_COLLECT_ALOE = SpectrumCommon.locate("hidden/collect_aloe");
	public static final ResourceLocation HIDDEN_COLLECT_ANY_CRYSTALLIZED_BLOCK = SpectrumCommon.locate("hidden/collect_any_crystallized_block");
	public static final ResourceLocation HIDDEN_COLLECT_ASH = SpectrumCommon.locate("hidden/collect_ash");
	public static final ResourceLocation HIDDEN_COLLECT_BASAL_MARBLE = SpectrumCommon.locate("hidden/collect_basal_marble");
	public static final ResourceLocation HIDDEN_COLLECT_BLACKSLAG = SpectrumCommon.locate("hidden/collect_blackslag");
	public static final ResourceLocation HIDDEN_COLLECT_BLAZING_CRYSTAL = SpectrumCommon.locate("hidden/collect_blazing_crystal");
	public static final ResourceLocation HIDDEN_COLLECT_CLOVER = SpectrumCommon.locate("hidden/collect_clover");
	public static final ResourceLocation HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK = SpectrumCommon.locate("hidden/collect_cookbooks/brewers_handbook");
	public static final ResourceLocation HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK = SpectrumCommon.locate("hidden/collect_cookbooks/imbrifer_cookbook");
	public static final ResourceLocation HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK = SpectrumCommon.locate("hidden/collect_cookbooks/imperial_cookbook");
	public static final ResourceLocation HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1 = SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_1");
	public static final ResourceLocation HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2 = SpectrumCommon.locate("hidden/collect_cookbooks/melochites_cookbook_vol_2");
	public static final ResourceLocation HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK = SpectrumCommon.locate("hidden/collect_cookbooks/poisoners_handbook");
	public static final ResourceLocation HIDDEN_COLLECT_CRAWFISH = SpectrumCommon.locate("hidden/collect_crawfish");
	public static final ResourceLocation HIDDEN_COLLECT_DRAGONBONE_CHUNK = SpectrumCommon.locate("hidden/collect_dragonbone_chunk");
	public static final ResourceLocation HIDDEN_COLLECT_DRAGONJAG = SpectrumCommon.locate("hidden/collect_dragonjag");
	public static final ResourceLocation HIDDEN_COLLECT_ENCHANTED_STAR_CANDY = SpectrumCommon.locate("hidden/collect_enchanted_star_candy");
	public static final ResourceLocation HIDDEN_COLLECT_EVERY_PURE_CMY_RESOURCE = SpectrumCommon.locate("hidden/collect_every_pure_cmy_resource");
	public static final ResourceLocation HIDDEN_COLLECT_FISSURE_PLUM = SpectrumCommon.locate("hidden/collect_fissure_plum");
	public static final ResourceLocation HIDDEN_COLLECT_FROSTBITE_CRYSTAL = SpectrumCommon.locate("hidden/collect_frostbite_crystal");
	public static final ResourceLocation HIDDEN_COLLECT_FROSTBITE_RESOURCE = SpectrumCommon.locate("hidden/collect_frostbite_resource");
	public static final ResourceLocation HIDDEN_COLLECT_GILDED_BOOK = SpectrumCommon.locate("hidden/collect_gilded_book");
	public static final ResourceLocation HIDDEN_COLLECT_GLASS_PEACH = SpectrumCommon.locate("hidden/collect_glass_peach");
	public static final ResourceLocation HIDDEN_COLLECT_INCANDESCENT_RESOURCE = SpectrumCommon.locate("hidden/collect_incandescent_resource");
	public static final ResourceLocation HIDDEN_COLLECT_JADEITE = SpectrumCommon.locate("hidden/collect_jadeite");
	public static final ResourceLocation HIDDEN_COLLECT_KOI = SpectrumCommon.locate("hidden/collect_koi");
	public static final ResourceLocation HIDDEN_COLLECT_MILKY_RESIN = SpectrumCommon.locate("hidden/collect_milky_resin");
	public static final ResourceLocation HIDDEN_COLLECT_PALTAERIA_GEM = SpectrumCommon.locate("hidden/collect_paltaeria_gem");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_BLACK = SpectrumCommon.locate("hidden/collect_pigment/black");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_BLUE = SpectrumCommon.locate("hidden/collect_pigment/blue");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_BROWN = SpectrumCommon.locate("hidden/collect_pigment/brown");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_CYAN = SpectrumCommon.locate("hidden/collect_pigment/cyan");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_GRAY = SpectrumCommon.locate("hidden/collect_pigment/gray");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_GREEN = SpectrumCommon.locate("hidden/collect_pigment/green");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE = SpectrumCommon.locate("hidden/collect_pigment/light_blue");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY = SpectrumCommon.locate("hidden/collect_pigment/light_gray");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_LIME = SpectrumCommon.locate("hidden/collect_pigment/lime");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_MAGENTA = SpectrumCommon.locate("hidden/collect_pigment/magenta");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_ORANGE = SpectrumCommon.locate("hidden/collect_pigment/orange");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_PINK = SpectrumCommon.locate("hidden/collect_pigment/pink");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_PURPLE = SpectrumCommon.locate("hidden/collect_pigment/purple");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_RED = SpectrumCommon.locate("hidden/collect_pigment/red");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_WHITE = SpectrumCommon.locate("hidden/collect_pigment/white");
	public static final ResourceLocation HIDDEN_COLLECT_PIGMENT_YELLOW = SpectrumCommon.locate("hidden/collect_pigment/yellow");
	public static final ResourceLocation HIDDEN_COLLECT_PRIMORDIAL_TORCH = SpectrumCommon.locate("hidden/collect_primordial_torch");
	public static final ResourceLocation HIDDEN_COLLECT_PRISM_SCALE = SpectrumCommon.locate("hidden/collect_prism_scale");
	public static final ResourceLocation HIDDEN_COLLECT_PYRITE = SpectrumCommon.locate("hidden/collect_pyrite");
	public static final ResourceLocation HIDDEN_COLLECT_RAW_BLOODSTONE = SpectrumCommon.locate("hidden/collect_raw_bloodstone");
	public static final ResourceLocation HIDDEN_COLLECT_ROCK_CANDY = SpectrumCommon.locate("hidden/collect_rock_candy");
	public static final ResourceLocation HIDDEN_COLLECT_ROCK_CRYSTAL = SpectrumCommon.locate("hidden/collect_rock_crystal");
	public static final ResourceLocation HIDDEN_COLLECT_SAWBLADE_HOLLY_BERRY = SpectrumCommon.locate("hidden/collect_sawblade_holly_berry");
	public static final ResourceLocation HIDDEN_COLLECT_SHALE_CLAY = SpectrumCommon.locate("hidden/collect_shale_clay");
	public static final ResourceLocation HIDDEN_COLLECT_SLUSH = SpectrumCommon.locate("hidden/collect_slush");
	public static final ResourceLocation HIDDEN_COLLECT_STARDUST = SpectrumCommon.locate("hidden/collect_stardust");
	public static final ResourceLocation HIDDEN_COLLECT_STRATINE_GEM = SpectrumCommon.locate("hidden/collect_stratine_gem");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_DRAGON_BREATH = SpectrumCommon.locate("hidden/collect_vanilla/dragon_breath");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_ENDER_EYE = SpectrumCommon.locate("hidden/collect_vanilla/ender_eye");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_GHAST_TEAR = SpectrumCommon.locate("hidden/collect_vanilla/ghast_tear");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_GLOW_LICHEN = SpectrumCommon.locate("hidden/collect_vanilla/glow_lichen");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_GLOWSTONE_DUST = SpectrumCommon.locate("hidden/collect_vanilla/glowstone_dust");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_NETHER_STAR = SpectrumCommon.locate("hidden/collect_vanilla/nether_star");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_NETHERITE_SCRAP = SpectrumCommon.locate("hidden/collect_vanilla/netherite_scrap");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE = SpectrumCommon.locate("hidden/collect_vanilla/phantom_membrane");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_QUARTZ = SpectrumCommon.locate("hidden/collect_vanilla/quartz");
	public static final ResourceLocation HIDDEN_COLLECT_VANILLA_WITHER_SKELETON_SKULL = SpectrumCommon.locate("hidden/collect_vanilla/wither_skeleton_skull");
	public static final ResourceLocation HIDDEN_COLLECT_WEEPING_GALA = SpectrumCommon.locate("hidden/collect_weeping_gala");
	public static final ResourceLocation HIDDEN_DISCOVER_ROCK_CRYSTAL = SpectrumCommon.locate("hidden/discover_rock_crystal");
	public static final ResourceLocation HIDDEN_DISCOVER_WEEPING_GALA = SpectrumCommon.locate("hidden/discover_weeping_gala");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_CRAWFISH = SpectrumCommon.locate("hidden/entity_interact/crawfish");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_ERASER = SpectrumCommon.locate("hidden/entity_interact/eraser");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_KILLED_BY_MONSTROSITY = SpectrumCommon.locate("hidden/entity_interact/killed_by_monstrosity");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_KINDLING = SpectrumCommon.locate("hidden/entity_interact/kindling");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_KOI = SpectrumCommon.locate("hidden/entity_interact/koi");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_LIZARD = SpectrumCommon.locate("hidden/entity_interact/lizard");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_MARROW = SpectrumCommon.locate("hidden/entity_interact/marrow");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_PRESERVATION_TURRET = SpectrumCommon.locate("hidden/entity_interact/preservation_turret");
	public static final ResourceLocation HIDDEN_ENTITY_INTERACT_SPLINTERSPAWN = SpectrumCommon.locate("hidden/entity_interact/splinterspawn");
	public static final ResourceLocation HIDDEN_GET_SUBSTANTIAL_AZURE_DIKE_CHARGE = SpectrumCommon.locate("hidden/get_substantial_azure_dike_charge");
	public static final ResourceLocation HIDDEN_INSTILLED_GERMINATED_JADE_VINE_BULB = SpectrumCommon.locate("hidden/instilled_germinated_jade_vine_bulb");
	public static final ResourceLocation HIDDEN_INTERACT_WITH_DRAGONROT = SpectrumCommon.locate("hidden/interact_with_dragonrot");
	public static final ResourceLocation HIDDEN_SOLVE_ANY_CONSERVATORY_REMNANT = SpectrumCommon.locate("hidden/solve_any_conservatory_remnant");
	public static final ResourceLocation HIDDEN_SOLVE_EVERY_CONSERVATORY_REMNANT = SpectrumCommon.locate("hidden/solve_every_conservatory_remnant");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_ADVANCED_SLEEP = SpectrumCommon.locate("hidden/status_effects/advanced_sleep");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_ANOTHER_ROLL = SpectrumCommon.locate("hidden/status_effects/another_roll");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_ANY_SLEEP = SpectrumCommon.locate("hidden/status_effects/any_sleep");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_ASCENSION = SpectrumCommon.locate("hidden/status_effects/ascension");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_CALMING = SpectrumCommon.locate("hidden/status_effects/calming");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_DEADLY_POISON = SpectrumCommon.locate("hidden/status_effects/deadly_poison");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_DENSITY = SpectrumCommon.locate("hidden/status_effects/density");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_DIVINITY = SpectrumCommon.locate("hidden/status_effects/divinity");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_EFFECT_PROLONGING = SpectrumCommon.locate("hidden/status_effects/effect_prolonging");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_ETERNAL_SLUMBER = SpectrumCommon.locate("hidden/status_effects/eternal_slumber");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_FATAL_SLUMBER = SpectrumCommon.locate("hidden/status_effects/fatal_slumber");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_FRENZY = SpectrumCommon.locate("hidden/status_effects/frenzy");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_IMMUNITY = SpectrumCommon.locate("hidden/status_effects/immunity");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_LAVA_GLIDING = SpectrumCommon.locate("hidden/status_effects/lava_gliding");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_LIFE_DRAIN = SpectrumCommon.locate("hidden/status_effects/life_drain");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_LIGHTWEIGHT = SpectrumCommon.locate("hidden/status_effects/lightweight");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_MAGIC_ANNULATION = SpectrumCommon.locate("hidden/status_effects/magic_annulation");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_PROJECTILE_REBOUND = SpectrumCommon.locate("hidden/status_effects/projectile_rebound");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_SCARRED = SpectrumCommon.locate("hidden/status_effects/scarred");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_SOMNOLENCE = SpectrumCommon.locate("hidden/status_effects/somnolence");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_STIFFNESS = SpectrumCommon.locate("hidden/status_effects/stiffness");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_SWIFTNESS = SpectrumCommon.locate("hidden/status_effects/swiftness");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_TOUGHNESS = SpectrumCommon.locate("hidden/status_effects/toughness");
	public static final ResourceLocation HIDDEN_STATUS_EFFECTS_VULNERABILITY = SpectrumCommon.locate("hidden/status_effects/vulnerability");
	public static final ResourceLocation HIDDEN_UNLOCK_EXPLARD_HINT = SpectrumCommon.locate("hidden/unlock_explard_hint");
	public static final ResourceLocation HIDDEN_USED_TIP = SpectrumCommon.locate("hidden/used_tip");
	public static final ResourceLocation HIDDEN_VERSION_UPGRADE_TO_1_13_0 = SpectrumCommon.locate("hidden/version_upgrade/to_1_13_0");
	public static final ResourceLocation HIDDEN_VISIT_DD_BIOMES_BLACK_LANGAST = SpectrumCommon.locate("hidden/visit_dd_biomes/black_langast");
	public static final ResourceLocation HIDDEN_VISIT_DD_BIOMES_CRYSTAL_GARDENS = SpectrumCommon.locate("hidden/visit_dd_biomes/crystal_gardens");
	public static final ResourceLocation HIDDEN_VISIT_DD_BIOMES_DEEP_BARRENS = SpectrumCommon.locate("hidden/visit_dd_biomes/deep_barrens");
	public static final ResourceLocation HIDDEN_VISIT_DD_BIOMES_DEEP_DRIPSTONE_CAVES = SpectrumCommon.locate("hidden/visit_dd_biomes/deep_dripstone_caves");
	public static final ResourceLocation HIDDEN_VISIT_DD_BIOMES_DRAGONROT_SWAMP = SpectrumCommon.locate("hidden/visit_dd_biomes/dragonrot_swamp");
	public static final ResourceLocation HIDDEN_VISIT_DD_BIOMES_NOXSHROOM_FOREST = SpectrumCommon.locate("hidden/visit_dd_biomes/noxshroom_forest");
	public static final ResourceLocation HIDDEN_VISIT_DD_BIOMES_RAZOR_EDGE = SpectrumCommon.locate("hidden/visit_dd_biomes/razor_edge");
	public static final ResourceLocation INTERACT_WITH_DOOMBLOOM = SpectrumCommon.locate("hidden/interact_with_doombloom");
	public static final ResourceLocation VISIT_HOWLING_SPIRES = SpectrumCommon.locate("hidden/visit_dd_biomes/howling_spires");

	// Lategame advancements
	public static final ResourceLocation BUILD_COMPLEX_PEDESTAL_STRUCTURE = SpectrumCommon.locate("lategame/build_complex_pedestal_structure");
	public static final ResourceLocation BUILD_COMPLEX_PEDESTAL_STRUCTURE_WITHOUT_MOONSTONE = SpectrumCommon.locate("lategame/build_complex_pedestal_structure_without_moonstone");
	public static final ResourceLocation COLLECT_MALACHITE = SpectrumCommon.locate("lategame/collect_malachite");
	public static final ResourceLocation COLLECT_MOONSTONE = SpectrumCommon.locate("lategame/collect_moonstone");
	public static final ResourceLocation COLLECT_MYCEYLON = SpectrumCommon.locate("lategame/collect_myceylon");
	public static final ResourceLocation FIND_EXCAVATION_SITE = SpectrumCommon.locate("lategame/find_excavation_site");
	public static final ResourceLocation FIND_FORGOTTEN_CITY = SpectrumCommon.locate("lategame/find_forgotten_city");
	public static final ResourceLocation KILLED_MONSTROSITY = SpectrumCommon.locate("lategame/killed_monstrosity");
	public static final ResourceLocation LATEGAME = SpectrumCommon.locate("lategame/spectrum_lategame");
	public static final ResourceLocation LATEGAME_BREAK_BUDDING_BLOCK_WITH_RESONANCE_TOOL = SpectrumCommon.locate("lategame/break_budding_block_with_resonance_tool");
	public static final ResourceLocation LATEGAME_BREAK_INFESTED_BLOCK_WITH_RESONANCE_TOOL = SpectrumCommon.locate("lategame/break_infested_block_with_resonance_tool");
	public static final ResourceLocation LATEGAME_BREAK_SPAWNER_WITH_RESONANCE_TOOL = SpectrumCommon.locate("lategame/break_spawner_with_resonance_tool");
	public static final ResourceLocation LATEGAME_CARRY_TOO_MANY_LOW_GRAVITY_BLOCKS = SpectrumCommon.locate("lategame/carry_too_many_low_gravity_blocks");
	public static final ResourceLocation LATEGAME_COLLECT_AETHER_VESTIGES = SpectrumCommon.locate("lategame/collect_aether_vestiges");
	public static final ResourceLocation LATEGAME_COLLECT_ALL_COOKBOOKS = SpectrumCommon.locate("lategame/collect_all_cookbooks");
	public static final ResourceLocation LATEGAME_COLLECT_ALL_LEGENDARY_WEAPONS = SpectrumCommon.locate("lategame/collect_all_legendary_weapons");
	public static final ResourceLocation LATEGAME_COLLECT_BISMUTH = SpectrumCommon.locate("lategame/collect_bismuth");
	public static final ResourceLocation LATEGAME_COLLECT_BISMUTH_CRYSTAL = SpectrumCommon.locate("lategame/collect_bismuth_crystal");
	public static final ResourceLocation LATEGAME_COLLECT_DD_RESOURCES = SpectrumCommon.locate("lategame/collect_dd_resources");
	public static final ResourceLocation LATEGAME_COLLECT_DOOMBLOOM_SEED = SpectrumCommon.locate("lategame/collect_doombloom_seed");
	public static final ResourceLocation LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS = SpectrumCommon.locate("lategame/collect_downstone_fragments");
	public static final ResourceLocation LATEGAME_COLLECT_ENOUGH_HINTS = SpectrumCommon.locate("lategame/collect_enough_hints");
	public static final ResourceLocation LATEGAME_COLLECT_GRAYSCALE_PIGMENTS = SpectrumCommon.locate("lategame/collect_grayscale_pigments");
	public static final ResourceLocation LATEGAME_COLLECT_HOVER_BLOCK = SpectrumCommon.locate("lategame/collect_hover_block");
	public static final ResourceLocation LATEGAME_COLLECT_HUMMINGSTONE = SpectrumCommon.locate("lategame/collect_hummingstone");
	public static final ResourceLocation LATEGAME_COLLECT_MOONSTONE_CORE = SpectrumCommon.locate("lategame/collect_moonstone_core");
	public static final ResourceLocation LATEGAME_COLLECT_MYSTERIOUS_LOCKET = SpectrumCommon.locate("lategame/collect_mysterious_locket");
	public static final ResourceLocation LATEGAME_COLLECT_NECTARDEW = SpectrumCommon.locate("lategame/collect_nectardew");
	public static final ResourceLocation LATEGAME_COLLECT_NOXWOOD = SpectrumCommon.locate("lategame/collect_noxwood");
	public static final ResourceLocation LATEGAME_COLLECT_ONE_COOKBOOK = SpectrumCommon.locate("lategame/collect_one_cookbook");
	public static final ResourceLocation LATEGAME_COLLECT_PALTAERIA = SpectrumCommon.locate("lategame/collect_paltaeria");
	public static final ResourceLocation LATEGAME_COLLECT_POISONERS_HANDBOOK = SpectrumCommon.locate("lategame/collect_poisoners_handbook");
	public static final ResourceLocation LATEGAME_COLLECT_PRICKLY_BAYLEAF = SpectrumCommon.locate("lategame/collect_prickly_bayleaf");
	public static final ResourceLocation LATEGAME_COLLECT_PURE_RESOURCE = SpectrumCommon.locate("lategame/collect_pure_resource");
	public static final ResourceLocation LATEGAME_CRAFT_MOONSTONE_PEDESTAL = SpectrumCommon.locate("lategame/craft_moonstone_pedestal");
	public static final ResourceLocation LATEGAME_CRAFT_RESONANT_PICKAXE = SpectrumCommon.locate("lategame/craft_resonant_pickaxe");
	public static final ResourceLocation LATEGAME_CREATE_EVERNECTAR = SpectrumCommon.locate("lategame/create_evernectar");
	public static final ResourceLocation LATEGAME_CREATE_GLASS_CREST_TOOL = SpectrumCommon.locate("lategame/create_glass_crest_tool");
	public static final ResourceLocation LATEGAME_CREATE_JADE_VINE = SpectrumCommon.locate("lategame/create_jade_vine");
	public static final ResourceLocation LATEGAME_CREATE_MALACHITE_TOOL = SpectrumCommon.locate("lategame/create_malachite_tool");
	public static final ResourceLocation LATEGAME_CREATE_RESONANCE_ENCHANTED_BOOK = SpectrumCommon.locate("lategame/create_resonance_enchanted_book");
	public static final ResourceLocation LATEGAME_EAT_EACH_COOKBOOK_HEAVY_MEAL = SpectrumCommon.locate("lategame/eat_each_cookbook_heavy_meal");
	public static final ResourceLocation LATEGAME_ENCHANT_ARCHITECTS_STAFF = SpectrumCommon.locate("lategame/enchant_architects_staff");
	public static final ResourceLocation LATEGAME_ENTER_DREAM_GATE = SpectrumCommon.locate("lategame/enter_dream_gate");
	public static final ResourceLocation LATEGAME_EQUIP_NEAT_RING = SpectrumCommon.locate("lategame/equip_neat_ring");
	public static final ResourceLocation LATEGAME_FIND_UNDERGROWTH_MANOR = SpectrumCommon.locate("lategame/find_undergrowth_manor");
	public static final ResourceLocation LATEGAME_GET_KILLED_WHILE_OUT_OF_DEEPER_DOWN_BOUNDS = SpectrumCommon.locate("lategame/get_killed_while_out_of_deeper_down_bounds");
	public static final ResourceLocation LATEGAME_GROW_BISMUTH_IN_CRYSTALLARIEUM = SpectrumCommon.locate("lategame/grow_bismuth_in_crystallarieum");
	public static final ResourceLocation LATEGAME_GROW_MALACHITE_IN_CRYSTALLARIEUM = SpectrumCommon.locate("lategame/grow_malachite_in_crystallarieum");
	public static final ResourceLocation LATEGAME_NO_RGB = SpectrumCommon.locate("lategame/no_rgb");
	public static final ResourceLocation LATEGAME_PUT_TOO_MANY_LOW_GRAVITY_BLOCKS_INTO_ANIMAL = SpectrumCommon.locate("lategame/put_too_many_low_gravity_blocks_into_animal");
	public static final ResourceLocation LATEGAME_REACHED_DD_FLOOR = SpectrumCommon.locate("lategame/reached_dd_floor");
	public static final ResourceLocation LATEGAME_REVIVE_BLACK_SLUDGE_PLANT = SpectrumCommon.locate("lategame/revive_black_sludge_plant");
	public static final ResourceLocation LATEGAME_SHOOT_FULLY_OVERCHARGED_CROSSBOW = SpectrumCommon.locate("lategame/shoot_fully_overcharged_crossbow");
	public static final ResourceLocation LATEGAME_SURVIVE_FATAL_SLUMBER = SpectrumCommon.locate("lategame/survive_fatal_slumber");
	public static final ResourceLocation LATEGAME_TAME_LIZARD = SpectrumCommon.locate("lategame/tame_lizard");
	public static final ResourceLocation LATEGAME_TRIGGER_UNENCHANTED_WORKSTAFF = SpectrumCommon.locate("lategame/trigger_unenchanted_workstaff");
	public static final ResourceLocation LATEGAME_USE_PERTURBED_EYE = SpectrumCommon.locate("lategame/use_perturbed_eye");
	public static final ResourceLocation LATEGAME_VISIT_ALL_DEEPER_DOWN_BIOMES = SpectrumCommon.locate("lategame/visit_all_deeper_down_biomes");
	public static final ResourceLocation LATEGAME_WEAR_BOTH_GRAVITY_TRINKETS = SpectrumCommon.locate("lategame/wear_both_gravity_trinkets");
	public static final ResourceLocation STRIKE_UP_HUMMINGSTONE_HYMN = SpectrumCommon.locate("lategame/strike_up_hummingstone_hymn");
	public static final ResourceLocation UNLOCK_AETHER_GRACED_NECTAR_GLOVES = SpectrumCommon.locate("lategame/collect_aether_graced_nectar_gloves");

	// Midgame advancements
	public static final ResourceLocation BREAK_DECAYED_BEDROCK = SpectrumCommon.locate("midgame/break_decayed_bedrock");
	public static final ResourceLocation BUILD_ADVANCED_PEDESTAL_STRUCTURE = SpectrumCommon.locate("midgame/build_advanced_pedestal_structure");
	public static final ResourceLocation BUILD_SPIRIT_INSTILLER_STRUCTURE = SpectrumCommon.locate("midgame/build_spirit_instiller_structure");
	public static final ResourceLocation COLLECT_AZURITE = SpectrumCommon.locate("midgame/collect_azurite");
	public static final ResourceLocation COLLECT_JADE_VINE_PETALS = SpectrumCommon.locate("midgame/collect_jade_vine_petals");
	public static final ResourceLocation CRAFT_BOTTLE_OF_FAILING = SpectrumCommon.locate("midgame/craft_bottle_of_failing");
	public static final ResourceLocation CREATE_MIDNIGHT_ABERRATION = SpectrumCommon.locate("midgame/create_midnight_aberration");
	public static final ResourceLocation ENTER_DIMENSION = SpectrumCommon.locate("midgame/enter_dimension");
	public static final ResourceLocation ENTER_LIQUID_CRYSTAL = SpectrumCommon.locate("midgame/enter_liquid_crystal");
	public static final ResourceLocation FAILED_CREATING_EMPTY_OR_BLACKLISTED_SPAWNER = SpectrumCommon.locate("midgame/failed_creating_empty_or_blacklisted_spawner");
	public static final ResourceLocation FAILED_CREATING_PLAYER_SPAWNER = SpectrumCommon.locate("midgame/failed_creating_player_spawner");
	public static final ResourceLocation GET_AZURE_DIKE_CHARGE = SpectrumCommon.locate("midgame/get_azure_dike_charge");
	public static final ResourceLocation MIDGAME = SpectrumCommon.locate("midgame/spectrum_midgame");
	public static final ResourceLocation MIDGAME_APPLY_DIVINITY = SpectrumCommon.locate("midgame/apply_divinity");
	public static final ResourceLocation MIDGAME_BECOME_ENLIGHTENED = SpectrumCommon.locate("midgame/become_enlightened");
	public static final ResourceLocation MIDGAME_BREW_LASTING_POTION_IN_POTION_WORKSHOP = SpectrumCommon.locate("midgame/brew_lasting_potion_in_potion_workshop");
	public static final ResourceLocation MIDGAME_BREW_NO_POTION_IN_POTION_WORKSHOP = SpectrumCommon.locate("midgame/brew_no_potion_in_potion_workshop");
	public static final ResourceLocation MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT = SpectrumCommon.locate("midgame/brew_potion_in_potion_workshop_using_complex_reagent");
	public static final ResourceLocation MIDGAME_BREW_POTION_WITH_BENEFICIAL_AND_HARMFUL_REAGENTS_IN_POTION_WORKSHOP = SpectrumCommon.locate("midgame/brew_potion_with_beneficial_and_harmful_reagents_in_potion_workshop");
	public static final ResourceLocation MIDGAME_BREW_POTION_WITH_FOUR_EFFECTS_IN_POTION_WORKSHOP = SpectrumCommon.locate("midgame/brew_potion_with_four_effects_in_potion_workshop");
	public static final ResourceLocation MIDGAME_BREW_POWERFUL_POTION_IN_POTION_WORKSHOP = SpectrumCommon.locate("midgame/brew_powerful_potion_in_potion_workshop");
	public static final ResourceLocation MIDGAME_BUILD_CINDERHEARTH_STRUCTURE = SpectrumCommon.locate("midgame/build_cinderhearth_structure");
	public static final ResourceLocation MIDGAME_BUILD_CINDERHEARTH_STRUCTURE_WITHOUT_LAVA = SpectrumCommon.locate("midgame/build_cinderhearth_structure_without_lava");
	public static final ResourceLocation MIDGAME_BUILD_ENCHANTING_STRUCTURE = SpectrumCommon.locate("midgame/build_enchanting_structure");
	public static final ResourceLocation MIDGAME_BUILD_WITHER_USING_WITHER_HEADS = SpectrumCommon.locate("midgame/build_wither_using_wither_heads");
	public static final ResourceLocation MIDGAME_CARRY_TOO_MANY_HEAVY_GRAVITY_BLOCKS = SpectrumCommon.locate("midgame/carry_too_many_heavy_gravity_blocks");
	public static final ResourceLocation MIDGAME_COLLECT_ALL_MOB_HEADS = SpectrumCommon.locate("midgame/collect_all_mob_heads");
	public static final ResourceLocation MIDGAME_COLLECT_BLOOD_ORCHID_PETAL = SpectrumCommon.locate("midgame/collect_blood_orchid_petal");
	public static final ResourceLocation MIDGAME_COLLECT_ENDER_DRAGON_HEAD_USING_TREASURE_HUNTER = SpectrumCommon.locate("midgame/collect_ender_dragon_head_using_treasure_hunter");
	public static final ResourceLocation MIDGAME_COLLECT_GEMSTONE_ROCK_CANDY = SpectrumCommon.locate("midgame/collect_gemstone_rock_candy");
	public static final ResourceLocation MIDGAME_COLLECT_GEMSTONE_SHARD_USING_CRYSTAL_APOTHECARY = SpectrumCommon.locate("midgame/collect_gemstone_shard_using_crystal_apothecary");
	public static final ResourceLocation MIDGAME_COLLECT_JADE_JELLY = SpectrumCommon.locate("midgame/collect_jade_jelly");
	public static final ResourceLocation MIDGAME_COLLECT_MIDNIGHT_CHIP = SpectrumCommon.locate("midgame/collect_midnight_chip");
	public static final ResourceLocation MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER = SpectrumCommon.locate("midgame/collect_mob_head_using_treasure_hunter");
	public static final ResourceLocation MIDGAME_COLLECT_MOONSTONE_SHARD = SpectrumCommon.locate("midgame/collect_moonstone_shard");
	public static final ResourceLocation MIDGAME_COLLECT_NEOLITH = SpectrumCommon.locate("midgame/collect_neolith");
	public static final ResourceLocation MIDGAME_COLLECT_RESONANT_LILY = SpectrumCommon.locate("midgame/collect_resonant_lily");
	public static final ResourceLocation MIDGAME_COLLECT_STORM_STONE = SpectrumCommon.locate("midgame/collect_storm_stone");
	public static final ResourceLocation MIDGAME_COLLECT_STRATINE = SpectrumCommon.locate("midgame/collect_stratine");
	public static final ResourceLocation MIDGAME_COLLECT_WARDEN_HEAD_USING_TREASURE_HUNTER = SpectrumCommon.locate("midgame/collect_warden_head_using_treasure_hunter");
	public static final ResourceLocation MIDGAME_COLLECT_WITHER_HEAD_USING_TREASURE_HUNTER = SpectrumCommon.locate("midgame/collect_wither_head_using_treasure_hunter");
	public static final ResourceLocation MIDGAME_CRAFT_AND_GET_25_XP = SpectrumCommon.locate("midgame/craft_and_get_25_xp");
	public static final ResourceLocation MIDGAME_CRAFT_BLACKLISTED_MEMORY_FAIL = SpectrumCommon.locate("midgame/craft_blacklisted_memory_fail");
	public static final ResourceLocation MIDGAME_CRAFT_BLACKLISTED_MEMORY_SUCCESS = SpectrumCommon.locate("midgame/craft_blacklisted_memory_success");
	public static final ResourceLocation MIDGAME_CRAFT_BOTTLE_OF_DECAY_AWAY = SpectrumCommon.locate("midgame/craft_bottle_of_decay_away");
	public static final ResourceLocation MIDGAME_CRAFT_BOTTLE_OF_RUIN = SpectrumCommon.locate("midgame/craft_bottle_of_ruin");
	public static final ResourceLocation MIDGAME_CRAFT_SEMI_PERMEABLE_GLASS = SpectrumCommon.locate("midgame/craft_semi_permeable_glass");
	public static final ResourceLocation MIDGAME_CRAFT_SOMETHING_BROWN = SpectrumCommon.locate("midgame/craft_something_brown");
	public static final ResourceLocation MIDGAME_CREATE_BIG_PASTEL_NETWORK = SpectrumCommon.locate("midgame/create_big_pastel_network");
	public static final ResourceLocation MIDGAME_CREATE_BUDDING_ONYX = SpectrumCommon.locate("midgame/create_budding_onyx");
	public static final ResourceLocation MIDGAME_CREATE_HUGE_SLIME = SpectrumCommon.locate("midgame/create_huge_slime");
	public static final ResourceLocation MIDGAME_CREATE_PASTEL_NETWORK = SpectrumCommon.locate("midgame/create_pastel_network");
	public static final ResourceLocation MIDGAME_CREATE_PASTEL_NETWORK_USING_EVERY_NODE_TYPE = SpectrumCommon.locate("midgame/create_pastel_network_using_every_node_type");
	public static final ResourceLocation MIDGAME_CRUMBLE_MIDNIGHT_ABERRATION = SpectrumCommon.locate("midgame/crumble_midnight_aberration");
	public static final ResourceLocation MIDGAME_DIP_SOMETHING_INTO_LIQUID_CRYSTAL = SpectrumCommon.locate("midgame/dip_something_into_liquid_crystal");
	public static final ResourceLocation MIDGAME_DRINK_JADE_WINE = SpectrumCommon.locate("midgame/drink_jade_wine");
	public static final ResourceLocation MIDGAME_DRINK_TEA_WITH_MILK = SpectrumCommon.locate("midgame/drink_tea_with_milk");
	public static final ResourceLocation MIDGAME_ENCHANT_BOOK = SpectrumCommon.locate("midgame/enchant_book");
	public static final ResourceLocation MIDGAME_ENCHANT_ITEM_WORTH_2500_XP = SpectrumCommon.locate("midgame/enchant_item_worth_2500_xp");
	public static final ResourceLocation MIDGAME_ENCHANT_SEVEN_LEAGUE_BOOTS = SpectrumCommon.locate("midgame/enchant_seven_league_boots");
	public static final ResourceLocation MIDGAME_EQUIP_PIGMENT_PALETTE = SpectrumCommon.locate("midgame/equip_pigment_palette");
	public static final ResourceLocation MIDGAME_FILL_INK_CONTAINER = SpectrumCommon.locate("midgame/fill_ink_container");
	public static final ResourceLocation MIDGAME_FILL_KNOWLEDGE_GEM = SpectrumCommon.locate("midgame/fill_knowledge_gem");
	public static final ResourceLocation MIDGAME_FILL_KNOWLEDGE_GEM_FOR_REAL_THIS_TIME = SpectrumCommon.locate("midgame/fill_knowledge_gem_for_real_this_time");
	public static final ResourceLocation MIDGAME_FILL_PIGMENT_PALETTE = SpectrumCommon.locate("midgame/fill_pigment_palette");
	public static final ResourceLocation MIDGAME_FILL_POTION_PENDANT = SpectrumCommon.locate("midgame/fill_potion_pendant");
	public static final ResourceLocation MIDGAME_FISH_CHARGED_CREEPER = SpectrumCommon.locate("midgame/fish_charged_creeper");
	public static final ResourceLocation MIDGAME_FISH_IN_MANY_LIQUIDS = SpectrumCommon.locate("midgame/fish_in_many_liquids");
	public static final ResourceLocation MIDGAME_GET_TOOL_WITH_INERTIA_500_BLOCKS_BROKEN = SpectrumCommon.locate("midgame/get_tool_with_inertia_500_blocks_broken");
	public static final ResourceLocation MIDGAME_GROW_AZURITE_IN_CRYSTALLARIEUM = SpectrumCommon.locate("midgame/grow_azurite_in_crystallarieum");
	public static final ResourceLocation MIDGAME_HARVEST_MOONSTRUCK_NECTAR = SpectrumCommon.locate("midgame/harvest_moonstruck_nectar");
	public static final ResourceLocation MIDGAME_HAVE_HALF_A_HEART_WITH_DIVINITY = SpectrumCommon.locate("midgame/have_half_a_heart_with_divinity");
	public static final ResourceLocation MIDGAME_HIGH_JUMP_WITH_TAKE_OFF_BELT = SpectrumCommon.locate("midgame/high_jump_with_take_off_belt");
	public static final ResourceLocation MIDGAME_KILL_A_MOB_WITH_FRENZY3 = SpectrumCommon.locate("midgame/kill_a_mob_with_frenzy3");
	public static final ResourceLocation MIDGAME_KILL_ENTITY_WITH_INK_PROJECTILE = SpectrumCommon.locate("midgame/kill_entity_with_ink_projectile");
	public static final ResourceLocation MIDGAME_KILL_ENTITY_WITH_JEOPARDANT_AND_HALF_A_HEART = SpectrumCommon.locate("midgame/kill_entity_with_jeopardant_and_half_a_heart");
	public static final ResourceLocation MIDGAME_MANIFEST_MEMORY = SpectrumCommon.locate("midgame/manifest_memory");
	public static final ResourceLocation MIDGAME_OPEN_DEEPER_DOWN_PORTAL = SpectrumCommon.locate("midgame/open_deeper_down_portal");
	public static final ResourceLocation MIDGAME_OPEN_DEEPER_DOWN_PORTAL_IN_NETHER = SpectrumCommon.locate("midgame/open_deeper_down_portal_in_nether");
	public static final ResourceLocation MIDGAME_PLACE_COLOR_PICKER = SpectrumCommon.locate("midgame/place_color_picker");
	public static final ResourceLocation MIDGAME_PLANT_JADE_VINES = SpectrumCommon.locate("midgame/plant_jade_vines");
	public static final ResourceLocation MIDGAME_PLUCK_BLOOD_ORCHID_PETAL = SpectrumCommon.locate("midgame/pluck_blood_orchid_petal");
	public static final ResourceLocation MIDGAME_POTION_MASTERY = SpectrumCommon.locate("midgame/potion_mastery");
	public static final ResourceLocation MIDGAME_REMEMBER_EGG_LAYING_WOOLY_PIG = SpectrumCommon.locate("midgame/remember_egg_laying_wooly_pig");
	public static final ResourceLocation MIDGAME_SMELT_IN_CINDERHEARTH_WITH_YIELD_UPGRADES = SpectrumCommon.locate("midgame/smelt_in_cinderhearth_with_yield_upgrades");
	public static final ResourceLocation MIDGAME_SMELT_PURE_RESOURCE_IN_CINDERHEARTH = SpectrumCommon.locate("midgame/smelt_pure_resource_in_cinderhearth");
	public static final ResourceLocation MIDGAME_TAKE_OFF_BELT_OVERCHARGED = SpectrumCommon.locate("midgame/take_off_belt_overcharged");
	public static final ResourceLocation MIDGAME_TAP_CHRYSOCOLLA = SpectrumCommon.locate("midgame/tap_chrysocolla");
	public static final ResourceLocation MIDGAME_TAP_SWEETENED_JADE_WINE = SpectrumCommon.locate("midgame/tap_sweetened_jade_wine");
	public static final ResourceLocation MIDGAME_UPGRADE_PASTEL_NODE = SpectrumCommon.locate("midgame/upgrade_pastel_node");
	public static final ResourceLocation MIDGAME_UPGRADE_PASTEL_NODE_LAMP = SpectrumCommon.locate("midgame/upgrade_pastel_node_lamp");
	public static final ResourceLocation MIDGAME_UPGRADE_PASTEL_NODE_THROUGHPUT = SpectrumCommon.locate("midgame/upgrade_pastel_node_throughput");
	public static final ResourceLocation MIDGAME_USE_ALL_PEDESTAL_UPGRADES = SpectrumCommon.locate("midgame/use_all_pedestal_upgrades");
	public static final ResourceLocation MIDGAME_USE_DECAY_AWAY_ON_SCULK = SpectrumCommon.locate("midgame/use_decay_away_on_sculk");
	public static final ResourceLocation MIDGAME_WEAR_COMPLETE_SET_OF_BEDROCK_ARMOR = SpectrumCommon.locate("midgame/wear_complete_set_of_bedrock_armor");
	public static final ResourceLocation REPLACE_BLOCK_WITH_ITSELF = SpectrumCommon.locate("midgame/replace_block_with_itself");

	// Milestones advancements
	public static final ResourceLocation APPLY_CONFLICTING_ENCHANTMENTS = SpectrumCommon.locate("milestones/unlock_conflicted_enchanting_with_enchanter");
	public static final ResourceLocation FOURTH_BREWING_SLOT = SpectrumCommon.locate("milestones/unlock_fourth_potion_workshop_reagent_slot");
	public static final ResourceLocation HOSTILE_MEMORIZING = SpectrumCommon.locate("milestones/unlock_hostile_memorizing");
	public static final ResourceLocation MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES = SpectrumCommon.locate("milestones/unlock_remembering_boss_memories");
	public static final ResourceLocation OVERENCHANTING = SpectrumCommon.locate("milestones/unlock_overenchanting_with_enchanter");
	public static final ResourceLocation PAINTBRUSH_COLORING = SpectrumCommon.locate("milestones/unlock_paintbrush_coloring");
	public static final ResourceLocation PAINTBRUSH_INK_SLINGING = SpectrumCommon.locate("milestones/unlock_paintbrush_ink_slinging");
	public static final ResourceLocation REVEAL_AMARANTH = SpectrumCommon.locate("milestones/reveal_amaranth");
	public static final ResourceLocation REVEAL_AZURITE = SpectrumCommon.locate("milestones/reveal_azurite");
	public static final ResourceLocation REVEAL_BLOOD_ORCHID_PETALS = SpectrumCommon.locate("milestones/reveal_blood_orchid_petals");
	public static final ResourceLocation REVEAL_COLORED_GRASS = SpectrumCommon.locate("milestones/reveal_colored_grass");
	public static final ResourceLocation REVEAL_COLORED_SAPLINGS_CMY = SpectrumCommon.locate("milestones/reveal_colored_saplings_cmy");
	public static final ResourceLocation REVEAL_COLORED_TREES_BLACK = SpectrumCommon.locate("milestones/reveal_colored_trees_k");
	public static final ResourceLocation REVEAL_COLORED_TREES_CMY = SpectrumCommon.locate("milestones/reveal_colored_trees_cmy");
	public static final ResourceLocation REVEAL_COLORED_TREES_WHITE = SpectrumCommon.locate("milestones/reveal_colored_trees_w");
	public static final ResourceLocation REVEAL_DRAGONBONE = SpectrumCommon.locate("milestones/reveal_dragonbone");
	public static final ResourceLocation REVEAL_FOUR_LEAF_CLOVER = SpectrumCommon.locate("milestones/reveal_four_leaf_clover");
	public static final ResourceLocation REVEAL_FROSTBITE_RESOURCES = SpectrumCommon.locate("milestones/reveal_frostbite_resources");
	public static final ResourceLocation REVEAL_INCANDESCENT_RESOURCES = SpectrumCommon.locate("milestones/reveal_incandescent_resources");
	public static final ResourceLocation REVEAL_MALACHITE = SpectrumCommon.locate("milestones/reveal_malachite");
	public static final ResourceLocation REVEAL_MERMAIDS_BRUSH = SpectrumCommon.locate("milestones/reveal_mermaids_brush");
	public static final ResourceLocation REVEAL_PALTAERIA = SpectrumCommon.locate("milestones/reveal_paltaeria");
	public static final ResourceLocation REVEAL_PRISM_SCALE = SpectrumCommon.locate("milestones/reveal_prism_scale");
	public static final ResourceLocation REVEAL_QUITOXIC_REEDS = SpectrumCommon.locate("milestones/reveal_quitoxic_reeds");
	public static final ResourceLocation REVEAL_RADIATING_ENDER = SpectrumCommon.locate("milestones/reveal_radiating_ender");
	public static final ResourceLocation REVEAL_SHIMMERSTONE = SpectrumCommon.locate("milestones/reveal_shimmerstone");
	public static final ResourceLocation REVEAL_STORM_STONES = SpectrumCommon.locate("milestones/reveal_storm_stones");
	public static final ResourceLocation REVEAL_STRATINE = SpectrumCommon.locate("milestones/reveal_stratine");
	public static final ResourceLocation SPAWNER_CREATURE_CHANGE = SpectrumCommon.locate("milestones/unlock_spawner_creature_change");
	public static final ResourceLocation SPAWNER_MANIPULATION = SpectrumCommon.locate("milestones/unlock_spawner_manipulation");
	public static final ResourceLocation UNLOCK_COMPLEX_REAGENTS = SpectrumCommon.locate("milestones/unlock_complex_reagents");
	public static final ResourceLocation UNLOCK_INK_USE = SpectrumCommon.locate("milestones/unlock_ink_use");
	public static final ResourceLocation UNLOCK_SHOOTING_STARS = SpectrumCommon.locate("milestones/unlock_shooting_stars");

	// Mod Integration advancements
	public static final ResourceLocation MOD_INTEGRATION_MALUM_REPLENISHING = SpectrumCommon.locate("mod_integration/malum/replenishing");
	public static final ResourceLocation MOD_INTEGRATION_MALUM_UNDERSTAND_COLOR_AND_SPIRIT = SpectrumCommon.locate("mod_integration/malum/understand_color_and_spirit");
	public static final ResourceLocation MOD_INTEGRATION_MALUM_UNLOCKED_VOID_SALTS_REAGENT = SpectrumCommon.locate("mod_integration/malum/unlocked_void_salts_reagent");
	public static final ResourceLocation MOD_INTEGRATION_MYTHICMETALS_UNLOCK_BANGLUM = SpectrumCommon.locate("mod_integration/mythicmetals/unlock_banglum");
	public static final ResourceLocation MOD_INTEGRATION_THE_BUMBLEZONE_ANY_ESSENCE = SpectrumCommon.locate("mod_integration/the_bumblezone/any_essence");
	public static final ResourceLocation MOD_INTEGRATION_THE_BUMBLEZONE_LIGHT_BLUE_CALMING = SpectrumCommon.locate("mod_integration/the_bumblezone/light_blue_calming");
	public static final ResourceLocation MOD_INTEGRATION_THE_BUMBLEZONE_LIME_LIFE = SpectrumCommon.locate("mod_integration/the_bumblezone/lime_life");
	public static final ResourceLocation MOD_INTEGRATION_THE_BUMBLEZONE_PURPLE_KNOWING = SpectrumCommon.locate("mod_integration/the_bumblezone/purple_knowing");
	public static final ResourceLocation MOD_INTEGRATION_THE_BUMBLEZONE_RED_RAGING = SpectrumCommon.locate("mod_integration/the_bumblezone/red_raging");
	public static final ResourceLocation MOD_INTEGRATION_THE_BUMBLEZONE_WHITE_CONTINUITY = SpectrumCommon.locate("mod_integration/the_bumblezone/white_continuity");
	public static final ResourceLocation MOD_INTEGRATION_THE_BUMBLEZONE_YELLOW_RADIANCE = SpectrumCommon.locate("mod_integration/the_bumblezone/yellow_radiance");
	public static final ResourceLocation VIVISECT_KINDLING = SpectrumCommon.locate("mod_integration/neepmeat/vivisect_kindling");

	// Triggers advancements
	public static final ResourceLocation TRIGGERS_CONFIRMED_DRINKING_AGE = SpectrumCommon.locate("triggers/confirmed_drinking_age");
	public static final ResourceLocation TRIGGERS_HINTS_AMETHYST_PAGE0 = SpectrumCommon.locate("triggers/hints/amethyst_page0");
	public static final ResourceLocation TRIGGERS_HINTS_AZURITE_PAGE0 = SpectrumCommon.locate("triggers/hints/azurite_page0");
	public static final ResourceLocation TRIGGERS_HINTS_AZURITE_PAGE1 = SpectrumCommon.locate("triggers/hints/azurite_page1");
	public static final ResourceLocation TRIGGERS_HINTS_CITRINE_PAGE0 = SpectrumCommon.locate("triggers/hints/citrine_page0");
	public static final ResourceLocation TRIGGERS_HINTS_CLOVER_PAGE0 = SpectrumCommon.locate("triggers/hints/clover_page0");
	public static final ResourceLocation TRIGGERS_HINTS_CLOVER_PAGE1 = SpectrumCommon.locate("triggers/hints/clover_page1");
	public static final ResourceLocation TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE0 = SpectrumCommon.locate("triggers/hints/conservatory_remnants_page0");
	public static final ResourceLocation TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE1 = SpectrumCommon.locate("triggers/hints/conservatory_remnants_page1");
	public static final ResourceLocation TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE2 = SpectrumCommon.locate("triggers/hints/conservatory_remnants_page2");
	public static final ResourceLocation TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE3 = SpectrumCommon.locate("triggers/hints/conservatory_remnants_page3");
	public static final ResourceLocation TRIGGERS_HINTS_DOWNSTONE_FRAGMENTS_PAGE0 = SpectrumCommon.locate("triggers/hints/downstone_fragments_page0");
	public static final ResourceLocation TRIGGERS_HINTS_DOWNSTONE_FRAGMENTS_PAGE1 = SpectrumCommon.locate("triggers/hints/downstone_fragments_page1");
	public static final ResourceLocation TRIGGERS_HINTS_DRAGONBONE_PAGE0 = SpectrumCommon.locate("triggers/hints/dragonbone_page0");
	public static final ResourceLocation TRIGGERS_HINTS_DRAGONBONE_PAGE1 = SpectrumCommon.locate("triggers/hints/dragonbone_page1");
	public static final ResourceLocation TRIGGERS_HINTS_FADING_PAGE0 = SpectrumCommon.locate("triggers/hints/fading_page0");
	public static final ResourceLocation TRIGGERS_HINTS_FADING_PAGE1 = SpectrumCommon.locate("triggers/hints/fading_page1");
	public static final ResourceLocation TRIGGERS_HINTS_FAILING_PAGE0 = SpectrumCommon.locate("triggers/hints/failing_page0");
	public static final ResourceLocation TRIGGERS_HINTS_FAILING_PAGE1 = SpectrumCommon.locate("triggers/hints/failing_page1");
	public static final ResourceLocation TRIGGERS_HINTS_MALACHITE_PAGE0 = SpectrumCommon.locate("triggers/hints/malachite_page0");
	public static final ResourceLocation TRIGGERS_HINTS_MALACHITE_PAGE1 = SpectrumCommon.locate("triggers/hints/malachite_page1");
	public static final ResourceLocation TRIGGERS_HINTS_MERMAIDS_GEMS_PAGE0 = SpectrumCommon.locate("triggers/hints/mermaids_gems_page0");
	public static final ResourceLocation TRIGGERS_HINTS_MERMAIDS_GEMS_PAGE1 = SpectrumCommon.locate("triggers/hints/mermaids_gems_page1");
	public static final ResourceLocation TRIGGERS_HINTS_MIDNIGHT_CHIP_PAGE0 = SpectrumCommon.locate("triggers/hints/midnight_chip_page0");
	public static final ResourceLocation TRIGGERS_HINTS_MIDNIGHT_CHIP_PAGE1 = SpectrumCommon.locate("triggers/hints/midnight_chip_page1");
	public static final ResourceLocation TRIGGERS_HINTS_MOONSTONE_CORES_PAGE0 = SpectrumCommon.locate("triggers/hints/moonstone_cores_page0");
	public static final ResourceLocation TRIGGERS_HINTS_MOONSTONE_CORES_PAGE1 = SpectrumCommon.locate("triggers/hints/moonstone_cores_page1");
	public static final ResourceLocation TRIGGERS_HINTS_NIGHTDEW_SPROUT_PAGE0 = SpectrumCommon.locate("triggers/hints/nightdew_sprout_page0");
	public static final ResourceLocation TRIGGERS_HINTS_NIGHTDEW_SPROUT_PAGE1 = SpectrumCommon.locate("triggers/hints/nightdew_sprout_page1");
	public static final ResourceLocation TRIGGERS_HINTS_PALTAERIA_PAGE0 = SpectrumCommon.locate("triggers/hints/paltaeria_page0");
	public static final ResourceLocation TRIGGERS_HINTS_PALTAERIA_PAGE1 = SpectrumCommon.locate("triggers/hints/paltaeria_page1");
	public static final ResourceLocation TRIGGERS_HINTS_QUITOXIC_REEDS_PAGE0 = SpectrumCommon.locate("triggers/hints/quitoxic_reeds_page0");
	public static final ResourceLocation TRIGGERS_HINTS_QUITOXIC_REEDS_PAGE1 = SpectrumCommon.locate("triggers/hints/quitoxic_reeds_page1");
	public static final ResourceLocation TRIGGERS_HINTS_RADIATING_ENDER_PAGE0 = SpectrumCommon.locate("triggers/hints/radiating_ender_page0");
	public static final ResourceLocation TRIGGERS_HINTS_RADIATING_ENDER_PAGE1 = SpectrumCommon.locate("triggers/hints/radiating_ender_page1");
	public static final ResourceLocation TRIGGERS_HINTS_RESONANCE_SHARDS_PAGE0 = SpectrumCommon.locate("triggers/hints/resonance_shards_page0");
	public static final ResourceLocation TRIGGERS_HINTS_RESONANCE_SHARDS_PAGE1 = SpectrumCommon.locate("triggers/hints/resonance_shards_page1");
	public static final ResourceLocation TRIGGERS_HINTS_RESONANT_LILY_PAGE0 = SpectrumCommon.locate("triggers/hints/resonant_lily_page0");
	public static final ResourceLocation TRIGGERS_HINTS_RESONANT_LILY_PAGE1 = SpectrumCommon.locate("triggers/hints/resonant_lily_page1");
	public static final ResourceLocation TRIGGERS_HINTS_RUIN_PAGE0 = SpectrumCommon.locate("triggers/hints/ruin_page0");
	public static final ResourceLocation TRIGGERS_HINTS_RUIN_PAGE1 = SpectrumCommon.locate("triggers/hints/ruin_page1");
	public static final ResourceLocation TRIGGERS_HINTS_SHIMMERSTONE_PAGE0 = SpectrumCommon.locate("triggers/hints/shimmerstone_page0");
	public static final ResourceLocation TRIGGERS_HINTS_SHIMMERSTONE_PAGE1 = SpectrumCommon.locate("triggers/hints/shimmerstone_page1");
	public static final ResourceLocation TRIGGERS_HINTS_STARGAZING_PAGE0 = SpectrumCommon.locate("triggers/hints/stargazing_page0");
	public static final ResourceLocation TRIGGERS_HINTS_STARGAZING_PAGE1 = SpectrumCommon.locate("triggers/hints/stargazing_page1");
	public static final ResourceLocation TRIGGERS_HINTS_STORM_STONES_PAGE0 = SpectrumCommon.locate("triggers/hints/storm_stones_page0");
	public static final ResourceLocation TRIGGERS_HINTS_STORM_STONES_PAGE1 = SpectrumCommon.locate("triggers/hints/storm_stones_page1");
	public static final ResourceLocation TRIGGERS_HINTS_STRATINE_PAGE0 = SpectrumCommon.locate("triggers/hints/stratine_page0");
	public static final ResourceLocation TRIGGERS_HINTS_STRATINE_PAGE1 = SpectrumCommon.locate("triggers/hints/stratine_page1");
	public static final ResourceLocation TRIGGERS_HINTS_TOPAZ_PAGE0 = SpectrumCommon.locate("triggers/hints/topaz_page0");

	// Unlocks advancements
	public static final ResourceLocation ENCHANTMENTS_BIG_CATCH = SpectrumCommon.locate("unlocks/enchantments/big_catch");
	public static final ResourceLocation ENCHANTMENTS_CLOVERS_FAVOR = SpectrumCommon.locate("unlocks/enchantments/clovers_favor");
	public static final ResourceLocation ENCHANTMENTS_DISARMING = SpectrumCommon.locate("unlocks/enchantments/disarming");
	public static final ResourceLocation ENCHANTMENTS_EXUBERANCE = SpectrumCommon.locate("unlocks/enchantments/exuberance");
	public static final ResourceLocation ENCHANTMENTS_FIRST_STRIKE = SpectrumCommon.locate("unlocks/enchantments/first_strike");
	public static final ResourceLocation ENCHANTMENTS_FOUNDRY = SpectrumCommon.locate("unlocks/enchantments/foundry");
	public static final ResourceLocation ENCHANTMENTS_IMPROVED_CRITICAL = SpectrumCommon.locate("unlocks/enchantments/improved_critical");
	public static final ResourceLocation ENCHANTMENTS_INDESTRUCTIBLE = SpectrumCommon.locate("unlocks/enchantments/indestructible");
	public static final ResourceLocation ENCHANTMENTS_INERTIA = SpectrumCommon.locate("unlocks/enchantments/inertia");
	public static final ResourceLocation ENCHANTMENTS_INEXORABLE = SpectrumCommon.locate("unlocks/enchantments/inexorable");
	public static final ResourceLocation ENCHANTMENTS_INVENTORY_INSERTION = SpectrumCommon.locate("unlocks/enchantments/inventory_insertion");
	public static final ResourceLocation ENCHANTMENTS_PEST_CONTROL = SpectrumCommon.locate("unlocks/enchantments/pest_control");
	public static final ResourceLocation ENCHANTMENTS_RAZING = SpectrumCommon.locate("unlocks/enchantments/razing_usage");
	public static final ResourceLocation ENCHANTMENTS_RESONANCE = SpectrumCommon.locate("unlocks/enchantments/resonance_usage");
	public static final ResourceLocation ENCHANTMENTS_SERENDIPITY_REEL = SpectrumCommon.locate("unlocks/enchantments/serendipity_reel");
	public static final ResourceLocation ENCHANTMENTS_SNIPING = SpectrumCommon.locate("unlocks/enchantments/sniping");
	public static final ResourceLocation ENCHANTMENTS_STEADFAST = SpectrumCommon.locate("unlocks/enchantments/steadfast");
	public static final ResourceLocation ENCHANTMENTS_TIGHT_GRIP = SpectrumCommon.locate("unlocks/enchantments/tight_grip");
	public static final ResourceLocation ENCHANTMENTS_TREASURE_HUNTER = SpectrumCommon.locate("unlocks/enchantments/treasure_hunter");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_BREACHING = SpectrumCommon.locate("unlocks/enchantments/vanilla_trial_breaching");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_DAMAGE = SpectrumCommon.locate("unlocks/enchantments/vanilla_damage");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_LUCK = SpectrumCommon.locate("unlocks/enchantments/vanilla_luck");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_PROJECTILE = SpectrumCommon.locate("unlocks/enchantments/vanilla_projectile");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_PROTECTION = SpectrumCommon.locate("unlocks/enchantments/vanilla_protection");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_QUITOXIC = SpectrumCommon.locate("unlocks/enchantments/vanilla_quitoxic");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_SWIFT_SNEAK = SpectrumCommon.locate("unlocks/enchantments/vanilla_swift_sneak");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_TREASURE = SpectrumCommon.locate("unlocks/enchantments/vanilla_treasure");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_TRIAL = SpectrumCommon.locate("unlocks/enchantments/vanilla_trial");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_TRIAL_TREASURE = SpectrumCommon.locate("unlocks/enchantments/vanilla_trial_treasure");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_TRIDENT = SpectrumCommon.locate("unlocks/enchantments/vanilla_trident");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_UNBREAKING = SpectrumCommon.locate("unlocks/enchantments/vanilla_unbreaking");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_WATER = SpectrumCommon.locate("unlocks/enchantments/vanilla_water");
	public static final ResourceLocation ENCHANTMENTS_VANILLA_WATER_LUCK = SpectrumCommon.locate("unlocks/enchantments/vanilla_water_luck");
	public static final ResourceLocation ENCHANTMENTS_VOIDING = SpectrumCommon.locate("unlocks/enchantments/voiding_usage");
	public static final ResourceLocation MYSTERIOUS_LOCKET_SOCKETING = SpectrumCommon.locate("unlocks/mysterious_locket_socketing");
	public static final ResourceLocation PASTEL_NODE_COLORING = SpectrumCommon.locate("unlocks/pastel_network/unlock_pastel_node_coloring");
	public static final ResourceLocation PASTEL_NODE_UPGRADING = SpectrumCommon.locate("unlocks/pastel_network/unlock_pastel_node_upgrading");
	public static final ResourceLocation UNLOCK_AZURE_DIKE_BELT = SpectrumCommon.locate("unlocks/trinkets/azure_dike_belt");
	public static final ResourceLocation UNLOCK_AZURE_DIKE_RING = SpectrumCommon.locate("unlocks/trinkets/azure_dike_ring");
	public static final ResourceLocation UNLOCK_AZURESQUE_DIKE_CORE = SpectrumCommon.locate("unlocks/trinkets/azuresque_dike_core");
	public static final ResourceLocation UNLOCK_BLOODSTONE = SpectrumCommon.locate("unlocks/resources/bloodstone");
	public static final ResourceLocation UNLOCK_BOTTLE_OF_FADING = SpectrumCommon.locate("unlocks/items/bottle_of_fading");
	public static final ResourceLocation UNLOCK_BOTTLE_OF_FAILING = SpectrumCommon.locate("unlocks/items/bottle_of_failing");
	public static final ResourceLocation UNLOCK_BOTTLE_OF_FORFEITURE = SpectrumCommon.locate("unlocks/items/bottle_of_forfeiture");
	public static final ResourceLocation UNLOCK_BOTTLE_OF_RUIN = SpectrumCommon.locate("unlocks/items/bottle_of_ruin");
	public static final ResourceLocation UNLOCK_GLASS_AMPOULES = SpectrumCommon.locate("unlocks/items/glass_ampoules");
	public static final ResourceLocation UNLOCK_GREATER_POTION_PENDANT = SpectrumCommon.locate("unlocks/trinkets/greater_potion_pendant");
	public static final ResourceLocation UNLOCK_IDOLS = SpectrumCommon.locate("unlocks/blocks/idols");
	public static final ResourceLocation UNLOCK_LESSER_POTION_PENDANT = SpectrumCommon.locate("unlocks/trinkets/lesser_potion_pendant");
	public static final ResourceLocation UNLOCK_NATURES_STAFF = SpectrumCommon.locate("unlocks/items/natures_staff");
	public static final ResourceLocation UNLOCK_PUFF_CIRCLET = SpectrumCommon.locate("unlocks/trinkets/puff_circlet");
	public static final ResourceLocation UNLOCK_SHIELDGRASP_AMULET = SpectrumCommon.locate("unlocks/trinkets/shieldgrasp_amulet");
	public static final ResourceLocation UNLOCKS_ADVANCEMENT_SYNCING = SpectrumCommon.locate("unlocks/advancement_syncing");
	public static final ResourceLocation UNLOCKS_AMPOULES_PURE_AZURITE_AMPOULE = SpectrumCommon.locate("unlocks/ampoules/pure_azurite_ampoule");
	public static final ResourceLocation UNLOCKS_AMPOULES_PURE_BLOODSTONE_AMPOULE = SpectrumCommon.locate("unlocks/ampoules/pure_bloodstone_ampoule");
	public static final ResourceLocation UNLOCKS_AMPOULES_PURE_MALACHITE_AMPOULE = SpectrumCommon.locate("unlocks/ampoules/pure_malachite_ampoule");
	public static final ResourceLocation UNLOCKS_AMPOULES_RAW_AZURITE_AMPOULE = SpectrumCommon.locate("unlocks/ampoules/raw_azurite_ampoule");
	public static final ResourceLocation UNLOCKS_AMPOULES_RAW_BLOODSTONE_AMPOULE = SpectrumCommon.locate("unlocks/ampoules/raw_bloodstone_ampoule");
	public static final ResourceLocation UNLOCKS_AMPOULES_RAW_MALACHITE_AMPOULE = SpectrumCommon.locate("unlocks/ampoules/raw_malachite_ampoule");
	public static final ResourceLocation UNLOCKS_BLOCKS_ARCANE_CHARGES = SpectrumCommon.locate("unlocks/blocks/arcane_charges");
	public static final ResourceLocation UNLOCKS_BLOCKS_BLACK_HOLE_CHEST = SpectrumCommon.locate("unlocks/blocks/black_hole_chest");
	public static final ResourceLocation UNLOCKS_BLOCKS_BLACKSLAG_SHIMMERSTONE_LIGHT = SpectrumCommon.locate("unlocks/blocks/blackslag_shimmerstone_light");
	public static final ResourceLocation UNLOCKS_BLOCKS_BLOCK_FLOODER = SpectrumCommon.locate("unlocks/blocks/block_flooder");
	public static final ResourceLocation UNLOCKS_BLOCKS_BLOOD_ORCHID = SpectrumCommon.locate("unlocks/blocks/blood_orchid");
	public static final ResourceLocation UNLOCKS_BLOCKS_BUDDING_ONYX = SpectrumCommon.locate("unlocks/blocks/budding_onyx");
	public static final ResourceLocation UNLOCKS_BLOCKS_CINDERHEARTH = SpectrumCommon.locate("unlocks/blocks/cinderhearth");
	public static final ResourceLocation UNLOCKS_BLOCKS_CINDERHEARTH_BLAZING = SpectrumCommon.locate("unlocks/blocks/cinderhearth_blazing");
	public static final ResourceLocation UNLOCKS_BLOCKS_CINDERHEARTH_USAGE = SpectrumCommon.locate("unlocks/blocks/cinderhearth_usage");
	public static final ResourceLocation UNLOCKS_BLOCKS_CMY_PEDESTAL = SpectrumCommon.locate("unlocks/blocks/cmy_pedestal");
	public static final ResourceLocation UNLOCKS_BLOCKS_COLOR_PICKER = SpectrumCommon.locate("unlocks/blocks/color_picker");
	public static final ResourceLocation UNLOCKS_BLOCKS_COLORED_SPORE_BLOSSOMS = SpectrumCommon.locate("unlocks/blocks/colored_spore_blossoms");
	public static final ResourceLocation UNLOCKS_BLOCKS_COMPACTING_CHEST = SpectrumCommon.locate("unlocks/blocks/compacting_chest");
	public static final ResourceLocation UNLOCKS_BLOCKS_CRYSTAL_APOTHECARY = SpectrumCommon.locate("unlocks/blocks/crystal_apothecary");
	public static final ResourceLocation UNLOCKS_BLOCKS_CRYSTALLARIEUM = SpectrumCommon.locate("unlocks/blocks/crystallarieum");
	public static final ResourceLocation UNLOCKS_BLOCKS_DAYDREAMER = SpectrumCommon.locate("unlocks/blocks/daydreamer");
	public static final ResourceLocation UNLOCKS_BLOCKS_DRAGONROT_BUCKET = SpectrumCommon.locate("unlocks/blocks/dragonrot_bucket");
	public static final ResourceLocation UNLOCKS_BLOCKS_EGG_LAYING_WOOLY_PIG_HEAD = SpectrumCommon.locate("unlocks/blocks/egg_laying_wooly_pig_head");
	public static final ResourceLocation UNLOCKS_BLOCKS_ENCHANTER = SpectrumCommon.locate("unlocks/blocks/enchanter");
	public static final ResourceLocation UNLOCKS_BLOCKS_ENDER_BLOCKS = SpectrumCommon.locate("unlocks/blocks/ender_blocks");
	public static final ResourceLocation UNLOCKS_BLOCKS_ENDER_GLASS = SpectrumCommon.locate("unlocks/blocks/ender_glass");
	public static final ResourceLocation UNLOCKS_BLOCKS_ETHEREAL_PLATFORM = SpectrumCommon.locate("unlocks/blocks/ethereal_platform");
	public static final ResourceLocation UNLOCKS_BLOCKS_FABRICATION_CHEST = SpectrumCommon.locate("unlocks/blocks/fabrication_chest");
	public static final ResourceLocation UNLOCKS_BLOCKS_FUSION_SHRINE = SpectrumCommon.locate("unlocks/blocks/fusion_shrine");
	public static final ResourceLocation UNLOCKS_BLOCKS_HEARTBOUND_CHEST = SpectrumCommon.locate("unlocks/blocks/heartbound_chest");
	public static final ResourceLocation UNLOCKS_BLOCKS_ITEM_BOWL = SpectrumCommon.locate("unlocks/blocks/item_bowl");
	public static final ResourceLocation UNLOCKS_BLOCKS_ITEM_ROUNDEL = SpectrumCommon.locate("unlocks/blocks/item_roundel");
	public static final ResourceLocation UNLOCKS_BLOCKS_KINDLING_MEMORY = SpectrumCommon.locate("unlocks/blocks/kindling_memory");
	public static final ResourceLocation UNLOCKS_BLOCKS_LAVA_SPONGE = SpectrumCommon.locate("unlocks/blocks/lava_sponge");
	public static final ResourceLocation UNLOCKS_BLOCKS_LIQUID_CRYSTAL = SpectrumCommon.locate("unlocks/blocks/liquid_crystal");
	public static final ResourceLocation UNLOCKS_BLOCKS_MEMORIES = SpectrumCommon.locate("unlocks/blocks/memories");
	public static final ResourceLocation UNLOCKS_BLOCKS_MEMORIES_VIA_MOB_HEAD = SpectrumCommon.locate("unlocks/blocks/memories_via_mob_head");
	public static final ResourceLocation UNLOCKS_BLOCKS_MIDNIGHT_ABERRATION = SpectrumCommon.locate("unlocks/blocks/midnight_aberration");
	public static final ResourceLocation UNLOCKS_BLOCKS_MIDNIGHT_SOLUTION = SpectrumCommon.locate("unlocks/blocks/midnight_solution");
	public static final ResourceLocation UNLOCKS_BLOCKS_MOB_HEADS = SpectrumCommon.locate("unlocks/blocks/mob_heads");
	public static final ResourceLocation UNLOCKS_BLOCKS_MOONSTONE_SEMI_PERMEABLE_GLASS = SpectrumCommon.locate("unlocks/blocks/moonstone_semi_permeable_glass");
	public static final ResourceLocation UNLOCKS_BLOCKS_OMINOUS_SAPLING = SpectrumCommon.locate("unlocks/blocks/ominous_sapling");
	public static final ResourceLocation UNLOCKS_BLOCKS_PARTICLE_SPAWNER = SpectrumCommon.locate("unlocks/blocks/particle_spawner");
	public static final ResourceLocation UNLOCKS_BLOCKS_POTION_WORKSHOP = SpectrumCommon.locate("unlocks/blocks/potion_workshop");
	public static final ResourceLocation UNLOCKS_BLOCKS_PRESENT = SpectrumCommon.locate("unlocks/blocks/present");
	public static final ResourceLocation UNLOCKS_BLOCKS_PRIMORDIAL_BRAZIER = SpectrumCommon.locate("unlocks/blocks/primordial_brazier");
	public static final ResourceLocation UNLOCKS_BLOCKS_PRIMORDIAL_CAMPFIRE = SpectrumCommon.locate("unlocks/blocks/primordial_campfire");
	public static final ResourceLocation UNLOCKS_BLOCKS_PURE_PASTEL_NETWORK = SpectrumCommon.locate("unlocks/blocks/pure_pastel_network");
	public static final ResourceLocation UNLOCKS_BLOCKS_PYRITE_PROJECTOR = SpectrumCommon.locate("unlocks/blocks/pyrite_projector");
	public static final ResourceLocation UNLOCKS_BLOCKS_RADIANT_GLASS = SpectrumCommon.locate("unlocks/blocks/radiant_glass");
	public static final ResourceLocation UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS = SpectrumCommon.locate("unlocks/blocks/shimmerstone_lights");
	public static final ResourceLocation UNLOCKS_BLOCKS_SPIRIT_INSTILLER = SpectrumCommon.locate("unlocks/blocks/spirit_instiller");
	public static final ResourceLocation UNLOCKS_BLOCKS_TINTING_STATION = SpectrumCommon.locate("unlocks/blocks/tinting_station");
	public static final ResourceLocation UNLOCKS_BLOCKS_TITRATION_BARREL = SpectrumCommon.locate("unlocks/blocks/titration_barrel");
	public static final ResourceLocation UNLOCKS_BLOCKS_TWILL = SpectrumCommon.locate("unlocks/blocks/twill");
	public static final ResourceLocation UNLOCKS_BLOCKS_UNIVERSE_SPYHOLE = SpectrumCommon.locate("unlocks/blocks/universe_spyhole");
	public static final ResourceLocation UNLOCKS_BLOCKS_VANTACLAST = SpectrumCommon.locate("unlocks/blocks/vantaclast");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_ANY_COLORED_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/any_colored_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_BLACK_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/black_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_BLUE_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/blue_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_BROWN_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/brown_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_CYAN_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/cyan_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_GRAY_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/gray_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_GREEN_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/green_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_LIGHT_BLUE_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/light_blue_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_LIGHT_GRAY_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/light_gray_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_LIME_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/lime_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_MAGENTA_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/magenta_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_ORANGE_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/orange_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_PINK_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/pink_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_PURPLE_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/purple_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_RED_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/red_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_WHITE_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/white_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_LAMPS_YELLOW_LAMP = SpectrumCommon.locate("unlocks/colored_lamps/yellow_lamp");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_BLACK_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/black_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_BLUE_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/blue_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_BROWN_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/brown_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_CYAN_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/cyan_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_GRAY_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/gray_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_GREEN_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/green_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_LIGHT_BLUE_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/light_blue_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_LIGHT_GRAY_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/light_gray_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_LIME_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/lime_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_MAGENTA_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/magenta_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_ORANGE_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/orange_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_PINK_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/pink_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_PURPLE_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/purple_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_RED_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/red_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_WHITE_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/white_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SAPLINGS_YELLOW_SAPLING = SpectrumCommon.locate("unlocks/colored_saplings/yellow_sapling");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_ANY = SpectrumCommon.locate("unlocks/colored_symbolics/any");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_BLACK = SpectrumCommon.locate("unlocks/colored_symbolics/black");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_BLUE = SpectrumCommon.locate("unlocks/colored_symbolics/blue");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_BROWN = SpectrumCommon.locate("unlocks/colored_symbolics/brown");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_CYAN = SpectrumCommon.locate("unlocks/colored_symbolics/cyan");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_GRAY = SpectrumCommon.locate("unlocks/colored_symbolics/gray");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_GREEN = SpectrumCommon.locate("unlocks/colored_symbolics/green");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_LIGHT_BLUE = SpectrumCommon.locate("unlocks/colored_symbolics/light_blue");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_LIGHT_GRAY = SpectrumCommon.locate("unlocks/colored_symbolics/light_gray");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_LIME = SpectrumCommon.locate("unlocks/colored_symbolics/lime");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_MAGENTA = SpectrumCommon.locate("unlocks/colored_symbolics/magenta");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_ORANGE = SpectrumCommon.locate("unlocks/colored_symbolics/orange");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_PINK = SpectrumCommon.locate("unlocks/colored_symbolics/pink");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_PURPLE = SpectrumCommon.locate("unlocks/colored_symbolics/purple");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_RED = SpectrumCommon.locate("unlocks/colored_symbolics/red");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_WHITE = SpectrumCommon.locate("unlocks/colored_symbolics/white");
	public static final ResourceLocation UNLOCKS_COLORED_SYMBOLICS_YELLOW = SpectrumCommon.locate("unlocks/colored_symbolics/yellow");
	public static final ResourceLocation UNLOCKS_ENCHANTMENTS_RAZING_CRAFTING = SpectrumCommon.locate("unlocks/enchantments/razing_crafting");
	public static final ResourceLocation UNLOCKS_ENCHANTMENTS_RESONANCE_CRAFTING = SpectrumCommon.locate("unlocks/enchantments/resonance_crafting");
	public static final ResourceLocation UNLOCKS_ENCHANTMENTS_VANILLA_CURSES = SpectrumCommon.locate("unlocks/enchantments/vanilla_curses");
	public static final ResourceLocation UNLOCKS_ENCHANTMENTS_VANILLA_PROJECTILE_INFINITY = SpectrumCommon.locate("unlocks/enchantments/vanilla_projectile_infinity");
	public static final ResourceLocation UNLOCKS_ENCHANTMENTS_VANILLA_SILK_TOUCH = SpectrumCommon.locate("unlocks/enchantments/vanilla_silk_touch");
	public static final ResourceLocation UNLOCKS_ENCHANTMENTS_VANILLA_TRIDENT_CHANNELING = SpectrumCommon.locate("unlocks/enchantments/vanilla_trident_channeling");
	public static final ResourceLocation UNLOCKS_ENCHANTMENTS_VOIDING_CRAFTING = SpectrumCommon.locate("unlocks/enchantments/voiding_crafting");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_ANY_PREENCHANTED_TOOL = SpectrumCommon.locate("unlocks/equipment/any_preenchanted_tool");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_BEDROCK_TOOLS = SpectrumCommon.locate("unlocks/equipment/bedrock_tools");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_DRACONIC_TWINSWORD = SpectrumCommon.locate("unlocks/equipment/draconic_twinsword");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_DRAGONRENDING_PICKAXE = SpectrumCommon.locate("unlocks/equipment/dragonrending_pickaxe");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_DREAMFLAYER = SpectrumCommon.locate("unlocks/equipment/dreamflayer");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_EARLY_ELYTRA = SpectrumCommon.locate("unlocks/equipment/early_elytra");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_GEMSTONE_ARMOR_CATEGORY = SpectrumCommon.locate("unlocks/equipment/gemstone_armor_category");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_KNOTTED_SWORD = SpectrumCommon.locate("unlocks/equipment/knotted_sword");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_LAGOON_ROD = SpectrumCommon.locate("unlocks/equipment/lagoon_rod");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_LUCKY_PICKAXE = SpectrumCommon.locate("unlocks/equipment/lucky_pickaxe");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_MOLTEN_ROD = SpectrumCommon.locate("unlocks/equipment/molten_rod");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_NECTAR_LANCE = SpectrumCommon.locate("unlocks/equipment/nectar_lance");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_NIGHTFALLS_BLADE = SpectrumCommon.locate("unlocks/equipment/nightfalls_blade");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_OBLIVION_PICKAXE = SpectrumCommon.locate("unlocks/equipment/oblivion_pickaxe");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_OMNI_ACCELERATOR = SpectrumCommon.locate("unlocks/equipment/omni_accelerator");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_RAZOR_FALCHION = SpectrumCommon.locate("unlocks/equipment/razor_falchion");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_RESONANT_PICKAXE = SpectrumCommon.locate("unlocks/equipment/resonant_pickaxe");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_SOOTHING_BOUQUET = SpectrumCommon.locate("unlocks/equipment/soothing_bouquet");
	public static final ResourceLocation UNLOCKS_EQUIPMENT_TENDER_PICKAXE = SpectrumCommon.locate("unlocks/equipment/tender_pickaxe");
	public static final ResourceLocation UNLOCKS_FILTERING = SpectrumCommon.locate("unlocks/filtering");
	public static final ResourceLocation UNLOCKS_FOOD_AZALEA_TEA = SpectrumCommon.locate("unlocks/food/azalea_tea");
	public static final ResourceLocation UNLOCKS_FOOD_BODACIOUS_BERRY_BAR = SpectrumCommon.locate("unlocks/food/bodacious_berry_bar");
	public static final ResourceLocation UNLOCKS_FOOD_CAMOMILLESQUE = SpectrumCommon.locate("unlocks/food/camomillesque");
	public static final ResourceLocation UNLOCKS_FOOD_CHEONG = SpectrumCommon.locate("unlocks/food/cheong");
	public static final ResourceLocation UNLOCKS_FOOD_DEMON_TEA = SpectrumCommon.locate("unlocks/food/demon_tea");
	public static final ResourceLocation UNLOCKS_FOOD_DEMON_TRIFLE = SpectrumCommon.locate("unlocks/food/demon_trifle");
	public static final ResourceLocation UNLOCKS_FOOD_DRAGONBONE_BROTH = SpectrumCommon.locate("unlocks/food/dragonbone_broth");
	public static final ResourceLocation UNLOCKS_FOOD_FISSURE_PLUM_TITRATION = SpectrumCommon.locate("unlocks/food/fissure_plum_titration");
	public static final ResourceLocation UNLOCKS_FOOD_FREIGEIST = SpectrumCommon.locate("unlocks/food/freigeist");
	public static final ResourceLocation UNLOCKS_FOOD_GATORWINE = SpectrumCommon.locate("unlocks/food/gatorwine");
	public static final ResourceLocation UNLOCKS_FOOD_GIN = SpectrumCommon.locate("unlocks/food/gin");
	public static final ResourceLocation UNLOCKS_FOOD_GLASS_PEACH_TITRATION = SpectrumCommon.locate("unlocks/food/glass_peach_titration");
	public static final ResourceLocation UNLOCKS_FOOD_GLISTERING_JELLY_TEA = SpectrumCommon.locate("unlocks/food/glistering_jelly_tea");
	public static final ResourceLocation UNLOCKS_FOOD_HONEY = SpectrumCommon.locate("unlocks/food/honey");
	public static final ResourceLocation UNLOCKS_FOOD_JADE_WINE = SpectrumCommon.locate("unlocks/food/jade_wine");
	public static final ResourceLocation UNLOCKS_FOOD_JARAMEL = SpectrumCommon.locate("unlocks/food/jaramel");
	public static final ResourceLocation UNLOCKS_FOOD_KARAK_CHAI = SpectrumCommon.locate("unlocks/food/karak_chai");
	public static final ResourceLocation UNLOCKS_FOOD_LUCKY_ROLL = SpectrumCommon.locate("unlocks/food/lucky_roll");
	public static final ResourceLocation UNLOCKS_FOOD_MERMAIDS_POPCORN = SpectrumCommon.locate("unlocks/food/mermaids_popcorn");
	public static final ResourceLocation UNLOCKS_FOOD_MINT_BEVERAGES = SpectrumCommon.locate("unlocks/food/mint_beverages");
	public static final ResourceLocation UNLOCKS_FOOD_MOONSHINE = SpectrumCommon.locate("unlocks/food/moonshine");
	public static final ResourceLocation UNLOCKS_FOOD_MYCEYLON_LIQUOR = SpectrumCommon.locate("unlocks/food/myceylon_liquor");
	public static final ResourceLocation UNLOCKS_FOOD_MYCEYLON_PASTRIES = SpectrumCommon.locate("unlocks/food/myceylon_pastries");
	public static final ResourceLocation UNLOCKS_FOOD_NECTARDEW_TITRATION = SpectrumCommon.locate("unlocks/food/nectardew_titration");
	public static final ResourceLocation UNLOCKS_FOOD_RABBIT_POISON = SpectrumCommon.locate("unlocks/food/rabbit_poison");
	public static final ResourceLocation UNLOCKS_FOOD_REPRISE = SpectrumCommon.locate("unlocks/food/reprise");
	public static final ResourceLocation UNLOCKS_FOOD_RESTORATION_TEA = SpectrumCommon.locate("unlocks/food/restoration_tea");
	public static final ResourceLocation UNLOCKS_FOOD_ROCK_CANDY = SpectrumCommon.locate("unlocks/food/rock_candy");
	public static final ResourceLocation UNLOCKS_FOOD_SAWBLADE_HOLLY_TITRATION = SpectrumCommon.locate("unlocks/food/sawblade_holly_titration");
	public static final ResourceLocation UNLOCKS_FOOD_SPIKED_MULLET_WINE = SpectrumCommon.locate("unlocks/food/spiked_mullet_wine");
	public static final ResourceLocation UNLOCKS_FOOD_STAR_CANDY = SpectrumCommon.locate("unlocks/food/star_candy");
	public static final ResourceLocation UNLOCKS_FOOD_SUSPICIOUS_BREW = SpectrumCommon.locate("unlocks/food/suspicious_brew");
	public static final ResourceLocation UNLOCKS_FOOD_TARTS = SpectrumCommon.locate("unlocks/food/tarts");
	public static final ResourceLocation UNLOCKS_FOOD_TRIFLES = SpectrumCommon.locate("unlocks/food/trifles");
	public static final ResourceLocation UNLOCKS_FOOD_TRIPLE_MEAT_POT_PIE = SpectrumCommon.locate("unlocks/food/triple_meat_pot_pie");
	public static final ResourceLocation UNLOCKS_FOOD_TRIPLE_MEAT_POT_STEW = SpectrumCommon.locate("unlocks/food/triple_meat_pot_stew");
	public static final ResourceLocation UNLOCKS_FOOD_VERDIGRIS_WINE = SpectrumCommon.locate("unlocks/food/verdigris_wine");
	public static final ResourceLocation UNLOCKS_GEMSTONE_CHIMES_AMETHYST_CHIME = SpectrumCommon.locate("unlocks/gemstone_chimes/amethyst_chime");
	public static final ResourceLocation UNLOCKS_GEMSTONE_CHIMES_ANY_CHIME = SpectrumCommon.locate("unlocks/gemstone_chimes/any_chime");
	public static final ResourceLocation UNLOCKS_GEMSTONE_CHIMES_CITRINE_CHIME = SpectrumCommon.locate("unlocks/gemstone_chimes/citrine_chime");
	public static final ResourceLocation UNLOCKS_GEMSTONE_CHIMES_MOONSTONE_CHIME = SpectrumCommon.locate("unlocks/gemstone_chimes/moonstone_chime");
	public static final ResourceLocation UNLOCKS_GEMSTONE_CHIMES_ONYX_CHIME = SpectrumCommon.locate("unlocks/gemstone_chimes/onyx_chime");
	public static final ResourceLocation UNLOCKS_GEMSTONE_CHIMES_TOPAZ_CHIME = SpectrumCommon.locate("unlocks/gemstone_chimes/topaz_chime");
	public static final ResourceLocation UNLOCKS_GEMSTONE_LIGHTS_AMETHYST = SpectrumCommon.locate("unlocks/gemstone_lights/amethyst");
	public static final ResourceLocation UNLOCKS_GEMSTONE_LIGHTS_ANY = SpectrumCommon.locate("unlocks/gemstone_lights/any");
	public static final ResourceLocation UNLOCKS_GEMSTONE_LIGHTS_CITRINE = SpectrumCommon.locate("unlocks/gemstone_lights/citrine");
	public static final ResourceLocation UNLOCKS_GEMSTONE_LIGHTS_MOONSTONE = SpectrumCommon.locate("unlocks/gemstone_lights/moonstone");
	public static final ResourceLocation UNLOCKS_GEMSTONE_LIGHTS_ONYX = SpectrumCommon.locate("unlocks/gemstone_lights/onyx");
	public static final ResourceLocation UNLOCKS_GEMSTONE_LIGHTS_TOPAZ = SpectrumCommon.locate("unlocks/gemstone_lights/topaz");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/any_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_BLACK_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/black_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_BLUE_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/blue_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_BROWN_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/brown_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_CYAN_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/cyan_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_GRAY_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/gray_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_GREEN_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/green_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_LIGHT_BLUE_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/light_blue_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_LIGHT_GRAY_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/light_gray_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_LIME_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/lime_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_MAGENTA_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/magenta_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_ORANGE_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/orange_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_PINK_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/pink_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_PURPLE_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/purple_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_RED_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/red_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_WHITE_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/white_glowblock");
	public static final ResourceLocation UNLOCKS_GLOWBLOCKS_YELLOW_GLOWBLOCK = SpectrumCommon.locate("unlocks/glowblocks/yellow_glowblock");
	public static final ResourceLocation UNLOCKS_HEAD_FUSION_BASIC_RECIPES = SpectrumCommon.locate("unlocks/head_fusion/basic_recipes");
	public static final ResourceLocation UNLOCKS_HEAD_FUSION_FROSTBITE_RECIPES = SpectrumCommon.locate("unlocks/head_fusion/frostbite_recipes");
	public static final ResourceLocation UNLOCKS_HEAD_FUSION_INCANDESCENT_RECIPES = SpectrumCommon.locate("unlocks/head_fusion/incandescent_recipes");
	public static final ResourceLocation UNLOCKS_HEAD_FUSION_NIGHTDEW_RECIPES = SpectrumCommon.locate("unlocks/head_fusion/nightdew_recipes");
	public static final ResourceLocation UNLOCKS_HEAD_FUSION_STORM_STONE_RECIPES = SpectrumCommon.locate("unlocks/head_fusion/storm_stone_recipes");
	public static final ResourceLocation UNLOCKS_ITEMS_ARCHITECTS_STAFF = SpectrumCommon.locate("unlocks/items/architects_staff");
	public static final ResourceLocation UNLOCKS_ITEMS_ARTISANS_ATLAS = SpectrumCommon.locate("unlocks/items/artisans_atlas");
	public static final ResourceLocation UNLOCKS_ITEMS_BAG_OF_HOLDING = SpectrumCommon.locate("unlocks/items/bag_of_holding");
	public static final ResourceLocation UNLOCKS_ITEMS_BASIC_INK_STORAGE_ITEMS = SpectrumCommon.locate("unlocks/items/basic_ink_storage_items");
	public static final ResourceLocation UNLOCKS_ITEMS_BOTTLE_OF_DECAY_AWAY = SpectrumCommon.locate("unlocks/items/bottle_of_decay_away");
	public static final ResourceLocation UNLOCKS_ITEMS_BOTTLE_OF_FADING_ESSENCE = SpectrumCommon.locate("unlocks/items/bottle_of_fading_essence");
	public static final ResourceLocation UNLOCKS_ITEMS_BOTTLE_OF_FAILING_ESSENCE = SpectrumCommon.locate("unlocks/items/bottle_of_failing_essence");
	public static final ResourceLocation UNLOCKS_ITEMS_BOTTOMLESS_BUNDLE = SpectrumCommon.locate("unlocks/items/bottomless_bundle");
	public static final ResourceLocation UNLOCKS_ITEMS_CELESTIAL_POCKETWATCH = SpectrumCommon.locate("unlocks/items/celestial_pocketwatch");
	public static final ResourceLocation UNLOCKS_ITEMS_CONSTRUCTORS_STAFF = SpectrumCommon.locate("unlocks/items/constructors_staff");
	public static final ResourceLocation UNLOCKS_ITEMS_CRAFTING_TABLET = SpectrumCommon.locate("unlocks/items/crafting_tablet");
	public static final ResourceLocation UNLOCKS_ITEMS_CRESCENT_CLOCK = SpectrumCommon.locate("unlocks/items/crescent_clock");
	public static final ResourceLocation UNLOCKS_ITEMS_DRAGON_BREATH = SpectrumCommon.locate("unlocks/items/dragon_breath");
	public static final ResourceLocation UNLOCKS_ITEMS_ENCHANTMENT_CANVAS = SpectrumCommon.locate("unlocks/items/enchantment_canvas");
	public static final ResourceLocation UNLOCKS_ITEMS_ENDER_SPLICE = SpectrumCommon.locate("unlocks/items/ender_splice");
	public static final ResourceLocation UNLOCKS_ITEMS_EVERPROMISE_RIBBON_GUIDEBOOK = SpectrumCommon.locate("unlocks/items/everpromise_ribbon_guidebook");
	public static final ResourceLocation UNLOCKS_ITEMS_EVERPROMISE_RIBBON_RECIPE = SpectrumCommon.locate("unlocks/items/everpromise_ribbon_recipe");
	public static final ResourceLocation UNLOCKS_ITEMS_EXPERIENCE_BOTTLE = SpectrumCommon.locate("unlocks/items/experience_bottle");
	public static final ResourceLocation UNLOCKS_ITEMS_HEART_OF_THE_SEA = SpectrumCommon.locate("unlocks/items/heart_of_the_sea");
	public static final ResourceLocation UNLOCKS_ITEMS_HEAVY_CORE = SpectrumCommon.locate("unlocks/items/heavy_core");
	public static final ResourceLocation UNLOCKS_ITEMS_INCANDESCENT_AMALGAM = SpectrumCommon.locate("unlocks/items/incandescent_amalgam");
	public static final ResourceLocation UNLOCKS_ITEMS_INCANDESCENT_AMALGAM_DOOM = SpectrumCommon.locate("unlocks/items/incandescent_amalgam_doom");
	public static final ResourceLocation UNLOCKS_ITEMS_INK_ASSORTMENT = SpectrumCommon.locate("unlocks/items/ink_assortment");
	public static final ResourceLocation UNLOCKS_ITEMS_KNOWLEDGE_GEM = SpectrumCommon.locate("unlocks/items/knowledge_gem");
	public static final ResourceLocation UNLOCKS_ITEMS_NIGHT_SALTS = SpectrumCommon.locate("unlocks/items/night_salts");
	public static final ResourceLocation UNLOCKS_ITEMS_PERTURBED_EYE = SpectrumCommon.locate("unlocks/items/perturbed_eye");
	public static final ResourceLocation UNLOCKS_ITEMS_PHANTOM_FRAMES = SpectrumCommon.locate("unlocks/items/phantom_frames");
	public static final ResourceLocation UNLOCKS_ITEMS_PIPE_BOMB = SpectrumCommon.locate("unlocks/items/pipe_bomb");
	public static final ResourceLocation UNLOCKS_ITEMS_RADIANCE_STAFF = SpectrumCommon.locate("unlocks/items/radiance_staff");
	public static final ResourceLocation UNLOCKS_ITEMS_STAFF_OF_REMEMBRANCE = SpectrumCommon.locate("unlocks/items/staff_of_remembrance");
	public static final ResourceLocation UNLOCKS_MALACHITE_FEROCIOUS_GLASS_CREST_BIDENT = SpectrumCommon.locate("unlocks/malachite/ferocious_glass_crest_bident");
	public static final ResourceLocation UNLOCKS_MALACHITE_FRACTAL_GLASS_CREST_BIDENT = SpectrumCommon.locate("unlocks/malachite/fractal_glass_crest_bident");
	public static final ResourceLocation UNLOCKS_MALACHITE_GLASS_ARROWS = SpectrumCommon.locate("unlocks/malachite/glass_arrows");
	public static final ResourceLocation UNLOCKS_MALACHITE_GLASS_CREST_CROSSBOW = SpectrumCommon.locate("unlocks/malachite/glass_crest_crossbow");
	public static final ResourceLocation UNLOCKS_MALACHITE_GLASS_CREST_TOOLS = SpectrumCommon.locate("unlocks/malachite/glass_crest_tools");
	public static final ResourceLocation UNLOCKS_MALACHITE_GLASS_CREST_ULTRA_GREATSWORD = SpectrumCommon.locate("unlocks/malachite/glass_crest_ultra_greatsword");
	public static final ResourceLocation UNLOCKS_MALACHITE_GLASS_CREST_WORKSTAFF = SpectrumCommon.locate("unlocks/malachite/glass_crest_workstaff");
	public static final ResourceLocation UNLOCKS_MALACHITE_MALACHITE_TOOLS = SpectrumCommon.locate("unlocks/malachite/malachite_tools");
	public static final ResourceLocation UNLOCKS_MEMORY_TO_HEAD = SpectrumCommon.locate("unlocks/memory_to_head");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_BASE = SpectrumCommon.locate("unlocks/pastel_network/base");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_BASE_REFINED = SpectrumCommon.locate("unlocks/pastel_network/base_refined");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_FLUID = SpectrumCommon.locate("unlocks/pastel_network/fluid");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_FLUID_REFINED = SpectrumCommon.locate("unlocks/pastel_network/fluid_refined");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_INK = SpectrumCommon.locate("unlocks/pastel_network/ink");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_INK_REFINED = SpectrumCommon.locate("unlocks/pastel_network/ink_refined");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_ITEM = SpectrumCommon.locate("unlocks/pastel_network/item");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_ITEM_REFINED = SpectrumCommon.locate("unlocks/pastel_network/item_refined");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_OMNI = SpectrumCommon.locate("unlocks/pastel_network/omni");
	public static final ResourceLocation UNLOCKS_PASTEL_NETWORK_OMNI_REFINED = SpectrumCommon.locate("unlocks/pastel_network/omni_refined");
	public static final ResourceLocation UNLOCKS_POTIONS_BAD_OMEN = SpectrumCommon.locate("unlocks/potions/bad_omen");
	public static final ResourceLocation UNLOCKS_POTIONS_CALMING = SpectrumCommon.locate("unlocks/potions/calming");
	public static final ResourceLocation UNLOCKS_POTIONS_ETERNAL_SLUMBER = SpectrumCommon.locate("unlocks/potions/eternal_slumber");
	public static final ResourceLocation UNLOCKS_POTIONS_FATAL_SLUMBER = SpectrumCommon.locate("unlocks/potions/fatal_slumber");
	public static final ResourceLocation UNLOCKS_POTIONS_SOMNOLENCE = SpectrumCommon.locate("unlocks/potions/somnolence");
	public static final ResourceLocation UNLOCKS_PYLONS_AMETHYST_PYLON = SpectrumCommon.locate("unlocks/pylons/amethyst_pylon");
	public static final ResourceLocation UNLOCKS_PYLONS_ANY_PYLON = SpectrumCommon.locate("unlocks/pylons/any_pylon");
	public static final ResourceLocation UNLOCKS_PYLONS_CITRINE_PYLON = SpectrumCommon.locate("unlocks/pylons/citrine_pylon");
	public static final ResourceLocation UNLOCKS_PYLONS_MOONSTONE_PYLON = SpectrumCommon.locate("unlocks/pylons/moonstone_pylon");
	public static final ResourceLocation UNLOCKS_PYLONS_ONYX_PYLON = SpectrumCommon.locate("unlocks/pylons/onyx_pylon");
	public static final ResourceLocation UNLOCKS_PYLONS_TOPAZ_PYLON = SpectrumCommon.locate("unlocks/pylons/topaz_pylon");
	public static final ResourceLocation UNLOCKS_REAGENTS_AETHER_VESTIGES = SpectrumCommon.locate("unlocks/reagents/aether_vestiges");
	public static final ResourceLocation UNLOCKS_REAGENTS_AMETHYST_POWDER = SpectrumCommon.locate("unlocks/reagents/amethyst_powder");
	public static final ResourceLocation UNLOCKS_REAGENTS_ASH_FLAKES = SpectrumCommon.locate("unlocks/reagents/ash_flakes");
	public static final ResourceLocation UNLOCKS_REAGENTS_BEDROCK_DUST = SpectrumCommon.locate("unlocks/reagents/bedrock_dust");
	public static final ResourceLocation UNLOCKS_REAGENTS_BISMUTH_FLAKE = SpectrumCommon.locate("unlocks/reagents/bismuth_flake");
	public static final ResourceLocation UNLOCKS_REAGENTS_BONE_ASH = SpectrumCommon.locate("unlocks/reagents/bone_ash");
	public static final ResourceLocation UNLOCKS_REAGENTS_CITRINE_POWDER = SpectrumCommon.locate("unlocks/reagents/citrine_powder");
	public static final ResourceLocation UNLOCKS_REAGENTS_ECHO_SHARD = SpectrumCommon.locate("unlocks/reagents/echo_shard");
	public static final ResourceLocation UNLOCKS_REAGENTS_FERMENTED_SPIDER_EYE = SpectrumCommon.locate("unlocks/reagents/fermented_spider_eye");
	public static final ResourceLocation UNLOCKS_REAGENTS_FISSURE_PLUM = SpectrumCommon.locate("unlocks/reagents/fissure_plum");
	public static final ResourceLocation UNLOCKS_REAGENTS_FOUR_LEAF_CLOVER = SpectrumCommon.locate("unlocks/reagents/four_leaf_clover");
	public static final ResourceLocation UNLOCKS_REAGENTS_JADEITE_PETALS = SpectrumCommon.locate("unlocks/reagents/jadeite_petals");
	public static final ResourceLocation UNLOCKS_REAGENTS_LAPIS_LAZULI = SpectrumCommon.locate("unlocks/reagents/lapis_lazuli");
	public static final ResourceLocation UNLOCKS_REAGENTS_MIDNIGHT_CHIP = SpectrumCommon.locate("unlocks/reagents/midnight_chip");
	public static final ResourceLocation UNLOCKS_REAGENTS_MOONSTONE_POWDER = SpectrumCommon.locate("unlocks/reagents/moonstone_powder");
	public static final ResourceLocation UNLOCKS_REAGENTS_MOONSTRUCK_NECTAR = SpectrumCommon.locate("unlocks/reagents/moonstruck_nectar");
	public static final ResourceLocation UNLOCKS_REAGENTS_NECTARDEW_BURGEON = SpectrumCommon.locate("unlocks/reagents/nectardew_burgeon");
	public static final ResourceLocation UNLOCKS_REAGENTS_NEOLITH = SpectrumCommon.locate("unlocks/reagents/neolith");
	public static final ResourceLocation UNLOCKS_REAGENTS_NIGHTDEW_SPROUT = SpectrumCommon.locate("unlocks/reagents/nightdew_sprout");
	public static final ResourceLocation UNLOCKS_REAGENTS_ONYX_POWDER = SpectrumCommon.locate("unlocks/reagents/onyx_powder");
	public static final ResourceLocation UNLOCKS_REAGENTS_PALTAERIA_FRAGMENTS = SpectrumCommon.locate("unlocks/reagents/paltaeria_fragments");
	public static final ResourceLocation UNLOCKS_REAGENTS_PRICKLY_BAYLEAF = SpectrumCommon.locate("unlocks/reagents/prickly_bayleaf");
	public static final ResourceLocation UNLOCKS_REAGENTS_PURE_RESOURCES = SpectrumCommon.locate("unlocks/reagents/pure_resources");
	public static final ResourceLocation UNLOCKS_REAGENTS_QUITOXIC_POWDER = SpectrumCommon.locate("unlocks/reagents/quitoxic_powder");
	public static final ResourceLocation UNLOCKS_REAGENTS_RAW_AZURITE = SpectrumCommon.locate("unlocks/reagents/raw_azurite");
	public static final ResourceLocation UNLOCKS_REAGENTS_RAW_BLOODSTONE = SpectrumCommon.locate("unlocks/reagents/raw_bloodstone");
	public static final ResourceLocation UNLOCKS_REAGENTS_RAW_MALACHITE = SpectrumCommon.locate("unlocks/reagents/raw_malachite");
	public static final ResourceLocation UNLOCKS_REAGENTS_SHIMMERSTONE_GEM = SpectrumCommon.locate("unlocks/reagents/shimmerstone_gem");
	public static final ResourceLocation UNLOCKS_REAGENTS_STAR_FRAGMENT = SpectrumCommon.locate("unlocks/reagents/star_fragment");
	public static final ResourceLocation UNLOCKS_REAGENTS_STARDUST = SpectrumCommon.locate("unlocks/reagents/stardust");
	public static final ResourceLocation UNLOCKS_REAGENTS_STORM_STONE = SpectrumCommon.locate("unlocks/reagents/storm_stone");
	public static final ResourceLocation UNLOCKS_REAGENTS_STRATINE_FRAGMENTS = SpectrumCommon.locate("unlocks/reagents/stratine_fragments");
	public static final ResourceLocation UNLOCKS_REAGENTS_TOPAZ_POWDER = SpectrumCommon.locate("unlocks/reagents/topaz_powder");
	public static final ResourceLocation UNLOCKS_REAGENTS_VEGETAL = SpectrumCommon.locate("unlocks/reagents/vegetal");
	public static final ResourceLocation UNLOCKS_REDSTONE_BLOCK_BREAKER = SpectrumCommon.locate("unlocks/redstone/block_breaker");
	public static final ResourceLocation UNLOCKS_REDSTONE_BLOCK_DETECTOR = SpectrumCommon.locate("unlocks/redstone/block_detector");
	public static final ResourceLocation UNLOCKS_REDSTONE_BLOCK_PLACER = SpectrumCommon.locate("unlocks/redstone/block_placer");
	public static final ResourceLocation UNLOCKS_REDSTONE_CREATURE_DETECTOR = SpectrumCommon.locate("unlocks/redstone/creature_detector");
	public static final ResourceLocation UNLOCKS_REDSTONE_ITEM_DETECTOR = SpectrumCommon.locate("unlocks/redstone/item_detector");
	public static final ResourceLocation UNLOCKS_REDSTONE_LIGHT_LEVEL_DETECTOR = SpectrumCommon.locate("unlocks/redstone/light_level_detector");
	public static final ResourceLocation UNLOCKS_REDSTONE_PLAYER_DETECTOR = SpectrumCommon.locate("unlocks/redstone/player_detector");
	public static final ResourceLocation UNLOCKS_REDSTONE_REDSTONE_CALCULATOR = SpectrumCommon.locate("unlocks/redstone/redstone_calculator");
	public static final ResourceLocation UNLOCKS_REDSTONE_REDSTONE_SAND = SpectrumCommon.locate("unlocks/redstone/redstone_sand");
	public static final ResourceLocation UNLOCKS_REDSTONE_REDSTONE_TIMER = SpectrumCommon.locate("unlocks/redstone/redstone_timer");
	public static final ResourceLocation UNLOCKS_REDSTONE_WEATHER_DETECTOR = SpectrumCommon.locate("unlocks/redstone/weather_detector");
	public static final ResourceLocation UNLOCKS_RESOURCES_FERTILIZER = SpectrumCommon.locate("unlocks/resources/fertilizer");
	public static final ResourceLocation UNLOCKS_RESOURCES_NETHERITE_INGOT = SpectrumCommon.locate("unlocks/resources/netherite_ingot");
	public static final ResourceLocation UNLOCKS_RESOURCES_PURE_AZURITE = SpectrumCommon.locate("unlocks/resources/pure_azurite");
	public static final ResourceLocation UNLOCKS_RESOURCES_RABBIT_HIDE = SpectrumCommon.locate("unlocks/resources/rabbit_hide");
	public static final ResourceLocation UNLOCKS_RESOURCES_SPECTRAL_SHARD = SpectrumCommon.locate("unlocks/resources/spectral_shard");
	public static final ResourceLocation UNLOCKS_TRINKETS_ANY_AZURE_DIKE_EQUIPMENT = SpectrumCommon.locate("unlocks/trinkets/any_azure_dike_equipment");
	public static final ResourceLocation UNLOCKS_TRINKETS_ANY_BASE_TRINKET = SpectrumCommon.locate("unlocks/trinkets/any_base_trinket");
	public static final ResourceLocation UNLOCKS_TRINKETS_ARTISTS_PALETTE = SpectrumCommon.locate("unlocks/trinkets/artists_palette");
	public static final ResourceLocation UNLOCKS_TRINKETS_ASHEN_CIRCLET = SpectrumCommon.locate("unlocks/trinkets/ashen_circlet");
	public static final ResourceLocation UNLOCKS_TRINKETS_CIRCLET_OF_ARROGANCE = SpectrumCommon.locate("unlocks/trinkets/circlet_of_arrogance");
	public static final ResourceLocation UNLOCKS_TRINKETS_COTTON_CLOUD_BOOTS = SpectrumCommon.locate("unlocks/trinkets/cotton_cloud_boots");
	public static final ResourceLocation UNLOCKS_TRINKETS_FANCIFUL_BELT = SpectrumCommon.locate("unlocks/trinkets/fanciful_belt");
	public static final ResourceLocation UNLOCKS_TRINKETS_FANCIFUL_BISMUTH_RING = SpectrumCommon.locate("unlocks/trinkets/fanciful_bismuth_ring");
	public static final ResourceLocation UNLOCKS_TRINKETS_FANCIFUL_CIRCLET = SpectrumCommon.locate("unlocks/trinkets/fanciful_circlet");
	public static final ResourceLocation UNLOCKS_TRINKETS_FANCIFUL_GLOVES = SpectrumCommon.locate("unlocks/trinkets/fanciful_gloves");
	public static final ResourceLocation UNLOCKS_TRINKETS_FANCIFUL_PENDANT = SpectrumCommon.locate("unlocks/trinkets/fanciful_pendant");
	public static final ResourceLocation UNLOCKS_TRINKETS_FANCIFUL_TUFF_RING = SpectrumCommon.locate("unlocks/trinkets/fanciful_tuff_ring");
	public static final ResourceLocation UNLOCKS_TRINKETS_GLEAMING_PIN = SpectrumCommon.locate("unlocks/trinkets/gleaming_pin");
	public static final ResourceLocation UNLOCKS_TRINKETS_GLOVES_OF_DAWNS_GRASP = SpectrumCommon.locate("unlocks/trinkets/gloves_of_dawns_grasp");
	public static final ResourceLocation UNLOCKS_TRINKETS_GLOW_VISION_GOGGLES = SpectrumCommon.locate("unlocks/trinkets/glow_vision_goggles");
	public static final ResourceLocation UNLOCKS_TRINKETS_HEARTSINGERS_REWARD = SpectrumCommon.locate("unlocks/trinkets/heartsingers_reward");
	public static final ResourceLocation UNLOCKS_TRINKETS_JEOPARDANT = SpectrumCommon.locate("unlocks/trinkets/jeopardant");
	public static final ResourceLocation UNLOCKS_TRINKETS_LAURELS_OF_SERENITY = SpectrumCommon.locate("unlocks/trinkets/laurels_of_serenity");
	public static final ResourceLocation UNLOCKS_TRINKETS_NEAT_RING = SpectrumCommon.locate("unlocks/trinkets/neat_ring");
	public static final ResourceLocation UNLOCKS_TRINKETS_PIGMENT_PALETTE = SpectrumCommon.locate("unlocks/trinkets/pigment_palette");
	public static final ResourceLocation UNLOCKS_TRINKETS_RADIANCE_PIN = SpectrumCommon.locate("unlocks/trinkets/radiance_pin");
	public static final ResourceLocation UNLOCKS_TRINKETS_RING_OF_AERIAL_GRACE = SpectrumCommon.locate("unlocks/trinkets/ring_of_aerial_grace");
	public static final ResourceLocation UNLOCKS_TRINKETS_RING_OF_DENSER_STEPS = SpectrumCommon.locate("unlocks/trinkets/ring_of_denser_steps");
	public static final ResourceLocation UNLOCKS_TRINKETS_RING_OF_PURSUIT = SpectrumCommon.locate("unlocks/trinkets/ring_of_pursuit");
	public static final ResourceLocation UNLOCKS_TRINKETS_SEVEN_LEAGUE_BOOTS = SpectrumCommon.locate("unlocks/trinkets/seven_league_boots");
	public static final ResourceLocation UNLOCKS_TRINKETS_TAKE_OFF_BELT = SpectrumCommon.locate("unlocks/trinkets/take_off_belt");
	public static final ResourceLocation UNLOCKS_TRINKETS_TOTEM_PENDANT = SpectrumCommon.locate("unlocks/trinkets/totem_pendant");
	public static final ResourceLocation UNLOCKS_TRINKETS_WEEPING_CIRCLET = SpectrumCommon.locate("unlocks/trinkets/weeping_circlet");
	public static final ResourceLocation UNLOCKS_TRINKETS_WHISPY_CIRCLET = SpectrumCommon.locate("unlocks/trinkets/whispy_circlet");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY = SpectrumCommon.locate("unlocks/upgrades/upgrade_efficiency");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY2 = SpectrumCommon.locate("unlocks/upgrades/upgrade_efficiency2");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE = SpectrumCommon.locate("unlocks/upgrades/upgrade_experience");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE2 = SpectrumCommon.locate("unlocks/upgrades/upgrade_experience2");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_SPEED = SpectrumCommon.locate("unlocks/upgrades/upgrade_speed");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_SPEED2 = SpectrumCommon.locate("unlocks/upgrades/upgrade_speed2");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_SPEED3 = SpectrumCommon.locate("unlocks/upgrades/upgrade_speed3");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_YIELD = SpectrumCommon.locate("unlocks/upgrades/upgrade_yield");
	public static final ResourceLocation UNLOCKS_UPGRADES_UPGRADE_YIELD2 = SpectrumCommon.locate("unlocks/upgrades/upgrade_yield2");
	public static final ResourceLocation UNLOCKS_WEATHER_CLEAR = SpectrumCommon.locate("unlocks/weather/clear");
	public static final ResourceLocation UNLOCKS_WEATHER_RAIN = SpectrumCommon.locate("unlocks/weather/rain");
	public static final ResourceLocation UNLOCKS_WEATHER_THUNDER = SpectrumCommon.locate("unlocks/weather/thunder");

	public static ResourceLocation hiddenCollectPigment(String color) {
		return switch (color) {
			case "black" -> HIDDEN_COLLECT_PIGMENT_BLACK;
			case "blue" -> HIDDEN_COLLECT_PIGMENT_BLUE;
			case "brown" -> HIDDEN_COLLECT_PIGMENT_BROWN;
			case "cyan" -> HIDDEN_COLLECT_PIGMENT_CYAN;
			case "gray" -> HIDDEN_COLLECT_PIGMENT_GRAY;
			case "green" -> HIDDEN_COLLECT_PIGMENT_GREEN;
			case "light_blue" -> HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE;
			case "light_gray" -> HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY;
			case "lime" -> HIDDEN_COLLECT_PIGMENT_LIME;
			case "magenta" -> HIDDEN_COLLECT_PIGMENT_MAGENTA;
			case "orange" -> HIDDEN_COLLECT_PIGMENT_ORANGE;
			case "pink" -> HIDDEN_COLLECT_PIGMENT_PINK;
			case "purple" -> HIDDEN_COLLECT_PIGMENT_PURPLE;
			case "red" -> HIDDEN_COLLECT_PIGMENT_RED;
			case "white" -> HIDDEN_COLLECT_PIGMENT_WHITE;
			case "yellow" -> HIDDEN_COLLECT_PIGMENT_YELLOW;
			default -> throw new IllegalArgumentException("Unknown pigment color: " + color);
		};
	}

	public static List<ResourceLocation> all() {
		return List.of(
			ASCEND_KINDLING,
			BREAK_CRACKED_DRAGONBONE,
			ROOT_BREAK_GEMSTONE_ORE,
			ROOT_BREW_POTION_IN_POTION_WORKSHOP,
			BUILD_BASIC_PEDESTAL_STRUCTURE,
			ROOT_BUILD_FUSION_SHRINE,
			ROOT_CATCH_SHOOTING_STAR,
			ROOT_COLLECT_ALL_BASIC_PIGMENTS,
			COLLECT_ALL_BASIC_PIGMENTS_BESIDES_BROWN,
			ROOT_COLLECT_ALL_BASIC_SHARDS,
			ROOT_COLLECT_ALL_SHOOTING_STAR_VARIANTS,
			ROOT_COLLECT_AMARANTH,
			ROOT_COLLECT_AMARANTH_BUSHEL,
			ROOT_COLLECT_ANY_BASIC_SHARD,
			ROOT_COLLECT_FOUR_LEAF_CLOVER,
			ROOT_COLLECT_GEMSTONE_POWDER,
			ROOT_COLLECT_MERMAIDS_GEM,
			ROOT_COLLECT_NIGHTDEW,
			ROOT_COLLECT_PIGMENT,
			ROOT_COLLECT_QUITOXIC_REEDS,
			ROOT_COLLECT_RADIATING_ENDER,
			COLLECT_SHIMMERSTONE,
			ROOT_COLLECT_STAR_FRAGMENT,
			ROOT_COLLECT_VEGETAL,
			ROOT_COLOR_GRASS,
			ROOT_CONSUME_ALL_STAR_CANDY_VARIANTS,
			CRAFT_BOTTLE_OF_FADING,
			ROOT_CRAFT_CMY_PEDESTAL,
			ROOT_CRAFT_COLORED_SAPLING,
			ROOT_CRAFT_MAGNIFICENT_STAR_CANDY,
			ROOT_CRAFT_ONYX_PEDESTAL,
			ROOT_CRAFT_SALTED_JARAMEL_TRIFLE_OR_TART,
			ROOT_CRAFT_STAR_CANDY_VARIANT,
			ROOT_CRAFT_SUGARY_STAR_CANDY,
			ROOT_CRAFT_USING_PEDESTAL,
			CREATE_ONYX,
			ROOT_DARK_RADIANCE_STAFF,
			ROOT_DRINK_TEA_WITH_SCONE,
			ROOT_EAT_EACH_PASTRY,
			ROOT_ENTER_COLOR_MIXING_CONSERVATORY_REMNANT,
			ROOT_ENTER_CONSERVATORY_REMNANT,
			ROOT_ENTER_DIKE_GATE_CONSERVATORY_REMNANT,
			ROOT_ENTER_ENDER_GLASS,
			ROOT_ENTER_WIRELESS_REDSTONE_CONSERVATORY_REMNANT,
			ROOT_FAIL_TO_GLITCH_INTO_CONSERVATORY_REMNANT,
			ROOT_FAIL_TO_TAKE_ITEM_OUT_OF_PEDESTAL,
			ROOT_FILL_BOTTOMLESS_BUNDLE,
			ROOT_FILL_BOTTOMLESS_BUNDLE_FOR_REAL_THIS_TIME,
			ROOT_FISH_AN_ENTITY,
			ROOT_FISH_IN_LAVA,
			ROOT_GET_HIT_WHILE_WEARING_FULL_SUIT_OF_GEMSTONE_ARMOR,
			ROOT_GET_KILLED_WHILE_OUT_OF_CONSERVATORY_BOUNDS,
			ROOT_GIFT_OR_OPEN_PRESENT,
			ROOT_GROW_BLOODSTONE_IN_CRYSTALLARIEUM,
			ROOT_HOOK_ENTITY_WITH_MOLTEN_ROD,
			PLACE_FORGOTTEN_MEMORY,
			ROOT_PLACE_INCANDESCENT_AMALGAM,
			ROOT_PLACE_MOONSTONE_IN_CONSERVATORY_REMNANT,
			PLACED_PEDESTAL,
			PLUCK_RESPLENDENT_FEATHER,
			ROOT_REMEMBER_KINDLING,
			ROOT_REVIVE_DEAD_BUSH,
			ROOT_SOLVE_COLOR_MIXING_CONSERVATORY_REMNANT,
			ROOT_SOLVE_DIKE_GATE_CONSERVATORY_REMNANT,
			ROOT_SOLVE_WIRELESS_REDSTONE_CONSERVATORY_REMNANT,
			ROOT_SPECTRUM,
			ROOT_START_CRAFTING_TIME_CONSUMING_PEDESTAL_RECIPE,
			ROOT_SURVIVE_DRINKING_INCANDESCENT_AMALGAM,
			ROOT_TAP_AGED_AIR,
			ROOT_TAP_MERMAIDS_JAM,
			ROOT_TAP_POISONOUS_VODKA,
			ROOT_TAP_PURE_ALCOHOL,
			ROOT_TAP_SUSPICIOUS_BREW,
			ROOT_TAP_TITRATION_BARREL,
			ROOT_USE_GLISTERING_MELON_SEEDS,
			ROOT_USE_OBLIVION_PICKAXE_WITH_EFFICIENCY,
			ENDGAME_FIND_FORSAKEN_CATHEDRAL,
			ENDGAME_FINISH_PROGRESSION,
			ENDGAME_OPEN_MYSTERIOUS_COMPASS,
			ENDGAME,
			HIDDEN_BREAK_BLACK_MATERIA,
			HIDDEN_BREAK_NIGHTDEW_VINE,
			HIDDEN_BUILD_ANY_COMPLEX_STRUCTURE,
			HIDDEN_COLLECT_ALL_CRYSTAL_FLOWERS,
			HIDDEN_COLLECT_ALL_JADE_VINE_PRODUCTS,
			HIDDEN_COLLECT_ALL_REFINED_RGB_RESOURCES,
			HIDDEN_COLLECT_ALOE,
			HIDDEN_COLLECT_ANY_CRYSTALLIZED_BLOCK,
			HIDDEN_COLLECT_ASH,
			HIDDEN_COLLECT_BASAL_MARBLE,
			HIDDEN_COLLECT_BLACKSLAG,
			HIDDEN_COLLECT_BLAZING_CRYSTAL,
			HIDDEN_COLLECT_CLOVER,
			HIDDEN_COLLECT_COOKBOOKS_BREWERS_HANDBOOK,
			HIDDEN_COLLECT_COOKBOOKS_IMBRIFER_COOKBOOK,
			HIDDEN_COLLECT_COOKBOOKS_IMPERIAL_COOKBOOK,
			HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_1,
			HIDDEN_COLLECT_COOKBOOKS_MELOCHITES_COOKBOOK_VOL_2,
			HIDDEN_COLLECT_COOKBOOKS_POISONERS_HANDBOOK,
			HIDDEN_COLLECT_CRAWFISH,
			HIDDEN_COLLECT_DRAGONBONE_CHUNK,
			HIDDEN_COLLECT_DRAGONJAG,
			HIDDEN_COLLECT_ENCHANTED_STAR_CANDY,
			HIDDEN_COLLECT_EVERY_PURE_CMY_RESOURCE,
			HIDDEN_COLLECT_FISSURE_PLUM,
			HIDDEN_COLLECT_FROSTBITE_CRYSTAL,
			HIDDEN_COLLECT_FROSTBITE_RESOURCE,
			HIDDEN_COLLECT_GILDED_BOOK,
			HIDDEN_COLLECT_GLASS_PEACH,
			COLLECT_HIBERNATING_JADE_VINE_BULB,
			HIDDEN_COLLECT_INCANDESCENT_RESOURCE,
			HIDDEN_COLLECT_JADEITE,
			HIDDEN_COLLECT_KOI,
			HIDDEN_COLLECT_MILKY_RESIN,
			COLLECT_NECTARDEW,
			HIDDEN_COLLECT_PALTAERIA_GEM,
			HIDDEN_COLLECT_PIGMENT_BLACK,
			HIDDEN_COLLECT_PIGMENT_BLUE,
			HIDDEN_COLLECT_PIGMENT_BROWN,
			HIDDEN_COLLECT_PIGMENT_CYAN,
			HIDDEN_COLLECT_PIGMENT_GRAY,
			HIDDEN_COLLECT_PIGMENT_GREEN,
			HIDDEN_COLLECT_PIGMENT_LIGHT_BLUE,
			HIDDEN_COLLECT_PIGMENT_LIGHT_GRAY,
			HIDDEN_COLLECT_PIGMENT_LIME,
			HIDDEN_COLLECT_PIGMENT_MAGENTA,
			HIDDEN_COLLECT_PIGMENT_ORANGE,
			HIDDEN_COLLECT_PIGMENT_PINK,
			HIDDEN_COLLECT_PIGMENT_PURPLE,
			HIDDEN_COLLECT_PIGMENT_RED,
			HIDDEN_COLLECT_PIGMENT_WHITE,
			HIDDEN_COLLECT_PIGMENT_YELLOW,
			HIDDEN_COLLECT_PRIMORDIAL_TORCH,
			HIDDEN_COLLECT_PRISM_SCALE,
			HIDDEN_COLLECT_PYRITE,
			HIDDEN_COLLECT_RAW_BLOODSTONE,
			HIDDEN_COLLECT_ROCK_CANDY,
			HIDDEN_COLLECT_ROCK_CRYSTAL,
			HIDDEN_COLLECT_SAWBLADE_HOLLY_BERRY,
			HIDDEN_COLLECT_SHALE_CLAY,
			COLLECT_AMETHYST,
			COLLECT_CITRINE,
			COLLECT_TOPAZ,
			HIDDEN_COLLECT_SLUSH,
			HIDDEN_COLLECT_STARDUST,
			HIDDEN_COLLECT_STRATINE_GEM,
			HIDDEN_COLLECT_VANILLA_DRAGON_BREATH,
			COLLECT_VANILLA_ECHO_SHARD,
			HIDDEN_COLLECT_VANILLA_ENDER_EYE,
			HIDDEN_COLLECT_VANILLA_GHAST_TEAR,
			HIDDEN_COLLECT_VANILLA_GLOW_LICHEN,
			HIDDEN_COLLECT_VANILLA_GLOWSTONE_DUST,
			COLLECT_VANILLA_NAUTILUS_SHELL,
			HIDDEN_COLLECT_VANILLA_NETHER_STAR,
			HIDDEN_COLLECT_VANILLA_NETHERITE_SCRAP,
			HIDDEN_COLLECT_VANILLA_PHANTOM_MEMBRANE,
			HIDDEN_COLLECT_VANILLA_QUARTZ,
			HIDDEN_COLLECT_VANILLA_WITHER_SKELETON_SKULL,
			HIDDEN_COLLECT_WEEPING_GALA,
			HIDDEN_DISCOVER_ROCK_CRYSTAL,
			HIDDEN_DISCOVER_WEEPING_GALA,
			HIDDEN_ENTITY_INTERACT_CRAWFISH,
			HIDDEN_ENTITY_INTERACT_ERASER,
			HIDDEN_ENTITY_INTERACT_KILLED_BY_MONSTROSITY,
			HIDDEN_ENTITY_INTERACT_KINDLING,
			HIDDEN_ENTITY_INTERACT_KOI,
			HIDDEN_ENTITY_INTERACT_LIZARD,
			HIDDEN_ENTITY_INTERACT_MARROW,
			HIDDEN_ENTITY_INTERACT_PRESERVATION_TURRET,
			HIDDEN_ENTITY_INTERACT_SPLINTERSPAWN,
			HIDDEN_GET_SUBSTANTIAL_AZURE_DIKE_CHARGE,
			HIDDEN_INSTILLED_GERMINATED_JADE_VINE_BULB,
			INTERACT_WITH_DOOMBLOOM,
			HIDDEN_INTERACT_WITH_DRAGONROT,
			HIDDEN_SOLVE_ANY_CONSERVATORY_REMNANT,
			HIDDEN_SOLVE_EVERY_CONSERVATORY_REMNANT,
			HIDDEN_STATUS_EFFECTS_ADVANCED_SLEEP,
			HIDDEN_STATUS_EFFECTS_ANOTHER_ROLL,
			HIDDEN_STATUS_EFFECTS_ANY_SLEEP,
			HIDDEN_STATUS_EFFECTS_ASCENSION,
			HIDDEN_STATUS_EFFECTS_CALMING,
			HIDDEN_STATUS_EFFECTS_DEADLY_POISON,
			HIDDEN_STATUS_EFFECTS_DENSITY,
			HIDDEN_STATUS_EFFECTS_DIVINITY,
			HIDDEN_STATUS_EFFECTS_EFFECT_PROLONGING,
			HIDDEN_STATUS_EFFECTS_ETERNAL_SLUMBER,
			HIDDEN_STATUS_EFFECTS_FATAL_SLUMBER,
			HIDDEN_STATUS_EFFECTS_FRENZY,
			HIDDEN_STATUS_EFFECTS_IMMUNITY,
			HIDDEN_STATUS_EFFECTS_LAVA_GLIDING,
			HIDDEN_STATUS_EFFECTS_LIFE_DRAIN,
			HIDDEN_STATUS_EFFECTS_LIGHTWEIGHT,
			HIDDEN_STATUS_EFFECTS_MAGIC_ANNULATION,
			HIDDEN_STATUS_EFFECTS_PROJECTILE_REBOUND,
			HIDDEN_STATUS_EFFECTS_SCARRED,
			HIDDEN_STATUS_EFFECTS_SOMNOLENCE,
			HIDDEN_STATUS_EFFECTS_STIFFNESS,
			HIDDEN_STATUS_EFFECTS_SWIFTNESS,
			HIDDEN_STATUS_EFFECTS_TOUGHNESS,
			HIDDEN_STATUS_EFFECTS_VULNERABILITY,
			HIDDEN_UNLOCK_EXPLARD_HINT,
			HIDDEN_USED_TIP,
			HIDDEN_VERSION_UPGRADE_TO_1_13_0,
			HIDDEN_VISIT_DD_BIOMES_BLACK_LANGAST,
			HIDDEN_VISIT_DD_BIOMES_CRYSTAL_GARDENS,
			HIDDEN_VISIT_DD_BIOMES_DEEP_BARRENS,
			HIDDEN_VISIT_DD_BIOMES_DEEP_DRIPSTONE_CAVES,
			HIDDEN_VISIT_DD_BIOMES_DRAGONROT_SWAMP,
			VISIT_HOWLING_SPIRES,
			HIDDEN_VISIT_DD_BIOMES_NOXSHROOM_FOREST,
			HIDDEN_VISIT_DD_BIOMES_RAZOR_EDGE,
			LATEGAME_BREAK_BUDDING_BLOCK_WITH_RESONANCE_TOOL,
			LATEGAME_BREAK_INFESTED_BLOCK_WITH_RESONANCE_TOOL,
			LATEGAME_BREAK_SPAWNER_WITH_RESONANCE_TOOL,
			BUILD_COMPLEX_PEDESTAL_STRUCTURE,
			BUILD_COMPLEX_PEDESTAL_STRUCTURE_WITHOUT_MOONSTONE,
			LATEGAME_CARRY_TOO_MANY_LOW_GRAVITY_BLOCKS,
			UNLOCK_AETHER_GRACED_NECTAR_GLOVES,
			LATEGAME_COLLECT_AETHER_VESTIGES,
			LATEGAME_COLLECT_ALL_COOKBOOKS,
			LATEGAME_COLLECT_ALL_LEGENDARY_WEAPONS,
			LATEGAME_COLLECT_BISMUTH,
			LATEGAME_COLLECT_BISMUTH_CRYSTAL,
			LATEGAME_COLLECT_DD_RESOURCES,
			LATEGAME_COLLECT_DOOMBLOOM_SEED,
			LATEGAME_COLLECT_DOWNSTONE_FRAGMENTS,
			LATEGAME_COLLECT_ENOUGH_HINTS,
			LATEGAME_COLLECT_GRAYSCALE_PIGMENTS,
			LATEGAME_COLLECT_HOVER_BLOCK,
			LATEGAME_COLLECT_HUMMINGSTONE,
			COLLECT_MALACHITE,
			COLLECT_MOONSTONE,
			LATEGAME_COLLECT_MOONSTONE_CORE,
			COLLECT_MYCEYLON,
			LATEGAME_COLLECT_MYSTERIOUS_LOCKET,
			LATEGAME_COLLECT_NECTARDEW,
			LATEGAME_COLLECT_NOXWOOD,
			LATEGAME_COLLECT_ONE_COOKBOOK,
			LATEGAME_COLLECT_PALTAERIA,
			LATEGAME_COLLECT_POISONERS_HANDBOOK,
			LATEGAME_COLLECT_PRICKLY_BAYLEAF,
			LATEGAME_COLLECT_PURE_RESOURCE,
			LATEGAME_CRAFT_MOONSTONE_PEDESTAL,
			LATEGAME_CRAFT_RESONANT_PICKAXE,
			LATEGAME_CREATE_EVERNECTAR,
			LATEGAME_CREATE_GLASS_CREST_TOOL,
			LATEGAME_CREATE_JADE_VINE,
			LATEGAME_CREATE_MALACHITE_TOOL,
			LATEGAME_CREATE_RESONANCE_ENCHANTED_BOOK,
			LATEGAME_EAT_EACH_COOKBOOK_HEAVY_MEAL,
			LATEGAME_ENCHANT_ARCHITECTS_STAFF,
			LATEGAME_ENTER_DREAM_GATE,
			LATEGAME_EQUIP_NEAT_RING,
			FIND_EXCAVATION_SITE,
			FIND_FORGOTTEN_CITY,
			LATEGAME_FIND_UNDERGROWTH_MANOR,
			LATEGAME_GET_KILLED_WHILE_OUT_OF_DEEPER_DOWN_BOUNDS,
			LATEGAME_GROW_BISMUTH_IN_CRYSTALLARIEUM,
			LATEGAME_GROW_MALACHITE_IN_CRYSTALLARIEUM,
			KILLED_MONSTROSITY,
			LATEGAME_NO_RGB,
			LATEGAME_PUT_TOO_MANY_LOW_GRAVITY_BLOCKS_INTO_ANIMAL,
			LATEGAME_REACHED_DD_FLOOR,
			LATEGAME_REVIVE_BLACK_SLUDGE_PLANT,
			LATEGAME_SHOOT_FULLY_OVERCHARGED_CROSSBOW,
			LATEGAME,
			STRIKE_UP_HUMMINGSTONE_HYMN,
			LATEGAME_SURVIVE_FATAL_SLUMBER,
			LATEGAME_TAME_LIZARD,
			LATEGAME_TRIGGER_UNENCHANTED_WORKSTAFF,
			LATEGAME_USE_PERTURBED_EYE,
			LATEGAME_VISIT_ALL_DEEPER_DOWN_BIOMES,
			LATEGAME_WEAR_BOTH_GRAVITY_TRINKETS,
			MIDGAME_APPLY_DIVINITY,
			MIDGAME_BECOME_ENLIGHTENED,
			BREAK_DECAYED_BEDROCK,
			MIDGAME_BREW_LASTING_POTION_IN_POTION_WORKSHOP,
			MIDGAME_BREW_NO_POTION_IN_POTION_WORKSHOP,
			MIDGAME_BREW_POTION_IN_POTION_WORKSHOP_USING_COMPLEX_REAGENT,
			MIDGAME_BREW_POTION_WITH_BENEFICIAL_AND_HARMFUL_REAGENTS_IN_POTION_WORKSHOP,
			MIDGAME_BREW_POTION_WITH_FOUR_EFFECTS_IN_POTION_WORKSHOP,
			MIDGAME_BREW_POWERFUL_POTION_IN_POTION_WORKSHOP,
			BUILD_ADVANCED_PEDESTAL_STRUCTURE,
			MIDGAME_BUILD_CINDERHEARTH_STRUCTURE,
			MIDGAME_BUILD_CINDERHEARTH_STRUCTURE_WITHOUT_LAVA,
			MIDGAME_BUILD_ENCHANTING_STRUCTURE,
			BUILD_SPIRIT_INSTILLER_STRUCTURE,
			MIDGAME_BUILD_WITHER_USING_WITHER_HEADS,
			MIDGAME_CARRY_TOO_MANY_HEAVY_GRAVITY_BLOCKS,
			MIDGAME_COLLECT_ALL_MOB_HEADS,
			COLLECT_AZURITE,
			MIDGAME_COLLECT_BLOOD_ORCHID_PETAL,
			MIDGAME_COLLECT_ENDER_DRAGON_HEAD_USING_TREASURE_HUNTER,
			MIDGAME_COLLECT_GEMSTONE_ROCK_CANDY,
			MIDGAME_COLLECT_GEMSTONE_SHARD_USING_CRYSTAL_APOTHECARY,
			MIDGAME_COLLECT_JADE_JELLY,
			COLLECT_JADE_VINE_PETALS,
			MIDGAME_COLLECT_MIDNIGHT_CHIP,
			MIDGAME_COLLECT_MOB_HEAD_USING_TREASURE_HUNTER,
			MIDGAME_COLLECT_MOONSTONE_SHARD,
			MIDGAME_COLLECT_NEOLITH,
			MIDGAME_COLLECT_RESONANT_LILY,
			MIDGAME_COLLECT_STORM_STONE,
			MIDGAME_COLLECT_STRATINE,
			MIDGAME_COLLECT_WARDEN_HEAD_USING_TREASURE_HUNTER,
			MIDGAME_COLLECT_WITHER_HEAD_USING_TREASURE_HUNTER,
			MIDGAME_CRAFT_AND_GET_25_XP,
			MIDGAME_CRAFT_BLACKLISTED_MEMORY_FAIL,
			MIDGAME_CRAFT_BLACKLISTED_MEMORY_SUCCESS,
			MIDGAME_CRAFT_BOTTLE_OF_DECAY_AWAY,
			CRAFT_BOTTLE_OF_FAILING,
			MIDGAME_CRAFT_BOTTLE_OF_RUIN,
			MIDGAME_CRAFT_SEMI_PERMEABLE_GLASS,
			MIDGAME_CRAFT_SOMETHING_BROWN,
			MIDGAME_CREATE_BIG_PASTEL_NETWORK,
			MIDGAME_CREATE_BUDDING_ONYX,
			MIDGAME_CREATE_HUGE_SLIME,
			CREATE_MIDNIGHT_ABERRATION,
			MIDGAME_CREATE_PASTEL_NETWORK,
			MIDGAME_CREATE_PASTEL_NETWORK_USING_EVERY_NODE_TYPE,
			MIDGAME_CRUMBLE_MIDNIGHT_ABERRATION,
			MIDGAME_DIP_SOMETHING_INTO_LIQUID_CRYSTAL,
			MIDGAME_DRINK_JADE_WINE,
			MIDGAME_DRINK_TEA_WITH_MILK,
			MIDGAME_ENCHANT_BOOK,
			MIDGAME_ENCHANT_ITEM_WORTH_2500_XP,
			MIDGAME_ENCHANT_SEVEN_LEAGUE_BOOTS,
			ENTER_DIMENSION,
			ENTER_LIQUID_CRYSTAL,
			MIDGAME_EQUIP_PIGMENT_PALETTE,
			FAILED_CREATING_EMPTY_OR_BLACKLISTED_SPAWNER,
			FAILED_CREATING_PLAYER_SPAWNER,
			MIDGAME_FILL_INK_CONTAINER,
			MIDGAME_FILL_KNOWLEDGE_GEM,
			MIDGAME_FILL_KNOWLEDGE_GEM_FOR_REAL_THIS_TIME,
			MIDGAME_FILL_PIGMENT_PALETTE,
			MIDGAME_FILL_POTION_PENDANT,
			MIDGAME_FISH_CHARGED_CREEPER,
			MIDGAME_FISH_IN_MANY_LIQUIDS,
			GET_AZURE_DIKE_CHARGE,
			MIDGAME_GET_TOOL_WITH_INERTIA_500_BLOCKS_BROKEN,
			MIDGAME_GROW_AZURITE_IN_CRYSTALLARIEUM,
			MIDGAME_HARVEST_MOONSTRUCK_NECTAR,
			MIDGAME_HAVE_HALF_A_HEART_WITH_DIVINITY,
			MIDGAME_HIGH_JUMP_WITH_TAKE_OFF_BELT,
			MIDGAME_KILL_A_MOB_WITH_FRENZY3,
			MIDGAME_KILL_ENTITY_WITH_INK_PROJECTILE,
			MIDGAME_KILL_ENTITY_WITH_JEOPARDANT_AND_HALF_A_HEART,
			MIDGAME_MANIFEST_MEMORY,
			MIDGAME_OPEN_DEEPER_DOWN_PORTAL,
			MIDGAME_OPEN_DEEPER_DOWN_PORTAL_IN_NETHER,
			MIDGAME_PLACE_COLOR_PICKER,
			MIDGAME_PLANT_JADE_VINES,
			MIDGAME_PLUCK_BLOOD_ORCHID_PETAL,
			MIDGAME_POTION_MASTERY,
			MIDGAME_REMEMBER_EGG_LAYING_WOOLY_PIG,
			REPLACE_BLOCK_WITH_ITSELF,
			MIDGAME_SMELT_IN_CINDERHEARTH_WITH_YIELD_UPGRADES,
			MIDGAME_SMELT_PURE_RESOURCE_IN_CINDERHEARTH,
			MIDGAME,
			MIDGAME_TAKE_OFF_BELT_OVERCHARGED,
			MIDGAME_TAP_CHRYSOCOLLA,
			MIDGAME_TAP_SWEETENED_JADE_WINE,
			MIDGAME_UPGRADE_PASTEL_NODE,
			MIDGAME_UPGRADE_PASTEL_NODE_LAMP,
			MIDGAME_UPGRADE_PASTEL_NODE_THROUGHPUT,
			MIDGAME_USE_ALL_PEDESTAL_UPGRADES,
			MIDGAME_USE_DECAY_AWAY_ON_SCULK,
			MIDGAME_WEAR_COMPLETE_SET_OF_BEDROCK_ARMOR,
			REVEAL_AMARANTH,
			REVEAL_AZURITE,
			REVEAL_BLOOD_ORCHID_PETALS,
			REVEAL_COLORED_GRASS,
			REVEAL_COLORED_SAPLINGS_CMY,
			REVEAL_COLORED_TREES_CMY,
			REVEAL_COLORED_TREES_BLACK,
			REVEAL_COLORED_TREES_WHITE,
			REVEAL_DRAGONBONE,
			REVEAL_FOUR_LEAF_CLOVER,
			REVEAL_FROSTBITE_RESOURCES,
			REVEAL_INCANDESCENT_RESOURCES,
			REVEAL_MALACHITE,
			REVEAL_MERMAIDS_BRUSH,
			REVEAL_PALTAERIA,
			REVEAL_PRISM_SCALE,
			REVEAL_QUITOXIC_REEDS,
			REVEAL_RADIATING_ENDER,
			REVEAL_SHIMMERSTONE,
			REVEAL_STORM_STONES,
			REVEAL_STRATINE,
			UNLOCK_COMPLEX_REAGENTS,
			APPLY_CONFLICTING_ENCHANTMENTS,
			FOURTH_BREWING_SLOT,
			HOSTILE_MEMORIZING,
			UNLOCK_INK_USE,
			OVERENCHANTING,
			PAINTBRUSH_COLORING,
			PAINTBRUSH_INK_SLINGING,
			MILESTONES_UNLOCK_REMEMBERING_BOSS_MEMORIES,
			UNLOCK_SHOOTING_STARS,
			SPAWNER_CREATURE_CHANGE,
			SPAWNER_MANIPULATION,
			MOD_INTEGRATION_MALUM_REPLENISHING,
			MOD_INTEGRATION_MALUM_UNDERSTAND_COLOR_AND_SPIRIT,
			MOD_INTEGRATION_MALUM_UNLOCKED_VOID_SALTS_REAGENT,
			MOD_INTEGRATION_MYTHICMETALS_UNLOCK_BANGLUM,
			VIVISECT_KINDLING,
			MOD_INTEGRATION_THE_BUMBLEZONE_ANY_ESSENCE,
			MOD_INTEGRATION_THE_BUMBLEZONE_LIGHT_BLUE_CALMING,
			MOD_INTEGRATION_THE_BUMBLEZONE_LIME_LIFE,
			MOD_INTEGRATION_THE_BUMBLEZONE_PURPLE_KNOWING,
			MOD_INTEGRATION_THE_BUMBLEZONE_RED_RAGING,
			MOD_INTEGRATION_THE_BUMBLEZONE_WHITE_CONTINUITY,
			MOD_INTEGRATION_THE_BUMBLEZONE_YELLOW_RADIANCE,
			TRIGGERS_CONFIRMED_DRINKING_AGE,
			TRIGGERS_HINTS_AMETHYST_PAGE0,
			TRIGGERS_HINTS_AZURITE_PAGE0,
			TRIGGERS_HINTS_AZURITE_PAGE1,
			TRIGGERS_HINTS_CITRINE_PAGE0,
			TRIGGERS_HINTS_CLOVER_PAGE0,
			TRIGGERS_HINTS_CLOVER_PAGE1,
			TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE0,
			TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE1,
			TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE2,
			TRIGGERS_HINTS_CONSERVATORY_REMNANTS_PAGE3,
			TRIGGERS_HINTS_DOWNSTONE_FRAGMENTS_PAGE0,
			TRIGGERS_HINTS_DOWNSTONE_FRAGMENTS_PAGE1,
			TRIGGERS_HINTS_DRAGONBONE_PAGE0,
			TRIGGERS_HINTS_DRAGONBONE_PAGE1,
			TRIGGERS_HINTS_FADING_PAGE0,
			TRIGGERS_HINTS_FADING_PAGE1,
			TRIGGERS_HINTS_FAILING_PAGE0,
			TRIGGERS_HINTS_FAILING_PAGE1,
			TRIGGERS_HINTS_MALACHITE_PAGE0,
			TRIGGERS_HINTS_MALACHITE_PAGE1,
			TRIGGERS_HINTS_MERMAIDS_GEMS_PAGE0,
			TRIGGERS_HINTS_MERMAIDS_GEMS_PAGE1,
			TRIGGERS_HINTS_MIDNIGHT_CHIP_PAGE0,
			TRIGGERS_HINTS_MIDNIGHT_CHIP_PAGE1,
			TRIGGERS_HINTS_MOONSTONE_CORES_PAGE0,
			TRIGGERS_HINTS_MOONSTONE_CORES_PAGE1,
			TRIGGERS_HINTS_NIGHTDEW_SPROUT_PAGE0,
			TRIGGERS_HINTS_NIGHTDEW_SPROUT_PAGE1,
			TRIGGERS_HINTS_PALTAERIA_PAGE0,
			TRIGGERS_HINTS_PALTAERIA_PAGE1,
			TRIGGERS_HINTS_QUITOXIC_REEDS_PAGE0,
			TRIGGERS_HINTS_QUITOXIC_REEDS_PAGE1,
			TRIGGERS_HINTS_RADIATING_ENDER_PAGE0,
			TRIGGERS_HINTS_RADIATING_ENDER_PAGE1,
			TRIGGERS_HINTS_RESONANCE_SHARDS_PAGE0,
			TRIGGERS_HINTS_RESONANCE_SHARDS_PAGE1,
			TRIGGERS_HINTS_RESONANT_LILY_PAGE0,
			TRIGGERS_HINTS_RESONANT_LILY_PAGE1,
			TRIGGERS_HINTS_RUIN_PAGE0,
			TRIGGERS_HINTS_RUIN_PAGE1,
			TRIGGERS_HINTS_SHIMMERSTONE_PAGE0,
			TRIGGERS_HINTS_SHIMMERSTONE_PAGE1,
			TRIGGERS_HINTS_STARGAZING_PAGE0,
			TRIGGERS_HINTS_STARGAZING_PAGE1,
			TRIGGERS_HINTS_STORM_STONES_PAGE0,
			TRIGGERS_HINTS_STORM_STONES_PAGE1,
			TRIGGERS_HINTS_STRATINE_PAGE0,
			TRIGGERS_HINTS_STRATINE_PAGE1,
			TRIGGERS_HINTS_TOPAZ_PAGE0,
			UNLOCKS_ADVANCEMENT_SYNCING,
			UNLOCKS_AMPOULES_PURE_AZURITE_AMPOULE,
			UNLOCKS_AMPOULES_PURE_BLOODSTONE_AMPOULE,
			UNLOCKS_AMPOULES_PURE_MALACHITE_AMPOULE,
			UNLOCKS_AMPOULES_RAW_AZURITE_AMPOULE,
			UNLOCKS_AMPOULES_RAW_BLOODSTONE_AMPOULE,
			UNLOCKS_AMPOULES_RAW_MALACHITE_AMPOULE,
			UNLOCKS_BLOCKS_ARCANE_CHARGES,
			UNLOCKS_BLOCKS_BLACK_HOLE_CHEST,
			UNLOCKS_BLOCKS_BLACKSLAG_SHIMMERSTONE_LIGHT,
			UNLOCKS_BLOCKS_BLOCK_FLOODER,
			UNLOCKS_BLOCKS_BLOOD_ORCHID,
			UNLOCKS_BLOCKS_BUDDING_ONYX,
			UNLOCKS_BLOCKS_CINDERHEARTH,
			UNLOCKS_BLOCKS_CINDERHEARTH_BLAZING,
			UNLOCKS_BLOCKS_CMY_PEDESTAL,
			UNLOCKS_BLOCKS_COLOR_PICKER,
			UNLOCKS_BLOCKS_COLORED_SPORE_BLOSSOMS,
			UNLOCKS_BLOCKS_COMPACTING_CHEST,
			UNLOCKS_BLOCKS_CRYSTAL_APOTHECARY,
			UNLOCKS_BLOCKS_CRYSTALLARIEUM,
			UNLOCKS_BLOCKS_DAYDREAMER,
			UNLOCKS_BLOCKS_DRAGONROT_BUCKET,
			UNLOCKS_BLOCKS_EGG_LAYING_WOOLY_PIG_HEAD,
			UNLOCKS_BLOCKS_ENCHANTER,
			UNLOCKS_BLOCKS_ENDER_BLOCKS,
			UNLOCKS_BLOCKS_ENDER_GLASS,
			UNLOCKS_BLOCKS_ETHEREAL_PLATFORM,
			UNLOCKS_BLOCKS_FABRICATION_CHEST,
			UNLOCKS_BLOCKS_FUSION_SHRINE,
			UNLOCKS_BLOCKS_HEARTBOUND_CHEST,
			UNLOCK_IDOLS,
			UNLOCKS_BLOCKS_ITEM_BOWL,
			UNLOCKS_BLOCKS_ITEM_ROUNDEL,
			UNLOCKS_BLOCKS_KINDLING_MEMORY,
			UNLOCKS_BLOCKS_LAVA_SPONGE,
			UNLOCKS_BLOCKS_LIQUID_CRYSTAL,
			UNLOCKS_BLOCKS_MEMORIES,
			UNLOCKS_BLOCKS_MEMORIES_VIA_MOB_HEAD,
			UNLOCKS_BLOCKS_MIDNIGHT_ABERRATION,
			UNLOCKS_BLOCKS_MIDNIGHT_SOLUTION,
			UNLOCKS_BLOCKS_MOB_HEADS,
			UNLOCKS_BLOCKS_MOONSTONE_SEMI_PERMEABLE_GLASS,
			UNLOCKS_BLOCKS_OMINOUS_SAPLING,
			UNLOCKS_BLOCKS_PARTICLE_SPAWNER,
			UNLOCKS_BLOCKS_POTION_WORKSHOP,
			UNLOCKS_BLOCKS_PRESENT,
			UNLOCKS_BLOCKS_PRIMORDIAL_BRAZIER,
			UNLOCKS_BLOCKS_PRIMORDIAL_CAMPFIRE,
			UNLOCKS_BLOCKS_PURE_PASTEL_NETWORK,
			UNLOCKS_BLOCKS_PYRITE_PROJECTOR,
			UNLOCKS_BLOCKS_RADIANT_GLASS,
			UNLOCKS_BLOCKS_SHIMMERSTONE_LIGHTS,
			UNLOCKS_BLOCKS_SPIRIT_INSTILLER,
			UNLOCKS_BLOCKS_TINTING_STATION,
			UNLOCKS_BLOCKS_TITRATION_BARREL,
			UNLOCKS_BLOCKS_TWILL,
			UNLOCKS_BLOCKS_UNIVERSE_SPYHOLE,
			UNLOCKS_BLOCKS_VANTACLAST,
			UNLOCKS_COLORED_LAMPS_ANY_COLORED_LAMP,
			UNLOCKS_COLORED_LAMPS_BLACK_LAMP,
			UNLOCKS_COLORED_LAMPS_BLUE_LAMP,
			UNLOCKS_COLORED_LAMPS_BROWN_LAMP,
			UNLOCKS_COLORED_LAMPS_CYAN_LAMP,
			UNLOCKS_COLORED_LAMPS_GRAY_LAMP,
			UNLOCKS_COLORED_LAMPS_GREEN_LAMP,
			UNLOCKS_COLORED_LAMPS_LIGHT_BLUE_LAMP,
			UNLOCKS_COLORED_LAMPS_LIGHT_GRAY_LAMP,
			UNLOCKS_COLORED_LAMPS_LIME_LAMP,
			UNLOCKS_COLORED_LAMPS_MAGENTA_LAMP,
			UNLOCKS_COLORED_LAMPS_ORANGE_LAMP,
			UNLOCKS_COLORED_LAMPS_PINK_LAMP,
			UNLOCKS_COLORED_LAMPS_PURPLE_LAMP,
			UNLOCKS_COLORED_LAMPS_RED_LAMP,
			UNLOCKS_COLORED_LAMPS_WHITE_LAMP,
			UNLOCKS_COLORED_LAMPS_YELLOW_LAMP,
			UNLOCKS_COLORED_SAPLINGS_BLACK_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_BLUE_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_BROWN_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_CYAN_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_GRAY_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_GREEN_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_LIGHT_BLUE_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_LIGHT_GRAY_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_LIME_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_MAGENTA_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_ORANGE_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_PINK_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_PURPLE_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_RED_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_WHITE_SAPLING,
			UNLOCKS_COLORED_SAPLINGS_YELLOW_SAPLING,
			UNLOCKS_COLORED_SYMBOLICS_ANY,
			UNLOCKS_COLORED_SYMBOLICS_BLACK,
			UNLOCKS_COLORED_SYMBOLICS_BLUE,
			UNLOCKS_COLORED_SYMBOLICS_BROWN,
			UNLOCKS_COLORED_SYMBOLICS_CYAN,
			UNLOCKS_COLORED_SYMBOLICS_GRAY,
			UNLOCKS_COLORED_SYMBOLICS_GREEN,
			UNLOCKS_COLORED_SYMBOLICS_LIGHT_BLUE,
			UNLOCKS_COLORED_SYMBOLICS_LIGHT_GRAY,
			UNLOCKS_COLORED_SYMBOLICS_LIME,
			UNLOCKS_COLORED_SYMBOLICS_MAGENTA,
			UNLOCKS_COLORED_SYMBOLICS_ORANGE,
			UNLOCKS_COLORED_SYMBOLICS_PINK,
			UNLOCKS_COLORED_SYMBOLICS_PURPLE,
			UNLOCKS_COLORED_SYMBOLICS_RED,
			UNLOCKS_COLORED_SYMBOLICS_WHITE,
			UNLOCKS_COLORED_SYMBOLICS_YELLOW,
			ENCHANTMENTS_BIG_CATCH,
			ENCHANTMENTS_CLOVERS_FAVOR,
			ENCHANTMENTS_DISARMING,
			ENCHANTMENTS_EXUBERANCE,
			ENCHANTMENTS_FIRST_STRIKE,
			ENCHANTMENTS_FOUNDRY,
			ENCHANTMENTS_IMPROVED_CRITICAL,
			ENCHANTMENTS_INDESTRUCTIBLE,
			ENCHANTMENTS_INERTIA,
			ENCHANTMENTS_INEXORABLE,
			ENCHANTMENTS_INVENTORY_INSERTION,
			ENCHANTMENTS_PEST_CONTROL,
			UNLOCKS_ENCHANTMENTS_RAZING_CRAFTING,
			ENCHANTMENTS_RAZING,
			UNLOCKS_ENCHANTMENTS_RESONANCE_CRAFTING,
			ENCHANTMENTS_RESONANCE,
			ENCHANTMENTS_SERENDIPITY_REEL,
			ENCHANTMENTS_SNIPING,
			ENCHANTMENTS_STEADFAST,
			ENCHANTMENTS_TIGHT_GRIP,
			ENCHANTMENTS_TREASURE_HUNTER,
			UNLOCKS_ENCHANTMENTS_VANILLA_CURSES,
			ENCHANTMENTS_VANILLA_DAMAGE,
			ENCHANTMENTS_VANILLA_LUCK,
			ENCHANTMENTS_VANILLA_PROJECTILE,
			UNLOCKS_ENCHANTMENTS_VANILLA_PROJECTILE_INFINITY,
			ENCHANTMENTS_VANILLA_PROTECTION,
			ENCHANTMENTS_VANILLA_QUITOXIC,
			UNLOCKS_ENCHANTMENTS_VANILLA_SILK_TOUCH,
			ENCHANTMENTS_VANILLA_SWIFT_SNEAK,
			ENCHANTMENTS_VANILLA_TREASURE,
			ENCHANTMENTS_VANILLA_TRIAL,
			ENCHANTMENTS_VANILLA_BREACHING,
			ENCHANTMENTS_VANILLA_TRIAL_TREASURE,
			ENCHANTMENTS_VANILLA_TRIDENT,
			UNLOCKS_ENCHANTMENTS_VANILLA_TRIDENT_CHANNELING,
			ENCHANTMENTS_VANILLA_UNBREAKING,
			ENCHANTMENTS_VANILLA_WATER,
			ENCHANTMENTS_VANILLA_WATER_LUCK,
			UNLOCKS_ENCHANTMENTS_VOIDING_CRAFTING,
			ENCHANTMENTS_VOIDING,
			UNLOCKS_EQUIPMENT_ANY_PREENCHANTED_TOOL,
			UNLOCKS_EQUIPMENT_BEDROCK_TOOLS,
			UNLOCKS_EQUIPMENT_DRACONIC_TWINSWORD,
			UNLOCKS_EQUIPMENT_DRAGONRENDING_PICKAXE,
			UNLOCKS_EQUIPMENT_DREAMFLAYER,
			UNLOCKS_EQUIPMENT_EARLY_ELYTRA,
			UNLOCKS_EQUIPMENT_GEMSTONE_ARMOR_CATEGORY,
			UNLOCKS_EQUIPMENT_KNOTTED_SWORD,
			UNLOCKS_EQUIPMENT_LAGOON_ROD,
			UNLOCKS_EQUIPMENT_LUCKY_PICKAXE,
			UNLOCKS_EQUIPMENT_MOLTEN_ROD,
			UNLOCKS_EQUIPMENT_NECTAR_LANCE,
			UNLOCKS_EQUIPMENT_NIGHTFALLS_BLADE,
			UNLOCKS_EQUIPMENT_OBLIVION_PICKAXE,
			UNLOCKS_EQUIPMENT_OMNI_ACCELERATOR,
			UNLOCKS_EQUIPMENT_RAZOR_FALCHION,
			UNLOCKS_EQUIPMENT_RESONANT_PICKAXE,
			UNLOCKS_EQUIPMENT_SOOTHING_BOUQUET,
			UNLOCKS_EQUIPMENT_TENDER_PICKAXE,
			UNLOCKS_FILTERING,
			UNLOCKS_FOOD_AZALEA_TEA,
			UNLOCKS_FOOD_BODACIOUS_BERRY_BAR,
			UNLOCKS_FOOD_CAMOMILLESQUE,
			UNLOCKS_FOOD_CHEONG,
			UNLOCKS_FOOD_DEMON_TEA,
			UNLOCKS_FOOD_DEMON_TRIFLE,
			UNLOCKS_FOOD_DRAGONBONE_BROTH,
			UNLOCKS_FOOD_FISSURE_PLUM_TITRATION,
			UNLOCKS_FOOD_FREIGEIST,
			UNLOCKS_FOOD_GATORWINE,
			UNLOCKS_FOOD_GIN,
			UNLOCKS_FOOD_GLASS_PEACH_TITRATION,
			UNLOCKS_FOOD_GLISTERING_JELLY_TEA,
			UNLOCKS_FOOD_HONEY,
			UNLOCKS_FOOD_JADE_WINE,
			UNLOCKS_FOOD_JARAMEL,
			UNLOCKS_FOOD_KARAK_CHAI,
			UNLOCKS_FOOD_LUCKY_ROLL,
			UNLOCKS_FOOD_MERMAIDS_POPCORN,
			UNLOCKS_FOOD_MINT_BEVERAGES,
			UNLOCKS_FOOD_MOONSHINE,
			UNLOCKS_FOOD_MYCEYLON_LIQUOR,
			UNLOCKS_FOOD_MYCEYLON_PASTRIES,
			UNLOCKS_FOOD_NECTARDEW_TITRATION,
			UNLOCKS_FOOD_RABBIT_POISON,
			UNLOCKS_FOOD_REPRISE,
			UNLOCKS_FOOD_RESTORATION_TEA,
			UNLOCKS_FOOD_ROCK_CANDY,
			UNLOCKS_FOOD_SAWBLADE_HOLLY_TITRATION,
			UNLOCKS_FOOD_SPIKED_MULLET_WINE,
			UNLOCKS_FOOD_STAR_CANDY,
			UNLOCKS_FOOD_SUSPICIOUS_BREW,
			UNLOCKS_FOOD_TARTS,
			UNLOCKS_FOOD_TRIFLES,
			UNLOCKS_FOOD_TRIPLE_MEAT_POT_PIE,
			UNLOCKS_FOOD_TRIPLE_MEAT_POT_STEW,
			UNLOCKS_FOOD_VERDIGRIS_WINE,
			UNLOCKS_GEMSTONE_CHIMES_AMETHYST_CHIME,
			UNLOCKS_GEMSTONE_CHIMES_ANY_CHIME,
			UNLOCKS_GEMSTONE_CHIMES_CITRINE_CHIME,
			UNLOCKS_GEMSTONE_CHIMES_MOONSTONE_CHIME,
			UNLOCKS_GEMSTONE_CHIMES_ONYX_CHIME,
			UNLOCKS_GEMSTONE_CHIMES_TOPAZ_CHIME,
			UNLOCKS_GEMSTONE_LIGHTS_AMETHYST,
			UNLOCKS_GEMSTONE_LIGHTS_ANY,
			UNLOCKS_GEMSTONE_LIGHTS_CITRINE,
			UNLOCKS_GEMSTONE_LIGHTS_MOONSTONE,
			UNLOCKS_GEMSTONE_LIGHTS_ONYX,
			UNLOCKS_GEMSTONE_LIGHTS_TOPAZ,
			UNLOCKS_GLOWBLOCKS_ANY_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_BLACK_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_BLUE_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_BROWN_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_CYAN_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_GRAY_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_GREEN_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_LIGHT_BLUE_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_LIGHT_GRAY_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_LIME_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_MAGENTA_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_ORANGE_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_PINK_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_PURPLE_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_RED_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_WHITE_GLOWBLOCK,
			UNLOCKS_GLOWBLOCKS_YELLOW_GLOWBLOCK,
			UNLOCKS_HEAD_FUSION_BASIC_RECIPES,
			UNLOCKS_HEAD_FUSION_FROSTBITE_RECIPES,
			UNLOCKS_HEAD_FUSION_INCANDESCENT_RECIPES,
			UNLOCKS_HEAD_FUSION_NIGHTDEW_RECIPES,
			UNLOCKS_HEAD_FUSION_STORM_STONE_RECIPES,
			UNLOCKS_ITEMS_ARCHITECTS_STAFF,
			UNLOCKS_ITEMS_ARTISANS_ATLAS,
			UNLOCKS_ITEMS_BAG_OF_HOLDING,
			UNLOCKS_ITEMS_BASIC_INK_STORAGE_ITEMS,
			UNLOCKS_ITEMS_BOTTLE_OF_DECAY_AWAY,
			UNLOCK_BOTTLE_OF_FADING,
			UNLOCKS_ITEMS_BOTTLE_OF_FADING_ESSENCE,
			UNLOCK_BOTTLE_OF_FAILING,
			UNLOCKS_ITEMS_BOTTLE_OF_FAILING_ESSENCE,
			UNLOCK_BOTTLE_OF_FORFEITURE,
			UNLOCK_BOTTLE_OF_RUIN,
			UNLOCKS_ITEMS_BOTTOMLESS_BUNDLE,
			UNLOCKS_ITEMS_CELESTIAL_POCKETWATCH,
			UNLOCKS_ITEMS_CONSTRUCTORS_STAFF,
			UNLOCKS_ITEMS_CRAFTING_TABLET,
			UNLOCKS_ITEMS_CRESCENT_CLOCK,
			UNLOCKS_ITEMS_DRAGON_BREATH,
			UNLOCKS_ITEMS_ENCHANTMENT_CANVAS,
			UNLOCKS_ITEMS_ENDER_SPLICE,
			UNLOCKS_ITEMS_EVERPROMISE_RIBBON_GUIDEBOOK,
			UNLOCKS_ITEMS_EVERPROMISE_RIBBON_RECIPE,
			UNLOCKS_ITEMS_EXPERIENCE_BOTTLE,
			UNLOCK_GLASS_AMPOULES,
			UNLOCKS_ITEMS_HEART_OF_THE_SEA,
			UNLOCKS_ITEMS_HEAVY_CORE,
			UNLOCKS_ITEMS_INCANDESCENT_AMALGAM,
			UNLOCKS_ITEMS_INCANDESCENT_AMALGAM_DOOM,
			UNLOCKS_ITEMS_INK_ASSORTMENT,
			UNLOCKS_ITEMS_KNOWLEDGE_GEM,
			UNLOCK_NATURES_STAFF,
			UNLOCKS_ITEMS_NIGHT_SALTS,
			UNLOCKS_ITEMS_PERTURBED_EYE,
			UNLOCKS_ITEMS_PHANTOM_FRAMES,
			UNLOCKS_ITEMS_PIPE_BOMB,
			UNLOCKS_ITEMS_RADIANCE_STAFF,
			UNLOCKS_ITEMS_STAFF_OF_REMEMBRANCE,
			UNLOCKS_MALACHITE_FEROCIOUS_GLASS_CREST_BIDENT,
			UNLOCKS_MALACHITE_FRACTAL_GLASS_CREST_BIDENT,
			UNLOCKS_MALACHITE_GLASS_ARROWS,
			UNLOCKS_MALACHITE_GLASS_CREST_CROSSBOW,
			UNLOCKS_MALACHITE_GLASS_CREST_TOOLS,
			UNLOCKS_MALACHITE_GLASS_CREST_ULTRA_GREATSWORD,
			UNLOCKS_MALACHITE_GLASS_CREST_WORKSTAFF,
			UNLOCKS_MALACHITE_MALACHITE_TOOLS,
			UNLOCKS_MEMORY_TO_HEAD,
			MYSTERIOUS_LOCKET_SOCKETING,
			UNLOCKS_PASTEL_NETWORK_BASE,
			UNLOCKS_PASTEL_NETWORK_BASE_REFINED,
			UNLOCKS_PASTEL_NETWORK_FLUID,
			UNLOCKS_PASTEL_NETWORK_FLUID_REFINED,
			UNLOCKS_PASTEL_NETWORK_INK,
			UNLOCKS_PASTEL_NETWORK_INK_REFINED,
			UNLOCKS_PASTEL_NETWORK_ITEM,
			UNLOCKS_PASTEL_NETWORK_ITEM_REFINED,
			UNLOCKS_PASTEL_NETWORK_OMNI,
			UNLOCKS_PASTEL_NETWORK_OMNI_REFINED,
			PASTEL_NODE_COLORING,
			PASTEL_NODE_UPGRADING,
			UNLOCKS_POTIONS_BAD_OMEN,
			UNLOCKS_POTIONS_CALMING,
			UNLOCKS_POTIONS_ETERNAL_SLUMBER,
			UNLOCKS_POTIONS_FATAL_SLUMBER,
			UNLOCKS_POTIONS_SOMNOLENCE,
			UNLOCKS_PYLONS_AMETHYST_PYLON,
			UNLOCKS_PYLONS_ANY_PYLON,
			UNLOCKS_PYLONS_CITRINE_PYLON,
			UNLOCKS_PYLONS_MOONSTONE_PYLON,
			UNLOCKS_PYLONS_ONYX_PYLON,
			UNLOCKS_PYLONS_TOPAZ_PYLON,
			UNLOCKS_REAGENTS_AETHER_VESTIGES,
			UNLOCKS_REAGENTS_AMETHYST_POWDER,
			UNLOCKS_REAGENTS_ASH_FLAKES,
			UNLOCKS_REAGENTS_BEDROCK_DUST,
			UNLOCKS_REAGENTS_BISMUTH_FLAKE,
			UNLOCKS_REAGENTS_BONE_ASH,
			UNLOCKS_REAGENTS_CITRINE_POWDER,
			UNLOCKS_REAGENTS_ECHO_SHARD,
			UNLOCKS_REAGENTS_FERMENTED_SPIDER_EYE,
			UNLOCKS_REAGENTS_FISSURE_PLUM,
			UNLOCKS_REAGENTS_FOUR_LEAF_CLOVER,
			UNLOCKS_REAGENTS_JADEITE_PETALS,
			UNLOCKS_REAGENTS_LAPIS_LAZULI,
			UNLOCKS_REAGENTS_MIDNIGHT_CHIP,
			UNLOCKS_REAGENTS_MOONSTONE_POWDER,
			UNLOCKS_REAGENTS_MOONSTRUCK_NECTAR,
			UNLOCKS_REAGENTS_NECTARDEW_BURGEON,
			UNLOCKS_REAGENTS_NEOLITH,
			UNLOCKS_REAGENTS_NIGHTDEW_SPROUT,
			UNLOCKS_REAGENTS_ONYX_POWDER,
			UNLOCKS_REAGENTS_PALTAERIA_FRAGMENTS,
			UNLOCKS_REAGENTS_PRICKLY_BAYLEAF,
			UNLOCKS_REAGENTS_PURE_RESOURCES,
			UNLOCKS_REAGENTS_QUITOXIC_POWDER,
			UNLOCKS_REAGENTS_RAW_AZURITE,
			UNLOCKS_REAGENTS_RAW_BLOODSTONE,
			UNLOCKS_REAGENTS_RAW_MALACHITE,
			UNLOCKS_REAGENTS_SHIMMERSTONE_GEM,
			UNLOCKS_REAGENTS_STAR_FRAGMENT,
			UNLOCKS_REAGENTS_STARDUST,
			UNLOCKS_REAGENTS_STORM_STONE,
			UNLOCKS_REAGENTS_STRATINE_FRAGMENTS,
			UNLOCKS_REAGENTS_TOPAZ_POWDER,
			UNLOCKS_REAGENTS_VEGETAL,
			UNLOCKS_REDSTONE_BLOCK_BREAKER,
			UNLOCKS_REDSTONE_BLOCK_DETECTOR,
			UNLOCKS_REDSTONE_BLOCK_PLACER,
			UNLOCKS_REDSTONE_CREATURE_DETECTOR,
			UNLOCKS_REDSTONE_ITEM_DETECTOR,
			UNLOCKS_REDSTONE_LIGHT_LEVEL_DETECTOR,
			UNLOCKS_REDSTONE_PLAYER_DETECTOR,
			UNLOCKS_REDSTONE_REDSTONE_CALCULATOR,
			UNLOCKS_REDSTONE_REDSTONE_SAND,
			UNLOCKS_REDSTONE_REDSTONE_TIMER,
			UNLOCKS_REDSTONE_WEATHER_DETECTOR,
			UNLOCK_BLOODSTONE,
			UNLOCKS_RESOURCES_FERTILIZER,
			UNLOCKS_RESOURCES_NETHERITE_INGOT,
			UNLOCKS_RESOURCES_PURE_AZURITE,
			UNLOCKS_RESOURCES_RABBIT_HIDE,
			UNLOCKS_RESOURCES_SPECTRAL_SHARD,
			UNLOCKS_TRINKETS_ANY_AZURE_DIKE_EQUIPMENT,
			UNLOCKS_TRINKETS_ANY_BASE_TRINKET,
			UNLOCKS_TRINKETS_ARTISTS_PALETTE,
			UNLOCKS_TRINKETS_ASHEN_CIRCLET,
			UNLOCK_AZURE_DIKE_BELT,
			UNLOCK_AZURE_DIKE_RING,
			UNLOCK_AZURESQUE_DIKE_CORE,
			UNLOCKS_TRINKETS_CIRCLET_OF_ARROGANCE,
			UNLOCKS_TRINKETS_COTTON_CLOUD_BOOTS,
			UNLOCKS_TRINKETS_FANCIFUL_BELT,
			UNLOCKS_TRINKETS_FANCIFUL_BISMUTH_RING,
			UNLOCKS_TRINKETS_FANCIFUL_CIRCLET,
			UNLOCKS_TRINKETS_FANCIFUL_GLOVES,
			UNLOCKS_TRINKETS_FANCIFUL_PENDANT,
			UNLOCKS_TRINKETS_FANCIFUL_TUFF_RING,
			UNLOCKS_TRINKETS_GLEAMING_PIN,
			UNLOCKS_TRINKETS_GLOVES_OF_DAWNS_GRASP,
			UNLOCKS_TRINKETS_GLOW_VISION_GOGGLES,
			UNLOCK_GREATER_POTION_PENDANT,
			UNLOCKS_TRINKETS_HEARTSINGERS_REWARD,
			UNLOCKS_TRINKETS_JEOPARDANT,
			UNLOCKS_TRINKETS_LAURELS_OF_SERENITY,
			UNLOCK_LESSER_POTION_PENDANT,
			UNLOCKS_TRINKETS_NEAT_RING,
			UNLOCKS_TRINKETS_PIGMENT_PALETTE,
			UNLOCK_PUFF_CIRCLET,
			UNLOCKS_TRINKETS_RADIANCE_PIN,
			UNLOCKS_TRINKETS_RING_OF_AERIAL_GRACE,
			UNLOCKS_TRINKETS_RING_OF_DENSER_STEPS,
			UNLOCKS_TRINKETS_RING_OF_PURSUIT,
			UNLOCKS_TRINKETS_SEVEN_LEAGUE_BOOTS,
			UNLOCK_SHIELDGRASP_AMULET,
			UNLOCKS_TRINKETS_TAKE_OFF_BELT,
			UNLOCKS_TRINKETS_TOTEM_PENDANT,
			UNLOCKS_TRINKETS_WEEPING_CIRCLET,
			UNLOCKS_TRINKETS_WHISPY_CIRCLET,
			UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY,
			UNLOCKS_UPGRADES_UPGRADE_EFFICIENCY2,
			UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE,
			UNLOCKS_UPGRADES_UPGRADE_EXPERIENCE2,
			UNLOCKS_UPGRADES_UPGRADE_SPEED,
			UNLOCKS_UPGRADES_UPGRADE_SPEED2,
			UNLOCKS_UPGRADES_UPGRADE_SPEED3,
			UNLOCKS_UPGRADES_UPGRADE_YIELD,
			UNLOCKS_UPGRADES_UPGRADE_YIELD2,
			UNLOCKS_WEATHER_CLEAR,
			UNLOCKS_WEATHER_RAIN,
			UNLOCKS_WEATHER_THUNDER
		);
	}
}
