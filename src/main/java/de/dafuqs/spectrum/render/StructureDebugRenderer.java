package de.dafuqs.spectrum.render;

import com.mojang.blaze3d.vertex.*;
import de.dafuqs.spectrum.blocks.structure.puzzle.*;
import de.dafuqs.spectrum.mixin.accessors.*;
import net.minecraft.client.*;
import net.minecraft.client.multiplayer.*;
import net.minecraft.client.renderer.*;
import net.minecraft.core.*;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.chunk.*;
import net.minecraft.world.level.chunk.status.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;

/**
 * Rendering Spectrum's puzzle blocks is done as a custom renderer
 * instead of block entity renderers, since the rendering is based
 * on a game rule which is turned off 99.9% of the time
 */
public final class StructureDebugRenderer {

	private static final int MAX_RENDER_DISTANCE = 48;

	private StructureDebugRenderer() {
	}

	public static void render(ClientLevel level, PoseStack poseStack, MultiBufferSource bufferSource, Camera camera) {
		Vec3 cameraPos = camera.getPosition();
		BlockPos cameraBlockPos = BlockPos.containing(cameraPos);
		int centerChunkX = cameraBlockPos.getX() >> 4;
		int centerChunkZ = cameraBlockPos.getZ() >> 4;

		for (int chunkX = centerChunkX - 3; chunkX <= centerChunkX + 3; chunkX++) {
			for (int chunkZ = centerChunkZ - 3; chunkZ <= centerChunkZ + 3; chunkZ++) {
				LevelChunk chunk = level.getChunkSource().getChunk(chunkX, chunkZ, ChunkStatus.FULL, false);
				if (chunk == null) {
					continue;
				}

				for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
					if (!(blockEntity instanceof StructureTriggerSender sender)) {
						continue;
					}
					BlockPos senderPos = sender.getBlockPos();
					if (Vec3.atCenterOf(senderPos).distanceToSqr(cameraPos) > MAX_RENDER_DISTANCE*MAX_RENDER_DISTANCE) {
						continue;
					}
					BlockPos targetPos = sender.getTriggerTargetPos();
					if (targetPos == null || !level.hasChunkAt(targetPos)) {
						continue;
					}
					BlockState targetState = level.getBlockState(targetPos);
					if (targetState.getBlock() instanceof StructureTriggerReceiver) {
						renderLine(poseStack, bufferSource, cameraPos, senderPos, targetPos);
					} else {
						VertexConsumer linesBuffer = bufferSource.getBuffer(RenderType.lines());
						WorldRendererAccessor.invokeRenderShape(poseStack, linesBuffer, Shapes.block(), senderPos.getX() - cameraPos.x, senderPos.getY() - cameraPos.y, senderPos.getZ() - cameraPos.z, 1.0F, 0.0F, 0.0F, 1.0F);
					}
				}
			}
		}
	}

	private static void renderLine(PoseStack poseStack, MultiBufferSource bufferSource, Vec3 cameraPos, BlockPos from, BlockPos to) {
		Vec3 start = Vec3.atCenterOf(from).subtract(cameraPos);
		Vec3 end = Vec3.atCenterOf(to).subtract(cameraPos);
		Vec3 normal = end.subtract(start).normalize();
		PoseStack.Pose pose = poseStack.last();
		VertexConsumer linesBuffer = bufferSource.getBuffer(RenderType.lines());
		linesBuffer.addVertex(pose, (float) start.x, (float) start.y, (float) start.z)
				.setColor(0.0F, 1.0F, 1.0F, 1.0F).setNormal(pose, (float) normal.x, (float) normal.y, (float) normal.z);
		linesBuffer.addVertex(pose, (float) end.x, (float) end.y, (float) end.z)
				.setColor(0.0F, 1.0F, 1.0F, 1.0F).setNormal(pose, (float) normal.x, (float) normal.y, (float) normal.z);
	}

}