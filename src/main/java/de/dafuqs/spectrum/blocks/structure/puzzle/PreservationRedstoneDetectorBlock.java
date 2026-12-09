package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import org.jspecify.annotations.*;

import java.util.*;

public class PreservationRedstoneDetectorBlock extends BasePreservationPuzzleBlock {
	
	public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;
	
	public PreservationRedstoneDetectorBlock(Properties settings) {
		super(settings);
	}
	
	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new PreservationDetectorBlockEntity(pos, state);
	}
	
	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(LIT, context.getLevel().hasNeighborSignal(context.getClickedPos()));
	}
	
	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(LIT);
	}
	
	@Override
	protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
		if (!level.isClientSide) {
			boolean isLit = state.getValue(LIT);
			boolean shouldBeLit = level.hasNeighborSignal(pos);
			if (isLit != shouldBeLit) {
				level.setBlock(pos, state.cycle(LIT), Block.UPDATE_CLIENTS);
				Optional<PreservationDetectorBlockEntity> blockEntity = level.getBlockEntity(pos, SpectrumBlockEntities.PRESERVATION_DETECTOR.get());
				blockEntity.ifPresent(preservationRedstoneDetectorBlockEntity -> preservationRedstoneDetectorBlockEntity.sendTrigger(shouldBeLit));
			}
		}
	}
	
}
