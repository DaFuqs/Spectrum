package de.dafuqs.spectrum.blocks.decoration;

import com.mojang.serialization.*;
import de.dafuqs.spectrum.config.*;
import de.dafuqs.spectrum.items.magic_items.*;
import de.dafuqs.spectrum.particle.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.client.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;
import net.neoforged.api.distmarker.*;

import java.util.function.*;

// We can't inherit from LightBlock:
// turns out the waterloggable property of LightBlock stops flowing water from replacing these
public class PersistentLightBlock extends Block {
	
	public static final MapCodec<LightBlock> CODEC = simpleCodec(LightBlock::new);
	public static final IntegerProperty LEVEL = BlockStateProperties.LEVEL;
	public static final ToIntFunction<BlockState> LIGHT_EMISSION = (state) -> (Integer)state.getValue(LEVEL);
	
	public PersistentLightBlock(Properties settings) {
		super(settings);
		this.registerDefaultState(this.stateDefinition.any().setValue(LEVEL, BlockStateProperties.MAX_LEVEL_15));
	}
	
	@Override
	protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
		return true;
	}
	
	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		if (context instanceof EntityCollisionContext entityShapeContext && entityShapeContext.getEntity() != null && holdsRadianceStaff(entityShapeContext.getEntity())) {
			return Shapes.block();
		}
		return Shapes.empty();
	}
	
	private boolean holdsRadianceStaff(Entity entity) {
		if (entity instanceof LivingEntity livingEntity) {
			// context.isHoldingItem() only checks the main hand, so we use our own implementation
			for (ItemStack stack : livingEntity.getHandSlots()) {
				if (stack.getItem() instanceof RadianceStaffItem) {
					return true;
				}
			}
		}
		return false;
	}
	
	@OnlyIn(Dist.CLIENT)
	private boolean holdsRadianceStaffClient() {
		return holdsRadianceStaff(Minecraft.getInstance().cameraEntity);
	}
	
	@Override
	public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
		super.animateTick(state, world, pos, random);
		if (world.isClientSide() && (SpectrumConfig.CONFIG.AlwaysSpawnLightBlockParticles.get() || holdsRadianceStaffClient())) {
			world.addAlwaysVisibleParticle(SpectrumParticleTypes.SHIMMERSTONE_SPARKLE_SMALL, (double) pos.getX() + 0.2 + random.nextFloat() * 0.6, (double) pos.getY() + 0.1 + random.nextFloat() * 0.6, (double) pos.getZ() + 0.2 + random.nextFloat() * 0.6, 0.0D, 0.03D, 0.0D);
		}
	}
	
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		return InteractionResult.PASS;
	}
	
	@Override
	public ItemStack getCloneItemStack(LevelReader world, BlockPos pos, BlockState state) {
		return new ItemStack(SpectrumItems.RADIANCE_STAFF.get());
	}
	
	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(LEVEL);
	}
	
	@Override
	protected RenderShape getRenderShape(BlockState state) {
		return RenderShape.INVISIBLE;
	}
	
	@Override
	protected float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
		return 1.0F;
	}
	
}
