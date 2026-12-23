package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class SpectrumBlockStateProvider extends BlockStateProvider {

	private final SpectrumBlockModelProvider blockModelProvider;
	private final SpectrumItemModelProvider itemModelProvider;

	public SpectrumBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, "spectrum", existingFileHelper);
		blockModelProvider = new SpectrumBlockModelProvider(output, existingFileHelper);
		itemModelProvider = new SpectrumItemModelProvider(output, existingFileHelper);
	}

	@Override
	public CompletableFuture<?> run(CachedOutput cachedOutput) {
		return blockModelProvider.run(cachedOutput).thenCompose(ignored ->
				CompletableFuture.allOf(super.run(cachedOutput), itemModelProvider.run(cachedOutput)));
	}

	@Override
	protected void registerStatesAndModels() {
		itemModels().basicItem(SpectrumItems.GUIDEBOOK.get());
		var pedestalModel = models().withExistingParent("pedestal_basic_topaz", modLoc("templates/pedestal"))
				.texture("particle", modLoc("block/pedestal_basic_topaz_breaking"))
				.texture("pedestal", modLoc("block/pedestal_basic_topaz"));
		simpleBlockWithItem(SpectrumBlocks.PEDESTAL_BASIC_TOPAZ.get(), pedestalModel);
	}

}