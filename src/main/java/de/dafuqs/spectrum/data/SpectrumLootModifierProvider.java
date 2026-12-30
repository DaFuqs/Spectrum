package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.entity.predicates.*;
import de.dafuqs.spectrum.loot.modifiers.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.axolotl.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.concurrent.*;

public class SpectrumLootModifierProvider extends GlobalLootModifierProvider {

	public SpectrumLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, SpectrumCommon.MOD_ID);
	}

	@Override
	protected void start() {
		add("archaeology_additions", new SnifferDiggingAdditionsLootModifier(
				new LootItemCondition[0],
				List.of(
						BuiltInLootTables.OCEAN_RUIN_COLD_ARCHAEOLOGY.location(),
						BuiltInLootTables.OCEAN_RUIN_WARM_ARCHAEOLOGY.location(),
						BuiltInLootTables.DESERT_PYRAMID_ARCHAEOLOGY.location(),
						BuiltInLootTables.DESERT_WELL_ARCHAEOLOGY.location(),
						BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_COMMON.location(),
						BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_RARE.location()
				),
				UniformInt.of(1, 2), 0.05F, false));

		add("sniffer_sniffing", new SnifferDiggingAdditionsLootModifier(
				new LootItemCondition[0],
				List.of(BuiltInLootTables.SNIFFER_DIGGING.location()),
				ConstantInt.of(1), 0.1F, true));

		add("trophy_hunter", new TrophyHunterLootModifier(new LootItemCondition[0], trophyHunterEntries()));
	}

	private static List<TrophyHunterLootModifier.Entry> trophyHunterEntries() {
		return List.of(
				entry(EntityType.CREEPER, Items.CREEPER_HEAD, 0.02F),
				entry(EntityType.SKELETON, Items.SKELETON_SKULL, 0.02F),
				entry(EntityType.WITHER_SKELETON, Items.WITHER_SKELETON_SKULL, 0.1F),
				entry(EntityType.ZOMBIE, Items.ZOMBIE_HEAD, 0.02F),
				entry(EntityType.PIGLIN, Items.PIGLIN_HEAD, 0.02F),
				entry(SpectrumSkullType.PIGLIN_BRUTE, 0.02F),
				entry(EntityType.ENDER_DRAGON, Items.DRAGON_HEAD, 0.35F),
				entry(SpectrumSkullType.SHEEP, 0.02F),
				entry(SpectrumSkullType.BAT, 0.02F),
				entry(SpectrumSkullType.BLAZE, 0.02F),
				entry(SpectrumSkullType.CAT, 0.02F),
				entry(SpectrumSkullType.CAVE_SPIDER, 0.02F),
				entry(SpectrumSkullType.CHICKEN, 0.02F),
				entry(SpectrumSkullType.COD, 0.02F),
				entry(SpectrumSkullType.COW, 0.02F),
				entry(SpectrumSkullType.DONKEY, 0.02F),
				entry(SpectrumSkullType.DROWNED, 0.02F),
				entry(SpectrumSkullType.ELDER_GUARDIAN, 0.02F),
				entry(SpectrumSkullType.ENDERMAN, 0.02F),
				entry(SpectrumSkullType.ENDERMITE, 0.02F),
				entry(SpectrumSkullType.EVOKER, 0.02F),
				entry(SpectrumSkullType.GHAST, 0.02F),
				entry(SpectrumSkullType.GUARDIAN, 0.02F),
				entry(SpectrumSkullType.HOGLIN, 0.02F),
				entry(SpectrumSkullType.HORSE, 0.02F),
				entry(SpectrumSkullType.HUSK, 0.02F),
				entry(SpectrumSkullType.ILLUSIONER, 0.02F),
				entry(SpectrumSkullType.IRON_GOLEM, 0.02F),
				entry(SpectrumSkullType.LLAMA, 0.02F),
				entry(SpectrumSkullType.MAGMA_CUBE, 0.02F),
				entry(SpectrumSkullType.MULE, 0.02F),
				entry(SpectrumSkullType.OCELOT, 0.02F),
				entry(SpectrumSkullType.PANDA, 0.02F),
				entry(SpectrumSkullType.PHANTOM, 0.02F),
				entry(SpectrumSkullType.PIG, 0.02F),
				entry(SpectrumSkullType.POLAR_BEAR, 0.02F),
				entry(SpectrumSkullType.PUFFERFISH, 0.02F),
				entry(SpectrumSkullType.RABBIT, 0.02F),
				entry(SpectrumSkullType.RAVAGER, 0.02F),
				entry(SpectrumSkullType.SALMON, 0.02F),
				entry(SpectrumSkullType.SILVERFISH, 0.02F),
				entry(SpectrumSkullType.SLIME, 0.02F),
				entry(SpectrumSkullType.SNOW_GOLEM, 0.02F),
				entry(SpectrumSkullType.SPIDER, 0.02F),
				entry(SpectrumSkullType.SQUID, 0.02F),
				entry(SpectrumSkullType.STRAY, 0.02F),
				entry(SpectrumSkullType.STRIDER, 0.02F),
				entry(SpectrumSkullType.TURTLE, 0.02F),
				entry(SpectrumSkullType.VEX, 0.02F),
				entry(SpectrumSkullType.VILLAGER, 0.02F),
				entry(SpectrumSkullType.VINDICATOR, 0.02F),
				entry(SpectrumSkullType.WANDERING_TRADER, 0.02F),
				entry(SpectrumSkullType.WITCH, 0.02F),
				entry(SpectrumSkullType.WITHER, 0.15F),
				entry(SpectrumSkullType.WOLF, 0.02F),
				entry(SpectrumSkullType.ZOGLIN, 0.02F),
				entry(SpectrumSkullType.ZOMBIE_VILLAGER, 0.02F),
				entry(SpectrumSkullType.ZOMBIFIED_PIGLIN, 0.02F),
				entry(SpectrumSkullType.BEE, 0.02F),
				entry(SpectrumSkullType.TROPICAL_FISH, 0.02F),
				entry(SpectrumSkullType.GOAT, 0.02F),
				entry(SpectrumSkullType.GLOW_SQUID, 0.02F),
				entry(SpectrumSkullType.WARDEN, 0.2F),
				entry(SpectrumSkullType.TADPOLE, 0.02F),
				entry(SpectrumSkullType.ALLAY, 0.02F),
				entry(SpectrumSkullType.CAMEL, 0.02F),
				entry(SpectrumSkullType.SNIFFER, 0.02F),
				entry(SpectrumSkullType.SKELETON_HORSE, 0.02F),
				entry(SpectrumSkullType.ZOMBIE_HORSE, 0.02F),
				entry(SpectrumSkullType.DOLPHIN, 0.02F),
				entry(SpectrumSkullType.PILLAGER, 0.02F),
				entry(SpectrumSkullType.ARMADILLO, 0.02F),
				entry(SpectrumSkullType.BREEZE, 0.02F),
				entry(SpectrumSkullType.BOGGED, 0.02F),
				entry(SpectrumSkullType.EGG_LAYING_WOOLY_PIG, 0.02F),
				entry(SpectrumSkullType.KINDLING, 0.02F),
				entry(SpectrumSkullType.PRESERVATION_TURRET, 0.02F),
				entry(SpectrumSkullType.MONSTROSITY, 1.0F),
				entry(SpectrumSkullType.ERASER, 0.02F),
				entry(SpectrumSkullType.MARROW, 0.02F),
				entry(SpectrumSkullType.SPLINTERSPAWN, 0.02F),
				entry(SpectrumSkullType.KOI, 0.02F),
				entry(SpectrumSkullType.CRAWFISH, 0.02F),
				entry(SpectrumSkullType.FROG_COLD, 0.02F, EntitySubPredicates.frogVariant(BuiltInRegistries.FROG_VARIANT.getHolderOrThrow(FrogVariant.COLD))),
				entry(SpectrumSkullType.FROG_TEMPERATE, 0.02F, EntitySubPredicates.frogVariant(BuiltInRegistries.FROG_VARIANT.getHolderOrThrow(FrogVariant.TEMPERATE))),
				entry(SpectrumSkullType.FROG_WARM, 0.02F, EntitySubPredicates.frogVariant(BuiltInRegistries.FROG_VARIANT.getHolderOrThrow(FrogVariant.WARM))),
				entry(SpectrumSkullType.FOX_RED, 0.02F, EntitySubPredicates.FOX.createPredicate(Fox.Type.RED)),
				entry(SpectrumSkullType.FOX_ARCTIC, 0.02F, EntitySubPredicates.FOX.createPredicate(Fox.Type.SNOW)),
				entry(SpectrumSkullType.MOOSHROOM_RED, 0.02F, EntitySubPredicates.MOOSHROOM.createPredicate(MushroomCow.MushroomType.RED)),
				entry(SpectrumSkullType.MOOSHROOM_BROWN, 0.02F, EntitySubPredicates.MOOSHROOM.createPredicate(MushroomCow.MushroomType.BROWN)),
				entry(SpectrumSkullType.SHULKER, 0.05F, new ShulkerPredicate(Optional.empty())),
				shulkerEntry(SpectrumSkullType.SHULKER_BLACK, DyeColor.BLACK),
				shulkerEntry(SpectrumSkullType.SHULKER_BLUE, DyeColor.BLUE),
				shulkerEntry(SpectrumSkullType.SHULKER_BROWN, DyeColor.BROWN),
				shulkerEntry(SpectrumSkullType.SHULKER_CYAN, DyeColor.CYAN),
				shulkerEntry(SpectrumSkullType.SHULKER_GRAY, DyeColor.GRAY),
				shulkerEntry(SpectrumSkullType.SHULKER_GREEN, DyeColor.GREEN),
				shulkerEntry(SpectrumSkullType.SHULKER_LIGHT_BLUE, DyeColor.LIGHT_BLUE),
				shulkerEntry(SpectrumSkullType.SHULKER_LIGHT_GRAY, DyeColor.LIGHT_GRAY),
				shulkerEntry(SpectrumSkullType.SHULKER_LIME, DyeColor.LIME),
				shulkerEntry(SpectrumSkullType.SHULKER_MAGENTA, DyeColor.MAGENTA),
				shulkerEntry(SpectrumSkullType.SHULKER_ORANGE, DyeColor.ORANGE),
				shulkerEntry(SpectrumSkullType.SHULKER_PINK, DyeColor.PINK),
				shulkerEntry(SpectrumSkullType.SHULKER_PURPLE, DyeColor.PURPLE),
				shulkerEntry(SpectrumSkullType.SHULKER_RED, DyeColor.RED),
				shulkerEntry(SpectrumSkullType.SHULKER_WHITE, DyeColor.WHITE),
				shulkerEntry(SpectrumSkullType.SHULKER_YELLOW, DyeColor.YELLOW),
				lizardEntry(SpectrumSkullType.LIZARD_BLACK, InkColors.BLACK),
				lizardEntry(SpectrumSkullType.LIZARD_BLUE, InkColors.BLUE),
				lizardEntry(SpectrumSkullType.LIZARD_BROWN, InkColors.BROWN),
				lizardEntry(SpectrumSkullType.LIZARD_CYAN, InkColors.CYAN),
				lizardEntry(SpectrumSkullType.LIZARD_GRAY, InkColors.GRAY),
				lizardEntry(SpectrumSkullType.LIZARD_GREEN, InkColors.GREEN),
				lizardEntry(SpectrumSkullType.LIZARD_LIGHT_BLUE, InkColors.LIGHT_BLUE),
				lizardEntry(SpectrumSkullType.LIZARD_LIGHT_GRAY, InkColors.LIGHT_GRAY),
				lizardEntry(SpectrumSkullType.LIZARD_LIME, InkColors.LIME),
				lizardEntry(SpectrumSkullType.LIZARD_MAGENTA, InkColors.MAGENTA),
				lizardEntry(SpectrumSkullType.LIZARD_ORANGE, InkColors.ORANGE),
				lizardEntry(SpectrumSkullType.LIZARD_PINK, InkColors.PINK),
				lizardEntry(SpectrumSkullType.LIZARD_PURPLE, InkColors.PURPLE),
				lizardEntry(SpectrumSkullType.LIZARD_RED, InkColors.RED),
				lizardEntry(SpectrumSkullType.LIZARD_WHITE, InkColors.WHITE),
				lizardEntry(SpectrumSkullType.LIZARD_YELLOW, InkColors.YELLOW),
				entry(SpectrumSkullType.AXOLOTL_LEUCISTIC, 0.02F, EntitySubPredicates.AXOLOTL.createPredicate(Axolotl.Variant.LUCY)),
				entry(SpectrumSkullType.AXOLOTL_WILD, 0.02F, EntitySubPredicates.AXOLOTL.createPredicate(Axolotl.Variant.WILD)),
				entry(SpectrumSkullType.AXOLOTL_GOLD, 0.02F, EntitySubPredicates.AXOLOTL.createPredicate(Axolotl.Variant.GOLD)),
				entry(SpectrumSkullType.AXOLOTL_CYAN, 0.02F, EntitySubPredicates.AXOLOTL.createPredicate(Axolotl.Variant.CYAN)),
				entry(SpectrumSkullType.AXOLOTL_BLUE, 0.02F, EntitySubPredicates.AXOLOTL.createPredicate(Axolotl.Variant.BLUE)),
				entry(SpectrumSkullType.PARROT_RED_BLUE, 0.02F, EntitySubPredicates.PARROT.createPredicate(Parrot.Variant.RED_BLUE)),
				entry(SpectrumSkullType.PARROT_BLUE, 0.02F, EntitySubPredicates.PARROT.createPredicate(Parrot.Variant.BLUE)),
				entry(SpectrumSkullType.PARROT_GREEN, 0.02F, EntitySubPredicates.PARROT.createPredicate(Parrot.Variant.GREEN)),
				entry(SpectrumSkullType.PARROT_YELLOW_BLUE, 0.02F, EntitySubPredicates.PARROT.createPredicate(Parrot.Variant.YELLOW_BLUE)),
				entry(SpectrumSkullType.PARROT_GRAY, 0.02F, EntitySubPredicates.PARROT.createPredicate(Parrot.Variant.GRAY))
		);
	}

	private static TrophyHunterLootModifier.Entry entry(SpectrumSkullType skullType, float chance) {
		var skull = Objects.requireNonNull(SpectrumSkullBlock.MOB_HEADS.get(skullType), "Missing skull block for " + skullType);
		return entry(skullType.getEntityType().get(), skull.asItem(), chance);
	}

	private static TrophyHunterLootModifier.Entry entry(SpectrumSkullType skullType, float chance, EntitySubPredicate subPredicate) {
		var skull = Objects.requireNonNull(SpectrumSkullBlock.MOB_HEADS.get(skullType), "Missing skull block for " + skullType);
		return new TrophyHunterLootModifier.Entry(
				EntityPredicate.Builder.entity().of(skullType.getEntityType().get()).subPredicate(subPredicate).build(),
				new ItemStack(skull.asItem()), chance);
	}

	private static TrophyHunterLootModifier.Entry shulkerEntry(SpectrumSkullType skullType, DyeColor color) {
		return entry(skullType, 0.05F, new ShulkerPredicate(Optional.of(color)));
	}

	private static TrophyHunterLootModifier.Entry lizardEntry(SpectrumSkullType skullType, InkColor color) {
		return entry(skullType, 0.05F, new LizardPredicate(Optional.of(color), Optional.empty(), Optional.empty()));
	}

	private static TrophyHunterLootModifier.Entry entry(EntityType<?> entityType, Item item, float chance) {
		return new TrophyHunterLootModifier.Entry(
				EntityPredicate.Builder.entity().of(entityType).build(), new ItemStack(item), chance);
	}

}
