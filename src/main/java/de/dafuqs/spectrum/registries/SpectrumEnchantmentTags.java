package de.dafuqs.spectrum.registries;

import de.dafuqs.spectrum.*;
import net.minecraft.core.registries.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.enchantment.*;

@SuppressWarnings("unused")
public class SpectrumEnchantmentTags {

	public static final TagKey<Enchantment> AUTO_KILLS_SILVERFISH = of("effect/auto_kills_silverfish");
	public static final TagKey<Enchantment> DELETES_OVERFLOW = of("effect/deletes_overflow");
	public static final TagKey<Enchantment> DELETES_OVERFLOW_IN_INVENTORY = of("effect/deletes_overflow_in_inventory");
	public static final TagKey<Enchantment> DIMENSIONAL_TELEPORT = of("effect/dimensional_teleport");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_BIG_CATCH = of("exclusive_set/big_catch");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_CLOVERS_FAVOR = of("exclusive_set/clovers_favor");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_DISARMING = of("exclusive_set/disarming");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_EXUBERANCE = of("exclusive_set/exuberance");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_FIRST_STRIKE = of("exclusive_set/first_strike");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_FOUNDRY = of("exclusive_set/foundry");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_IMPROVED_CRITICAL = of("exclusive_set/improved_critical");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_INDESTRUCTIBLE = of("exclusive_set/indestructible");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_INERTIA = of("exclusive_set/inertia");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_INEXORABLE = of("exclusive_set/inexorable");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_INVENTORY_INSERTION = of("exclusive_set/inventory_insertion");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_PEST_CONTROL = of("exclusive_set/pest_control");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_RAZING = of("exclusive_set/razing");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_RESONANCE = of("exclusive_set/resonance");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_SERENDIPITY_REEL = of("exclusive_set/serendipity_reel");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_SNIPING = of("exclusive_set/sniping");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_STEADFAST = of("exclusive_set/steadfast");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_TIGHT_GRIP = of("exclusive_set/tight_grip");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_TREASURE_HUNTER = of("exclusive_set/treasure_hunter");
	public static final TagKey<Enchantment> EXCLUSIVE_SET_VOIDING = of("exclusive_set/voiding");
	public static final TagKey<Enchantment> INDESTRUCTIBLE_EFFECT = of("effect/indestructible");
	public static final TagKey<Enchantment> INVENTORY_INSERTION_EFFECT = of("effect/inventory_insertion");
	public static final TagKey<Enchantment> NO_BLOCK_DROPS = of("effect/no_block_drops");
	public static final TagKey<Enchantment> ON_ARCANE_CHARGES = of("on_arcane_charges");
	public static final TagKey<Enchantment> PREVENTS_INCANDESCENT_EXPLOSION = of("effect/prevents_incandescent_explosion");
	public static final TagKey<Enchantment> PREVENTS_ITEM_DAMAGE = of("effect/prevents_item_damage");
	public static final TagKey<Enchantment> RESONANT_BLOCK_DROPS = of("effect/resonant_block_drops");
	public static final TagKey<Enchantment> SMELTS_MORE_LOOT = of("effect/smelts_more_loot");
	public static final TagKey<Enchantment> SPECTRUM_ENCHANTMENT = of("enchantments");
	
	private static TagKey<Enchantment> of(String id) {
		return TagKey.create(Registries.ENCHANTMENT, SpectrumCommon.locate(id));
	}

}
