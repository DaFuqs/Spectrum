package de.dafuqs.spectrum.blocks.structure.puzzle;

import com.mojang.serialization.*;
import de.dafuqs.spectrum.blocks.decoration.*;
import net.minecraft.core.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

public class PreservationBlockDetectorBlock extends BasePreservationPuzzleBlock {
	
	public PreservationBlockDetectorBlock(Properties settings) {
		super(settings);
	}
	
	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new PreservationBlockDetectorBlockEntity(pos, state);
	}
	
}
