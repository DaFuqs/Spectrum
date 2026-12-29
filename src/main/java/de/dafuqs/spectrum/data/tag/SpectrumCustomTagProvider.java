package de.dafuqs.spectrum.data.tag;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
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
						TagEntry.element(SpectrumCommon.locate("blasting/blackslag_to_polished_blackslag")),
						TagEntry.element(SpectrumCommon.locate("blasting/calcite_to_polished_calcite")),
						TagEntry.element(SpectrumCommon.locate("blasting/cobbled_blackslag_to_blackslag")),
						TagEntry.element(SpectrumCommon.locate("blasting/polished_basalt_unsmelting")),
						TagEntry.element(SpectrumCommon.locate("blasting/polished_blackslag_unsmelting")),
						TagEntry.element(SpectrumCommon.locate("blasting/polished_calcite_unsmelting")),
						TagEntry.element(SpectrumCommon.locate("blasting/polished_shale_clay_unsmelting")),
						TagEntry.element(SpectrumCommon.locate("blasting/shale_clay_to_polished_shale_clay")),
						TagEntry.element(SpectrumCommon.locate("blasting/smooth_basalt_to_polished_basalt"))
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
						TagEntry.element(SpectrumCommon.locate("simple")),
						TagEntry.element(SpectrumCommon.locate("fancy")),
						TagEntry.element(SpectrumCommon.locate("ruffled")),
						TagEntry.element(SpectrumCommon.locate("none"))
				),
				write(output, "spectrum/lizard_horn_variant", SpectrumLizardHornVariantTags.NATURAL.location(),
						TagEntry.element(SpectrumCommon.locate("horny")),
						TagEntry.element(SpectrumCommon.locate("straight")),
						TagEntry.element(SpectrumCommon.locate("flexible")),
						TagEntry.element(SpectrumCommon.locate("queer")),
						TagEntry.element(SpectrumCommon.locate("poly"))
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
