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

public class SpectrumAttributeTagProvider extends SpectrumTagsProvider<net.minecraft.world.entity.ai.attributes.Attribute> {

	public SpectrumAttributeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, existingFileHelper, ResourceKey.createRegistryKey(ResourceLocation.parse("minecraft:attribute")));
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		addSpectrumTags();
	}

	private void addSpectrumTags() {
		addTag(SpectrumAttributeTags.INEXORABLE_ARMOR_EFFECTIVE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:generic.movement_efficiency")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:generic.movement_speed")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:generic.flying_speed")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("additionalentityattributes:generic.water_speed")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("additionalentityattributes:generic.lava_speed")));
		});
		addTag(SpectrumAttributeTags.INEXORABLE_HANDHELD_EFFECTIVE, false, appender -> {
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:generic.attack_speed")));
			appender.add(ResourceKey.create(registryKey, ResourceLocation.parse("minecraft:player.mining_efficiency")));
		});
	}

}
