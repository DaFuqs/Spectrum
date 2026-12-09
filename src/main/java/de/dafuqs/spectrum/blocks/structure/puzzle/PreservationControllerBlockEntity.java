package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;

public class PreservationControllerBlockEntity extends BlockEntity {
	
	public PreservationControllerBlockEntity(BlockPos pos, BlockState state) {
		super(SpectrumBlockEntities.PRESERVATION_CONTROLLER.get(), pos, state);
	}
	
}
