package de.dafuqs.spectrum.blocks.deeper_down.groundcover;

import com.mojang.serialization.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.server.level.*;
import net.minecraft.util.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import net.neoforged.neoforge.common.*;
import org.jspecify.annotations.*;

public class OvergrownBlackslagBlock extends BlackslagVegetationBlock implements OvergrownBlock {
	
	public OvergrownBlackslagBlock(Properties settings) {
		super(settings);
	}
	
	public static final MapCodec<OvergrownBlackslagBlock> CODEC = simpleCodec(OvergrownBlackslagBlock::new);
	
	@Override
	public MapCodec<? extends OvergrownBlackslagBlock> codec() {
		return CODEC;
	}
	
	@Override
	public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
		if (!canSurvive(state, world, pos)) {
			world.setBlockAndUpdate(pos, SpectrumBlocks.BLACKSLAG.get().defaultBlockState());
		}
	}
	
}
