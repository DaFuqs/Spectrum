package de.dafuqs.spectrum.data.tag;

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
		super(output, lookupProvider, existingFileHelper, Registries.DAMAGE_TYPE);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addMalumTags();
	}

	private void addMinecraftTags() {
		addTag(DamageTypeTags.ALWAYS_KILLS_ARMOR_STANDS, false, appender -> {
			appender.add(SpectrumDamageTypes.INK_PROJECTILE);
		});
		addTag(DamageTypeTags.AVOIDS_GUARDIAN_THORNS, false, appender -> {
			appender.add(SpectrumDamageTypes.FLOATBLOCK);
			appender.add(SpectrumDamageTypes.DECAY);
			appender.add(SpectrumDamageTypes.MIDNIGHT_SOLUTION);
			appender.add(SpectrumDamageTypes.DRAGONROT);
			appender.add(SpectrumDamageTypes.DEADLY_POISON);
			appender.add(SpectrumDamageTypes.INCANDESCENCE);
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
			appender.add(SpectrumDamageTypes.INK_PROJECTILE);
		});
		addTag(tag("minecraft:breeze_immune_to"), false, appender -> {
		});
		addTag(DamageTypeTags.BURNS_ARMOR_STANDS, false, appender -> {
		});
		addTag(DamageTypeTags.BYPASSES_ARMOR, false, appender -> {
			appender.add(SpectrumDamageTypes.MIDNIGHT_SOLUTION);
			appender.add(SpectrumDamageTypes.DRAGONROT);
			appender.add(SpectrumDamageTypes.DIKE_GATE);
			appender.add(SpectrumDamageTypes.DEADLY_POISON);
			appender.add(SpectrumDamageTypes.INCANDESCENCE);
			appender.add(SpectrumDamageTypes.SET_HEALTH);
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
		});
		addTag(DamageTypeTags.BYPASSES_COOLDOWN, false, appender -> {
			appender.add(SpectrumDamageTypes.IRRADIANCE);
			appender.add(SpectrumDamageTypes.EVISCERATION);
		});
		addTag(DamageTypeTags.BYPASSES_EFFECTS, false, appender -> {
			appender.add(SpectrumDamageTypes.SET_HEALTH);
		});
		addTag(DamageTypeTags.BYPASSES_ENCHANTMENTS, false, appender -> {
			appender.add(SpectrumDamageTypes.DRAGONROT);
			appender.add(SpectrumDamageTypes.IRRADIANCE);
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
			appender.add(SpectrumDamageTypes.SET_HEALTH);
		});
		addTag(DamageTypeTags.BYPASSES_INVULNERABILITY, false, appender -> {
			appender.add(SpectrumDamageTypes.MOB_HEAD_DROP);
		});
		addTag(DamageTypeTags.BYPASSES_RESISTANCE, false, appender -> {
			appender.add(SpectrumDamageTypes.IRRADIANCE);
			appender.add(SpectrumDamageTypes.SET_HEALTH);
			appender.add(SpectrumDamageTypes.EVISCERATION);
		});
		addTag(DamageTypeTags.BYPASSES_SHIELD, false, appender -> {
			appender.add(SpectrumDamageTypes.FLOATBLOCK);
			appender.add(SpectrumDamageTypes.SHOOTING_STAR);
			appender.add(SpectrumDamageTypes.IMPALING);
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
		});
		addTag(DamageTypeTags.BYPASSES_WOLF_ARMOR, false, appender -> {
			appender.add(SpectrumDamageTypes.SET_HEALTH);
			appender.add(SpectrumDamageTypes.SLEEP);
		});
		addTag(DamageTypeTags.DAMAGES_HELMET, false, appender -> {
			appender.add(SpectrumDamageTypes.FLOATBLOCK);
			appender.add(SpectrumDamageTypes.SHOOTING_STAR);
		});
		addTag(DamageTypeTags.IGNITES_ARMOR_STANDS, false, appender -> {
			appender.add(SpectrumDamageTypes.KINDLING_COUGH);
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
		});
		addTag(DamageTypeTags.IS_EXPLOSION, false, appender -> {
			appender.add(SpectrumDamageTypes.INCANDESCENCE);
			appender.add(SpectrumDamageTypes.MOONSTONE_STRIKE);
		});
		addTag(DamageTypeTags.IS_FALL, false, appender -> {
			appender.add(SpectrumDamageTypes.FLOATBLOCK);
			appender.add(SpectrumDamageTypes.SHOOTING_STAR);
		});
		addTag(DamageTypeTags.IS_FIRE, false, appender -> {
			appender.add(SpectrumDamageTypes.KINDLING_COUGH);
		});
		addTag(DamageTypeTags.IS_LIGHTNING, false, appender -> {
		});
		addTag(DamageTypeTags.IS_PROJECTILE, false, appender -> {
			appender.add(SpectrumDamageTypes.INK_PROJECTILE);
			appender.add(SpectrumDamageTypes.KINDLING_COUGH);
		});
		addTag(DamageTypeTags.NO_IMPACT, false, appender -> {
			appender.add(SpectrumDamageTypes.SLEEP);
		});
		addTag(DamageTypeTags.NO_KNOCKBACK, false, appender -> {
			appender.add(SpectrumDamageTypes.DECAY);
			appender.add(SpectrumDamageTypes.DIKE_GATE);
			appender.add(SpectrumDamageTypes.MIDNIGHT_SOLUTION);
			appender.add(SpectrumDamageTypes.BRISTLE_SPROUTS);
			appender.add(SpectrumDamageTypes.DEADLY_POISON);
			appender.add(SpectrumDamageTypes.SLEEP);
			appender.add(SpectrumDamageTypes.SNAPPING_IVY);
			appender.add(SpectrumDamageTypes.RIPPING);
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
		});
		addTag(DamageTypeTags.PANIC_CAUSES, false, appender -> {
			appender.add(SpectrumDamageTypes.EVISCERATION);
			appender.add(SpectrumDamageTypes.FLOATBLOCK);
			appender.add(SpectrumDamageTypes.IMPALING);
			appender.add(SpectrumDamageTypes.INCANDESCENCE);
			appender.add(SpectrumDamageTypes.INK_PROJECTILE);
			appender.add(SpectrumDamageTypes.IRRADIANCE);
			appender.add(SpectrumDamageTypes.KINDLING_COUGH);
			appender.add(SpectrumDamageTypes.MOB_HEAD_DROP);
			appender.add(SpectrumDamageTypes.MOONSTONE_STRIKE);
			appender.add(SpectrumDamageTypes.SHOOTING_STAR);
		});
		addTag(DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES, false, appender -> {
			appender.add(SpectrumDamageTypes.BRISTLE_SPROUTS);
			appender.add(SpectrumDamageTypes.DECAY);
			appender.add(SpectrumDamageTypes.DIKE_GATE);
			appender.add(SpectrumDamageTypes.DRAGONROT);
			appender.add(SpectrumDamageTypes.MIDNIGHT_SOLUTION);
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
			appender.add(SpectrumDamageTypes.RIPPING);
			appender.add(SpectrumDamageTypes.SNAPPING_IVY);
		});
		addTag(DamageTypeTags.WITCH_RESISTANT_TO, false, appender -> {
			appender.add(SpectrumDamageTypes.MIDNIGHT_SOLUTION);
			appender.add(SpectrumDamageTypes.DEADLY_POISON);
		});
		addTag(DamageTypeTags.WITHER_IMMUNE_TO, false, appender -> {
			appender.add(SpectrumDamageTypes.DEADLY_POISON);
		});
	}

	private void addSpectrumTags() {
		addTag(SpectrumDamageTypeTags.ALWAYS_DROPS_MOB_HEAD, false, appender -> {
			appender.add(SpectrumDamageTypes.MOB_HEAD_DROP);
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
			appender.add(SpectrumDamageTypes.IMPALING);
		});
		addTag(SpectrumDamageTypeTags.DOES_NOT_DAMAGE_ARMOR, false, appender -> {
			appender.add(SpectrumDamageTypes.IMPALING);
			appender.add(SpectrumDamageTypes.IRRADIANCE);
		});
		addTag(SpectrumDamageTypeTags.DROPS_LOOT_LIKE_PLAYERS, false, appender -> {
			appender.add(SpectrumDamageTypes.MIDNIGHT_SOLUTION);
		});
		addTag(SpectrumDamageTypeTags.ERASER_HURTS_EXTRA, false, appender -> {
			appender.addTag(DamageTypeTags.IS_LIGHTNING);
			appender.addTag(DamageTypeTags.IS_FIRE);
			appender.addTag(DamageTypeTags.DAMAGES_HELMET);
			appender.add(SpectrumDamageTypes.SNAPPING_IVY);
		});
		addTag(SpectrumDamageTypeTags.ERASER_IMMUNE_TO, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:cactus")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:fall")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:sweet_berry_bush")));
			appender.add(SpectrumDamageTypes.MIDNIGHT_SOLUTION);
			appender.add(SpectrumDamageTypes.DEADLY_POISON);
			appender.add(SpectrumDamageTypes.BRISTLE_SPROUTS);
		});
		addTag(SpectrumDamageTypeTags.INCREASED_ARMOR_DAMAGE, false, appender -> {
			appender.add(SpectrumDamageTypes.IMPALING);
		});
		addTag(SpectrumDamageTypeTags.PARTLY_IGNORES_PROTECTION, false, appender -> {
			appender.add(SpectrumDamageTypes.EVISCERATION);
		});
		addTag(SpectrumDamageTypeTags.USES_SET_HEALTH, false, appender -> {
			appender.add(SpectrumDamageTypes.SET_HEALTH);
			appender.add(SpectrumDamageTypes.SLEEP);
		});
	}

	private void addMalumTags() {
		addTag(tag("malum:can_soul_shatter"), false, appender -> {
			appender.add(SpectrumDamageTypes.PRIMORDIAL_FIRE);
			appender.add(SpectrumDamageTypes.INCANDESCENCE);
		});
	}

}
