package de.dafuqs.spectrum.blocks.ink.sink;

import de.dafuqs.spectrum.api.block.*;
import de.dafuqs.spectrum.api.fluid.*;
import de.dafuqs.spectrum.api.ink.storage.*;
import de.dafuqs.spectrum.blocks.*;
import de.dafuqs.spectrum.components.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.helpers.InventoryHelper;
import de.dafuqs.spectrum.particle.effect.*;
import de.dafuqs.spectrum.progression.*;
import de.dafuqs.spectrum.recipe.crystallarieum.*;
import de.dafuqs.spectrum.registries.*;
import de.dafuqs.spectrum.render.animation.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.*;
import net.minecraft.nbt.*;
import net.minecraft.network.chat.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.entity.item.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.state.*;
import net.neoforged.neoforge.fluids.capability.templates.*;
import org.jspecify.annotations.*;
import org.violetmoon.botania.common.helper.*;

import java.util.*;

public class CrystallarieumBlockEntity extends InWorldInteractionBlockEntity implements PlayerOwned, InkStorageBlockEntity<IndividualCappedInkStorage>, SpectrumFluidTank.Callback, PaintbrushHoverInfo {
	
	private final static FlowAnimator.Factory<CrystallarieumBlockEntity> FACTORY;
	
	protected final static int INVENTORY_SIZE = 1;
	protected final static int ADDITIVE_SLOT_ID = 0;
	
	public static final long INK_STORAGE_SIZE = 64 * 64 * 100;
	
	protected IndividualCappedInkStorage inkStorage = new IndividualCappedInkStorage(INK_STORAGE_SIZE);
	protected boolean inkDirty;
	
	@Nullable
	protected UUID ownerUUID;
	
	@Nullable
	protected RecipeHolder<CrystallarieumRecipe> currentRecipe;
	protected CrystallarieumAdditive currentAdditive = CrystallarieumAdditive.EMPTY;
	protected FluidTank tank = new SpectrumFluidTank(1000, this);
	
	// for performance reasons, the crystallarieum only processes recipe logic every 20 ticks
	public static final int SECOND = 20;
	protected TickLooper tickLooper = new TickLooper(SECOND);
	
	protected int currentGrowthStageTicks;
	protected boolean canWork = true;
	protected float rotation = 0F;
	
	protected @Nullable FlowAnimator animator;
	protected FlowData<Float> _alpha = FlowData.NULL(), _speed = FlowData.NULL(), _bounce = FlowData.NULL();
	
	public CrystallarieumBlockEntity(BlockPos pos, BlockState state) {
		super(SpectrumBlockEntities.CRYSTALLARIEUM.get(), pos, state, INVENTORY_SIZE);
	}
	
	@SuppressWarnings("unused")
	public static void clientTick(Level world, BlockPos blockPos, BlockState blockState, CrystallarieumBlockEntity crystallarieum) {
		if (crystallarieum.animator == null) {
			crystallarieum.animator = FACTORY.create(FlowStates.INIT, crystallarieum);
		} else {
			crystallarieum.updateAnimator();
		}
		
		if (crystallarieum.canWork && crystallarieum.currentRecipe != null) {
			ParticleOptions particleEffect = ColoredSparkleRisingParticleEffect.of(crystallarieum.currentRecipe.value().getInkColor().getColorARGB());
			
			int amount = 1 + crystallarieum.currentRecipe.value().getInkCostTier();
			if (Support.getIntFromDecimalWithChance(amount / 20.0, world.getRandom()) > 0) {
				double randomX = world.getRandom().nextDouble() * 0.8;
				double randomZ = world.getRandom().nextDouble() * 0.8;
				world.addAlwaysVisibleParticle(particleEffect, blockPos.getX() + 0.1 + randomX, blockPos.getY() + 1, blockPos.getZ() + 0.1 + randomZ, 0.0D, 0.03D, 0.0D);
			}
		}
	}
	
	public void updateAnimator() {
		if (currentRecipe == null) {
			animator.swapState(FlowStates.INACTIVE);
		} else {
			if (currentRecipe.value().getFluid().test(tank.getFluid()) && inkStorage.getEnergy(currentRecipe.value().getInkColor()) > 0) {
				animator.swapState(FlowStates.ACTIVE);
			} else {
				animator.swapState(FlowStates.IDLE);
			}
		}
		
		animator.tick();
	}
	
	@SuppressWarnings("unused")
	public static void serverTick(Level world, BlockPos blockPos, BlockState blockState, CrystallarieumBlockEntity crystallarieum) {
		if (!crystallarieum.canWork) {
			return;
		}
		
		RecipeHolder<CrystallarieumRecipe> recipe = crystallarieum.currentRecipe;
		if (recipe == null) {
			return;
		}
		
		crystallarieum.tickLooper.tick();
		if (crystallarieum.tickLooper.reachedCap()) {
			tickRecipe(world, blockPos, crystallarieum, recipe);
			crystallarieum.tickLooper.reset();
		}
	}
	
	/**
	 * Progress the recipe
	 * gets called 1/second
	 */
	private static void tickRecipe(Level level, BlockPos pos, CrystallarieumBlockEntity crystallarieum, RecipeHolder<CrystallarieumRecipe> recipe) {
		if (crystallarieum.currentAdditive == CrystallarieumAdditive.EMPTY && !recipe.value().growsWithoutAdditive()) {
			crystallarieum.canWork = false;
			crystallarieum.updateInClientWorld();
			return;
		}
		
		if (!recipe.value().getFluid().test(crystallarieum.tank.getFluid())) {
			crystallarieum.canWork = false;
			crystallarieum.updateInClientWorld();
			return;
		}
		
		// advance growing
		int inkCostBase = recipe.value().getInkCost();
		if(inkCostBase > 0) {
			float consumedInkFloat = inkCostBase * crystallarieum.currentAdditive.growthAccelerationMod() * crystallarieum.currentAdditive.inkConsumptionMod();
			int inkToConsume = Math.max(1, Support.getIntFromDecimalWithChance(consumedInkFloat, level.getRandom()));
			if (crystallarieum.inkStorage.drainEnergy(recipe.value().getInkColor(), inkToConsume) < inkToConsume) {
				crystallarieum.setInkDirty();
				crystallarieum.canWork = false;
				crystallarieum.updateInClientWorld();
				return;
			}
			crystallarieum.setInkDirty();
		}
		
		crystallarieum.currentGrowthStageTicks += (int) (SECOND * crystallarieum.currentAdditive.growthAccelerationMod());
		
		// check if a catalyst should get used up
		if (level.getRandom().nextFloat() < crystallarieum.currentAdditive.consumeChancePerSecond()) {
			ItemStack additive = crystallarieum.getItem(ADDITIVE_SLOT_ID);
			additive.shrink(1);
			crystallarieum.updateInClientWorld();
			if (additive.isEmpty()) {
				crystallarieum.currentAdditive = CrystallarieumAdditive.EMPTY;
				if (!recipe.value().growsWithoutAdditive()) {
					crystallarieum.canWork = false;
					crystallarieum.updateInClientWorld();
				}
			}
		}
		
		// advanced enough? grow!
		if (crystallarieum.currentGrowthStageTicks >= recipe.value().getSecondsPerGrowthStage() * SECOND) {
			BlockPos topPos = pos.above();
			BlockState topState = level.getBlockState(topPos);
			Optional<BlockState> nextState = recipe.value().getNextState(recipe, topState);
			if (nextState.isPresent()) {
				level.setBlockAndUpdate(topPos, nextState.get());
				ServerPlayer owner = (ServerPlayer) crystallarieum.getOwnerIfOnline(level);
				if (owner != null) {
					SpectrumAdvancementCriteria.CRYSTALLARIEUM_GROWING.trigger(owner, (ServerLevel) level, topPos, crystallarieum.getItem(ADDITIVE_SLOT_ID));
				}
			} else {
				crystallarieum.canWork = false;
				crystallarieum.updateInClientWorld();
			}
			crystallarieum.currentGrowthStageTicks = 0;
		}
	}
	
	@Override
	public void inventoryChanged() {
		if (this.currentRecipe == null || level == null) {
			this.currentAdditive = CrystallarieumAdditive.EMPTY;
			this.canWork = false;
			this.currentGrowthStageTicks = 0;
			this.tickLooper.reset();
		} else {
			this.currentAdditive = this.currentRecipe.value().getAdditive(getItem(ADDITIVE_SLOT_ID));
			BlockState topState = this.level.getBlockState(this.worldPosition.above());
			this.canWork = this.currentRecipe.value().getNextState(this.currentRecipe, topState).isPresent()
					&& (this.currentRecipe.value().growsWithoutAdditive() || this.currentAdditive != CrystallarieumAdditive.EMPTY);
		}
		super.inventoryChanged();
	}
	
	@Override
	public void loadAdditional(CompoundTag nbt, HolderLookup.Provider registryLookup) {
		super.loadAdditional(nbt, registryLookup);
		
		CodecHelper.fromNbt(InkStorageComponent.CODEC, nbt.get("ink_storage")).ifPresent(storage ->
				this.inkStorage = new IndividualCappedInkStorage(storage.maxPerColor(), storage.storedEnergy()));
		if (nbt.contains("Looper", Tag.TAG_COMPOUND)) {
			this.tickLooper = TickLooper.fromNbt(nbt.getCompound("Looper"));
		}
		
		this.tank.readFromNBT(registryLookup, nbt);
		this.canWork = nbt.getBoolean("CanWork");
		this.ownerUUID = PlayerOwnedWithName.readOwnerUUID(nbt);
		this.currentAdditive = CrystallarieumAdditive.EMPTY;
		this.currentRecipe = MultiblockCrafter.getRecipeHolderFromNbt(level, nbt, CrystallarieumRecipe.class);
		this.currentGrowthStageTicks = nbt.getInt("CurrentGrowthStageDuration");
		if (this.currentRecipe != null) {
			this.currentAdditive = this.currentRecipe.value().getAdditive(getItem(ADDITIVE_SLOT_ID));
		}
	}
	
	@Override
	public void saveAdditional(CompoundTag nbt, HolderLookup.Provider registryLookup) {
		super.saveAdditional(nbt, registryLookup);
		
		CodecHelper.writeNbt(nbt, "ink_storage", InkStorageComponent.CODEC, new InkStorageComponent(this.inkStorage));
		nbt.put("Looper", this.tickLooper.toNbt());
		
		this.tank.writeToNBT(registryLookup, nbt);
		nbt.putBoolean("CanWork", this.canWork);
		nbt.putInt("CurrentGrowthStageDuration", this.currentGrowthStageTicks);
		PlayerOwned.writeOwnerUUID(nbt, this.ownerUUID);
		if (this.currentRecipe != null) {
			nbt.putString("CurrentRecipe", this.currentRecipe.id().toString());
		}
	}
	
	@Override
	public @Nullable UUID getOwnerUUID() {
		return this.ownerUUID;
	}
	
	@Override
	public void setOwner(Player playerEntity) {
		this.ownerUUID = playerEntity.getUUID();
		setChanged();
	}
	
	/**
	 * Searches recipes for a valid one using inkAmount and plants the first block of that recipe on top
	 *
	 * @param stack stack that is tried to plant on top, if a valid recipe
	 */
	public void acceptStack(ItemStack stack, boolean creative, @Nullable UUID player) {
		boolean changed = false;
		
		if (level == null) return;
		
		if (level.getBlockState(worldPosition.above()).isAir()) {
			var recipe = level.getRecipeManager().getRecipeFor(SpectrumRecipeTypes.CRYSTALLARIEUM, new CrystallarieumRecipe.CrystallarieumRecipeInput(stack, getFluidTank().getFluid()), level);
			if (recipe.isPresent()) {
				if (!creative) {
					stack.shrink(1);
				}
				BlockState placedState = recipe.get().value().getGrowthStages().getFirst();
				level.setBlockAndUpdate(worldPosition.above(), placedState);
				onTopBlockChange(placedState, recipe.get());
				changed = true;
			}
		} else if (this.currentRecipe != null) {
			ItemStack currentCatalystStack = getItem(ADDITIVE_SLOT_ID);
			if (currentCatalystStack.isEmpty()) {
				CrystallarieumAdditive catalyst = this.currentRecipe.value().getAdditive(stack);
				if (catalyst != CrystallarieumAdditive.EMPTY) {
					setItem(ADDITIVE_SLOT_ID, stack.copy());
					if (!creative) {
						stack.setCount(0);
					}
					this.currentAdditive = catalyst;
					changed = true;
				}
			} else if (ItemStack.isSameItemSameComponents(currentCatalystStack, stack)) {
				InventoryHelper.combineStacks(currentCatalystStack, stack);
				changed = true;
			}
		}
		
		if (changed) {
			level.playSound(null, worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.8F, 0.8F + level.getRandom().nextFloat() * 0.6F);
			if (player != null) {
				this.ownerUUID = player;
			}
			inventoryChanged();
		}
	}
	
	public FluidTank getFluidTank() {
		return tank;
	}
	
	/**
	 * Triggered when the block on top of the crystallarieum has changed
	 * Sets the new recipe matching that block state
	 *
	 * @param newState the new block state on top
	 * @param recipe   optionally the matching CrystallarieumRecipe. If null is passed it will be calculated
	 */
	public void onTopBlockChange(BlockState newState, @Nullable RecipeHolder<CrystallarieumRecipe> recipe) {
		if (level == null) return;
		if (newState.isAir()) { // fast fail
			this.currentRecipe = null;
			this.canWork = false;
			setChanged();
			updateInClientWorld();
		} else {
			this.currentRecipe = recipe == null ? CrystallarieumRecipe.getRecipeForState(level, newState, getFluidTank().getFluid()) : recipe;
			if (this.currentRecipe != null) {
				ItemStack catalystStack = getItem(ADDITIVE_SLOT_ID);
				if (!catalystStack.isEmpty()) {
					this.currentAdditive = this.currentRecipe.value().getAdditive(catalystStack);
					if (this.currentAdditive == CrystallarieumAdditive.EMPTY) {
						ItemEntity itemEntity = new ItemEntity(level, this.getBlockPos().getX() + 0.5, this.getBlockPos().getY() + 1, this.getBlockPos().getZ() + 0.5, catalystStack);
						this.setItem(ADDITIVE_SLOT_ID, ItemStack.EMPTY);
						level.addFreshEntity(itemEntity);
					}
				}
			}
			
			inventoryChanged();
		}
	}
	
	@Override
	public IndividualCappedInkStorage getInkStorage() {
		return this.inkStorage;
	}
	
	@Override
	public void setInkDirty() {
		setChanged();
		this.inkDirty = true;
	}
	
	@Override
	public void setChanged() {
		super.setChanged();
		this.canWork = true;
		updateInClientWorld();
	}
	
	@Override
	public boolean getInkDirty() {
		return this.inkDirty;
	}
	
	@Override
	public boolean canPlaceItem(int slot, ItemStack stack) {
		if (this.currentRecipe != null) {
			return this.currentRecipe.value().getAdditive(stack) != CrystallarieumAdditive.EMPTY;
		}
		return false;
	}
	
	static {
		var builder = new FlowAnimator.Builder<>(CrystallarieumBlockEntity.class);
		
		builder.stateInfo(FlowStates.INACTIVE, 30);
		builder.stateInfo(FlowStates.ACTIVE, 15);
		builder.stateInfo(FlowStates.IDLE, 13);
		
		builder.handle("alpha", FlowHandlers.FLOAT)
				.initial(0.1F)
				.forStates(0.1F, FlowStates.INACTIVE)
				.forStates(0.4F, FlowStates.IDLE)
				.forStates(0.8F, FlowStates.ACTIVE)
				.push();
		
		builder.handle("speed", FlowHandlers.FLOAT)
				.initial(0F)
				.forStates(-0.5F, FlowStates.INACTIVE)
				.forStates(1F, FlowStates.IDLE)
				.forStates(2.5F, FlowStates.ACTIVE)
				.push();
		
		builder.handle("bounce", FlowHandlers.FLOAT)
				.initial(0F)
				.forStates(2F, FlowStates.INACTIVE)
				.forStates(1F, FlowStates.IDLE)
				.forStates(4F, FlowStates.ACTIVE)
				.push();
		
		FACTORY = builder.build();
	}
	
	@Override
	public void onFluidContentsChanged() {
		this.inventoryChanged();
	}
	
	@Override
	public List<Component> getPaintbrushHoverInfo(boolean includeDebugInfo) {
		if(currentRecipe == null) {
			return List.of(Component.translatable("spectrum.hover.no_valid_recipe"));
		}
		if(currentAdditive == CrystallarieumAdditive.EMPTY && !currentRecipe.value().growsWithoutAdditive()) {
			return List.of(Component.translatable("spectrum.hover.missing_additive"));
		}
		if(!canWork) {
			return List.of(Component.translatable("spectrum.hover.missing_something" , currentRecipe.value().getInkColor().getColoredInkName()));
		}
		return List.of(
			Component.translatable("spectrum.hover.progress_percent", Support.getSensiblePercentString(this.currentGrowthStageTicks, currentRecipe.value().getSecondsPerGrowthStage() * SECOND))
		);
	}
	
}
