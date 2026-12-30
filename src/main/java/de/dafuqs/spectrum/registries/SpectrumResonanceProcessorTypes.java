package de.dafuqs.spectrum.registries;

import com.mojang.serialization.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.interaction.*;
import de.dafuqs.spectrum.data_loaders.resonance_processors.*;
import net.minecraft.resources.*;
import net.neoforged.bus.api.*;
import net.neoforged.neoforge.registries.*;

public class SpectrumResonanceProcessorTypes {

	public static final ResourceLocation DROP_SELF = SpectrumCommon.locate("drop_self");
	public static final ResourceLocation MODIFY_DROPS = SpectrumCommon.locate("modify_drops");

	private static final DeferredRegister<MapCodec<? extends ResonanceProcessor>> REGISTRAR = DeferredRegister.create(SpectrumRegistryKeys.RESONANCE_PROCESSOR_TYPE, SpectrumCommon.MOD_ID);
	
	public static void register(IEventBus modBus) {
		REGISTRAR.register(DROP_SELF.getPath(), () -> DropSelfResonanceProcessor.CODEC);
		REGISTRAR.register(MODIFY_DROPS.getPath(), () -> ModifyDropsResonanceProcessor.CODEC);
		
		REGISTRAR.register(modBus);
	}
	
}
