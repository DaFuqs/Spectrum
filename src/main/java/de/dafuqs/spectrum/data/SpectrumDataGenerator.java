package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.data.color.*;
import de.dafuqs.spectrum.data.recipe.*;
import de.dafuqs.spectrum.data.tag.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.neoforged.neoforge.common.data.*;
import net.neoforged.neoforge.data.event.*;
import net.neoforged.neoforge.registries.*;

public class SpectrumDataGenerator {
	
	public static void gatherData(GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput output = generator.getPackOutput();
		ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
		
		if (event.includeServer()) {
			event.createDatapackRegistryObjects(new RegistrySetBuilder()
							.add(Registries.DAMAGE_TYPE, SpectrumDamageTypeBootstrap::bootstrap)
							.add(Registries.ENCHANTMENT, SpectrumEnchantmentBootstrap::bootstrap)
							.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, SpectrumBiomeModifierBootstrap::bootstrap), SpectrumBiomeModifierBootstrap::addConditions);
			
			// Recipes
			generator.addProvider(true, new SpectrumRecipeProvider(output, event.getLookupProvider()));
			generator.addProvider(true, new SpectrumCinderhearthConditionalRecipeProvider(output));
			generator.addProvider(true, new SpectrumGatedCraftingIntegrationRecipeProvider(output));
			generator.addProvider(true, new SpectrumFluidConvertingConditionalRecipeProvider(output));
			generator.addProvider(true, new SpectrumInkConvertingIntegrationRecipeProvider(output));

			// Tags
			generator.addProvider(true, new SpectrumAdvancementProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumBlockTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumItemTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumEntityTypeTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumEnchantmentTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumFluidTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumBiomeTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumStructureTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumDamageTypeTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumBlockEntityTypeTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumAttributeTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumBannerPatternTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumMobEffectTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumPoiTypeTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumInkColorTagProvider(output, event.getLookupProvider(), existingFileHelper));
			generator.addProvider(true, new SpectrumCustomTagProvider(output));
			
			// Data Loaders
			generator.addProvider(true, new SpectrumNaturesStaffConversionProvider(output));
			generator.addProvider(true, new SpectrumCrystalApothecaryProvider(output));
			generator.addProvider(true, new SpectrumResonanceProcessorProvider(output, event.getLookupProvider()));
			generator.addProvider(true, new SpectrumEntityFishingProvider(output));
			generator.addProvider(true, new SpectrumLootModifierProvider(output, event.getLookupProvider()));
			
			// Color Mappings
			generator.addProvider(true, new SpectrumItemColorMappingProvider(output));
			generator.addProvider(true, new SpectrumFluidColorMappingProvider(output));
			
			// Misc
			generator.addProvider(true, new SpectrumDataMapProvider(output, event.getLookupProvider()));
		}

		if (event.includeClient()) {
			generator.addProvider(true, new SpectrumBlockStateProvider(output, existingFileHelper));
			generator.addProvider(true, new SpectrumBiomeRenderingProvider(output));
			generator.addProvider(true, new SpectrumParticleSpawnerProvider(output));
		}
	}
	
}
