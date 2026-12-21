package de.dafuqs.spectrum.data;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.progression.SpectrumAdvancementCriteria;
import de.dafuqs.spectrum.progression.advancement.FusionShrineCraftingCriterion;
import java.util.*;
import net.minecraft.world.item.*;
import net.minecraft.advancements.critereon.*;
import de.dafuqs.spectrum.blocks.mob_head.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.minecraft.data.advancements.*;
import net.neoforged.neoforge.common.data.*;

import java.util.function.*;

public class SpectrumAdvancementGeneratorEndgame {
	
	public static void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper helper) {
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
		builder.addCriterion("built_complex_pedestal_structure", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/build_complex_pedestal_structure")));
		builder.addCriterion("collected_enough_hints", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_enough_hints")));
		builder.addCriterion("collected_mysterious_locket", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("lategame/collect_mysterious_locket")));
		AdvancementHolder spectrumEndgame = builder.save(consumer, SpectrumCommon.locate("endgame/spectrum_endgame"), helper);
		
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
		builder.addCriterion("gotten_previous", SpectrumAdvancementGenerator.advancementGotten(SpectrumCommon.locate("endgame/spectrum_endgame")));
		builder.rewards(new AdvancementRewards.Builder().addExperience(250));
		AdvancementHolder openMysteriousCompass = builder.save(consumer, SpectrumCommon.locate("endgame/open_mysterious_compass"), helper);
		

		
	}
	
}
