package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.*;
import org.jspecify.annotations.*;

public class PreservationBlockDetectorBlock extends BasePreservationPuzzleBlock {
	
	public PreservationBlockDetectorBlock(Properties settings) {
		super(settings);
	}
	
	@Override
	public ItemInteractionResult useItemOn(ItemStack handStack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
		if (world.getGameRules().getBoolean(SpectrumGameRules.RULE_DEVELOPER_UTILITIES) && handStack.getItem() instanceof BlockItem blockItem) {
			if (!world.isClientSide() && world.getBlockEntity(pos) instanceof PreservationBlockDetectorBlockEntity blockEntity) {
				blockEntity.setDetectedState(blockItem.getBlock().defaultBlockState());
			}
			return ItemInteractionResult.sidedSuccess(world.isClientSide());
		}
		return super.useItemOn(handStack, state, world, pos, player, hand, hit);
	}
	
	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new PreservationBlockDetectorBlockEntity(pos, state);
	}
	
}
