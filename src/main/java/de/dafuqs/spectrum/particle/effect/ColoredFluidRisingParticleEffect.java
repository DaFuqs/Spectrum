package de.dafuqs.spectrum.particle.effect;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.particle.*;
import net.minecraft.core.particles.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.*;
import net.minecraft.util.*;
import org.joml.*;

public record ColoredFluidRisingParticleEffect(Vector3f color) implements ParticleOptions {
	
	public static final MapCodec<ColoredFluidRisingParticleEffect> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(
			ExtraCodecs.VECTOR3F.fieldOf("color").forGetter((effect) -> effect.color)
	).apply(instance, ColoredFluidRisingParticleEffect::new));
	public static final StreamCodec<RegistryFriendlyByteBuf, ColoredFluidRisingParticleEffect> PACKET_CODEC = StreamCodec.composite(
			ByteBufCodecs.VECTOR3F, (effect) -> effect.color,
			ColoredFluidRisingParticleEffect::new
	);
	
	private ColoredFluidRisingParticleEffect(int color) {
		this(SpectrumColorHelper.colorIntToVec(color));
	}
	
	public ParticleType<ColoredFluidRisingParticleEffect> getType() {
		return SpectrumParticleTypes.COLORED_FLUID_RISING;
	}
	
	public static ParticleOptions of(int color) {
		return new ColoredFluidRisingParticleEffect(color);
	}
	
}
