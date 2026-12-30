package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.worldgen.*;
import net.minecraft.resources.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.effects.*;

public class SpectrumEnchantmentBootstrap {

	private static final ResourceKey<Attribute> LOOT_CHANCE_MULTIPLIER = ResourceKey.create(Registries.ATTRIBUTE, SpectrumCommon.locate("loot_chance_multiplier"));

	public static void bootstrap(BootstrapContext<Enchantment> context) {
		HolderGetter<Item> items = context.lookup(Registries.ITEM);
		HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);
		HolderGetter<Attribute> attributes = context.lookup(Registries.ATTRIBUTE);

		context.register(SpectrumEnchantmentKeys.BIG_CATCH, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_BIG_CATCH), 2, 3,
						Enchantment.constantCost(20), Enchantment.constantCost(50), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_BIG_CATCH))
				.build(SpectrumEnchantmentKeys.BIG_CATCH.location()));

		context.register(SpectrumEnchantmentKeys.CLOVERS_FAVOR, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_CLOVERS_FAVOR), 2, 3,
						Enchantment.constantCost(20), Enchantment.constantCost(50), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_CLOVERS_FAVOR))
				.withEffect(EnchantmentEffectComponents.ATTRIBUTES,
						new EnchantmentAttributeEffect(ResourceLocation.withDefaultNamespace("enchantment.clovers_favor"),
								attributes.getOrThrow(LOOT_CHANCE_MULTIPLIER), LevelBasedValue.perLevel(0.15F),
								AttributeModifier.Operation.ADD_VALUE))
				.build(SpectrumEnchantmentKeys.CLOVERS_FAVOR.location()));

		context.register(SpectrumEnchantmentKeys.DISARMING, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_DISARMING), 1, 2,
						Enchantment.constantCost(10), Enchantment.constantCost(40), 8, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_DISARMING))
				.build(SpectrumEnchantmentKeys.DISARMING.location()));

		MultiplyValue exuberanceMultiplier = new MultiplyValue(LevelBasedValue.perLevel(1.5F, 0.5F));
		context.register(SpectrumEnchantmentKeys.EXUBERANCE, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_EXUBERANCE), 5, 5,
						Enchantment.constantCost(10), Enchantment.constantCost(40), 2, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_EXUBERANCE))
				.withEffect(EnchantmentEffectComponents.BLOCK_EXPERIENCE, exuberanceMultiplier)
				.withEffect(EnchantmentEffectComponents.MOB_EXPERIENCE, exuberanceMultiplier)
				.build(SpectrumEnchantmentKeys.EXUBERANCE.location()));

		context.register(SpectrumEnchantmentKeys.FIRST_STRIKE, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_FIRST_STRIKE), 2, 2,
						Enchantment.constantCost(10), Enchantment.constantCost(40), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_FIRST_STRIKE))
				.build(SpectrumEnchantmentKeys.FIRST_STRIKE.location()));

		context.register(SpectrumEnchantmentKeys.FOUNDRY, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_FOUNDRY), 2, 1,
						Enchantment.constantCost(15), Enchantment.constantCost(65), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_FOUNDRY))
				.build(SpectrumEnchantmentKeys.FOUNDRY.location()));

		context.register(SpectrumEnchantmentKeys.IMPROVED_CRITICAL, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_IMPROVED_CRITICAL), 2, 2,
						Enchantment.constantCost(10), Enchantment.constantCost(40), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_IMPROVED_CRITICAL))
				.build(SpectrumEnchantmentKeys.IMPROVED_CRITICAL.location()));

		context.register(SpectrumEnchantmentKeys.INDESTRUCTIBLE, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_INDESTRUCTIBLE), 2, 1,
						Enchantment.constantCost(30), Enchantment.constantCost(60), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_INDESTRUCTIBLE))
				.build(SpectrumEnchantmentKeys.INDESTRUCTIBLE.location()));

		context.register(SpectrumEnchantmentKeys.INERTIA, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_INERTIA), 1, 3,
						Enchantment.constantCost(10), Enchantment.constantCost(40), 8, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_INERTIA))
				.build(SpectrumEnchantmentKeys.INERTIA.location()));

		context.register(SpectrumEnchantmentKeys.INEXORABLE, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_INEXORABLE), 1, 1,
						Enchantment.constantCost(50), Enchantment.constantCost(100), 8,
						EquipmentSlotGroup.MAINHAND, EquipmentSlotGroup.OFFHAND, EquipmentSlotGroup.CHEST))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_INEXORABLE))
				.build(SpectrumEnchantmentKeys.INEXORABLE.location()));

		context.register(SpectrumEnchantmentKeys.INVENTORY_INSERTION, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_INVENTORY_INSERTION), 2, 1,
						Enchantment.constantCost(15), Enchantment.constantCost(45), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_INVENTORY_INSERTION))
				.build(SpectrumEnchantmentKeys.INVENTORY_INSERTION.location()));

		context.register(SpectrumEnchantmentKeys.PEST_CONTROL, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_PEST_CONTROL), 1, 1,
						Enchantment.constantCost(10), Enchantment.constantCost(30), 8, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_PEST_CONTROL))
				.build(SpectrumEnchantmentKeys.PEST_CONTROL.location()));

		context.register(SpectrumEnchantmentKeys.RAZING, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_RAZING), 5, 3,
						Enchantment.constantCost(20), Enchantment.constantCost(30), 2, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_RAZING))
				.build(SpectrumEnchantmentKeys.RAZING.location()));

		context.register(SpectrumEnchantmentKeys.RESONANCE, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_RESONANCE), 1, 1,
						Enchantment.constantCost(25), Enchantment.constantCost(100), 8, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_RESONANCE))
				.build(SpectrumEnchantmentKeys.RESONANCE.location()));

		context.register(SpectrumEnchantmentKeys.SERENDIPITY_REEL, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_SERENDIPITY_REEL), 2, 2,
						Enchantment.constantCost(40), Enchantment.constantCost(120), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_SERENDIPITY_REEL))
				.build(SpectrumEnchantmentKeys.SERENDIPITY_REEL.location()));

		context.register(SpectrumEnchantmentKeys.SNIPING, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_SNIPING), 1, 2,
						Enchantment.constantCost(20), Enchantment.constantCost(50), 8, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_SNIPING))
				.build(SpectrumEnchantmentKeys.SNIPING.location()));

		context.register(SpectrumEnchantmentKeys.STEADFAST, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_STEADFAST), 10, 1,
						Enchantment.constantCost(30), Enchantment.constantCost(60), 1, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_STEADFAST))
				.build(SpectrumEnchantmentKeys.STEADFAST.location()));

		context.register(SpectrumEnchantmentKeys.TIGHT_GRIP, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_TIGHT_GRIP), 2, 2,
						Enchantment.constantCost(5), Enchantment.constantCost(35), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_TIGHT_GRIP))
				.withEffect(EnchantmentEffectComponents.ATTRIBUTES,
						new EnchantmentAttributeEffect(SpectrumCommon.locate("enchantment.tight_grip"),
								Attributes.ATTACK_SPEED, LevelBasedValue.perLevel(0.0625F),
								AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL))
				.build(SpectrumEnchantmentKeys.TIGHT_GRIP.location()));

		context.register(SpectrumEnchantmentKeys.TROPHY_HUNTER, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_TREASURE_HUNTER), 2, 3,
						Enchantment.constantCost(15), Enchantment.constantCost(45), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_TREASURE_HUNTER))
				.build(SpectrumEnchantmentKeys.TROPHY_HUNTER.location()));

		context.register(SpectrumEnchantmentKeys.VOIDING, Enchantment.enchantment(Enchantment.definition(
						items.getOrThrow(SpectrumItemTags.ENCHANTABLE_VOIDING), 2, 1,
						Enchantment.constantCost(25), Enchantment.constantCost(50), 4, EquipmentSlotGroup.MAINHAND))
				.exclusiveWith(enchantments.getOrThrow(SpectrumEnchantmentTags.EXCLUSIVE_SET_VOIDING))
				.build(SpectrumEnchantmentKeys.VOIDING.location()));
	}

}
