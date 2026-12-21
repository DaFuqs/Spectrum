package de.dafuqs.spectrum.worldgen.structures;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.*;
import net.minecraft.nbt.*;
import net.minecraft.resources.*;
import net.minecraft.util.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.chunk.*;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.heightproviders.*;
import net.minecraft.world.level.levelgen.structure.*;
import net.minecraft.world.level.levelgen.structure.pieces.*;
import net.minecraft.world.level.levelgen.structure.pools.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import net.minecraft.world.level.storage.loot.*;

import java.util.*;

/**
 * Bottom Structure:
 * - jigsaw block facing up with `target_name: spectrum:down`
 *
 * Middle Structure:
 * - jigsaw block facing down with `name: spectrum:down`
 * - jigsaw block facing up with `target_name: spectrum:down`
 *
 * Top Structure:
 * - jigsaw block facing down with `name: spectrum:down`
 *
 * top_structure_ground_level: the "ground" offset in the "top" structure. If there is just one block used as the ground, the value would be "1". More for structures generating partly into the ground
 * max_y: how high the structure can generate max
 */
public class ConservatoryEntranceStructure extends Structure {

	public static final MapCodec<ConservatoryEntranceStructure> CODEC = RecordCodecBuilder.mapCodec((instance) ->
			instance.group(ConservatoryEntranceStructure.settingsCodec(instance),
					ResourceLocation.CODEC.fieldOf("bottom").forGetter((structure) -> structure.bottomStructure),
					ResourceLocation.CODEC.fieldOf("middle").forGetter((structure) -> structure.middleStructure),
					ResourceLocation.CODEC.fieldOf("top").forGetter((structure) -> structure.topStructure),
					Codec.INT.fieldOf("top_structure_ground_level").forGetter((structure) -> structure.topStructureGroundLevel),
					MinMaxBounds.Ints.CODEC.fieldOf("required_air_corners").forGetter((structure) -> structure.requiredAirCorners),
					HeightProvider.CODEC.fieldOf("max_y").forGetter((structure) -> structure.maximumTopY)
			).apply(instance, ConservatoryEntranceStructure::new));
	
	protected final ResourceLocation bottomStructure;
	protected final ResourceLocation middleStructure;
	protected final ResourceLocation topStructure;
	protected final int topStructureGroundLevel;
	protected final MinMaxBounds.Ints requiredAirCorners;
	protected final HeightProvider maximumTopY;
	
	public ConservatoryEntranceStructure(StructureSettings config, ResourceLocation bottomStructure, ResourceLocation middleStructure, ResourceLocation topStructure, int topStructureGroundLevel, MinMaxBounds.Ints requiredAirCorners, HeightProvider maximumTopY) {
		super(config);
		this.bottomStructure = bottomStructure;
		this.middleStructure = middleStructure;
		this.topStructure = topStructure;
		this.topStructureGroundLevel = topStructureGroundLevel;
		this.requiredAirCorners = requiredAirCorners;
		this.maximumTopY = maximumTopY;
	}
	
	@Override
	public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
		WorldgenRandom chunkRandom = context.random();
		WorldGenerationContext heightContext = new WorldGenerationContext(context.chunkGenerator(), context.heightAccessor());

		int x = context.chunkPos().getMinBlockX() + chunkRandom.nextInt(16);
		int z = context.chunkPos().getMinBlockZ() + chunkRandom.nextInt(16);

		Rotation rotation = Rotation.getRandom(chunkRandom);
		StructureTemplateManager templateManager = context.structureTemplateManager();
		StructureTemplate bottomTemplate = templateManager.getOrCreate(this.bottomStructure);
		StructureTemplate middleTemplate = templateManager.getOrCreate(this.middleStructure);
		StructureTemplate topTemplate = templateManager.getOrCreate(this.topStructure);
		StructurePoolElement bottomElement = getPoolElement(this.bottomStructure);
		StructurePoolElement middleElement = getPoolElement(this.middleStructure);
		StructurePoolElement topElement = getPoolElement(this.topStructure);
		Vec3i bottomSize = bottomElement.getSize(templateManager, rotation);
		Vec3i middleSize = middleElement.getSize(templateManager, rotation);
		Vec3i topSize = topElement.getSize(templateManager, rotation);
		if (bottomSize.getY() <= 0 || middleSize.getY() <= 0 || topSize.getY() <= 0) {
			throw new IllegalStateException("ConservatoryEntrance: At least one template is empty: " + this.bottomStructure + ", " + this.middleStructure + ", " + this.topStructure);
		}
		int bottomY = context.heightAccessor().getMinBuildHeight() + 1;
		int sampledMaxTopY = this.maximumTopY.sample(chunkRandom, heightContext);
		int maxTopY = Math.min(sampledMaxTopY, context.heightAccessor().getMaxBuildHeight() - topSize.getY() - 1);
		BlockPos bottomPos = new BlockPos(x, bottomY, z);
		List<StructureTemplate.StructureBlockInfo> bottomConnectors = getStructureBlockInfos(bottomTemplate, rotation);
		List<StructureTemplate.StructureBlockInfo> middleConnectors = getStructureBlockInfos(middleTemplate, rotation);
		List<StructureTemplate.StructureBlockInfo> topConnectors = getStructureBlockInfos(topTemplate, rotation);
		Optional<JigsawJunction> bottomJunction = findJigsawLink(bottomConnectors, middleConnectors);
		Optional<JigsawJunction> middleJunction = findJigsawLink(middleConnectors, middleConnectors);
		Optional<JigsawJunction> topJunction = findJigsawLink(middleConnectors, topConnectors);
		Optional<BlockPos> firstMiddleOffset = bottomJunction.map(junction -> getDestinationOrigin(junction, bottomConnectors, middleConnectors));
		Optional<BlockPos> repeatedMiddleOffset = middleJunction.map(junction -> getDestinationOrigin(junction, middleConnectors, middleConnectors));
		Optional<BlockPos> topOffset = topJunction.map(junction -> getDestinationOrigin(junction, middleConnectors, topConnectors));
		if (topOffset.isEmpty()) {
			throw new IllegalStateException("ConservatoryEntrance: no matching connection between middle and top structures found: " + this.middleStructure + " and " + this.topStructure);
		}
		BlockPos centeredTopOffset = getCenteredOffset(bottomElement, topElement, templateManager, rotation);
		int topX = x + centeredTopOffset.getX();
		int topZ = z + centeredTopOffset.getZ();
		int minimumTopY = bottomY + bottomSize.getY() - 1;
		int alignmentY = 0;
		int middleToMiddleOffset = 0;
		if (firstMiddleOffset.isPresent() && repeatedMiddleOffset.isPresent()) {
			middleToMiddleOffset = repeatedMiddleOffset.get().getY();
			if (middleToMiddleOffset <= 0) {
				throw new IllegalStateException("ConservatoryEntrance: Middle jigsaw has invalid layout: " + this.middleStructure);
			}
			topX = x + firstMiddleOffset.get().getX() + topOffset.get().getX();
			topZ = z + firstMiddleOffset.get().getZ() + topOffset.get().getZ();
			alignmentY = bottomY + firstMiddleOffset.get().getY() + topOffset.get().getY();
			minimumTopY = Math.max(minimumTopY, alignmentY);
		} else if (!bottomConnectors.isEmpty() || !middleConnectors.isEmpty()) {
			throw new IllegalStateException("ConservatoryEntrance: jigsaw connectors do not match: " + this.bottomStructure + " and " + this.middleStructure);
		}
		BlockPos topBasePos = new BlockPos(topX, alignmentY, topZ);
		Optional<BlockPos> topPosition = findValidTopPiecePosition(context, topBasePos, minimumTopY, maxTopY, topElement, rotation, alignmentY, middleToMiddleOffset, repeatedMiddleOffset.get());
		if (topPosition.isEmpty()) {
			return Optional.empty();
		}

		BlockPos topPos = topPosition.get();
		return Optional.of(new Structure.GenerationStub(topPos, (builder) -> generatePieces(builder, context, bottomPos, topPos, bottomSize, middleSize, rotation, bottomJunction, middleJunction, topJunction, firstMiddleOffset, repeatedMiddleOffset, topOffset)));
	}

	private Optional<BlockPos> findValidTopPiecePosition(GenerationContext context, BlockPos basePos, int minY, int maxY, StructurePoolElement topElement, Rotation rotation, int alignmentY, int alignmentStep, BlockPos horizontalStep) {
		if (maxY < minY) {
			return Optional.empty();
		}

		BoundingBox topBox = topElement.getBoundingBox(context.structureTemplateManager(), basePos, rotation);
		NoiseColumn[] cornerColumns = new NoiseColumn[4];
		cornerColumns[0] = context.chunkGenerator().getBaseColumn(topBox.minX(), topBox.minZ(), context.heightAccessor(), context.randomState());
		cornerColumns[1] = context.chunkGenerator().getBaseColumn(topBox.minX(), topBox.maxZ(), context.heightAccessor(), context.randomState());
		cornerColumns[2] = context.chunkGenerator().getBaseColumn(topBox.maxX(), topBox.minZ(), context.heightAccessor(), context.randomState());
		cornerColumns[3] = context.chunkGenerator().getBaseColumn(topBox.maxX(), topBox.maxZ(), context.heightAccessor(), context.randomState());
		
		for (int y = minY; y <= maxY; y++) {
			if (alignmentStep <= 0 || Math.floorMod(y - alignmentY, alignmentStep) == 0) {
				int repeats = Math.floorDiv(y - alignmentY, alignmentStep);
				BlockPos currentTopPiecePos = new BlockPos(basePos.getX() + horizontalStep.getX() * repeats, y, basePos.getZ() + horizontalStep.getZ() * repeats);
				
				int touchingAirCount = 0;
				for (NoiseColumn column : cornerColumns) {
					if (column.getBlock(currentTopPiecePos.getY() + this.topStructureGroundLevel).isAir()) {
						touchingAirCount++;
					}
				}
				
				if (this.requiredAirCorners.matches(touchingAirCount)) {
					return Optional.of(currentTopPiecePos);
				}
			}
		}

		return Optional.empty();
	}
	
	private void generatePieces(StructurePiecesBuilder builder, Structure.GenerationContext context, BlockPos bottomPos, BlockPos topPos, Vec3i bottomSize, Vec3i middleSize, Rotation rotation, Optional<JigsawJunction> bottomJunction, Optional<JigsawJunction> middleJunction, Optional<JigsawJunction> topJunction, Optional<BlockPos> firstMiddleOffset, Optional<BlockPos> repeatedMiddleOffset, Optional<BlockPos> topOffset) {
		StructurePoolElement bottomElement = getPoolElement(this.bottomStructure);
		StructurePoolElement middleElement = getPoolElement(this.middleStructure);
		BlockPos centeredMiddleOffset = getCenteredOffset(bottomElement, middleElement, context.structureTemplateManager(), rotation);
		int middleX = bottomPos.getX() + centeredMiddleOffset.getX();
		int middleZ = bottomPos.getZ() + centeredMiddleOffset.getZ();
		PoolElementStructurePiece previousPiece = addPiece(builder, context, bottomElement, bottomPos, rotation);
		BlockPos previousPos = bottomPos;
		if (bottomJunction.isPresent() && middleJunction.isPresent() && firstMiddleOffset.isPresent() && repeatedMiddleOffset.isPresent()) {
			JigsawJunction firstJunction = bottomJunction.get();
			JigsawJunction repeatedJunction = middleJunction.get();
			JigsawJunction junction = firstJunction;
			BlockPos middlePos = bottomPos.offset(firstMiddleOffset.get());
			BlockPos finalMiddlePos = topPos.subtract(topOffset.orElse(BlockPos.ZERO));
			Set<BlockPos> placedMiddlePositions = new HashSet<>();
			while (placedMiddlePositions.size() < context.heightAccessor().getHeight()
					&& (topOffset.isPresent() || middlePos.getY() < topPos.getY())
					&& placedMiddlePositions.add(middlePos)) {
				PoolElementStructurePiece middlePiece = addPiece(builder, context, middleElement, middlePos, rotation);
				addJunctions(previousPiece, middlePiece, offsetJunction(junction, previousPos));
				previousPiece = middlePiece;
				previousPos = middlePos;
				if (topOffset.isPresent() && middlePos.equals(finalMiddlePos)) {
					break;
				}
				if (topOffset.isPresent() && middlePos.getY() >= finalMiddlePos.getY()) {
					throw new IllegalStateException("ConservatoryEntrance middle pieces overshot the top jigsaw");
				}
				junction = repeatedJunction;
				middlePos = middlePos.offset(repeatedMiddleOffset.get());
			}
			if (topOffset.isPresent() && !previousPos.equals(finalMiddlePos)) {
				throw new IllegalStateException("ConservatoryEntrance top jigsaw does not align with the middle pieces");
			}
			if (topOffset.isEmpty() && middlePos.getY() < topPos.getY()) {
				throw new IllegalStateException("ConservatoryEntrance middle pieces did not reach the top");
			}
		} else {
			for (int y = bottomPos.getY() + bottomSize.getY() - 1; y < topPos.getY(); y += middleSize.getY()) {
				previousPos = new BlockPos(middleX, y, middleZ);
				previousPiece = addPiece(builder, context, middleElement, previousPos, rotation);
			}
		}
		PoolElementStructurePiece topPiece = addPiece(builder, context, getPoolElement(this.topStructure), topPos, rotation);
		if (topJunction.isPresent() && topOffset.isPresent()) {
			addJunctions(previousPiece, topPiece, offsetJunction(topJunction.get(), previousPos));
		}
	}
	
	/**
	 * ChunkGenerator.getWritableArea() precents the lowest layer in the world to be modified by structures
	 * This post processor scans the area below the `bottom` structure and replaces the bedrock there
	 */
	@Override
	public void afterPlace(WorldGenLevel world, StructureManager structureManager, ChunkGenerator chunkGenerator, RandomSource random, BoundingBox box, ChunkPos chunkPos, PiecesContainer pieces) {
		if (pieces.pieces().isEmpty() || !(pieces.pieces().getFirst() instanceof PoolElementStructurePiece bottomPiece)) {
			throw new IllegalStateException("ConservatoryEntrance: bottom structure piece is missing");
		}
		
		BlockState preservationState = SpectrumBlocks.PRESERVATION_STONE.get().defaultBlockState();
		BlockPos.MutableBlockPos pos = new  BlockPos.MutableBlockPos();
		BoundingBox bottomBoundingBox = bottomPiece.getBoundingBox();
		for(int x = bottomBoundingBox.minX(); x <= bottomBoundingBox.maxX(); x++) {
			for (int z = bottomBoundingBox.minZ(); z <= bottomBoundingBox.maxZ(); z++) {
				pos.set(x, bottomBoundingBox.minY(), z);
				if(world.getBlockState(pos).is(SpectrumBlockTags.UNBREAKABLE_STRUCTURE_BLOCKS)) {
					pos.set(x, bottomBoundingBox.minY() - 1, z);
					world.setBlock(pos, preservationState, 0);
				}
			}
		}
	}
	
	private StructurePoolElement getPoolElement(ResourceLocation template) {
		return StructurePoolElement.single(template.toString()).apply(StructureTemplatePool.Projection.RIGID);
	}

	private BlockPos getCenteredOffset(StructurePoolElement baseElement, StructurePoolElement centeredElement, StructureTemplateManager templateManager, Rotation rotation) {
		BoundingBox baseBox = baseElement.getBoundingBox(templateManager, BlockPos.ZERO, rotation);
		BoundingBox centeredBox = centeredElement.getBoundingBox(templateManager, BlockPos.ZERO, rotation);
		return new BlockPos((baseBox.minX() + baseBox.maxX() - centeredBox.minX() - centeredBox.maxX()) / 2, 0, (baseBox.minZ() + baseBox.maxZ() - centeredBox.minZ() - centeredBox.maxZ()) / 2);
	}

	private PoolElementStructurePiece addPiece(StructurePieceAccessor pieces, Structure.GenerationContext context, StructurePoolElement poolElement, BlockPos pos, Rotation rotation) {
		BoundingBox boundingBox = poolElement.getBoundingBox(context.structureTemplateManager(), pos, rotation);
		PoolElementStructurePiece piece = new PoolElementStructurePiece(context.structureTemplateManager(), poolElement, pos, 0, rotation, boundingBox, LiquidSettings.IGNORE_WATERLOGGING);
		pieces.addPiece(piece);
		return piece;
	}

	private void addJunctions(PoolElementStructurePiece sourcePiece, PoolElementStructurePiece destinationPiece, JigsawJunction junction) {
		sourcePiece.addJunction(junction);
		destinationPiece.addJunction(new JigsawJunction(
				junction.getSourceX(), junction.getSourceGroundY() + junction.getDeltaY(), junction.getSourceZ(),
				-junction.getDeltaY(), StructureTemplatePool.Projection.RIGID
		));
	}

	private JigsawJunction offsetJunction(JigsawJunction junction, BlockPos origin) {
		return new JigsawJunction(
				junction.getSourceX() + origin.getX(), junction.getSourceGroundY() + origin.getY(), junction.getSourceZ() + origin.getZ(),
				junction.getDeltaY(), junction.getDestProjection()
		);
	}

	private List<StructureTemplate.StructureBlockInfo> getStructureBlockInfos(StructureTemplate template, Rotation rotation) {
		StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation);
		return template.filterBlocks(BlockPos.ZERO, settings, Blocks.JIGSAW).stream()
				.filter(info -> info.nbt() != null)
				.toList();
	}

	private Optional<JigsawJunction> findJigsawLink(List<StructureTemplate.StructureBlockInfo> sourceConnectors, List<StructureTemplate.StructureBlockInfo> destinationConnectors) {
		for (StructureTemplate.StructureBlockInfo source : sourceConnectors) {
			Direction sourceFacing = source.state().getValue(JigsawBlock.ORIENTATION).front();
			for (StructureTemplate.StructureBlockInfo destination : destinationConnectors) {
				Direction destinationFacing = destination.state().getValue(JigsawBlock.ORIENTATION).front();
				if (sourceFacing == Direction.UP && destinationFacing == Direction.DOWN && source.nbt().getString("target").equals(destination.nbt().getString("name"))) {
					BlockPos sourcePos = source.pos();
					return Optional.of(new JigsawJunction(
							sourcePos.getX(), sourcePos.getY(), sourcePos.getZ(),
							sourceFacing.getStepY(),
							StructureTemplatePool.Projection.RIGID
					));
				}
			}
		}
		return Optional.empty();
	}

	private BlockPos getDestinationOrigin(JigsawJunction junction, List<StructureTemplate.StructureBlockInfo> sourceConnectors, List<StructureTemplate.StructureBlockInfo> destinationConnectors) {
		for (StructureTemplate.StructureBlockInfo source : sourceConnectors) {
			if (source.pos().getX() != junction.getSourceX() || source.pos().getY() != junction.getSourceGroundY() || source.pos().getZ() != junction.getSourceZ()) {
				continue;
			}
			for (StructureTemplate.StructureBlockInfo destination : destinationConnectors) {
				Direction sourceFacing = source.state().getValue(JigsawBlock.ORIENTATION).front();
				Direction destinationFacing = destination.state().getValue(JigsawBlock.ORIENTATION).front();
				if (source.nbt().getString("target").equals(destination.nbt().getString("name")) && sourceFacing == destinationFacing.getOpposite()) {
					return new BlockPos(junction.getSourceX(), junction.getSourceGroundY() + junction.getDeltaY(), junction.getSourceZ()).subtract(destination.pos());
				}
			}
		}
		throw new IllegalStateException("ConservatoryEntrance jigsaw junction has no matching destination");
	}

	@Override
	public StructureType<ConservatoryEntranceStructure> type() {
		return SpectrumStructureTypes.CONSERVATORY_ENTRANCE;
	}
	
}
