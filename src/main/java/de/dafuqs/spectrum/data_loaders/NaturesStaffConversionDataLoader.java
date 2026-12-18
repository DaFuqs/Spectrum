package de.dafuqs.spectrum.data_loaders;

import com.google.gson.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.recipe.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.server.packs.resources.*;
import net.minecraft.util.profiling.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

import java.util.*;

public class NaturesStaffConversionDataLoader extends SimpleJsonResourceReloadListener {

	public static final String ID = "natures_staff_conversion";
	public static final NaturesStaffConversionDataLoader INSTANCE = new NaturesStaffConversionDataLoader();

	public static final HashMap<Block, BlockState> CONVERSIONS = new HashMap<>();
	public static final HashMap<Block, ResourceLocation> UNLOCK_IDENTIFIERS = new HashMap<>();

	private NaturesStaffConversionDataLoader() {
		super(new Gson(), ID);
	}

	public record Conversion(Block inputBlock, BlockState outputState, Optional<ResourceLocation> unlockIdentifier) {

		private static final Codec<BlockState> BLOCK_STATE_CODEC = Codec.STRING.comapFlatMap(
				RecipeUtils::blockStateDataFromString,
				RecipeUtils::blockStateToString
		);

		public static final Codec<Conversion> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				BuiltInRegistries.BLOCK.byNameCodec().fieldOf("input_block").forGetter(Conversion::inputBlock),
				BLOCK_STATE_CODEC.fieldOf("output_state").forGetter(Conversion::outputState),
				ResourceLocation.CODEC.optionalFieldOf("unlock_identifier").forGetter(Conversion::unlockIdentifier)
		).apply(instance, Conversion::new));

		public Conversion(Block inputBlock, BlockState outputState) {
			this(inputBlock, outputState, Optional.empty());
		}

		public Conversion(Block inputBlock, BlockState outputState, ResourceLocation unlockIdentifier) {
			this(inputBlock, outputState, Optional.of(unlockIdentifier));
		}

	}

	@Override
	protected void apply(Map<ResourceLocation, JsonElement> prepared, ResourceManager manager, ProfilerFiller profiler) {
		CONVERSIONS.clear();
		UNLOCK_IDENTIFIERS.clear();
		prepared.forEach((identifier, jsonElement) -> {
			DataResult<Conversion> result = Conversion.CODEC.parse(JsonOps.INSTANCE, jsonElement);
			if (result.error().isPresent()) {
				SpectrumCommon.logError("Natures Staff Conversion error for " + identifier + ": " + result.error().get().message() + ". Ignoring that one.");
				return;
			}

			Conversion conversion = result.result().orElseThrow();
			if (conversion.inputBlock() != Blocks.AIR && !conversion.outputState().isAir()) {
				CONVERSIONS.put(conversion.inputBlock(), conversion.outputState());
				conversion.unlockIdentifier().ifPresent(identifierValue -> UNLOCK_IDENTIFIERS.put(conversion.inputBlock(), identifierValue));
			}
		});
	}

	public static @Nullable BlockState getConvertedBlockState(Block block) {
		return CONVERSIONS.getOrDefault(block, null);
	}

}