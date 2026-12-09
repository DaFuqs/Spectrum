package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.network.protocol.*;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

public class PreservationDetectorBlockEntity extends BlockEntity implements StructureTriggerSender {
	
	private @Nullable Vec3i triggerOffset;
	
	public PreservationDetectorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}
	
	public PreservationDetectorBlockEntity(BlockPos pos, BlockState state) {
		super(SpectrumBlockEntities.PRESERVATION_DETECTOR.get(), pos, state);
	}
	
	@Override
	public void saveAdditional(CompoundTag tag, HolderLookup.Provider registryLookup) {
		super.saveAdditional(tag, registryLookup);
		
		writeTriggerOffsetToNbt(tag);
	}
	
	@Override
	public void loadAdditional(CompoundTag tag, HolderLookup.Provider registryLookup) {
		super.loadAdditional(tag, registryLookup);
		
		readTriggerOffsetFromNbt(tag);
	}
	
	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider registryLookup) {
		CompoundTag tag = new CompoundTag();
		saveAdditional(tag, registryLookup);
		return tag;
	}

	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public @Nullable Vec3i getTriggerOffset() {
		return triggerOffset;
	}
	
	@Override
	public void setTriggerOffset(@Nullable Vec3i offset) {
		triggerOffset = offset;
		setChanged();
	}
	
	@Override
	public boolean onlyOpCanSetNbt() {
		return true;
	}
	
}
