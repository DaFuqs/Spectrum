package de.dafuqs.spectrum.items.magic_items;

import de.dafuqs.spectrum.api.ink.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.compat.claims.*;
import de.dafuqs.spectrum.config.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.inventories.*;
import de.dafuqs.spectrum.networking.s2c_payloads.*;
import de.dafuqs.spectrum.particle.*;
import de.dafuqs.spectrum.registries.*;
import de.dafuqs.spectrum.*;
import net.minecraft.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.core.registries.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.item.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.*;
import net.neoforged.api.distmarker.*;
import org.jspecify.annotations.*;
import oshi.util.tuples.*;

import java.util.*;

public class ConstructorsStaffItem extends Item implements InkPowered {
	
	public static final int RANGE = 5;
	public static final int MAX_BLOCKS_PER_USE = 1024;
	public static final InkColor USED_COLOR = InkColors.CYAN;
	public static final ResourceLocation LINE_BUILDING_REACH_MODIFIER = SpectrumCommon.locate("constructors_staff_line_building_reach");
	
	public static List<BlockPos> getTargetPositions(Level world, BlockPos origin, long maxCount, int range, BuildingMode mode) {
		if (maxCount <= 0) {
			return List.of();
		}

		BlockState originState = world.getBlockState(origin);
		if (originState.isAir()) {
			return List.of();
		}

		if (mode == BuildingMode.BLOCK_EXCHANGING_VOLUMETRIC) {
			List<BlockPos> positions = new ArrayList<>();
			positions.add(origin);
			for (int x = origin.getX() - range; x <= origin.getX() + range; x++) {
				for (int y = origin.getY() - range; y <= origin.getY() + range; y++) {
					for (int z = origin.getZ() - range; z <= origin.getZ() + range; z++) {
						BlockPos candidate = new BlockPos(x, y, z);
						if (!candidate.equals(origin) && origin.closerThan(candidate, range) && !world.getBlockState(candidate).isAir()) {
							positions.add(candidate);
							if (positions.size() >= maxCount) {
								return positions;
							}
						}
					}
				}
			}
			return positions;
		}

		Block originBlock = originState.getBlock();
		List<BlockPos> positions = new ArrayList<>();
		Queue<BlockPos> positionsToVisit = new ArrayDeque<>();
		Set<BlockPos> visitedPositions = new HashSet<>();
		positionsToVisit.add(origin);
		visitedPositions.add(origin);

		while (!positionsToVisit.isEmpty()) {
			BlockPos currentPos = positionsToVisit.remove();
			if (mode == BuildingMode.BLOCK_EXCHANGING_CONNECTED || touchesNonSolidBlock(world, currentPos)) {
				positions.add(currentPos);
				if (positions.size() >= maxCount) {
					break;
				}
			}

			for (Direction direction : Direction.values()) {
				BlockPos neighborPos = currentPos.relative(direction);
				if (origin.closerThan(neighborPos, range) && visitedPositions.add(neighborPos) && world.getBlockState(neighborPos).getBlock() == originBlock) {
					positionsToVisit.add(neighborPos);
				}
			}
		}

		return positions;
	}

	private static boolean touchesNonSolidBlock(Level world, BlockPos pos) {
		for (Direction direction : Direction.values()) {
			if (!world.getBlockState(pos.relative(direction)).isSolid()) {
				return true;
			}
		}
		return false;
	}

	public static ItemStack getWithStoredBlock(Block block) {
		ItemStack stack = SpectrumItems.ARCHITECTS_STAFF.get().getDefaultInstance();
		stack.set(SpectrumDataComponentTypes.STORED_BLOCK, BuiltInRegistries.BLOCK.getKey(block));
		return stack;
	}

	public enum BuildingMode {
		FACE_EXTENSION_MATCHING_BLOCKS(Component.translatable("item.spectrum.constructors_staff.building_mode.face_extension"), Component.translatable("item.spectrum.constructors_staff.face_mode.matching_blocks")),
		FACE_EXTENSION_ANY_BLOCKS(Component.translatable("item.spectrum.constructors_staff.building_mode.face_extension"), Component.translatable("item.spectrum.constructors_staff.face_mode.any_block")),
		FACE_EXTENSION_MATCHING_STATES(Component.translatable("item.spectrum.constructors_staff.building_mode.face_extension"), Component.translatable("item.spectrum.constructors_staff.face_mode.matching_states")),
		BLOCK_EXCHANGING_VOLUMETRIC(Component.translatable("item.spectrum.constructors_staff.menu.block_exchanging"), Component.translatable("item.spectrum.architects_staff.mode.volumetric")),
		BLOCK_EXCHANGING_CONNECTED_EXPOSED(Component.translatable("item.spectrum.constructors_staff.menu.block_exchanging"), Component.translatable("item.spectrum.architects_staff.mode.connected_exposed")),
		BLOCK_EXCHANGING_CONNECTED(Component.translatable("item.spectrum.constructors_staff.menu.block_exchanging"), Component.translatable("item.spectrum.architects_staff.mode.connected")),
		LINE_CREATION_DIRECT_TO_PLAYER(Component.translatable("item.spectrum.constructors_staff.building_mode.line_creation"), Component.translatable("item.spectrum.constructors_staff.line_mode.direct_to_player")),
		LINE_CREATION_STRAIGHT(Component.translatable("item.spectrum.constructors_staff.building_mode.line_creation"), Component.translatable("item.spectrum.constructors_staff.line_mode.straight")),
		LINE_CREATION_VERTICAL(Component.translatable("item.spectrum.constructors_staff.building_mode.line_creation"), Component.translatable("item.spectrum.constructors_staff.line_mode.vertical")),
		AIR_BLOCK_PLACING(Component.translatable("item.spectrum.constructors_staff.building_mode.air_block_placing"), null);

		public final Component tooltip;
		public final @Nullable Component modeTooltip;

		BuildingMode(Component tooltip, @Nullable Component modeTooltip) {
			this.tooltip = tooltip;
			this.modeTooltip = modeTooltip;
		}

		public boolean isFaceExtension() {
			return switch (this) {
				case FACE_EXTENSION_MATCHING_BLOCKS, FACE_EXTENSION_ANY_BLOCKS, FACE_EXTENSION_MATCHING_STATES -> true;
				default -> false;
			};
		}

		public boolean isLineCreation() {
			return switch (this) {
				case LINE_CREATION_DIRECT_TO_PLAYER, LINE_CREATION_STRAIGHT, LINE_CREATION_VERTICAL -> true;
				default -> false;
			};
		}

		public boolean isBlockExchanging() {
			return switch (this) {
				case BLOCK_EXCHANGING_VOLUMETRIC, BLOCK_EXCHANGING_CONNECTED_EXPOSED, BLOCK_EXCHANGING_CONNECTED -> true;
				default -> false;
			};
		}
	}

	public enum BlockSelectionMode {
		CLICKED_BLOCK(Component.translatable("item.spectrum.constructors_staff.block_selection.clicked_block")),
		RANDOM_HOTBAR(Component.translatable("item.spectrum.constructors_staff.block_selection.random_hotbar")),
		SELECTED_BLOCK(Component.translatable("item.spectrum.constructors_staff.block_selection.selected_block"));

		public final MutableComponent tooltip;

		BlockSelectionMode(MutableComponent tooltip) {
			this.tooltip = tooltip;
		}
	}

	public record HotbarBlock(int slot, Block block, Item item, int count) {
	}

	public ConstructorsStaffItem(Properties settings) {
		super(settings);
	}

	public int getRange() {
		return RANGE;
	}

	public static void updateInteractionRange(ItemStack stack) {
		ItemAttributeModifiers currentModifiers = stack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
		ItemAttributeModifiers.Builder updatedModifiers = ItemAttributeModifiers.builder();
		for (ItemAttributeModifiers.Entry entry : currentModifiers.modifiers()) {
			if (!entry.modifier().is(LINE_BUILDING_REACH_MODIFIER)) {
				updatedModifiers.add(entry.attribute(), entry.modifier(), entry.slot());
			}
		}

		if (stack.getItem() instanceof ConstructorsStaffItem staff && getBuildingMode(stack).isLineCreation()) {
			updatedModifiers.add(Attributes.BLOCK_INTERACTION_RANGE, new AttributeModifier(LINE_BUILDING_REACH_MODIFIER, staff.getRange() * 2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND);
		}
		stack.set(DataComponents.ATTRIBUTE_MODIFIERS, updatedModifiers.build());
	}

	public int getInkCost() {
		return SpectrumConfig.CONFIG.ConstructorsStaffInkCostPerBlock.get();
	}

	public boolean canInteractWith(BlockState state, BlockGetter world, BlockPos pos, @Nullable Player player) {
		if (state.getBlock().asItem() == Items.AIR) {
			return false;
		}
		if (player == null || world.getBlockEntity(pos) != null || state.is(SpectrumBlockTags.BUILDING_STAFFS_BLACKLISTED)) {
			return false;
		}
		if (player.isCreative()) {
			return true;
		}

		float hardness = state.getDestroySpeed(world, pos);
		return hardness >= 0 && state.getDestroySpeed(world, pos) < getMaxHardness();
	}
	
	public int getMaxHardness() {
		return 5;
	}

	/**
	 * @return The block to place, the blockItem to consume, the amount
	 */
	protected Triplet<Block, Item, Integer> countSuitableReplacementItems(Player player, Block targetBlock, boolean single) {
		if (player.isCreative()) {
			return new Triplet<>(targetBlock, targetBlock.asItem(), single ? 1 : Integer.MAX_VALUE);
		}

		long blocksToPlace = single ? 1 : MAX_BLOCKS_PER_USE;
		int inkCost = getInkCost();
		if (inkCost > 0) {
			blocksToPlace = Math.min(blocksToPlace, InkPowered.getAvailableInk(player, USED_COLOR) / inkCost);
		}

		return BuildingHelper.getBuildingItemCountInInventoryIncludingSimilars(player, targetBlock, blocksToPlace);
	}

	public MenuProvider createScreenHandlerFactory(ItemStack stack) {
		return new SimpleMenuProvider((syncId, inventory, player) ->
				new BuildingStaffScreenHandler(syncId, inventory, stack),
				stack.getDisplayName()
		);
	}
	
	@Override
	public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) {
		return false;
	}

	public static BlockSelectionMode getBlockSelectionMode(ItemStack stack) {
		return stack.getOrDefault(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_BLOCK_SELECTION_MODE, BlockSelectionMode.CLICKED_BLOCK);
	}

	public static List<BlockPos> getLineCreationPositions(ItemStack stack, BlockPos originPos, Direction face, Vec3 playerPosition, long maxCount, int maxRange) {
		return switch (getBuildingMode(stack)) {
			case LINE_CREATION_DIRECT_TO_PLAYER -> BuildingHelper.calculateBuildingStaffLineSelection(originPos, playerPosition, maxCount);
			case LINE_CREATION_STRAIGHT -> BuildingHelper.calculateBuildingStaffStraightLineSelection(originPos, face, Math.min(maxCount, maxRange));
			case LINE_CREATION_VERTICAL -> BuildingHelper.calculateBuildingStaffStraightLineSelection(originPos, Direction.UP, Math.min(maxCount, maxRange));
			default -> List.of();
		};
	}

	public static BuildingMode getBuildingMode(ItemStack stack) {
		return stack.getOrDefault(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_MODE, BuildingMode.FACE_EXTENSION_MATCHING_BLOCKS);
	}

	public static void setBuildingMode(ItemStack stack, BuildingMode buildingMode) {
		stack.set(SpectrumDataComponentTypes.CONSTRUCTORS_STAFF_MODE, buildingMode);
		updateInteractionRange(stack);
	}

	public static Optional<Block> getSelectedBlock(ItemStack stack) {
		ResourceLocation blockId = stack.get(SpectrumDataComponentTypes.STORED_BLOCK);
		return blockId == null ? Optional.empty() : Optional.of(BuiltInRegistries.BLOCK.get(blockId));
	}

	public static Optional<Block> getBlockToDisplay(ItemStack stack, @Nullable Player player, @Nullable Block clickedBlock) {
		return switch (getBlockSelectionMode(stack)) {
			case CLICKED_BLOCK -> Optional.ofNullable(clickedBlock);
			case RANDOM_HOTBAR -> player == null ? Optional.empty() : getHotbarBlocks(player).stream().findFirst().map(HotbarBlock::block);
			case SELECTED_BLOCK -> getSelectedBlock(stack);
		};
	}

	private static void storeSelectedBlock(ItemStack stack, Block block) {
		stack.set(SpectrumDataComponentTypes.STORED_BLOCK, BuiltInRegistries.BLOCK.getKey(block));
	}

	public boolean selectBlock(ItemStack stack, ServerLevel level, Player player, BlockPos pos, BlockState blockState, Direction hitDirection) {
		Block block = blockState.getBlock();
		if (block.asItem() == Items.AIR || !canInteractWith(blockState, level, pos, player)) {
			return false;
		}
		storeSelectedBlock(stack, block);
		player.displayClientMessage(Component.translatable("item.spectrum.architects_staff.tooltip.target", block.getName()), true);
		level.playSound(null, player, SpectrumSoundEvents.BLOCK_SELECT, SoundSource.PLAYERS, 1.0F, 1.0F);
		PlayParticleAroundBlockSidesPayload.playParticleAroundBlockSides(level, 15, pos, new Vec3(0, 0.025, 0), SpectrumParticleTypes.SHIMMERSTONE_SPARKLE_SMALL, p -> true, hitDirection);
		return true;
	}
	
	public static Triplet<Block, Item, Integer> countExactBlockItems(Player player, Block block, long maxCount) {
		Triplet<Block, Item, Integer> blockData = BuildingHelper.getBuildingItemCountInInventoryIncludingSimilars(player, block, maxCount);
		return blockData.getA() == block ? blockData : new Triplet<>(block, block.asItem(), 0);
	}

	public static List<HotbarBlock> getHotbarBlocks(Player player) {
		List<HotbarBlock> blocks = new ArrayList<>();
		for (int slot = 0; slot < 9; slot++) {
			ItemStack stack = player.getInventory().getItem(slot);
			if (stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock().asItem() != Items.AIR) {
				blocks.add(new HotbarBlock(slot, blockItem.getBlock(), stack.getItem(), stack.getCount()));
			}
		}
		return blocks;
	}

	public static int getHotbarBlockCount(Player player) {
		return getHotbarBlocks(player).stream().mapToInt(HotbarBlock::count).sum();
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
		super.appendHoverText(stack, context, tooltip, type);
		tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.range", getRange()).withStyle(ChatFormatting.GRAY));
		tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.menu").withStyle(ChatFormatting.GRAY));

		BuildingMode buildingMode = getBuildingMode(stack);
		MutableComponent buildingModeTooltip = buildingMode.modeTooltip == null
				? Component.translatable("item.spectrum.constructors_staff.tooltip.building_mode", buildingMode.tooltip)
				: Component.translatable("item.spectrum.constructors_staff.tooltip.building_mode_variant", buildingMode.tooltip, buildingMode.modeTooltip);
		tooltip.add(buildingModeTooltip.withStyle(ChatFormatting.GRAY));
		BlockSelectionMode selectionMode = getBlockSelectionMode(stack);
		
		if (buildingMode == BuildingMode.AIR_BLOCK_PLACING) {
			tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.front_place").withStyle(ChatFormatting.GRAY));
		} else if (buildingMode.isBlockExchanging()) {
			tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.block_exchanging").withStyle(ChatFormatting.GRAY));
		} else if (buildingMode.isLineCreation()) {
			tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.line_building").withStyle(ChatFormatting.GRAY));
		} if (buildingMode.isFaceExtension()) {
			tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.face_extension").withStyle(ChatFormatting.GRAY));
		}
		
		if (selectionMode == BlockSelectionMode.SELECTED_BLOCK) {
			tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.selected_block_controls").withStyle(ChatFormatting.GRAY));
			getSelectedBlock(stack).ifPresent(block -> tooltip.add(Component.translatable("item.spectrum.constructors_staff.tooltip.block_selection", block.getName()).withStyle(ChatFormatting.GRAY)));
		} else {
			tooltip.add(selectionMode.tooltip.withStyle(ChatFormatting.GRAY));
		}

		if (getInkCost() > 0) {
			addInkPoweredTooltip(stack, tooltip);
		}
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
		ItemStack stack = user.getItemInHand(hand);
		if (user.isShiftKeyDown()) {
			if (user instanceof ServerPlayer serverPlayer) {
				serverPlayer.openMenu(createScreenHandlerFactory(stack));
			}
			return InteractionResultHolder.consume(stack);
		}
		if (getBuildingMode(stack) != BuildingMode.AIR_BLOCK_PLACING) {
			return InteractionResultHolder.pass(stack);
		}

		BlockSelectionMode selectionMode = getBlockSelectionMode(stack);
		Block blockToPlace;
		Item itemToConsume;
		if (selectionMode == BlockSelectionMode.SELECTED_BLOCK) {
			Optional<Block> selectedBlock = getSelectedBlock(stack);
			if (selectedBlock.isEmpty() || selectedBlock.get().asItem() == Items.AIR) {
				return InteractionResultHolder.fail(stack);
			}
			blockToPlace = selectedBlock.get();
			itemToConsume = blockToPlace.asItem();
			if (!user.isCreative() && (countExactBlockItems(user, blockToPlace, 1).getC() == 0 || !hasInkForPlacement(user))) {
				return InteractionResultHolder.fail(stack);
			}
		} else {
			List<HotbarBlock> hotbarBlocks = getHotbarBlocks(user);
			if (hotbarBlocks.isEmpty()) {
				return InteractionResultHolder.fail(stack);
			}
			HotbarBlock hotbarBlock = selectionMode == BlockSelectionMode.RANDOM_HOTBAR
					? hotbarBlocks.get(world.getRandom().nextInt(hotbarBlocks.size()))
					: hotbarBlocks.getFirst();
			blockToPlace = hotbarBlock.block();
			itemToConsume = hotbarBlock.item();
			if (!user.isCreative() && !hasInkForPlacement(user)) {
				return InteractionResultHolder.fail(stack);
			}
		}
		if (world.isClientSide()) {
			return InteractionResultHolder.sidedSuccess(stack, true);
		}

		BlockPos targetPosition = BlockPos.containing(user.getEyePosition().add(user.getLookAngle().scale(4)));
		Direction side = Direction.getNearest(user.getLookAngle().x, user.getLookAngle().y, user.getLookAngle().z);
		int placedBlocks = selectionMode == BlockSelectionMode.RANDOM_HOTBAR
				? placeRandomizedBlocksAndDecrementInventory(user, world, side, List.of(targetPosition))
				: placeBlocksAndDecrementInventory(user, world, blockToPlace, itemToConsume, side, List.of(targetPosition));
		return placedBlocks > 0 ? InteractionResultHolder.sidedSuccess(stack, false) : InteractionResultHolder.fail(stack);
	}

	private boolean hasInkForPlacement(Player player) {
		return InkPowered.hasAvailableInk(player, USED_COLOR, getInkCost());
	}

	@Override
	public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
		Player player = context.getPlayer();
		if (player == null) {
			return InteractionResult.PASS;
		}
		BuildingMode buildingMode = getBuildingMode(stack);
		if ((player.isShiftKeyDown() && !buildingMode.isBlockExchanging()) || buildingMode == BuildingMode.AIR_BLOCK_PLACING) {
			return InteractionResult.PASS;
		}
		Level world = context.getLevel();
		BlockPos pos = context.getClickedPos();
		BlockState targetBlockState = world.getBlockState(pos);
		
		if (!this.canInteractWith(targetBlockState, world, pos, player)) {
			world.playSound(null, player.blockPosition(), SoundEvents.DISPENSER_FAIL, SoundSource.PLAYERS, 1.0F, 1.0F);
			return InteractionResult.FAIL;
		}

		if (buildingMode.isBlockExchanging()) {
			BlockSelectionMode selectionMode = getBlockSelectionMode(stack);
			Block targetBlock = switch (selectionMode) {
				case CLICKED_BLOCK -> targetBlockState.getBlock();
				case RANDOM_HOTBAR -> null;
				case SELECTED_BLOCK -> getSelectedBlock(stack).orElse(null);
			};
			boolean exchanged = exchange(stack, world, pos, player, targetBlock, player.isShiftKeyDown(), context.getClickedFace());
			if (!exchanged && !world.isClientSide()) {
				world.playSound(null, player.blockPosition(), SpectrumSoundEvents.USE_FAIL, SoundSource.PLAYERS, 1.0F, 1.0F);
			}
			return exchanged ? InteractionResult.sidedSuccess(world.isClientSide()) : InteractionResult.FAIL;
		}
		return buildFromTarget(stack, world, player, pos, context.getClickedFace())
				? InteractionResult.sidedSuccess(world.isClientSide())
				: InteractionResult.FAIL;
	}

	public boolean buildFromTarget(ItemStack stack, Level world, Player player, BlockPos pos, Direction side) {
		BuildingMode buildingMode = getBuildingMode(stack);
		if (!buildingMode.isFaceExtension() && !buildingMode.isLineCreation()) {
			return false;
		}
		BlockState targetBlockState = world.getBlockState(pos);
		if (!canInteractWith(targetBlockState, world, pos, player)) {
			return false;
		}

		BlockSelectionMode selectionMode = getBlockSelectionMode(stack);
		int inkCost = getInkCost();
		Block blockToPlace;
		Item itemToConsume;
		long count;
		if (selectionMode == BlockSelectionMode.SELECTED_BLOCK) {
			Optional<Block> selectedBlock = getSelectedBlock(stack);
			if (selectedBlock.isEmpty() || selectedBlock.get().asItem() == Items.AIR) {
				return false;
			}
			blockToPlace = selectedBlock.get();
			itemToConsume = blockToPlace.asItem();
			if (player.isCreative()) {
				count = Integer.MAX_VALUE;
			} else {
				Triplet<Block, Item, Integer> replaceData = countExactBlockItems(player, blockToPlace, MAX_BLOCKS_PER_USE);
				itemToConsume = replaceData.getB();
				count = replaceData.getC();
			}
		} else if (selectionMode == BlockSelectionMode.RANDOM_HOTBAR) {
			if (getHotbarBlocks(player).isEmpty()) {
				return false;
			}
			blockToPlace = Blocks.AIR;
			itemToConsume = Items.AIR;
			count = player.isCreative() ? Integer.MAX_VALUE : Math.min(MAX_BLOCKS_PER_USE, getHotbarBlockCount(player));
		} else {
			blockToPlace = targetBlockState.getBlock();
			if (player.isCreative()) {
				itemToConsume = blockToPlace.asItem();
				count = Integer.MAX_VALUE;
			} else {
				Triplet<Block, Item, Integer> replaceData = countSuitableReplacementItems(player, blockToPlace, false);
				blockToPlace = replaceData.getA();
				itemToConsume = replaceData.getB();
				count = replaceData.getC();
			}
		}

		if (!player.isCreative() && inkCost > 0) {
			count = Math.min(count, InkPowered.getAvailableInk(player, USED_COLOR) / inkCost);
		}
		if (count <= 0) {
			return false;
		}

		int maxRange = getRange();
		int range = (int) Math.min(maxRange, player.isCreative() ? maxRange : count);
		List<BlockPos> targetPositions = buildingMode.isLineCreation()
				? getLineCreationPositions(stack, pos, side, player.position(), count, maxRange)
				: BuildingHelper.calculateBuildingStaffSelection(world, pos, side, count, range,
				buildingMode == BuildingMode.FACE_EXTENSION_MATCHING_BLOCKS,
				buildingMode == BuildingMode.FACE_EXTENSION_MATCHING_STATES);
		if (targetPositions.isEmpty()) {
			return false;
		}

		if (!world.isClientSide()) {
			int placedBlocks = selectionMode == BlockSelectionMode.RANDOM_HOTBAR
					? placeRandomizedBlocksAndDecrementInventory(player, world, side, targetPositions)
					: placeBlocksAndDecrementInventory(player, world, blockToPlace, itemToConsume, side, targetPositions);
			return placedBlocks > 0;
		}
		return true;
	}

	public boolean exchange(ItemStack stack, Level world, BlockPos pos, Player player, @Nullable Block targetBlock, boolean single, Direction side) {
		BuildingMode buildingMode = getBuildingMode(stack);
		if (!buildingMode.isBlockExchanging()) {
			return false;
		}

		boolean randomHotbar = getBlockSelectionMode(stack) == BlockSelectionMode.RANDOM_HOTBAR;
		List<HotbarBlock> hotbarBlocks = randomHotbar ? getHotbarBlocks(player) : List.of();
		if (randomHotbar && hotbarBlocks.isEmpty()) {
			return false;
		}

		Item consumedItem = null;
		long blocksToReplaceCount;
		int inkCost = getInkCost();
		Block originBlock = world.getBlockState(pos).getBlock();
		boolean replacementSourceMatchesOrigin = randomHotbar
				? hotbarBlocks.stream().allMatch(hotbarBlock -> hotbarBlock.block() == originBlock)
				: targetBlock == originBlock;
		if (randomHotbar) {
			blocksToReplaceCount = player.isCreative() ? Integer.MAX_VALUE : Math.min(MAX_BLOCKS_PER_USE, getHotbarBlockCount(player));
			if (!player.isCreative() && inkCost > 0) {
				blocksToReplaceCount = Math.min(blocksToReplaceCount, InkPowered.getAvailableInk(player, USED_COLOR) / inkCost);
			}
			if (single) {
				blocksToReplaceCount = Math.min(blocksToReplaceCount, 1);
			}
		} else {
			if (targetBlock == null || targetBlock.asItem() == Items.AIR) {
				return false;
			}
			Triplet<Block, Item, Integer> replaceData = countSuitableReplacementItems(player, targetBlock, single);
			blocksToReplaceCount = replaceData.getC();
			targetBlock = replaceData.getA();
			consumedItem = replaceData.getB();
		}
		if (blocksToReplaceCount <= 0) {
			if (replacementSourceMatchesOrigin) {
				grantSelfReplacementAdvancement(player);
				return true;
			}
			return false;
		}

		List<BlockPos> targetPositions = getTargetPositions(world, pos, blocksToReplaceCount, getRange(), buildingMode);
		if (targetPositions.isEmpty()) {
			return false;
		}

		if (world.isClientSide()) {
			return true;
		}

		Map<Integer, Integer> remainingInSlots = new HashMap<>();
		for (HotbarBlock hotbarBlock : hotbarBlocks) {
			remainingInSlots.put(hotbarBlock.slot(), hotbarBlock.count());
		}
		List<HotbarBlock> replacementBlocks = randomHotbar
				? hotbarBlocks
				: List.of(new HotbarBlock(-1, targetBlock, consumedItem, Integer.MAX_VALUE));
		Map<Item, Integer> consumedItems = new HashMap<>();
		List<ItemStack> drops = new ArrayList<>();
		ServerLevel serverLevel = (ServerLevel) world;
		int blocksReplaced = 0;
		boolean selfReplacementAttempted = false;
		for (BlockPos targetPosition : targetPositions) {
			if (!GenericClaimModsCompat.canModify(world, pos, player) || world.getBlockEntity(targetPosition) != null) {
				continue;
			}

			List<HotbarBlock> availableBlocks = new ArrayList<>();
			for (HotbarBlock replacementBlock : replacementBlocks) {
				if (!randomHotbar || player.isCreative() || remainingInSlots.getOrDefault(replacementBlock.slot(), 0) > 0) {
					availableBlocks.add(replacementBlock);
				}
			}
			if (availableBlocks.isEmpty()) {
				break;
			}

			BlockState originalState = world.getBlockState(targetPosition);
			if (randomHotbar) {
				boolean hasDifferentBlock = availableBlocks.stream().anyMatch(replacementBlock -> replacementBlock.block() != originalState.getBlock());
				if (!hasDifferentBlock) {
					grantSelfReplacementAdvancement(player);
					selfReplacementAttempted = true;
					continue;
				}
				availableBlocks.removeIf(replacementBlock -> replacementBlock.block() == originalState.getBlock());
			} else if (availableBlocks.getFirst().block() == originalState.getBlock()) {
				grantSelfReplacementAdvancement(player);
				selfReplacementAttempted = true;
				continue;
			}

			List<ItemStack> targetDrops = player.isCreative() ? List.of() : Block.getDrops(originalState, serverLevel, targetPosition,
					world.getBlockEntity(targetPosition), player, stack);
			if (!world.setBlockAndUpdate(targetPosition, Blocks.AIR.defaultBlockState())) {
				continue;
			}

			boolean replaced = false;
			while (!availableBlocks.isEmpty()) {
				HotbarBlock replacementBlock = randomHotbar
						? availableBlocks.remove(world.getRandom().nextInt(availableBlocks.size()))
						: availableBlocks.removeFirst();
				BlockState stateToPlace = replacementBlock.block().getStateForPlacement(new BuildingStaffPlacementContext(world, player,
						new BlockHitResult(Vec3.atBottomCenterOf(targetPosition), side, targetPosition, false)));
				if (stateToPlace == null || !stateToPlace.canSurvive(world, targetPosition)
						|| !world.setBlockAndUpdate(targetPosition, stateToPlace)) {
					continue;
				}

				if (blocksReplaced == 0) {
					playPlaceSound(player, world, stateToPlace);
				}
				if (!player.isCreative()) {
					if (randomHotbar) {
						remainingInSlots.compute(replacementBlock.slot(), (slot, count) -> count - 1);
					}
					consumedItems.merge(replacementBlock.item(), 1, Integer::sum);
					drops.addAll(targetDrops);
				}
				blocksReplaced++;
				replaced = true;
				break;
			}

			if (!replaced) {
				world.setBlockAndUpdate(targetPosition, originalState);
			}
		}

		if (!player.isCreative() && blocksReplaced > 0) {
			consumedItems.forEach((item, count) -> InventoryHelper.decrementInPlayerInventory(player, new ItemStack(item, count)));
			for (ItemStack dropStack : drops) {
				player.getInventory().placeItemBackInInventory(dropStack);
			}
			InkPowered.tryDrainEnergy(player, USED_COLOR, (long) blocksReplaced * inkCost);
		}
		return blocksReplaced > 0 || selfReplacementAttempted;
	}

	private static void grantSelfReplacementAdvancement(Player player) {
		if (player instanceof ServerPlayer serverPlayer) {
			Support.grantAdvancementCriterion(serverPlayer, SpectrumAdvancements.REPLACE_BLOCK_WITH_ITSELF, "code_triggered");
		}
	}

	protected int placeBlocksAndDecrementInventory(Player player, Level world, Block blockToPlace, Item itemToConsume, Direction side, List<BlockPos> targetPositions) {
		int placedBlocks = 0;
		for (BlockPos position : targetPositions) {
			BlockState stateToPlace = placeBlock(player, world, blockToPlace, side, position);
			if (stateToPlace != null) {
				if (placedBlocks == 0) {
					playPlaceSound(player, world, stateToPlace);
				}
				placedBlocks++;
			}
		}

		if (!player.isCreative()) {
			if (placedBlocks > 0) {
				InventoryHelper.decrementInPlayerInventory(player, new ItemStack(itemToConsume, placedBlocks));
				InkPowered.tryDrainEnergy(player, USED_COLOR, (long) placedBlocks * getInkCost());
			}
		}
		return placedBlocks;
	}

	private int placeRandomizedBlocksAndDecrementInventory(Player player, Level world, Direction side, List<BlockPos> targetPositions) {
		List<HotbarBlock> hotbarBlocks = getHotbarBlocks(player);
		Map<Integer, Integer> remainingInSlots = new HashMap<>();
		for (HotbarBlock hotbarBlock : hotbarBlocks) {
			remainingInSlots.put(hotbarBlock.slot(), hotbarBlock.count());
		}
		Map<Item, Integer> consumedItems = new HashMap<>();
		int placedBlocks = 0;

		for (BlockPos position : targetPositions) {
			List<HotbarBlock> availableBlocks = new ArrayList<>();
			for (HotbarBlock hotbarBlock : hotbarBlocks) {
				if (player.isCreative() || remainingInSlots.getOrDefault(hotbarBlock.slot(), 0) > 0) {
					availableBlocks.add(hotbarBlock);
				}
			}

			while (!availableBlocks.isEmpty()) {
				HotbarBlock hotbarBlock = availableBlocks.remove(world.getRandom().nextInt(availableBlocks.size()));
				BlockState stateToPlace = placeBlock(player, world, hotbarBlock.block(), side, position);
				if (stateToPlace != null) {
					if (placedBlocks == 0) {
						playPlaceSound(player, world, stateToPlace);
					}
					placedBlocks++;
					if (!player.isCreative()) {
						remainingInSlots.compute(hotbarBlock.slot(), (slot, count) -> count - 1);
						consumedItems.merge(hotbarBlock.item(), 1, Integer::sum);
					}
					break;
				}
			}
		}

		if (!player.isCreative() && placedBlocks > 0) {
			consumedItems.forEach((item, count) -> InventoryHelper.decrementInPlayerInventory(player, new ItemStack(item, count)));
			InkPowered.tryDrainEnergy(player, USED_COLOR, (long) placedBlocks * getInkCost());
		}
		return placedBlocks;
	}

	private static @Nullable BlockState placeBlock(Player player, Level world, Block blockToPlace, Direction side, BlockPos position) {
		if (!world.getWorldBorder().isWithinBounds(position)
				|| position.getY() < world.getMinBuildHeight() || position.getY() >= world.getMaxBuildHeight()
				|| !GenericClaimModsCompat.canPlaceBlock(world, position, player)) {
			return null;
		}

		BlockState originalState = world.getBlockState(position);
		if (!originalState.isAir() && !(originalState.getBlock() instanceof LiquidBlock)
				&& !(originalState.canBeReplaced() && originalState.getCollisionShape(world, position).isEmpty())) {
			return null;
		}

		BlockState stateToPlace = blockToPlace.getStateForPlacement(new BuildingStaffPlacementContext(world, player, new BlockHitResult(Vec3.atBottomCenterOf(position), side, position, false)));
		if (stateToPlace == null || !stateToPlace.canSurvive(world, position) || !world.setBlockAndUpdate(position, stateToPlace)) {
			return null;
		}
		return stateToPlace;
	}

	private static void playPlaceSound(Player player, Level world, BlockState state) {
		world.playSound(null, player.blockPosition(), state.getSoundType().getPlaceSound(), SoundSource.PLAYERS, state.getSoundType().getVolume(), state.getSoundType().getPitch());
	}

	@Override
	public List<InkColor> getUsedColors(ItemStack stack) {
		return List.of(USED_COLOR);
	}

	public static class BuildingStaffPlacementContext extends BlockPlaceContext {

		public BuildingStaffPlacementContext(Level world, @Nullable Player playerEntity, BlockHitResult blockHitResult) {
			super(world, playerEntity, InteractionHand.MAIN_HAND, ItemStack.EMPTY, blockHitResult);
		}

	}
	
}
