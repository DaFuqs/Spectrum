package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumEnchantmentTagProvider extends SpectrumTagsProvider<net.minecraft.world.item.enchantment.Enchantment> {

	public SpectrumEnchantmentTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:enchantment")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addCommonTags();
		addBiomeMakeoverTags();
		addDarkEnchantingTags();
		addEnchancementTags();
		addEnchantingInfuserTags();
		addTheBumblezoneTags();
	}

	private void addMinecraftTags() {
		addTag(EnchantmentTags.CURSE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:voiding")));
		});
		addTag(EnchantmentTags.PREVENTS_BEE_SPAWNS_WHEN_MINING, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
		});
		addTag(EnchantmentTags.PREVENTS_DECORATED_POT_SHATTERING, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
		});
		addTag(EnchantmentTags.PREVENTS_INFESTED_SPAWNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
		});
		addTag(EnchantmentTags.SMELTS_LOOT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:foundry")));
		});
		addTag(EnchantmentTags.TOOLTIP_ORDER, false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
	}

	private void addSpectrumTags() {
		addTag(SpectrumEnchantmentTags.AUTO_KILLS_SILVERFISH, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pest_control")));
		});
		addTag(SpectrumEnchantmentTags.DELETES_OVERFLOW, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:voiding")));
		});
		addTag(SpectrumEnchantmentTags.DELETES_OVERFLOW_IN_INVENTORY, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:voiding")));
		});
		addTag(SpectrumEnchantmentTags.DIMENSIONAL_TELEPORT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
		});
		addTag(SpectrumEnchantmentTags.INDESTRUCTIBLE_EFFECT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:indestructible")));
		});
		addTag(SpectrumEnchantmentTags.INVENTORY_INSERTION_EFFECT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:inventory_insertion")));
		});
		addTag(SpectrumEnchantmentTags.NO_BLOCK_DROPS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:voiding")));
		});
		addTag(SpectrumEnchantmentTags.PREVENTS_INCANDESCENT_EXPLOSION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
		});
		addTag(SpectrumEnchantmentTags.PREVENTS_ITEM_DAMAGE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:steadfast")));
		});
		addTag(SpectrumEnchantmentTags.RESONANT_BLOCK_DROPS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
		});
		addTag(SpectrumEnchantmentTags.SMELTS_MORE_LOOT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:foundry")));
		});
		addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT, false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:big_catch")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:clovers_favor")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:disarming")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:exuberance")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:first_strike")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:foundry")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:improved_critical")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:indestructible")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:inertia")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:inexorable")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:inventory_insertion")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:pest_control")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:razing")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:resonance")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:serendipity_reel")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:sniping")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:steadfast")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:tight_grip")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:treasure_hunter")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("spectrum:voiding")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_BIG_CATCH, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_CLOVERS_FAVOR, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:looting")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:spirit_plunder")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_DISARMING, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_EXUBERANCE, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_FIRST_STRIKE, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_FOUNDRY, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:silk_touch")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("gofish:deepfry")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_IMPROVED_CRITICAL, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:sharpness")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:haunted")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_INDESTRUCTIBLE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:infinity")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:unbreaking")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:efficiency")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:mending")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:protection")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:sharpness")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:binding_curse")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_INERTIA, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:efficiency")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_INEXORABLE, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_INVENTORY_INSERTION, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_PEST_CONTROL, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_RAZING, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_RESONANCE, false, appender -> {
			appender.addTag(EnchantmentTags.MINING_EXCLUSIVE);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pest_control")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_SERENDIPITY_REEL, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_SNIPING, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:multishot")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_STEADFAST, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_TIGHT_GRIP, false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:rebound")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_TREASURE_HUNTER, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:looting")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("malum:spirit_plunder")));
		});
		addTag(SpectrumEnchantmentTags.EXCLUSIVE_SET_VOIDING, false, appender -> {
		});
		addTag(SpectrumEnchantmentTags.ON_ARCANE_CHARGES, false, appender -> {
			appender.addTag(EnchantmentTags.DAMAGE_EXCLUSIVE);
			appender.addTag(EnchantmentTags.MINING_EXCLUSIVE);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:breach")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:flame")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:looting")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:power")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:unbreaking")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:exuberance")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:indestructible")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:resonance")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:treasure_hunter")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:pest_control")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:disarming")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:voiding")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:steadfast")));
		});
	}

	private void addCommonTags() {
		addTag(Tags.Enchantments.ENTITY_AUXILIARY_MOVEMENT_ENHANCEMENTS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:inexorable")));
		});
		addTag(tag("c:weapon_damage_enhancement"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:first_strike")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:improved_critical")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sniping")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:steadfast")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:tight_grip")));
		});
	}

	private void addBiomeMakeoverTags() {
		addTag(tag("biomemakeover:altar_cant_upgrade"), false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
	}

	private void addDarkEnchantingTags() {
		addTag(tag("dark-enchanting:enchantment/disabled"), false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
	}

	private void addEnchancementTags() {
		addTag(tag("enchancement:never_selectable"), false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
		addTag(tag("enchancement:unselectable"), false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
	}

	private void addEnchantingInfuserTags() {
		addTag(tag("enchantinginfuser:not_obtainable_from_advanced_infuser"), false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
		addTag(tag("enchantinginfuser:not_obtainable_from_normal_infuser"), false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
	}

	private void addTheBumblezoneTags() {
		addTag(tag("the_bumblezone:blacklisted_crystalline_flower_enchantments"), false, appender -> {
			appender.addTag(SpectrumEnchantmentTags.SPECTRUM_ENCHANTMENT);
		});
	}

}
