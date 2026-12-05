package de.dafuqs.spectrum.helpers;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.block.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.compat.claims.*;
import de.dafuqs.spectrum.progression.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import org.jspecify.annotations.*;

import java.util.*;
import java.util.function.*;
import java.util.regex.*;

public class VariantHelper {
	
	private static final Map<Block, Map<InkColor, Block>> COLORED_STATE_CACHE = new HashMap<>();
	private static final Map<Item, Map<InkColor, Item>> COLORED_ITEM_CACHE = new HashMap<>();
	private static final Map<Block, Block> REPAIRED_STATE_CACHE = new HashMap<>();
	
	public static boolean colorBlockPos(Level level, BlockPos blockPos, InkColor inkColor, @Nullable Entity player, Predicate<@Nullable Entity> condition) {
		BlockState prevState = level.getBlockState(blockPos);
		Block prevBlock = prevState.getBlock();
		
		if (prevBlock instanceof ColorableBlock colorableBlock) {
			if (!GenericClaimModsCompat.canModify(level, blockPos, player)) {
				return false;
			}
			if(!condition.test(player)) {
				return false;
			}
			
			if(!colorableBlock.color(level, blockPos, Optional.of(inkColor), player)) {
				return false;
			}
		} else {
			BlockState coloredBlockState = VariantHelper.getColoredBlockState(level, blockPos, inkColor);
			if (coloredBlockState == null || !condition.test(player)) {
				return false;
			}
			
			// special handling for DoublePlantBlock (Grass, Flowers, ...)
			if (prevBlock instanceof DoublePlantBlock doublePlantBlock) {
				if (prevState.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.LOWER) {
					if (level.getBlockState(blockPos.above()).is(doublePlantBlock)) {
						level.setBlock(blockPos.above(), coloredBlockState.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
					}
				} else {
					if (level.getBlockState(blockPos.below()).is(doublePlantBlock)) {
						level.setBlock(blockPos.below(), coloredBlockState.setValue(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
					}
				}
			}
			level.setBlockAndUpdate(blockPos, coloredBlockState);
		}
		
		if(player instanceof ServerPlayer serverPlayer) {
			SpectrumAdvancementCriteria.BLOCK_COLORED.trigger(serverPlayer, blockPos, ItemStack.EMPTY);
		}
			
		return true;
	}
	
	public static @Nullable BlockState getColoredBlockState(Level world, BlockPos pos, InkColor newColor) {
		if (world.getBlockEntity(pos) != null) {
			return null;
		}
		
		BlockState state = world.getBlockState(pos);
		if (state.is(SpectrumBlockTags.COLORING_BLACKLISTED) || state.getDestroySpeed(world, pos) == -1) {
			return null;
		}
		
		Block block = state.getBlock();
		Block result = recolorRegistryObject(block, newColor, COLORED_STATE_CACHE, BuiltInRegistries.BLOCK::getKey, BuiltInRegistries.BLOCK::get, Blocks.AIR);
		return result != null ? result.withPropertiesOf(state) : null;
	}
	
	public static @Nullable Item getColoredItem(ItemStack stack, InkColor newColor) {
		if (stack.is(SpectrumItemTags.COLORING_BLACKLISTED)) {
			return null;
		}
		
		Item item = stack.getItem();
		return recolorRegistryObject(item, newColor, COLORED_ITEM_CACHE, BuiltInRegistries.ITEM::getKey, BuiltInRegistries.ITEM::get, Items.AIR);
	}
	
	public static @Nullable <T> T recolorRegistryObject(T original, InkColor newColor, Map<T, Map<InkColor, T>> cache, Function<T, ResourceLocation> idGetter, Function<ResourceLocation, T> lookup, T defaultToIgnore) {
		Map<InkColor, T> colorMap = cache.computeIfAbsent(original, k -> new HashMap<>());
		
		return colorMap.computeIfAbsent(newColor, color -> {
			ResourceLocation id = idGetter.apply(original);
			String path = id.getPath();
			
			// Option 1: try replacing an existing color
			// "red_concrete" -> "light_blue_concrete"
			// "light_blue_planks" -> "orange_planks"
			T newObj = SpectrumRegistries.INK_COLOR.stream()
				.sorted(Comparator.comparing(o -> -o.getID().getPath().length()))
				.map(inkColor -> {
					String existing = inkColor.getID().getPath();
					
					// Match the color as a complete "_" delimited component
					String regex = "(^|_)" + Pattern.quote(existing) + "(_|$)";
					if (path.matches(".*" + regex + ".*")) {
						String newPath = path.replaceFirst(regex, "$1" + Matcher.quoteReplacement(color.getID().getPath()) + "$2");
						ResourceLocation newId = ResourceLocation.fromNamespaceAndPath(id.getNamespace(), newPath);
						T newObj1 = lookup.apply(newId);
						if (newObj1 != defaultToIgnore && !newObj1.equals(original)) {
							return newObj1;
						}
					}
					return null;
				}).filter(Objects::nonNull).findFirst().orElse(null);
			
			if(newObj != null) {
				return newObj;
			}
			
			// Option 2: prefix the color ("concrete" => "light_blue_concrete")
			newObj = lookup.apply(ResourceLocation.fromNamespaceAndPath(id.getNamespace(), color.getID().getPath() + "_" + path));
			if(newObj != defaultToIgnore && !newObj.equals(original)) {
				return newObj;
			}
			
			// maybe there is a colored spectrum variant?
			newObj = lookup.apply(SpectrumCommon.locate(color.getID().getPath() + "_" + path));
			if (newObj != defaultToIgnore && !newObj.equals(original)) {
				return newObj;
			}
			
			// Option 3: prefix the color + "_stained_" ("glass" => "red_stained_glass")
			newObj = lookup.apply(ResourceLocation.fromNamespaceAndPath(id.getNamespace(), color.getID().getPath() + "_stained_" + path));
			return (newObj != defaultToIgnore && !newObj.equals(original)) ? newObj : null;
		});
	}
	
	public static void invalidateCaches() {
		COLORED_STATE_CACHE.clear();
		COLORED_ITEM_CACHE.clear();
		REPAIRED_STATE_CACHE.clear();
	}
	
	//TODO: unused
	public static Block getRepairedBlockVariant(Level world, BlockPos blockPos) {
		BlockEntity blockEntity = world.getBlockEntity(blockPos);
		if (blockEntity != null) {
			return Blocks.AIR;
		}
		
		BlockState blockState = world.getBlockState(blockPos);
		if (blockState.is(SpectrumBlockTags.COLORING_BLACKLISTED)) {
			return Blocks.AIR;
		}
		
		Block block = blockState.getBlock();
		
		if (REPAIRED_STATE_CACHE.containsKey(block)) {
			return REPAIRED_STATE_CACHE.get(block);
		}
		
		ResourceLocation identifier = BuiltInRegistries.BLOCK.getKey(block);
		
		String newPath = identifier.getPath();
		newPath = newPath.replace("cracked_", "");
		newPath = newPath.replace("damaged_", "");
		newPath = newPath.replace("chipped_", "");
		
		Block returnBlock = Blocks.AIR;
		if (!newPath.equals(identifier.getPath())) {
			ResourceLocation newIdentifier = ResourceLocation.fromNamespaceAndPath(identifier.getNamespace(), newPath);
			Block newIdentifierBlock = BuiltInRegistries.BLOCK.get(newIdentifier);
			if (newIdentifierBlock != block) {
				returnBlock = newIdentifierBlock;
			}
		}
		
		// cache
		REPAIRED_STATE_CACHE.put(block, returnBlock);
		
		return returnBlock;
	}
	
}
