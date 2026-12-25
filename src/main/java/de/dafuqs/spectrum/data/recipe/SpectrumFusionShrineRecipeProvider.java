package de.dafuqs.spectrum.data.recipe;

import net.neoforged.neoforge.common.Tags;
import de.dafuqs.spectrum.api.predicate.location.*;
import de.dafuqs.spectrum.api.recipe.*;
import de.dafuqs.spectrum.blocks.mob_head.SpectrumSkullType;
import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.recipe.fusion_shrine.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.crafting.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumFusionShrineRecipeProvider extends SpectrumRecipeProviderBase {
	private final CompletableFuture<HolderLookup.Provider> registries;

	public SpectrumFusionShrineRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
		this.registries = registries;
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generateRecipes(output);
	}

	public void generateRecipes(RecipeOutput output) {
		generateFusionShrineRecipes(output, registries.join());
	}

	private static void generateFusionShrineRecipes(RecipeOutput output, HolderLookup.Provider registries) {
		shrine("architects_staff").time(1200).experience(16).fluid(SpectrumFluids.LIQUID_CRYSTAL.get()).copyComponents()
				.ingredients(item(SpectrumItems.CONSTRUCTORS_STAFF.get()), item(Items.HEAVY_CORE), item(SpectrumItems.PALTAERIA_GEM.get(), 4), item(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 16), item(SpectrumItems.SHIMMERSTONE_GEM.get(), 16), item(SpectrumItems.CYAN_PIGMENT.get(), 32))
				.result(SpectrumItems.ARCHITECTS_STAFF.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_ITEMS_ARCHITECTS_STAFF)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.LEGENDARY_TOOL_CRAFT)
				.description("spectrum.recipe.fusion_shrine.explanation.architects_staff").save(output, registries);

		shrine("draconic_twinsword").time(1200).experience(16).fluid(SpectrumFluids.LIQUID_CRYSTAL.get()).copyComponents()
				.ingredients(item(Items.NETHERITE_SWORD), item(Items.NETHERITE_SWORD), item(SpectrumItems.RAW_BLOODSTONE.get(), 4), item(Items.GOLD_INGOT, 8), item(SpectrumItems.BLOOD_ORCHID_PETAL.get(), 8), enchantedBook(registries, SpectrumEnchantmentKeys.SNIPING, 2, true), item(SpectrumItems.YELLOW_PIGMENT.get(), 16))
				.resultEnchanted(SpectrumItems.DRACONIC_TWINSWORD.get(), Enchantments.SWEEPING_EDGE, 5, registries).requiredAdvancement(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRACONIC_TWINSWORD)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.LEGENDARY_TOOL_CRAFT)
				.description("spectrum.recipe.fusion_shrine.explanation.draconic_twinsword").save(output, registries);

		shrine("draconic_twinsword_reclaim").time(1200).experience(16).fluid(Fluids.WATER).copyComponents()
				.ingredients(item(SpectrumItems.DRAGON_TALON.get()), item(Items.NETHERITE_SWORD), item(Items.GOLD_INGOT, 4), tag(Tags.Items.GEMS_QUARTZ, 4), item(SpectrumItems.MOONSTRUCK_NECTAR.get(), 8), item(SpectrumItems.YELLOW_PIGMENT.get(), 2))
				.result(SpectrumItems.DRACONIC_TWINSWORD.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DRACONIC_TWINSWORD)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.LEGENDARY_TOOL_CRAFT)
				.description("spectrum.recipe.fusion_shrine.explanation.draconic_twinsword_reclaim").save(output, registries);

		shrine("dreamflayer").time(1200).experience(16).fluid(SpectrumFluids.MIDNIGHT_SOLUTION.get()).copyComponents()
				.ingredients(item(Items.NETHERITE_SWORD), item(SpectrumItems.BISMUTH_CRYSTAL.get(), 4), item(SpectrumItems.MOONSTRUCK_NECTAR.get()), item(SpectrumItems.RED_PIGMENT.get(), 4), item(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 4), item(SpectrumItems.LIGHT_GRAY_PIGMENT.get(), 4), item(SpectrumItems.BLACK_PIGMENT.get(), 4))
				.result(SpectrumItems.DREAMFLAYER.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_EQUIPMENT_DREAMFLAYER)
				.worldCondition(TimeHelper.TimeOfDay.NIGHT, MoonPhasePredicate.FULL_MOON, null)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.LEGENDARY_TOOL_CRAFT)
				.description("spectrum.recipe.fusion_shrine.explanation.dreamflayer").save(output, registries);

		shrine("egg_laying_wooly_pig_head").time(1200).experience(16).fluid(SpectrumFluids.MIDNIGHT_SOLUTION.get())
				.ingredients(item(SpectrumItems.skullItem(SpectrumSkullType.COW).get()), item(SpectrumItems.skullItem(SpectrumSkullType.SHEEP).get()), item(SpectrumItems.skullItem(SpectrumSkullType.PIG).get()), item(SpectrumItems.skullItem(SpectrumSkullType.CHICKEN).get()), item(SpectrumItems.VEGETAL.get(), 16))
				.result(SpectrumItems.skullItem(SpectrumSkullType.EGG_LAYING_WOOLY_PIG).get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_BLOCKS_EGG_LAYING_WOOLY_PIG_HEAD)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE)
				.description("spectrum.recipe.fusion_shrine.explanation.egg_laying_wooly_pig_head").save(output, registries);

		shrine("knotted_sword").time(400).experience(12).fluid(Fluids.WATER).copyComponents()
				.ingredients(item(Items.IRON_SWORD), item(Items.DIAMOND), item(SpectrumItems.NIGHTDEW_SPROUT.get(), 3), item(SpectrumItems.VEGETAL.get(), 8), item(SpectrumItems.QUITOXIC_POWDER.get(), 8), item(SpectrumItems.PURPLE_PIGMENT.get(), 16))
				.result(SpectrumItems.KNOTTED_SWORD.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_EQUIPMENT_KNOTTED_SWORD)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.LEGENDARY_TOOL_CRAFT).save(output, registries);

		shrine("midnight_aberration").time(800).experience(8).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(tag(SpectrumItemTags.GEMS_TOPAZ), item(Items.AMETHYST_SHARD), tag(SpectrumItemTags.GEMS_CITRINE), item(SpectrumItems.ONYX_SHARD.get()), item(SpectrumItems.NEOLITH.get()))
				.result(SpectrumItems.MIDNIGHT_ABERRATION.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_BLOCKS_MIDNIGHT_ABERRATION)
				.worldCondition(TimeHelper.TimeOfDay.DAY, null, WeatherPredicate.CLEAR_SKY)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.LIGHTNING_ON_SHRINE, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, SpectrumWorldEffects.LIGHTNING_AROUND_SHRINE, SpectrumWorldEffects.MAYBE_PLACE_MIDNIGHT_SOLUTION), SpectrumWorldEffects.PLACE_MIDNIGHT_SOLUTION)
				.description("spectrum.recipe.fusion_shrine.explanation.midnight_aberration").save(output, registries);

		shrine("mysterious_locket_socketing").time(1200).experience(16).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(item(SpectrumItems.MYSTERIOUS_LOCKET.get()), item(SpectrumItems.MOONSTONE_CORE.get()), item(SpectrumItems.WHITE_PIGMENT.get(), 16))
				.resultSocketed(SpectrumItems.MYSTERIOUS_LOCKET.get()).requiredAdvancement(SpectrumAdvancements.MYSTERIOUS_LOCKET_SOCKETING).save(output, registries);

		shrine("nightfalls_blade").time(1200).experience(16).fluid(SpectrumFluids.MIDNIGHT_SOLUTION.get())
				.ingredients(item(Items.IRON_SWORD), item(SpectrumItems.PYRITE_CHUNK.get(), 4), item(SpectrumItems.PURE_QUARTZ.get(), 2), item(SpectrumItems.FROSTBITE_ESSENCE.get(), 8), item(SpectrumItems.RED_PIGMENT.get(), 4), item(SpectrumItems.PURPLE_PIGMENT.get(), 4))
				.result(SpectrumItems.NIGHTFALLS_BLADE.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_EQUIPMENT_NIGHTFALLS_BLADE)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.LIGHTNING_ON_SHRINE).save(output, registries);

		shrine("no_rgb").time(200).fluid(SpectrumFluids.LIQUID_CRYSTAL.get()).requiredAdvancement(SpectrumAdvancements.HIDDEN_COLLECT_EVERY_PURE_CMY_RESOURCE)
				.revealSecretAdvancement(SpectrumAdvancements.LATEGAME_NO_RGB)
				.ingredients(item(SpectrumItems.PURE_MALACHITE.get()), item(SpectrumItems.PURE_AZURITE.get()), item(SpectrumItems.PURE_BLOODSTONE.get()))
				.resultGlintAndRarity(Items.RAW_COPPER, Rarity.EPIC)
				.description("spectrum.recipe.fusion_shrine.explanation.no_rgb").save(output, registries);

		shrine("onyx_shard").time(480).experience(2).fluid(Fluids.LAVA)
				.ingredients(tag(SpectrumItemTags.GEMS_TOPAZ), item(Items.AMETHYST_SHARD), tag(SpectrumItemTags.GEMS_CITRINE))
				.result(SpectrumItems.ONYX_SHARD.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_BLOCKS_FUSION_SHRINE)
				.worldCondition(TimeHelper.TimeOfDay.MIDNIGHT, MoonPhasePredicate.NEW_MOON, null)
				.effects(SpectrumWorldEffects.WEATHER_THUNDER_SHORT, List.of(SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE), SpectrumWorldEffects.LIGHTNING_ON_SHRINE)
				.description("spectrum.recipe.fusion_shrine.explanation.onyx_shard").save(output, registries);

		shrine("onyx_shard_aberration").time(480).experience(8).fluid(Fluids.LAVA)
				.ingredients(tag(SpectrumItemTags.GEMS_TOPAZ, 4), item(Items.AMETHYST_SHARD, 4), tag(SpectrumItemTags.GEMS_CITRINE, 4), item(SpectrumItems.MIDNIGHT_ABERRATION.get()))
				.result(SpectrumItems.ONYX_SHARD.get(), 4).requiredAdvancement(SpectrumAdvancements.UNLOCKS_BLOCKS_FUSION_SHRINE)
				.worldCondition(TimeHelper.TimeOfDay.MIDNIGHT, null, null)
				.effects(SpectrumWorldEffects.WEATHER_THUNDER_SHORT, List.of(SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE), SpectrumWorldEffects.LIGHTNING_ON_SHRINE)
				.description("spectrum.recipe.fusion_shrine.explanation.onyx_shard_aberration").save(output, registries);

		shrine("soothing_bouquet").time(800).experience(16).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(item(SpectrumItems.NECTARDEW_BURGEON.get()), item(Items.POPPY, 8), item(Items.PHANTOM_MEMBRANE, 8), item(SpectrumItems.MILKY_RESIN.get(), 2), item(SpectrumItems.PURE_QUARTZ.get(), 3), item(SpectrumItems.PURPLE_PIGMENT.get(), 3))
				.result(SpectrumItems.SOOTHING_BOUQUET.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_EQUIPMENT_SOOTHING_BOUQUET)
				.worldCondition(TimeHelper.TimeOfDay.MIDNIGHT, null, null)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, WorldEffect.NOTHING), WorldEffect.NOTHING)
				.description("spectrum.recipe.fusion_shrine.explanation.soothing_bouquet").save(output, registries);

		bedrock(output, registries, "anvil", "bedrock_tools", Items.ANVIL, SpectrumBlocks.BEDROCK_ANVIL.get(), null, 0,
				item(Items.GOLD_INGOT, 8), item(SpectrumItems.BEDROCK_DUST.get(), 8), item(SpectrumItems.BLACK_PIGMENT.get(), 3), item(SpectrumItems.ONYX_POWDER.get(), 3));
		bedrock(output, registries, "axe", "bedrock_tools", Items.GOLDEN_AXE, SpectrumItems.BEDROCK_AXE.get(), Enchantments.EFFICIENCY, 6,
				item(SpectrumItems.BEDROCK_DUST.get(), 3), item(SpectrumItems.BLACK_PIGMENT.get(), 3), item(SpectrumItems.ONYX_POWDER.get(), 3), item(SpectrumItems.STRATINE_GEM.get()), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 3));
		bedrock(output, registries, "boots", "bedrock_armor", Items.GOLDEN_BOOTS, SpectrumItems.BEDROCK_BOOTS.get(), Enchantments.FIRE_PROTECTION, 5,
				item(SpectrumItems.BEDROCK_DUST.get(), 4), item(SpectrumItems.BLACK_PIGMENT.get(), 4), item(SpectrumItems.ONYX_POWDER.get(), 4), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 2));
		bedrock(output, registries, "bow", "bedrock_tools", Items.BOW, SpectrumItems.BEDROCK_BOW.get(), Enchantments.POWER, 6,
				item(SpectrumItems.BEDROCK_DUST.get(), 4), item(SpectrumItems.BLACK_PIGMENT.get(), 4), item(SpectrumItems.ONYX_POWDER.get(), 4), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 2), item(Items.GOLD_INGOT, 3));
		bedrock(output, registries, "chestplate", "bedrock_armor", Items.GOLDEN_CHESTPLATE, SpectrumItems.BEDROCK_CHESTPLATE.get(), Enchantments.PROTECTION, 5,
				item(SpectrumItems.BEDROCK_DUST.get(), 8), item(SpectrumItems.BLACK_PIGMENT.get(), 8), item(SpectrumItems.ONYX_POWDER.get(), 8), item(SpectrumItems.STRATINE_GEM.get()), item(Items.ROSE_BUSH));
		bedrock(output, registries, "crossbow", "bedrock_tools", Items.CROSSBOW, SpectrumItems.BEDROCK_CROSSBOW.get(), Enchantments.QUICK_CHARGE, 4,
				item(SpectrumItems.BEDROCK_DUST.get(), 5), item(SpectrumItems.BLACK_PIGMENT.get(), 5), item(SpectrumItems.ONYX_POWDER.get(), 5), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 3), item(Items.GOLD_INGOT, 3));
		bedrock(output, registries, "fishing_rod", "bedrock_tools", Items.FISHING_ROD, SpectrumItems.BEDROCK_FISHING_ROD.get(), Enchantments.LUCK_OF_THE_SEA, 4,
				item(SpectrumItems.BEDROCK_DUST.get(), 3), item(SpectrumItems.BLACK_PIGMENT.get(), 3), item(SpectrumItems.ONYX_POWDER.get(), 3), item(SpectrumItems.STRATINE_FRAGMENTS.get()), item(Items.GOLD_INGOT, 3));
		bedrock(output, registries, "helmet", "bedrock_armor", Items.GOLDEN_HELMET, SpectrumItems.BEDROCK_HELMET.get(), Enchantments.PROJECTILE_PROTECTION, 5,
				item(SpectrumItems.BEDROCK_DUST.get(), 5), item(SpectrumItems.BLACK_PIGMENT.get(), 5), item(SpectrumItems.ONYX_POWDER.get(), 5), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 2));
		bedrock(output, registries, "hoe", "bedrock_tools", Items.GOLDEN_HOE, SpectrumItems.BEDROCK_HOE.get(), Enchantments.FORTUNE, 4,
				item(SpectrumItems.BEDROCK_DUST.get(), 2), item(SpectrumItems.BLACK_PIGMENT.get(), 2), item(SpectrumItems.ONYX_POWDER.get(), 2), item(SpectrumItems.STRATINE_GEM.get()), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 2));
		bedrock(output, registries, "leggings", "bedrock_armor", Items.GOLDEN_LEGGINGS, SpectrumItems.BEDROCK_LEGGINGS.get(), Enchantments.BLAST_PROTECTION, 5,
				item(SpectrumItems.BEDROCK_DUST.get(), 7), item(SpectrumItems.BLACK_PIGMENT.get(), 7), item(SpectrumItems.ONYX_POWDER.get(), 7), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 4));
		bedrock(output, registries, "pickaxe", "bedrock_tools", Items.GOLDEN_PICKAXE, SpectrumItems.BEDROCK_PICKAXE.get(), Enchantments.SILK_TOUCH, 1,
				item(SpectrumItems.BEDROCK_DUST.get(), 3), item(SpectrumItems.BLACK_PIGMENT.get(), 3), item(SpectrumItems.ONYX_POWDER.get(), 3), item(SpectrumItems.STRATINE_GEM.get()), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 3));
		bedrock(output, registries, "shears", "bedrock_tools", Items.SHEARS, SpectrumItems.BEDROCK_SHEARS.get(), Enchantments.EFFICIENCY, 6,
				item(SpectrumItems.BEDROCK_DUST.get(), 2), item(SpectrumItems.BLACK_PIGMENT.get(), 2), item(SpectrumItems.ONYX_POWDER.get(), 2), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 2), item(Items.GOLD_INGOT, 2));
		bedrock(output, registries, "shovel", "bedrock_tools", Items.GOLDEN_SHOVEL, SpectrumItems.BEDROCK_SHOVEL.get(), Enchantments.EFFICIENCY, 6,
				item(SpectrumItems.BEDROCK_DUST.get()), item(SpectrumItems.BLACK_PIGMENT.get()), item(SpectrumItems.ONYX_POWDER.get()), item(SpectrumItems.STRATINE_GEM.get()), item(SpectrumItems.STRATINE_FRAGMENTS.get()));
		bedrock(output, registries, "sword", "bedrock_tools", Items.GOLDEN_SWORD, SpectrumItems.BEDROCK_SWORD.get(), Enchantments.SHARPNESS, 6,
				item(SpectrumItems.BEDROCK_DUST.get(), 2), item(SpectrumItems.BLACK_PIGMENT.get(), 2), item(SpectrumItems.ONYX_POWDER.get(), 2), item(SpectrumItems.STRATINE_GEM.get()), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 2));

		malachite(output, registries, "malachite/ferocious_glass_crest_bident", SpectrumItems.FEROCIOUS_GLASS_CREST_BIDENT.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_FEROCIOUS_GLASS_CREST_BIDENT, null, 0,
				item(SpectrumItems.MALACHITE_BIDENT.get()), item(SpectrumItems.MOONSTONE_CORE.get()), item(SpectrumItems.PURE_PRISMARINE.get(), 8), item(SpectrumItems.STORM_STONE.get(), 4), item(SpectrumItems.MERMAIDS_GEM.get(), 4), item(SpectrumItems.WHITE_PIGMENT.get(), 16));
		malachite(output, registries, "malachite/fractal_glass_crest_bident", SpectrumItems.FRACTAL_GLASS_CREST_BIDENT.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_FRACTAL_GLASS_CREST_BIDENT, null, 0,
				item(SpectrumItems.MALACHITE_BIDENT.get()), item(SpectrumItems.MOONSTONE_CORE.get()), item(SpectrumItems.PURE_PRISMARINE.get(), 8), item(Items.ECHO_SHARD, 4), item(SpectrumItems.MERMAIDS_GEM.get(), 4), item(SpectrumItems.WHITE_PIGMENT.get(), 16));
		malachite(output, registries, "malachite/glass_crest_crossbow", SpectrumItems.GLASS_CREST_CROSSBOW.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_CROSSBOW, null, 0,
				item(SpectrumItems.MALACHITE_CROSSBOW.get()), item(SpectrumItems.MOONSTONE_CORE.get()), item(SpectrumItems.PURE_REDSTONE.get(), 8), item(SpectrumItems.STAR_FRAGMENT.get(), 4), item(SpectrumItems.WHITE_PIGMENT.get(), 16));
		malachite(output, registries, "malachite/glass_crest_ultra_greatsword", SpectrumItems.GLASS_CREST_ULTRA_GREATSWORD.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_ULTRA_GREATSWORD, null, 0,
				item(SpectrumItems.MALACHITE_ULTRA_GREATSWORD.get()), item(SpectrumItems.MOONSTONE_CORE.get()), item(SpectrumItems.PURE_NETHERITE_SCRAP.get(), 8), item(Items.NETHER_STAR), item(SpectrumItems.WHITE_PIGMENT.get(), 16));
		malachite(output, registries, "malachite/glass_crest_workstaff", SpectrumItems.GLASS_CREST_WORKSTAFF.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_GLASS_CREST_WORKSTAFF, null, 0,
				item(SpectrumItems.MALACHITE_WORKSTAFF.get()), item(SpectrumItems.MOONSTONE_CORE.get()), item(SpectrumItems.PURE_DIAMOND.get(), 8), enchantedBook(registries, SpectrumEnchantmentKeys.RESONANCE, 1, true), item(SpectrumItems.WHITE_PIGMENT.get(), 16));
		malachite(output, registries, "malachite/malachite_bident", SpectrumItems.MALACHITE_BIDENT.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_MALACHITE_TOOLS, Enchantments.IMPALING, 6,
				item(Items.TRIDENT), item(SpectrumItems.PURE_MALACHITE.get(), 8), item(SpectrumItems.PURE_QUARTZ.get(), 8), item(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 4), item(SpectrumItems.MOONSTONE_POWDER.get(), 8));
		malachite(output, registries, "malachite/malachite_crossbow", SpectrumItems.MALACHITE_CROSSBOW.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_MALACHITE_TOOLS, Enchantments.PIERCING, 5,
				item(Items.CROSSBOW), item(SpectrumItems.PURE_MALACHITE.get(), 8), item(SpectrumItems.PURE_QUARTZ.get(), 8), item(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 4), item(SpectrumItems.MOONSTONE_POWDER.get(), 8));
		malachite(output, registries, "malachite/malachite_ultra_greatsword", SpectrumItems.MALACHITE_ULTRA_GREATSWORD.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_MALACHITE_TOOLS, Enchantments.SWEEPING_EDGE, 4,
				item(Items.DIAMOND_SWORD), item(SpectrumItems.PURE_MALACHITE.get(), 8), item(SpectrumItems.PURE_QUARTZ.get(), 8), item(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 4), item(SpectrumItems.MOONSTONE_POWDER.get(), 8));
		malachite(output, registries, "malachite/malachite_workstaff", SpectrumItems.MALACHITE_WORKSTAFF.get(), SpectrumAdvancements.UNLOCKS_MALACHITE_MALACHITE_TOOLS, Enchantments.FORTUNE, 4,
				item(Items.DIAMOND_PICKAXE), item(Items.DIAMOND_AXE), item(Items.DIAMOND_SHOVEL), item(SpectrumItems.PURE_MALACHITE.get(), 8), item(SpectrumItems.PURE_QUARTZ.get(), 8), item(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 4), item(SpectrumItems.MOONSTONE_POWDER.get(), 8));

		trinket(output, "ashen_circlet", SpectrumItems.ASHEN_CIRCLET.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_ASHEN_CIRCLET, item(SpectrumItems.FANCIFUL_CIRCLET.get()), item(SpectrumItems.STRATINE_GEM.get()), item(SpectrumItems.NEOLITH.get(), 4), item(SpectrumItems.ORANGE_PIGMENT.get(), 16));
		trinket(output, "azure_dike_belt", SpectrumItems.AZURE_DIKE_BELT.get(), SpectrumAdvancements.UNLOCK_AZURE_DIKE_BELT, item(SpectrumItems.FANCIFUL_BELT.get()), item(SpectrumItems.RAW_AZURITE.get(), 32), item(SpectrumItems.BLUE_PIGMENT.get(), 16));
		trinket(output, "azure_dike_ring", SpectrumItems.AZURE_DIKE_RING.get(), SpectrumAdvancements.UNLOCK_AZURE_DIKE_RING, item(SpectrumItems.FANCIFUL_TUFF_RING.get()), item(SpectrumItems.RAW_AZURITE.get(), 32), item(SpectrumItems.BLUE_PIGMENT.get(), 16));
		shrine("trinkets/azuresque_dike_core").time(1200).experience(20).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(item(SpectrumItems.DOWNSTONE_FRAGMENTS.get(), 4), item(SpectrumItems.AETHER_VESTIGES.get()), item(SpectrumItems.MOONSTONE_CORE.get()), item(SpectrumItems.PURE_AZURITE.get(), 16), item(SpectrumItems.BLUE_PIGMENT.get(), 16))
				.result(SpectrumItems.AZURESQUE_DIKE_CORE.get()).requiredAdvancement(SpectrumAdvancements.UNLOCK_AZURESQUE_DIKE_CORE).save(output, null);
		trinket(output, "circlet_of_arrogance", SpectrumItems.CIRCLET_OF_ARROGANCE.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_CIRCLET_OF_ARROGANCE, item(SpectrumItems.FANCIFUL_CIRCLET.get()), item(SpectrumItems.PURE_MALACHITE.get(), 8), item(SpectrumItems.BLOOD_ORCHID_PETAL.get(), 4), item(SpectrumItems.MOONSTONE_POWDER.get(), 8), item(SpectrumItems.RED_PIGMENT.get(), 16));
		trinket(output, "cotton_cloud_boots", SpectrumItems.COTTON_CLOUD_BOOTS.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_COTTON_CLOUD_BOOTS, item(Items.LEATHER_BOOTS), item(SpectrumItems.STARDUST.get(), 16), item(Items.PHANTOM_MEMBRANE, 4), item(SpectrumItems.BROWN_PIGMENT.get(), 16));
		trinket(output, "gleaming_pin", SpectrumItems.GLEAMING_PIN.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_GLEAMING_PIN, item(SpectrumBlocks.POLISHED_CALCITE.get(), 4), item(SpectrumItems.STAR_FRAGMENT.get()), item(SpectrumItems.STARDUST.get(), 16), item(SpectrumItems.YELLOW_PIGMENT.get(), 16));
		trinket(output, "gloves_of_dawns_grasp", SpectrumItems.GLOVES_OF_DAWNS_GRASP.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_GLOVES_OF_DAWNS_GRASP, item(SpectrumItems.FANCIFUL_GLOVES.get()), item(SpectrumItems.NEOLITH.get(), 8), item(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 16), item(SpectrumItems.GREEN_PIGMENT.get(), 8));
		trinket(output, "greater_potion_pendant", SpectrumItems.GREATER_POTION_PENDANT.get(), SpectrumAdvancements.UNLOCK_GREATER_POTION_PENDANT, item(SpectrumItems.FANCIFUL_PENDANT.get()), item(SpectrumItems.PALTAERIA_GEM.get(), 3), item(Items.GLASS, 4), item(SpectrumItems.PINK_PIGMENT.get(), 16));
		trinket(output, "heartsingers_reward", SpectrumItems.HEARTSINGERS_REWARD.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_HEARTSINGERS_REWARD, item(SpectrumItems.FANCIFUL_TUFF_RING.get()), item(SpectrumBlocks.FOUR_LEAF_CLOVER.get(), 2), item(SpectrumItems.PINK_PIGMENT.get(), 16));
		trinket(output, "jeopardant", SpectrumItems.JEOPARDANT.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_JEOPARDANT, item(SpectrumItems.FANCIFUL_TUFF_RING.get()), item(SpectrumItems.STRATINE_GEM.get()), item(Items.LAPIS_LAZULI, 6), item(SpectrumItems.RED_PIGMENT.get(), 16));
		trinket(output, "laurels_of_serenity", SpectrumItems.LAURELS_OF_SERENITY.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_LAURELS_OF_SERENITY, item(SpectrumItems.FANCIFUL_PENDANT.get()), item(SpectrumItems.NECTARDEW_BURGEON.get()), item(SpectrumItems.NIGHTDEW_SPROUT.get(), 3), item(SpectrumItems.STAR_FRAGMENT.get(), 2), item(SpectrumItems.PURE_QUARTZ.get(), 2));
		trinket(output, "lesser_potion_pendant", SpectrumItems.LESSER_POTION_PENDANT.get(), SpectrumAdvancements.UNLOCK_LESSER_POTION_PENDANT, item(SpectrumItems.FANCIFUL_PENDANT.get()), item(SpectrumItems.STRATINE_GEM.get()), item(Items.GLASS, 4), item(SpectrumItems.PINK_PIGMENT.get(), 16));
		shrine("trinkets/neat_ring").time(12000).experience(8).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(item(SpectrumItems.FANCIFUL_BISMUTH_RING.get()), item(SpectrumBlocks.PURE_GOLD_BLOCK.get(), 64), item(SpectrumItems.MOONSTONE_SHARD.get(), 64), item(SpectrumBlocks.RESONANT_LILY.get()))
				.result(SpectrumItems.NEAT_RING.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_TRINKETS_NEAT_RING).noCraftingFinishedEffects()
				.effects(SpectrumWorldEffects.PLAY_GLASS_BREAKING_SOUND, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.LIGHTNING_ON_SHRINE, WorldEffect.NOTHING, SpectrumWorldEffects.EXPLOSIONS_AND_LIGHTNING_AROUND_SHRINE, SpectrumWorldEffects.EXPLOSIONS_AND_LIGHTNING_AROUND_SHRINE, SpectrumWorldEffects.EXPLOSIONS_AND_LIGHTNING_AROUND_SHRINE, WorldEffect.NOTHING), SpectrumWorldEffects.RIDICULOUSLY_SQUEAKY_FART).save(output, registries);
		shrine("trinkets/pigment_palette").time(1800).experience(8).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(tag(ItemTags.PLANKS, 4), item(SpectrumItems.RAW_AZURITE.get(), 4), tag(SpectrumItemTags.PIGMENTS, 16))
				.result(SpectrumItems.PIGMENT_PALETTE.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_TRINKETS_PIGMENT_PALETTE).save(output, registries);
		trinket(output, "puff_circlet", SpectrumItems.PUFF_CIRCLET.get(), SpectrumAdvancements.UNLOCK_PUFF_CIRCLET, item(SpectrumItems.FANCIFUL_CIRCLET.get()), item(SpectrumItems.PALTAERIA_GEM.get()), item(Items.WIND_CHARGE, 8), item(SpectrumItems.PURE_AZURITE.get(), 8), item(SpectrumItems.MOONSTONE_SHARD.get(), 16), item(SpectrumItems.WHITE_PIGMENT.get(), 16));
		trinket(output, "radiance_pin", SpectrumItems.RADIANCE_PIN.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_RADIANCE_PIN, item(SpectrumBlocks.POLISHED_CALCITE.get(), 4), item(SpectrumItems.STAR_FRAGMENT.get()), item(SpectrumItems.SHIMMERSTONE_GEM.get(), 16), item(SpectrumItems.BLUE_PIGMENT.get(), 8));
		shrine("trinkets/ring_of_aerial_grace").time(1200).experience(4).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(item(SpectrumItems.FANCIFUL_BISMUTH_RING.get()), item(Items.POPPED_CHORUS_FRUIT, 8), item(SpectrumItems.PALTAERIA_FRAGMENTS.get(), 8), item(SpectrumItems.PALTAERIA_GEM.get()))
				.result(SpectrumItems.RING_OF_AERIAL_GRACE.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_AERIAL_GRACE).save(output, registries);
		trinket(output, "ring_of_denser_steps", SpectrumItems.RING_OF_DENSER_STEPS.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_DENSER_STEPS, item(SpectrumItems.FANCIFUL_TUFF_RING.get()), tag(Tags.Items.GEMS_QUARTZ, 8), item(SpectrumItems.STRATINE_FRAGMENTS.get(), 8), item(SpectrumItems.STRATINE_GEM.get()));
		trinket(output, "ring_of_pursuit", SpectrumItems.RING_OF_PURSUIT.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_RING_OF_PURSUIT, item(SpectrumItems.FANCIFUL_BISMUTH_RING.get()), item(SpectrumItems.INCANDESCENT_ESSENCE.get(), 8), item(SpectrumItems.PYRITE_CHUNK.get(), 4), item(SpectrumItems.MAGENTA_PIGMENT.get(), 16));
		trinket(output, "seven_league_boots", SpectrumItems.SEVEN_LEAGUE_BOOTS.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_SEVEN_LEAGUE_BOOTS, item(Items.LEATHER_BOOTS), item(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), item(Items.PHANTOM_MEMBRANE), item(SpectrumItems.PURPLE_PIGMENT.get(), 16));
		trinket(output, "shieldgrasp_amulet", SpectrumItems.SHIELDGRASP_AMULET.get(), SpectrumAdvancements.UNLOCK_SHIELDGRASP_AMULET, item(SpectrumItems.FANCIFUL_PENDANT.get()), item(SpectrumItems.RAW_AZURITE.get(), 32), item(SpectrumItems.BLUE_PIGMENT.get(), 16));
		trinket(output, "take_off_belt", SpectrumItems.TAKE_OFF_BELT.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_TAKE_OFF_BELT, item(SpectrumItems.FANCIFUL_BELT.get()), item(Items.RABBIT_FOOT), item(SpectrumItems.STORM_STONE.get(), 2), item(SpectrumItems.YELLOW_PIGMENT.get(), 16));
		shrine("trinkets/totem_pendant").time(600).experience(4).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(item(SpectrumItems.FANCIFUL_PENDANT.get()), item(Items.TOTEM_OF_UNDYING), item(SpectrumItems.MOONSTRUCK_NECTAR.get()), item(SpectrumItems.NEOLITH.get(), 2), item(SpectrumItems.BLUE_PIGMENT.get(), 16))
				.result(SpectrumItems.TOTEM_PENDANT.get()).requiredAdvancement(SpectrumAdvancements.UNLOCKS_TRINKETS_TOTEM_PENDANT).save(output, registries);
		trinket(output, "weeping_circlet", SpectrumItems.WEEPING_CIRCLET.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_WEEPING_CIRCLET, item(SpectrumItems.FANCIFUL_CIRCLET.get()), item(Items.HEART_OF_THE_SEA), item(SpectrumItems.MERMAIDS_GEM.get(), 8), item(Items.COPPER_INGOT, 4), item(SpectrumItems.LIGHT_BLUE_PIGMENT.get(), 16));
		trinket(output, "whispy_circlet", SpectrumItems.WHISPY_CIRCLET.get(), SpectrumAdvancements.UNLOCKS_TRINKETS_WHISPY_CIRCLET, item(SpectrumItems.FANCIFUL_CIRCLET.get()), item(SpectrumItems.NIGHTDEW_SPROUT.get(), 2), item(Items.PHANTOM_MEMBRANE, 4), item(SpectrumItems.BROWN_PIGMENT.get(), 16));

		shrine("vanilla/diamond_horse_armor").group("horse_armor").time(200).experience(1).fluid(Fluids.WATER)
				.ingredients(item(Items.DIAMOND, 6), item(Items.LEATHER, 6), tag(ItemTags.WOOL, 2), tag(SpectrumItemTags.GEMS_TOPAZ, 3))
				.result(Items.DIAMOND_HORSE_ARMOR).requiredAdvancement(SpectrumAdvancements.CREATE_ONYX).save(output, registries);
		shrine("vanilla/gilded_blackstone").time(200).experience(0.25F).fluid(Fluids.LAVA)
				.ingredients(item(Items.BLACKSTONE), item(Items.GOLD_INGOT)).result(Items.GILDED_BLACKSTONE).save(output, registries);
		shrine("vanilla/golden_horse_armor").group("horse_armor").time(200).experience(1).fluid(Fluids.WATER)
				.ingredients(item(Items.GOLD_INGOT, 6), item(Items.LEATHER, 6), tag(ItemTags.WOOL, 2), tag(SpectrumItemTags.GEMS_CITRINE, 3))
				.result(Items.GOLDEN_HORSE_ARMOR).requiredAdvancement(SpectrumAdvancements.CREATE_ONYX).save(output, registries);
		shrine("vanilla/netherite_ingot").time(1200).experience(4).fluid(Fluids.LAVA)
				.ingredients(item(Items.NETHERITE_SCRAP), item(Items.GOLD_INGOT), item(SpectrumItems.MIDNIGHT_ABERRATION.get())).result(Items.NETHERITE_INGOT)
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_RESOURCES_NETHERITE_INGOT)
				.effects(WorldEffect.NOTHING, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE), SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE)
				.description("spectrum.recipe.fusion_shrine.explanation.netherite_ingot").save(output, registries);
		shrine("vanilla/pure_netherite_ingot").time(1200).experience(1).fluid(SpectrumFluids.DRAGONROT.get())
				.ingredients(item(SpectrumItems.PURE_NETHERITE_SCRAP.get()), item(SpectrumItems.PURE_GOLD.get())).result(Items.NETHERITE_INGOT)
				.requiredAdvancement(SpectrumAdvancements.LATEGAME_COLLECT_PURE_RESOURCE)
				.effects(WorldEffect.NOTHING, List.of(WorldEffect.NOTHING, SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE), SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE).save(output, registries);

		weatherRecipe(output, "clear", SpectrumAdvancements.UNLOCKS_WEATHER_CLEAR, Items.SUNFLOWER, WeatherPredicate.RAIN, List.of(), SpectrumWorldEffects.WEATHER_CLEAR);
		weatherRecipe(output, "rain", SpectrumAdvancements.UNLOCKS_WEATHER_RAIN, SpectrumItems.MERMAIDS_GEM.get(), WeatherPredicate.CLEAR_SKY, List.of(), SpectrumWorldEffects.WEATHER_RAIN);
		weatherRecipe(output, "thunder", SpectrumAdvancements.UNLOCKS_WEATHER_THUNDER, SpectrumItems.STORM_STONE.get(), WeatherPredicate.NOT_THUNDER, List.of(SpectrumWorldEffects.LIGHTNING_ON_SHRINE, SpectrumWorldEffects.LIGHTNING_AROUND_SHRINE), SpectrumWorldEffects.WEATHER_THUNDER);

		advancementSync(output, "leave_all_parties", List.of(item(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), item(Items.SHEARS), item(Items.GHAST_TEAR), item(Items.COPPER_INGOT, 16)),
				List.of("/execute as @a[distance=..8] at @s run particle minecraft:happy_villager ~ ~ ~ 0.3 0.4 0.3 0 2", SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, "/execute as @a[distance=..8] at @s run particle minecraft:angry_villager ~ ~ ~ 0.3 0.9 0.3 0 1"),
				"/spectrum advancement_sync clear @a[distance=..8]", "advancement_sync_clear");
		advancementSync(output, "sync_all_once", List.of(item(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), item(Items.CAKE), item(Items.EMERALD, 4), item(Items.GOLD_INGOT, 16)),
				List.of("/execute as @a[distance=..8] at @s run particle minecraft:happy_villager ~ ~ ~ 0.3 0.4 0.3 0 2", SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, "/execute as @a[distance=..8] at @s run particle minecraft:trial_spawner_detection ~ ~ ~ 0.3 0.9 0.3 0 3"),
				"/spectrum advancement_sync create @a[distance=..8] ALL_ONCE", "advancement_sync_all_once");
		advancementSync(output, "sync_all_persistent", List.of(item(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), item(Items.ECHO_SHARD), item(Items.EMERALD, 8), item(Items.GOLD_INGOT, 32)),
				List.of("/execute as @a[distance=..8] at @s run particle minecraft:happy_villager ~ ~ ~ 0.3 0.4 0.3 0 2", SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, "/execute as @a[distance=..8] at @s run particle minecraft:sculk_soul ~ ~ ~ 0.3 0.9 0.3 0 3"),
				"/spectrum advancement_sync create @a[distance=..8] ALL_PERSISTENT", "advancement_sync_all_persistent");
		advancementSync(output, "sync_spectrum_once", List.of(item(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), item(Items.CAKE), item(Items.EMERALD, 4), item(SpectrumItems.SHIMMERSTONE_GEM.get(), 16)),
				List.of("/execute as @a[distance=..8] at @s run particle minecraft:happy_villager ~ ~ ~ 0.3 0.4 0.3 0 2", SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, "/execute as @a[distance=..8] at @s run particle minecraft:trial_spawner_detection ~ ~ ~ 0.3 0.9 0.3 0 3"),
				"/spectrum advancement_sync create @a[distance=..8] SPECTRUM_ONCE", "advancement_sync_spectrum_once");
		advancementSync(output, "sync_spectrum_persistent", List.of(item(SpectrumBlocks.FOUR_LEAF_CLOVER.get()), item(Items.ECHO_SHARD), item(Items.EMERALD, 8), item(SpectrumItems.SHIMMERSTONE_GEM.get(), 32)),
				List.of("/execute as @a[distance=..8] at @s run particle minecraft:happy_villager ~ ~ ~ 0.3 0.4 0.3 0 2", SpectrumWorldEffects.VISUAL_EXPLOSIONS_ON_SHRINE, "/execute as @a[distance=..8] at @s run particle minecraft:sculk_soul ~ ~ ~ 0.3 0.9 0.3 0 3"),
				"/spectrum advancement_sync create @a[distance=..8] SPECTRUM_PERSISTENT", "advancement_sync_spectrum_persistent");
	}

	private static void bedrock(RecipeOutput output, HolderLookup.Provider registries, String path, String group, ItemLike input, ItemLike result, ResourceKey<Enchantment> enchantment, int enchantmentLevel, IngredientStack... ingredients) {
		List<IngredientStack> recipeIngredients = new ArrayList<>();
		recipeIngredients.add(item(input));
		recipeIngredients.addAll(List.of(ingredients));
		var recipe = shrine("bedrock/" + path).group(group).time(1200).experience(16).fluid(SpectrumFluids.MIDNIGHT_SOLUTION.get()).copyComponents()
				.ingredients(recipeIngredients.toArray(IngredientStack[]::new)).result(result).requiredAdvancement(SpectrumAdvancements.UNLOCKS_EQUIPMENT_BEDROCK_TOOLS);
		if (enchantment != null) {
				recipe.resultEnchanted(result, enchantment, enchantmentLevel, registries);
		}
		recipe.save(output, registries);
	}

	private static void malachite(RecipeOutput output, HolderLookup.Provider registries, String path, ItemLike result, ResourceLocation advancement, ResourceKey<Enchantment> enchantment, int enchantmentLevel, IngredientStack... ingredients) {
		var recipe = shrine(path).time(1200).experience(16).fluid(SpectrumFluids.LIQUID_CRYSTAL.get()).copyComponents()
				.ingredients(ingredients).result(result).requiredAdvancement(advancement);
		if (enchantment != null) {
				recipe.resultEnchanted(result, enchantment, enchantmentLevel, registries);
		}
		recipe.save(output, registries);
	}

	private static void trinket(RecipeOutput output, String name, ItemLike result, ResourceLocation advancement, IngredientStack... ingredients) {
		shrine("trinkets/" + name).time(600).experience(2).fluid(SpectrumFluids.LIQUID_CRYSTAL.get())
				.ingredients(ingredients).result(result).requiredAdvancement(advancement).save(output, null);
	}

	private static void weatherRecipe(RecipeOutput output, String weather, ResourceLocation advancement, ItemLike ingredient, WeatherPredicate condition, List<?> duringEffects, WorldEffect finishEffect) {
		shrine("weather/" + weather).time(160).fluid(Fluids.WATER).ingredients(item(ingredient))
				.requiredAdvancement(advancement).worldCondition(null, null, condition)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, duringEffects, finishEffect)
				.description("spectrum.recipe.fusion_shrine.explanation.weather_" + weather).save(output, null);
	}

	private static void advancementSync(RecipeOutput output, String path, List<IngredientStack> ingredients, List<?> during, String finishCommand, String description) {
		shrine("advancement/" + path).time(200).fluid(Fluids.LAVA).ingredients(ingredients.toArray(IngredientStack[]::new))
				.requiredAdvancement(SpectrumAdvancements.UNLOCKS_ADVANCEMENT_SYNCING)
				.effects(SpectrumWorldEffects.SINGLE_VISUAL_EXPLOSION_ON_SHRINE, during, commandEffect(finishCommand))
				.description("spectrum.recipe.fusion_shrine.explanation." + description).save(output, null);
	}

	private static WorldEffect commandEffect(String command) {
		return new WorldEffect.CommandRecipeWorldEffect(command);
	}

	private static FusionShrineRecipeBuilder shrine(String path) {
		return new FusionShrineRecipeBuilder(path);
	}

	private static IngredientStack item(ItemLike item) {
		return item(item, 1);
	}

	private static IngredientStack item(ItemLike item, int count) {
		return IngredientStack.ofItems(item.asItem(), count);
	}

	private static IngredientStack tag(TagKey<Item> tag, int count) {
		return IngredientStack.ofTag(tag, count);
	}

	private static IngredientStack tag(TagKey<Item> tag) {
		return tag(tag, 1);
	}

	private static IngredientStack enchantedBook(HolderLookup.Provider registries, ResourceKey<Enchantment> enchantmentKey, int minLevel, boolean addPreview) {
		Holder<Enchantment> enchantment = registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantmentKey);
		var predicate = ItemEnchantmentsPredicate.storedEnchantments(List.of(new EnchantmentPredicate(enchantment, MinMaxBounds.Ints.atLeast(minLevel))));
		Map<ItemSubPredicate.Type<?>, ItemSubPredicate> subPredicates = Map.of(ItemSubPredicates.STORED_ENCHANTMENTS, predicate);
		DataComponentPatch previewComponents = DataComponentPatch.EMPTY;
		if (addPreview) {
			ItemEnchantments.Mutable storedEnchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
			storedEnchantments.set(enchantment, minLevel);
			previewComponents = DataComponentPatch.builder().set(DataComponents.STORED_ENCHANTMENTS, storedEnchantments.toImmutable()).build();
		}
		return new IngredientStack(Ingredient.of(Items.ENCHANTED_BOOK), DataComponentPredicate.EMPTY, subPredicates, previewComponents, 1);
	}

	private static ItemStack resultStack(ItemLike item, int count) {
		return new ItemStack(item, count);
	}

	private static Optional<ResourceLocation> optionalLocation(ResourceLocation id) {
		return Optional.ofNullable(id);
	}

	private static final class FusionShrineRecipeBuilder {
		private final String path;
		private String group = "";
		private ResourceLocation requiredAdvancement;
		private ResourceLocation revealSecretAdvancement;
		private List<IngredientStack> ingredients = List.of();
		private FluidIngredient fluid = FluidIngredient.empty();
		private ItemStack result = ItemStack.EMPTY;
		private float experience;
		private int time = 200;
		private boolean disableYieldUpgrades;
		private boolean playCraftingFinishedEffects = true;
		private boolean copyComponents;
		private List<WorldConditionsPredicate> worldConditions = List.of();
		private WorldEffect.CraftingWorldEffects effects = WorldEffect.CraftingWorldEffects.FUSION_SHRINE_DEFAULT;
		private Component description = Component.empty();

		private FusionShrineRecipeBuilder(String path) {
			this.path = path;
		}

		private FusionShrineRecipeBuilder group(String group) {
			this.group = group;
			return this;
		}

		private FusionShrineRecipeBuilder time(int time) {
			this.time = time;
			return this;
		}

		private FusionShrineRecipeBuilder experience(float experience) {
			this.experience = experience;
			return this;
		}

		private FusionShrineRecipeBuilder fluid(Fluid fluid) {
			this.fluid = FluidIngredient.of(fluid);
			return this;
		}

		private FusionShrineRecipeBuilder ingredients(IngredientStack... ingredients) {
			this.ingredients = List.of(ingredients);
			return this;
		}

		private FusionShrineRecipeBuilder result(ItemLike item) {
			return result(item, 1);
		}

		private FusionShrineRecipeBuilder result(ItemLike item, int count) {
			this.result = resultStack(item, count);
			return this;
		}

		private FusionShrineRecipeBuilder resultEnchanted(ItemLike item, ResourceKey<Enchantment> enchantmentKey, int level, HolderLookup.Provider registries) {
			ItemStack stack = resultStack(item, 1);
			Holder<Enchantment> enchantment = registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantmentKey);
			ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
			enchantments.set(enchantment, level);
			stack.set(DataComponents.ENCHANTMENTS, enchantments.toImmutable());
			this.result = stack;
			return this;
		}

		private FusionShrineRecipeBuilder resultSocketed(ItemLike item) {
			this.result = resultStack(item, 1);
			this.result.set(SpectrumDataComponentTypes.SOCKETED.get(), net.minecraft.util.Unit.INSTANCE);
			return this;
		}

		private FusionShrineRecipeBuilder resultGlintAndRarity(ItemLike item, Rarity rarity) {
			this.result = resultStack(item, 1);
			this.result.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
			this.result.set(DataComponents.RARITY, rarity);
			return this;
		}

		private FusionShrineRecipeBuilder requiredAdvancement(ResourceLocation advancement) {
			this.requiredAdvancement = advancement;
			return this;
		}

		private FusionShrineRecipeBuilder revealSecretAdvancement(ResourceLocation advancement) {
			this.revealSecretAdvancement = advancement;
			return this;
		}

		private FusionShrineRecipeBuilder copyComponents() {
			this.copyComponents = true;
			return this;
		}

		private FusionShrineRecipeBuilder noCraftingFinishedEffects() {
			this.playCraftingFinishedEffects = false;
			return this;
		}

		private FusionShrineRecipeBuilder worldCondition(TimeHelper.TimeOfDay timeOfDay, MoonPhasePredicate moonPhase, WeatherPredicate weather) {
			Optional<TimeOfDayPredicate> timePredicate = Optional.ofNullable(timeOfDay)
					.map(time -> new TimeOfDayPredicate(time, MinMaxBounds.Ints.between(time.from, time.to - 1)));
			this.worldConditions = List.of(new WorldConditionsPredicate(
					Optional.ofNullable(moonPhase), timePredicate, Optional.ofNullable(weather), Optional.empty(),
					Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
			));
			return this;
		}

		private FusionShrineRecipeBuilder effects(WorldEffect start, List<?> during, WorldEffect finish) {
			List<WorldEffect> duringEffects = during.stream().map(effect -> {
				if (effect instanceof WorldEffect worldEffect) {
					return worldEffect;
				}
				if (effect instanceof String command && command.startsWith("/")) {
					return commandEffect(command);
				}
				throw new IllegalArgumentException("Expected a registered world effect or a command, got " + effect);
			}).toList();
			this.effects = new WorldEffect.CraftingWorldEffects(start, duringEffects, finish);
			return this;
		}

		private FusionShrineRecipeBuilder description(String translationKey) {
			this.description = Component.translatable(translationKey);
			return this;
		}

		private void save(RecipeOutput output, HolderLookup.Provider registries) {
			FusionShrineRecipe recipe = new FusionShrineRecipe(
					group, optionalLocation(requiredAdvancement), optionalLocation(revealSecretAdvancement), List.of(), ingredients, fluid, result,
					experience, time, disableYieldUpgrades, playCraftingFinishedEffects, copyComponents, worldConditions, effects, description
			);
			output.accept(ResourceLocation.fromNamespaceAndPath("spectrum", "fusion_shrine/" + path), recipe, null);
		}
	}
}