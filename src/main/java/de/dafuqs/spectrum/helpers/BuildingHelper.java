package de.dafuqs.spectrum.helpers;

import de.dafuqs.spectrum.api.interaction.*;
import net.minecraft.core.*;
import net.minecraft.tags.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;
import oshi.util.tuples.*;

import java.util.*;

public class BuildingHelper {
	
	private static final Map<TagKey<Block>, List<Block>> SIMILAR_BLOCKS = new HashMap<>() {{
		put(BlockTags.DIRT, new ArrayList<>() {{
			add(Blocks.GRASS_BLOCK);
		}});
		put(BlockTags.NYLIUM, new ArrayList<>() {{
			add(Blocks.NETHERRACK);
		}});
	}};
	
	private static final Map<Block, List<Block>> SIMILAR_BLOCKS_CACHE = new HashMap<>();
	
	private static final ArrayList<Vec3i> NEIGHBOR_VECTORS_Y = new ArrayList<>() {{
		add(Direction.NORTH.getNormal());
		add(Direction.EAST.getNormal());
		add(Direction.SOUTH.getNormal());
		add(Direction.WEST.getNormal());
		add(Direction.WEST.getNormal().relative(Direction.NORTH));
		add(Direction.NORTH.getNormal().relative(Direction.EAST));
		add(Direction.EAST.getNormal().relative(Direction.SOUTH));
		add(Direction.SOUTH.getNormal().relative(Direction.WEST));
	}};
	
	public static Triplet<Block, Item, Integer> getBuildingItemCountInInventoryIncludingSimilars(Player player, Block block, long maxCount) {
		Item blockItem = block.asItem();
		if (blockItem instanceof ItemNameBlockItem aliasedBlockItem) {
			// do not process seeds and similar stuff
			// otherwise players could place fully grown crops
			return new Triplet<>(block, aliasedBlockItem, 0);
		} else {
			for (Block similarBlock : getSimilarBlocks(block)) {
				Item similarBlockItem = similarBlock.asItem();
				Inventory playerInventory = player.getInventory();
				int similarCount = playerInventory.countItem(similarBlockItem);
				for (int i = 0; i < playerInventory.getContainerSize(); i++) {
					ItemStack currentStack = playerInventory.getItem(i);
					
					ItemProvider itemProvider = ItemProviderRegistry.getProvider(currentStack);
					if (itemProvider != null) {
						similarCount += itemProvider.getItemCount(player, currentStack, similarBlockItem);
					}
				}
				if (similarCount > 0) {
					return new Triplet<>(similarBlock, similarBlockItem, (int) Math.min(similarCount, maxCount));
				}
			}
			return new Triplet<>(block, blockItem, 0);
		}
	}
	
	/**
	 * A simple implementation of a breadth first search
	 */
	public static List<BlockPos> getConnectedBlocks(Level world, BlockPos blockPos, long maxCount, int maxRange) {
		BlockState originState = world.getBlockState(blockPos);
		Block originBlock = originState.getBlock();
		
		ArrayList<BlockPos> connectedPositions = new ArrayList<>();
		ArrayList<BlockPos> visitedPositions = new ArrayList<>();
		Queue<BlockPos> positionsToVisit = new LinkedList<>();
		
		connectedPositions.add(blockPos);
		visitedPositions.add(blockPos);
		positionsToVisit.add(blockPos);
		while (connectedPositions.size() < maxCount) {
			BlockPos currentPos = positionsToVisit.poll();
			if (currentPos == null) {
				break;
			} else {
				for (Direction direction : Direction.values()) {
					BlockPos offsetPos = currentPos.relative(direction);
					if (!visitedPositions.contains(offsetPos)) {
						visitedPositions.add(offsetPos);
						if (blockPos.closerThan(offsetPos, maxRange)) {
							Block localBlock = world.getBlockState(offsetPos).getBlock();
							if (getSimilarBlocks(localBlock).contains(originBlock)) {
								positionsToVisit.add(offsetPos);
								connectedPositions.add(offsetPos);
								if (connectedPositions.size() >= maxCount) {
									break;
								}
							}
						}
					}
				}
			}
		}
		
		return connectedPositions;
	}
	
	public static List<BlockPos> calculateBuildingStaffSelection(Level world, BlockPos originPos, Direction direction, long maxCount, int maxRange, boolean matchingBlocks, boolean matchingStates) {
		if (maxCount <= 0) {
			return List.of();
		}

		BlockPos offsetPos = originPos.relative(direction);
		BlockState originState = world.getBlockState(originPos);
		
		List<BlockPos> selectedPositions = new ArrayList<>();
		int count = 1;
		
		List<BlockPos> storedNeighbors = new ArrayList<>();
		if (world.isUnobstructed(originState, offsetPos, CollisionContext.empty())) {
			storedNeighbors.add(offsetPos);
		}
		
		while (count < maxCount && !storedNeighbors.isEmpty()) {
			selectedPositions.addAll(storedNeighbors);
			List<BlockPos> newNeighbors = new ArrayList<>();
			
			for (BlockPos neighbor : storedNeighbors) {
				List<BlockPos> facingNeighbors = getValidNeighbors(world, neighbor, direction, originState, matchingBlocks, matchingStates);
				
				for (BlockPos facingNeighbor : facingNeighbors) {
					if (count < maxCount && originPos.closerThan(facingNeighbor, maxRange)) {
						if (!selectedPositions.contains(facingNeighbor) && !storedNeighbors.contains(facingNeighbor)
								&& !newNeighbors.contains(facingNeighbor)) {
							newNeighbors.add(facingNeighbor);
							count++;
						}
					}
				}
			}
			storedNeighbors.clear();
			storedNeighbors.addAll(newNeighbors);
		}
		selectedPositions.addAll(storedNeighbors);
		return selectedPositions;
	}

	public static List<BlockPos> calculateBuildingStaffLineSelection(BlockPos originPos, Vec3 playerPosition, long maxCount, int maxRange) {
		if (maxCount <= 0 || maxRange <= 0) {
			return List.of();
		}

		Vec3 start = Vec3.atCenterOf(originPos);
		Vec3 direction = playerPosition.subtract(start);
		double distance = direction.length();
		if (distance <= 0) {
			return List.of();
		}

		double lineLength = Math.min(distance, maxRange);
		int steps = Math.max(1, (int) Math.ceil(lineLength * 4));
		BlockPos playerBlockPos = BlockPos.containing(playerPosition);
		LinkedHashSet<BlockPos> selectedPositions = new LinkedHashSet<>();
		for (int step = 1; step <= steps; step++) {
			double progress = lineLength / distance * step / steps;
			BlockPos position = BlockPos.containing(start.add(direction.scale(progress)));
			if (position.equals(originPos)) {
				continue;
			}
			if (position.equals(playerBlockPos)) {
				break;
			}
			selectedPositions.add(position);
			if (selectedPositions.size() >= maxCount) {
				break;
			}
		}
		return new ArrayList<>(selectedPositions);
	}
	
	private static List<BlockPos> getValidNeighbors(Level world, BlockPos startPos, Direction facingDirection, BlockState originState, boolean matchingBlocks, boolean matchingStates) {
		List<BlockPos> foundNeighbors = new ArrayList<>();
		for (Vec3i neighborVectors : getNeighborVectors(facingDirection)) {
			BlockPos targetPos = startPos.offset(neighborVectors);
			BlockState targetState = world.getBlockState(targetPos);
			BlockState facingAgainstState = world.getBlockState(targetPos.relative(facingDirection.getOpposite()));
			
			if ((targetState.canBeReplaced() || !targetState.getFluidState().isEmpty())
					&& world.isUnobstructed(originState, targetPos, CollisionContext.empty())) {
				if (matchingStates) {
					if (facingAgainstState.equals(originState)) {
						foundNeighbors.add(targetPos);
					}
				} else if (matchingBlocks) {
					if (getSimilarBlocks(facingAgainstState.getBlock()).contains(originState.getBlock())) {
						foundNeighbors.add(targetPos);
					}
				} else {
					if (!facingAgainstState.isAir()) {
						foundNeighbors.add(targetPos);
					}
				}
			}
		}
		
		return foundNeighbors;
	}
	
	private static List<Vec3i> getNeighborVectors(Direction direction) {
		if (direction.getAxis() == Direction.Axis.Y) {
			return NEIGHBOR_VECTORS_Y;
		} else {
			return new ArrayList<>() {
				{
					add(direction.getClockWise().getNormal());
					add(direction.getCounterClockWise().getNormal());
					add(Direction.UP.getNormal());
					add(Direction.DOWN.getNormal());
				}
			};
		}
	}
	
	private static List<Block> getSimilarBlocks(Block block) {
		List<Block> similarBlocks = SIMILAR_BLOCKS_CACHE.get(block);
		if (similarBlocks == null) {
			similarBlocks = new ArrayList<>() {
				{
					add(block);
					for (Map.Entry<TagKey<Block>, List<Block>> entry : SIMILAR_BLOCKS.entrySet()) {
						if (block.defaultBlockState().is(entry.getKey())) {
							addAll(entry.getValue());
						}
					}
				}
			};
			SIMILAR_BLOCKS_CACHE.put(block, similarBlocks);
		}
		return similarBlocks;
	}
}