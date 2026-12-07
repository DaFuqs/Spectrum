package de.dafuqs.spectrum.blocks.structure.puzzle;

import de.dafuqs.spectrum.api.block.*;
import de.dafuqs.spectrum.blocks.item_roundel.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.networking.s2c_payloads.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.core.registries.*;
import net.minecraft.nbt.*;
import net.minecraft.resources.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.*;
import org.jspecify.annotations.*;

import java.util.*;

public class PreservationRoundelBlockEntity extends ItemRoundelBlockEntity implements StructureTriggerSender {
	
	protected static final int INVENTORY_SIZE = 6;
	
	private @Nullable Vec3i triggerOffset;
	protected List<Item> requiredItems = new ArrayList<>();
	
	public PreservationRoundelBlockEntity(BlockPos pos, BlockState state) {
		super(SpectrumBlockEntities.PRESERVATION_ROUNDEL.get(), pos, state, INVENTORY_SIZE);
	}
	
	@Override
	public void saveAdditional(CompoundTag tag, HolderLookup.Provider registryLookup) {
		super.saveAdditional(tag, registryLookup);
		
		writeTriggerOffsetToNbt(tag);
		
		if (!this.requiredItems.isEmpty()) {
			ListTag itemList = new ListTag();
			for (Item requiredItem : this.requiredItems) {
				itemList.add(StringTag.valueOf(BuiltInRegistries.ITEM.getKey(requiredItem).toString()));
			}
			tag.put("RequiredItems", itemList);
		}
	}
	
	@Override
	public void loadAdditional(CompoundTag tag, HolderLookup.Provider registryLookup) {
		super.loadAdditional(tag, registryLookup);
		
		readTriggerOffsetFromNbt(tag);
		
		this.requiredItems = new ArrayList<>();
		if (tag.contains("RequiredItems", Tag.TAG_LIST)) {
			for (Tag e : tag.getList("RequiredItems", Tag.TAG_STRING)) {
				Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryParse(e.getAsString()));
				if (item != Items.AIR) {
					this.requiredItems.add(item);
				}
			}
		}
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
	
	@Override
	public void inventoryChanged() {
		super.inventoryChanged();
		if (level instanceof ServerLevel) {
			sendTrigger(inventoryMatchesRequirement() ? 15 : 0);
		}
	}
	
	public boolean inventoryMatchesRequirement() {
		if (this.requiredItems.isEmpty()) {
			return false;
		}
		
		List<Item> requirements = new ArrayList<>(this.requiredItems);
		
		for (int i = 0; i < getContainerSize(); i++) {
			ItemStack slotStack = getItem(i);
			if (!slotStack.isEmpty()) {
				int usedCount = 0;
				for (int j = 0; j < requirements.size(); j++) {
					if (slotStack.is(requirements.get(j))) {
						requirements.remove(j);
						j--;
						usedCount++;
						if (slotStack.getCount() == usedCount) {
							break;
						}
					}
				}
				if (usedCount != slotStack.getCount()) {
					return false;
				}
			}
		}
		
		if (requirements.isEmpty() && level != null) {
			PlayParticleWithRandomOffsetAndVelocityPayload.playParticleWithRandomOffsetAndVelocity((ServerLevel) level, Vec3.atCenterOf(worldPosition), ParticleTypes.HAPPY_VILLAGER, 10, new Vec3(0.25, 0.5, 0.25), new Vec3(0.1, 0.1, 0.1));
			level.playSound(null, worldPosition, SpectrumSoundEvents.NEW_RECIPE, SoundSource.BLOCKS, 1.0F, 1.0F);
			return true;
		}
		return false;
	}
	
	@Override
	public boolean renderStacksAsIndividualItems() {
		return true;
	}
	
}
