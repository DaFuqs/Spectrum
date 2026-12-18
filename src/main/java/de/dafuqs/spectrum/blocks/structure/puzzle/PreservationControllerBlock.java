package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.sounds.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

public class PreservationControllerBlock extends BasePreservationPuzzleBlock implements StructureTriggerReceiver {
	
	public PreservationControllerBlock(Properties settings) {
		super(settings);
	}
	
	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new PreservationControllerBlockEntity(pos, state);
	}
	
	@Override
	public void acceptStructureTrigger(Level level, BlockPos pos, BlockState state, boolean active) {
		if(active && level.getBlockEntity(pos) instanceof PreservationControllerBlockEntity preservationControllerBlockEntity) {
			boolean didSomething = false;
			
			Direction facing = state.getValue(FACING);
			if (facing.getAxis() == Direction.Axis.Z) {
				for (int x = -1; x < 2; x++) {
					for (int y = -3; y < 0; y++) {
						BlockPos offsetPos = preservationControllerBlockEntity.getBlockPos().offset(x, y, 0);
						BlockState offsetState = preservationControllerBlockEntity.getLevel().getBlockState(offsetPos);
						if (offsetState.is(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS)) {
							preservationControllerBlockEntity.getLevel().setBlockAndUpdate(offsetPos, SpectrumBlocks.POLISHED_CALCITE.get().defaultBlockState());
							preservationControllerBlockEntity.getLevel().globalLevelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, offsetPos, getId(offsetState));
							didSomething = true;
						}
					}
				}
			} else {
				for (int z = -1; z < 2; z++) {
					for (int y = -3; y < 0; y++) {
						BlockPos offsetPos = preservationControllerBlockEntity.getBlockPos().offset(0, y, z);
						BlockState offsetState = preservationControllerBlockEntity.getLevel().getBlockState(offsetPos);
						if (offsetState.is(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS)) {
							preservationControllerBlockEntity.getLevel().setBlockAndUpdate(offsetPos, SpectrumBlocks.POLISHED_CALCITE.get().defaultBlockState());
							preservationControllerBlockEntity.getLevel().globalLevelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, offsetPos, getId(offsetState));
							didSomething = true;
						}
					}
				}
			}
			
			if (didSomething) {
				preservationControllerBlockEntity.getLevel().playSound(null, preservationControllerBlockEntity.getBlockPos(), SpectrumSoundEvents.STRUCTURE_SUCCESS, SoundSource.BLOCKS, 1.0F, 1.0F);
			}
		}
	}
	
}
