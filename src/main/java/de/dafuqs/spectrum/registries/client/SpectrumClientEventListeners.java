package de.dafuqs.spectrum.registries.client;

import com.mojang.blaze3d.shaders.*;
import com.mojang.blaze3d.vertex.*;
import com.mojang.datafixers.util.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.block.*;
import de.dafuqs.spectrum.api.ink.*;
import de.dafuqs.spectrum.api.ink.capability.*;
import de.dafuqs.spectrum.api.interaction.*;
import de.dafuqs.spectrum.attachment_types.*;
import de.dafuqs.spectrum.blocks.mob_head.client.*;
import de.dafuqs.spectrum.blocks.bottomless_bundle.*;
import de.dafuqs.spectrum.blocks.conditional.*;
import de.dafuqs.spectrum.blocks.conditional.amaranth.*;
import de.dafuqs.spectrum.blocks.conditional.blood_orchid.*;
import de.dafuqs.spectrum.blocks.conditional.colored_tree.*;
import de.dafuqs.spectrum.blocks.conditional.resonant_lily.*;
import de.dafuqs.spectrum.blocks.pastel_network.*;
import de.dafuqs.spectrum.blocks.pastel_network.nodes.*;
import de.dafuqs.spectrum.config.*;
import de.dafuqs.spectrum.data_loaders.client.*;
import de.dafuqs.spectrum.dimensions.client.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.items.magic_items.*;
import de.dafuqs.spectrum.items.tooltip.*;
import de.dafuqs.spectrum.mixin.accessors.*;
import de.dafuqs.spectrum.particle.render.*;
import de.dafuqs.spectrum.progression.*;
import de.dafuqs.spectrum.registries.*;
import de.dafuqs.spectrum.render.*;
import de.dafuqs.spectrum.render.armor.*;
import de.dafuqs.spectrum.render.biome_rendering.*;
import de.dafuqs.spectrum.sound.*;
import it.unimi.dsi.fastutil.objects.*;
import net.minecraft.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.multiplayer.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.blockentity.*;
import net.minecraft.client.resources.model.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.core.particles.*;
import net.minecraft.core.registries.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.server.packs.resources.*;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;
import net.neoforged.api.distmarker.*;
import net.neoforged.bus.api.*;
import net.neoforged.fml.common.*;
import net.neoforged.fml.event.lifecycle.*;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.*;
import net.neoforged.neoforge.event.entity.player.*;
import org.jspecify.annotations.*;
import oshi.util.tuples.*;

import java.util.*;

@EventBusSubscriber(modid = SpectrumCommon.MOD_ID, value = Dist.CLIENT)
public class SpectrumClientEventListeners {
	private static final int MAX_OUTLINE_BLOCKS = 128;
	
	private static int lookingAtUniverseSpyholeTicks = 0;
	private static @Nullable BlockHitResult lookingAtUniverseSpyholeHitResult = null;
	private static boolean lookingAtUniverseSpyholeInitialEffectPlayed = false;
	
	public static void register(IEventBus modBus) {
		modBus.addListener(SpectrumClientEventListeners::registerRevelationAwareRenderLayers);
	}
	
	/**
	 * Since Vanilla does not have their own block model layers specified in their jsons,
	 * we can't rely on the entries in SpectrumRenderTypeMappings and the datagen utilizing it
	 * in 1.21.1 yet.
	 * TODO: remove in MC 26.1+
	 */
	private static void registerRevelationAwareRenderLayers(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			for (ColoredSaplingBlock sapling : ColoredSaplingBlock.all()) {
				ItemBlockRenderTypes.setRenderLayer(sapling, RenderType.cutout());
				ItemBlockRenderTypes.setRenderLayer(PottedColoredSaplingBlock.byColor(sapling.getColor()), RenderType.cutout());
			}
			ColoredLeavesBlock.all().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block, RenderType.cutoutMipped()));
			ColoredShortGrassBlock.all().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block, RenderType.cutout()));
			ColoredTallGrassBlock.all().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block, RenderType.cutout()));
			ColoredGrassBlock.all().forEach(block -> ItemBlockRenderTypes.setRenderLayer(block, RenderType.cutoutMipped()));

			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.QUITOXIC_REEDS.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.MERMAIDS_BRUSH.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.AMARANTH.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.AMARANTH_BUSHEL.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.POTTED_AMARANTH_BUSHEL.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.RESONANT_LILY.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.POTTED_RESONANT_LILY.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.BLOOD_ORCHID.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(SpectrumBlocks.POTTED_BLOOD_ORCHID.get(), RenderType.cutout());
		});
	}
	
	@SubscribeEvent
	public static void registerAdditional(ModelEvent.RegisterAdditional event) {
		event.register(PastelNodeBlockEntityRenderer.CRYSTAL_CONNECTION);
		event.register(PastelNodeBlockEntityRenderer.CRYSTAL_PROVIDER);
		event.register(PastelNodeBlockEntityRenderer.CRYSTAL_SENDER);
		event.register(PastelNodeBlockEntityRenderer.CRYSTAL_STORAGE);
		event.register(PastelNodeBlockEntityRenderer.CRYSTAL_GATHER);
		
		event.register(ModelResourceLocation.standalone(PastelNodeBases.BASE_LOCATION));
		event.register(ModelResourceLocation.standalone(PastelNodeBases.FLUID_LOCATION));
		event.register(ModelResourceLocation.standalone(PastelNodeBases.INK_LOCATION));
		event.register(ModelResourceLocation.standalone(PastelNodeBases.OMNI_LOCATION));
		event.register(ModelResourceLocation.standalone(SpectrumCommon.locate("technical/pastel_ink_base")));
		event.register(ModelResourceLocation.standalone(SpectrumCommon.locate("technical/pastel_fluid_base")));
		event.register(ModelResourceLocation.standalone(SpectrumCommon.locate("technical/pastel_omni_base")));
	}
	
	@SubscribeEvent
	public static void register(RegisterClientExtensionsEvent event) {
		event.registerItem(new IClientItemExtensions() {
			private final Map<EquipmentSlot, HumanoidModel<LivingEntity>> MODELS = new Object2ObjectArrayMap<>();
			
			@Override
			public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
				return MODELS.computeIfAbsent(equipmentSlot, this::provideArmorModelForSlot);
			}
			
			private HumanoidModel<LivingEntity> provideArmorModelForSlot(EquipmentSlot slot) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(SpectrumModelLayerLocations.BEDROCK_LAYER);
				return new BedrockArmorModel(root, slot);
			}
		}, SpectrumItems.BEDROCK_HELMET, SpectrumItems.BEDROCK_CHESTPLATE, SpectrumItems.BEDROCK_LEGGINGS, SpectrumItems.BEDROCK_BOOTS);
		
		event.registerItem(new IClientItemExtensions() {
			@Override
			public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) {
				return HumanoidModel.ArmPose.CROSSBOW_HOLD;
			}
		}, SpectrumItems.NECTAR_LANCE);
	}
	
	@SubscribeEvent
	private static void registerClientTooltipComponentFactoriesEvent(RegisterClientTooltipComponentFactoriesEvent event) {
		event.register(CraftingTabletTooltipData.class, CraftingTabletTooltipComponent::new);
		event.register(BottomlessBundleTooltipData.class, BottomlessBundleTooltipComponent::new);
	}

	@SubscribeEvent
	private static void registerItemDecorations(RegisterItemDecorationsEvent event) {
		event.register(SpectrumBlocks.BOTTOMLESS_BUNDLE, (guiGraphics, font, stack, x, y) -> {
			BottomlessComponent component = stack.get(SpectrumDataComponentTypes.BOTTOMLESS_STACK);
			if (component == null || component.handler().isEmpty()) {
				return false;
			}
			renderItemDecoration(guiGraphics, component.handler().variant(), x + 8, y);
			return false;
		});
		event.register(SpectrumItems.OMNI_ACCELERATOR, (guiGraphics, font, stack, x, y) -> {
			var contents = stack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
			if (contents.isEmpty()) {
				return false;
			}
			renderItemDecoration(guiGraphics, contents.getItemUnsafe(0), x + 8, y);
			return false;
		});
		event.register(SpectrumItems.ARCHITECTS_STAFF, SpectrumClientEventListeners::renderConstructorsStaffDecoration);
		event.register(SpectrumItems.CONSTRUCTORS_STAFF, SpectrumClientEventListeners::renderConstructorsStaffDecoration);
	}

	private static boolean renderConstructorsStaffDecoration(GuiGraphics guiGraphics, Font font, ItemStack stack, int x, int y) {
		ConstructorsStaffItem.BlockSelectionMode selectionMode = ConstructorsStaffItem.getBlockSelectionMode(stack);
		if (selectionMode == ConstructorsStaffItem.BlockSelectionMode.SELECTED_BLOCK) {
			ConstructorsStaffItem.getBlockToDisplay(stack, null, null)
					.filter(block -> block.asItem() != Items.AIR)
					.ifPresent(block -> renderItemDecoration(guiGraphics, block.asItem().getDefaultInstance(), x + 8, y + 8));
		} else if (selectionMode == ConstructorsStaffItem.BlockSelectionMode.RANDOM_HOTBAR) {
			renderItemDecoration(guiGraphics, Items.DISPENSER.getDefaultInstance(), x + 8, y + 8);
		} else if (selectionMode == ConstructorsStaffItem.BlockSelectionMode.CLICKED_BLOCK) {
			renderItemDecoration(guiGraphics, Items.TARGET.getDefaultInstance(), x + 8, y + 8);
		}
		return false;
	}

	private static void renderItemDecoration(GuiGraphics guiGraphics, ItemStack stack, int x, int y) {
		guiGraphics.pose().pushPose();
		try {
			guiGraphics.pose().translate(x, y, 0);
			guiGraphics.pose().scale(0.5F, 0.5F, 1.0F);
			guiGraphics.renderItem(stack, 0, 0);
		} finally {
			guiGraphics.pose().popPose();
		}
	}
	
	@SubscribeEvent
	private static void registerRenderBlockScreenEffectEvent(RenderBlockScreenEffectEvent event) {
		if(event.getOverlayType() == RenderBlockScreenEffectEvent.OverlayType.FIRE && PrimordialFireAttachmentType.isOnPrimordialFire(event.getPlayer())) {
			event.setCanceled(true);
		}
	}
	
	@SubscribeEvent
	private static void registerDimensionSpecialEffectsEvent(RegisterDimensionSpecialEffectsEvent event) {
		event.register(SpectrumDimensionKeys.DEEPER_DOWN_SPECIAL_EFFECTS_ID, new DeeperDownDimensionSpecialEffects());
	}
	
	@SubscribeEvent
	private static void renderFog(ViewportEvent.RenderFog event) {
		EnvironmentalRendering.RenderState state = EnvironmentalRendering.getRenderState();
		if (state.active()) {
			if (state.ultradark()) {
				event.setFogShape(FogShape.SPHERE);
			}
			EnvironmentalData currentEnvironmentalData = EnvironmentalRendering.getCurrentEnvironmentalData();
			event.setNearPlaneDistance(event.getNearPlaneDistance() * currentEnvironmentalData.nearFogDistanceMultiplier());
			event.setFarPlaneDistance(event.getFarPlaneDistance() * currentEnvironmentalData.farFogDistanceMultiplier());
			
			event.setCanceled(true);
		}
	}
	
	@SubscribeEvent
	private static void computeFogColor(ViewportEvent.ComputeFogColor event) {
		if (!EnvironmentalRendering.getRenderState().active()) {
			return;
		}
		
		EnvironmentalData environmentalData = EnvironmentalRendering.getCurrentEnvironmentalData();
		if (environmentalData != EnvironmentalData.NOOP) {
			EnvironmentalRendering.applyColor(event, environmentalData);
		}
	}
	
	@SubscribeEvent
	private static void onDrawTooltips(RenderTooltipEvent.GatherComponents event) {
		ItemStack stack = event.getItemStack();
		
		if (stack.has(DataComponents.FOOD)) {
			if (BuiltInRegistries.ITEM.getKey(stack.getItem()).getNamespace().equals(SpectrumCommon.MOD_ID)) {
				TooltipHelper.addFoodComponentEffectTooltip(Minecraft.getInstance(), stack, event.getTooltipElements(), Item.TooltipContext.EMPTY.tickRate());
			}
		}
		if (stack.is(SpectrumItemTags.COMING_SOON_TOOLTIP)) {
			event.getTooltipElements().add(Either.left(Component.translatable("spectrum.tooltip.coming_soon").withStyle(ChatFormatting.RED)));
		}
	}
	
	@SubscribeEvent
	private static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
		Pastel.clearClientInstance();
		UnlockToastManager.clear();
	}
	
	@SubscribeEvent
	private static void afterClientTick(ClientTickEvent.Post event) {
		HudRenderers.hoveredCapability = null;
		HudRenderers.paintbrushHoverInfo = null;
		
		Minecraft client = Minecraft.getInstance();
		ClientLevel world = client.level;
		Entity cameraEntity = client.getCameraEntity();
		if (world == null || cameraEntity == null) {
			BiomeAttenuatingSoundInstance.clear();
			BlockAuraSoundInstance.clear();
			return;
		}
		
		if (SpectrumConfig.CONFIG.PostProcessShaders.get()) {
			SpectrumShaders.updateShaders(client, world);
		} else {
			SpectrumShaders.disableShaders();
		}
		
		if(Minecraft.getInstance().isPaused()) {
			return;
		}
		
		Holder<Biome> biome = world.getBiome(client.getCameraEntity().blockPosition());
		HowlingSpireEffects.clientTick(world, cameraEntity, biome);
		EnvironmentalRendering.tick(cameraEntity);
		
		// Looking at a Universe Spyhole
		if (lookingAtUniverseSpyholeTicks > 0 && lookingAtUniverseSpyholeHitResult != null) {
			playLookingAtUniverseSpyholeParticles(cameraEntity, world);
		}
	}
	
	private static void playLookingAtUniverseSpyholeParticles(Entity cameraEntity, ClientLevel world) {
		int particleCountPerSide;
		ParticleOptions particleType = ParticleTypes.PORTAL;
		if (!lookingAtUniverseSpyholeInitialEffectPlayed) {
			particleType = ParticleTypes.REVERSE_PORTAL;
			cameraEntity.playSound(SpectrumSoundEvents.SOFT_HUM, 1.0F, 1.0F);
			particleCountPerSide = 20;
			lookingAtUniverseSpyholeInitialEffectPlayed = true;
		} else {
			particleCountPerSide = Math.max(1, 10 - lookingAtUniverseSpyholeTicks);
		}
		
		BlockPos pos = lookingAtUniverseSpyholeHitResult.getBlockPos();
		RandomSource random = world.getRandom();
		for (int i = 0; i < particleCountPerSide; i++) {
			for (Direction direction : Direction.values()) {
				BlockPos blockPos = pos.relative(direction);
				BlockState blockState = world.getBlockState(blockPos);
				if (!blockState.isFaceSturdy(world, blockPos, direction.getOpposite())) {
					double d = direction.getStepX() == 0 ? random.nextDouble() : 0.5 + direction.getStepX() * 0.6;
					double e = direction.getStepY() == 0 ? random.nextDouble() : 0.5 + direction.getStepY() * 0.6;
					double f = direction.getStepZ() == 0 ? random.nextDouble() : 0.5 + direction.getStepZ() * 0.6;
					world.addParticle(particleType, pos.getX() + d, pos.getY() + e, pos.getZ() + f, 0.0, 0.0, 0.0);
				}
			}
		}
	}
	
	@SubscribeEvent
	private static void onWorldRenderStart(RenderLevelStageEvent event) {
		RenderLevelStageEvent.Stage stage = event.getStage();
		
		if (stage == RenderLevelStageEvent.Stage.AFTER_SKY) {
			HudRenderers.clearItemStackOverlay();
			
			Minecraft client = Minecraft.getInstance();
			if (client.player != null) {
				
				boolean lookingAtUniverseSpyhole = (client.hitResult instanceof BlockHitResult blockHitResult) &&
						client.player.level().getBlockState(blockHitResult.getBlockPos()).getBlock() == SpectrumBlocks.UNIVERSE_SPYHOLE.get();
				
				if (lookingAtUniverseSpyhole) {
					lookingAtUniverseSpyholeTicks++;
					lookingAtUniverseSpyholeHitResult = (BlockHitResult) client.hitResult;
				} else {
					lookingAtUniverseSpyholeTicks = 0;
					lookingAtUniverseSpyholeHitResult = null;
					lookingAtUniverseSpyholeInitialEffectPlayed = false;
				}
				
				boolean newSmartCull = !lookingAtUniverseSpyhole;
				if (client.smartCull != newSmartCull) {
					client.smartCull = newSmartCull;
					if (!newSmartCull) {
						client.levelRenderer.needsUpdate(); // we need to draw caves etc...
					}
				}
			}
			return;
		}
		
		Minecraft minecraft = Minecraft.getInstance();
		MultiBufferSource.BufferSource bufferSource = minecraft.renderBuffers().bufferSource();
		
		if (stage == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
			((ExtendedParticleManager) minecraft.particleEngine).renderAfterEntities(event.getPoseStack(), bufferSource, event.getCamera(), event.getPartialTick().getGameTimeDeltaTicks());
		} else if (stage == RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) {
			renderAirPlacementOutline(event, minecraft, bufferSource);

			Entity focusedEntity = event.getCamera().getEntity();
			
			if (focusedEntity instanceof LivingEntity livingEntity) {
				boolean paintbrushInHand = livingEntity.getMainHandItem().getItem() instanceof PaintbrushItem;
				Pastel.getClientInstance().renderLines(minecraft.level, event.getPoseStack(), bufferSource, event.getCamera(), livingEntity, paintbrushInHand);
			}

			if (minecraft.level != null && focusedEntity instanceof Player player && (player.isCreative() | player.isSpectator()) && player.getItemInHand(InteractionHand.MAIN_HAND).is(SpectrumItems.PAINTBRUSH)) {
				StructureDebugRenderer.render(minecraft.level, event.getPoseStack(), bufferSource, event.getCamera());
			}
		}
	}

	private static void renderAirPlacementOutline(RenderLevelStageEvent event, Minecraft client, MultiBufferSource consumers) {
		Player player = client.player;
		ClientLevel world = client.level;
		if (player == null || world == null) {
			return;
		}

		for (ItemStack handStack : player.getHandSlots()) {
			if (!(handStack.getItem() instanceof ConstructorsStaffItem)
					|| ConstructorsStaffItem.getBuildingMode(handStack) != ConstructorsStaffItem.BuildingMode.AIR_BLOCK_PLACING) {
				continue;
			}

			BlockPos targetPosition = BlockPos.containing(player.getEyePosition().add(player.getLookAngle().scale(4)));
			if (!world.getWorldBorder().isWithinBounds(targetPosition)
					|| targetPosition.getY() < world.getMinBuildHeight() || targetPosition.getY() >= world.getMaxBuildHeight()) {
				return;
			}

			Camera camera = event.getCamera();
			Vec3 cameraPosition = camera.getPosition();
			VertexConsumer linesBuffer = consumers.getBuffer(RenderType.lines());
			WorldRendererAccessor.invokeRenderShape(event.getPoseStack(), linesBuffer, Shapes.block(),
					targetPosition.getX() - cameraPosition.x, targetPosition.getY() - cameraPosition.y, targetPosition.getZ() - cameraPosition.z,
					0.0F, 0.0F, 0.0F, 0.4F);
			return;
		}
	}
	
	@SubscribeEvent
	private static void onReloadClientResources(RegisterClientReloadListenersEvent event) {
		event.registerReloadListener(ParticleSpawnerParticlesDataLoader.INSTANCE);
		event.registerReloadListener(BiomeRenderingDataLoader.INSTANCE);
		event.registerReloadListener(new ResourceManagerReloadListener() {
			@Override
			public void onResourceManagerReload(ResourceManager resourceManager) {
				BiomeAttenuatingSoundInstance.clear();
			}
			
			@Override
			public String getName() {
				return SpectrumCommon.MOD_ID + ":cache_clearer_client";
			}
		});
	}
	
	@SubscribeEvent
	private static void onRenderBlockOutlines(RenderHighlightEvent.Block event) {
		Minecraft client = Minecraft.getInstance();
		if (client.player == null) {
			return;
		}
		BlockHitResult target = event.getTarget();
		Camera camera = event.getCamera();
		
		for (ItemStack handStack : client.player.getHandSlots()) {
			switch (handStack.getItem()) {
				case PaintbrushItem ignored:
					InkCapability inkCapability = client.level.getCapability(InkCapabilities.BLOCK, target.getBlockPos());
					if (inkCapability != null) {
						HudRenderers.hoveredCapability = inkCapability;
					}
					if (client.level.getBlockEntity(target.getBlockPos()) instanceof PaintbrushHoverInfo paintbrushHoverInfo) {
						HudRenderers.paintbrushHoverInfo = paintbrushHoverInfo;
					}
					return;
				case ConstructorsStaffItem ignored:
					event.setCanceled(renderPlacementStaffOutline(client, event.getPoseStack(), camera, camera.getPosition().x, camera.getPosition().y, camera.getPosition().z, event.getMultiBufferSource(), handStack, target));
					return;
				default:
					break;
			}
		}
	}
	
	private static boolean renderPlacementStaffOutline(Minecraft client, PoseStack matrices, Camera camera, double d, double e, double f, MultiBufferSource consumers, ItemStack staffStack, BlockHitResult hitResult) {
		ClientLevel world = client.level;
		Player player = client.player;
		if (player == null || world == null) return false;
		
		BlockPos lookingAtPos = hitResult.getBlockPos();
		BlockState lookingAtState = world.getBlockState(lookingAtPos);
		
		if (staffStack.getItem() instanceof ConstructorsStaffItem staff && (player.isCreative() || staff.canInteractWith(lookingAtState, world, lookingAtPos, player))) {
			Block lookingAtBlock = lookingAtState.getBlock();
			ConstructorsStaffItem.BuildingMode buildingMode = ConstructorsStaffItem.getBuildingMode(staffStack);
			if (buildingMode.isBlockExchanging()) {
				return renderBlockExchangeOutline(client, matrices, camera, d, e, f, consumers, staffStack, staff, hitResult, buildingMode);
			}
			if (!buildingMode.isFaceExtension() && !buildingMode.isLineCreation()) {
				return false;
			}
			ConstructorsStaffItem.BlockSelectionMode selectionMode = ConstructorsStaffItem.getBlockSelectionMode(staffStack);
			Optional<Block> blockToDisplay = ConstructorsStaffItem.getBlockToDisplay(staffStack, player, lookingAtBlock);
			Item item = blockToDisplay.map(Block::asItem).orElse(Items.AIR);
			int itemCountInInventory = Integer.MAX_VALUE;
			long inkLimit = Long.MAX_VALUE;
			if (selectionMode == ConstructorsStaffItem.BlockSelectionMode.RANDOM_HOTBAR) {
				itemCountInInventory = blockToDisplay.isEmpty() || !player.isCreative() ? ConstructorsStaffItem.getHotbarBlockCount(player) : Integer.MAX_VALUE;
			} else if (selectionMode == ConstructorsStaffItem.BlockSelectionMode.SELECTED_BLOCK) {
				if (blockToDisplay.isPresent()) {
					if (!player.isCreative()) {
						itemCountInInventory = ConstructorsStaffItem.countExactBlockItems(player, blockToDisplay.get(), Integer.MAX_VALUE).getC();
					}
				} else {
					itemCountInInventory = 0;
				}
			} else if (selectionMode == ConstructorsStaffItem.BlockSelectionMode.CLICKED_BLOCK && !player.isCreative()) {
				itemCountInInventory = BuildingHelper.getBuildingItemCountInInventoryIncludingSimilars(player, lookingAtBlock, Integer.MAX_VALUE).getC();
			}
			int inkCost = staff.getInkCost();
			if (!player.isCreative() && inkCost > 0) {
				inkLimit = InkPowered.getAvailableInk(player, ConstructorsStaffItem.USED_COLOR) / inkCost;
			}

			if (item != Items.AIR) {
				if (itemCountInInventory == 0) {
					HudRenderers.setItemStackToRender(new ItemStack(item), 0, false);
				} else if (inkLimit == 0) {
					HudRenderers.setItemStackToRender(new ItemStack(item), 1, true);
				} else {
					long usableCount = Math.min(itemCountInInventory, inkLimit);
					int maxRange = staff.getRange();
					int range = (int) Math.min(maxRange, player.isCreative() ? maxRange : usableCount);
					List<BlockPos> positions = buildingMode.isLineCreation()
							? ConstructorsStaffItem.getLineCreationPositions(staffStack, lookingAtPos, hitResult.getDirection(), player.position(), usableCount, maxRange)
							: BuildingHelper.calculateBuildingStaffSelection(world, lookingAtPos, hitResult.getDirection(), usableCount, range,
							buildingMode == ConstructorsStaffItem.BuildingMode.FACE_EXTENSION_MATCHING_BLOCKS,
							buildingMode == ConstructorsStaffItem.BuildingMode.FACE_EXTENSION_MATCHING_STATES);
					if (!positions.isEmpty()) {
						renderMultiBlockOutline(matrices, camera, d, e, f, consumers, positions, world, lookingAtPos, item, true);
						return true;
					}
				}
			}
		}
		
		return false;
	}

	private static boolean renderBlockExchangeOutline(Minecraft client, PoseStack matrices, Camera camera, double d, double e, double f, MultiBufferSource consumers, ItemStack staffStack, ConstructorsStaffItem staff, BlockHitResult hitResult, ConstructorsStaffItem.BuildingMode buildingMode) {
		ClientLevel world = client.level;
		Player player = client.player;
		BlockPos lookingAtPos = hitResult.getBlockPos();
		Block lookingAtBlock = world.getBlockState(lookingAtPos).getBlock();
		ConstructorsStaffItem.BlockSelectionMode selectionMode = ConstructorsStaffItem.getBlockSelectionMode(staffStack);
		Optional<Block> exchangeBlock = ConstructorsStaffItem.getBlockToDisplay(staffStack, player, lookingAtBlock);
		if (player == null || exchangeBlock.isEmpty()
				|| (exchangeBlock.get() == lookingAtBlock && buildingMode != ConstructorsStaffItem.BuildingMode.BLOCK_EXCHANGING_VOLUMETRIC)) {
			return false;
		}

		Item exchangeBlockItem = exchangeBlock.get().asItem();
		if (exchangeBlockItem == Items.AIR) {
			return false;
		}

		int itemCountInInventory = Integer.MAX_VALUE;
		long inkLimit = Integer.MAX_VALUE;
		if (!player.isCreative()) {
			if (selectionMode == ConstructorsStaffItem.BlockSelectionMode.RANDOM_HOTBAR) {
				itemCountInInventory = ConstructorsStaffItem.getHotbarBlockCount(player);
			} else {
				Inventory playerInventory = player.getInventory();
				itemCountInInventory = playerInventory.countItem(exchangeBlockItem);
				for (int i = 0; i < playerInventory.getContainerSize(); i++) {
					ItemStack currentStack = playerInventory.getItem(i);
					ItemProvider itemProvider = ItemProviderRegistry.getProvider(currentStack);
					if (itemProvider != null) {
						itemCountInInventory += itemProvider.getItemCount(player, currentStack, exchangeBlockItem);
					}
				}
			}
			int inkCost = staff.getInkCost();
			if (inkCost > 0) {
				inkLimit = InkPowered.getAvailableInk(player, ConstructorsStaffItem.USED_COLOR) / inkCost;
			}
		}

		if (itemCountInInventory == 0) {
			HudRenderers.setItemStackToRender(new ItemStack(exchangeBlockItem), 0, false);
			return false;
		}
		if (inkLimit == 0) {
			HudRenderers.setItemStackToRender(new ItemStack(exchangeBlockItem), 1, true);
			return false;
		}

		long usableCount = Math.min(itemCountInInventory, inkLimit);
		if (player.isShiftKeyDown()) {
			usableCount = Math.min(usableCount, 1);
		}
		List<BlockPos> positions = ConstructorsStaffItem.getTargetPositions(world, lookingAtPos, usableCount, staff.getRange(), buildingMode);
		if (!positions.isEmpty()) {
			renderMultiBlockOutline(matrices, camera, d, e, f, consumers, positions, world, lookingAtPos, exchangeBlockItem, false);
			return true;
		}
		return false;
	}
	
	private static void renderMultiBlockOutline(PoseStack matrices, Camera camera, double d, double e, double f, MultiBufferSource consumers, List<BlockPos> positions, ClientLevel world, BlockPos lookingAtPos, Item item, boolean forceFullShapes) {
		List<BlockPos> outlinePositions = positions;
		if (positions.size() > MAX_OUTLINE_BLOCKS) {
			outlinePositions = positions.stream()
					.sorted(Comparator.comparingDouble(position -> position.distSqr(lookingAtPos)))
					.limit(MAX_OUTLINE_BLOCKS)
					.toList();
		}

		VoxelShape shape = Shapes.empty();
		for (BlockPos position : outlinePositions) {
			if (world.getWorldBorder().isWithinBounds(position)) {
				BlockPos offset = lookingAtPos.subtract(position);
				VoxelShape blockShape = forceFullShapes
						? Shapes.block()
						: world.getBlockState(position).getShape(world, position, CollisionContext.of(camera.getEntity()));
				VoxelShape positionedShape = blockShape.move(-offset.getX(), -offset.getY(), -offset.getZ());
				shape = forceFullShapes
						? Shapes.joinUnoptimized(shape, positionedShape, BooleanOp.OR)
						: Shapes.or(shape, positionedShape);
			}
		}
		if (forceFullShapes) {
			shape = shape.optimize();
		}
		
		HudRenderers.setItemStackToRender(new ItemStack(item), positions.size(), false);
		VertexConsumer linesBuffer = consumers.getBuffer(RenderType.lines());
		WorldRendererAccessor.invokeRenderShape(matrices, linesBuffer, shape, (double) lookingAtPos.getX() - d, (double) lookingAtPos.getY() - e, (double) lookingAtPos.getZ() - f, 0.0F, 0.0F, 0.0F, 0.4F);
	}
	
	/**
	 * SpectrumSkullBlockEntityRenderer (for rendering skull blocks in-world) handles multiple layers of skull skins (like emissive layers for the warden)
	 * but we add it to the vanilla head renderer anyway, for when it's worn by an entity (which vanilla force-passes to SkullBlockRenderer
	 */
	@SubscribeEvent
	private static void playerHeartTypeEvent(EntityRenderersEvent.CreateSkullModels event) {
		for(Map.Entry<SkullBlock.Type, List<Tuple<SpectrumSkullModel, ResourceLocation>>> entry : SpectrumSkullBlockEntityRenderer.MODELS.entrySet()) {
			event.registerSkullModel(entry.getKey(), entry.getValue().getFirst().getA());
			SkullBlockRenderer.SKIN_BY_TYPE.put(entry.getKey(), entry.getValue().getFirst().getB());
		}
	}
	
	@SubscribeEvent
	private static void playerHeartTypeEvent(PlayerHeartTypeEvent event) {
		Player player = event.getEntity();
		if(player.hasEffect(SpectrumMobEffects.DEADLY_POISON)) {
			event.setType(Gui.HeartType.POISIONED);
		}
	}
	
}
