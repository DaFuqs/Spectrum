package de.dafuqs.spectrum.recipe.potion_workshop;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.helpers.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.*;
import net.minecraft.util.*;

import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.*;

public record PotionMod(
		int flatDurationBonusTicks,
		float flatPotencyBonus,
		float durationMultiplier,
		float potencyMultiplier,
		float flatPotencyBonusPositiveEffects,
		float flatPotencyBonusNegativeEffects,
		int flatDurationBonusPositiveEffects,
		int flatDurationBonusNegativeEffects,
		float additionalRandomPositiveEffectCount,
		float additionalRandomNegativeEffectCount,
		float chanceToAddLastEffect,
		float lastEffectDurationMultiplier,
		float lastEffectPotencyMultiplier,
		float yield,
		int additionalDrinkDurationTicks,
		PotionFlags flags
) {
	
	public static final Codec<PotionMod> CODEC = RecordCodecBuilder.create(i -> i.group(
			Codec.INT.optionalFieldOf("flat_duration_bonus_ticks", 0).forGetter(PotionMod::flatDurationBonusTicks),
			Codec.FLOAT.optionalFieldOf("flat_potency_bonus", 0f).forGetter(PotionMod::flatPotencyBonus),
			Codec.FLOAT.optionalFieldOf("duration_multiplier", 1f).forGetter(PotionMod::durationMultiplier),
			Codec.FLOAT.optionalFieldOf("potency_multiplier", 1f).forGetter(PotionMod::potencyMultiplier),
			Codec.FLOAT.optionalFieldOf("flat_potency_bonus_positive_effects", 0f).forGetter(PotionMod::flatPotencyBonusPositiveEffects),
			Codec.FLOAT.optionalFieldOf("flat_potency_bonus_negative_effects", 0f).forGetter(PotionMod::flatPotencyBonusNegativeEffects),
			Codec.INT.optionalFieldOf("flat_duration_bonus_ticks_positive_effects", 0).forGetter(PotionMod::flatDurationBonusPositiveEffects),
			Codec.INT.optionalFieldOf("flat_duration_bonus_ticks_negative_effects", 0).forGetter(PotionMod::flatDurationBonusNegativeEffects),
			Codec.FLOAT.optionalFieldOf("additional_random_positive_effect_count", 0f).forGetter(PotionMod::additionalRandomPositiveEffectCount),
			Codec.FLOAT.optionalFieldOf("additional_random_negative_effect_count", 0f).forGetter(PotionMod::additionalRandomNegativeEffectCount),
			Codec.FLOAT.optionalFieldOf("chance_to_add_last_effect", 0f).forGetter(PotionMod::chanceToAddLastEffect),
			Codec.FLOAT.optionalFieldOf("last_effect_duration_modifier", 1f).forGetter(PotionMod::lastEffectDurationMultiplier),
			Codec.FLOAT.optionalFieldOf("last_effect_potency_modifier", 1f).forGetter(PotionMod::lastEffectPotencyMultiplier),
			Codec.FLOAT.optionalFieldOf("flat_yield_bonus", 0f).forGetter(PotionMod::yield),
			Codec.INT.optionalFieldOf("additional_drink_duration_ticks", 0).forGetter(PotionMod::additionalDrinkDurationTicks),
			PotionFlags.CODEC.forGetter(PotionMod::flags)
	).apply(i, PotionMod::new));
	
	public static final StreamCodec<RegistryFriendlyByteBuf, PotionMod> PACKET_CODEC = PacketCodecHelper.tuple(
			ByteBufCodecs.VAR_INT, PotionMod::flatDurationBonusTicks,
			ByteBufCodecs.FLOAT, PotionMod::flatPotencyBonus,
			ByteBufCodecs.FLOAT, PotionMod::durationMultiplier,
			ByteBufCodecs.FLOAT, PotionMod::potencyMultiplier,
			ByteBufCodecs.FLOAT, PotionMod::flatPotencyBonusPositiveEffects,
			ByteBufCodecs.FLOAT, PotionMod::flatPotencyBonusNegativeEffects,
			ByteBufCodecs.VAR_INT, PotionMod::flatDurationBonusPositiveEffects,
			ByteBufCodecs.VAR_INT, PotionMod::flatDurationBonusNegativeEffects,
			ByteBufCodecs.FLOAT, PotionMod::additionalRandomPositiveEffectCount,
			ByteBufCodecs.FLOAT, PotionMod::additionalRandomNegativeEffectCount,
			ByteBufCodecs.FLOAT, PotionMod::chanceToAddLastEffect,
			ByteBufCodecs.FLOAT, PotionMod::lastEffectDurationMultiplier,
			ByteBufCodecs.FLOAT, PotionMod::lastEffectPotencyMultiplier,
			ByteBufCodecs.FLOAT, PotionMod::yield,
			ByteBufCodecs.VAR_INT, PotionMod::additionalDrinkDurationTicks,
			PotionFlags.PACKET_CODEC, PotionMod::flags,
			PotionMod::new
	);
	
	public record PotionFlags(
			boolean makeSplashing,
			boolean makeLingering,
			boolean noParticles,
			boolean unidentifiable,
			boolean makeEffectsBeneficial,
			boolean makeEffectsHarmful,
			boolean potentDecreasingEffect,
			boolean negateDecreasingDuration,
			boolean randomColor,
			List<Tuple<PotionRecipeEffect, Float>> additionalEffects,
			Optional<Integer> color
	) {
		
		private static final Codec<Tuple<PotionRecipeEffect, Float>> ENTRY_CODEC = RecordCodecBuilder.create(i -> i.group(
				PotionRecipeEffect.CODEC.forGetter(Tuple::getA),
				Codec.FLOAT.optionalFieldOf("chance", 1f).forGetter(Tuple::getB)
		).apply(i, Tuple::new));
		
		private static final StreamCodec<RegistryFriendlyByteBuf, Tuple<PotionRecipeEffect, Float>> ENTRY_PACKET_CODEC = PacketCodecHelper.pair(
				PotionRecipeEffect.PACKET_CODEC,
				ByteBufCodecs.FLOAT
		);
		
		public record Conditions(PotionFlags potionFlags) {
			
			public static final PotionFlags.Conditions ANY = new Conditions(new PotionFlags(false, false, false, false, false, false, false, false, false, List.of(), Optional.empty()));
			
			public static final Codec<PotionFlags.Conditions> CODEC = RecordCodecBuilder.create(i -> i.group(
					PotionMod.PotionFlags.CODEC.forGetter(Conditions::potionFlags)
			).apply(i, PotionFlags.Conditions::new));
			
			public boolean test(PotionFlags reagentFlags) {
				if (this.potionFlags.makeSplashing && !reagentFlags.makeSplashing) return false;
				if (this.potionFlags.makeLingering && !reagentFlags.makeLingering) return false;
				if (this.potionFlags.noParticles && !reagentFlags.noParticles) return false;
				if (this.potionFlags.unidentifiable && !reagentFlags.unidentifiable) return false;
				if (this.potionFlags.makeEffectsBeneficial && !reagentFlags.makeEffectsBeneficial) return false;
				if (this.potionFlags.makeEffectsHarmful && !reagentFlags.makeEffectsHarmful) return false;
				if (this.potionFlags.potentDecreasingEffect && !reagentFlags.potentDecreasingEffect) return false;
				if (this.potionFlags.negateDecreasingDuration && !reagentFlags.negateDecreasingDuration) return false;
				if (this.potionFlags.randomColor && !reagentFlags.randomColor) return false;
				if (this.potionFlags.color.isPresent()) {
					return reagentFlags.color.isPresent() && this.potionFlags.color.get().equals(reagentFlags.color.get());
				}
				return true;
			}
			
		}
		
		public static final MapCodec<PotionFlags> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
				Codec.BOOL.optionalFieldOf("make_splashing", false).forGetter(PotionFlags::makeSplashing),
				Codec.BOOL.optionalFieldOf("make_lingering", false).forGetter(PotionFlags::makeLingering),
				Codec.BOOL.optionalFieldOf("no_particles", false).forGetter(PotionFlags::noParticles),
				Codec.BOOL.optionalFieldOf("unidentifiable", false).forGetter(PotionFlags::unidentifiable),
				Codec.BOOL.optionalFieldOf("make_effects_beneficial", false).forGetter(PotionFlags::makeEffectsBeneficial),
				Codec.BOOL.optionalFieldOf("make_effects_harmful", false).forGetter(PotionFlags::makeEffectsHarmful),
				Codec.BOOL.optionalFieldOf("potent_decreasing_effect", false).forGetter(PotionFlags::potentDecreasingEffect),
				Codec.BOOL.optionalFieldOf("negate_decreasing_duration", false).forGetter(PotionFlags::negateDecreasingDuration),
				Codec.BOOL.optionalFieldOf("random_color", false).forGetter(PotionFlags::randomColor),
				ENTRY_CODEC.listOf().optionalFieldOf("additional_effects", List.of()).forGetter(PotionFlags::additionalEffects),
				Codec.INT.optionalFieldOf("color").forGetter(PotionFlags::color)
		).apply(i, PotionFlags::new));
		
		public static final StreamCodec<RegistryFriendlyByteBuf, PotionFlags> PACKET_CODEC = PacketCodecHelper.tuple(
				ByteBufCodecs.BOOL, PotionFlags::makeSplashing,
				ByteBufCodecs.BOOL, PotionFlags::makeLingering,
				ByteBufCodecs.BOOL, PotionFlags::noParticles,
				ByteBufCodecs.BOOL, PotionFlags::unidentifiable,
				ByteBufCodecs.BOOL, PotionFlags::makeEffectsBeneficial,
				ByteBufCodecs.BOOL, PotionFlags::makeEffectsHarmful,
				ByteBufCodecs.BOOL, PotionFlags::potentDecreasingEffect,
				ByteBufCodecs.BOOL, PotionFlags::negateDecreasingDuration,
				ByteBufCodecs.BOOL, PotionFlags::randomColor,
				ENTRY_PACKET_CODEC.apply(ByteBufCodecs.list()), PotionFlags::additionalEffects,
				ByteBufCodecs.optional(ByteBufCodecs.VAR_INT), PotionFlags::color,
				PotionFlags::new
		);
	}
	
	public Optional<Integer> getColor(RandomSource random) {
		return flags.randomColor
				? Optional.of(Color.getHSBColor(random.nextFloat(), 0.7F, 0.9F).getRGB())
				: flags.color;
	}
	
	public static class Builder {
		private int flatDurationBonusTicks = 0;
		private float flatPotencyBonus = 0.0F;
		private float durationMultiplier = 1.0F;
		private float potencyMultiplier = 1.0F;
		private float flatPotencyBonusPositiveEffects = 0.0F;
		private float flatPotencyBonusNegativeEffects = 0.0F;
		private int flatDurationBonusPositiveEffects = 0;
		private int flatDurationBonusNegativeEffects = 0;
		private float additionalRandomPositiveEffectCount = 0;
		private float additionalRandomNegativeEffectCount = 0;
		private float chanceToAddLastEffect = 0.0F;
		private float lastEffectDurationMultiplier = 1.0F;
		private float lastEffectPotencyMultiplier = 1.0F;
		private float yield = 0;
		private int additionalDrinkDurationTicks = 0;
		private PotionFlags flags = new PotionFlags(
				false, false, false, false, false, false,
				false, false, false, List.of(), Optional.empty()
		);
		
		public Builder() {
		}
		
		public Builder(PotionMod potionMod) {
			combine(potionMod);
		}

		public Builder splashing() {
			return enable(Flag.SPLASHING);
		}

		public Builder lingering() {
			return enable(Flag.LINGERING);
		}

		public Builder noParticles() {
			return enable(Flag.NO_PARTICLES);
		}

		public Builder unidentifiable() {
			return enable(Flag.UNIDENTIFIABLE);
		}

		public Builder makeEffectsBeneficial() {
			return enable(Flag.EFFECTS_BENEFICIAL);
		}

		public Builder makeEffectsHarmful() {
			return enable(Flag.EFFECTS_HARMFUL);
		}

		public Builder potentDecreasingEffect() {
			return enable(Flag.POTENT_DECREASING_EFFECT);
		}

		public Builder negateDecreasingDuration() {
			return enable(Flag.NEGATE_DECREASING_DURATION);
		}

		public Builder randomColor() {
			return enable(Flag.RANDOM_COLOR);
		}

		public Builder additionalEffect(Tuple<PotionRecipeEffect, Float> effect) {
			List<Tuple<PotionRecipeEffect, Float>> additionalEffects = new ArrayList<>(this.flags.additionalEffects());
			additionalEffects.add(effect);
			this.flags = new PotionFlags(
					this.flags.makeSplashing(), this.flags.makeLingering(), this.flags.noParticles(), this.flags.unidentifiable(),
					this.flags.makeEffectsBeneficial(), this.flags.makeEffectsHarmful(), this.flags.potentDecreasingEffect(),
					this.flags.negateDecreasingDuration(), this.flags.randomColor(), additionalEffects, this.flags.color()
			);
			return this;
		}

		public Builder color(int color) {
			this.flags = new PotionFlags(
					this.flags.makeSplashing(), this.flags.makeLingering(), this.flags.noParticles(), this.flags.unidentifiable(),
					this.flags.makeEffectsBeneficial(), this.flags.makeEffectsHarmful(), this.flags.potentDecreasingEffect(),
					this.flags.negateDecreasingDuration(), this.flags.randomColor(), this.flags.additionalEffects(), Optional.of(color)
			);
			return this;
		}

		private Builder enable(Flag flag) {
			this.flags = new PotionFlags(
					this.flags.makeSplashing() || flag == Flag.SPLASHING,
					this.flags.makeLingering() || flag == Flag.LINGERING,
					this.flags.noParticles() || flag == Flag.NO_PARTICLES,
					this.flags.unidentifiable() || flag == Flag.UNIDENTIFIABLE,
					this.flags.makeEffectsBeneficial() || flag == Flag.EFFECTS_BENEFICIAL,
					this.flags.makeEffectsHarmful() || flag == Flag.EFFECTS_HARMFUL,
					this.flags.potentDecreasingEffect() || flag == Flag.POTENT_DECREASING_EFFECT,
					this.flags.negateDecreasingDuration() || flag == Flag.NEGATE_DECREASING_DURATION,
					this.flags.randomColor() || flag == Flag.RANDOM_COLOR,
					this.flags.additionalEffects(), this.flags.color()
			);
			return this;
		}

		private enum Flag {
			SPLASHING,
			LINGERING,
			NO_PARTICLES,
			UNIDENTIFIABLE,
			EFFECTS_BENEFICIAL,
			EFFECTS_HARMFUL,
			POTENT_DECREASING_EFFECT,
			NEGATE_DECREASING_DURATION,
			RANDOM_COLOR
		}

		public Builder flatDurationBonusTicks(int flatDurationBonusTicks) {
			this.flatDurationBonusTicks = flatDurationBonusTicks;
			return this;
		}

		public Builder flatPotencyBonus(float flatPotencyBonus) {
			this.flatPotencyBonus = flatPotencyBonus;
			return this;
		}

		public Builder durationMultiplier(float durationMultiplier) {
			this.durationMultiplier = durationMultiplier;
			return this;
		}

		public Builder addDurationMultiplier(float amount) {
			this.durationMultiplier += amount;
			return this;
		}

		public Builder potencyMultiplier(float potencyMultiplier) {
			this.potencyMultiplier = potencyMultiplier;
			return this;
		}

		public Builder flatPotencyBonusPositiveEffects(float flatPotencyBonusPositiveEffects) {
			this.flatPotencyBonusPositiveEffects = flatPotencyBonusPositiveEffects;
			return this;
		}

		public Builder flatPotencyBonusNegativeEffects(float flatPotencyBonusNegativeEffects) {
			this.flatPotencyBonusNegativeEffects = flatPotencyBonusNegativeEffects;
			return this;
		}

		public Builder flatDurationBonusPositiveEffects(int flatDurationBonusPositiveEffects) {
			this.flatDurationBonusPositiveEffects = flatDurationBonusPositiveEffects;
			return this;
		}

		public Builder flatDurationBonusNegativeEffects(int flatDurationBonusNegativeEffects) {
			this.flatDurationBonusNegativeEffects = flatDurationBonusNegativeEffects;
			return this;
		}

		public Builder additionalRandomPositiveEffectCount(float additionalRandomPositiveEffectCount) {
			this.additionalRandomPositiveEffectCount = additionalRandomPositiveEffectCount;
			return this;
		}

		public Builder additionalRandomNegativeEffectCount(float additionalRandomNegativeEffectCount) {
			this.additionalRandomNegativeEffectCount = additionalRandomNegativeEffectCount;
			return this;
		}

		public Builder chanceToAddLastEffect(float chanceToAddLastEffect) {
			this.chanceToAddLastEffect = chanceToAddLastEffect;
			return this;
		}

		public Builder lastEffectDurationMultiplier(float lastEffectDurationMultiplier) {
			this.lastEffectDurationMultiplier = lastEffectDurationMultiplier;
			return this;
		}

		public Builder lastEffectPotencyMultiplier(float lastEffectPotencyMultiplier) {
			this.lastEffectPotencyMultiplier = lastEffectPotencyMultiplier;
			return this;
		}

		public Builder yield(float yield) {
			this.yield = yield;
			return this;
		}

		public Builder additionalDrinkDurationTicks(int additionalDrinkDurationTicks) {
			this.additionalDrinkDurationTicks = additionalDrinkDurationTicks;
			return this;
		}
		
		public Builder combine(PotionMod potionMod) {
			this.flatDurationBonusTicks += potionMod.flatDurationBonusTicks;
			this.flatPotencyBonus += potionMod.flatPotencyBonus;
			this.durationMultiplier += potionMod.durationMultiplier - 1;
			this.potencyMultiplier += potionMod.potencyMultiplier - 1;
			this.flatPotencyBonusPositiveEffects += potionMod.flatPotencyBonusPositiveEffects;
			this.flatPotencyBonusNegativeEffects += potionMod.flatPotencyBonusNegativeEffects;
			this.flatDurationBonusPositiveEffects += potionMod.flatDurationBonusPositiveEffects;
			this.flatDurationBonusNegativeEffects += potionMod.flatDurationBonusNegativeEffects;
			this.additionalRandomPositiveEffectCount += potionMod.additionalRandomPositiveEffectCount;
			this.additionalRandomNegativeEffectCount += potionMod.additionalRandomNegativeEffectCount;
			this.chanceToAddLastEffect += potionMod.chanceToAddLastEffect;
			this.lastEffectPotencyMultiplier += potionMod.lastEffectPotencyMultiplier - 1;
			this.lastEffectDurationMultiplier += potionMod.lastEffectDurationMultiplier - 1;
			this.yield += potionMod.yield;
			this.additionalDrinkDurationTicks += potionMod.additionalDrinkDurationTicks;
			this.flags = new PotionFlags(
					this.flags.makeSplashing | potionMod.flags.makeSplashing,
					this.flags.makeLingering | potionMod.flags.makeLingering,
					this.flags.noParticles | potionMod.flags.noParticles,
					this.flags.unidentifiable | potionMod.flags.unidentifiable,
					this.flags.makeEffectsBeneficial | potionMod.flags.makeEffectsBeneficial,
					this.flags.makeEffectsHarmful | potionMod.flags.makeEffectsHarmful,
					this.flags.potentDecreasingEffect | potionMod.flags.potentDecreasingEffect,
					this.flags.negateDecreasingDuration | potionMod.flags.negateDecreasingDuration,
					this.flags.randomColor | potionMod.flags.randomColor,
					Stream.concat(this.flags.additionalEffects.stream(), potionMod.flags.additionalEffects.stream()).toList(),
					SpectrumColorHelper.blendColors(this.flags.color, potionMod.flags.color)
			);
			return this;
		}
		
		public PotionMod build() {
			return new PotionMod(
					this.flatDurationBonusTicks,
					this.flatPotencyBonus,
					this.durationMultiplier,
					this.potencyMultiplier,
					this.flatPotencyBonusPositiveEffects,
					this.flatPotencyBonusNegativeEffects,
					this.flatDurationBonusPositiveEffects,
					this.flatDurationBonusNegativeEffects,
					this.additionalRandomPositiveEffectCount,
					this.additionalRandomNegativeEffectCount,
					this.chanceToAddLastEffect,
					this.lastEffectDurationMultiplier,
					this.lastEffectPotencyMultiplier,
					this.yield,
					this.additionalDrinkDurationTicks,
					this.flags
			);
		}
		
	}
	
}