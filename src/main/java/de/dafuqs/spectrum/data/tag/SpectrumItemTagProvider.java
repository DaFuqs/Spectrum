package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumItemTagProvider extends SpectrumTagsProvider<Item> {

	public SpectrumItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:item")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addCommonTags();
		addAdAstraTags();
		addCuriosTags();
		addFarmersDelightTags();
		addMalumTags();
		addModernIndustrializationTags();
		addMoonlightTags();
		addOriginsTags();
		addSupplementariesTags();
		addTheBumblezoneTags();
		addThingsTags();
		addVanitySlotsTags();
		addZenithTags();
	}

	private void addMinecraftTags() {
		addTag(ItemTags.ANVIL, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BEDROCK_ANVIL.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.ARROWS, false, appender -> {
			appender.addTag(SpectrumItemTags.GLASS_ARROWS);
		});
		addTag(ItemTags.AXES, false, appender -> {
			appender.addTag(SpectrumItemTags.AXES);
		});
		addTag(ItemTags.AXOLOTL_FOOD, false, appender -> {
			appender.add(SpectrumItems.BUCKET_OF_ERASER.getKey());
		});
		addTag(ItemTags.BEACON_PAYMENT_ITEMS, false, appender -> {
			appender.addTag(SpectrumItemTags.PURE_RESOURCES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.AMETHYST_SHARD).orElseThrow());
			appender.add(SpectrumItems.TOPAZ_SHARD.getKey());
			appender.add(SpectrumItems.CITRINE_SHARD.getKey());
			appender.add(SpectrumItems.ONYX_SHARD.getKey());
			appender.add(SpectrumItems.MOONSTONE_SHARD.getKey());
			appender.add(SpectrumItems.SPECTRAL_SHARD.getKey());
		});
		addTag(ItemTags.BEDS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RESPLENDENT_BED.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.BOOKSHELF_BOOKS, false, appender -> {
			appender.addTag(SpectrumItemTags.COOKBOOKS);
			appender.add(SpectrumItems.GILDED_BOOK.getKey());
			appender.add(SpectrumItems.GUIDEBOOK.getKey());
		});
		addTag(ItemTags.BREAKS_DECORATED_POTS, false, appender -> {
			appender.addTag(SpectrumItemTags.BIDENTS);
		});
		addTag(ItemTags.BUTTONS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.CAT_FOOD, false, appender -> {
			appender.add(SpectrumItems.KOI.getKey());
			appender.add(SpectrumItems.CRAWFISH.getKey());
		});
		addTag(ItemTags.CHEST_ARMOR, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_CHESTPLATE.getKey());
			appender.add(SpectrumItems.FEROCIOUS_CHESTPLATE.getKey());
		});
		addTag(ItemTags.CLUSTER_MAX_HARVESTABLES, false, appender -> {
			appender.addTag(SpectrumItemTags.WORKSTAFFS);
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.add(SpectrumItems.TENDER_PICKAXE.getKey());
			appender.add(SpectrumItems.LUCKY_PICKAXE.getKey());
			appender.add(SpectrumItems.RESONANT_PICKAXE.getKey());
			appender.add(SpectrumItems.OBLIVION_PICKAXE.getKey());
			appender.add(SpectrumItems.BEDROCK_PICKAXE.getKey());
		});
		addTag(ItemTags.COAL_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_COAL_ORE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.COMPASSES, false, appender -> {
			appender.add(SpectrumItems.MYSTERIOUS_COMPASS.getKey());
		});
		addTag(ItemTags.COPPER_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_COPPER_ORE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.COW_FOOD, false, appender -> {
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
		});
		addTag(ItemTags.CREEPER_IGNITERS, false, appender -> {
			appender.add(SpectrumItems.DOOMBLOOM_SEED.getKey());
			appender.add(SpectrumItems.PRIMORDIAL_LIGHTER.getKey());
		});
		addTag(ItemTags.DIAMOND_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_DIAMOND_ORE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.DIRT, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLUSH.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.OVERGROWN_SLUSH.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.EMERALD_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_EMERALD_ORE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.BOW_ENCHANTABLE, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_BOW.getKey());
		});
		addTag(ItemTags.CROSSBOW_ENCHANTABLE, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_CROSSBOW.getKey());
			appender.add(SpectrumItems.MALACHITE_CROSSBOW.getKey());
			appender.add(SpectrumItems.GLASS_CREST_CROSSBOW.getKey());
		});
		addTag(ItemTags.DURABILITY_ENCHANTABLE, false, appender -> {
			appender.addTag(SpectrumItemTags.BIDENTS);
			appender.addTag(SpectrumItemTags.FISHING_RODS);
			appender.add(SpectrumItems.ENDER_SPLICE.getKey());
			appender.add(SpectrumItems.MALACHITE_CROSSBOW.getKey());
			appender.add(SpectrumItems.GLASS_CREST_CROSSBOW.getKey());
			appender.remove(SpectrumItems.BEDROCK_PICKAXE.getKey());
			appender.remove(SpectrumItems.BEDROCK_AXE.getKey());
			appender.remove(SpectrumItems.BEDROCK_SWORD.getKey());
			appender.remove(SpectrumItems.BEDROCK_HOE.getKey());
			appender.remove(SpectrumItems.BEDROCK_SHEARS.getKey());
			appender.remove(SpectrumItems.BEDROCK_FISHING_ROD.getKey());
			appender.remove(SpectrumItems.BEDROCK_HELMET.getKey());
			appender.remove(SpectrumItems.BEDROCK_CHESTPLATE.getKey());
			appender.remove(SpectrumItems.BEDROCK_LEGGINGS.getKey());
			appender.remove(SpectrumItems.BEDROCK_BOOTS.getKey());
		});
		addTag(ItemTags.FISHING_ENCHANTABLE, false, appender -> {
			appender.addTag(SpectrumItemTags.FISHING_RODS);
		});
		addTag(ItemTags.MINING_ENCHANTABLE, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_SHEARS.getKey());
		});
		addTag(ItemTags.SWORD_ENCHANTABLE, false, appender -> {
			appender.add(SpectrumItems.DRAGON_TALON.getKey());
		});
		addTag(ItemTags.TRIDENT_ENCHANTABLE, false, appender -> {
			appender.add(SpectrumItems.MALACHITE_BIDENT.getKey());
			appender.add(SpectrumItems.FEROCIOUS_GLASS_CREST_BIDENT.getKey());
			appender.add(SpectrumItems.FRACTAL_GLASS_CREST_BIDENT.getKey());
		});
		addTag(ItemTags.VANISHING_ENCHANTABLE, false, appender -> {
			appender.addTag(SpectrumItemTags.BEDROCK_EQUIPMENT);
			appender.addTag(SpectrumItemTags.BEDROCK_ARMOR);
		});
		addTag(ItemTags.FENCE_GATES, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_FENCE_GATES);
			appender.addTag(SpectrumItemTags.NOXWOOD_FENCE_GATES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_FENCE_GATE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.FISHES, false, appender -> {
			appender.add(SpectrumItems.KOI.getKey());
			appender.add(SpectrumItems.CRAWFISH.getKey());
		});
		addTag(ItemTags.FOOT_ARMOR, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_BOOTS.getKey());
			appender.add(SpectrumItems.OREAD_BOOTS.getKey());
		});
		addTag(ItemTags.FOX_FOOD, false, appender -> {
			appender.add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey());
		});
		addTag(ItemTags.FREEZE_IMMUNE_WEARABLES, false, appender -> {
			appender.addTag(SpectrumItemTags.BEDROCK_ARMOR);
		});
		addTag(ItemTags.FROG_FOOD, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SLIME_BALL).orElseThrow());
		});
		addTag(ItemTags.GOAT_FOOD, false, appender -> {
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
		});
		addTag(ItemTags.GOLD_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_GOLD_ORE.get().asItem()).orElseThrow());
		});
		addTag(tag("minecraft:grass_blocks"), false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_GRASS_BLOCKS);
		});
		addTag(ItemTags.HEAD_ARMOR, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_HELMET.getKey());
			appender.add(SpectrumItems.FETCHLING_HELMET.getKey());
		});
		addTag(ItemTags.HOES, false, appender -> {
			appender.addTag(SpectrumItemTags.HOES);
		});
		addTag(ItemTags.HOGLIN_FOOD, false, appender -> {
			appender.addTag(SpectrumItemTags.NOXSHROOMS);
		});
		addTag(ItemTags.HORSE_FOOD, false, appender -> {
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
			appender.add(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey());
		});
		addTag(ItemTags.HORSE_TEMPT_ITEMS, false, appender -> {
			appender.add(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey());
		});
		addTag(ItemTags.IRON_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_IRON_ORE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.LAPIS_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_LAPIS_ORE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.LEAVES, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_LEAVES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADE_VINE_PETAL_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_LEAVES.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.LECTERN_BOOKS, false, appender -> {
			appender.add(SpectrumItems.GUIDEBOOK.getKey());
		});
		addTag(ItemTags.LEG_ARMOR, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_LEGGINGS.getKey());
			appender.add(SpectrumItems.SYLPH_LEGGINGS.getKey());
		});
		addTag(ItemTags.LLAMA_FOOD, false, appender -> {
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
		});
		addTag(ItemTags.LOGS_THAT_BURN, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_LOGS);
			appender.addTag(SpectrumItemTags.NOXCAP_STEMS);
			appender.addTag(SpectrumItemTags.WEEPING_GALA_LOGS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_LOG.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.MEAT, false, appender -> {
			appender.add(SpectrumItems.TRIPLE_MEAT_POT_STEW.getKey());
			appender.add(SpectrumItems.DRAGONBONE_BROTH.getKey());
			appender.add(SpectrumItems.LIZARD_MEAT.getKey());
			appender.add(SpectrumItems.COOKED_LIZARD_MEAT.getKey());
		});
		addTag(ItemTags.NOTE_BLOCK_TOP_INSTRUMENTS, false, appender -> {
			appender.addTag(SpectrumItemTags.MOB_HEADS);
		});
		addTag(ItemTags.OCELOT_FOOD, false, appender -> {
			appender.add(SpectrumItems.KOI.getKey());
		});
		addTag(ItemTags.PARROT_FOOD, false, appender -> {
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
		});
		addTag(ItemTags.PARROT_POISONOUS_FOOD, false, appender -> {
			appender.add(SpectrumItems.FRESH_CHOCOLATE.getKey());
			appender.add(SpectrumItems.HOT_CHOCOLATE.getKey());
			appender.add(SpectrumItems.LE_FISHE_AU_CHOCOLAT.getKey());
		});
		addTag(ItemTags.PICKAXES, false, appender -> {
			appender.addTag(SpectrumItemTags.PICKAXES);
		});
		addTag(ItemTags.PIGLIN_LOVED, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_gold_head")));
			appender.add(SpectrumItems.GILDED_BOOK.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_GOLD_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_GOLD_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GOLD_CLUSTER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.PURE_GOLD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_GOLD_BLOCK.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GLISTERING_MELON.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.GLISTERING_MELON_SEEDS.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GLISTERING_SHOOTING_STAR.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.GOLDEN_BRISTLE_TEA.getKey());
		});
		addTag(ItemTags.PLANKS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_PLANKS);
			appender.addTag(SpectrumItemTags.NOXWOOD_PLANKS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_PLANKS.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.RABBIT_FOOD, false, appender -> {
			appender.add(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey());
		});
		addTag(ItemTags.REDSTONE_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_REDSTONE_ORE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.SAPLINGS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_SAPLINGS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.OMINOUS_SAPLING.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_SPRIG.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.SHEEP_FOOD, false, appender -> {
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
		});
		addTag(ItemTags.SHOVELS, false, appender -> {
			appender.addTag(SpectrumItemTags.SHOVELS);
		});
		addTag(ItemTags.SIGNS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_HANGING_SIGNS);
			appender.addTag(SpectrumItemTags.COLORED_SIGNS);
			appender.addTag(SpectrumItemTags.NOXWOOD_HANGING_SIGNS);
			appender.addTag(SpectrumItemTags.NOXWOOD_SIGNS);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:weeping_gala_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:weeping_gala_sign")));
		});
		addTag(ItemTags.SKULLS, false, appender -> {
			appender.addTag(SpectrumItemTags.MOB_HEADS);
		});
		addTag(ItemTags.SLABS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMOOTH_BASALT_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASAL_MARBLE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_SHALE_CLAY_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_SLAB.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.SMALL_FLOWERS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RESONANT_LILY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMARANTH_BUSHEL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLOOD_ORCHID.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.DOOMBLOOM_SEED.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SWEET_PEA.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.APRICOTTI.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HUMMING_BELL.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.SNIFFER_FOOD, false, appender -> {
			appender.add(SpectrumItems.GLASS_PEACH.getKey());
		});
		addTag(ItemTags.STAIRS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_STAIRS);
			appender.addTag(SpectrumItemTags.NOXWOOD_STAIRS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMOOTH_BASALT_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASAL_MARBLE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_SHALE_CLAY_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_STAIRS.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.STONE_BUTTONS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.STONE_CRAFTING_MATERIALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.STONE_TOOL_MATERIALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.SWORDS, false, appender -> {
			appender.addTag(SpectrumItemTags.SWORDS);
		});
		addTag(tag("minecraft:tools"), false, appender -> {
			appender.addTag(SpectrumItemTags.BIDENTS);
		});
		addTag(ItemTags.TRIMMABLE_ARMOR, false, appender -> {
			appender.remove(SpectrumItems.BEDROCK_HELMET.getKey());
			appender.remove(SpectrumItems.BEDROCK_CHESTPLATE.getKey());
			appender.remove(SpectrumItems.BEDROCK_LEGGINGS.getKey());
			appender.remove(SpectrumItems.BEDROCK_BOOTS.getKey());
		});
		addTag(ItemTags.WALLS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMOOTH_BASALT_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASAL_MARBLE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_TILE_WALL.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.WOODEN_BUTTONS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_BUTTONS);
			appender.addTag(SpectrumItemTags.NOXWOOD_BUTTONS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_BUTTON.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.WOODEN_DOORS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_DOORS);
			appender.addTag(SpectrumItemTags.NOXWOOD_DOORS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_DOOR.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.WOODEN_FENCES, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_FENCES);
			appender.addTag(SpectrumItemTags.NOXWOOD_FENCES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_FENCE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.WOODEN_PRESSURE_PLATES, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_PRESSURE_PLATES);
			appender.addTag(SpectrumItemTags.NOXWOOD_PRESSURE_PLATES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_PRESSURE_PLATE.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.WOODEN_SLABS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_SLABS);
			appender.addTag(SpectrumItemTags.NOXWOOD_SLABS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_SLAB.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.WOODEN_STAIRS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_STAIRS);
			appender.addTag(SpectrumItemTags.NOXWOOD_STAIRS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_STAIRS.get().asItem()).orElseThrow());
		});
		addTag(ItemTags.WOODEN_TRAPDOORS, false, appender -> {
			appender.addTag(SpectrumItemTags.COLORED_TRAPDOORS);
			appender.addTag(SpectrumItemTags.NOXWOOD_TRAPDOORS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_TRAPDOOR.get().asItem()).orElseThrow());
		});
	}




	private void addSpectrumTags() {
		addTag(SpectrumItemTags.ALCOHOLS, false, appender -> {
			appender.addTag(SpectrumItemTags.DRINKABLE_SPIRITS);
			appender.add(SpectrumItems.PURE_ALCOHOL.getKey());
			appender.add(SpectrumItems.CHRYSOCOLLA.getKey());
		});
		addTag(SpectrumItemTags.AMETHYST_CRYSTALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SMALL_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MEDIUM_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LARGE_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.AMETHYST_CLUSTER).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.AMETHYST_SHARD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.AMETHYST_BLOCK).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BUDDING_AMETHYST).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_AMETHYST.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.AMETHYST_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_AMETHYST_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_AMETHYST_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.AXES, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_AXE.getKey());
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.add(SpectrumItems.MALACHITE_WORKSTAFF.getKey());
			appender.add(SpectrumItems.GLASS_CREST_WORKSTAFF.getKey());
		});
		addTag(SpectrumItemTags.AZURITE_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AZURITE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_AZURITE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_AZURITE_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.BASAL_MARBLES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASAL_MARBLE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASAL_MARBLE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASAL_MARBLE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASAL_MARBLE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE_BRICK_WALL.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.BASALTS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_PRESSURE_PLATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_BASALT_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_BASALT_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMOOTH_BASALT_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMOOTH_BASALT_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_CREST.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_POLISHED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NOTCHED_POLISHED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BASALT_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASALT_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_CHISELED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_CHISELED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_CHISELED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_CHISELED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_CHISELED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_ENGRAVED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_ENGRAVED_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WHITE_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GRAY_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACK_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BROWN_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RED_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ORANGE_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.YELLOW_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIME_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GREEN_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CYAN_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLUE_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURPLE_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MAGENTA_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PINK_SYMBOLIC_BASALT.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.BEDROCK_ARMOR, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_HELMET.getKey());
			appender.add(SpectrumItems.BEDROCK_CHESTPLATE.getKey());
			appender.add(SpectrumItems.BEDROCK_LEGGINGS.getKey());
			appender.add(SpectrumItems.BEDROCK_BOOTS.getKey());
		});
		addTag(SpectrumItemTags.BEDROCK_EQUIPMENT, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_PICKAXE.getKey());
			appender.add(SpectrumItems.BEDROCK_AXE.getKey());
			appender.add(SpectrumItems.BEDROCK_SHOVEL.getKey());
			appender.add(SpectrumItems.BEDROCK_SWORD.getKey());
			appender.add(SpectrumItems.BEDROCK_HOE.getKey());
			appender.add(SpectrumItems.BEDROCK_BOW.getKey());
			appender.add(SpectrumItems.BEDROCK_CROSSBOW.getKey());
			appender.add(SpectrumItems.BEDROCK_SHEARS.getKey());
			appender.add(SpectrumItems.BEDROCK_FISHING_ROD.getKey());
		});
		addTag(SpectrumItemTags.BIDENTS, false, appender -> {
			appender.add(SpectrumItems.MALACHITE_BIDENT.getKey());
			appender.add(SpectrumItems.FEROCIOUS_GLASS_CREST_BIDENT.getKey());
			appender.add(SpectrumItems.FRACTAL_GLASS_CREST_BIDENT.getKey());
		});
		addTag(SpectrumItemTags.BLACK_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:black_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_black_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_black_wood")));
		});
		addTag(SpectrumItemTags.BLACKSLAG_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_COAL_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_COPPER_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_IRON_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_GOLD_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_DIAMOND_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_REDSTONE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_LAPIS_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_EMERALD_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_AMETHYST_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_CITRINE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TOPAZ_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_ONYX_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_MOONSTONE_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.BLACKSLAGS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COBBLED_BLACKSLAG_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_BLACKSLAG_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_BLACKSLAG_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BLACKSLAG_PRESSURE_PLATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_POLISHED_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ANCIENT_CHISELED_POLISHED_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.INFESTED_BLACKSLAG.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.BLUE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_blue_wood")));
		});
		addTag(SpectrumItemTags.BROWN_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:brown_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_brown_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_brown_wood")));
		});
		addTag(SpectrumItemTags.BUDDING_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BUDDING_AMETHYST).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_CITRINE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_ONYX.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_MOONSTONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_TOPAZ.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.CALCITES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_PRESSURE_PLATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_CALCITE_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_CALCITE_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_CREST.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_POLISHED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NOTCHED_POLISHED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CALCITE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CALCITE_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_CHISELED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_CHISELED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_CHISELED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_CHISELED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_CHISELED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_ENGRAVED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_ENGRAVED_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WHITE_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIGHT_GRAY_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GRAY_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACK_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BROWN_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RED_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ORANGE_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.YELLOW_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIME_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GREEN_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CYAN_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIGHT_BLUE_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLUE_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURPLE_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MAGENTA_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PINK_SYMBOLIC_CALCITE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.CHESTNUT_NOXCAP_STEMS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.CHISELED_GEMSTONE_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_AMETHYST.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_CITRINE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_ONYX.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_MOONSTONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHISELED_TOPAZ.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.CITRINE_CRYSTALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_CITRINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_CITRINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_CITRINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.CITRINE_SHARD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_CITRINE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_CITRINE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.CITRINE_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_CITRINE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_CITRINE_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.CLOVERS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CLOVER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FOUR_LEAF_CLOVER.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.COLOR_PICKERS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COLOR_PICKER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.VINTAGE_COLOR_PICKER.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.COLORED_BUTTONS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_DOORS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_FENCE_GATES, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_FENCES, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_GRASS_BLOCKS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_HANGING_SIGNS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_LEAVES, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_LOGS, false, appender -> {
			appender.addTag(SpectrumItemTags.BLACK_LOGS);
			appender.addTag(SpectrumItemTags.BLUE_LOGS);
			appender.addTag(SpectrumItemTags.BROWN_LOGS);
			appender.addTag(SpectrumItemTags.CYAN_LOGS);
			appender.addTag(SpectrumItemTags.GRAY_LOGS);
			appender.addTag(SpectrumItemTags.GREEN_LOGS);
			appender.addTag(SpectrumItemTags.LIGHT_BLUE_LOGS);
			appender.addTag(SpectrumItemTags.LIGHT_GRAY_LOGS);
			appender.addTag(SpectrumItemTags.LIME_LOGS);
			appender.addTag(SpectrumItemTags.MAGENTA_LOGS);
			appender.addTag(SpectrumItemTags.ORANGE_LOGS);
			appender.addTag(SpectrumItemTags.PINK_LOGS);
			appender.addTag(SpectrumItemTags.PURPLE_LOGS);
			appender.addTag(SpectrumItemTags.RED_LOGS);
			appender.addTag(SpectrumItemTags.WHITE_LOGS);
			appender.addTag(SpectrumItemTags.YELLOW_LOGS);
		});
		addTag(SpectrumItemTags.COLORED_PLANKS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_PRESSURE_PLATES, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_SAPLINGS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_SHORT_GRASS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_SIGNS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_SLABS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_SPORE_BLOSSOMS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_STAIRS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_TALL_GRASS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_TRAPDOORS, false, appender -> {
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
		addTag(SpectrumItemTags.COLORED_WOOD, false, appender -> {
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
		addTag(SpectrumItemTags.COLORING_BLACKLISTED, false, appender -> {
		});
		addTag(SpectrumItemTags.COMING_SOON_TOOLTIP, false, appender -> {
			appender.add(SpectrumItems.ARTISTS_PALETTE.getKey());
			appender.add(SpectrumItems.SPECTRAL_SHARD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.OMINOUS_SAPLING.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_ROOTS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_LOG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_HEART.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SACRED_SOIL.get().asItem()).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:monstrosity_head")));
		});
		addTag(SpectrumItemTags.COMMON_MEATS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COOKED_BEEF).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COOKED_MUTTON).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COOKED_CHICKEN).orElseThrow());
		});
		addTag(SpectrumItemTags.GLOW_VISION_GOGGLES_CONSUMABLE, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GLOW_INK_SAC).orElseThrow());
		});
		addTag(SpectrumItemTags.NATURES_STAFF_CONSUMABLE, false, appender -> {
			appender.add(SpectrumItems.VEGETAL.getKey());
		});
		addTag(SpectrumItemTags.RADIANCE_STAFF_CONSUMABLE, false, appender -> {
			appender.add(SpectrumItems.SHIMMERSTONE_GEM.getKey());
		});
		addTag(SpectrumItemTags.COOKBOOKS, false, appender -> {
			appender.add(SpectrumItems.BREWERS_HANDBOOK.getKey());
			appender.add(SpectrumItems.IMBRIFER_COOKBOOK.getKey());
			appender.add(SpectrumItems.IMPERIAL_COOKBOOK.getKey());
			appender.add(SpectrumItems.MELOCHITES_COOKBOOK_VOL_1.getKey());
			appender.add(SpectrumItems.MELOCHITES_COOKBOOK_VOL_2.getKey());
			appender.add(SpectrumItems.POISONERS_HANDBOOK.getKey());
		});
		addTag(SpectrumItemTags.CRAWFISH_FOOD, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MUD).orElseThrow());
		});
		addTag(SpectrumItemTags.CROSSBOWS, false, appender -> {
			appender.add(SpectrumItems.MALACHITE_CROSSBOW.getKey());
			appender.add(SpectrumItems.BEDROCK_CROSSBOW.getKey());
			appender.add(SpectrumItems.GLASS_CREST_CROSSBOW.getKey());
		});
		addTag(SpectrumItemTags.CRYSTALLARIEUM_GROWABLE_BUDS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_MALACHITE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_MALACHITE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_BISMUTH_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_BISMUTH_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_AZURITE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_AZURITE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_BLOODSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_BLOODSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_COAL_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_COAL_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_COPPER_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_COPPER_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_DIAMOND_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_DIAMOND_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_EMERALD_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_EMERALD_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_GLOWSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_GLOWSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_GOLD_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_GOLD_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_IRON_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_IRON_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_LAPIS_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_LAPIS_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_NETHERITE_SCRAP_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_NETHERITE_SCRAP_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_ECHO_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_ECHO_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_PRISMARINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_PRISMARINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_QUARTZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_QUARTZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_REDSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_REDSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:small_zinc_bud")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:large_zinc_bud")));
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
		addTag(SpectrumItemTags.CRYSTALLARIEUM_GROWABLE_CLUSTERS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MALACHITE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BISMUTH_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AZURITE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLOODSTONE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COAL_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COPPER_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DIAMOND_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EMERALD_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GLOWSTONE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GOLD_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IRON_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LAPIS_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NETHERITE_SCRAP_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ECHO_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRISMARINE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.QUARTZ_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.REDSTONE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:zinc_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:certus_quartz_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:fluix_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:globette_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:globette_end_cluster")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:globette_nether_cluster")));
		});
		addTag(SpectrumItemTags.CYAN_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cyan_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_cyan_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_cyan_wood")));
		});
		addTag(SpectrumItemTags.DRAGONBONE_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DRAGONBONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_DRAGONBONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_SHINGLES.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.DRAGONJAGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_red_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_yellow_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_pink_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_purple_dragonjag")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_black_dragonjag")));
		});
		addTag(SpectrumItemTags.DRINKABLE_SPIRITS, false, appender -> {
			appender.add(SpectrumItems.JADE_WINE.getKey());
			appender.add(SpectrumItems.INFUSED_BEVERAGE.getKey());
			appender.add(SpectrumItems.SUSPICIOUS_BREW.getKey());
			appender.add(SpectrumItems.REPRISE.getKey());
			appender.add(SpectrumItems.FREIGEIST.getKey());
			appender.add(SpectrumItems.MORCHELLA.getKey());
			appender.add(SpectrumItems.AQUA_REGIA.getKey());
			appender.add(SpectrumItems.BRISTLE_MEAD.getKey());
			appender.add(SpectrumItems.NECTERED_VIOGNIER.getKey());
		});
		addTag(SpectrumItemTags.DYES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BLACK_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BLUE_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BROWN_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CYAN_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GRAY_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GREEN_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LIGHT_BLUE_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LIGHT_GRAY_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LIME_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MAGENTA_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ORANGE_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PINK_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PURPLE_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.RED_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WHITE_DYE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.YELLOW_DYE).orElseThrow());
		});
		addTag(SpectrumItemTags.EBONY_NOXCAP_STEMS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.EMISSIVE, false, appender -> {
			appender.add(SpectrumItems.SHIMMERSTONE_GEM.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHIMMERSTONE_BLOCK.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.KNOWLEDGE_GEM.getKey());
			appender.add(SpectrumItems.STARDUST.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STARDUST_BLOCK.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.STAR_FRAGMENT.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.INCANDESCENT_AMALGAM.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.JADEITE_PETALS.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADEITE_LOTUS_FLOWER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.FROSTBITE_ESSENCE.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FROSTBITE_CRYSTAL.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.INCANDESCENT_ESSENCE.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLAZING_CRYSTAL.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.KNOWLEDGE_GEM.getKey());
			appender.add(SpectrumItems.MOONSTONE_SHARD.getKey());
			appender.add(SpectrumItems.MOONSTONE_POWDER.getKey());
			appender.add(SpectrumItems.AETHER_VESTIGES.getKey());
			appender.add(SpectrumItems.NECTAR_LANCE.getKey());
		});
		addTag(SpectrumItemTags.ENCHANTABLE_BIG_CATCH, false, appender -> {
			appender.addTag(ItemTags.FISHING_ENCHANTABLE);
		});
		addTag(SpectrumItemTags.ENCHANTABLE_CLOVERS_FAVOR, false, appender -> {
			appender.addTag(ItemTags.SWORD_ENCHANTABLE);
			appender.addTag(SpectrumItemTags.BIDENTS);
			appender.addOptionalTag(ResourceLocation.parse("malum:scythe"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_DISARMING, false, appender -> {
			appender.addTag(ItemTags.WEAPON_ENCHANTABLE);
		});
		addTag(SpectrumItemTags.ENCHANTABLE_EXUBERANCE, false, appender -> {
			appender.addTag(ItemTags.WEAPON_ENCHANTABLE);
			appender.addTag(ItemTags.MINING_LOOT_ENCHANTABLE);
			appender.addTag(ItemTags.TRIDENT_ENCHANTABLE);
			appender.addTag(SpectrumItemTags.FISHING_RODS);
			appender.addOptionalTag(ResourceLocation.parse("malum:scythe"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_FIRST_STRIKE, false, appender -> {
			appender.addTag(ItemTags.WEAPON_ENCHANTABLE);
			appender.addOptionalTag(ResourceLocation.parse("malum:scythe"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_FOUNDRY, false, appender -> {
			appender.addTag(ItemTags.MINING_LOOT_ENCHANTABLE);
			appender.addTag(SpectrumItemTags.FISHING_RODS);
		});
		addTag(SpectrumItemTags.ENCHANTABLE_IMPROVED_CRITICAL, false, appender -> {
			appender.addTag(ItemTags.WEAPON_ENCHANTABLE);
			appender.addOptionalTag(ResourceLocation.parse("malum:scythe"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_INDESTRUCTIBLE, false, appender -> {
			appender.addTag(ItemTags.DURABILITY_ENCHANTABLE);
			appender.getInternalBuilder().remove(TagEntry.optionalElement(ResourceLocation.parse("twilightforest:glass_sword")));
			appender.getInternalBuilder().remove(TagEntry.optionalElement(ResourceLocation.parse("witchery:death_protection_poppet")));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_INERTIA, false, appender -> {
			appender.addTag(ItemTags.MINING_LOOT_ENCHANTABLE);
			appender.add(SpectrumItems.DRACONIC_TWINSWORD.getKey());
			appender.add(SpectrumItems.DRAGON_TALON.getKey());
		});
		addTag(SpectrumItemTags.ENCHANTABLE_INEXORABLE, false, appender -> {
			appender.addTag(ItemTags.CHEST_ARMOR_ENCHANTABLE);
			appender.addTag(ItemTags.MINING_LOOT_ENCHANTABLE);
			appender.addTag(ItemTags.TRIDENT_ENCHANTABLE);
		});
		addTag(SpectrumItemTags.ENCHANTABLE_INVENTORY_INSERTION, false, appender -> {
			appender.addTag(ItemTags.MINING_ENCHANTABLE);
			appender.addTag(ItemTags.WEAPON_ENCHANTABLE);
			appender.addTag(ItemTags.BOW_ENCHANTABLE);
			appender.addTag(ItemTags.CROSSBOW_ENCHANTABLE);
			appender.addTag(ItemTags.TRIDENT_ENCHANTABLE);
			appender.addTag(SpectrumItemTags.FISHING_RODS);
			appender.addOptionalTag(ResourceLocation.parse("malum:scythe"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_PEST_CONTROL, false, appender -> {
			appender.addTag(ItemTags.MINING_LOOT_ENCHANTABLE);
		});
		addTag(SpectrumItemTags.ENCHANTABLE_RAZING, false, appender -> {
			appender.addTag(ItemTags.MINING_LOOT_ENCHANTABLE);
		});
		addTag(SpectrumItemTags.ENCHANTABLE_RESONANCE, false, appender -> {
			appender.addTag(ItemTags.MINING_ENCHANTABLE);
			appender.add(SpectrumItems.ENDER_SPLICE.getKey());
			appender.add(SpectrumItems.ARCHITECTS_STAFF.getKey());
			appender.add(SpectrumItems.OMNI_ACCELERATOR.getKey());
		});
		addTag(SpectrumItemTags.ENCHANTABLE_SERENDIPITY_REEL, false, appender -> {
			appender.addTag(ItemTags.FISHING_ENCHANTABLE);
		});
		addTag(SpectrumItemTags.ENCHANTABLE_SNIPING, false, appender -> {
			appender.addTag(ItemTags.CROSSBOW_ENCHANTABLE);
			appender.add(SpectrumItems.GLEAMING_PIN.getKey());
			appender.add(SpectrumItems.OMNI_ACCELERATOR.getKey());
		});
		addTag(SpectrumItemTags.ENCHANTABLE_STEADFAST, false, appender -> {
			appender.addTag(ItemTags.DURABILITY_ENCHANTABLE);
			appender.addTag(ItemTags.MINING_ENCHANTABLE);
			appender.addTag(ItemTags.VANISHING_ENCHANTABLE);
			appender.addOptionalTag(ResourceLocation.parse("trinkets:enchantable/enchantable"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_TIGHT_GRIP, false, appender -> {
			appender.addTag(ItemTags.SWORD_ENCHANTABLE);
			appender.addTag(ItemTags.AXES);
			appender.addOptionalTag(ResourceLocation.parse("malum:scythe"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_TREASURE_HUNTER, false, appender -> {
			appender.addTag(ItemTags.WEAPON_ENCHANTABLE);
			appender.addOptionalTag(ResourceLocation.parse("malum:scythe"));
		});
		addTag(SpectrumItemTags.ENCHANTABLE_VOIDING, false, appender -> {
			appender.addTag(ItemTags.MINING_LOOT_ENCHANTABLE);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BOTTOMLESS_BUNDLE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.ENCHANTABLE_BOOKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BOOK).orElseThrow());
			appender.add(SpectrumItems.GILDED_BOOK.getKey());
		});
		addTag(SpectrumItemTags.EXEMPT_FROM_RECIPE_DEBUG_CHECK, false, appender -> {
			appender.addTag(SpectrumItemTags.MOB_HEADS);
			appender.addTag(Tags.Items.BUDS);
			appender.addTag(Tags.Items.CLUSTERS);
			appender.addTag(Tags.Items.BUDDING_BLOCKS);
			appender.addTag(SpectrumItemTags.COLORED_SPORE_BLOSSOMS);
			appender.addTag(SpectrumItemTags.COLORED_GRASS_BLOCKS);
			appender.addTag(SpectrumItemTags.COLORED_SHORT_GRASS);
			appender.addTag(SpectrumItemTags.COLORED_TALL_GRASS);
			appender.addTag(SpectrumItemTags.ROCK_CANDY);
			appender.addTag(SpectrumItemTags.COLORED_LOGS);
			appender.addTag(SpectrumItemTags.COLORED_LEAVES);
			appender.addTag(SpectrumItemTags.ORES);
			appender.addTag(SpectrumItemTags.UNBREAKABLE_STRUCTURE_BLOCKS);
			appender.addTag(SpectrumItemTags.SPAWN_EGGS);
			appender.addTag(SpectrumItemTags.SHOOTING_STARS);
			appender.addTag(SpectrumItemTags.NOXCAP_STEMS);
			appender.addTag(SpectrumItemTags.NOXCAP_GILLS);
			appender.addTag(SpectrumItemTags.NOXCAP_BLOCKS);
			appender.addTag(SpectrumItemTags.DRAGONJAGS);
			appender.addTag(SpectrumItemTags.STAR_CANDIES);
			appender.addTag(Tags.Items.MUSIC_DISCS);
			appender.add(SpectrumItems.SUGAR_STICK.getKey());
			appender.add(SpectrumItems.TOPAZ_SUGAR_STICK.getKey());
			appender.add(SpectrumItems.AMETHYST_SUGAR_STICK.getKey());
			appender.add(SpectrumItems.CITRINE_SUGAR_STICK.getKey());
			appender.add(SpectrumItems.ONYX_SUGAR_STICK.getKey());
			appender.add(SpectrumItems.MOONSTONE_SUGAR_STICK.getKey());
			appender.add(SpectrumItems.ROCK_CANDY.getKey());
			appender.add(SpectrumItems.TOPAZ_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.AMETHYST_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.CITRINE_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.ONYX_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.MOONSTONE_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.PEDESTAL_TIER_1_STRUCTURE_PLACER.getKey());
			appender.add(SpectrumItems.PEDESTAL_TIER_2_STRUCTURE_PLACER.getKey());
			appender.add(SpectrumItems.PEDESTAL_TIER_3_STRUCTURE_PLACER.getKey());
			appender.add(SpectrumItems.FUSION_SHRINE_STRUCTURE_PLACER.getKey());
			appender.add(SpectrumItems.ENCHANTER_STRUCTURE_PLACER.getKey());
			appender.add(SpectrumItems.SPIRIT_INSTILLER_STRUCTURE_PLACER.getKey());
			appender.add(SpectrumItems.CINDERHEARTH_STRUCTURE_PLACER.getKey());
			appender.add(SpectrumItems.MOONSTONE_CORE.getKey());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxshroom")));
			appender.add(SpectrumItems.HIBERNATING_JADE_VINE_BULB.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NEPHRITE_BLOSSOM_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GIANT_MOSS_BALL.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.SPECTRAL_SHARD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_LOG.get().asItem()).orElseThrow());
			appender.addTag(SpectrumItemTags.COOKBOOKS);
			appender.add(SpectrumItems.BOTTLE_OF_FORFEITURE.getKey());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:small_yellow_dragonjag")));
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADEITE_LOTUS_STEM.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.ASTROLOGER_BANNER_PATTERN.getKey());
			appender.add(SpectrumItems.DIVINATION_HEART.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACK_MATERIA.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.DOWNSTONE_FRAGMENTS.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SUSPICIOUS_BLACK_SLUDGE.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.LIZARD_MEAT.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BRISTLE_SPROUTS.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.DOOMBLOOM_SEED.getKey());
			appender.add(SpectrumItems.GLASS_PEACH.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DOWNSTONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CLOVER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.VINTAGE_COLOR_PICKER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLAZING_CRYSTAL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADEITE_LOTUS_FLOWER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey());
			appender.add(SpectrumItems.VELVET_ASTROLOGER_BANNER_PATTERN.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SNAPPING_IVY.get().asItem()).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxshroom")));
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WAXED_HUMMINGSTONE.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.GILDED_BOOK.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SACRED_SOIL.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.CREATIVE_INK_ASSORTMENT.getKey());
			appender.add(SpectrumItems.BLOOD_ORCHID_PETAL.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_SPRIG.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.POISONBLOOM_BANNER_PATTERN.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TILLED_SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_HEART.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CREATIVE_PARTICLE_SPAWNER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.QUITOXIC_REEDS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOSS_BALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.INFESTED_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FROSTBITE_CRYSTAL.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.DRAGONBONE_CHUNK.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_ROOTS.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.JADE_JELLY.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADEITE_LOTUS_BULB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BRIGHT_TWILL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ROCK_CRYSTAL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NEPHRITE_BLOSSOM_LEAVES.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.PRISM_SCALE.getKey());
			appender.add(SpectrumItems.MYCEYLON.getKey());
			appender.add(SpectrumItems.PRIMORDIAL_LIGHTER.getKey());
			appender.add(SpectrumItems.ALOE_LEAF.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_LEAVES.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.MILKY_RESIN.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ASHEN_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPLINTERSPAWN_INFESTED_SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_RIPPER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.BUCKET_OF_KOI.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SWEET_PEA.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.APRICOTTI.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HUMMING_BELL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SUSPICIOUS_ASH.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ANCIENT_CHISELED_POLISHED_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.DEEP_LIGHT_BANNER_PATTERN.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMARANTH_BUSHEL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.CHRYSOCOLLA.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACK_SLUDGE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_LOG.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.MYSTERIOUS_COMPASS.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.INVISIBLE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RADIATING_ENDER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WET_LAVA_SPONGE.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.KOI.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_DRAGONBONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SAWBLADE_GRASS.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.CRAWFISH.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHIMMEL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADE_TWILL.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.RESONANCE_SHARD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HUMMINGSTONE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SUSPICIOUS_ROTTEN_GROUND.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ROTTEN_GROUND.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HOVER_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.OVERGROWN_SLUSH.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TILLED_SLUSH.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HUMMINGSTONE.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.MERMAIDS_JAM.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.VARIA_SPROUT.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.AETHER_GRACED_NECTAR_GLOVES.getKey());
			appender.add(SpectrumItems.DRAGON_TALON.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPLINTERSPAWN_INFESTED_PYRITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.OVERGROWN_BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.MERMAIDS_GEM.getKey());
			appender.add(SpectrumItems.LOGO_BANNER_PATTERN.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DRAGONBONE.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.PYRITE_CHUNK.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SUSPICIOUS_SLUSH.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLUSH.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.ARTISTS_PALETTE.getKey());
			appender.add(SpectrumItems.BUCKET_OF_ERASER.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIRIT_SALLOW_LEAVES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LONGING_CHIMERA.get().asItem()).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxshroom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxshroom")));
		});
		addTag(SpectrumItemTags.FISHING_RODS, false, appender -> {
			appender.add(SpectrumItems.LAGOON_ROD.getKey());
			appender.add(SpectrumItems.MOLTEN_ROD.getKey());
			appender.add(SpectrumItems.BEDROCK_FISHING_ROD.getKey());
		});
		addTag(SpectrumItemTags.GEMSTONE_ARMOR, false, appender -> {
			appender.add(SpectrumItems.FETCHLING_HELMET.getKey());
			appender.add(SpectrumItems.FEROCIOUS_CHESTPLATE.getKey());
			appender.add(SpectrumItems.SYLPH_LEGGINGS.getKey());
			appender.add(SpectrumItems.OREAD_BOOTS.getKey());
		});
		addTag(SpectrumItemTags.GEMSTONE_BUDS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SMALL_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MEDIUM_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LARGE_AMETHYST_BUD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_CITRINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_CITRINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_CITRINE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_TOPAZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_TOPAZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_TOPAZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_ONYX_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_ONYX_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_ONYX_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_MOONSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_MOONSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_MOONSTONE_BUD.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.GEMSTONE_CLUSTERS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.AMETHYST_CLUSTER).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_CLUSTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_CLUSTER.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.GEMSTONE_GLASS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_GLASS.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.GEMSTONE_GLASS_PANES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_GLASS_PANE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_GLASS_PANE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_GLASS_PANE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_GLASS_PANE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_GLASS_PANE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.GEMSTONE_ORES, false, appender -> {
			appender.addTag(SpectrumItemTags.AMETHYST_ORES);
			appender.addTag(SpectrumItemTags.CITRINE_ORES);
			appender.addTag(SpectrumItemTags.TOPAZ_ORES);
			appender.addTag(SpectrumItemTags.ONYX_ORES);
			appender.addTag(SpectrumItemTags.MOONSTONE_ORES);
		});
		addTag(SpectrumItemTags.GEMSTONE_PILLARS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_PILLAR.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.GEMSTONE_POWDERS, false, appender -> {
			appender.add(SpectrumItems.AMETHYST_POWDER.getKey());
			appender.add(SpectrumItems.CITRINE_POWDER.getKey());
			appender.add(SpectrumItems.TOPAZ_POWDER.getKey());
			appender.add(SpectrumItems.ONYX_POWDER.getKey());
			appender.add(SpectrumItems.MOONSTONE_POWDER.getKey());
		});
		addTag(SpectrumItemTags.GEMSTONE_SHARDS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.AMETHYST_SHARD).orElseThrow());
			appender.add(SpectrumItems.CITRINE_SHARD.getKey());
			appender.add(SpectrumItems.TOPAZ_SHARD.getKey());
			appender.add(SpectrumItems.MOONSTONE_SHARD.getKey());
			appender.add(SpectrumItems.ONYX_SHARD.getKey());
		});
		addTag(SpectrumItemTags.GLASS_ARROWS, false, appender -> {
			appender.add(SpectrumItems.MALACHITE_GLASS_ARROW.getKey());
			appender.add(SpectrumItems.TOPAZ_GLASS_ARROW.getKey());
			appender.add(SpectrumItems.AMETHYST_GLASS_ARROW.getKey());
			appender.add(SpectrumItems.CITRINE_GLASS_ARROW.getKey());
			appender.add(SpectrumItems.ONYX_GLASS_ARROW.getKey());
			appender.add(SpectrumItems.MOONSTONE_GLASS_ARROW.getKey());
		});
		addTag(SpectrumItemTags.GLASS_CREST_EQUIPMENT, false, appender -> {
			appender.add(SpectrumItems.GLASS_CREST_WORKSTAFF.getKey());
			appender.add(SpectrumItems.GLASS_CREST_ULTRA_GREATSWORD.getKey());
			appender.add(SpectrumItems.GLASS_CREST_CROSSBOW.getKey());
			appender.add(SpectrumItems.FRACTAL_GLASS_CREST_BIDENT.getKey());
			appender.add(SpectrumItems.FEROCIOUS_GLASS_CREST_BIDENT.getKey());
		});
		addTag(SpectrumItemTags.GRAY_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_gray_wood")));
		});
		addTag(SpectrumItemTags.GREATSWORDS, false, appender -> {
			appender.add(SpectrumItems.MALACHITE_ULTRA_GREATSWORD.getKey());
			appender.add(SpectrumItems.GLASS_CREST_ULTRA_GREATSWORD.getKey());
		});
		addTag(SpectrumItemTags.GREEN_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:green_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_green_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_green_wood")));
		});
		addTag(SpectrumItemTags.HOES, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_HOE.getKey());
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.add(SpectrumItems.MALACHITE_WORKSTAFF.getKey());
			appender.add(SpectrumItems.GLASS_CREST_WORKSTAFF.getKey());
		});
		addTag(SpectrumItemTags.HUMMINGSTONES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HUMMINGSTONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WAXED_HUMMINGSTONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HUMMINGSTONE_GLASS.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.IDOLS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AXOLOTL_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BAT_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BEE_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLAZE_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CAT_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHICKEN_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COW_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CREEPER_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ENDER_DRAGON_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ENDERMAN_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ENDERMITE_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EVOKER_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FISH_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FOX_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GHAST_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GLOW_SQUID_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GOAT_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GUARDIAN_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HORSE_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ILLUSIONER_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.OCELOT_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PARROT_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PHANTOM_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PIGLIN_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PIGLIN_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLAR_BEAR_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PUFFERFISH_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RABBIT_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHEEP_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHULKER_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SILVERFISH_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SKELETON_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLIME_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SNOW_GOLEM_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SPIDER_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SQUID_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRAY_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIDER_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TURTLE_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WITCH_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WITHER_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WITHER_SKELETON_IDOL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ZOMBIE_IDOL.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.INK_CONTAINERS, false, appender -> {
			appender.add(SpectrumItems.INK_FLASK.getKey());
			appender.add(SpectrumItems.INK_ASSORTMENT.getKey());
			appender.add(SpectrumItems.CREATIVE_INK_ASSORTMENT.getKey());
			appender.add(SpectrumItems.PIGMENT_PALETTE.getKey());
			appender.add(SpectrumItems.ARTISTS_PALETTE.getKey());
		});
		addTag(SpectrumItemTags.IVORY_NOXCAP_STEMS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.KINDLING_FOOD, false, appender -> {
			appender.add(SpectrumItems.JADE_VINE_PETALS.getKey());
			appender.add(SpectrumItems.JADEITE_PETALS.getKey());
		});
		addTag(SpectrumItemTags.LEAN_MEATS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COOKED_RABBIT).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COOKED_PORKCHOP).orElseThrow());
		});
		addTag(SpectrumItemTags.LIGHT_BLUE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_blue_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_blue_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_blue_wood")));
		});
		addTag(SpectrumItemTags.LIGHT_GRAY_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:light_gray_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_gray_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_light_gray_wood")));
		});
		addTag(SpectrumItemTags.LIGHT_GREATSWORDS, false, appender -> {
			appender.add(SpectrumItems.KNOTTED_SWORD.getKey());
			appender.add(SpectrumItems.NECTAR_LANCE.getKey());
		});
		addTag(SpectrumItemTags.LIME_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:lime_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_lime_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_lime_wood")));
		});
		addTag(SpectrumItemTags.MAGENTA_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magenta_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_magenta_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_magenta_wood")));
		});
		addTag(SpectrumItemTags.MALACHITE_EQUIPMENT, false, appender -> {
			appender.add(SpectrumItems.MALACHITE_WORKSTAFF.getKey());
			appender.add(SpectrumItems.MALACHITE_ULTRA_GREATSWORD.getKey());
			appender.add(SpectrumItems.MALACHITE_CROSSBOW.getKey());
			appender.add(SpectrumItems.MALACHITE_BIDENT.getKey());
		});
		addTag(SpectrumItemTags.MALACHITE_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MALACHITE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_MALACHITE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_MALACHITE_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.MEMORY_BONDING_AGENTS, false, appender -> {
			appender.add(SpectrumItems.VEGETAL.getKey());
			appender.addTag(SpectrumItemTags.MEMORY_BONDING_AGENTS_CONCEALABLE);
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:mnemonic_fragment")));
		});
		addTag(SpectrumItemTags.MEMORY_BONDING_AGENTS_CONCEALABLE, false, appender -> {
			appender.add(SpectrumItems.NEOLITH.getKey());
		});
		addTag(SpectrumItemTags.MOB_HEADS_AXOLOTL_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_wild_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_cyan_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_gold_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:axolotl_leucistic_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_BOVINE_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cow_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_red_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_brown_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_EQUIDAE_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:donkey_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:horse_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mule_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_FISH_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pufferfish_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tropical_fish_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:salmon_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_FOX_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fox_red_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:fox_arctic_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_FROG_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_temperate_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_cold_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:frog_warm_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_GUARDIAN_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:elder_guardian_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:guardian_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_HOGLIN_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:hoglin_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zoglin_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_LIZARD_HEADS, false, appender -> {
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
		});
		addTag(SpectrumItemTags.MOB_HEADS_MOOSHROOM_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_red_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mooshroom_brown_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_PARROT_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_yellow_blue_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_gray_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_green_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:parrot_red_blue_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_SHULKER_HEADS, false, appender -> {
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
		});
		addTag(SpectrumItemTags.MOB_HEADS_SLIME_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slime_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:magma_cube_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_SPIDER_HEADS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:cave_spider_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:spider_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS_ZOMBIE_HEADS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ZOMBIE_HEAD).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:husk_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:drowned_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombie_villager_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:zombified_piglin_head")));
		});
		addTag(SpectrumItemTags.MOB_HEADS, false, appender -> {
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
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:armadillo_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:breeze_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bogged_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:marrow_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:splinterspawn_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:koi_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:crawfish_head")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:piglin_brute_head")));
		});
		addTag(SpectrumItemTags.MOONSTONE_CRYSTALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_MOONSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_MOONSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_MOONSTONE_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_CLUSTER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.MOONSTONE_SHARD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_MOONSTONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_MOONSTONE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.MOONSTONE_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_MOONSTONE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_MOONSTONE_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NIGHTDEW_HERBS, false, appender -> {
			appender.add(SpectrumItems.NIGHTDEW_SPROUT.getKey());
			appender.add(SpectrumItems.NECTARDEW_BURGEON.getKey());
		});
		addTag(SpectrumItemTags.NO_CINDERHEARTH_DOUBLING, false, appender -> {
			appender.addTag(ItemTags.STAIRS);
			appender.addTag(ItemTags.WALLS);
			appender.addTag(ItemTags.SLABS);
			appender.addTag(ItemTags.FENCES);
			appender.addTag(SpectrumItemTags.CALCITES);
			appender.addTag(SpectrumItemTags.BASALTS);
			appender.addTag(SpectrumItemTags.BLACKSLAGS);
			appender.addTag(SpectrumItemTags.SHALE_CLAYS);
			appender.addTag(SpectrumItemTags.DRAGONBONE_BLOCKS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WET_SPONGE).orElseThrow());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("c:dusts")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("c:small_dusts")));
		});
		addTag(SpectrumItemTags.NOXCAP_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXCAP_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXCAP_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXCAP_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXCAP_BLOCK.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXCAP_GILLS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXCAP_GILLS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXCAP_GILLS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXCAP_GILLS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXCAP_GILLS.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXCAP_STEMS, false, appender -> {
			appender.addTag(SpectrumItemTags.IVORY_NOXCAP_STEMS);
			appender.addTag(SpectrumItemTags.SLATE_NOXCAP_STEMS);
			appender.addTag(SpectrumItemTags.EBONY_NOXCAP_STEMS);
			appender.addTag(SpectrumItemTags.CHESTNUT_NOXCAP_STEMS);
		});
		addTag(SpectrumItemTags.NOXSHROOMS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxshroom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxshroom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxshroom")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxshroom")));
		});
		addTag(SpectrumItemTags.NOXWOOD, false, appender -> {
			appender.addTag(SpectrumItemTags.NOXWOOD_BUTTONS);
			appender.addTag(SpectrumItemTags.NOXWOOD_DOORS);
			appender.addTag(SpectrumItemTags.NOXWOOD_FENCE_GATES);
			appender.addTag(SpectrumItemTags.NOXWOOD_FENCES);
			appender.addTag(SpectrumItemTags.NOXWOOD_PLANKS);
			appender.addTag(SpectrumItemTags.NOXWOOD_PRESSURE_PLATES);
			appender.addTag(SpectrumItemTags.NOXWOOD_SLABS);
			appender.addTag(SpectrumItemTags.NOXWOOD_STAIRS);
			appender.addTag(SpectrumItemTags.NOXWOOD_TRAPDOORS);
			appender.addTag(SpectrumItemTags.NOXWOOD_AMPHORAS);
			appender.addTag(SpectrumItemTags.NOXWOOD_LANTERNS);
			appender.addTag(SpectrumItemTags.NOXCAP_BLOCKS);
			appender.addTag(SpectrumItemTags.NOXCAP_GILLS);
			appender.addTag(SpectrumItemTags.NOXCAP_STEMS);
			appender.addTag(SpectrumItemTags.STRIPPED_NOXCAP_HYPHAE);
			appender.addTag(SpectrumItemTags.STRIPPED_NOXCAP_STEMS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_light")));
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_light")));
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_light")));
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_lantern")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_light")));
		});
		addTag(SpectrumItemTags.NOXWOOD_AMPHORAS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_AMPHORA.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_AMPHORA.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_AMPHORA.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_AMPHORA.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_BUTTONS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_BUTTON.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_DOORS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_DOOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_DOOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_DOOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_DOOR.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_FENCE_GATES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_FENCE_GATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_FENCE_GATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_FENCE_GATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_FENCE_GATE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_FENCES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_FENCE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_FENCE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_FENCE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_FENCE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_HANGING_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_hanging_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_hanging_sign")));
		});
		addTag(SpectrumItemTags.NOXWOOD_LANTERNS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_LAMP.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_LAMP.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_LAMP.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_LAMP.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_PLANKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_PLANKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_PLANKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_PLANKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_PLANKS.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_PRESSURE_PLATES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_PRESSURE_PLATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_PRESSURE_PLATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_PRESSURE_PLATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_PRESSURE_PLATE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_SIGNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ivory_noxwood_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:slate_noxwood_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ebony_noxwood_sign")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:chestnut_noxwood_sign")));
		});
		addTag(SpectrumItemTags.NOXWOOD_SLABS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_SLAB.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_STAIRS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_STAIRS.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.NOXWOOD_TRAPDOORS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.IVORY_NOXWOOD_TRAPDOOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXWOOD_TRAPDOOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EBONY_NOXWOOD_TRAPDOOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CHESTNUT_NOXWOOD_TRAPDOOR.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.ONYX_CRYSTALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_ONYX_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_ONYX_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_ONYX_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_CLUSTER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.ONYX_SHARD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_ONYX.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_ONYX.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.ONYX_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_ONYX_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_ONYX_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.ORANGE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:orange_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_orange_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_orange_wood")));
		});
		addTag(SpectrumItemTags.ORES, false, appender -> {
			appender.addTag(SpectrumItemTags.BLACKSLAG_ORES);
			appender.addTag(SpectrumItemTags.GEMSTONE_ORES);
			appender.addTag(SpectrumItemTags.AZURITE_ORES);
			appender.addTag(SpectrumItemTags.SHIMMERSTONE_ORES);
			appender.addTag(SpectrumItemTags.MALACHITE_ORES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRATINE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PALTAERIA_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.PEDESTALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PEDESTAL_BASIC_AMETHYST.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PEDESTAL_BASIC_CITRINE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PEDESTAL_ALL_BASIC.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PEDESTAL_ONYX.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PEDESTAL_MOONSTONE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.PICKAXES, false, appender -> {
			appender.add(SpectrumItems.LUCKY_PICKAXE.getKey());
			appender.add(SpectrumItems.TENDER_PICKAXE.getKey());
			appender.add(SpectrumItems.OBLIVION_PICKAXE.getKey());
			appender.add(SpectrumItems.BEDROCK_PICKAXE.getKey());
			appender.add(SpectrumItems.RESONANT_PICKAXE.getKey());
			appender.add(SpectrumItems.DRAGONRENDING_PICKAXE.getKey());
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.add(SpectrumItems.MALACHITE_WORKSTAFF.getKey());
			appender.add(SpectrumItems.GLASS_CREST_WORKSTAFF.getKey());
		});
		addTag(SpectrumItemTags.PIGMENT_BLOCKS, false, appender -> {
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
		addTag(SpectrumItemTags.PIGMENTS, false, appender -> {
			appender.add(SpectrumItems.BLACK_PIGMENT.getKey());
			appender.add(SpectrumItems.BLUE_PIGMENT.getKey());
			appender.add(SpectrumItems.BROWN_PIGMENT.getKey());
			appender.add(SpectrumItems.CYAN_PIGMENT.getKey());
			appender.add(SpectrumItems.GRAY_PIGMENT.getKey());
			appender.add(SpectrumItems.GREEN_PIGMENT.getKey());
			appender.add(SpectrumItems.LIGHT_BLUE_PIGMENT.getKey());
			appender.add(SpectrumItems.LIGHT_GRAY_PIGMENT.getKey());
			appender.add(SpectrumItems.LIME_PIGMENT.getKey());
			appender.add(SpectrumItems.MAGENTA_PIGMENT.getKey());
			appender.add(SpectrumItems.ORANGE_PIGMENT.getKey());
			appender.add(SpectrumItems.PINK_PIGMENT.getKey());
			appender.add(SpectrumItems.PURPLE_PIGMENT.getKey());
			appender.add(SpectrumItems.RED_PIGMENT.getKey());
			appender.add(SpectrumItems.WHITE_PIGMENT.getKey());
			appender.add(SpectrumItems.YELLOW_PIGMENT.getKey());
		});
		addTag(SpectrumItemTags.PINK_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pink_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_pink_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_pink_wood")));
		});
		addTag(SpectrumItemTags.PLAYER_ATTRIBUTED_PLACEMENT, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLOCK_BREAKER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLOCK_PLACER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEMORY.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.POLISHED_GEMSTONE_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_PILLAR.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.POTION_PENDANTS, false, appender -> {
			appender.add(SpectrumItems.LESSER_POTION_PENDANT.getKey());
			appender.add(SpectrumItems.GREATER_POTION_PENDANT.getKey());
		});
		addTag(SpectrumItemTags.PURE_RESOURCE_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_AZURITE_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_MALACHITE_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_BLOODSTONE_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_COAL_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_IRON_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_GOLD_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_DIAMOND_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_EMERALD_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_REDSTONE_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_LAPIS_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_COPPER_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_QUARTZ_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_NETHERITE_SCRAP_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_ECHO_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_GLOWSTONE_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURE_PRISMARINE_BLOCK.get().asItem()).orElseThrow());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_certus_quartz_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_fluix_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_nether_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_end_block")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_zinc_block")));
		});
		addTag(SpectrumItemTags.PURE_RESOURCES, false, appender -> {
			appender.add(SpectrumItems.PURE_AZURITE.getKey());
			appender.add(SpectrumItems.PURE_MALACHITE.getKey());
			appender.add(SpectrumItems.PURE_BLOODSTONE.getKey());
			appender.add(SpectrumItems.PURE_COAL.getKey());
			appender.add(SpectrumItems.PURE_IRON.getKey());
			appender.add(SpectrumItems.PURE_GOLD.getKey());
			appender.add(SpectrumItems.PURE_DIAMOND.getKey());
			appender.add(SpectrumItems.PURE_EMERALD.getKey());
			appender.add(SpectrumItems.PURE_REDSTONE.getKey());
			appender.add(SpectrumItems.PURE_LAPIS.getKey());
			appender.add(SpectrumItems.PURE_COPPER.getKey());
			appender.add(SpectrumItems.PURE_QUARTZ.getKey());
			appender.add(SpectrumItems.PURE_NETHERITE_SCRAP.getKey());
			appender.add(SpectrumItems.PURE_GLOWSTONE.getKey());
			appender.add(SpectrumItems.PURE_PRISMARINE.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_certus_quartz")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_fluix")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_nether")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_globette_end")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pure_zinc")));
		});
		addTag(SpectrumItemTags.PURPLE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:purple_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_purple_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_purple_wood")));
		});
		addTag(SpectrumItemTags.PYRITE, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_PILE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_PLATING.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_TUBING.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_RELIEF.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_STACK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_PANELING.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE_VENT.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.PYRITE_CHUNK.getKey());
		});
		addTag(SpectrumItemTags.RAW_COMMON_MEATS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BEEF).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MUTTON).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CHICKEN).orElseThrow());
		});
		addTag(SpectrumItemTags.RAW_LEAN_MEATS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.RABBIT).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PORKCHOP).orElseThrow());
		});
		addTag(SpectrumItemTags.REAGENT_COMPLEX, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ECHO_SHARD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LAPIS_LAZULI).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.FERMENTED_SPIDER_EYE).orElseThrow());
			appender.add(SpectrumItems.AMETHYST_POWDER.getKey());
			appender.add(SpectrumItems.BEDROCK_DUST.getKey());
			appender.add(SpectrumItems.BISMUTH_FLAKE.getKey());
			appender.add(SpectrumItems.ASH_FLAKES.getKey());
			appender.add(SpectrumItems.PURE_LAPIS.getKey());
			appender.add(SpectrumItems.PURE_REDSTONE.getKey());
			appender.add(SpectrumItems.PURE_GLOWSTONE.getKey());
			appender.add(SpectrumItems.PURE_ECHO.getKey());
			appender.add(SpectrumItems.CITRINE_POWDER.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FOUR_LEAF_CLOVER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.JADEITE_PETALS.getKey());
			appender.add(SpectrumItems.FISSURE_PLUM.getKey());
			appender.add(SpectrumItems.MIDNIGHT_CHIP.getKey());
			appender.add(SpectrumItems.MOONSTONE_POWDER.getKey());
			appender.add(SpectrumItems.MOONSTRUCK_NECTAR.getKey());
			appender.add(SpectrumItems.NECTARDEW_BURGEON.getKey());
			appender.add(SpectrumItems.ONYX_POWDER.getKey());
			appender.add(SpectrumItems.NIGHTDEW_SPROUT.getKey());
			appender.add(SpectrumItems.NEOLITH.getKey());
			appender.add(SpectrumItems.PALTAERIA_FRAGMENTS.getKey());
			appender.add(SpectrumItems.PRICKLY_BAYLEAF.getKey());
			appender.add(SpectrumItems.QUITOXIC_POWDER.getKey());
			appender.add(SpectrumItems.RAW_AZURITE.getKey());
			appender.add(SpectrumItems.RAW_BLOODSTONE.getKey());
			appender.add(SpectrumItems.RAW_MALACHITE.getKey());
			appender.add(SpectrumItems.SHIMMERSTONE_GEM.getKey());
			appender.add(SpectrumItems.STAR_FRAGMENT.getKey());
			appender.add(SpectrumItems.STARDUST.getKey());
			appender.add(SpectrumItems.STORM_STONE.getKey());
			appender.add(SpectrumItems.STRATINE_FRAGMENTS.getKey());
			appender.add(SpectrumItems.TOPAZ_POWDER.getKey());
			appender.add(SpectrumItems.VEGETAL.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:blackest_lotus")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:least_black_lotus")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:black_lotus")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:blacker_lotus")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:life_essence")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:mana_powder")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:pixie_dust")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("hexcasting:charged_amethyst")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:void_salts")));
		});
		addTag(SpectrumItemTags.REAGENT_REAGENTS, false, appender -> {
			appender.addTag(SpectrumItemTags.REAGENT_SIMPLE);
			appender.addTag(SpectrumItemTags.REAGENT_COMPLEX);
		});
		addTag(SpectrumItemTags.REAGENT_SIMPLE, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.REDSTONE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GLOWSTONE_DUST).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GUNPOWDER).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.DRAGON_BREATH).orElseThrow());
		});
		addTag(SpectrumItemTags.RED_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:red_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_red_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_red_wood")));
		});
		addTag(SpectrumItemTags.REQUIRES_OMNI_ACCELERATOR_PVP_ENABLED, false, appender -> {
			appender.add(SpectrumItems.FREIGEIST.getKey());
			appender.add(SpectrumItems.ENCHANTMENT_CANVAS.getKey());
			appender.add(SpectrumItems.KNOWLEDGE_GEM.getKey());
			appender.add(SpectrumItems.CRAFTING_TABLET.getKey());
			appender.add(SpectrumItems.NECTARDEW_BURGEON.getKey());
			appender.add(SpectrumItems.EVERNECTAR.getKey());
		});
		addTag(SpectrumItemTags.RESPLENDENT_FEATHERS, false, appender -> {
			appender.add(SpectrumItems.RESPLENDENT_FEATHER.getKey());
		});
		addTag(SpectrumItemTags.ROCK_CANDY, false, appender -> {
			appender.add(SpectrumItems.ROCK_CANDY.getKey());
			appender.add(SpectrumItems.TOPAZ_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.AMETHYST_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.CITRINE_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.ONYX_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.MOONSTONE_ROCK_CANDY.getKey());
		});
		addTag(SpectrumItemTags.ROTTABLE_MEAT, false, appender -> {
			appender.addTag(ItemTags.MEAT);
			appender.remove(BuiltInRegistries.ITEM.getResourceKey(Items.ROTTEN_FLESH).orElseThrow());
		});
		addTag(SpectrumItemTags.SEMI_PERMEABLE_GLASS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TINTED_SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RADIANT_SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMETHYST_SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CITRINE_SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ONYX_SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MOONSTONE_SEMI_PERMEABLE_GLASS.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SHALE_CLAYS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_SHALE_CLAY_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_SHALE_CLAY_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_POLISHED_SHALE_CLAY_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.EXPOSED_SHALE_CLAY_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_POLISHED_SHALE_CLAY_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEATHERED_SHALE_CLAY_TILES.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SHIMMERSTONE_LIGHTS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:basalt_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:calcite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stone_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:granite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:diorite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:andesite_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deepslate_shimmerstone_light")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:blackslag_shimmerstone_light")));
		});
		addTag(SpectrumItemTags.SHIMMERSTONE_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHIMMERSTONE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_SHIMMERSTONE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_SHIMMERSTONE_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SHOOTING_STAR_HARDENER, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.DIAMOND).orElseThrow());
		});
		addTag(SpectrumItemTags.SHOOTING_STARS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GLISTERING_SHOOTING_STAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FIERY_SHOOTING_STAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.COLORFUL_SHOOTING_STAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRISTINE_SHOOTING_STAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GEMSTONE_SHOOTING_STAR.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SHOVELS, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_SHOVEL.getKey());
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.add(SpectrumItems.MALACHITE_WORKSTAFF.getKey());
			appender.add(SpectrumItems.GLASS_CREST_WORKSTAFF.getKey());
		});
		addTag(SpectrumItemTags.SLATE_NOXCAP_STEMS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SLATE_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SMELTS_TO_BONE_ASH, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICK_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILE_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BONE_ASH_TILES.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_PILLAR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_BONE_ASH_WALL.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SPAWN_EGGS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.AXOLOTL_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BAT_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BEE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BLAZE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CAVE_SPIDER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CAT_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CHICKEN_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COD_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COW_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CREEPER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.DOLPHIN_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.DONKEY_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.DROWNED_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ELDER_GUARDIAN_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ENDERMAN_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ENDERMITE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.EVOKER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.FOX_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GHAST_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GLOW_SQUID_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GUARDIAN_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.HOGLIN_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.HORSE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.HUSK_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LLAMA_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MAGMA_CUBE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MOOSHROOM_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MULE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.OCELOT_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PANDA_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PARROT_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PHANTOM_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PIG_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PIGLIN_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PIGLIN_BRUTE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PILLAGER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.POLAR_BEAR_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PUFFERFISH_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.RABBIT_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.RAVAGER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SALMON_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SHEEP_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SHULKER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SILVERFISH_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SKELETON_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SKELETON_HORSE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SLIME_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SPIDER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SQUID_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.STRAY_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.STRIDER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.TRADER_LLAMA_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.TROPICAL_FISH_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.TURTLE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.VEX_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.VILLAGER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.VINDICATOR_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WANDERING_TRADER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WITCH_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WITHER_SKELETON_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WOLF_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ZOMBIE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ZOMBIE_HORSE_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ZOMBIE_VILLAGER_SPAWN_EGG).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ZOMBIFIED_PIGLIN_SPAWN_EGG).orElseThrow());
			appender.add(SpectrumItems.KOI_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.CRAWFISH_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.KINDLING_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.EGG_LAYING_WOOLY_PIG_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.PRESERVATION_TURRET_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.LIZARD_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.ERASER_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.MARROW_SPAWN_EGG.getKey());
			appender.add(SpectrumItems.SPLINTERSPAWN_SPAWN_EGG.getKey());
		});
		addTag(SpectrumItemTags.STAR_CANDIES, false, appender -> {
			appender.add(SpectrumItems.SUGARY_STAR_CANDY.getKey());
			appender.add(SpectrumItems.MELLOW_STAR_CANDY.getKey());
			appender.add(SpectrumItems.GLEAMING_STAR_CANDY.getKey());
			appender.add(SpectrumItems.ENCHANTED_STAR_CANDY.getKey());
			appender.add(SpectrumItems.MAGNIFICENT_STAR_CANDY.getKey());
		});
		addTag(SpectrumItemTags.STORES_ITEMS_ADDED_TO_INVENTORY, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BOTTOMLESS_BUNDLE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.STRIPPED_COLORED_LOGS, false, appender -> {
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
		addTag(SpectrumItemTags.STRIPPED_COLORED_WOOD, false, appender -> {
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
		addTag(SpectrumItemTags.STRIPPED_NOXCAP_HYPHAE, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_HYPHAE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.STRIPPED_NOXCAP_STEMS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_CHESTNUT_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_EBONY_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_IVORY_NOXCAP_STEM.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_SLATE_NOXCAP_STEM.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SWORDS, false, appender -> {
			appender.addTag(SpectrumItemTags.GREATSWORDS);
			appender.addTag(SpectrumItemTags.LIGHT_GREATSWORDS);
			appender.add(SpectrumItems.DRACONIC_TWINSWORD.getKey());
			appender.add(SpectrumItems.DRAGON_TALON.getKey());
			appender.add(SpectrumItems.RAZOR_FALCHION.getKey());
			appender.add(SpectrumItems.BEDROCK_SWORD.getKey());
			appender.add(SpectrumItems.DREAMFLAYER.getKey());
		});
		addTag(SpectrumItemTags.TAG_FILTERING_ITEMS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.NAME_TAG).orElseThrow());
			appender.add(SpectrumItems.BISMUTH_FLAKE.getKey());
		});
		addTag(SpectrumItemTags.TOPAZ_CRYSTALS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SMALL_TOPAZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEDIUM_TOPAZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LARGE_TOPAZ_BUD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_CLUSTER.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.TOPAZ_SHARD.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_BLOCK.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BUDDING_TOPAZ.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POLISHED_TOPAZ.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.TOPAZ_ORES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TOPAZ_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEPSLATE_TOPAZ_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG_TOPAZ_ORE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.TRINKETS, false, appender -> {
			appender.add(SpectrumItems.PIGMENT_PALETTE.getKey());
			appender.add(SpectrumItems.ARTISTS_PALETTE.getKey());
			appender.add(SpectrumItems.GLOW_VISION_GOGGLES.getKey());
			appender.add(SpectrumItems.JEOPARDANT.getKey());
			appender.add(SpectrumItems.SEVEN_LEAGUE_BOOTS.getKey());
			appender.add(SpectrumItems.RADIANCE_PIN.getKey());
			appender.add(SpectrumItems.TOTEM_PENDANT.getKey());
			appender.add(SpectrumItems.TAKE_OFF_BELT.getKey());
			appender.add(SpectrumItems.AZURE_DIKE_BELT.getKey());
			appender.add(SpectrumItems.AZURE_DIKE_RING.getKey());
			appender.add(SpectrumItems.SHIELDGRASP_AMULET.getKey());
			appender.add(SpectrumItems.HEARTSINGERS_REWARD.getKey());
			appender.add(SpectrumItems.GLOVES_OF_DAWNS_GRASP.getKey());
			appender.add(SpectrumItems.RING_OF_PURSUIT.getKey());
			appender.add(SpectrumItems.GLEAMING_PIN.getKey());
			appender.addTag(SpectrumItemTags.POTION_PENDANTS);
			appender.add(SpectrumItems.ASHEN_CIRCLET.getKey());
			appender.add(SpectrumItems.WEEPING_CIRCLET.getKey());
			appender.add(SpectrumItems.PUFF_CIRCLET.getKey());
			appender.add(SpectrumItems.WHISPY_CIRCLET.getKey());
			appender.add(SpectrumItems.CIRCLET_OF_ARROGANCE.getKey());
			appender.add(SpectrumItems.NEAT_RING.getKey());
			appender.add(SpectrumItems.COTTON_CLOUD_BOOTS.getKey());
			appender.add(SpectrumItems.RING_OF_DENSER_STEPS.getKey());
			appender.add(SpectrumItems.RING_OF_AERIAL_GRACE.getKey());
		});
		addTag(SpectrumItemTags.TWILLS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TWILL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BRIGHT_TWILL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADE_TWILL.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.UNBREAKABLE_STRUCTURE_BLOCKS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_CONTROLLER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_REDSTONE_DETECTOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_REDSTONE_EMITTER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_STAIRS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_WALL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_SLAB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHIMMERING_PRESERVATION_BRICKS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.POWDER_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DIKE_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DREAM_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DEEP_LIGHT_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.TINTED_PRESERVATION_GLASS.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DIKE_GATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DREAM_GATE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_CHEST.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.DIKE_GATE_FOUNTAIN.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_ROUNDEL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_BLOCK_DETECTOR.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PRESERVATION_ITEM_BOWL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACK_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLUE_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BROWN_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CYAN_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GRAY_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.GREEN_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIGHT_BLUE_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIGHT_GRAY_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.LIME_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MAGENTA_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.ORANGE_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PINK_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PURPLE_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RED_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WHITE_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.YELLOW_CHISELED_PRESERVATION_STONE.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.UNLOCKS_BAG_OF_HOLDING, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ENDER_EYE).orElseThrow());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:warp_flux")));
		});
		addTag(SpectrumItemTags.WATER_MEATS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COOKED_COD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.COOKED_SALMON).orElseThrow());
		});
		addTag(SpectrumItemTags.WEEPING_GALA_LOGS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_LOG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.WEEPING_GALA_WOOD.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.WHITE_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:white_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_white_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_white_wood")));
		});
		addTag(SpectrumItemTags.WORKSTAFFS, false, appender -> {
			appender.add(SpectrumItems.MALACHITE_WORKSTAFF.getKey());
			appender.add(SpectrumItems.GLASS_CREST_WORKSTAFF.getKey());
		});
		addTag(SpectrumItemTags.YELLOW_LOGS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:yellow_wood")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_yellow_log")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:stripped_yellow_wood")));
		});
	}












	private void addCommonTags() {
		addTag(tag("c:black_lotuses"), false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:black_lotus")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:blacker_lotus")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:blackest_lotus")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:least_black_lotus")));
		});
		addTag(tag("c:books"), false, appender -> {
			appender.add(SpectrumItems.GILDED_BOOK.getKey());
		});
		addTag(Tags.Items.BUDDING_BLOCKS, false, appender -> {
			appender.addTag(SpectrumItemTags.BUDDING_BLOCKS);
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
		addTag(Tags.Items.BUDS, false, appender -> {
			appender.addTag(SpectrumItemTags.GEMSTONE_BUDS);
			appender.addTag(SpectrumItemTags.CRYSTALLARIEUM_GROWABLE_BUDS);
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
		addTag(Tags.Items.CLUSTERS, false, appender -> {
			appender.addTag(SpectrumItemTags.GEMSTONE_CLUSTERS);
			appender.addTag(SpectrumItemTags.CRYSTALLARIEUM_GROWABLE_CLUSTERS);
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
		addTag(Tags.Items.DRINKS_HONEY, false, appender -> {
			appender.add(SpectrumItems.CHEONG.getKey());
		});
		addTag(Tags.Items.DRINKS_MILK, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MILK_BUCKET).orElseThrow());
			appender.add(SpectrumItems.CLOTTED_CREAM.getKey());
		});
		addTag(tag("c:drinks/tea"), false, appender -> {
			appender.add(SpectrumItems.RESTORATION_TEA.getKey());
			appender.add(SpectrumItems.AZALEA_TEA.getKey());
			appender.add(SpectrumItems.KARAK_CHAI.getKey());
			appender.add(SpectrumItems.DEMON_TEA.getKey());
			appender.add(SpectrumItems.GLISTERING_JELLY_TEA.getKey());
			appender.add(SpectrumItems.GOLDEN_BRISTLE_TEA.getKey());
		});
		addTag(Tags.Items.DRINKS, false, appender -> {
			appender.add(SpectrumItems.HOT_CHOCOLATE.getKey());
			appender.add(SpectrumItems.RESTORATION_TEA.getKey());
			appender.add(SpectrumItems.AZALEA_TEA.getKey());
			appender.add(SpectrumItems.KARAK_CHAI.getKey());
			appender.add(SpectrumItems.DEMON_TEA.getKey());
			appender.add(SpectrumItems.GLISTERING_JELLY_TEA.getKey());
			appender.add(SpectrumItems.GOLDEN_BRISTLE_TEA.getKey());
			appender.add(SpectrumItems.PURE_ALCOHOL.getKey());
			appender.add(SpectrumItems.CHRYSOCOLLA.getKey());
		});
		addTag(Tags.Items.DUSTS, false, appender -> {
			appender.add(SpectrumItems.ASH_FLAKES.getKey());
			appender.add(SpectrumItems.QUITOXIC_POWDER.getKey());
			appender.add(SpectrumItems.BEDROCK_DUST.getKey());
			appender.add(SpectrumItems.STARDUST.getKey());
			appender.addTag(SpectrumItemTags.GEMSTONE_POWDERS);
		});
		addTag(Tags.Items.FEATHERS, false, appender -> {
			appender.addTag(SpectrumItemTags.RESPLENDENT_FEATHERS);
		});
		addTag(Tags.Items.FOODS_BERRY, false, appender -> {
			appender.add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey());
		});
		addTag(tag("c:foods/caramels"), false, appender -> {
			appender.add(SpectrumItems.JARAMEL.getKey());
		});
		addTag(tag("c:foods/chocolate"), false, appender -> {
			appender.add(SpectrumItems.FRESH_CHOCOLATE.getKey());
		});
		addTag(tag("c:foods/egg"), false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.EGG).orElseThrow());
		});
		addTag(SpectrumItemTags.FRUITS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SWEET_BERRIES).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GLOW_BERRIES).orElseThrow());
			appender.add(SpectrumItems.GLASS_PEACH.getKey());
			appender.add(SpectrumItems.FISSURE_PLUM.getKey());
			appender.add(SpectrumItems.GLASS_PEACH.getKey());
			appender.add(SpectrumItems.MERMAIDS_GEM.getKey());
		});
		addTag(tag("c:foods/jelly"), false, appender -> {
			appender.add(SpectrumItems.JADE_JELLY.getKey());
		});
		addTag(Tags.Items.FOODS_RAW_FISH, false, appender -> {
			appender.add(SpectrumItems.KOI.getKey());
			appender.add(SpectrumItems.CRAWFISH.getKey());
		});
		addTag(Tags.Items.FOODS_RAW_MEAT, false, appender -> {
			appender.add(SpectrumItems.LIZARD_MEAT.getKey());
		});
		addTag(tag("c:foods/trifle"), false, appender -> {
			appender.add(SpectrumItems.JARAMEL_TRIFLE.getKey());
			appender.add(SpectrumItems.SALTED_JARAMEL_TRIFLE.getKey());
			appender.add(SpectrumItems.MONSTER_TRIFLE.getKey());
			appender.add(SpectrumItems.DEMON_TRIFLE.getKey());
		});
		addTag(Tags.Items.FOODS_VEGETABLE, false, appender -> {
			appender.add(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey());
		});
		addTag(Tags.Items.FOODS, false, appender -> {
			appender.addTag(SpectrumItemTags.STAR_CANDIES);
			appender.add(SpectrumItems.ALOE_LEAF.getKey());
			appender.add(SpectrumItems.AMETHYST_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.AQUA_REGIA.getKey());
			appender.add(SpectrumItems.ASHEN_TART.getKey());
			appender.add(SpectrumItems.AZALEA_TEA.getKey());
			appender.add(SpectrumItems.BAGNUN.getKey());
			appender.add(SpectrumItems.BANYASH.getKey());
			appender.add(SpectrumItems.BERLINER.getKey());
			appender.add(SpectrumItems.BITTER_OILS.getKey());
			appender.add(SpectrumItems.BLOODBOIL_SYRUP.getKey());
			appender.add(SpectrumItems.BODACIOUS_BERRY_BAR.getKey());
			appender.add(SpectrumItems.BRISTLE_MEAD.getKey());
			appender.add(SpectrumItems.CHAUVE_SOURIS_AU_VIN.getKey());
			appender.add(SpectrumItems.CHEONG.getKey());
			appender.add(SpectrumItems.CHRYSOCOLLA.getKey());
			appender.add(SpectrumItems.CITRINE_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.CLOTTED_CREAM.getKey());
			appender.add(SpectrumItems.COOKED_LIZARD_MEAT.getKey());
			appender.add(SpectrumItems.CRAWFISH.getKey());
			appender.add(SpectrumItems.CRAWFISH_COCKTAIL.getKey());
			appender.add(SpectrumItems.CREAM_PASTRY.getKey());
			appender.add(SpectrumItems.DEMON_TEA.getKey());
			appender.add(SpectrumItems.DEMON_TRIFLE.getKey());
			appender.add(SpectrumItems.DIVINATION_HEART.getKey());
			appender.add(SpectrumItems.DRAGONBONE_BROTH.getKey());
			appender.add(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey());
			appender.add(SpectrumItems.EVERNECTAR.getKey());
			appender.add(SpectrumItems.FADED_KOI.getKey());
			appender.add(SpectrumItems.FISHCAKE.getKey());
			appender.add(SpectrumItems.FISSURE_PLUM.getKey());
			appender.add(SpectrumItems.FREIGEIST.getKey());
			appender.add(SpectrumItems.FRESH_CHOCOLATE.getKey());
			appender.add(SpectrumItems.GLASS_PEACH.getKey());
			appender.add(SpectrumItems.GLISTERING_JELLY_TEA.getKey());
			appender.add(SpectrumItems.GOLDEN_BRISTLE_TEA.getKey());
			appender.add(SpectrumItems.HARE_ROAST.getKey());
			appender.add(SpectrumItems.HONEY_PASTRY.getKey());
			appender.add(SpectrumItems.HOT_CHOCOLATE.getKey());
			appender.add(SpectrumItems.INFUSED_BEVERAGE.getKey());
			appender.add(SpectrumItems.JADE_JELLY.getKey());
			appender.add(SpectrumItems.JADE_WINE.getKey());
			appender.add(SpectrumItems.JARAMEL.getKey());
			appender.add(SpectrumItems.JARAMEL_TART.getKey());
			appender.add(SpectrumItems.JARAMEL_TRIFLE.getKey());
			appender.add(SpectrumItems.JUNKET.getKey());
			appender.add(SpectrumItems.KARAK_CHAI.getKey());
			appender.add(SpectrumItems.KIMCHI.getKey());
			appender.add(SpectrumItems.KOI.getKey());
			appender.add(SpectrumItems.LE_FISHE_AU_CHOCOLAT.getKey());
			appender.add(SpectrumItems.LIZARD_MEAT.getKey());
			appender.add(SpectrumItems.LUCKY_ROLL.getKey());
			appender.add(SpectrumItems.MEATLOAF.getKey());
			appender.add(SpectrumItems.MEATLOAF_SANDWICH.getKey());
			appender.add(SpectrumItems.MELLOW_SHALLOT_SOUP.getKey());
			appender.add(SpectrumItems.MERMAIDS_JAM.getKey());
			appender.add(SpectrumItems.MERMAIDS_POPCORN.getKey());
			appender.add(SpectrumItems.MONSTER_TRIFLE.getKey());
			appender.add(SpectrumItems.MOONSTONE_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.MOONSTRUCK_NECTAR.getKey());
			appender.add(SpectrumItems.MORCHELLA.getKey());
			appender.add(SpectrumItems.MYCEYLON_APPLE_PIE.getKey());
			appender.add(SpectrumItems.MYCEYLON_COOKIE.getKey());
			appender.add(SpectrumItems.MYCEYLON_PUMPKIN_PIE.getKey());
			appender.add(SpectrumItems.NECTARDEW_BURGEON.getKey());
			appender.add(SpectrumItems.NECTERED_VIOGNIER.getKey());
			appender.add(SpectrumItems.NIGHTDEW_SPROUT.getKey());
			appender.add(SpectrumItems.ONYX_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.PEACH_CREAM.getKey());
			appender.add(SpectrumItems.PEACH_JAM.getKey());
			appender.add(SpectrumItems.PEACHES_FLAMBE.getKey());
			appender.add(SpectrumItems.PRICKLY_BAYLEAF.getKey());
			appender.add(SpectrumItems.PUFF_TART.getKey());
			appender.add(SpectrumItems.PURE_ALCOHOL.getKey());
			appender.add(SpectrumItems.RABBIT_CREAM_PIE.getKey());
			appender.add(SpectrumItems.REPRISE.getKey());
			appender.add(SpectrumItems.RESTORATION_TEA.getKey());
			appender.add(SpectrumItems.ROCK_CANDY.getKey());
			appender.add(SpectrumItems.SALTED_JARAMEL_TART.getKey());
			appender.add(SpectrumItems.SALTED_JARAMEL_TRIFLE.getKey());
			appender.add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey());
			appender.add(SpectrumItems.SCONE.getKey());
			appender.add(SpectrumItems.SEDATIVES.getKey());
			appender.add(SpectrumItems.SLUSHSLIDE.getKey());
			appender.add(SpectrumItems.SURSTROMMING.getKey());
			appender.add(SpectrumItems.SUSPICIOUS_BREW.getKey());
			appender.add(SpectrumItems.TOPAZ_ROCK_CANDY.getKey());
			appender.add(SpectrumItems.TRIPLE_MEAT_POT_PIE.getKey());
			appender.add(SpectrumItems.TRIPLE_MEAT_POT_STEW.getKey());
			appender.add(SpectrumItems.WEEPING_TART.getKey());
			appender.add(SpectrumItems.WHISPY_TART.getKey());
		});
		addTag(Tags.Items.GEMS, false, appender -> {
			appender.addTag(SpectrumItemTags.GEMSTONE_SHARDS);
		});
		addTag(tag("c:gems/citrine"), false, appender -> {
			appender.add(SpectrumItems.CITRINE_SHARD.getKey());
		});
		addTag(tag("c:gems/topaz"), false, appender -> {
			appender.add(SpectrumItems.TOPAZ_SHARD.getKey());
		});
		addTag(Tags.Items.GLASS_BLOCKS, false, appender -> {
			appender.addTag(SpectrumItemTags.GEMSTONE_GLASS);
			appender.addTag(SpectrumItemTags.SEMI_PERMEABLE_GLASS);
			appender.addTag(SpectrumItemTags.HUMMINGSTONES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RADIANT_GLASS.get().asItem()).orElseThrow());
		});
		addTag(Tags.Items.GLASS_PANES, false, appender -> {
			appender.addTag(SpectrumItemTags.GEMSTONE_GLASS_PANES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.HUMMINGSTONE_GLASS_PANE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RADIANT_GLASS_PANE.get().asItem()).orElseThrow());
		});
		addTag(tag("c:grains"), false, appender -> {
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
		});
		addTag(Tags.Items.HIDDEN_FROM_RECIPE_VIEWERS, false, appender -> {
			appender.addTag(SpectrumItemTags.COMING_SOON_TOOLTIP);
		});
		addTag(tag("c:ices"), false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ICE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PACKED_ICE).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BLUE_ICE).orElseThrow());
		});
		addTag(Tags.Items.MUSHROOMS, false, appender -> {
			appender.addTag(SpectrumItemTags.NOXSHROOMS);
		});
		addTag(Tags.Items.MUSIC_DISCS, false, appender -> {
			appender.add(SpectrumItems.MUSIC_DISC_DISCOVERY.getKey());
			appender.add(SpectrumItems.MUSIC_DISC_CREDITS.getKey());
			appender.add(SpectrumItems.MUSIC_DISC_DIVINITY.getKey());
			appender.add(SpectrumItems.MUSIC_DISC_ALRIGHT.getKey());
		});
		addTag(Tags.Items.ORE_RATES_DENSE, false, appender -> {
			appender.addTag(SpectrumItemTags.GEMSTONE_ORES);
			appender.addTag(SpectrumItemTags.SHIMMERSTONE_ORES);
			appender.addTag(SpectrumItemTags.AZURITE_ORES);
		});
		addTag(Tags.Items.ORE_RATES_SINGULAR, false, appender -> {
			appender.addTag(SpectrumItemTags.MALACHITE_ORES);
		});
		addTag(Tags.Items.ORE_RATES_SPARSE, false, appender -> {
			appender.addTag(SpectrumItemTags.BLACKSLAG_ORES);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRATINE_ORE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PALTAERIA_ORE.get().asItem()).orElseThrow());
		});
		addTag(Tags.Items.ORES, false, appender -> {
			appender.addTag(SpectrumItemTags.ORES);
		});
		addTag(tag("c:peaches"), false, appender -> {
			appender.add(SpectrumItems.GLASS_PEACH.getKey());
		});
		addTag(tag("c:plums"), false, appender -> {
			appender.add(SpectrumItems.FISSURE_PLUM.getKey());
		});
		addTag(Tags.Items.SANDS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.REDSTONE_SAND.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACK_MATERIA.get().asItem()).orElseThrow());
		});
		addTag(SpectrumItemTags.SKULLS, false, appender -> {
			appender.addTag(SpectrumItemTags.MOB_HEADS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PLAYER_HEAD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ZOMBIE_HEAD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CREEPER_HEAD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.DRAGON_HEAD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PIGLIN_HEAD).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.SKELETON_SKULL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WITHER_SKELETON_SKULL).orElseThrow());
		});
		addTag(Tags.Items.STONES, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLACKSLAG.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.SHALE_CLAY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BASAL_MARBLE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.PYRITE.get().asItem()).orElseThrow());
		});
		addTag(Tags.Items.STRIPPED_LOGS, false, appender -> {
			appender.addTag(SpectrumItemTags.STRIPPED_COLORED_LOGS);
			appender.addTag(SpectrumItemTags.STRIPPED_NOXCAP_STEMS);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_LOG.get().asItem()).orElseThrow());
		});
		addTag(Tags.Items.STRIPPED_WOODS, false, appender -> {
			appender.addTag(SpectrumItemTags.STRIPPED_COLORED_WOOD);
			appender.addTag(SpectrumItemTags.STRIPPED_NOXCAP_HYPHAE);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.STRIPPED_WEEPING_GALA_WOOD.get().asItem()).orElseThrow());
		});
		addTag(tag("c:tea_leaves"), false, appender -> {
			appender.add(SpectrumItems.JADEITE_PETALS.getKey());
			appender.add(SpectrumItems.JADE_VINE_PETALS.getKey());
		});
		addTag(Tags.Items.TOOLS_BOW, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_BOW.getKey());
		});
		addTag(Tags.Items.TOOLS_CROSSBOW, false, appender -> {
			appender.addTag(SpectrumItemTags.CROSSBOWS);
		});
		addTag(Tags.Items.TOOLS_FISHING_ROD, false, appender -> {
			appender.addTag(SpectrumItemTags.FISHING_RODS);
		});
		addTag(Tags.Items.TOOLS_IGNITER, false, appender -> {
			appender.add(SpectrumItems.PRIMORDIAL_LIGHTER.getKey());
		});
		addTag(tag("c:tools/knife"), false, appender -> {
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.addTag(SpectrumItemTags.WORKSTAFFS);
		});
		addTag(Tags.Items.MELEE_WEAPON_TOOLS, false, appender -> {
			appender.addTag(SpectrumItemTags.SWORDS);
			appender.addTag(SpectrumItemTags.AXES);
			appender.addTag(SpectrumItemTags.BIDENTS);
		});
		addTag(Tags.Items.MINING_TOOL_TOOLS, false, appender -> {
			appender.addTag(SpectrumItemTags.PICKAXES);
		});
		addTag(Tags.Items.RANGED_WEAPON_TOOLS, false, appender -> {
			appender.addTag(SpectrumItemTags.CROSSBOWS);
			appender.addTag(SpectrumItemTags.BIDENTS);
			appender.add(SpectrumItems.BEDROCK_BOW.getKey());
		});
		addTag(Tags.Items.TOOLS_SHEAR, false, appender -> {
			appender.add(SpectrumItems.BEDROCK_SHEARS.getKey());
		});
		addTag(Tags.Items.TOOLS_SPEAR, false, appender -> {
			appender.addTag(SpectrumItemTags.BIDENTS);
		});
		addTag(Tags.Items.TOOLS_WRENCH, false, appender -> {
			appender.add(SpectrumItems.PAINTBRUSH.getKey());
		});
		addTag(tag("c:tropical_fishes"), false, appender -> {
			appender.add(SpectrumItems.KOI.getKey());
		});
		addTag(SpectrumItemTags.WOOLS, false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BLACK_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BLUE_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.BROWN_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.CYAN_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GRAY_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.GREEN_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LIGHT_BLUE_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LIGHT_GRAY_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.LIME_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.MAGENTA_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.ORANGE_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PINK_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.PURPLE_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.RED_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.WHITE_WOOL).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(Items.YELLOW_WOOL).orElseThrow());
		});
	}




	private void addAdAstraTags() {
		addTag(tag("ad_astra:destroyed_in_space"), false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CLOVER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.FOUR_LEAF_CLOVER.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.QUITOXIC_REEDS.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.AMARANTH_GRAINS.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMARANTH_BUSHEL.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.GLISTERING_MELON_SEEDS.getKey());
			appender.add(SpectrumItems.GERMINATED_JADE_VINE_BULB.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.NEPHRITE_BLOSSOM_BULB.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.JADEITE_LOTUS_BULB.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.DOOMBLOOM_SEED.getKey());
			appender.add(SpectrumItems.ALOE_LEAF.getKey());
			appender.add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey());
		});
	}

	private void addCuriosTags() {
		addTag(tag("curios:belt"), false, appender -> {
			appender.add(SpectrumItems.TAKE_OFF_BELT.getKey());
			appender.add(SpectrumItems.AZURE_DIKE_BELT.getKey());
		});
		addTag(tag("curios:face"), false, appender -> {
			appender.add(SpectrumItems.GLOW_VISION_GOGGLES.getKey());
		});
		addTag(tag("curios:feet"), false, appender -> {
			appender.add(SpectrumItems.SEVEN_LEAGUE_BOOTS.getKey());
			appender.add(SpectrumItems.COTTON_CLOUD_BOOTS.getKey());
		});
		addTag(tag("curios:hands"), false, appender -> {
			appender.add(SpectrumItems.GLOVES_OF_DAWNS_GRASP.getKey());
			appender.add(SpectrumItems.AETHER_GRACED_NECTAR_GLOVES.getKey());
		});
		addTag(tag("curios:head"), false, appender -> {
			appender.add(SpectrumItems.ASHEN_CIRCLET.getKey());
			appender.add(SpectrumItems.WEEPING_CIRCLET.getKey());
			appender.add(SpectrumItems.PUFF_CIRCLET.getKey());
			appender.add(SpectrumItems.WHISPY_CIRCLET.getKey());
			appender.add(SpectrumItems.CIRCLET_OF_ARROGANCE.getKey());
		});
		addTag(tag("curios:necklace"), false, appender -> {
			appender.add(SpectrumItems.TOTEM_PENDANT.getKey());
			appender.add(SpectrumItems.LESSER_POTION_PENDANT.getKey());
			appender.add(SpectrumItems.GREATER_POTION_PENDANT.getKey());
			appender.add(SpectrumItems.SHIELDGRASP_AMULET.getKey());
			appender.add(SpectrumItems.LAURELS_OF_SERENITY.getKey());
		});
		addTag(tag("curios:palette"), false, appender -> {
			appender.add(SpectrumItems.PIGMENT_PALETTE.getKey());
			appender.add(SpectrumItems.ARTISTS_PALETTE.getKey());
		});
		addTag(tag("curios:pin"), false, appender -> {
			appender.add(SpectrumItems.RADIANCE_PIN.getKey());
			appender.add(SpectrumItems.GLEAMING_PIN.getKey());
			appender.add(SpectrumItems.AZURESQUE_DIKE_CORE.getKey());
		});
		addTag(tag("curios:ring"), false, appender -> {
			appender.add(SpectrumItems.JEOPARDANT.getKey());
			appender.add(SpectrumItems.AZURE_DIKE_RING.getKey());
			appender.add(SpectrumItems.HEARTSINGERS_REWARD.getKey());
			appender.add(SpectrumItems.RING_OF_DENSER_STEPS.getKey());
			appender.add(SpectrumItems.RING_OF_PURSUIT.getKey());
			appender.add(SpectrumItems.NEAT_RING.getKey());
			appender.add(SpectrumItems.RING_OF_AERIAL_GRACE.getKey());
		});
	}

	private void addFarmersDelightTags() {
		addTag(tag("farmersdelight:tools/knives"), false, appender -> {
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.addTag(SpectrumItemTags.WORKSTAFFS);
		});
	}

	private void addMalumTags() {
		addTag(tag("malum:gross_foods"), false, appender -> {
			appender.add(SpectrumItems.SURSTROMMING.getKey());
		});
		addTag(tag("malum:spirit_crystals"), false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:sacred_spirit")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:wicked_spirit")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:arcane_spirit")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:eldritch_spirit")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:aerial_spirit")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:aqueous_spirit")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:earthen_spirit")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:infernal_spirit")));
		});
	}

	private void addModernIndustrializationTags() {
		addTag(tag("modern_industrialization:replicator_blacklist"), false, appender -> {
			appender.addTag(SpectrumItemTags.TRINKETS);
			appender.addTag(SpectrumItemTags.BEDROCK_EQUIPMENT);
			appender.addTag(SpectrumItemTags.BEDROCK_ARMOR);
			appender.addTag(SpectrumItemTags.GEMSTONE_ARMOR);
			appender.addTag(SpectrumItemTags.MALACHITE_EQUIPMENT);
			appender.addTag(SpectrumItemTags.GLASS_CREST_EQUIPMENT);
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BOTTOMLESS_BUNDLE.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.MEMORY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.CRACKED_END_PORTAL_FRAME.get().asItem()).orElseThrow());
			appender.add(SpectrumItems.KNOWLEDGE_GEM.getKey());
			appender.add(SpectrumItems.SPECTRAL_SHARD.getKey());
			appender.add(SpectrumItems.ENDER_SPLICE.getKey());
			appender.add(SpectrumItems.INK_FLASK.getKey());
			appender.add(SpectrumItems.INK_ASSORTMENT.getKey());
			appender.add(SpectrumItems.CREATIVE_INK_ASSORTMENT.getKey());
			appender.add(SpectrumItems.MOONSTONE_CORE.getKey());
			appender.add(SpectrumItems.DREAMFLAYER.getKey());
			appender.add(SpectrumItems.NIGHTFALLS_BLADE.getKey());
		});
	}

	private void addMoonlightTags() {
		addTag(tag("moonlight:non_recolorable"), false, appender -> {
			appender.addTag(SpectrumItemTags.PIGMENTS);
			appender.addTag(SpectrumItemTags.PIGMENT_BLOCKS);
			appender.addTag(SpectrumItemTags.COLORED_BUTTONS);
			appender.addTag(SpectrumItemTags.COLORED_FENCE_GATES);
			appender.addTag(SpectrumItemTags.COLORED_FENCES);
			appender.addTag(SpectrumItemTags.COLORED_LEAVES);
			appender.addTag(SpectrumItemTags.COLORED_LOGS);
			appender.addTag(SpectrumItemTags.COLORED_PLANKS);
			appender.addTag(SpectrumItemTags.COLORED_PRESSURE_PLATES);
			appender.addTag(SpectrumItemTags.COLORED_SAPLINGS);
			appender.addTag(SpectrumItemTags.COLORED_SLABS);
			appender.addTag(SpectrumItemTags.COLORED_STAIRS);
			appender.addTag(SpectrumItemTags.COLORED_WOOD);
		});
	}

	private void addOriginsTags() {
		addTag(tag("origins:ignore_diet"), false, appender -> {
			appender.addTag(SpectrumItemTags.ALCOHOLS);
			appender.add(SpectrumItems.BLOODBOIL_SYRUP.getKey());
			appender.add(SpectrumItems.MOONSTRUCK_NECTAR.getKey());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.INCANDESCENT_AMALGAM.get().asItem()).orElseThrow());
		});
		addTag(tag("origins:meat"), false, appender -> {
			appender.add(SpectrumItems.TRIPLE_MEAT_POT_PIE.getKey());
		});
		addTag(tag("origins:ranged_weapons"), false, appender -> {
			appender.addTag(SpectrumItemTags.CROSSBOWS);
			appender.add(SpectrumItems.BEDROCK_BOW.getKey());
		});
	}

	private void addSupplementariesTags() {
		addTag(tag("supplementaries:non_cleanable"), false, appender -> {
			appender.addTag(SpectrumItemTags.PIGMENTS);
			appender.addTag(SpectrumItemTags.PIGMENT_BLOCKS);
			appender.addTag(SpectrumItemTags.COLORED_BUTTONS);
			appender.addTag(SpectrumItemTags.COLORED_FENCE_GATES);
			appender.addTag(SpectrumItemTags.COLORED_FENCES);
			appender.addTag(SpectrumItemTags.COLORED_LEAVES);
			appender.addTag(SpectrumItemTags.COLORED_LOGS);
			appender.addTag(SpectrumItemTags.COLORED_PLANKS);
			appender.addTag(SpectrumItemTags.COLORED_PRESSURE_PLATES);
			appender.addTag(SpectrumItemTags.COLORED_SAPLINGS);
			appender.addTag(SpectrumItemTags.COLORED_SLABS);
			appender.addTag(SpectrumItemTags.COLORED_STAIRS);
			appender.addTag(SpectrumItemTags.COLORED_WOOD);
		});
	}

	private void addTheBumblezoneTags() {
		addTag(tag("the_bumblezone:bee_queen/disallowed_random_bonus_trade_items"), false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RESONANT_LILY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMARANTH_BUSHEL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLOOD_ORCHID.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.OMINOUS_SAPLING.get().asItem()).orElseThrow());
		});
		addTag(tag("the_bumblezone:enchantable/comb_cutter"), false, appender -> {
			appender.add(SpectrumItems.BEDROCK_SHEARS.getKey());
			appender.add(SpectrumItems.MULTITOOL.getKey());
			appender.addTag(SpectrumItemTags.WORKSTAFFS);
		});
		addTag(tag("the_bumblezone:enchantable/potent_poison"), false, appender -> {
			appender.addTag(SpectrumItemTags.BIDENTS);
		});
		addTag(tag("the_bumblezone:structures/disallowed_flowers_in_cocoon_loot"), false, appender -> {
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.RESONANT_LILY.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.AMARANTH_BUSHEL.get().asItem()).orElseThrow());
			appender.add(BuiltInRegistries.ITEM.getResourceKey(SpectrumBlocks.BLOOD_ORCHID.get().asItem()).orElseThrow());
		});
	}

	private void addThingsTags() {
		addTag(tag("things:hardening_catalyst_blacklist"), false, appender -> {
			appender.addTag(SpectrumItemTags.BEDROCK_EQUIPMENT);
			appender.addTag(SpectrumItemTags.BEDROCK_ARMOR);
		});
	}

	private void addVanitySlotsTags() {
		addTag(tag("vanityslots:skulls"), false, appender -> {
			appender.addTag(SpectrumItemTags.MOB_HEADS);
		});
	}

	private void addZenithTags() {
		addTag(tag("zenith:enchant_level_modifier_blacklist"), false, appender -> {
			appender.addTag(SpectrumItemTags.WORKSTAFFS);
		});
	}

}
