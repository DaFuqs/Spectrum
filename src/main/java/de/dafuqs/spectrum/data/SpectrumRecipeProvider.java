package de.dafuqs.spectrum.data;

import de.dafuqs.spectrum.data.recipe.*;
import net.minecraft.advancements.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;

import java.util.*;
import java.util.concurrent.*;

public abstract class SpectrumRecipeProvider extends RecipeProvider {
	
	public SpectrumRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	protected final void addUnlocks(RecipeBuilder builder, Ingredient... ingredients) {
		Set<String> addedCriteria = new HashSet<>();
		for (Ingredient ingredient : ingredients) {
			for (Ingredient.Value value : ingredient.getValues()) {
				ResourceLocation id;
				Criterion<?> criterion;
				if (value instanceof Ingredient.TagValue tagValue) {
					TagKey<Item> itemTag = tagValue.tag();
					id = itemTag.location();
					criterion = has(itemTag);
				} else if (value instanceof Ingredient.ItemValue itemValue) {
					Item item = itemValue.item().getItem();
					id = BuiltInRegistries.ITEM.getKey(item);
					criterion = has(item);
				} else {
					throw new IllegalArgumentException("Unsupported ingredient value for recipe unlock: " + value);
				}
				String criterionName = "has_" + id.toString().replace(":", "_").replace("/", "_").replace("-", "_").replace(".", "_");
				if (addedCriteria.add(criterionName)) {
					builder.unlockedBy(criterionName, criterion);
				}
			}
		}
	}

	public enum CookingType {
		SMELTING, BLASTING, SMOKING, CAMPFIRE_COOKING
	}
	
}