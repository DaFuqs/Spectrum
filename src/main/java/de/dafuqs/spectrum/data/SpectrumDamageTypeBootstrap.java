package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.data.worldgen.*;
import net.minecraft.resources.*;
import net.minecraft.world.damagesource.*;

public class SpectrumDamageTypeBootstrap {

	public static void bootstrap(BootstrapContext<DamageType> context) {
		register(context, SpectrumDamageTypes.BRISTLE_SPROUTS, "spectrum_bristle_sprouts", 0.0F);
		register(context, SpectrumDamageTypes.DEADLY_POISON, "spectrum_deadly_poison", 0.0F);
		register(context, SpectrumDamageTypes.DECAY, "spectrum_decay", 0.1F);
		register(context, SpectrumDamageTypes.DIKE_GATE, "spectrum_dike_gate", 0.0F);
		register(context, SpectrumDamageTypes.DRAGONROT, "spectrum_dragonrot", 0.0F);
		register(context, SpectrumDamageTypes.EVISCERATION, "spectrum_evisceration", 0.0F);
		register(context, SpectrumDamageTypes.FLOATBLOCK, "spectrum_floatblock", 0.0F);
		register(context, SpectrumDamageTypes.IMPALING, "spectrum_impaling", 0.0F);
		register(context, SpectrumDamageTypes.INCANDESCENCE, "spectrum_incandescence", 0.0F);
		register(context, SpectrumDamageTypes.INK_PROJECTILE, "spectrum_ink_projectile", 0.0F);
		register(context, SpectrumDamageTypes.IRRADIANCE, "spectrum_irradiance", 0.0F);
		register(context, SpectrumDamageTypes.KINDLING_COUGH, "spectrum_kindling_cough", 0.0F);
		register(context, SpectrumDamageTypes.MIDNIGHT_SOLUTION, "spectrum_midnight_solution", 0.0F);
		register(context, SpectrumDamageTypes.MOB_HEAD_DROP, "generic", 0.0F);
		register(context, SpectrumDamageTypes.MOONSTONE_STRIKE, "spectrum_moonstone_strike", 0.0F);
		register(context, SpectrumDamageTypes.PRIMORDIAL_FIRE, "spectrum_primordial_fire", 0.0F, DamageEffects.BURNING);
		register(context, SpectrumDamageTypes.REMEMBRANCE, "spectrum_remembrance", 1.0F, DamageEffects.HURT);
		register(context, SpectrumDamageTypes.RIPPING, "spectrum_ripping", 0.0F);
		register(context, SpectrumDamageTypes.SET_HEALTH, "spectrum_set_health", 0.0F);
		register(context, SpectrumDamageTypes.SHOOTING_STAR, "spectrum_shooting_star", 0.0F);
		register(context, SpectrumDamageTypes.SLEEP, "spectrum_sleep", 0.0F);
		register(context, SpectrumDamageTypes.SNAPPING_IVY, "spectrum_snapping_ivy", 0.1F, DamageEffects.POKING);
	}

	private static void register(BootstrapContext<DamageType> context, ResourceKey<DamageType> key, String messageId, float exhaustion) {
		context.register(key, new DamageType(messageId, DamageScaling.NEVER, exhaustion));
	}

	private static void register(BootstrapContext<DamageType> context, ResourceKey<DamageType> key, String messageId, float exhaustion, DamageEffects effects) {
		context.register(key, new DamageType(messageId, DamageScaling.NEVER, exhaustion, effects, DeathMessageType.DEFAULT));
	}

}