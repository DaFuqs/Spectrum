package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.interaction.*;
import de.dafuqs.spectrum.api.predicate.block.*;
import de.dafuqs.spectrum.data_loaders.resonance_processors.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.HolderLookup.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.*;
import org.jspecify.annotations.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumResonanceProcessorProvider implements DataProvider {

	private record Definition(ResourceLocation location, JsonObject json) {}

	private final PackOutput.PathProvider resonanceProcessorPathProvider;
	private final CompletableFuture<HolderLookup.Provider> registries;

	public SpectrumResonanceProcessorProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		this.resonanceProcessorPathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "resonance_processor");
		this.registries = registries;
	}

	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		return registries.thenCompose(registryLookups -> {
			RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, registryLookups);
			RegistryLookup<Block> blockRegistry = registryLookups.lookupOrThrow(Registries.BLOCK);

			List<Definition> definitions = new ArrayList<>();
			addAeronauticsDefinitions(definitions, ops, blockRegistry);
			addBakeryDefinitions(definitions, ops, blockRegistry);
			addBlockusDefinitions(definitions, ops, blockRegistry);
			addBotaniaDefinitions(definitions, ops, blockRegistry);
			addBrewinandchewinDefinitions(definitions, ops, blockRegistry);
			addCacaoDefinitions(definitions, ops, blockRegistry);
			addCreateDefinitions(definitions, ops, blockRegistry);
			addCreateadditionDefinitions(definitions, ops, blockRegistry);
			addDimdoorsDefinitions(definitions, ops, blockRegistry);
			addDishesDefinitions(definitions, ops, blockRegistry);
			addEndsDelightDefinitions(definitions, ops, blockRegistry);
			addFabricaeexnihiloDefinitions(definitions, ops, blockRegistry);
			addFarmersdelightDefinitions(definitions, ops, blockRegistry);
			addFarmersrespiteDefinitions(definitions, ops, blockRegistry);
			addGobberDefinitions(definitions, ops, blockRegistry);
			addKibeDefinitions(definitions, ops, blockRegistry);
			addNetherdepthsupgradeDefinitions(definitions, ops, blockRegistry);
			addNethersdelightDefinitions(definitions, ops, blockRegistry);
			addSandwichableDefinitions(definitions, ops, blockRegistry);
			addSpectrumDefinitions(definitions, ops, blockRegistry);
			addSpelunkeryDefinitions(definitions, ops, blockRegistry);
			addSupplementariesDefinitions(definitions, ops, blockRegistry);
			addTwilightforestDefinitions(definitions, ops, blockRegistry);

			List<CompletableFuture<?>> writes = new ArrayList<>();
			for (Definition definition : definitions) {
				writes.add(DataProvider.saveStable(output, definition.json(), resonanceProcessorPathProvider.json(definition.location())));
			}
			return CompletableFuture.allOf(writes.toArray(new CompletableFuture<?>[0]));
		});
	}

	private static void addAeronauticsDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("spectrum", "aeronautics_levitite", blockIds(blocks, "aeronautics:levitite"),
				List.of(), List.of(), "aeronautics", ops));
		definitions.add(dropSelf("spectrum", "aeronautics_pearlescent_levitite",
				blockIds(blocks, "aeronautics:pearlescent_levitite"), List.of(), List.of(), "aeronautics", ops));
	}

	private static void addBakeryDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("bakery", "uses_cuts", blockIds(blocks,
				"bakery:bread_crate", "bakery:chocolate_box", "bakery:strawberry_cake", "bakery:sweetberry_cake", "bakery:chocolate_cake",
				"bakery:pudding", "bakery:bundt_cake", "bakery:linzer_tart", "bakery:apple_pie", "bakery:glowberry_tart", "bakery:chocolate_tart"),
				List.of("cuts"), List.of(), "bakery", ops));
	}

	private static void addBlockusDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("blockus", "cookie_block", blockIds(blocks, "blockus:cookie_block"),
				List.of("bites"), List.of(), "blockus", ops));
	}

	private static void addBotaniaDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("botania", "floating_flowers", blockTag(blocks, idTag("botania:floating_flowers")),
				List.of(), List.of("floating"), "botania", ops));
	}

	private static void addBrewinandchewinDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("brewinandchewin", "uses_age", blockIds(blocks,
				"brewinandchewin:unripe_flaxen_cheese_wheel", "brewinandchewin:unripe_scarlet_cheese_wheel"),
				List.of("age"), List.of(), "brewinandchewin", ops));
		definitions.add(dropSelf("brewinandchewin", "uses_bites", blockIds(blocks, "brewinandchewin:quiche"),
				List.of("bites"), List.of(), "brewinandchewin", ops));
		definitions.add(dropSelf("brewinandchewin", "uses_level", blockIds(blocks, "brewinandchewin:fiery_fondue_pot"),
				List.of("level"), List.of(), "brewinandchewin", ops));
		definitions.add(dropSelf("brewinandchewin", "uses_servings", blockIds(blocks,
				"brewinandchewin:flaxen_cheese_wheel", "brewinandchewin:scarlet_cheese_wheel", "brewinandchewin:pizza"),
				List.of("servings"), List.of(), "brewinandchewin", ops));
	}

	private static void addCacaoDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("cacao", "uses_bites", blockIds(blocks, "cacao:chocolate_cake"),
				List.of("bites"), List.of(), "cacao", ops));
	}

	private static void addCreateDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(rawModifyDrops("create", "pure_zinc_from_ore", "c:ores",
				"create", ops, blocks, "create:raw_zinc", "spectrum:pure_zinc"));
		definitions.add(rawModifyDrops("spectrum", "create_pure_resources_from_ore", "c:ores/zinc",
				"create", ops, blocks, "create:raw_zinc", "spectrum:pure_zinc"));
	}

	private static void addCreateadditionDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("createaddition", "uses_bites", blockIds(blocks,
				"createaddition:chocolate_cake", "createaddition:honey_cake"),
				List.of("bites"), List.of(), "createaddition", ops));
	}

	private static void addDimdoorsDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("dimdoors", "altered_fabric", blockTag(blocks, idTag("dimdoors:fabric")),
				List.of(), List.of(), "dimdoors", ops));
	}

	private static void addDishesDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("dishes", "uses_bites", blockIds(blocks,
				"dishes:potatoeswithcurdcheese", "dishes:tinypotatoeswithcurdcheese", "dishes:schnitzel", "dishes:spaghetti_bolognese",
				"dishes:steak", "dishes:hamburger", "dishes:chickenburger", "dishes:cheeseburger", "dishes:spaceburger", "dishes:fishandchips",
				"dishes:pizzamargherita", "dishes:pizzasalami", "dishes:pizzaham", "dishes:pizzatuna", "dishes:pizzabacon"),
				List.of("bites"), List.of(), "dishes", ops));
		definitions.add(dropSelf("dishes", "uses_sips", blockIds(blocks, "dishes:borscht"),
				List.of("sips"), List.of(), "dishes", ops));
	}

	private static void addEndsDelightDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("ends_delight", "uses_bites", blockIds(blocks, "ends_delight:chorus_fruit_pie"),
				List.of("bites"), List.of(), "ends_delight", ops));
		definitions.add(dropSelf("ends_delight", "uses_servings", blockIds(blocks,
				"ends_delight:steamed_dragon_egg_block", "ends_delight:dragon_meat_stew_block", "ends_delight:grilled_shulker_block"),
				List.of("servings"), List.of(), "ends_delight", ops));
	}

	private static void addFabricaeexnihiloDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("fabricaeexnihilo", "end_cake", blockIds(blocks, "fabricaeexnihilo:end_cake"),
				List.of("bites"), List.of(), "fabricaeexnihilo", ops));
	}

	private static void addFarmersdelightDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("farmersdelight", "uses_bites", blockIds(blocks,
				"farmersdelight:apple_pie", "farmersdelight:sweet_berry_cheesecake", "farmersdelight:chocolate_pie"),
				List.of("bites"), List.of(), "farmersdelight", ops));
		definitions.add(dropSelf("farmersdelight", "uses_composting", blockIds(blocks, "farmersdelight:organic_compost"),
				List.of("composting"), List.of(), "farmersdelight", ops));
		definitions.add(dropSelf("farmersdelight", "uses_servings", blockIds(blocks,
				"farmersdelight:roast_chicken_block", "farmersdelight:stuffed_pumpkin_block", "farmersdelight:honey_glazed_ham_block",
				"farmersdelight:shepherds_pie_block", "farmersdelight:rice_roll_medley_block"),
				List.of("servings"), List.of(), "farmersdelight", ops));
	}

	private static void addFarmersrespiteDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("farmersrespite", "uses_bites", blockIds(blocks,
				"farmersrespite:coffee_cake", "farmersrespite:rose_hip_pie"),
				List.of("bites"), List.of(), "farmersrespite", ops));
	}

	private static void addKibeDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("kibe", "cursed_dirt", blockIds(blocks, "kibe:cursed_dirt"),
				List.of(), List.of(), "kibe", ops));
	}

	private static void addNetherdepthsupgradeDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("netherdepthsupgrade", "uses_servings", blockIds(blocks, "netherdepthsupgrade:nether_rice_roll_medley_block"),
				List.of("servings"), List.of(), "netherdepthsupgrade", ops));
	}

	private static void addNethersdelightDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("nethersdelight", "uses_composting", blockIds(blocks, "nethersdelight:soul_compost"),
				List.of("composting"), List.of(), "nethersdelight", ops));
	}

	private static void addSandwichableDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("sandwichable", "salty_stones", blockIds(blocks,
				"sandwichable:salty_rocks", "sandwichable:salty_stone"),
				List.of(), List.of(), "sandwichable", ops));
	}

	private static void addSpectrumDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("spectrum", "black_materia", blockPredicate(blocks, SpectrumBlocks.BLACK_MATERIA.get()),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "brushable_blocks", blockTag(blocks, SpectrumBlockTags.C_BRUSHABLE_BLOCKS),
				List.of(), List.of("LootTable", "LootTableSeed", "item"), null, ops));
		definitions.add(dropSelf("spectrum", "budding_blocks", blockTag(blocks, Tags.Blocks.BUDDING_BLOCKS),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "buds", blockTag(blocks, Tags.Blocks.BUDS),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "cake", blockPredicate(blocks, Blocks.CAKE),
				List.of("bites"), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "clusters", blockTag(blocks, Tags.Blocks.CLUSTERS),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "composter", blockPredicate(blocks, Blocks.COMPOSTER),
				List.of("level"), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "frogspawn", blockPredicate(blocks, Blocks.FROGSPAWN),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "gilded_blackstone", blockPredicate(blocks, Blocks.GILDED_BLACKSTONE),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "infested_blocks", blockTag(blocks, SpectrumBlockTags.C_INFESTED_BLOCKS),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "preserve_ink", blockTag(blocks, SpectrumBlockTags.INK_STORAGES),
				List.of(), List.of("ink_storage"), null, ops));
		definitions.add(pureResourcesFromOre(ops, blocks));
		definitions.add(dropSelf("spectrum", "reinforced_deepslate", blockPredicate(blocks, Blocks.REINFORCED_DEEPSLATE),
				List.of(), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "respawn_anchor", blockPredicate(blocks, Blocks.RESPAWN_ANCHOR),
				List.of("charges"), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "sculk_shrieker", blockPredicate(blocks, Blocks.SCULK_SHRIEKER),
				List.of("can_summon"), List.of(), null, ops));
		definitions.add(dropSelf("spectrum", "signs", blockTag(blocks, BlockTags.ALL_SIGNS),
				List.of(), List.of("front_text", "back_text", "is_waxed"), null, ops));
		definitions.add(dropSelf("spectrum", "spawner", blockPredicate(blocks, Blocks.SPAWNER),
				List.of(), List.of("SpawnData", "SpawnCount", "MinSpawnDelay", "MaxSpawnDelay", "SpawnRange", "RequiredPlayerRange",
						"SpawnPotentials", "MaxNearbyEntities", "stats"), null, ops));
		definitions.add(dropSelf("spectrum", "splinterspawn_infested_blocks",
				blockTag(blocks, SpectrumBlockTags.SPLINTERSPAWN_INFESTED_BLOCKS), List.of(), List.of(), null, ops));

	}

	private static void addGobberDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(rawModifyDrops("spectrum", "gobber_pure_resources_from_ore", "c:gobber_ores",
				"gobber2", ops, blocks,
				"gobber2:gobber2_globette", "spectrum:pure_globette",
				"gobber2:gobber2_globette_nether", "spectrum:pure_globette_nether",
				"gobber2:gobber2_globette_end", "spectrum:pure_globette_end"));
	}

	private static void addSpelunkeryDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(rawModifyDrops("spelunkery", "pure_resources_from_rough_gems", "c:ores",
				"spelunkery", ops, blocks, "spelunkery:rough_diamond", "spectrum:pure_diamond",
				"spelunkery:rough_emerald", "spectrum:pure_emerald",
				"spelunkery:rough_lazurite", "spectrum:pure_lapis",
				"spelunkery:rough_cinnabar", "spectrum:pure_redstone"));
	}

	private static void addSupplementariesDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("supplementaries", "uses_layers", blockIds(blocks, "supplementaries:fodder"),
				List.of("layers"), List.of(), "supplementaries", ops));
	}

	private static void addTwilightforestDefinitions(List<Definition> definitions, RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		definitions.add(dropSelf("twilightforest", "115", blockIds(blocks, "twilightforest:experiment_115"),
				List.of("omnomnom", "regenerate"), List.of(), "twilightforest", ops));
	}

	private static Definition pureResourcesFromOre(RegistryOps<JsonElement> ops, RegistryLookup<Block> blocks) {
		Map<Ingredient, Item> modifiedDrops = new LinkedHashMap<>();
		modifiedDrops.put(Ingredient.of(Items.COAL), SpectrumItems.PURE_COAL.get());
		modifiedDrops.put(Ingredient.of(Items.RAW_COPPER), SpectrumItems.PURE_COPPER.get());
		modifiedDrops.put(Ingredient.of(Items.DIAMOND), SpectrumItems.PURE_DIAMOND.get());
		modifiedDrops.put(Ingredient.of(Items.ECHO_SHARD), SpectrumItems.PURE_ECHO.get());
		modifiedDrops.put(Ingredient.of(Items.EMERALD), SpectrumItems.PURE_EMERALD.get());
		modifiedDrops.put(Ingredient.of(Items.GLOWSTONE_DUST), SpectrumItems.PURE_GLOWSTONE.get());
		modifiedDrops.put(Ingredient.of(Items.RAW_GOLD), SpectrumItems.PURE_GOLD.get());
		modifiedDrops.put(Ingredient.of(Items.RAW_IRON), SpectrumItems.PURE_IRON.get());
		modifiedDrops.put(Ingredient.of(Items.LAPIS_LAZULI), SpectrumItems.PURE_LAPIS.get());
		modifiedDrops.put(Ingredient.of(Items.PRISMARINE_CRYSTALS), SpectrumItems.PURE_PRISMARINE.get());
		modifiedDrops.put(Ingredient.of(Items.QUARTZ), SpectrumItems.PURE_QUARTZ.get());
		modifiedDrops.put(Ingredient.of(Items.REDSTONE), SpectrumItems.PURE_REDSTONE.get());
		modifiedDrops.put(Ingredient.of(Items.ANCIENT_DEBRIS), SpectrumItems.PURE_NETHERITE_SCRAP.get());
		modifiedDrops.put(Ingredient.of(Items.NETHERITE_SCRAP), SpectrumItems.PURE_NETHERITE_SCRAP.get());
		modifiedDrops.put(Ingredient.of(SpectrumItems.RAW_AZURITE.get()), SpectrumItems.PURE_AZURITE.get());
		modifiedDrops.put(Ingredient.of(SpectrumItems.RAW_MALACHITE.get()), SpectrumItems.PURE_MALACHITE.get());
		return modifyDrops("spectrum", "pure_resources_from_ore", blockTag(blocks, Tags.Blocks.ORES), modifiedDrops, ops);
	}

	private static Definition dropSelf(String namespace, String path, BrokenBlockPredicate block,
									   List<String> stateProperties, List<String> nbt, String modId,
									   RegistryOps<JsonElement> ops) {
		DropSelfResonanceProcessor processor = new DropSelfResonanceProcessor(block, stateProperties, nbt, false);
		JsonObject json = ResonanceProcessor.CODEC.encodeStart(ops, processor).getOrThrow().getAsJsonObject();
		addCondition(json, modId, ops);
		return definition(namespace, path, json);
	}

	private static Definition modifyDrops(String namespace, String path, BrokenBlockPredicate block,
										  Map<Ingredient, Item> modifiedDrops, RegistryOps<JsonElement> ops) {
		ModifyDropsResonanceProcessor processor = new ModifyDropsResonanceProcessor(block, modifiedDrops);
		JsonObject json = ResonanceProcessor.CODEC.encodeStart(ops, processor).getOrThrow().getAsJsonObject();
		return definition(namespace, path, json);
	}

	private static Definition rawModifyDrops(String namespace, String path, String blockTag,
											 String modId, RegistryOps<JsonElement> ops,
											 RegistryLookup<Block> blocks, String... inputOutputPairs) {
		if (inputOutputPairs.length == 0 || inputOutputPairs.length % 2 != 0) {
			throw new IllegalArgumentException("Expected one or more input/output pairs");
		}

		List<ModifyDropsResonanceProcessor.ResourceIdReplacement> modifiedDrops = new ArrayList<>();
		for (int i = 0; i < inputOutputPairs.length; i += 2) {
			ModifyDropsResonanceProcessor.ResourceIdInput input = new ModifyDropsResonanceProcessor.ResourceIdInput(
					ResourceLocation.parse(inputOutputPairs[i]));
			modifiedDrops.add(new ModifyDropsResonanceProcessor.ResourceIdReplacement(
					input, ResourceLocation.parse(inputOutputPairs[i + 1])));
		}

		ModifyDropsResonanceProcessor.ResourceIdDefinition definition = new ModifyDropsResonanceProcessor.ResourceIdDefinition(
				SpectrumResonanceProcessorTypes.MODIFY_DROPS,
				blockTag(blocks, idTag(blockTag)),
				modifiedDrops);
		JsonObject json = ModifyDropsResonanceProcessor.ResourceIdDefinition.CODEC.encodeStart(ops, definition)
				.getOrThrow().getAsJsonObject();
		addCondition(json, modId, ops);
		return definition(namespace, path, json);
	}

	private static void addCondition(JsonObject json, @Nullable String modId, RegistryOps<JsonElement> ops) {
		if (modId == null) {
			return;
		}
		ICondition condition = new SpectrumResourceConditions.IntegrationPackActiveResourceCondition(modId);
		ICondition.writeConditions(ops, json, List.of(condition));
	}

	private static Definition definition(String namespace, String path, JsonObject json) {
		ResourceLocation location = SpectrumCommon.MOD_ID.equals(namespace)
				? SpectrumCommon.locate(path)
				: ResourceLocation.fromNamespaceAndPath(namespace, path);
		return new Definition(location, json);
	}

	private static BrokenBlockPredicate blockPredicate(RegistryLookup<Block> blocks, Block... values) {
		List<Holder<Block>> holders = new ArrayList<>();
		for (Block block : values) {
			ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
			ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
			holders.add(Holder.Reference.createStandAlone(blocks, key));
		}
		return new BrokenBlockPredicate(Optional.of(HolderSet.direct(holders)), Optional.empty());
	}

	private static BrokenBlockPredicate blockIds(RegistryLookup<Block> blocks, String... values) {
		List<Holder<Block>> holders = new ArrayList<>();
		for (String value : values) {
			ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, ResourceLocation.parse(value));
			holders.add(Holder.Reference.createStandAlone(blocks, key));
		}
		return new BrokenBlockPredicate(Optional.of(HolderSet.direct(holders)), Optional.empty());
	}

	@SuppressWarnings("deprecation")
	private static BrokenBlockPredicate blockTag(RegistryLookup<Block> blocks, TagKey<Block> tag) {
		HolderSet.Named<Block> blockSet = HolderSet.emptyNamed(blocks, tag);
		return new BrokenBlockPredicate(Optional.of(blockSet), Optional.empty());
	}

	private static TagKey<Block> idTag(String id) {
		return TagKey.create(Registries.BLOCK, ResourceLocation.parse(id));
	}

	@Override
	public String getName() {
		return "Spectrum Resonance Processors";
	}

}
