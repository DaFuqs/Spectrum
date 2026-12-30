package de.dafuqs.spectrum.blocks.conditional.colored_tree;

import de.dafuqs.revelationary.api.revelations.*;
import de.dafuqs.spectrum.api.ink.color.*;
import it.unimi.dsi.fastutil.objects.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

import java.util.*;
import java.util.function.*;

public class PottedColoredSaplingBlock extends FlowerPotBlock implements RevelationAware, ColoredTree {
	
	private static final Map<InkColor, PottedColoredSaplingBlock> BLOCKS = new Object2ObjectArrayMap<>();
	protected final InkColor color;
	
	public PottedColoredSaplingBlock(ColoredSaplingBlock content, Properties settings, InkColor color) {
		super(content, settings);
		this.color = color;
		RevelationAware.register(this);
		BLOCKS.put(color, this);
	}
	
	@Override
	public ResourceLocation getCloakAdvancementIdentifier() {
		return ColoredTree.getTreeCloakAdvancementIdentifier(TreePart.SAPLING, this.color);
	}
	
	@Override
	public Map<BlockState, BlockState> getBlockStateCloaks() {
		Map<BlockState, BlockState> map = new Hashtable<>();
		map.put(this.defaultBlockState(), Blocks.POTTED_OAK_SAPLING.defaultBlockState());
		return map;
	}
	
	@Override
	public @Nullable Tuple<Item, Item> getItemCloak() {
		return null; // does not exist in item form
	}
	
	@Override
	public InkColor getColor() {
		return this.color;
	}
	
	public static PottedColoredSaplingBlock byColor(InkColor color) {
		return BLOCKS.get(color);
	}
	
}
