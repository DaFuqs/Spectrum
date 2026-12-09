package de.dafuqs.spectrum.blocks.structure.puzzle;

import com.mojang.brigadier.exceptions.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.commands.arguments.blocks.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.*;
import net.minecraft.nbt.*;
import net.minecraft.server.level.*;
import net.minecraft.world.level.block.state.*;
import org.jspecify.annotations.*;

public class PreservationBlockDetectorBlockEntity extends PreservationDetectorBlockEntity {
	
	protected @Nullable BlockState detectedState; // detect this block. Null: any block
	
	public PreservationBlockDetectorBlockEntity(BlockPos pos, BlockState state) {
		super(SpectrumBlockEntities.PRESERVATION_BLOCK_DETECTOR.get(), pos, state);
	}
	
	@Override
	public void saveAdditional(CompoundTag tag, HolderLookup.Provider registryLookup) {
		super.saveAdditional(tag, registryLookup);
		
		if (this.detectedState != null) {
			tag.putString("detected_state", BlockStateParser.serialize(this.detectedState));
		}
	}
	
	@Override
	public void loadAdditional(CompoundTag tag, HolderLookup.Provider registryLookup) {
		super.loadAdditional(tag, registryLookup);
		
		this.detectedState = null;
		if (tag.contains("detected_state", Tag.TAG_STRING)) {
			try {
				this.detectedState = BlockStateParser.parseForBlock(BuiltInRegistries.BLOCK.asLookup(), tag.getString("detected_state"), false).blockState();
			} catch (CommandSyntaxException ignored) {
			}
		}
	}
	
	public void triggerForNeighbor(BlockState state) {
		if ((this.detectedState == null || state.equals(this.detectedState)) && this.getLevel() instanceof ServerLevel) {
			this.sendTrigger(true);
			return;
		}
		this.sendTrigger(false);
	}
	
	public void setDetectedState(BlockState detectedState) {
		this.detectedState = detectedState;
		setChanged();
	}

}
