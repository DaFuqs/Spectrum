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
		Set<BlockPos> discoveredPositions = new HashSet<>();
		int count = 1;
		
		List<BlockPos> storedNeighbors = new ArrayList<>();
		if (world.isUnobstructed(originState, offsetPos, CollisionContext.empty())) {
			storedNeighbors.add(offsetPos);
			discoveredPositions.add(offsetPos);
		}
		List<Vec3i> neighborVectors = getNeighborVectors(direction);
		
		while (count < maxCount && !storedNeighbors.isEmpty()) {
			selectedPositions.addAll(storedNeighbors);
			List<BlockPos> newNeighbors = new ArrayList<>();
			
			for (BlockPos neighbor : storedNeighbors) {
				if (count >= maxCount) {
					break;
				}
				for (Vec3i neighborVector : neighborVectors) {
					if (count >= maxCount) {
						break;
					}

					BlockPos facingNeighbor = neighbor.offset(neighborVector);
					if (originPos.closerThan(facingNeighbor, maxRange)
							&& isValidNeighbor(world, facingNeighbor, direction, originState, matchingBlocks, matchingStates)
							&& discoveredPositions.add(facingNeighbor)) {
						newNeighbors.add(facingNeighbor);
						count++;
					}
				}
			}
			storedNeighbors.clear();
			storedNeighbors.addAll(newNeighbors);
		}
		selectedPositions.addAll(storedNeighbors);
		return selectedPositions;
	}

	public static List<BlockPos> calculateBuildingStaffLineSelection(BlockPos originPos, Vec3 playerPosition, long maxCount) {
		if (maxCount <= 0) {
			return List.of();
		}

		Vec3 start = Vec3.atCenterOf(originPos);
		Vec3 direction = playerPosition.subtract(start);
		double distance = direction.length();
		if (distance <= 0) {
			return List.of();
		}

		int steps = Math.max(1, (int) Math.ceil(distance * 4));
		BlockPos playerBlockPos = BlockPos.containing(playerPosition);
		LinkedHashSet<BlockPos> selectedPositions = new LinkedHashSet<>();
		for (int step = 1; step <= steps; step++) {
			double progress = (double) step / steps;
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

	public static List<BlockPos> calculateBuildingStaffStraightLineSelection(BlockPos originPos, Direction direction, long maxCount) {
		if (maxCount <= 0) {
			return List.of();
		}
		int blockCount = (int) Math.min(maxCount, Integer.MAX_VALUE);
		List<BlockPos> selectedPositions = new ArrayList<>(blockCount);
		for (long step = 1; step <= blockCount; step++) {
			selectedPositions.add(originPos.relative(direction, (int) step));
		}
		return selectedPositions;
	}
	
	private static boolean isValidNeighbor(Level world, BlockPos targetPos, Direction facingDirection, BlockState originState, boolean matchingBlocks, boolean matchingStates) {
		BlockState targetState = world.getBlockState(targetPos);
		if (!(targetState.canBeReplaced() || !targetState.getFluidState().isEmpty()) || !world.isUnobstructed(originState, targetPos, CollisionContext.empty())) {
			return false;
		}
		BlockState facingAgainstState = world.getBlockState(targetPos.relative(facingDirection.getOpposite()));
		if (matchingStates) {
			return facingAgainstState.equals(originState);
		} else if (matchingBlocks) {
			return getSimilarBlocks(facingAgainstState.getBlock()).contains(originState.getBlock());
		} else {
			return !facingAgainstState.isAir();
		}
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