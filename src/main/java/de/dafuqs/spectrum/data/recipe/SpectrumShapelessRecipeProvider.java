package de.dafuqs.spectrum.data.recipe;

import de.dafuqs.spectrum.data.SpectrumRecipeProviderBase;
import de.dafuqs.spectrum.registries.*;

import net.minecraft.data.*;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.*;
import net.minecraft.core.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.*;

import java.util.concurrent.*;
import java.util.function.*;

public class SpectrumShapelessRecipeProvider extends SpectrumRecipeProviderBase {
	public SpectrumShapelessRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		generate(output, "spectrum:crafting_table/ash/ash_from_flakes", RecipeCategory.MISC, "compacting", SpectrumItems.ASH_FLAKES.get(), 4, new Ingredient[] {Ingredient.of(SpectrumBlocks.ASH.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.ASH.get())));
		generate(output, "spectrum:crafting_table/banner_patterns/amethyst_cluster_banner_pattern", RecipeCategory.MISC, null, SpectrumItems.AMETHYST_CLUSTER_BANNER_PATTERN.get(), 1, new Ingredient[] {Ingredient.of(Items.PAPER), Ingredient.of(Blocks.AMETHYST_CLUSTER)}, builder -> addUnlocks(builder, Ingredient.of(Items.PAPER, Blocks.AMETHYST_CLUSTER)));
		generate(output, "spectrum:crafting_table/banner_patterns/amethyst_shard_banner_pattern", RecipeCategory.MISC, null, SpectrumItems.AMETHYST_SHARD_BANNER_PATTERN.get(), 1, new Ingredient[] {Ingredient.of(Items.PAPER), Ingredient.of(Items.AMETHYST_SHARD)}, builder -> addUnlocks(builder, Ingredient.of(Items.PAPER, Items.AMETHYST_SHARD)));
		generate(output, "spectrum:crafting_table/basalt/polished_basalt_button", RecipeCategory.MISC, null, SpectrumBlocks.POLISHED_BASALT_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.POLISHED_BASALT.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.POLISHED_BASALT.get())));
		generate(output, "spectrum:crafting_table/blackslag/polished_blackslag_button", RecipeCategory.MISC, null, SpectrumBlocks.POLISHED_BLACKSLAG_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.POLISHED_BLACKSLAG.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.POLISHED_BLACKSLAG.get())));
		generate(output, "spectrum:crafting_table/calcite/polished_calcite_button", RecipeCategory.MISC, null, SpectrumBlocks.POLISHED_CALCITE_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.POLISHED_CALCITE.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.POLISHED_CALCITE.get())));
		generate(output, "spectrum:crafting_table/colored_wood/black_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.BLACK_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.BLACK_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.BLACK_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/black_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.BLACK_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.BLACK_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.BLACK_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/blue_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.BLUE_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.BLUE_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.BLUE_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/blue_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.BLUE_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.BLUE_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.BLUE_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/brown_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.BROWN_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.BROWN_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.BROWN_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/brown_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.BROWN_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.BROWN_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.BROWN_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/cyan_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.CYAN_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.CYAN_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.CYAN_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/cyan_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.CYAN_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.CYAN_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.CYAN_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/gray_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.GRAY_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.GRAY_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.GRAY_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/gray_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.GRAY_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.GRAY_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.GRAY_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/green_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.GREEN_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.GREEN_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.GREEN_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/green_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.GREEN_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.GREEN_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.GREEN_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/light_blue_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.LIGHT_BLUE_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.LIGHT_BLUE_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.LIGHT_BLUE_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/light_blue_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.LIGHT_BLUE_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.LIGHT_BLUE_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.LIGHT_BLUE_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/light_gray_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.LIGHT_GRAY_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.LIGHT_GRAY_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.LIGHT_GRAY_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/light_gray_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.LIGHT_GRAY_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.LIGHT_GRAY_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.LIGHT_GRAY_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/lime_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.LIME_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.LIME_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.LIME_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/lime_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.LIME_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.LIME_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.LIME_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/magenta_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.MAGENTA_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.MAGENTA_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.MAGENTA_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/magenta_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.MAGENTA_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.MAGENTA_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.MAGENTA_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/orange_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.ORANGE_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.ORANGE_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.ORANGE_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/orange_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.ORANGE_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.ORANGE_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.ORANGE_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/pink_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.PINK_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.PINK_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.PINK_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/pink_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.PINK_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.PINK_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.PINK_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/purple_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.PURPLE_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.PURPLE_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.PURPLE_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/purple_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.PURPLE_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.PURPLE_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.PURPLE_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/red_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.RED_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.RED_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.RED_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/red_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.RED_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.RED_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.RED_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/white_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.WHITE_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.WHITE_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.WHITE_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/white_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.WHITE_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.WHITE_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.WHITE_LOGS)));
		generate(output, "spectrum:crafting_table/colored_wood/yellow_plank_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.YELLOW_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.YELLOW_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.YELLOW_PLANKS.get())));
		generate(output, "spectrum:crafting_table/colored_wood/yellow_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.YELLOW_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.YELLOW_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.YELLOW_LOGS)));
		generate(output, "spectrum:crafting_table/flora/glow_dye_from_humming_bell", RecipeCategory.MISC, "flowers_to_dye", Items.GLOW_INK_SAC, 2, new Ingredient[] {Ingredient.of(SpectrumBlocks.HUMMING_BELL.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.HUMMING_BELL.get())));
		generate(output, "spectrum:crafting_table/flora/orange_dye_from_apricotti", RecipeCategory.MISC, "flowers_to_dye", Items.ORANGE_DYE, 2, new Ingredient[] {Ingredient.of(SpectrumBlocks.APRICOTTI.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.APRICOTTI.get())));
		generate(output, "spectrum:crafting_table/flora/pink_dye_from_sweet_pea", RecipeCategory.MISC, "flowers_to_dye", Items.PINK_DYE, 2, new Ingredient[] {Ingredient.of(SpectrumBlocks.SWEET_PEA.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.SWEET_PEA.get())));
		generate(output, "spectrum:crafting_table/noxwood/chestnut_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.CHESTNUT_NOXWOOD_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.CHESTNUT_NOXWOOD_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.CHESTNUT_NOXWOOD_PLANKS.get())));
		generate(output, "spectrum:crafting_table/noxwood/chestnut_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.CHESTNUT_NOXWOOD_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.CHESTNUT_NOXCAP_STEMS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.CHESTNUT_NOXCAP_STEMS)));
		generate(output, "spectrum:crafting_table/noxwood/ebony_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.EBONY_NOXWOOD_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.EBONY_NOXWOOD_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.EBONY_NOXWOOD_PLANKS.get())));
		generate(output, "spectrum:crafting_table/noxwood/ebony_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.EBONY_NOXWOOD_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.EBONY_NOXCAP_STEMS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.EBONY_NOXCAP_STEMS)));
		generate(output, "spectrum:crafting_table/noxwood/ivory_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.IVORY_NOXWOOD_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.IVORY_NOXWOOD_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.IVORY_NOXWOOD_PLANKS.get())));
		generate(output, "spectrum:crafting_table/noxwood/ivory_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.IVORY_NOXWOOD_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.IVORY_NOXCAP_STEMS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.IVORY_NOXCAP_STEMS)));
		generate(output, "spectrum:crafting_table/noxwood/slate_button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.SLATE_NOXWOOD_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.SLATE_NOXWOOD_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.SLATE_NOXWOOD_PLANKS.get())));
		generate(output, "spectrum:crafting_table/noxwood/slate_planks", RecipeCategory.MISC, "planks", SpectrumBlocks.SLATE_NOXWOOD_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.SLATE_NOXCAP_STEMS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.SLATE_NOXCAP_STEMS)));
		generate(output, "spectrum:crafting_table/weeping_gala/button", RecipeCategory.MISC, "wooden_button", SpectrumBlocks.WEEPING_GALA_BUTTON.get(), 1, new Ingredient[] {Ingredient.of(SpectrumBlocks.WEEPING_GALA_PLANKS.get())}, builder -> addUnlocks(builder, Ingredient.of(SpectrumBlocks.WEEPING_GALA_PLANKS.get())));
		generate(output, "spectrum:crafting_table/weeping_gala/planks", RecipeCategory.MISC, "planks", SpectrumBlocks.WEEPING_GALA_PLANKS.get(), 4, new Ingredient[] {Ingredient.of(SpectrumItemTags.WEEPING_GALA_LOGS)}, builder -> addUnlocks(builder, Ingredient.of(SpectrumItemTags.WEEPING_GALA_LOGS)));
	}

	public void generateRecipes(RecipeOutput output) {
		buildRecipes(output);
	}

	public void generate(RecipeOutput output, String id, RecipeCategory category, @Nullable String group, ItemLike result, int count, Ingredient[] ingredients, Consumer<RecipeBuilder> addUnlocks) {
		ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapeless(category, result, count);
		for (Ingredient ingredient : ingredients) {
			builder.requires(ingredient);
		}
		if (group != null) {
			builder.group(group);
		}
		addUnlocks.accept(builder);
		builder.save(output, ResourceLocation.parse(id));
	}
}