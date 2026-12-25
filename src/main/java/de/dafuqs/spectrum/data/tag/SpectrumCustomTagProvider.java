package de.dafuqs.spectrum.data.tag;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.data.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;

import java.util.concurrent.*;

public class SpectrumCustomTagProvider implements DataProvider {
	
	private final PackOutput.PathProvider pathProvider;
	
	public SpectrumCustomTagProvider(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "tags");
	}
	
	@Override
	public CompletableFuture<?> run(CachedOutput output) {
		return CompletableFuture.allOf(
				write(output, "recipe", ResourceLocation.parse("alloy_forgery:blacklisted_increased_blasting_outputs"),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/blackslag_to_polished_blackslag")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/calcite_to_polished_calcite")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/cobbled_blackslag_to_blackslag")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/polished_basalt_unsmelting")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/polished_blackslag_unsmelting")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/polished_calcite_unsmelting")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/polished_shale_clay_unsmelting")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/shale_clay_to_polished_shale_clay")),
						TagEntry.element(ResourceLocation.parse("spectrum:blasting/smooth_basalt_to_polished_basalt"))
				),
				write(output, "items", ResourceLocation.parse("create:blaze_burner_fuel/special"),
						TagEntry.element(SpectrumItems.PURE_ALCOHOL.getKey().location()),
						TagEntry.element(SpectrumItems.CHRYSOCOLLA.getKey().location())
				),
				write(output, "items", ResourceLocation.parse("dankstorage:unstackable"),
						TagEntry.element(SpectrumBlocks.BOTTOMLESS_BUNDLE.getKey().location()),
						TagEntry.element(SpectrumItems.OMNI_ACCELERATOR.getKey().location()),
						TagEntry.element(SpectrumItems.ENCHANTMENT_CANVAS.getKey().location())
				),
				write(output, "dimension", SpectrumDimensionTags.RUIN_SAFE.location()),
				write(output, "spectrum/lizard_frill_variant", SpectrumLizardFrillVariantTags.NATURAL.location(),
						TagEntry.element(ResourceLocation.parse("spectrum:simple")),
						TagEntry.element(ResourceLocation.parse("spectrum:fancy")),
						TagEntry.element(ResourceLocation.parse("spectrum:ruffled")),
						TagEntry.element(ResourceLocation.parse("spectrum:none"))
				),
				write(output, "spectrum/lizard_horn_variant", SpectrumLizardHornVariantTags.NATURAL.location(),
						TagEntry.element(ResourceLocation.parse("spectrum:horny")),
						TagEntry.element(ResourceLocation.parse("spectrum:straight")),
						TagEntry.element(ResourceLocation.parse("spectrum:flexible")),
						TagEntry.element(ResourceLocation.parse("spectrum:queer")),
						TagEntry.element(ResourceLocation.parse("spectrum:poly"))
				),
				write(output, "blocks", ResourceLocation.parse("yigd:replace_blacklist"),
						TagEntry.tag(SpectrumBlockTags.UNBREAKABLE.location())
				)
		);
	}
	
	private CompletableFuture<?> write(CachedOutput output, String directory, ResourceLocation tagId, TagEntry... entries) {
		JsonObject json = new JsonObject();
		JsonArray values = new JsonArray();
		for (TagEntry entry : entries) {
			values.add(TagEntry.CODEC.encodeStart(JsonOps.INSTANCE, entry).getOrThrow());
		}
		json.add("values", values);
		ResourceLocation path = ResourceLocation.fromNamespaceAndPath(tagId.getNamespace(), directory + "/" + tagId.getPath());
		return DataProvider.saveStable(output, json, pathProvider.json(path));
	}
	
	@Override
	public String getName() {
		return "Spectrum custom tags";
	}
	
}
