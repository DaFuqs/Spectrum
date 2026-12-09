package de.dafuqs.spectrum.blocks.structure.puzzle;

import net.minecraft.core.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;

public interface StructureTriggerReceiver {
	
	void acceptStructureTrigger(Level level, BlockPos pos, BlockState state, boolean active);
	
}
