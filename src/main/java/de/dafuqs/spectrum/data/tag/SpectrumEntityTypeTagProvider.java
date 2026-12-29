package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumEntityTypeTagProvider extends SpectrumTagsProvider<net.minecraft.world.entity.EntityType<?>> {

	public SpectrumEntityTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:entity_type")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addMinecraftTags();
		addSpectrumTags();
		addCommonTags();
		addAdAstraTags();
		addEstrogenTags();
		addSableTags();
	}

	private void addMinecraftTags() {
		addTag(EntityTypeTags.ARROWS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("glass_arrow")));
		});
		addTag(EntityTypeTags.ARTHROPOD, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("eraser")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("splinterspawn")));
		});
		addTag(EntityTypeTags.DISMOUNTS_UNDERWATER, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
		});
		addTag(EntityTypeTags.FALL_DAMAGE_IMMUNE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
		});
		addTag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
		});
		addTag(EntityTypeTags.IMPACT_PROJECTILES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("ink_projectile")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("mining_projectile")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("bident")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("dragon_talon")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("draconic_twinsword")));
		});
		addTag(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
		});
		addTag(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("splinterspawn")));
		});
		addTag(EntityTypeTags.SKELETONS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("marrow")));
		});
		addTag(EntityTypeTags.UNDEAD, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
		});
	}

	private void addSpectrumTags() {
		addTag(SpectrumEntityTypeTags.DRACONIC, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:ender_dragon")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
		});
		addTag(SpectrumEntityTypeTags.EVERPROMISE_RIBBON_BLACKLISTED, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:warden")));
		});
		addTag(SpectrumEntityTypeTags.LIGHT_PROJECTILES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("light_shard")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("light_spear")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("light_mine")));
		});
		addTag(SpectrumEntityTypeTags.POKING_DAMAGE_IMMUNE, false, appender -> {
			appender.addTag(EntityTypeTags.SKELETONS);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:bee")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:fox")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:ocelot")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:cat")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:wolf")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("lizard")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("eraser")));
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("ants:ant")));
		});
		addTag(SpectrumEntityTypeTags.PRIMORDIAL_FIRE_IMMUNE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
		});
		addTag(SpectrumEntityTypeTags.SLEEP_IMMUNEISH, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:slime")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:magma_cube")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
		});
		addTag(SpectrumEntityTypeTags.SLEEP_RESISTANT, false, appender -> {
			appender.addTag(EntityTypeTags.ARTHROPOD);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:evoker")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:piglin_brute")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:sniffer")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:guardian")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:elder_guardian")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:blaze")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:shulker")));
		});
		addTag(SpectrumEntityTypeTags.SLEEP_WEAK, false, appender -> {
			appender.addTag(EntityTypeTags.UNDEAD);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:allay")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:vex")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:cow")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:pig")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:sheep")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:goat")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:fox")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:wolf")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:hoglin")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:warden")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:ravager")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:axolotl")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:strider")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:frog")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("egg_laying_wooly_pig")));
		});
		addTag(SpectrumEntityTypeTags.SOULLESS, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:armor_stand")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("preservation_turret")));
		});
		addTag(SpectrumEntityTypeTags.SPAWNER_MANIPULATION_BLACKLISTED, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:warden")));
		});
		addTag(SpectrumEntityTypeTags.STAFF_OF_REMEMBRANCE_BLACKLISTED, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.addTag(Tags.EntityTypes.CAPTURING_NOT_SUPPORTED);
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:warden")));
		});
		addTag(SpectrumEntityTypeTags.UNDEFLECTABLE, false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:mana_burst")));
		});
	}

	private void addCommonTags() {
		addTag(Tags.EntityTypes.BOSSES, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
		});
		addTag(Tags.EntityTypes.CAPTURING_NOT_SUPPORTED, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
		});
		addTag(Tags.EntityTypes.TELEPORTING_NOT_SUPPORTED, false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
		});
	}

	private void addAdAstraTags() {
		addTag(tag("ad_astra:can_survive_extreme_cold"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("living_marker")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("preservation_turret")));
		});
		addTag(tag("ad_astra:can_survive_extreme_heat"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("living_marker")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("preservation_turret")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
		});
		addTag(tag("ad_astra:can_survive_in_acid_rain"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("living_marker")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("preservation_turret")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("eraser")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("marrow")));
		});
		addTag(tag("ad_astra:can_survive_in_space"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("living_marker")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("preservation_turret")));
		});
		addTag(tag("ad_astra:ignores_air_vortex"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("living_marker")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
		});
		addTag(tag("ad_astra:lives_without_oxygen"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("living_marker")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("monstrosity")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("preservation_turret")));
		});
	}

	private void addEstrogenTags() {
		addTag(tag("estrogen:urine_giving"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("kindling")));
		});
	}

	private void addSableTags() {
		addTag(tag("sable:wall_entities"), false, appender -> {
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("phantom_frame")));
			appender.add(ResourceKey.create(registryKey, SpectrumCommon.locate("glow_phantom_frame")));
		});
	}

}
