package de.dafuqs.spectrum.networking.s2c_payloads;

import de.dafuqs.spectrum.blocks.pastel_network.*;
import de.dafuqs.spectrum.blocks.pastel_network.network.*;
import de.dafuqs.spectrum.networking.*;
import it.unimi.dsi.fastutil.longs.*;
import it.unimi.dsi.fastutil.objects.*;
import net.minecraft.client.multiplayer.*;
import net.minecraft.core.*;
import net.minecraft.network.*;
import net.minecraft.network.codec.*;
import net.minecraft.network.protocol.common.custom.*;
import net.minecraft.server.level.*;
import net.minecraft.world.level.*;
import net.neoforged.neoforge.network.*;
import net.neoforged.neoforge.network.handling.*;
import org.jgrapht.*;
import org.jgrapht.graph.*;

import java.util.*;

public record PastelNetworkEdgeSyncPayload(UUID networkUUID, int color, Graph<BlockPos, DefaultEdge> graph) implements CustomPacketPayload {
	
	public static final StreamCodec<RegistryFriendlyByteBuf, Graph<BlockPos, DefaultEdge>> GRAPH_PACKET_CODEC = new StreamCodec<>() {
		
		@Override
		public void encode(RegistryFriendlyByteBuf buf, Graph<BlockPos, DefaultEdge> graph) {
			Object2IntMap<BlockPos> indexes = new Object2IntOpenHashMap<>(graph.vertexSet().size());
			
			// Vertices
			buf.writeInt(graph.vertexSet().size());
			for (BlockPos vertex : graph.vertexSet()) {
				indexes.put(vertex, indexes.size());
				buf.writeBlockPos(vertex);
			}
			
			// Edges (as index in vertices)
			Set<DefaultEdge> edges = graph.edgeSet();
			buf.writeInt(edges.size());
			for (DefaultEdge edge : edges) {
				buf.writeInt(indexes.getInt(graph.getEdgeSource(edge)));
				buf.writeInt(indexes.getInt(graph.getEdgeTarget(edge)));
			}
		}
		
		@Override
		public Graph<BlockPos, DefaultEdge> decode(RegistryFriendlyByteBuf buf) {
			Graph<BlockPos, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);
			
			int vertexCount = buf.readInt();
			BlockPos[] vertices = new BlockPos[vertexCount];
			for (int i = 0; i < vertexCount; i++) {
				BlockPos vertex = buf.readBlockPos();
				vertices[i] = vertex;
				graph.addVertex(vertex);
			}
			
			int edgeCount = buf.readInt();
			for (int i = 0; i < edgeCount; i++) {
				BlockPos source = vertices[buf.readInt()];
				BlockPos target = vertices[buf.readInt()];
				graph.addEdge(source, target);
			}
			
			return graph;
		}
	};
	
	public static final Type<PastelNetworkEdgeSyncPayload> ID = SpectrumC2SPackets.makeId("pastel_network_edge_sync");
	public static final StreamCodec<RegistryFriendlyByteBuf, PastelNetworkEdgeSyncPayload> CODEC = StreamCodec.composite(
			UUIDUtil.STREAM_CODEC, PastelNetworkEdgeSyncPayload::networkUUID,
			ByteBufCodecs.INT, PastelNetworkEdgeSyncPayload::color,
			GRAPH_PACKET_CODEC, PastelNetworkEdgeSyncPayload::graph,
			PastelNetworkEdgeSyncPayload::new
	);
	
	public static void send(ServerPastelNetwork network, LongSet chunks) {
		Set<ServerPlayer> players = new ObjectOpenHashSet<>();
		ChunkMap chunkMap = network.getLevel().getChunkSource().chunkMap;
		LongIterator iterator = chunks.iterator();
		while (iterator.hasNext()) {
			players.addAll(chunkMap.getPlayers(new ChunkPos(iterator.nextLong()), false));
		}
		if (players.isEmpty()) {
			return;
		}
		
		Graph<BlockPos, DefaultEdge> snapshot = new SimpleGraph<>(DefaultEdge.class);
		Graphs.addGraph(snapshot, network.getGraph());
		PastelNetworkEdgeSyncPayload payload = new PastelNetworkEdgeSyncPayload(network.getUUID(), network.getColor(), snapshot);
		for (ServerPlayer player : players) {
			PacketDistributor.sendToPlayer(player, payload);
		}
	}
	
	public static void execute(PastelNetworkEdgeSyncPayload payload, IPayloadContext context) {
		context.enqueueWork(() -> {
			var level = context.player()
					.level();
			Optional<? extends ClientPastelNetwork> network = Pastel.getClientInstance()
					.getNetwork(payload.networkUUID);
			if (network.isPresent()) {
				network.get()
						.setGraph(payload.graph);
			} else {
				ClientPastelNetwork newNetwork = Pastel.getClientInstance()
						.createNetwork(
								(ClientLevel) level, payload.networkUUID, payload.color);
				newNetwork.setGraph(payload.graph);
			}
		});
	}
	
	@Override
	public Type<? extends CustomPacketPayload> type() {
		return ID;
	}
}