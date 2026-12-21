package de.dafuqs.spectrum.data.advancement;

import de.dafuqs.spectrum.data.*;
import de.dafuqs.spectrum.progression.*;
import de.dafuqs.spectrum.progression.advancement.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.common.data.*;

import java.util.*;
import java.util.function.*;

public class SpectrumAdvancementGeneratorEndgame implements AdvancementProvider.AdvancementGenerator {
	
	@Override
	public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
		Advancement.Builder builder = Advancement.Builder.recipeAdvancement();
		builder.display(
			new ItemStack(SpectrumItems.MYSTERIOUS_LOCKET.get()),
			Component.translatable("advancements.spectrum.spectrum_endgame.title"),
			Component.translatable("advancements.spectrum.spectrum_endgame.description"),
			ResourceLocation.parse("spectrum:textures/gui/advancement_background_endgame.png"),
			AdvancementType.TASK,
			true,
			true,
			false
		);
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.BUILD_COMPLEX_PEDESTAL_STRUCTURE));
		builder.addCriterion("collected_enough_hints", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_ENOUGH_HINTS));
		builder.addCriterion("collected_mysterious_locket", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.LATEGAME_COLLECT_MYSTERIOUS_LOCKET));
		AdvancementHolder spectrumEndgame = builder.save(consumer, SpectrumAdvancements.ENDGAME, helper);
		
		builder = Advancement.Builder.recipeAdvancement();
		builder.parent(spectrumEndgame);
		builder.display(
			new ItemStack(SpectrumItems.MYSTERIOUS_COMPASS.get()),
			Component.translatable("advancements.spectrum.open_mysterious_compass.title"),
			Component.translatable("advancements.spectrum.open_mysterious_compass.description"),
			null,
			AdvancementType.TASK,
			true,
			true,
			true
		);
		builder.addCriterion("socketed_mysterious_locket", SpectrumAdvancementCriteria.FUSION_SHRINE_CRAFTING.createCriterion(new FusionShrineCraftingCriterion.Conditions(Optional.empty(), List.of(ItemPredicate.Builder.item().of(SpectrumItems.MYSTERIOUS_LOCKET.get()).build()), MinMaxBounds.Ints.ANY)));
		builder.addCriterion("opened_mysterious_locket", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(SpectrumItems.MYSTERIOUS_COMPASS.get()).build()));
		builder.addCriterion("gotten_previous", SpectrumAdvancementProvider.advancementGotten(SpectrumAdvancements.ENDGAME));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		builder.save(consumer, SpectrumAdvancements.ENDGAME_OPEN_MYSTERIOUS_COMPASS, helper);
		

		
	}
	
}
