package de.dafuqs.spectrum.blocks.structure.puzzle;

import com.mojang.serialization.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.sounds.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.*;
import org.jspecify.annotations.*;

public class PreservationControllerBlock extends BasePreservationPuzzleBlock implements StructureTriggerReceiver {
	
	public PreservationControllerBlock(Properties settings) {
		super(settings);
	}
	
	@Override
	public InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
		if (!world.isClientSide() && player.isCreative() && player.isShiftKeyDown()) { // for testing and building structures
			BlockEntity blockEntity = world.getBlockEntity(pos);
			if (blockEntity instanceof PreservationControllerBlockEntity preservationControllerBlockEntity) {
				preservationControllerBlockEntity.toggleParticles();
			}
		}
		
		return super.useWithoutItem(state, world, pos, player, hit);
	}
	
	@Override
	public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new PreservationControllerBlockEntity(pos, state);
	}
	
	@Override
	public void acceptStructureTrigger(Level level, BlockPos pos, BlockState state, int power) {
		if(level.getBlockEntity(pos) instanceof PreservationControllerBlockEntity preservationControllerBlockEntity) {
			preservationControllerBlockEntity.acceptStructureTrigger(power);
		}
	}
	
}
