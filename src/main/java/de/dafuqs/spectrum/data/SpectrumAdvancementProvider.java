package de.dafuqs.spectrum.data;

import com.google.gson.*;
import com.mojang.serialization.*;
import de.dafuqs.revelationary.advancement_criteria.*;
import de.dafuqs.revelationary.api.advancements.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.components.*;
import de.dafuqs.spectrum.data.advancement.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.*;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.effect.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class SpectrumAdvancementProvider extends AdvancementProvider {

	public SpectrumAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, ExistingFileHelper existingFileHelper) {
		super(output, registries, existingFileHelper, generators(existingFileHelper));
	}

	private static List<AdvancementGenerator> generators(ExistingFileHelper existingFileHelper) {
		SpectrumAdvancements.all().forEach(id -> existingFileHelper.trackGenerated(id, PackType.SERVER_DATA, ".json", "advancement"));
		return List.of(
				new SpectrumAdvancementGeneratorRoot(),
				new SpectrumAdvancementGeneratorEndgame(),
				new SpectrumAdvancementGeneratorHidden(),
				new SpectrumAdvancementGeneratorLategame(),
				new SpectrumAdvancementGeneratorMidgame(),
				new SpectrumAdvancementGeneratorMilestones(),
				new SpectrumAdvancementGeneratorTriggers(),
				new SpectrumAdvancementGeneratorUnlocks()
		);
	}

	public static <T> T decode(Codec<T> codec, HolderLookup.Provider registries, String json) {
		return codec.parse(RegistryOps.create(JsonOps.INSTANCE, registries), JsonParser.parseString(json)).getOrThrow(IllegalArgumentException::new);
	}

	public static Criterion<AdvancementGottenCriterion.Conditions> advancementGotten(ResourceLocation id) {
		return AdvancementCriteria.ADVANCEMENT_GOTTEN.get().createCriterion(new AdvancementGottenCriterion.Conditions(Optional.empty(), id));
	}

	public static AdvancementHolder multiAdvancementGottenAdvancement(ResourceLocation name, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper, ResourceLocation... parents) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		List<String> criteria = new ArrayList<>();
		for (ResourceLocation parent : parents) {
			String criterion = "has_" + parent.getPath().replace("/", "_");
			criteria.add(criterion);
			builder.addCriterion(criterion, advancementGotten(parent));
		}
		builder.requirements(AdvancementRequirements.allOf(criteria));
		return builder.save(consumer, name, helper);
	}

	public static ItemStack enchantedStack(HolderLookup.Provider registries, ItemLike item, ResourceKey<Enchantment> enchantment, int level) {
		ItemStack stack = new ItemStack(item);
		ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		enchantments.set(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantment), level);
		stack.set(DataComponents.ENCHANTMENTS, enchantments.toImmutable());
		return stack;
	}

	public static ItemStack customizedStack(ItemLike item, boolean glintOverride, Rarity rarity) {
		ItemStack stack = new ItemStack(item);
		stack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, glintOverride);
		stack.set(DataComponents.RARITY, rarity);
		return stack;
	}

	public static ItemStack potionStack(ItemLike item, int customColor) {
		return potionStack(item, customColor, List.of());
	}

	public static ItemStack potionEffectStack(ItemLike item, int customColor, Holder<MobEffect> effect, int amplifier, int duration) {
		return potionStack(item, customColor, List.of(new MobEffectInstance(effect, duration, amplifier)));
	}

	private static ItemStack potionStack(ItemLike item, int customColor, List<MobEffectInstance> effects) {
		ItemStack stack = new ItemStack(item);
		stack.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.empty(), Optional.of(customColor), effects));
		return stack;
	}

	public static ItemStack storedExperienceStack(ItemLike item, int experience) {
		ItemStack stack = new ItemStack(item);
		stack.set(SpectrumDataComponentTypes.STORED_EXPERIENCE.get(), experience);
		return stack;
	}

	public static ItemStack inkColorStack(ItemLike item, InkColor color) {
		ItemStack stack = new ItemStack(item);
		stack.set(SpectrumDataComponentTypes.INK_COLOR.get(), color);
		return stack;
	}

	public static ItemStack entityDataStack(ItemLike item, String entityId) {
		CompoundTag entityData = new CompoundTag();
		entityData.putString("id", entityId);
		ItemStack stack = new ItemStack(item);
		stack.set(DataComponents.ENTITY_DATA, CustomData.of(entityData));
		return stack;
	}

	public static ItemStack inkStorageStack(ItemLike item, long maxEnergyTotal, long maxPerColor, Map<InkColor, Long> storedEnergy) {
		ItemStack stack = new ItemStack(item);
		stack.set(SpectrumDataComponentTypes.INK_STORAGE.get(), new InkStorageComponent(maxEnergyTotal, maxPerColor, storedEnergy));
		return stack;
	}

	public static ItemStack infusedBeverageStack(ItemLike item, String variant, int color) {
		ItemStack stack = new ItemStack(item);
		stack.set(SpectrumDataComponentTypes.INFUSED_BEVERAGE.get(), new InfusedBeverageComponent(variant, color));
		return stack;
	}

}