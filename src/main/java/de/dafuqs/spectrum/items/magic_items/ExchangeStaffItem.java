package de.dafuqs.spectrum.items.magic_items;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import de.dafuqs.spectrum.api.ink.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.compat.claims.*;
import de.dafuqs.spectrum.components.*;
import de.dafuqs.spectrum.config.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.inventories.*;
import de.dafuqs.spectrum.networking.s2c_payloads.*;
import de.dafuqs.spectrum.particle.*;
import de.dafuqs.spectrum.recipe.pedestal.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.*;
import net.minecraft.client.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.item.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.*;
import net.neoforged.api.distmarker.*;
import org.jspecify.annotations.*;
import oshi.util.tuples.*;

import java.util.*;

public class ExchangeStaffItem extends BuildingStaffItem {
	
	public enum ExchangeMode {
		VOLUMETRIC(Component.translatable("item.spectrum.exchanging_staff.mode.volumetric")),
		CONNECTED(Component.translatable("item.spectrum.exchanging_staff.mode.connected")),
		CONNECTED_EXPOSED(Component.translatable("item.spectrum.exchanging_staff.mode.connected_exposed"));
		
		public final MutableComponent tooltip;
		
		ExchangeMode(MutableComponent tooltip) {
			this.tooltip = tooltip;
		}
	}
	
	public ExchangeStaffItem(Properties settings) {
		super(settings);
	}
	
	public MenuProvider createScreenHandlerFactory(ItemStack itemStack) {
		return new SimpleMenuProvider((syncId, inventory, player) ->
				new ExchangeStaffScreenHandler(syncId, inventory, itemStack),
				Component.translatable("item.spectrum.exchanging_staff")
		);
	}
	
	// The range grows with the players' progression
	// this way the item is not overpowered at the start, but not useless at the end.
	// The player does not need to craft 5 tiers of staffs that each do basically feel the same
	public static int getRange(@Nullable Player playerEntity) {
		if (playerEntity == null || playerEntity.isCreative()) {
			return 5;
		} else {
			Optional<PedestalRecipeTier> highestUnlockedRecipeTier = PedestalRecipeTier.getHighestUnlockedRecipeTier(playerEntity);
			if (highestUnlockedRecipeTier.isPresent()) {
				switch (highestUnlockedRecipeTier.get()) {
					case COMPLEX -> {
						return 5;
					}
					case ADVANCED -> {
						return 4;
					}
					default -> {
						return 3;
					}
				}
			} else {
				return 2;
			}
		}
	}
	
	@Override
	public boolean canInteractWith(BlockState state, BlockGetter world, BlockPos pos, @Nullable Player player) {
		return super.canInteractWith(state, world, pos, player) && state.getDestroySpeed(world, pos) < 20;
	}
	
	public static List<BlockPos> getTargetPositions(Level world, BlockPos origin, long maxCount, int range, ExchangeMode mode) {
		if (maxCount <= 0) {
			return List.of();
		}

		BlockState originState = world.getBlockState(origin);
		if (originState.isAir()) {
			return List.of();
		}

		if (mode == null || mode == ExchangeMode.VOLUMETRIC) {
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
			if (mode == ExchangeMode.CONNECTED || touchesNonSolidBlock(world, currentPos)) {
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

	public static boolean exchange(Level world, BlockPos pos, Player player, Block targetBlock, ItemStack exchangeStaffItemStack, Direction side) {
		return exchange(world, pos, player, targetBlock, exchangeStaffItemStack, false, side);
	}
	
	public static boolean exchange(Level world, BlockPos pos, Player player, Block targetBlock, ItemStack exchangeStaffItemStack, boolean single, Direction side) {
		Triplet<Block, Item, Integer> replaceData = countSuitableReplacementItems(player, targetBlock, single, SpectrumConfig.CONFIG.ExchangingStaffInkCostPerBlock.get());
		
		long blocksToReplaceCount = replaceData.getC();
		if (blocksToReplaceCount == 0) {
			return false;
		}
		targetBlock = replaceData.getA();
		Item consumedItem = replaceData.getB();
		
		int range = getRange(player);
		List<BlockPos> targetPositions = getTargetPositions(world, pos, blocksToReplaceCount, range, exchangeStaffItemStack.get(SpectrumDataComponentTypes.EXCHANGE_STAFF_MODE));
		if (targetPositions.isEmpty()) {
			return false;
		}
		
		int blocksReplaced = 0;
		if (!world.isClientSide()) {
			List<ItemStack> stacks = new ArrayList<>();
			BlockState stateToPlace;
			for (BlockPos targetPosition : targetPositions) {
				
				// Require both place and break permissions to swap blocks
				if (!GenericClaimModsCompat.canModify(world, pos, player))
					continue;
				
				if (!player.isCreative()) {
					BlockState droppedStacks = world.getBlockState(targetPosition);
					stacks.addAll(Block.getDrops(droppedStacks, (ServerLevel) world, targetPosition,
							world.getBlockEntity(targetPosition), player, exchangeStaffItemStack));
				}
				world.setBlockAndUpdate(targetPosition, Blocks.AIR.defaultBlockState());
				
				stateToPlace = targetBlock.getStateForPlacement(new BuildingStaffPlacementContext(world, player, new BlockHitResult(Vec3.atBottomCenterOf(targetPosition), side, targetPosition, false)));
				if (stateToPlace != null && stateToPlace.canSurvive(world, targetPosition)) {
					if (blocksReplaced == 0) {
						world.playSound(null, player.blockPosition(), stateToPlace.getSoundType().getPlaceSound(), SoundSource.PLAYERS, stateToPlace.getSoundType().getVolume(), stateToPlace.getSoundType().getPitch());
					}
					
					if (!world.setBlockAndUpdate(targetPosition, stateToPlace)) {
						ItemEntity itemEntity = new ItemEntity(world, targetPosition.getX(), targetPosition.getY(), targetPosition.getZ(), new ItemStack(consumedItem));
						itemEntity.setTarget(player.getUUID());
						itemEntity.setNoPickUpDelay();
						world.addFreshEntity(itemEntity);
					}
				}
				
				blocksReplaced++;
			}
			
			if (!player.isCreative()) {
				InventoryHelper.decrementInPlayerInventory(player,
						new ItemStack(consumedItem, targetPositions.size()));
				for (ItemStack stack : stacks) {
					player.getInventory().placeItemBackInInventory(stack);
				}
				InkPowered.tryDrainEnergy(player, USED_COLOR, (long) targetPositions.size() * SpectrumConfig.CONFIG.ExchangingStaffInkCostPerBlock.get());
			}
			
		}
		
		return true;
	}
	
	public static void storeBlockAsTarget(ItemStack exchangeStaffItemStack, Block block) {
		exchangeStaffItemStack.set(SpectrumDataComponentTypes.STORED_BLOCK, BuiltInRegistries.BLOCK.getKey(block));
	}
	
	public static Optional<Block> getStoredBlock(ItemStack exchangeStaffItemStack) {
		ResourceLocation blockId = exchangeStaffItemStack.get(SpectrumDataComponentTypes.STORED_BLOCK);
		if (blockId != null) {
			Block targetBlock = BuiltInRegistries.BLOCK.get(blockId);
			return Optional.of(targetBlock);
		}
		return Optional.empty();
	}
	
	@OnlyIn(Dist.CLIENT)
	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
		super.appendHoverText(stack, context, tooltip, type);
		tooltip.add(Component.translatable("item.spectrum.exchanging_staff.tooltip.range", getRange(Minecraft.getInstance().player)).withStyle(ChatFormatting.GRAY));
		ExchangeMode mode = stack.get(SpectrumDataComponentTypes.EXCHANGE_STAFF_MODE);
		if(mode != null) {
			tooltip.add(Component.translatable("item.spectrum.exchanging_staff.tooltip.mode", mode.tooltip).withStyle(ChatFormatting.GRAY));
		}
		getStoredBlock(stack).ifPresent(block -> tooltip.add(Component.translatable("item.spectrum.exchanging_staff.tooltip.target", block.getName()).withStyle(ChatFormatting.GRAY)));
		
		if(SpectrumConfig.CONFIG.ExchangingStaffInkCostPerBlock.get() > 0) {
			addInkPoweredTooltip(stack, tooltip);
		}
	}
	
	@Override
	public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) {
		return false;
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
		if (user.isShiftKeyDown()) {
			if (user instanceof ServerPlayer serverPlayer) {
				serverPlayer.openMenu(createScreenHandlerFactory(user.getItemInHand(hand)));
			}
			return InteractionResultHolder.consume(user.getItemInHand(hand));
		}
		return super.use(world, user, hand);
	}
	
	@Override
	public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
		Player player = context.getPlayer();
		if (player == null || player.isShiftKeyDown()) return InteractionResult.PASS;
		
		Level world = context.getLevel();
		BlockPos pos = context.getClickedPos();
		BlockState targetBlockState = world.getBlockState(pos);
		Block targetBlock = targetBlockState.getBlock();
		
		if (!canInteractWith(targetBlockState, context.getLevel(), context.getClickedPos(), context.getPlayer())) {
			world.playSound(null, player.blockPosition(), SpectrumSoundEvents.USE_FAIL, SoundSource.PLAYERS, 1.0F, 1.0F);
			return InteractionResult.PASS;
		}
		
		if (targetBlock.asItem() == Items.AIR) {
			return InteractionResult.PASS;
		}
		
		if (world instanceof ServerLevel serverLevel) {
			storeBlockAsTarget(stack, targetBlock);
			player.displayClientMessage(Component.translatable("item.spectrum.exchanging_staff.tooltip.target", targetBlock.getName()), true);
			PlayParticleAroundBlockSidesPayload.playParticleAroundBlockSides(serverLevel, 15, pos, new Vec3(0, 0.025, 0), SpectrumParticleTypes.SHIMMERSTONE_SPARKLE_SMALL, p -> true, context.getClickedFace());
			world.playSound(null, player, SpectrumSoundEvents.EXCHANGING_STAFF_SELECT, SoundSource.PLAYERS, 1.0F, 1.0F);
		}
		return InteractionResult.sidedSuccess(world.isClientSide());
	}
	
	@Override
	public boolean isEnchantable(ItemStack stack) {
		return stack.getCount() == 1;
	}
	
	@Override
	public int getEnchantmentValue(ItemStack stack) {
		return 3;
	}
	
	@Override
	public List<InkColor> getUsedColors(ItemStack stack) {
		return List.of(USED_COLOR);
	}
	
	@Override
	public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
		return super.supportsEnchantment(stack, enchantment) || enchantment.is(Enchantments.FORTUNE) || enchantment.is(Enchantments.SILK_TOUCH);
	}
	
	public static ItemStack getWithStoredBlock(Block block) {
		ItemStack stack = SpectrumItems.EXCHANGING_STAFF.get().getDefaultInstance();
		stack.set(SpectrumDataComponentTypes.STORED_BLOCK, BuiltInRegistries.BLOCK.getKey(block));
		return stack;
	}
	
}
