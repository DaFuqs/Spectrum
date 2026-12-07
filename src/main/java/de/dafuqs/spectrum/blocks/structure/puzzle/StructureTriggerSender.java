package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.helpers.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import org.jspecify.annotations.*;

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
	
	default boolean sendTrigger(int power) {
		Vec3i offset = getTriggerOffset();
		if(offset == null) {
			return false;
		}
		
		Level level = getLevel();
		BlockPos pos = getBlockPos();
		Direction direction = level.getBlockState(pos).getValue(BlockStateProperties.HORIZONTAL_FACING);
		BlockState targetState = level.getBlockState(Support.directionalOffset(pos, offset, direction));
		
		if (targetState instanceof StructureTriggerReceiver receiver) {
			receiver.acceptStructureTrigger(level, pos, targetState, power);
			return true;
		}
		return false;
	}
	
}
