package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumDamageTypeTagProvider extends SpectrumTagsProvider<net.minecraft.world.damagesource.DamageType> {

	public SpectrumDamageTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:damage_type")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addMalumTags();
	}

	private void addMinecraftTags() {
		addTag(DamageTypeTags.ALWAYS_KILLS_ARMOR_STANDS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ink_projectile")));
		});
		addTag(DamageTypeTags.AVOIDS_GUARDIAN_THORNS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:floatblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:decay")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deadly_poison")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:incandescence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ink_projectile")));
		});
		addTag(tag("minecraft:breeze_immune_to"), false, appender -> {
		});
		addTag(DamageTypeTags.BURNS_ARMOR_STANDS, false, appender -> {
		});
		addTag(DamageTypeTags.BYPASSES_ARMOR, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dike_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deadly_poison")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:incandescence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:set_health")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
		});
		addTag(DamageTypeTags.BYPASSES_COOLDOWN, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:irradiance")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:evisceration")));
		});
		addTag(DamageTypeTags.BYPASSES_EFFECTS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:set_health")));
		});
		addTag(DamageTypeTags.BYPASSES_ENCHANTMENTS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:irradiance")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:set_health")));
		});
		addTag(DamageTypeTags.BYPASSES_INVULNERABILITY, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mob_head_drop")));
		});
		addTag(DamageTypeTags.BYPASSES_RESISTANCE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:irradiance")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:set_health")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:evisceration")));
		});
		addTag(DamageTypeTags.BYPASSES_SHIELD, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:floatblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shooting_star")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:impaling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
		});
		addTag(DamageTypeTags.BYPASSES_WOLF_ARMOR, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:set_health")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sleep")));
		});
		addTag(DamageTypeTags.DAMAGES_HELMET, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:floatblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shooting_star")));
		});
		addTag(DamageTypeTags.IGNITES_ARMOR_STANDS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:kindling_cough")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
		});
		addTag(DamageTypeTags.IS_EXPLOSION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:incandescence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:moonstone_strike")));
		});
		addTag(DamageTypeTags.IS_FALL, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:floatblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shooting_star")));
		});
		addTag(DamageTypeTags.IS_FIRE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:kindling_cough")));
		});
		addTag(DamageTypeTags.IS_LIGHTNING, false, appender -> {
		});
		addTag(DamageTypeTags.IS_PROJECTILE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ink_projectile")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:kindling_cough")));
		});
		addTag(DamageTypeTags.NO_IMPACT, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sleep")));
		});
		addTag(DamageTypeTags.NO_KNOCKBACK, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:decay")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dike_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bristle_sprouts")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deadly_poison")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sleep")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:snapping_ivy")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ripping")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
		});
		addTag(DamageTypeTags.PANIC_CAUSES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:evisceration")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:floatblock")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:impaling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:incandescence")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ink_projectile")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:irradiance")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:kindling_cough")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mob_head_drop")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:moonstone_strike")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:shooting_star")));
		});
		addTag(DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bristle_sprouts")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:decay")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dike_gate")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:dragonrot")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:ripping")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:snapping_ivy")));
		});
		addTag(DamageTypeTags.WITCH_RESISTANT_TO, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deadly_poison")));
		});
		addTag(DamageTypeTags.WITHER_IMMUNE_TO, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deadly_poison")));
		});
	}

	private void addSpectrumTags() {
		addTag(SpectrumDamageTypeTags.ALWAYS_DROPS_MOB_HEAD, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:mob_head_drop")));
		});
		addTag(SpectrumDamageTypeTags.BYPASSES_DIKE, false, appender -> {
			appender.addTag(DamageTypeTags.BYPASSES_INVULNERABILITY);
			appender.addTag(DamageTypeTags.IS_DROWNING);
			appender.addTag(DamageTypeTags.NO_IMPACT);
			appender.addTag(DamageTypeTags.BYPASSES_EFFECTS);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:out_of_world")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:generic_kill")));
		});
		addTag(SpectrumDamageTypeTags.BYPASSES_PARRYING, false, appender -> {
			appender.addTag(DamageTypeTags.BYPASSES_INVULNERABILITY);
			appender.addTag(DamageTypeTags.IS_DROWNING);
			appender.addTag(DamageTypeTags.NO_IMPACT);
			appender.addTag(DamageTypeTags.BYPASSES_EFFECTS);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:out_of_world")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:generic_kill")));
		});
		addTag(SpectrumDamageTypeTags.CALCULATES_DAMAGE_BASED_ON_TOUGHNESS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:impaling")));
		});
		addTag(SpectrumDamageTypeTags.DOES_NOT_DAMAGE_ARMOR, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:impaling")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:irradiance")));
		});
		addTag(SpectrumDamageTypeTags.DROPS_LOOT_LIKE_PLAYERS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
		});
		addTag(SpectrumDamageTypeTags.ERASER_HURTS_EXTRA, false, appender -> {
			appender.addTag(DamageTypeTags.IS_LIGHTNING);
			appender.addTag(DamageTypeTags.IS_FIRE);
			appender.addTag(DamageTypeTags.DAMAGES_HELMET);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:snapping_ivy")));
		});
		addTag(SpectrumDamageTypeTags.ERASER_IMMUNE_TO, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:cactus")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:fall")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:sweet_berry_bush")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:midnight_solution")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:deadly_poison")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:bristle_sprouts")));
		});
		addTag(SpectrumDamageTypeTags.INCREASED_ARMOR_DAMAGE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:impaling")));
		});
		addTag(SpectrumDamageTypeTags.PARTLY_IGNORES_PROTECTION, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:evisceration")));
		});
		addTag(SpectrumDamageTypeTags.USES_SET_HEALTH, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:set_health")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:sleep")));
		});
	}

	private void addMalumTags() {
		addTag(tag("malum:can_soul_shatter"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:primordial_fire")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("spectrum:incandescence")));
		});
	}

}
