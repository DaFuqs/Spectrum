package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.entity.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;

public class SpectrumEntityTypeTagProvider extends SpectrumTagsProvider<EntityType<?>> {

	public SpectrumEntityTypeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, Registries.ENTITY_TYPE);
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
			appender.add(SpectrumEntityTypes.GLASS_ARROW.getKey());
		});
		addTag(EntityTypeTags.ARTHROPOD, false, appender -> {
			appender.add(SpectrumEntityTypes.ERASER.getKey());
			appender.add(SpectrumEntityTypes.SPLINTERSPAWN.getKey());
		});
		addTag(EntityTypeTags.DISMOUNTS_UNDERWATER, false, appender -> {
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
		});
		addTag(EntityTypeTags.FALL_DAMAGE_IMMUNE, false, appender -> {
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
		});
		addTag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES, false, appender -> {
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
		});
		addTag(EntityTypeTags.IMPACT_PROJECTILES, false, appender -> {
			appender.add(SpectrumEntityTypes.INK_PROJECTILE.getKey());
			appender.add(SpectrumEntityTypes.MINING_PROJECTILE.getKey());
			appender.add(SpectrumEntityTypes.BIDENT.getKey());
			appender.add(SpectrumEntityTypes.DRAGON_TALON.getKey());
			appender.add(SpectrumEntityTypes.DRACONIC_TWINSWORD.getKey());
		});
		addTag(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE, false, appender -> {
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
		});
		addTag(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS, false, appender -> {
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
			appender.add(SpectrumEntityTypes.SPLINTERSPAWN.getKey());
		});
		addTag(EntityTypeTags.SKELETONS, false, appender -> {
			appender.add(SpectrumEntityTypes.MARROW.getKey());
		});
		addTag(EntityTypeTags.UNDEAD, false, appender -> {
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
		});
	}

	private void addSpectrumTags() {
		addTag(SpectrumEntityTypeTags.DRACONIC, false, appender -> {
			appender.add(EntityType.ENDER_DRAGON.builtInRegistryHolder().key());
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
		});
		addTag(SpectrumEntityTypeTags.EVERPROMISE_RIBBON_BLACKLISTED, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.add(EntityType.WARDEN.builtInRegistryHolder().key());
		});
		addTag(SpectrumEntityTypeTags.LIGHT_PROJECTILES, false, appender -> {
			appender.add(SpectrumEntityTypes.LIGHT_SHARD.getKey());
			appender.add(SpectrumEntityTypes.LIGHT_SPEAR.getKey());
			appender.add(SpectrumEntityTypes.LIGHT_MINE.getKey());
		});
		addTag(SpectrumEntityTypeTags.POKING_DAMAGE_IMMUNE, false, appender -> {
			appender.addTag(EntityTypeTags.SKELETONS);
			appender.add(EntityType.BEE.builtInRegistryHolder().key());
			appender.add(EntityType.FOX.builtInRegistryHolder().key());
			appender.add(EntityType.OCELOT.builtInRegistryHolder().key());
			appender.add(EntityType.CAT.builtInRegistryHolder().key());
			appender.add(EntityType.WOLF.builtInRegistryHolder().key());
			appender.add(SpectrumEntityTypes.LIZARD.getKey());
			appender.add(SpectrumEntityTypes.ERASER.getKey());
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("ants:ant")));
		});
		addTag(SpectrumEntityTypeTags.PRIMORDIAL_FIRE_IMMUNE, false, appender -> {
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
		});
		addTag(SpectrumEntityTypeTags.SLEEP_IMMUNEISH, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.add(EntityType.SLIME.builtInRegistryHolder().key());
			appender.add(EntityType.MAGMA_CUBE.builtInRegistryHolder().key());
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
		});
		addTag(SpectrumEntityTypeTags.SLEEP_RESISTANT, false, appender -> {
			appender.addTag(EntityTypeTags.ARTHROPOD);
			appender.add(EntityType.EVOKER.builtInRegistryHolder().key());
			appender.add(EntityType.PIGLIN_BRUTE.builtInRegistryHolder().key());
			appender.add(EntityType.SNIFFER.builtInRegistryHolder().key());
			appender.add(EntityType.GUARDIAN.builtInRegistryHolder().key());
			appender.add(EntityType.ELDER_GUARDIAN.builtInRegistryHolder().key());
			appender.add(EntityType.BLAZE.builtInRegistryHolder().key());
			appender.add(EntityType.SHULKER.builtInRegistryHolder().key());
		});
		addTag(SpectrumEntityTypeTags.SLEEP_WEAK, false, appender -> {
			appender.addTag(EntityTypeTags.UNDEAD);
			appender.add(EntityType.ALLAY.builtInRegistryHolder().key());
			appender.add(EntityType.VEX.builtInRegistryHolder().key());
			appender.add(EntityType.COW.builtInRegistryHolder().key());
			appender.add(EntityType.PIG.builtInRegistryHolder().key());
			appender.add(EntityType.SHEEP.builtInRegistryHolder().key());
			appender.add(EntityType.GOAT.builtInRegistryHolder().key());
			appender.add(EntityType.FOX.builtInRegistryHolder().key());
			appender.add(EntityType.WOLF.builtInRegistryHolder().key());
			appender.add(EntityType.HOGLIN.builtInRegistryHolder().key());
			appender.add(EntityType.WARDEN.builtInRegistryHolder().key());
			appender.add(EntityType.RAVAGER.builtInRegistryHolder().key());
			appender.add(EntityType.AXOLOTL.builtInRegistryHolder().key());
			appender.add(EntityType.STRIDER.builtInRegistryHolder().key());
			appender.add(EntityType.FROG.builtInRegistryHolder().key());
			appender.add(SpectrumEntityTypes.EGG_LAYING_WOOLY_PIG.getKey());
		});
		addTag(SpectrumEntityTypeTags.SOULLESS, false, appender -> {
			appender.add(EntityType.ARMOR_STAND.builtInRegistryHolder().key());
			appender.add(SpectrumEntityTypes.PRESERVATION_TURRET.getKey());
		});
		addTag(SpectrumEntityTypeTags.SPAWNER_MANIPULATION_BLACKLISTED, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.add(EntityType.WARDEN.builtInRegistryHolder().key());
		});
		addTag(SpectrumEntityTypeTags.STAFF_OF_REMEMBRANCE_BLACKLISTED, false, appender -> {
			appender.addTag(Tags.EntityTypes.BOSSES);
			appender.addTag(Tags.EntityTypes.CAPTURING_NOT_SUPPORTED);
			appender.add(EntityType.WARDEN.builtInRegistryHolder().key());
		});
		addTag(SpectrumEntityTypeTags.UNDEFLECTABLE, false, appender -> {
			appender.add(TagEntry.optionalElement(ResourceLocation.parse("botania:mana_burst")));
		});
	}

	private void addCommonTags() {
		addTag(Tags.EntityTypes.BOSSES, false, appender -> {
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
		});
		addTag(Tags.EntityTypes.CAPTURING_NOT_SUPPORTED, false, appender -> {
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
		});
		addTag(Tags.EntityTypes.TELEPORTING_NOT_SUPPORTED, false, appender -> {
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
		});
	}

	private void addAdAstraTags() {
		addTag(tag("ad_astra:can_survive_extreme_cold"), false, appender -> {
			appender.add(SpectrumEntityTypes.LIVING_MARKER.getKey());
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
			appender.add(SpectrumEntityTypes.PRESERVATION_TURRET.getKey());
		});
		addTag(tag("ad_astra:can_survive_extreme_heat"), false, appender -> {
			appender.add(SpectrumEntityTypes.LIVING_MARKER.getKey());
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
			appender.add(SpectrumEntityTypes.PRESERVATION_TURRET.getKey());
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
		});
		addTag(tag("ad_astra:can_survive_in_acid_rain"), false, appender -> {
			appender.add(SpectrumEntityTypes.LIVING_MARKER.getKey());
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
			appender.add(SpectrumEntityTypes.PRESERVATION_TURRET.getKey());
			appender.add(SpectrumEntityTypes.ERASER.getKey());
			appender.add(SpectrumEntityTypes.MARROW.getKey());
		});
		addTag(tag("ad_astra:can_survive_in_space"), false, appender -> {
			appender.add(SpectrumEntityTypes.LIVING_MARKER.getKey());
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
			appender.add(SpectrumEntityTypes.PRESERVATION_TURRET.getKey());
		});
		addTag(tag("ad_astra:ignores_air_vortex"), false, appender -> {
			appender.add(SpectrumEntityTypes.LIVING_MARKER.getKey());
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
		});
		addTag(tag("ad_astra:lives_without_oxygen"), false, appender -> {
			appender.add(SpectrumEntityTypes.LIVING_MARKER.getKey());
			appender.add(SpectrumEntityTypes.MONSTROSITY.getKey());
			appender.add(SpectrumEntityTypes.PRESERVATION_TURRET.getKey());
		});
	}

	private void addEstrogenTags() {
		addTag(tag("estrogen:urine_giving"), false, appender -> {
			appender.add(SpectrumEntityTypes.KINDLING.getKey());
		});
	}

	private void addSableTags() {
		addTag(tag("sable:wall_entities"), false, appender -> {
			appender.add(SpectrumEntityTypes.PHANTOM_FRAME.getKey());
			appender.add(SpectrumEntityTypes.GLOW_PHANTOM_FRAME.getKey());
		});
	}

}
