package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.network.chat.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import org.jspecify.annotations.*;

import java.util.*;

public interface StructureTriggerSender {
	
	BlockPos getBlockPos();
	Level getLevel();
	
	@Nullable Vec3i getTriggerOffset();
	void setTriggerOffset(@Nullable Vec3i offset);
	
	String TRIGGER_OFFSET_KEY = "trigger_offset";
	
	default void writeTriggerOffsetToNbt(CompoundTag nbt) {
		Vec3i offset = getTriggerOffset();
		if (offset != null) {
			nbt.put(TRIGGER_OFFSET_KEY, new IntArrayTag(new int[]{offset.getX(), offset.getY(), offset.getZ()}));
		}
	}
	
	default void readTriggerOffsetFromNbt(CompoundTag nbt) {
		if (nbt.contains(TRIGGER_OFFSET_KEY)) {
			int[] aint = nbt.getIntArray(TRIGGER_OFFSET_KEY);
			setTriggerOffset(aint.length == 3 ? new Vec3i(aint[0], aint[1], aint[2]) : null);
		}
	}
	
	default @Nullable Vec3i getTriggerOffsetTo(BlockPos targetPos) {
		BlockPos origin = getBlockPos();
		BlockState state = getLevel().getBlockState(origin);
		if (!state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
			return null;
		}

		Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
		return Support.getDirectionalOffset(origin, targetPos, facing);
	}

	default @Nullable BlockPos getTriggerTargetPos() {
		Vec3i offset = getTriggerOffset();
		if (offset == null) {
			return null;
		}

		BlockPos pos = getBlockPos();
		BlockState state = getLevel().getBlockState(pos);
		if (!state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
			return null;
		}
		return Support.directionalOffset(pos, offset, state.getValue(BlockStateProperties.HORIZONTAL_FACING));
	}

	static boolean tryLinkWithPaintbrush(ItemStack stack, Level level, BlockPos clickedPos, Player player) {
		BlockState clickedState = level.getBlockState(clickedPos);
		StructureTriggerSender clickedSender = getSenderAt(level, clickedPos);
		boolean clickedReceiver = clickedState.getBlock() instanceof StructureTriggerReceiver;
		if (clickedSender == null && !clickedReceiver) {
			return false;
		}

		BlockPos selectedPos = stack.get(SpectrumDataComponentTypes.BLOCK_LINK_POS);
		if (selectedPos != null && !selectedPos.equals(clickedPos)) {
			StructureTriggerSender selectedSender = getSenderAt(level, selectedPos);
			boolean selectedReceiver = level.getBlockState(selectedPos).getBlock() instanceof StructureTriggerReceiver;
			StructureTriggerSender sender = null;
			BlockPos receiverPos = null;
			if (selectedSender != null && clickedReceiver) {
				sender = selectedSender;
				receiverPos = clickedPos;
				} else if (clickedSender != null && selectedReceiver) {
				sender = clickedSender;
				receiverPos = selectedPos;
			}

			if (sender != null) {
				Vec3i offset = sender.getTriggerOffsetTo(receiverPos);
				if (offset != null) {
					if (!level.isClientSide()) {
						BlockPos senderPos = sender.getBlockPos();
						BlockState senderState = level.getBlockState(senderPos);
						BlockState receiverState = level.getBlockState(receiverPos);
						sender.setTriggerOffset(offset);
						level.sendBlockUpdated(senderPos, senderState, senderState, Block.UPDATE_CLIENTS);
						level.playSound(null, receiverPos, SpectrumSoundEvents.PAINTBRUSH_TRIGGER, SoundSource.PLAYERS, 1.0F, 1.0F);
						player.displayClientMessage(Component.translatable("item.spectrum.paintbrush.block_linked",
								senderState.getBlock().getName(), getBlockPositionText(senderPos),
								receiverState.getBlock().getName(), getBlockPositionText(receiverPos)), true);
						stack.remove(SpectrumDataComponentTypes.BLOCK_LINK_POS);
					}
					return true;
				}
			}
		}

		if (!level.isClientSide()) {
			stack.set(SpectrumDataComponentTypes.BLOCK_LINK_POS, clickedPos.immutable());
		}
		return true;
	}

	private static @Nullable StructureTriggerSender getSenderAt(Level level, BlockPos pos) {
		BlockEntity blockEntity = level.getBlockEntity(pos);
		return blockEntity instanceof StructureTriggerSender sender ? sender : null;
	}

	private static Component getBlockPositionText(BlockPos pos) {
		return Component.literal(String.format(Locale.ROOT, "%d, %d, %d", pos.getX(), pos.getY(), pos.getZ()));
	}

	default void sendTrigger(boolean active) {
		BlockPos targetPos = getTriggerTargetPos();
		if (targetPos == null) {
			return;
		}
		
		Level level = getLevel();
		BlockState targetState = level.getBlockState(targetPos);
		if (targetState.getBlock() instanceof StructureTriggerReceiver receiver) {
			receiver.acceptStructureTrigger(level, targetPos, targetState, active);
		}
	}
	
}
