package de.dafuqs.spectrum.blocks.structure.puzzle;

import net.minecraft.core.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;

public class PreservationRedstoneEmitterBlock extends Block implements StructureTriggerReceiver {
	
	public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;
	
	public PreservationRedstoneEmitterBlock(BlockBehaviour.Properties settings) {
		super(settings);
		this.registerDefaultState(this.stateDefinition.any().setValue(LIT, false));
	}
	
	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(LIT);
	}
	
	@Override
	protected int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
		return blockState.getValue(LIT) ? 15 : 0;
	}
	
	@Override
	public void acceptStructureTrigger(Level level, BlockPos pos, BlockState state, int power) {
		boolean isLit = state.getValue(LIT);
		boolean shouldBeLit = power > 0;
		
		if(isLit != shouldBeLit) {
		    level.setBlockAndUpdate(pos, state.setValue(LIT, shouldBeLit));
		}
	}
	
}
